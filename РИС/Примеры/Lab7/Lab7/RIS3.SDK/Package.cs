using System.Net;

namespace RIS3.SDK
{
    public class Package
    {
        public IPEndPoint Sender { get; set; }
        public ServerType ServerType { get; set; }
        public CommandType? CommandType { get; set; }
        public string Message { get; set; }
    }
}
