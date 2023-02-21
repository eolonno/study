#include "Service.h"
#include "../OS13_COMlib//HTlib.h"
#pragma comment(lib, "..\\Release\\OS13_COMlib.lib")

WCHAR ServiceName[] = SERVICENAME;
SERVICE_STATUS_HANDLE hServiceStatusHandle;
SERVICE_STATUS ServiceStatus;

void trace(const char* msg, int r) {std::ofstream out; out.open(TRACEPATH, r); out << msg << "\n"; out.close();}

const wchar_t* GetWC(const char* c)
{
	const size_t cSize = strlen(c) + 1;
	wchar_t* wc = new wchar_t[cSize];
	size_t outSize;
	mbstowcs_s(&outSize, wc, cSize, c, cSize - 1);
	return wc;
}

HTlib::HTHANDLE* ht = NULL;

VOID WINAPI ServiceMain(DWORD dwArgc, LPTSTR* lpszArgv) {
	char temp[121];

	ServiceStatus.dwServiceType = SERVICE_WIN32_OWN_PROCESS;
	ServiceStatus.dwCurrentState = SERVICE_START_PENDING;
	ServiceStatus.dwControlsAccepted = SERVICE_ACCEPT_STOP | SERVICE_ACCEPT_SHUTDOWN | SERVICE_ACCEPT_PAUSE_CONTINUE;
	ServiceStatus.dwWin32ExitCode = 0;
	ServiceStatus.dwServiceSpecificExitCode = 0;
	ServiceStatus.dwCheckPoint = 0;
	ServiceStatus.dwWaitHint = 0;

	if (!(hServiceStatusHandle = RegisterServiceCtrlHandler(ServiceName, ServiceHandler))) {
		sprintf_s(temp, "SetServiceStatusFailed, error code = %d\n", GetLastError());
		trace(temp);
	}
	else {
		ServiceStatus.dwCurrentState = SERVICE_RUNNING;
		ServiceStatus.dwCheckPoint = 0;
		ServiceStatus.dwWaitHint = 0;
		if (!SetServiceStatus(hServiceStatusHandle, &ServiceStatus)) {
			sprintf_s(temp, "SetServiceStatus failed, error code =%d\n", GetLastError());
			trace(temp);
		}
		else {
			trace("Start service", std::ofstream::out);
			if (HTlib::OpenCOM())
			{
				ht = HTlib::Open(GetWC("HTUser01"), GetWC("123456"), GetWC("D:\\Lab7\\storage.ht"));
				if (ht != NULL)	trace("Opening HT...");
				else trace("--Error: Invalid handle");

				std::ofstream out;
				out.open(TRACEPATH);
				out << "snapshotinterval: " << ht->SecSnapshotInterval << "\n";
				out << "capacity: " << ht->Capacity << "\n";
				out << "maxkeylength: " << ht->MaxKeyLength << "\n";
				out << "maxdatalength: " << ht->MaxPayloadLength << "\n";
				out.close();

				while (ServiceStatus.dwCurrentState == SERVICE_RUNNING && ht != NULL)
				{
					Sleep(5000);
					trace("Server running...");
				}

				if (ht != NULL) {
					trace("Closing HT...");
					HTlib::Close(ht);
					HTlib::CloseCOM();
				}
				else trace("--Error: Invalid handle while closing..");
			}
			else trace("--Error: OpenCOM...");
		}
	}
}


VOID WINAPI ServiceHandler(DWORD fdwControl) {
	char temp[121];
	switch (fdwControl) {
	case SERVICE_CONTROL_STOP:
		trace("SERVICE_CONTROL_STOP: Closing HT...");
		HTlib::Close(ht);
	case SERVICE_CONTROL_SHUTDOWN:
		ServiceStatus.dwWin32ExitCode = 0;
		ServiceStatus.dwCurrentState = SERVICE_STOPPED;
		ServiceStatus.dwCheckPoint = 0;
		ServiceStatus.dwWaitHint = 0;
		break;
	case SERVICE_CONTROL_PAUSE:
		ServiceStatus.dwCurrentState = SERVICE_PAUSED;
		trace("SERVICE_CONTROL_PAUSE: Closing HT...");
		HTlib::Close(ht);
		break;
	case SERVICE_CONTROL_CONTINUE:
		ServiceStatus.dwCurrentState = SERVICE_RUNNING;
		trace("SERVICE_CONTROL_CONTINUE: Opening HT...");
		ht = HTlib::Open(GetWC("HTUser01"), GetWC("123456"), GetWC("D:\\Lab7\\storage.ht"));
		break;
	case SERVICE_CONTROL_INTERROGATE: break;
	default:
		sprintf_s(temp, "Unrecognized opcode%d\n", fdwControl);
		trace(temp);
	};
	if (!SetServiceStatus(hServiceStatusHandle, &ServiceStatus)) {
		sprintf_s(temp, "SetServiceStatus failed, error code = %d\n", GetLastError());
		trace(temp);
	}
}