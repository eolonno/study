import pandas as pd
import numpy as np
from sklearn.linear_model import LogisticRegression
from sklearn.model_selection import cross_val_score, train_test_split
from sklearn import metrics
import matplotlib.pyplot as plt
import seaborn as sns

import sklearn
from sklearn import svm

from sklearn.ensemble import RandomForestClassifier
from sklearn.datasets import make_classification

#######################################################
################ ОБРАБОТКА ДАННЫХ #####################
#######################################################

# считываем данные
data = pd.read_csv("heart.csv")
data.dropna()
# выводим данные
data.head()


# выбираем исследуемые столбцы
# split dataset in features and target variable
feature_cols = ['age', 'anaemia', 'creatinine_phosphokinase', 'diabetes', 'ejection_fraction', 'high_blood_pressure', 'platelets','serum_creatinine','serum_sodium','sex','smoking','time']
# Features
X = data[feature_cols]
# Target variable
y = data.DEATH_EVENT

#######################################################
################ МОДЕЛИ ИЗ 5 ЛАБЫ #####################
#######################################################

from sklearn.tree import DecisionTreeClassifier
from sklearn.model_selection import cross_val_score, train_test_split

# разбиваем выборку на тестовую и отложенную (30%)
# Паоаметр random_state используется в качестве начального значения для генератора чисел random.
# Это гарантирует, что наборы данных train и test не будут изменяться при каждом новом выполнении кода.
# по умолчанию 75% и 25%
X_train, X_valid, y_train, y_valid = train_test_split(X,
                                                      y,
                                                      test_size=0.3,
                                                      random_state=17)
#######################################################
################ ДЕРЕВО РЕШЕНИЙ #######################
#######################################################
print("\nДерево решений")
# Строим первое дерево
first_tree = DecisionTreeClassifier(
    criterion="entropy",
    splitter="best",
    max_depth=50,
    min_samples_split=2,
    min_samples_leaf=2,
    max_features="log2",
    random_state=17,
    #     max_leaf_nodes = None
)
first_tree.fit(X_train, y_train)
# оценка модели с помощью кросс-валидации
print(cross_val_score(first_tree, X_train, y_train, cv=10))
# среднее по пяти оценкам
print(np.mean(cross_val_score(first_tree, X_train, y_train, cv=10)))
tree_first_result = np.mean(cross_val_score(first_tree, X_train, y_train, cv=10))

#######################################################
################ МЕТОД KNN ############################
#######################################################
print("\nМетод k ближайших соседей")
# метод k ближайших соседей
from sklearn.neighbors import KNeighborsClassifier

# строим первую оценку
first_knn = KNeighborsClassifier(
    n_neighbors=10,
    algorithm="auto",
    weights="distance"  # {‘uniform’, ‘distance’} or callable, default=’uniform’
)
# оценка модели с помощью кросс-валидации
print(cross_val_score(first_knn, X_train.values, y_train.values, cv=10))
# среднее по пяти оценкам
print(np.mean(cross_val_score(first_knn, X_train.values, y_train.values, cv=10)))
knn_first_result = np.mean(cross_val_score(first_knn, X_train.values, y_train.values, cv=10))

#######################################################
################ УЛУЧШЕНИЕ ДЕРЕВА РЕШЕНИЙ #############
#######################################################
print("\nУлучшаем модель DT. Настраиваем max_depth для дерева")
# Улучшаем модель DT. Настраиваем max_depth для дерева
from sklearn.model_selection import GridSearchCV

# Устанавливаем параметры дерева
tree_params = {"max_depth": np.arange(1, 11), "max_features": [0.5, 0.7, 1]}
# GridSearchCV оптимизация путем перекрестного поиска по сетке параметров:
tree_grid = GridSearchCV(first_tree, tree_params, cv=5, n_jobs=-1)
# Выводим затраченное время


# Выполняем прогонку со всеми наборами параметров
tree_grid.fit(X_train, y_train)
# Выводим лучшие параметры для оптимизации
print("Лучшие параметры для оптимизации")
print(tree_grid.best_score_, tree_grid.best_params_)

#######################################################
################ УЛУЧШЕНИЕ KNN ########################
#######################################################
print("\nУлучшаем модель knn")
# Улучшаем модель knn
# заполняем предлагаемые параметры
knn_params = {"n_neighbors": range(5, 30, 5)}
# производим оценку параметров
knn_grid = GridSearchCV(first_knn, knn_params, cv=5)
# Выводим затраченное время


# Выполняем прогонку со всеми наборами параметров
knn_grid.fit(X_train.values, y_train.values);
# Выводим лучшие параметры для оптимизации
print("Лучшие параметры для оптимизации")
print(knn_grid.best_score_, knn_grid.best_params_)


#######################################################
################ УЛУЧШЕННАЯ ЛОГИСТИЧЕСКАЯ РЕГРЕССИЯ ###
#######################################################

# Можно улучшить свою модель, задав разные параметры. Например, С сила регуляризации=10.0, вместо значения по умолчанию 1.0:
logreg = LogisticRegression(C=10.1,
                            max_iter=1500,
                            random_state=0
                            )
logreg.fit(X, y)



#######################################################
################ ОБРАБОТКА НОВОЙ МОДЕЛИ ###############
#######################################################
print('\n\n\nНовая модель')

model = RandomForestClassifier(n_estimators=10,  # Чем больше деревьев, тем лучше качество,
                               # но время настройки и работы RF также пропорционально увеличиваются
                               criterion='gini',
                               max_depth=None,  # Xем меньше глубина, тем быстрее строится и работает RF.
                               # При увеличении глубины резко возрастает качество на обучении,
                               # но и на контроле оно, как правило, увеличивается.
                               # Рекомендуется использовать максимальную глубину.
                               min_samples_split=2,
                               min_samples_leaf=1,
                               min_weight_fraction_leaf=0.0,
                               max_features='auto',  # При увеличении max_features увеличивается время построения леса,
                               # а деревья становятся «более однообразными»
                               max_leaf_nodes=None,
                               bootstrap=True,
                               oob_score=False,
                               n_jobs=-1,  # Используем максимальное количество процессоров для обучения
                               verbose=0,
                               warm_start=False,
                               class_weight=None,
                               random_state=0)
model.fit(X, y)
# print("Предсказание модели на тестовых данных")
# print(model.predict(X_test))

#######################################################
################ КРИВЫЕ ОБУЧЕНИЯ ######################
#######################################################
plt.cla()
print("\n\n\n\n################################# Decision Tree")
train_sizes_absarray, \
train_scoresarray, \
test_scoresarray = sklearn.model_selection.learning_curve(first_tree,
                                                          X,
                                                          y)

plt.plot(train_sizes_absarray,
         train_scoresarray)
plt.plot(train_sizes_absarray,
         test_scoresarray)

print("train_sizes_absarray", train_sizes_absarray)
print("train_scoresarray", train_scoresarray)
print("test_scoresarray", test_scoresarray)

plt.legend(loc=4)
plt.show()

plt.cla()
print("\n\n\n\n################################# KNN")
train_sizes_absarray, \
train_scoresarray, \
test_scoresarray = sklearn.model_selection.learning_curve(knn_grid,
                                                          X,
                                                          y)

plt.plot(train_sizes_absarray,
         train_scoresarray)
plt.plot(train_sizes_absarray,
         test_scoresarray)

print("train_sizes_absarray", train_sizes_absarray)
print("train_scoresarray", train_scoresarray)
print("test_scoresarray", test_scoresarray)

plt.legend(loc=4)
plt.show()

plt.cla()
print("\n\n\n\n################################# Logistic Regression")
train_sizes_absarray, \
train_scoresarray, \
test_scoresarray = sklearn.model_selection.learning_curve(logreg,
                                                          X,
                                                          y)

plt.plot(train_sizes_absarray,
         train_scoresarray)
plt.plot(train_sizes_absarray,
         test_scoresarray)

print("train_sizes_absarray", train_sizes_absarray)
print("train_scoresarray", train_scoresarray)
print("test_scoresarray", test_scoresarray)

plt.legend(loc=4)
plt.show()

plt.cla()
print("\n\n\n\n################################# Random Forest")
train_sizes_absarray, \
train_scoresarray, \
test_scoresarray = sklearn.model_selection.learning_curve(model,
                                                          X,
                                                          y)

plt.plot(train_sizes_absarray,
         train_scoresarray)
plt.plot(train_sizes_absarray,
         test_scoresarray)

print("train_sizes_absarray", train_sizes_absarray)
print("train_scoresarray", train_scoresarray)
print("test_scoresarray", test_scoresarray)

plt.legend(loc=4)
plt.show()
