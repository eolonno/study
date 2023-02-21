from pathlib import Path
from PIL import Image, ImageDraw 
from random import randint
import sys

def Encrypt():
    input_file_path = sys.argv[1]
    text = sys.argv[2]
    output_file_name = sys.argv[3]

    img = Image.open(input_file_path)
    draw = ImageDraw.Draw(img)
    width = img.size[0]
    height = img.size[1]
    pixels = img.load()
    keys = ""
    keys_list = []

    for elem in ([ord(elem) for elem in text]):
        key = get_random_point(height, width)
        while key in keys_list:
            key = get_random_point(height, width)
        g, b = pixels[key][1:3]
        draw.point(key, (elem, g, b))
        keys += str(key) + '\n'
    
    img.save(output_file_name, "PNG")
    print(keys)

def get_random_point(height, width):
    return (randint(1, width - 10), randint(1, height - 10))

Encrypt()