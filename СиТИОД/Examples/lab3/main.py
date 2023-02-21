import pandas as pd
import matplotlib.pyplot as plt
import numpy as np
import statistics as st
import seaborn as sns # библиотека для создания статистических графиков на Python

df=pd.read_csv("UKyear.csv", index_col='Date')
del df['Chrome']
del df['Safari']
print("----------------------------------------")
print(df)
print("----------------------------------------")
print(df.iloc[6])
print("----------------------------------------")
ser=pd.Series(df.iloc[6])
print("----------------------------------------")
print(df.iloc[0].values)
print("----------------------------------------")
print(df.iloc[0].keys())
print("----------------------------------------")
fig, axs = plt.subplots()

sns.histplot(ser.values,bins=10) #выбор ширины ячейки

axs.vlines(x=sum(ser.values)/len(ser.values),ymin=0,ymax=len(ser),linestyle='solid',color = 'LimeGreen') #vline(x, ymin, ymax, цвета, стили строк)
axs.vlines(x=st.median(ser.values), ymin=0, ymax=len(ser), linestyle='dotted', color = 'MediumBlue')
plt.show()

fig, axs = plt.subplots()
axs.boxplot(ser.values)

article_read=ser.describe()
print("----------------------------------------")
print(article_read)
plt.show()


