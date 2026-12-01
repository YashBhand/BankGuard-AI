
import pandas as pd
import joblib
import os

from sklearn.ensemble import RandomForestClassifier
from sklearn.metrics import (
    classification_report,
    confusion_matrix,
    average_precision_score,
    roc_auc_score
)

print("Loading dataset...")

file_path = os.path.join("..", "data", "creditcard.csv")
df = pd.read_csv(file_path)

# Sort transactions by time
df = df.sort_values("Time").reset_index(drop=True)

X = df.drop("Class", axis=1)
y = df["Class"]

# Use the first 80% for training and the remaining 20% for testing
split_index = int(len(df) * 0.80)

X_train = X.iloc[:split_index]
X_test = X.iloc[split_index:]

y_train = y.iloc[:split_index]
y_test = y.iloc[split_index:]

print("\nTraining transactions:", len(X_train))
print("Testing transactions:", len(X_test))
print("Training fraud cases:", int(y_train.sum()))
print("Testing fraud cases:", int(y_test.sum()))

print("\nTraining temporal Random Forest model...")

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

print("\n========== TEMPORAL MODEL RESULTS ==========")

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

joblib.dump(model, "fraud_detection_temporal_model.pkl")

print("\nTemporal model saved successfully!")
print("============================================")
