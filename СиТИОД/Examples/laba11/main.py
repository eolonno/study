
import pandas as pd
import numpy as np
from sklearn.linear_model import LogisticRegression
from sklearn.model_selection import cross_val_score, train_test_split
from sklearn import metrics
import matplotlib.pyplot as plt
import seaborn as sns

# считываем данные
data = pd.read_csv("heart.csv")
data.dropna()
# выводим данные
data.head()


# выводим информацию о данных
data.info()  # можно заметить, что все параметры теперь - числа, кроме DEATH_EVENT

# Формируем вектор меток У
y = data["DEATH_EVENT"].astype("int")
# Формируем массив данных X
X = data.drop("DEATH_EVENT", axis=1)
# проверяем размерность
print("\nРазмерность X.shape, y.shape")
print(X.shape, y.shape)


data.head()


# выбираем исследуемые столбцы
# split dataset in features and target variable
feature_cols = ['age', 'anaemia', 'creatinine_phosphokinase', 'diabetes', 'ejection_fraction', 'high_blood_pressure', 'platelets','serum_creatinine','serum_sodium','sex','smoking','time']
    # Features
X = data[feature_cols]
# Target variable
y = data.DEATH_EVENT
# split X and y into training and testing sets
X_train, X_test, y_train, y_test = train_test_split(X,
                                                    y,
                                                    test_size=0.25,
                                                    random_state=0)

# instantiate the model (using the default parameters)
# выставляем max_iter так, чтобы охватывало набор данных, иначе - ошибка
logreg = LogisticRegression(max_iter=1500)

# fit the model with data
logreg.fit(X_train, y_train)
print("Средняя точность", logreg.score(X, y))

# calculate the predicted values
y_pred = logreg.predict(X_test)
# Вычислим confusion matrix (матрицу ошибок)

cnf_matrix = metrics.confusion_matrix(y_test, y_pred)
# Визуализацируем матрицу ошибок при помощи тепловой карты
# name  of classes
class_names = [0, 1]
fig, ax = plt.subplots()
tick_marks = np.arange(len(class_names))
plt.xticks(tick_marks, class_names)
plt.yticks(tick_marks, class_names)

# create heatmap
sns.heatmap(pd.DataFrame(cnf_matrix),
            annot=True,
            cmap="YlGnBu",
            fmt='g')
ax.xaxis.set_label_position("top")
plt.tight_layout()
plt.title('Confusion matrix',
          y=1.1)
plt.ylabel('Actual label')
plt.xlabel('Predicted label')
plt.show()

# Метрики оценки матрицы сопряженности
# Оценим модель, используя такие метрики оценки модели, как правильность, точность и чувствительность.
print("Accuracy:", metrics.accuracy_score(y_test,
                                          y_pred))
print("Precision:", metrics.precision_score(y_test,
                                            y_pred,
                                            average='weighted',
                                            labels=np.unique(y_pred)))
print("Recall:", metrics.recall_score(y_test,
                                      y_pred,
                                      average='weighted',
                                      labels=np.unique(y_pred)))
# Accuracy - доля правильно классифицированных объектов ( 80% считается хорошей точностью).
# Precision - это точность, т. е. насколько точна модель. Другими словами, можно сказать, когда модель делает прогноз, как часто он оказывается верным.
# Recall - чувствительность (доля истинно положительных примеров), если в наборе тестов есть пациенты с диабетом, то модель логистической регрессии может идентифицировать его в 58% случаев.

# Кривая ROC
# ROC кривая представляет собой график зависимости истинно положительных результатов от ложноположительных. Он показывает компромисс между чувствительностью и специфичностью.
y_pred_proba = logreg.predict_proba(X_test)[::, 1]
fpr, tpr, _ = metrics.roc_curve(y_test,
                                y_pred_proba)
auc = metrics.roc_auc_score(y_test, y_pred_proba)
plt.plot(fpr, tpr, label="data 1, auc=" + str(auc))
plt.legend(loc=4)
plt.show()

# Оценка AUC=1 представляет собой идеальный классификатор, а 0,5 представляет собой бесполезный классификатор.


print("\n\n\nУлучшенная модель")

# Можно улучшить свою модель, задав разные параметры. Например, С сила регуляризации=10.0, вместо значения по умолчанию 1.0:
model = LogisticRegression(C=5.0,
                           max_iter=1500,
                           random_state=0
                           )
model.fit(X, y)
LogisticRegression(C=5.0,
                   max_iter=1500,
                   random_state=0
                   )
# Возвращает среднюю точность для заданных тестовых данных и меток.
print("Средняя точность", model.score(X, y))

y_pred = model.predict(X_test)

# Оценим улучшенную модель, вычислив соответствующие метрики
print("Accuracy:", metrics.accuracy_score(y_test,
                                          y_pred))
print("Precision:", metrics.precision_score(y_test,
                                            y_pred,
                                            average='weighted',
                                            labels=np.unique(y_pred)))
print("Recall:", metrics.recall_score(y_test,
                                      y_pred,
                                      average='weighted',
                                      labels=np.unique(y_pred)))

print("стандартное отклонение y", model.intercept_)
print("коэффициенты параметров x модели ", model.coef_)

