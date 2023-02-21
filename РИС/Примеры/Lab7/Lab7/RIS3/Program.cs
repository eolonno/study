using System;
using System.Net;
using System.Threading;
using RIS3.SDK;

namespace RIS3.Client
{
    class Program
    {
        private static int _port;
        private static int _number;
        private static UdpClientWrapper _udpClient;

        private static void Main(string[] args)
        {
            _number = int.Parse(args[0]);
            _port = 1000 + _number;
            Console.WriteLine($"Hello from Client. \n Client is listening on {_port} port");
            _udpClient = new UdpClientWrapper(_port);
            new Thread(Receive).Start();
            while (true)
            {
                    var package = new Package
                    {
                        ServerType = ServerType.Client,
                        CommandType = CommandType.GetTime
                    };
                    var remoteIpAddress = IPAddress.Parse("127.0.0.1");
                    var endPoint = new IPEndPoint(remoteIpAddress, 5003);
                    _udpClient.SendPackage(package, endPoint);
                
                Thread.Sleep(5000);
            }
        }

        private static void Receive()
        {
            IPEndPoint endPoint = null;

            try
            {
                while (true)
                {
                    var receivedPackage = _udpClient.ReceivePackage(ref endPoint);
                }
            }
            catch (Exception e)
            {
                Console.WriteLine(e);
                throw;
            }
        }
    }
}
