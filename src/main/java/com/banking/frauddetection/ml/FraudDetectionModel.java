
package com.banking.frauddetection.ml;

import weka.classifiers.trees.RandomForest;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.ArffLoader;

import java.io.InputStream;

public class FraudDetectionModel {

    private RandomForest randomForest;
    private Instances dataset;

    // Train the Random Forest model
    public void trainModel() throws Exception {

        ArffLoader loader = new ArffLoader();

        // Load the ARFF dataset from the application classpath.
        // This works both locally and inside the deployed JAR.
        try (InputStream inputStream =
                     getClass().getResourceAsStream(
                             "/dataset/transactions.arff")) {

            if (inputStream == null) {
                throw new IllegalStateException(
                        "Training dataset not found: /dataset/transactions.arff"
                );
            }

            loader.setSource(inputStream);
            dataset = loader.getDataSet();
        }

        if (dataset == null || dataset.numInstances() == 0) {
            throw new IllegalStateException(
                    "Training dataset is empty or could not be loaded."
            );
        }

        dataset.setClassIndex(dataset.numAttributes() - 1);

        randomForest = new RandomForest();

        randomForest.setNumIterations(100);

        randomForest.buildClassifier(dataset);

        System.out.println("Fraud Detection Model Trained Successfully!");
        System.out.println("Total Training Records: " + dataset.numInstances());
        System.out.println("Total Features: " + (dataset.numAttributes() - 1));
        System.out.println("Algorithm: Random Forest");
    }

    // Predict whether a transaction is fraudulent
    public String predictFraud(
            double amount,
            String transactionType,
            String merchantCategory,
            double hourOfDay,
            double transactionsLast24h,
            String isInternational
    ) throws Exception {

        Instance newTransaction =
                new DenseInstance(dataset.numAttributes());

        newTransaction.setDataset(dataset);

        newTransaction.setValue(0, amount);
        newTransaction.setValue(1, transactionType);
        newTransaction.setValue(2, merchantCategory);
        newTransaction.setValue(3, hourOfDay);
        newTransaction.setValue(4, transactionsLast24h);
        newTransaction.setValue(5, isInternational);

        newTransaction.setMissing(dataset.classIndex());

        double prediction =
                randomForest.classifyInstance(newTransaction);

        return dataset.classAttribute().value((int) prediction);
    }

    public RandomForest getModel() {
        return randomForest;
    }

    public Instances getDataset() {
        return dataset;
    }
}
