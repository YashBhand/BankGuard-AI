
import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns
import os

from sklearn.metrics import confusion_matrix

print("Loading dataset and model results...")

# Load evaluation report
results = pd.read_csv("model_evaluation_report.csv")

# Display evaluation metrics
print("\n========== MODEL PERFORMANCE ==========")
print(results.T)
print("========================================")

# Read confusion matrix values from the report
tn = int(results.loc[0, "True Negatives"])
fp = int(results.loc[0, "False Positives"])
fn = int(results.loc[0, "False Negatives"])
tp = int(results.loc[0, "True Positives"])

matrix = [[tn, fp], [fn, tp]]

# 1. Confusion Matrix
plt.figure(figsize=(7, 5))

sns.heatmap(
    matrix,
    annot=True,
    fmt="d",
    cmap="Blues",
    xticklabels=["Genuine", "Fraud"],
    yticklabels=["Genuine", "Fraud"]
)

plt.title("Fraud Detection - Confusion Matrix")
plt.xlabel("Predicted Label")
plt.ylabel("Actual Label")
plt.tight_layout()
plt.savefig("confusion_matrix.png", dpi=300)
plt.close()

# 2. Fraud Detection Metrics
metrics = {
    "Precision": results.loc[0, "Precision"],
    "Recall": results.loc[0, "Recall"],
    "F1 Score": results.loc[0, "F1 Score"],
    "PR-AUC": results.loc[0, "PR-AUC"],
    "ROC-AUC": results.loc[0, "ROC-AUC"]
}

plt.figure(figsize=(9, 5))

plt.bar(metrics.keys(), metrics.values())

plt.title("Fraud Detection Model Performance")
plt.ylabel("Score")
plt.ylim(0, 1.05)
plt.xticks(rotation=15)
plt.tight_layout()
plt.savefig("fraud_metrics.png", dpi=300)
plt.close()

# 3. Dataset Class Distribution
file_path = os.path.join("..", "data", "creditcard.csv")
df = pd.read_csv(file_path)

class_counts = df["Class"].value_counts().sort_index()

plt.figure(figsize=(7, 5))

plt.bar(
    ["Genuine", "Fraud"],
    [class_counts.get(0, 0), class_counts.get(1, 0)]
)

plt.title("Credit Card Transaction Class Distribution")
plt.ylabel("Number of Transactions")
plt.tight_layout()
plt.savefig("class_distribution.png", dpi=300)
plt.close()

print("\nAll charts generated successfully!")
print("Saved: confusion_matrix.png")
print("Saved: fraud_metrics.png")
print("Saved: class_distribution.png")
