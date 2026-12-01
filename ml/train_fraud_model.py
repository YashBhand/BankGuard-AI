
import pandas as pd
import joblib
import os

from sklearn.model_selection import train_test_split
from sklearn.ensemble import RandomForestClassifier
from sklearn.metrics import (
    classification_report,
    confusion_matrix,
    average_precision_score,
    roc_auc_score
)

print("Loading dataset...")

# Load dataset from the main project's data folder
file_path = os.path.join("..", "data", "creditcard.csv")
df = pd.read_csv(file_path)

X = df.drop("Class", axis=1)
y = df["Class"]

X_train, X_test, y_train, y_test = train_test_split(
    X,
    y,
    test_size=0.20,
    random_state=42,
    stratify=y
)

print("\nTraining Random Forest model...")

model = RandomForestClassifier(
    n_estimators=100,
    class_weight="balanced",
    random_state=42,
    n_jobs=-1
)

model.fit(X_train, y_train)

print("\nEvaluating model...")

y_pred = model.predict(X_test)
y_probability = model.predict_proba(X_test)[:, 1]

print("\n========== MODEL RESULTS ==========")

print("\nClassification Report:")
print(classification_report(
    y_test,
    y_pred,
    target_names=["Genuine", "Fraud"],
    zero_division=0
))

print("\nConfusion Matrix:")
print(confusion_matrix(y_test, y_pred))

print("\nPR-AUC (Average Precision):")
print(average_precision_score(y_test, y_probability))

print("\nROC-AUC:")
print(roc_auc_score(y_test, y_probability))

joblib.dump(model, "fraud_detection_model.pkl")

print("\nModel saved successfully!")
print("===================================")
