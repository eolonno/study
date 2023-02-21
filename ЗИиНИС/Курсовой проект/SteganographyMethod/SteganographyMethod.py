from PIL import Image, ImageDraw 
from re import findall
from random import randint

class SteganographyMethod:
    def Decrypt():
        a = []
        pureKeys = []
        image = Image.open(input("Путь к изображению: "))
        pixels = image.load()
        keys_file = open(input("Путь к файлу с ключами: "), "r")
        dirty_keys = str([line.strip() for line in keys_file])

        for i in range(len(findall(r"\((\d )\,", dirty_keys))):
            pureKeys.append(
                (int(findall(r"\((\d )\,", dirty_keys)[i]), int(findall(r"\,\s(\d )\)", dirty_keys)[i]))
            )

        for key in pureKeys:
            a.append(pixels[tuple(key)][0])

        return "".join([chr(elem) for elem in a])

    def Encrypt(output_file_name = "output", keys_file_name = "keys"):
        img = Image.open(input("Путь к изображению: ")) 	#создаём объект изображения
        draw = ImageDraw.Draw(img)	   				#объект рисования
        width = img.size[0]  		   				#ширина
        height = img.size[1]		   				#высота	
        pixels = img.load()							#все пиксели тут
        keys_file = open(keys_file_name + ".txt", 'w')				#текстовый файл для ключей

        for elem in ([ord(elem) for elem in input("Введите текст: ")]):
            key = (randint(1, width - 10), randint(1, height - 10))		
            g, b = pixels[key][1:3]
            draw.point(key, (elem, g, b))
            keys_file.write(str(key) + '\n')
        
        print('Ключи были записаны в файл keys.txt')
        print("Текст был зашифрован в новом файле newImage.png")
        img.save(output_file_name + ".png", "PNG")
        keys_file.close()