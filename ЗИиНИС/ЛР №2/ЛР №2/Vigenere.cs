using System.Text;

namespace lab2;

public static class Vigenere
{
    private static string defaultAlphabet = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ,./[]{}1234567890-=!@#$%^&*()_+\\|?><~` \r\t\n–«»:;…";

    //генерация повторяющегося пароля
    private static string GetRepeatKey(string s, int n)
    {
        var p = s;
        while (p.Length < n)
        {
            p += p;
        }

        return p.Substring(0, n);
    }

    private static string VigenereEncrypt(string text, string password, bool encrypting = true)
    {
        var textForUse = text.ToUpper();
        var gamma = GetRepeatKey(password, textForUse.Length);
        var retValue = new StringBuilder();
        var q = defaultAlphabet.Length;

        for (int i = 0; i < textForUse.Length; i++)
        {
            var letterIndex = defaultAlphabet.IndexOf(textForUse[i]);
            var codeIndex = defaultAlphabet.IndexOf(gamma[i]);
            if (letterIndex < 0)
            {
                //если буква не найдена, добавляем её в исходном виде
                retValue.Append(textForUse[i].ToString());
            }
            else
            {
                retValue.Append(defaultAlphabet[(q + letterIndex + ((encrypting ? 1 : -1) * codeIndex)) % q].ToString());
            }
        }

        return retValue.ToString();
    }

    public static string Encrypt(string key, string text)
        => VigenereEncrypt(text, key);

    //дешифрование текста
    public static string Decrypt(string key, string text)
        => VigenereEncrypt(text, key, false);
}