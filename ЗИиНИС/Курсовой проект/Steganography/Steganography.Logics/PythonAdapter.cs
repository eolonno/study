using System.Diagnostics;
using Steganography.Logic.Interfaces;

namespace Steganography.Logic
{
    public class PythonAdapter : ISteganographyMethod
    {
        public string Decrypt(string filePath, string keys)
        {
            using var process = Process.Start(new ProcessStartInfo
            {
                FileName = "python",
                Arguments = $"\"D:/Учеба/ЗИиНИС/Курсовой проект/Steganography/Steganography.Logics/MethodRealization/Decrypt.py\" \"{filePath}\" \"{keys}\"",
                UseShellExecute = false,
                RedirectStandardOutput = true,
                RedirectStandardInput = true
            });

            using var reader = new StreamReader(process.StandardOutput.BaseStream);
            return reader.ReadToEnd();
        }

        public string Encrypt(string filePath, string text, string newFilePath)
        {
            using var process = Process.Start(new ProcessStartInfo
            {
                FileName = "python",
                Arguments = $"\"D:/Учеба/ЗИиНИС/Курсовой проект/Steganography/Steganography.Logics/MethodRealization/Encrypt.py\" \"{filePath}\" \"{text}\" \"{newFilePath}\"",
                UseShellExecute = false,
                RedirectStandardOutput = true,
                RedirectStandardInput = true
            });

            using var reader = new StreamReader(process.StandardOutput.BaseStream);
            return reader.ReadToEnd();
        }

    }
}