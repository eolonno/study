namespace RIS3.SDK
{
    public class PackageDto
    {
        public string Sender { get; set; }
        public ServerType ServerType { get; set; }
        public CommandType? CommandType { get; set; }
        public string Message { get; set; }
    }
}
