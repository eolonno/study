using System;
using System.Net;
using System.Net.Sockets;

namespace RIS3.SDK
{
    public class UdpClientWrapper : IDisposable
    {
        private readonly UdpClient _udpClient;

        public UdpClientWrapper(int port)
        {
            _udpClient = new UdpClient(port);
        }

        public Package ReceivePackage(ref IPEndPoint receiverEndPoint)
        {
            var package = PackageConvert.ConvertToPackage(_udpClient.Receive(ref receiverEndPoint));
            Console.WriteLine($"Receive package from {receiverEndPoint.Address}:{receiverEndPoint.Port}");
            Console.WriteLine("Received package: {");
            if (package.CommandType != null) Console.WriteLine($"CommandType: {package.CommandType}");
            Console.WriteLine($"ServerType: {package.ServerType}");
            if (!string.IsNullOrEmpty(package.Message)) Console.WriteLine($"Message: {package.Message}");
            Console.WriteLine("}");

            return package;
        }

        public int SendPackage(Package package, IPEndPoint targetEndPoint)
        {
            var bytes = PackageConvert.ConvertToBytes(package);
            Console.WriteLine($"Send package to {targetEndPoint.Address}:{targetEndPoint.Port}");
            Console.WriteLine("Package: {");
            if (package.CommandType != null) Console.WriteLine($"CommandType: {package.CommandType}");
            Console.WriteLine($"ServerType: {package.ServerType}");
            if (!string.IsNullOrEmpty(package.Message)) Console.WriteLine($"Message: {package.Message}");
            Console.WriteLine("}");
            return _udpClient.Send(bytes, bytes.Length, targetEndPoint);
        }

        public void Dispose()
        {
            _udpClient?.Dispose();
        }
    }
}
