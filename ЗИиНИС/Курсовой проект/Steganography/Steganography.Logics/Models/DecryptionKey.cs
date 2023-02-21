namespace Steganography.Logic.Models;

public class DecryptionKey
{
    public string Key { get; set; }
    public string Path { get; set; }

    public DecryptionKey(string key, string path)
    {
        Key = key;
        Path = path;
    }
}