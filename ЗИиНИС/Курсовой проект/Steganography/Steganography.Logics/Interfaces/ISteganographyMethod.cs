namespace Steganography.Logic.Interfaces;

public interface ISteganographyMethod
{
    string Encrypt(string filePath, string text, string newFilePath);

    string Decrypt(string filePath, string keys);
}