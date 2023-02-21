using System;
using System.Drawing;
using System.Text;

namespace lab_14
{
    class LSB
    {
        public enum State
        {
            Hiding,
            FillingWithZeros
        };

        //смена порядка битов (получаем при расшифровании биты задом-наперед)
        private static int ReverseBits(int n)
        {
            int result = 0;
            for (int i = 0; i < 8; i++)
            {
                result = result * 2 + n % 2;
                n /= 2;
            }
            return result;
        }

        public static Bitmap HideText(string text, Bitmap bmp)
        {
            State state = State.Hiding; //скрытие текста внутри изображения
            int charIndex = 0; //индекс скрываемого символа
            int charValue = 0; //в формате integer
            long pixelElementIndex = 0; //индекс пикселя
            int zeros = 0;
            int R = 0, G = 0, B = 0;
            for (int i = 0; i < bmp.Height; i++)
            {
                for (int j = 0; j < bmp.Width; j++)
                {
                    Color pixel = bmp.GetPixel(j, i);

                    //очистка последних битов
                    R = pixel.R - pixel.R % 2; 
                    G = pixel.G - pixel.G % 2;
                    B = pixel.B - pixel.B % 2;

                    for (int n = 0; n < 3; n++)
                    {
                        if (pixelElementIndex % 8 == 0)
                        {
                            //процесс заканчивается, если произошло заполнение 8 нулями
                            if (state == State.FillingWithZeros && zeros == 8)
                            {
                                //обновление последнего бита
                                if ((pixelElementIndex - 1) % 3 < 2)
                                {
                                    bmp.SetPixel(j, i, Color.FromArgb(R, G, B));
                                }
                                return bmp;
                            }
                            //если все символы скрыты
                            if (charIndex >= text.Length)
                            {
                                //начинаем добавлять нули
                                state = State.FillingWithZeros;
                            }
                            else
                            {
                                //перезод к следующему символу
                                charValue = text[charIndex++];
                            }
                        }
                        //проверка какой пиксель должен скрыть бит
                        switch (pixelElementIndex % 3)
                        {
                            case 0:
                                {
                                    //самый правый бит - charValue % 2
                                    if (state == State.Hiding)
                                    {
                                        R += charValue % 2;
                                        //убирает последний бит символа
                                        charValue /= 2;
                                    }
                                }
                                break;
                            case 1:
                                {
                                    if (state == State.Hiding)
                                    {
                                        G += charValue % 2;
                                        charValue /= 2;
                                    }
                                }
                                break;
                            case 2:
                                {
                                    if (state == State.Hiding)
                                    {
                                        B += charValue % 2;
                                        charValue /= 2;
                                    }
                                    bmp.SetPixel(j, i, Color.FromArgb(R, G, B));
                                }
                                break;
                        }
                        pixelElementIndex++;
                        if (state == State.FillingWithZeros)
                        {
                            //увеличение количества нулей до 8
                            zeros++;
                        }
                    }
                }
            }
            return bmp;
        }

        public static string ExtractText(Bitmap bmp)
        {
            int colorUnitIndex = 0;
            int charValue = 0;
            string extractedText = "";
            for (int i = 0; i < bmp.Height; i++)
            {
                for (int j = 0; j < bmp.Width; j++)
                {
                    Color pixel = bmp.GetPixel(j, i);
                    for (int n = 0; n < 3; n++)
                    {
                        switch (colorUnitIndex % 3)
                        {
                            case 0:
                                {
                                    //получение LSB из пикселя
                                    charValue = charValue * 2 + pixel.R % 2;
                                }
                                break;
                            case 1:
                                {
                                    charValue = charValue * 2 + pixel.G % 2;
                                }
                                break;
                            case 2:
                                {
                                    charValue = charValue * 2 + pixel.B % 2;
                                }
                                break;
                        }
                        colorUnitIndex++;
                        //если добавлены 8 бит, то добавляем в текст
                        if (colorUnitIndex % 8 == 0)
                        {
                            charValue = ReverseBits(charValue);
                            //0 если 00000000
                            if (charValue == 0)
                            {
                                return extractedText;
                            }
                            char c = (char)charValue;
                            extractedText += c.ToString();
                        }
                    }
                }
            }
            return extractedText;
        }

        public static Bitmap CreateMatrix(Bitmap bmp)
        {
            int R = 0, G = 0, B = 0;
            for (int i = 0; i < bmp.Height; i++)
            {
                for (int j = 0; j < bmp.Width; j++)
                {
                    Color pixel = bmp.GetPixel(j, i);
                    StringBuilder binR = new StringBuilder(Convert.ToString(pixel.R, 2));
                    if (binR[binR.Length - 1] == '0')
                        R = 0;
                    else
                        R = 255;

                    StringBuilder binG = new StringBuilder(Convert.ToString(pixel.G, 2));
                    if (binG[binG.Length - 1] == '0')
                        G = 0;
                    else
                        G = 255;

                    StringBuilder binB = new StringBuilder(Convert.ToString(pixel.B, 2));
                    if (binB[binB.Length - 1] == '0')
                        B = 0;
                    else
                        B = 255;
                    bmp.SetPixel(j, i, Color.FromArgb(R, G, B));
                }
            }
            return bmp;
        }
    }
}
