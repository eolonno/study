import pandas as pd
import matplotlib.pyplot as plt
import statistics
import seaborn as sns

from random import seed
from random import random
from random import randint

df = pd.read_csv('data.csv')

df["State2"].plot(kind="hist")
plt.axvline(statistics.median(df["State2"]), color='k', linestyle='dashed', linewidth=1)
plt.axvline(statistics.mean(df["State2"]), color='k', linestyle='dashed', linewidth=1)
plt.show()
df["State2"].plot(kind="box")
plt.show()

for _ in range(50):
    row = randint(0, 168)
    df.iat[row, 1] = None


df_drop = df
df_mean = df
df_moda = df
df_previous = df

df["State2"].plot(kind="hist")
plt.axvline(statistics.median(df["State2"]), color='k', linestyle='dashed', linewidth=1)
plt.axvline(statistics.mean(df["State2"]), color='k', linestyle='dashed', linewidth=1)
plt.show()
df["State2"].plot(kind="box")
plt.show()

#пропуски
# 1
df.info()
#2
colours = ['#eeeeee', '#ff0000']
sns.heatmap(df.isnull(), cmap=sns.color_palette(colours))
plt.show()



df.describe()
df.info()



df_drop = df_drop.dropna(axis=0) # удаляет все строки с NaN значениями, при axis=1 - то же со столбцами
df_mean = df_mean.fillna(df.mean()) # заменяет все NaN значения на параметр, указанный в функции
df_previous = df_previous.fillna(value=None,method="ffill") # заменяет NaN значения на предыдущий параметр,
# при method=“bfill" на следующий параметр

df_drop["State2"].plot(kind="hist")
plt.axvline(statistics.median(df_drop["State2"]), color='k', linestyle='dashed', linewidth=1)
plt.axvline(statistics.mean(df_drop["State2"]), color='k', linestyle='dashed', linewidth=1)
plt.show()
df_drop["State2"].plot(kind="box")
plt.show()
df_drop.describe()
df_drop.info()


df_mean["State2"].plot(kind="hist")
plt.axvline(statistics.median(df_mean["State2"]), color='k', linestyle='dashed', linewidth=1)
plt.axvline(statistics.mean(df_mean["State2"]), color='k', linestyle='dashed', linewidth=1)
plt.show()
df_mean["State2"].plot(kind="box")
plt.show()
df_mean.describe()
df_mean.info()

df_previous["State2"].plot(kind="hist")
plt.axvline(statistics.median(df_previous["State2"]), color='k', linestyle='dashed', linewidth=1)
plt.axvline(statistics.mean(df_previous["State2"]), color='k', linestyle='dashed', linewidth=1)
plt.show()
df_previous["State2"].plot(kind="box")
plt.show()
df_previous.describe()
df_previous.info()