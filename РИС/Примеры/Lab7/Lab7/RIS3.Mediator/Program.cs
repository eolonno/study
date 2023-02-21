using System;
using System.Collections.Generic;
using System.Linq;
using System.Net;
using System.Threading;
using RIS3.SDK;

namespace RIS3.Mediator
{
    class Program
    {
        private const int MediatorPort = 5003;
        private static int _activeServerIndex;
        private static readonly Dictionary<int, IPEndPoint> ServersEndPoints = new Dictionary<int, IPEndPoint>();
        private static UdpClientWrapper _udpClient;

        [STAThread]
        private static void Main(string[] args)
        {
            Console.WriteLine($"Hello from Mediator. \n Mediator is listening on {MediatorPort} port");
            new Thread(Receive).Start();
            new Thread(CheckHealth).Start();
        }

        static void Receive()
        {
            _udpClient = new UdpClientWrapper(MediatorPort);
            IPEndPoint endPoint = null;
            while (true)
            {
                try
                {
                    var receivedPackage = _udpClient.ReceivePackage(ref endPoint);
                    switch (receivedPackage.CommandType)
                    {
                        case CommandType.HealthCheck:
                            _activeServerIndex = int.Parse(receivedPackage.Message);
                            ServersEndPoints.Add(_activeServerIndex, endPoint);
                            break;
                        case CommandType.Initialize:
                            ServersEndPoints.Add(int.Parse(receivedPackage.Message), endPoint);
                            break;
                        case CommandType.GetTime:
                            IPEndPoint receiverEndPoint;
                            Package package;
                            if (receivedPackage.ServerType == ServerType.Client)
                            {
                                package = new Package
                                {
                                    Sender = endPoint,
                                    CommandType = CommandType.GetTime,
                                };
                                if (ServersEndPoints.ContainsKey(_activeServerIndex))
                                {
                                    receiverEndPoint = ServersEndPoints[_activeServerIndex];
                                }
                                else
                                {
                                    receiverEndPoint = endPoint;
                                    package.Message =
                                        "Sorry, right now all servers all unavailable. Please try later";
                                }
                            }
                            else
                            {
                                package = new Package
                                {
                                    CommandType = CommandType.GetTime,
                                    Message = receivedPackage.Message
                                };
                                receiverEndPoint = receivedPackage.Sender;
                            }

                            _udpClient.SendPackage(package, receiverEndPoint);
                            break;
                        default:
                            throw new ArgumentOutOfRangeException();
                    }

                }
                catch (Exception e)
                {
                    Console.WriteLine(e);
                }
            }
        }

        private static void CheckHealth()
        {
            while (true)
            {
                if (_activeServerIndex == 0 && ServersEndPoints.Any())
                {
                    _activeServerIndex = ServersEndPoints.Keys.Max();
                    Console.WriteLine($"New active server set {_activeServerIndex}");
                }
                if (ServersEndPoints.Any() && _activeServerIndex != 0 && ServersEndPoints[_activeServerIndex] != null)
                {
                    var package = new Package
                    {
                        CommandType = CommandType.HealthCheck
                    };
                    _udpClient.SendPackage(package, ServersEndPoints[_activeServerIndex]);
                    ServersEndPoints.Remove(_activeServerIndex);
                    _activeServerIndex = 0;
                }

                Thread.Sleep(5000);
            }
        }
    }
}
