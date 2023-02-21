import numpy as np
import matplotlib.pyplot as plt
import  pandas as pd


#1 completed
#2
arr1 = np.array([[2, 7, 18], [10, 16, 1]])
arr2 = np.array([[1, 4 ,8], [9, 10, 16]])
print(arr1+arr2)
print("-----------------")
print(arr1*arr2)
print("-----------------")
print(arr1-arr2)
print("-----------------")
arrRand20 = np.random.randint(1, 5, size=20)
print(arrRand20)
print("-----------------")
arr4х5 = arrRand20.reshape((4, 5))
print(arr4х5)
print("-----------------")
arrDevide = np.array_split(arr4х5, 2)
print(arrDevide)
print("-----------------")
newArr1 = arrDevide[0]
newArr2 = arrDevide[1]
print(newArr1)
print(newArr2)
print("-----------------")
itemindex = np.where(newArr1==4)
print(len(itemindex)) #кортеж - сначала индексы строк, затем столбцов
print(itemindex)
print("-----------------")
print(np.max(newArr2))
print(np.min(newArr2))
print(np.average(newArr2))
print("-----------------")
###2
arrForSer = np.random.randint(1, 5, size=5)
series1 = pd.Series(arrForSer, ['a','b','c','d','e'])
print(series1)
dictForSer = {'a': 1, 'b': 2, 'c': 3, 'd': 4, 'e': 5}
series2 = pd.Series(dictForSer)
print(series2)
print(series1*series2)
print(series1/series2)
print(series1-series2)
print(series1+series2)
print("-----------------")
arrForDf = np.random.randint(1, 5, size=3)
df1 = pd.DataFrame(arrForDf)
print(df1)
series = pd.Series([1,2,3])
df2 = pd.DataFrame(series)
print(df2)
dictForDf = {0: [0,1,2],
             1: [3,4,5],
             2: [6,7,8]}
df3 = pd.DataFrame(dictForDf)
print(df3)
print("-----------------")
print("-----------------")
print("-----------------")
print(df1*df2)
print(df1/df2)
print(df1-df2)
print(df1+df2)
print("-----------------")
print("-----------------")
fig = plt.figure()   # Создание объекта Figure
print (fig.axes)   # Список текущих областей рисования пуст
print (type(fig))   # тип объекта Figure
plt.scatter(1.0, 1.0)   # scatter - метод для нанесения маркера в точке (1.0, 1.0)

# После нанесения графического элемента в виде маркера
# список текущих областей состоит из одной области
print (fig.axes)

plt.show()
plt.plot([1, 7, 3, 5, 11, 1], [2, 4, 6, 8, 10, 12])
plt.show()
print("-----------------")
print("-----------------")
print("-----------------")
