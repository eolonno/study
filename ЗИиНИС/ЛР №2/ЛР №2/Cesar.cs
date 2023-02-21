using System.Text;

namespace lab2;

public static class Cesar
{
    private static string defaultAlphabet = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ,./[]{}1234567890-=!@#$%^&*()_+\\|?><~` \r\t\n–«»:;…";

    public static string Encrypt(string key, string text)
    {

        var alphabet = GetAlphabet(key);
        var encodedText = new StringBuilder();

        foreach (var ch in text.ToUpper())
        {
            encodedText.Append(alphabet.ElementAt(defaultAlphabet.IndexOf(ch)));
        }

        return encodedText.ToString();
    }

    private static IEnumerable<char> GetAlphabet(string key)
    {
        var alphabet = new StringBuilder(key.ToUpper());
        foreach (var ch in defaultAlphabet)
        {
            if (!alphabet.ToString().Contains(ch))
                alphabet.Append(ch);
        }

        return alphabet.ToString().Distinct();
    }

    public static string Decrypt(string key, string text)
    {
        var alphabet = GetAlphabet(key).ToList();
        var decodedText = new StringBuilder();

        foreach (var ch in text.ToUpper())
        {
            decodedText.Append(defaultAlphabet.ElementAt(alphabet.IndexOf(ch)));
        }

        return decodedText.ToString();
    }
}