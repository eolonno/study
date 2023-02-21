import imp
import SteganographyMethod as SM
import getpass

menu = "1. Зашифровать данные\n2. Расшифровать данные\n0. Выход\n\n$ "

while(True):
    user_choice = int(input(menu))

    match user_choice:
        case 1:
            SM.Encrypt()
        case 2:
            SM.Decrypt()
        case 0:
            print("Программа заканчивает свою работу.")
            break
        case _:
            print("Вы ввели неверные данные! Попробуйте снова.")
