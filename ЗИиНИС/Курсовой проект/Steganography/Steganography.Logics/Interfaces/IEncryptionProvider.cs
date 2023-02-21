using Steganography.Logic.Models;

namespace Steganography.Logic.Interfaces;

public interface IEncryptionProvider
{
    (string key, string filePath) Encrypt(EncryptionKey key);

    string Decrypt(DecryptionKey key);
}