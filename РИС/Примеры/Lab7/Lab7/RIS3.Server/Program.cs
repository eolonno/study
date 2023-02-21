using System;
using System.Globalization;
using System.Net;
using System.Threading;
using RIS3.SDK;

namespace RIS3.Server
{
    class Program
    {
        private static int _port;
        private static int _number;

        [STAThread]
        private static void Main(string[] args)
        {
            _number = int.Parse(args[0]);
            _port = 5000 + _number;
            Console.WriteLine($"Hello from Server. \n Server is listening on {_port} port");

            using (var udpClient = new UdpClientWrapper(_port))
            {
                var package = new Package
                {
                    ServerType = ServerType.Server,
                    CommandType = CommandType.Initialize,
                    Message = _number.ToString()
                };
                udpClient.SendPackage(package, new IPEndPoint(IPAddress.Parse("127.0.0.1"), 5003));
            }

            new Thread(Receive).Start();
        }

        private static void Receive()
        {   
            try
            {
                while (true)
                {
                    using (var udpClient = new UdpClientWrapper(_port))
                    {
                        IPEndPoint endPoint = null;
                        var receivedPackage = udpClient.ReceivePackage(ref endPoint);
                        Package package;
                        switch (receivedPackage.CommandType)
                            {

                                case CommandType.HealthCheck:
                                    package = new Package
                                    {
                                        CommandType = CommandType.HealthCheck,
                                        ServerType = ServerType.Server,
                                        Message = _number.ToString()
                                    };
                                    break;
                                case CommandType.GetTime:
                                    package = new Package
                                    {
                                        CommandType = CommandType.GetTime,
                                        Message = DateTime.Now.ToString(CultureInfo.InvariantCulture),
                                        Sender = receivedPackage.Sender,
                                        ServerType = ServerType.Server
                                    };
                                    break;
                                default:
                                    throw new ArgumentOutOfRangeException();
                            }
                        udpClient.SendPackage(package, endPoint);

                    }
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
