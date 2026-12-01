
import pandas as pd
import os

# Dataset location (one folder above ml)
file_path = os.path.join("..", "data", "creditcard.csv")

print("Loading Credit Card Fraud Dataset...")

df = pd.read_csv(file_path)

print("\n========== DATASET INFORMATION ==========")

print("\nDataset Shape:")
print(df.shape)

print("\nFirst 5 Rows:")
print(df.head())

print("\nColumn Names:")
print(df.columns.tolist())

print("\nMissing Values:")
print(df.isnull().sum().sum())

print("\nFraud Distribution:")
print(df["Class"].value_counts())

print("\nFraud Percentage:")
print(df["Class"].value_counts(normalize=True) * 100)

print("\n==========================================")
