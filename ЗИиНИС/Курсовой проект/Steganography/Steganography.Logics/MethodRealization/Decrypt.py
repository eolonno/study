from PIL import Image
from re import findall
import sys

def Decrypt():
    message = []						    
    keys = []
    img = Image.open(sys.argv[1])				
    pixels = img.load()
    keys_string = sys.argv[2]
    dirty_keys = str(keys_string.split('\n'))
														
    for i in range(len(findall(r'\((\d+)\,', dirty_keys))):
        keys.append((int(findall(r'\((\d+)\,', dirty_keys)[i]), int(findall(r'\,\s(\d+)\)', dirty_keys)[i]))) 	

    for key in keys:
        message.append(pixels[tuple(key)][0])						
    print(''.join([chr(elem) for elem in message]))

Decrypt()