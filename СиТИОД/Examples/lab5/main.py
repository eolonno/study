import pandas as pd
import numpy as np


# считываем данные
data = pd.read_csv("heart.csv")
data.drop("time", axis=1)
# выводим данные
data.head()
# выводим информацию о данных
data.info()  # можно заметить, что все параметры теперь - числа, кроме Churn

# Формируем вектор меток У
y = data["DEATH_EVENT"].astype("int")
# Формируем массив данных X
X = data.drop("DEATH_EVENT", axis=1)
# проверяем размерность
print("\nРазмерность X.shape, y.shape")
print(X.shape, y.shape)

from sklearn.tree import DecisionTreeClassifier
from sklearn.model_selection import cross_val_score, train_test_split

# разбиваем выборку на тестовую и отложенную (30%)
# Паоаметр random_state используется в качестве начального значения для генератора чисел random.
# Это гарантирует, что наборы данных train и test не будут изменяться при каждом новом выполнении кода.
X_train, X_valid, y_train, y_valid = train_test_split(X, y, test_size=0.3, random_state=17)  # по умолчанию 75% и 25%
# проверяем размерность
print("\nРазмерность X_train.shape, X_valid.shape")
print(X_train.shape, X_valid.shape)

print("\nРазмерность y_train.shape, y_valid.shape")
print(y_train.shape, y_valid.shape)

print("\nДерево решений")
# Строим первое дерево
first_tree = DecisionTreeClassifier(random_state=17)
# оценка модели с помощью кросс-валидации
print(cross_val_score(first_tree, X_train, y_train, cv=5))
# среднее по пяти оценкам
print(np.mean(cross_val_score(first_tree, X_train, y_train, cv=5)))
tree_first_result = np.mean(cross_val_score(first_tree, X_train, y_train, cv=5))

print("\nМетод k ближайших соседей")
# метод k ближайших соседей
from sklearn.neighbors import KNeighborsClassifier

# строим первую оценку
first_knn = KNeighborsClassifier()
# оценка модели с помощью кросс-валидации
print(cross_val_score(first_knn, X_train.values, y_train.values, cv=5))
# среднее по пяти оценкам
print(np.mean(cross_val_score(first_knn, X_train.values, y_train.values, cv=5)))
knn_first_result = np.mean(cross_val_score(first_knn, X_train.values, y_train.values, cv=5))

print("\nУлучшаем модель DT. Настраиваем max_depth для дерева")
# Улучшаем модель DT. Настраиваем max_depth для дерева
from sklearn.model_selection import GridSearchCV

# Устанавливаем параметры дерева
tree_params = {"max_depth": np.arange(1, 11), "max_features": [0.5, 0.7, 1]}
# GridSearchCV оптимизация путем перекрестного поиска по сетке параметров:
tree_grid = GridSearchCV(first_tree, tree_params, cv=5, n_jobs=-1)



# Выводим затраченное время
# % time




# Выполняем прогонку со всеми наборами параметров
tree_grid.fit(X_train, y_train)
# Выводим лучшие параметры для оптимизации
print("Лучшие параметры для оптимизации")
print(tree_grid.best_score_, tree_grid.best_params_)

print("\nУлучшаем модель knn")
# Улучшаем модель knn
# заполняем предлагаемые параметры
knn_params = {"n_neighbors": range(5, 30, 5)}
# производим оценку параметров
knn_grid = GridSearchCV(first_knn, knn_params, cv=5)




# Выводим затраченное время
# % time




# Выполняем прогонку со всеми наборами параметров
knn_grid.fit(X_train.values, y_train.values);
# Выводим лучшие параметры для оптимизации
print("Лучшие параметры для оптимизации")
print(knn_grid.best_score_, knn_grid.best_params_)

print("\nВЫВОД В данном примере лучшие результаты показала модель:")
print("До настройки: ",
      (
          "дерево" if tree_first_result > knn_first_result else "оба метода" if tree_first_result == knn_first_result else "метод ближайших соседей"),
      ", с точностью -",
      (
          tree_first_result if tree_first_result > knn_first_result else tree_first_result if tree_first_result == knn_first_result else knn_first_result))
print("После настройки - ", (
    "дерево" if tree_grid.best_score_ > knn_grid.best_score_ else "оба метода" if tree_grid.best_score_ == knn_grid.best_score_ else "метод ближайших соседей"),
      ", с точностью -",
      (
          tree_grid.best_score_ if tree_grid.best_score_ > knn_grid.best_score_ else tree_grid.best_score_ if tree_grid.best_score_ == knn_grid.best_score_ else knn_grid.best_score_))

# Рассчитаем оценку модели DT на отложенной выборке
# прогноз на отложенной выборке
tree_valid_pred = tree_grid.predict(X_valid)
# первые 50 спрогнозированых меток
print("первые 50 спрогнозированых меток")
print(tree_valid_pred[0:50])
# Доля верных ответов в прогнозах
from sklearn.metrics import accuracy_score

print("Доля верных ответов в прогнозах")
print(accuracy_score(y_valid, tree_valid_pred))
# Матрица ошибок (confusion matrix)
from sklearn.metrics import confusion_matrix

print("Матрица ошибок (confusion matrix)")
print(confusion_matrix(y_valid, tree_valid_pred))


from sklearn.tree import plot_tree
model = DecisionTreeClassifier()
tree = model.fit(X_train, y_train)
plot_tree(tree)
plot_tree.savefig("result.png")
