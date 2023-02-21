import copy

print("test")
a = 2.5e5
b = 4.5e6
print(a+b)
c = 1
c = 'a'
print(c)
#Операции с числами
print(8*2)
print(8+2)
print(8-2)
print(7/2)
print(7//2)
print(5**5)
print(5%2)
#Преобразование чисел
a1='20'
a2=20.1
print(int(a1)+round(a2))
#Операции сравнения
a1=20
print(a1==a2)
print(a1!=a2)
print(a1<a2)
print(a1>a2)
#Логические операции
print(a1!=a2 and a1<a2)
print(a1<a2 or a1>a2)
print(not True);
#Операции со строками
name = "Ivan"
surname = 'Denisyuk'
print(name, surname)
ns= name + surname
print(ns)
print(str(55))
str1 = "1a"
str2 = "aa"
str3 = "Aa"
print(str1 > str2)  
print(str2 > str3)
print(name.upper())
#####
num1 = input("Введите первое число: ")
num2 = input("Введите второе число: ")
if num1 > num2:
    print("первое число больше второго")
elif num1 == num2:
    print("числа равны")
else:
    print("первое число меньше второго")
#####
i = 10
while i!=0:
    print("(-_-)")
    i= i-1

for i in range(1,10+1):
    print(i)

for i in range(1,10+1):
    if i==5:
        break
    print(i)

for i in range(1,10+1):
    if i==5:
        continue
    print(i)

def Sum(a,b):
    return a+b

print(Sum(100,50))

#списки = массив
print("-----------------")
arr = [3,5,7,9]
arr2 = list(arr)
print(arr[-3])

strs =["aaa","bbb","ccc","ddd"]
strs.append("eee")
strs.insert(0,'go')

i = 0
while i<len(strs):
    print(strs[i])
    i+=1



print(arr[0])
print(min(arr))
print(max(arr))

print(strs.count("go"))


numbers1 = [0, 2, 4, 6, 8, 10]

numbers2 = copy.deepcopy(numbers1)

numbers3 = numbers2[2:4]

numbers4 = numbers1+numbers2

i = 0
while i<len(numbers4):
    print(numbers4[i])
    i+=1

#---------------------------
#кортежи
person = ("Ivan", 20)
print(person[-1])

for item in person:
    print(item)
print(person)


superTuple = ( 1, "str", ("tuple inside", 1)   )
#словари
print("----------------")
countries = {'ru':"Russia", 'by':"Belarus"}
print(countries["ru"])
print(countries.get("by"))

for value in countries.keys():
    print(value)
for value in countries.values():
    print(value)
del countries["by"]
getRu = countries.pop("ru")
print(getRu)
#множества - уникальные значения
numbers = set([1,1,1,1,2,3,4,5])
print(numbers)
numbers2 = set(["yes","no"])
numbers2.add("1")
print(numbers2)
numbers2.discard("1")
#####
set1 = {1,2,3,4,5}
set2 = {4,5,6,7,8}
set3 = (set1&set2)
print(set3)
set3 = (set1-set2)
print(set3)
set3 = set1.difference(set2)
print(set3)
#Метод issubset позволяет выяснить, является ли текущее множество подмножеством (то есть частью) другого множества
###########
#frozen set
users = frozenset({"Tom", "Bob", "Alice"})





