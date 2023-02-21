using System.Net;
using System.Text;
using Newtonsoft.Json;

namespace RIS3.SDK
{
    public static class PackageConvert
    {
        public static Package ConvertToPackage(byte[] input)
        {
            var recievedData = Encoding.UTF8.GetString(input);
            var receivedObject = JsonConvert.DeserializeObject<PackageDto>(recievedData);
            var a = receivedObject.Sender?.Split(':');
            IPEndPoint endPoint = null;
            if (a != null)
            {
                endPoint = new IPEndPoint(IPAddress.Parse(a[0]), int.Parse(a[1]));
            }
            var result = new Package
            {
                CommandType = receivedObject.CommandType,
                Message = receivedObject.Message,
                ServerType = receivedObject.ServerType,
                Sender = endPoint
            };
            return result;
        }

        public static byte[] ConvertToBytes(Package input)
        {
            var toSerialize = new PackageDto
            {
                CommandType = input.CommandType,
                Message = input.Message,
                ServerType = input.ServerType,
            };
            if (input.Sender != null)
            {
                toSerialize.Sender = $"{input.Sender.Address}:{input.Sender.Port}";
            }
            var bytes = Encoding.UTF8.GetBytes(JsonConvert.SerializeObject(toSerialize));
            return bytes;
        }
    }
}
