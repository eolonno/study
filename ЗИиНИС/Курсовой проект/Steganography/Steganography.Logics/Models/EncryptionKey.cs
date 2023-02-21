namespace Steganography.Logic.Models;

public class EncryptionKey
{
    public string Value { get; set; }
    public string Path { get; set; }

    public EncryptionKey(string value, string path)
    {
        Value = value;
        Path = path;
    }
}