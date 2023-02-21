using Steganography.Logic.Interfaces;
using Steganography.Logic.Models;

namespace Steganography.Logic;

public class EncryptionProvider : IEncryptionProvider
{
    private PythonAdapter adapter { get; }

    public EncryptionProvider()
    {
        adapter = new PythonAdapter();
    }

    public string Decrypt(DecryptionKey key)
    {
        return adapter.Decrypt(key.Path, key.Key);
    }

    public (string key, string filePath) Encrypt(EncryptionKey key)
    {
        var newFilePath = $@"D:\Учеба\ЗИиНИС\Курсовой проект\Steganography\Storage\{Helper.RandomString(10)}.png";
        return (
            key: adapter.Encrypt(key.Path, key.Value, newFilePath),
            filePath: newFilePath
            );
    }
}