import pandas as pd
import matplotlib.pyplot as plt
import statistics
import seaborn as sns

from random import seed
from random import random
from random import randint

df = pd.read_csv('data.csv')

df["volume"].plot(kind="hist")
plt.axvline(statistics.median(df["volume"]), color='k', linestyle='dashed', linewidth=1)
plt.axvline(statistics.mean(df["volume"]), color='k', linestyle='dashed', linewidth=1)
plt.show()
df["volume"].plot(kind="box")
plt.show()

for _ in range(50):
    row = randint(1, 168)
    df.iat[row, 1] = None


df_drop = df
df_mean = df
df_moda = df
df_previous = df

df["volume"].plot(kind="hist")
plt.axvline(statistics.median(df["volume"]), color='k', linestyle='dashed', linewidth=1)
plt.axvline(statistics.mean(df["volume"]), color='k', linestyle='dashed', linewidth=1)
plt.show()
df["volume"].plot(kind="box")
plt.show()

#пропуски
# 1
df.info()
#2
colours = ['#eeeeee', '#ff0000']
sns.heatmap(df.isnull(), cmap=sns.color_palette(colours))
plt.show()



df.info()



df_drop = df_drop.dropna(axis=0) # удаляет все строки с NaN значениями,
df_mean = df_mean.fillna(df.mean()) # заменяет все NaN значения на параметр, указанный в функции
df_previous = df_previous.fillna(value=None,method="ffill") # заменяет NaN значения на предыдущий параметр,
# при method=“bfill" на следующий параметр

df_drop["volume"].plot(kind="hist")
plt.axvline(statistics.median(df_drop["volume"]), color='k', linestyle='dashed', linewidth=1)
plt.axvline(statistics.mean(df_drop["volume"]), color='k', linestyle='dashed', linewidth=1)
plt.show()
df_drop["volume"].plot(kind="box")
plt.show()
df_drop.describe()
df_drop.info()


df_mean["volume"].plot(kind="hist")
plt.axvline(statistics.median(df_mean["volume"]), color='k', linestyle='dashed', linewidth=1)
plt.axvline(statistics.mean(df_mean["volume"]), color='k', linestyle='dashed', linewidth=1)
plt.show()
df_mean["volume"].plot(kind="box")
plt.show()
df_mean.describe()
df_mean.info()

df_previous["volume"].plot(kind="hist")
plt.axvline(statistics.median(df_previous["volume"]), color='k', linestyle='dashed', linewidth=1)
plt.axvline(statistics.mean(df_previous["volume"]), color='k', linestyle='dashed', linewidth=1)
plt.show()
df_previous["volume"].plot(kind="box")
plt.show()
df_previous.describe()
df_previous.info()