import pandas as pd
import numpy as np
from sklearn.linear_model import LogisticRegression
from sklearn.model_selection import cross_val_score, train_test_split
from sklearn import metrics
import matplotlib.pyplot as plt
import seaborn as sns

import sklearn
from sklearn import svm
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
# split X and y into training and testing sets
X_train, X_test, y_train, y_test = train_test_split(X,
                                                    y,
                                                    test_size=0.25,
                                                    random_state=0)
C = 1.0  # SVM regularization parameter

##### Linear
svc = svm.SVC(kernel='linear',
              C=C,
              max_iter=100000).fit(X,
                                   y)
y_pred = svc.predict(X_test)
confusion_matrix = metrics.confusion_matrix(y_test,
                                            y_pred)
print("\n----------Linear")
print(confusion_matrix)
print(svc.score(X,
                y)
      )

#### Radial Basis Function
rbf_svc = svm.SVC(kernel='rbf',
                  gamma=0.7,
                  C=C,
                  max_iter=100000).fit(X,
                                       y)
y_pred = rbf_svc.predict(X_test)
confusion_matrix = metrics.confusion_matrix(y_test,
                                            y_pred)
print("\n----------Radial Basis Function")
print(confusion_matrix)
print(rbf_svc.score(X,
                    y)
      )

#### Polynomical
poly_svc = svm.SVC(kernel='poly',
                   degree=5,
                   C=C,
                   max_iter=100000).fit(X,
                                        y)
y_pred = poly_svc.predict(X_test)
confusion_matrix = metrics.confusion_matrix(y_test,
                                            y_pred)
print("\n----------Polynomical")
print(confusion_matrix)
print(poly_svc.score(X,
                     y)
      )











