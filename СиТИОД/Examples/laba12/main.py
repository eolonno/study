import pandas as pd
import numpy as np
from sklearn.model_selection import cross_val_score, train_test_split
from sklearn import metrics
import matplotlib.pyplot as plt
import seaborn as sns

from sklearn.ensemble import RandomForestClassifier
from sklearn.datasets import make_classification

import timeit

from statsmodels.tsa.statespace.sarimax import SARIMAX
from datetime import datetime
import statsmodels.formula.api as smf
import statsmodels.tsa.api as smt
import statsmodels.api as sm
import scipy.stats as stats
from scipy.optimize import minimize
from itertools import product
from tqdm import tqdm

#######################################################
################ ОБРАБОТКА ДАННЫХ #####################
#######################################################

################ 1-4 ##################################
print("################ 1-4 ##################################")

# считываем данные
data = pd.read_csv("WaterSupplying.csv")

X = data["DATE"]
y = data["Value"]



################ 5 ####################################
print("################ 5 ####################################")

rolling_4 = data.rolling(4  # Size of the moving window
                         ).mean()
plt.plot(X, y)
plt.plot(X, rolling_4)
plt.xlabel('Скользящая средняя по 4 месяцам')
fig = plt.gcf()
fig.set_size_inches(15, 8)
plt.show();

rolling_12 = data.rolling(12  # Size of the moving window
                          ).mean()
plt.plot(X, y)
plt.plot(X, rolling_12)
plt.xlabel('Скользящая средняя по годам')
fig = plt.gcf()
fig.set_size_inches(15, 8)

plt.show();

################ 6-7 ##################################
print("################ 6-7 ##################################")


def tsplot(y, lags=None, figsize=(20, 10), style='bmh'):
    if not isinstance(y, pd.Series):
        y = pd.Series(y)
    with plt.style.context(style):
        fig = plt.figure(figsize=figsize)
        layout = (2, 2)
        ts_ax = plt.subplot2grid(layout, (0, 0), colspan=2)
        acf_ax = plt.subplot2grid(layout, (1, 0))
        pacf_ax = plt.subplot2grid(layout, (1, 1))

        y.plot(ax=ts_ax)
        ts_ax.set_title('Time Series Analysis Plots')
        smt.graphics.plot_acf(y, lags=lags, ax=acf_ax, alpha=0.5)
        smt.graphics.plot_pacf(y, lags=lags, ax=pacf_ax, alpha=0.5)

        print("Критерий Дики-Фуллера: p=%f" % sm.tsa.stattools.adfuller(y)[1])

        plt.tight_layout()
        plt.show()
    return

# дифференцирование
print("дифференцирование")
differencing = data
differencing['Value'] = data['Value'].diff().dropna()
differencing = differencing.dropna()
tsplot(differencing.Value,
       lags=data.Value.count() / 10)

# скользящее среднее по полученным данным
rolling_diff = differencing
rolling_diff['Value'] = differencing['Value'].rolling(12  # Size of the moving window
                                                      ).mean().dropna()
rolling_diff = rolling_diff.dropna()

tsplot(rolling_diff.Value,
       lags=rolling_diff.Value.count() / 10)

################ 8 ####################################
print("################ 8 ####################################")

# Построение модели временного ряда

# Для моделирования будем использовать модель ARIMA, построенную для ряда первых разностей.
# чтобы построить модель нам нужно знать ее порядок, состоящий из 3-х параметров:
# p — порядок компоненты AR
# d — порядок интегрированного ряда
# q — порядок компонетны MA

# Параметр d есть и он равет 1 (сколько раз было применено обычное дифференцирование),
# осталось определить p и q.
# Для их определения нам надо изучить авторкорреляционную(ACF)
# и частично автокорреляционную(PACF) функции для ряда первых разностей.

# ACF поможет нам определить q, т. к. по ее коррелограмме можно определить
# количество автокорреляционных коэффициентов сильно отличных от 0 в модели MA

# PACF поможет нам определить p, т. к. по ее коррелограмме можно определить
# максимальный номер коэффициента сильно отличный от 0 в модели AR.

# Чтобы построить соответствующие коррелограммы, в пакете statsmodels имеются следующие функции: plot_acf() и plot_pacf().
# Они выводят графики ACF и PACF,
# у которых по оси X откладываются номера лагов,
# а по оси Y значения соответствующих функций.
# лагов в функциях и определяет число значимых коэффициентов. Функции выводятся в 2 столбца по всей лабе

order = (1,  # p - порядок AR
         1,  # d - порядок интеграции процесса
         1  # q - порядок MA
         )
# тоже самое для сезонности
seasonal_order = (1,  # P - порядок AR
                  1,  # D - периодичность
                  1,  # Q - порядок MA
                  12  # s - количество периодов в сезоне
                  )

model = SARIMAX(endog=data.Value,
                order=order,
                seasonal_order=seasonal_order
                )
# заполняем модель данными
model_fit = model.fit()
# делаем предсказание моделью
yhat = data.Value
yhat['Value'] = model_fit.predict(start=1, end=len(data.Value))

plt.plot(X, y)
plt.plot(X, yhat.Value)
plt.xlabel('Предсказанная модель')
fig = plt.gcf()
fig.set_size_inches(15, 8)
plt.show();

print("Остатки")
remainders = data
# чтобы индекс начинался с 1, а не с 0
# remainders.index = np.arange(1, len(remainders))
remainders["Value"] = remainders.Value - yhat.Value

plt.plot(X, remainders.Value)
plt.xlabel('Остатки')
fig = plt.gcf()
fig.set_size_inches(15, 8)
plt.show();

print("Среднее отклонение", remainders.Value.mean())
