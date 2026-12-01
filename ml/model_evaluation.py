
import pandas as pd
import joblib
import os

from sklearn.metrics import (
    classification_report,
    confusion_matrix,
    precision_score,
    recall_score,
    f1_score,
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

# Recreate the same temporal test split
split_index = int(len(df) * 0.80)

X_test = X.iloc[split_index:]
y_test = y.iloc[split_index:]

print("\nLoading trained temporal model...")

model = joblib.load("fraud_detection_temporal_model.pkl")

print("\nMaking predictions...")

y_pred = model.predict(X_test)
y_probability = model.predict_proba(X_test)[:, 1]

# Calculate evaluation metrics
precision = precision_score(y_test, y_pred, zero_division=0)
recall = recall_score(y_test, y_pred, zero_division=0)
f1 = f1_score(y_test, y_pred, zero_division=0)
pr_auc = average_precision_score(y_test, y_probability)
roc_auc = roc_auc_score(y_test, y_probability)

matrix = confusion_matrix(y_test, y_pred)
tn, fp, fn, tp = matrix.ravel()

print("\n========== MODEL EVALUATION ==========")

print("Test Transactions:", len(X_test))
print("Fraud Cases:", int(y_test.sum()))
print("Genuine Cases:", int((y_test == 0).sum()))

print("\nPrecision:", round(precision, 6))
print("Recall:", round(recall, 6))
print("F1 Score:", round(f1, 6))
print("PR-AUC:", round(pr_auc, 6))
print("ROC-AUC:", round(roc_auc, 6))

print("\nConfusion Matrix:")
print(matrix)

print("\nTrue Negatives:", tn)
print("False Positives:", fp)
print("False Negatives:", fn)
print("True Positives:", tp)

# Save evaluation results
results = pd.DataFrame([{
    "Test Transactions": len(X_test),
    "Fraud Cases": int(y_test.sum()),
    "Genuine Cases": int((y_test == 0).sum()),
    "Precision": precision,
    "Recall": recall,
    "F1 Score": f1,
    "PR-AUC": pr_auc,
    "ROC-AUC": roc_auc,
    "True Negatives": tn,
    "False Positives": fp,
    "False Negatives": fn,
    "True Positives": tp
}])

results.to_csv("model_evaluation_report.csv", index=False)

print("\nEvaluation report saved successfully!")
print("======================================")
