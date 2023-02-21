import pandas as pd
import numpy as np
from sklearn.linear_model import LogisticRegression
from sklearn.model_selection import cross_val_score, train_test_split
from sklearn import metrics
import matplotlib.pyplot as plt
import seaborn as sns
from sklearn.tree import DecisionTreeClassifier
import sklearn
from sklearn import svm

from sklearn.ensemble import RandomForestClassifier
from sklearn.datasets import make_classification

from sklearn.feature_selection import VarianceThreshold
from itertools import compress
from sklearn.feature_selection import SelectFromModel
from sklearn.svm import LinearSVC
from sklearn.decomposition import PCA
from sklearn.feature_selection import SelectKBest
from sklearn.feature_selection import chi2
from sklearn.neighbors import KNeighborsClassifier
from sklearn.ensemble import ExtraTreesClassifier
import timeit

#######################################################
################ ОБРАБОТКА ДАННЫХ #####################
#######################################################

# считываем данные
data = pd.read_csv("diabetes.csv")
##data.dropna()
# выводим данные
data.head()
X = data.drop(columns=["Diabetes"])
# Target variable
y = data.Diabetes
#######################################################
################ РАЗДЕЛЕНИЕ ДАННЫХ ####################
#######################################################

# разбиваем выборку на тестовую и отложенную (30%)
# Паоаметр random_state используется в качестве начального значения для генератора чисел random.
# Это гарантирует, что наборы данных train и test не будут изменяться при каждом новом выполнении кода.
# по умолчанию 75% и 25%
X_train, X_valid, y_train, y_valid = train_test_split(X,
                                                      y,
                                                      test_size=0.3,
                                                      random_state=17)


start = timeit.timeit()
print("\nМетод k ближайших соседей")
# строим первую оценку
first_knn = KNeighborsClassifier(
    n_neighbors=10,
    algorithm="auto",
    weights="distance"  # {‘uniform’, ‘distance’} or callable, default=’uniform’
)
# оценка модели с помощью кросс-валидации
print(np.mean(cross_val_score(first_knn, X_train.values, y_train.values, cv=10)))
end = timeit.timeit()
print("time = ", round(end - start, 8))


start = timeit.timeit()

print("\n\n\nУдаление функций с низкой дисперсией")
# если вероятность отклонения от математического ожидания менее 20% (100 - 80),
# то признак можно удалить, так как он почти не меняется,
# т.е. мало влияет на результат
# формула p(1-p), где p - вероятность одинаковых данных
selector = VarianceThreshold(threshold=(.8 * (1 - .8))) #параметр д
# threshold
# Характеристики с дисперсией обучающего набора ниже этого порога
# будут удалены.
# По умолчанию все функции сохраняются с ненулевой дисперсией,
# т.е. Удаляются функции, которые имеют одинаковое значение
# во всех выборках.
selector.fit_transform(X)
selector.get_support()

concol = [column for column in X.columns
          if column not in X.columns[selector.get_support()]]
print("concol", concol)


print("Метод k ближайших соседей")
# строим первую оценку
first_knn = KNeighborsClassifier(
    n_neighbors=10,
    algorithm="auto",
    weights="distance"  # {‘uniform’, ‘distance’} or callable, default=’uniform’
)
# оценка модели с помощью кросс-валидации
print(np.mean(cross_val_score(first_knn, X_train[concol].values, y_train.values, cv=10)))

end = timeit.timeit()
print("time = ", round(end - start, 8))



# Построим график процента отклонения от количества компонент
pca = PCA().fit(X)
plt.figure(figsize=(10, 7))
# pca.explained_variance_ratio_ Процент отклонения, объясняемый
# каждым из выбранных компонентов
plt.plot(np.cumsum(pca.explained_variance_ratio_), color='b', lw=2)
plt.xlabel('Number of components')
plt.ylabel('Total explained variance')
plt.xlim(0, 30)
plt.yticks(np.arange(0, 1.1, 0.1))
plt.axhline(0.9, c='r')
plt.show();


start = timeit.timeit()

# 2 - исходя из построенного графика
pca = PCA(n_components=2)
principalComponents = pca.fit_transform(X)
X_PCA = pd.DataFrame(data=principalComponents)
# print(X_PCA)

X_train, X_valid, y_train, y_valid = train_test_split(X_PCA,
                                                      y,
                                                      test_size=0.3,
                                                      random_state=17
                                                      )

print("Метод k ближайших соседей")
# строим первую оценку
first_knn = KNeighborsClassifier(
    n_neighbors=10,
    algorithm="auto",
    weights="distance"  # {‘uniform’, ‘distance’} or callable, default=’uniform’
)
# оценка модели с помощью кросс-валидации
print(np.mean(cross_val_score(first_knn, X_train.values, y_train.values, cv=10)))

end = timeit.timeit()
print("time = ", round(end - start, 8))
