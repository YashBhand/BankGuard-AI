# BankGuard AI – Banking Fraud Detection System

**An intelligent banking fraud detection web application powered by Machine Learning.**

BankGuard AI is a web-based banking fraud detection system designed to identify potentially suspicious transactions, monitor banking activities, and provide fraud alerts.

The project combines a Java Spring Boot application with a separate Python machine-learning evaluation workflow.

## Live Demo

**Live Application:** https://bankguard-ai-o5j8.onrender.com

**GitHub Repository:** https://github.com/YashBhand/BankGuard-AI

> Note: The application is hosted on Render's free tier. After a period of inactivity, the first request may take some time while the service starts.

## Features

- Banking transaction management
- Automatic fraud prediction for submitted transactions
- Transaction search and filtering
- Fraud alerts dashboard
- Transaction details
- Transaction deletion with confirmation
- CSV transaction export
- Analytics dashboard with interactive charts
- Normal and potential fraud transaction classification
- Random Forest machine-learning models
- Model evaluation and performance visualizations

## Screenshots and Application Modules

The application includes:

- Dashboard – transaction statistics and summaries
- Add Transaction – submit banking transactions for analysis
- All Transactions – view and filter transaction records
- Fraud Alerts – monitor transactions flagged as potentially fraudulent
- Analytics & Reports – visualize transaction activity and fraud statistics

## Technologies Used

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven

### Frontend
- HTML5
- CSS3
- Bootstrap
- Thymeleaf
- JavaScript
- Chart.js

### Database
- MySQL
- TiDB Cloud

### Machine Learning
- Weka
- Random Forest
- Python
- Pandas
- Scikit-learn
- Matplotlib
- Seaborn
- Joblib

### Deployment and Development Tools
- Git
- GitHub
- Docker
- Render
- TiDB Cloud

## Machine Learning Dataset

The independent Python machine-learning workflow uses the Credit Card Fraud Detection dataset.

**Dataset characteristics:**

| Description | Value |
|---|---:|
| Total transactions | 284,807 |
| Genuine transactions | 284,315 |
| Fraudulent transactions | 492 |
| Total features | 30 |
| Target column | Class |

The dataset contains anonymized PCA-transformed features (V1–V28), transaction time, and transaction amount.

**Dataset source:**  
https://www.kaggle.com/datasets/mlg-ulb/creditcardfraud

The original dataset is not included in this repository. Download it separately from Kaggle.

## Python Model Evaluation

The temporal evaluation uses the first 80% of transactions for training and the remaining 20% for testing.

### Evaluation Metrics

| Metric | Result |
|---|---:|
| Precision | 97.92% |
| Recall | 62.67% |
| F1-score | 76.42% |
| PR-AUC | 79.56% |
| ROC-AUC | 93.15% |

### Confusion Matrix

| | Predicted Genuine | Predicted Fraud |
|---|---:|---:|
| Actual Genuine | 56,886 | 1 |
| Actual Fraud | 28 | 47 |

These results represent one held-out temporal evaluation and are not a guarantee of real-world performance.

## Project Structure

```text
frauddetection/
│
├── ml/
│   ├── inspect_dataset.py
│   ├── train_fraud_model.py
│   ├── validate_temporal_model.py
│   ├── model_evaluation.py
│   ├── plot_model_results.py
│   ├── fraud_detection_model.pkl
│   ├── fraud_detection_temporal_model.pkl
│   ├── model_evaluation_report.csv
│   ├── confusion_matrix.png
│   ├── fraud_metrics.png
│   └── class_distribution.png
│
├── src/
│   └── main/
│       ├── java/
│       └── resources/
│
├── Dockerfile
├── pom.xml
├── README.md
└── .gitignore
```

## Requirements

To run the Java application locally:

- Java JDK 21 or later
- Maven
- MySQL-compatible database

For the Python machine-learning workflow:

- Python 3
- Required Python libraries

Install the Python dependencies:

```bash
python -m pip install pandas scikit-learn matplotlib seaborn joblib
```

## Database Configuration

The application uses environment variables for database credentials.

Configure the following variables before running the application:

```text
DB_URL=your_database_connection_url
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password
```

For a local MySQL installation, create the database:

```sql
CREATE DATABASE banking_fraud_detection;
```

Never commit actual database passwords, API keys, or other sensitive credentials to GitHub.

## Run the Application Locally

Clone the repository:

```bash
git clone https://github.com/YashBhand/BankGuard-AI.git
```

Navigate to the project directory:

```bash
cd BankGuard-AI
```

Build the application:

```bash
mvn clean package -DskipTests
```

Run the application:

```bash
mvn spring-boot:run
```

Open your browser:

```text
http://localhost:8080
```

Make sure the required database environment variables are configured before starting the application.

## Run the Python Machine-Learning Workflow

Download the Kaggle dataset and place `creditcard.csv` in the project's `data/` directory.

Run the following commands from the project root.

Inspect the dataset:

```bash
python ml/inspect_dataset.py
```

Train the Random Forest model:

```bash
python ml/train_fraud_model.py
```

Train and evaluate the temporal model:

```bash
python ml/validate_temporal_model.py
```

Generate the evaluation report:

```bash
python ml/model_evaluation.py
```

Generate performance charts:

```bash
python ml/plot_model_results.py
```

## Deployment

The web application is deployed using:

- **Render:** Hosts the Spring Boot application using Docker.
- **TiDB Cloud:** Provides the cloud-hosted MySQL-compatible database.
- **GitHub:** Stores the project's source code and version history.

The application uses environment variables to configure its cloud database connection securely.

## Important Machine-Learning Limitations

The Python Kaggle dataset uses anonymized PCA features, while the Java application uses transaction details such as:

- Transaction amount
- Transaction type
- Merchant category
- Hour of transaction
- Recent transaction count
- International transaction status

These are separate feature sets.

The Python temporal model is evaluated independently and is not directly integrated into the Java application's prediction pipeline.

The Java application's Weka Random Forest model is a separate demonstration model trained using a small synthetic dataset.

Neither model should be considered production-ready or used as the sole basis for real banking decisions.

A potential fraud classification indicates that a transaction requires further review; it does not establish that fraud has occurred.

## Future Improvements

- Integrate a more robust machine-learning service.
- Improve fraud detection using larger and more representative datasets.
- Add user authentication and role-based access control.
- Implement automated unit and integration testing.
- Improve transaction validation and error handling.
- Enhance model monitoring and evaluation.
- Add advanced fraud investigation and reporting features.

## Author

Developed as a portfolio project to demonstrate skills in Java backend development, Spring Boot, database integration, web application development, Docker deployment, and machine learning.

**Project:** BankGuard AI – Banking Fraud Detection System