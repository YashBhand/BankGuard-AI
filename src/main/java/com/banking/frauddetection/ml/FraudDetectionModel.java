
package com.banking.frauddetection.ml;

import weka.classifiers.trees.RandomForest;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.ArffLoader;

import java.io.File;

public class FraudDetectionModel {

    private RandomForest randomForest;
    private Instances dataset;

    // Train the Random Forest model
    public void trainModel() throws Exception {

        ArffLoader loader = new ArffLoader();

        loader.setFile(new File(
                "src/main/resources/dataset/transactions.arff"
        ));

        dataset = loader.getDataSet();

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

        // Create a new transaction instance
        Instance newTransaction =
                new DenseInstance(dataset.numAttributes());

        newTransaction.setDataset(dataset);

        // Set transaction details
        newTransaction.setValue(0, amount);
        newTransaction.setValue(1, transactionType);
        newTransaction.setValue(2, merchantCategory);
        newTransaction.setValue(3, hourOfDay);
        newTransaction.setValue(4, transactionsLast24h);
        newTransaction.setValue(5, isInternational);

        // Mark fraud class as unknown for prediction
        newTransaction.setMissing(dataset.classIndex());

        // Get prediction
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
