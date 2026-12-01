

\# BankGuard AI – Banking Fraud Detection System



BankGuard AI is a machine learning-based banking fraud detection system designed to identify potentially fraudulent transactions and help monitor suspicious banking activities.



The project combines a Java Spring Boot web application with a Python machine learning evaluation workflow.



\## Features



\- Banking transaction management

\- Automatic fraud prediction for submitted transactions

\- Transaction search and filtering

\- Fraud alerts dashboard

\- Transaction details

\- Delete transaction functionality

\- CSV export

\- Analytics dashboard with charts

\- Random Forest machine learning models

\- Model evaluation using Precision, Recall, F1-score, PR-AUC and ROC-AUC

\- Confusion matrix and performance visualizations



\## Technologies Used



\### Backend

\- Java

\- Spring Boot

\- Spring Data JPA

\- Hibernate

\- Maven



\### Frontend

\- HTML

\- CSS

\- Bootstrap

\- Thymeleaf

\- JavaScript

\- Chart.js



\### Database

\- MySQL



\### Machine Learning

\- Python

\- Pandas

\- Scikit-learn

\- Random Forest

\- Matplotlib

\- Seaborn

\- Joblib



\## Machine Learning Dataset



The Python machine learning workflow uses the Credit Card Fraud Detection dataset.



Dataset characteristics:



\- Total transactions: 284,807

\- Genuine transactions: 284,315

\- Fraudulent transactions: 492

\- Total features: 30

\- Target column: Class



The dataset contains anonymized PCA-transformed features (V1–V28), transaction time and amount.



Dataset source:

https://www.kaggle.com/datasets/mlg-ulb/creditcardfraud



\## Model Evaluation



The temporal evaluation uses the first 80% of transactions for training and the remaining 20% for testing.



| Metric | Result |

|---|---:|

| Precision | 97.92% |

| Recall | 62.67% |

| F1-score | 76.42% |

| PR-AUC | 79.56% |

| ROC-AUC | 93.15% |



\### Confusion Matrix



| | Predicted Genuine | Predicted Fraud |

|---|---:|---:|

| Actual Genuine | 56,886 | 1 |

| Actual Fraud | 28 | 47 |



These results represent one held-out temporal evaluation and are not a guarantee of real-world performance.



\## Project Structure



```text

frauddetection/

│

├── data/

│   └── creditcard.csv

│

├── ml/

│   ├── inspect\_dataset.py

│   ├── train\_fraud\_model.py

│   ├── validate\_temporal\_model.py

│   ├── model\_evaluation.py

│   ├── plot\_model\_results.py

│   ├── fraud\_detection\_model.pkl

│   ├── fraud\_detection\_temporal\_model.pkl

│   ├── model\_evaluation\_report.csv

│   ├── confusion\_matrix.png

│   ├── fraud\_metrics.png

│   └── class\_distribution.png

│

├── src/

│   └── main/

│

├── pom.xml

└── README.md

```



\## Requirements



\- Java JDK

\- Maven

\- MySQL Server

\- Python 3

\- Required Python libraries



Install Python libraries:



```bash

python -m pip install pandas scikit-learn matplotlib seaborn joblib

```



\## Database Setup



1\. Install and start MySQL Server.

2\. Create a database named:



```sql

CREATE DATABASE banking\_fraud\_detection;

```



3\. Configure your MySQL username and password in `application.properties`.



\## Run the Application



Open a terminal in the project root folder and execute:



```bash

mvn clean spring-boot:run

```



Open your browser:



http://localhost:8080



\## Run Machine Learning Scripts



Open the terminal inside the `ml` folder.



Inspect the dataset:



```bash

python inspect\_dataset.py

```



Train the Random Forest model:



```bash

python train\_fraud\_model.py

```



Train and evaluate the temporal model:



```bash

python validate\_temporal\_model.py

```



Generate the evaluation report:



```bash

python model\_evaluation.py

```



Generate performance charts:



```bash

python plot\_model\_results.py

```



\## Important Model Limitation



The Python Kaggle dataset uses anonymized PCA features, while the existing Java application uses transaction details such as amount, transaction type, merchant category, hour, recent transaction count and international status.



These are separate feature sets. The Python temporal model is currently evaluated independently and is not directly integrated into the Java application's prediction pipeline.



The Java application's existing Weka model is a separate demonstration model. Neither model should be considered production-ready.



\## Future Improvements



\- Integrate a compatible machine learning service.

\- Improve fraud detection using additional real-world datasets.

\- Add user authentication and role-based access.

\- Add automated unit and integration testing.

\- Improve transaction validation and error handling.

\- Deploy the application to a cloud platform.

\- Add advanced fraud monitoring and reporting.



\## Author



Developed as a portfolio project to demonstrate Java backend development, database integration, web development and machine learning.



