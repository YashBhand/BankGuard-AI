
package com.banking.frauddetection.ml;

public class MLTestRunner {

    public static void main(String[] args) {

        try {

            FraudDetectionModel model = new FraudDetectionModel();

            model.trainModel();

            System.out.println("\n========== FRAUD PREDICTION TESTS ==========");

            // Normal transaction
            String normalPrediction = model.predictFraud(
                    500,
                    "Debit",
                    "Shopping",
                    10,
                    2,
                    "0"
            );

            System.out.println("\nNormal Transaction:");
            System.out.println("Prediction: " + normalPrediction);

            // Suspicious transaction matching the dataset
            String fraudPrediction = model.predictFraud(
                    90000,
                    "Debit",
                    "Electronics",
                    16,
                    20,
                    "1"
            );

            System.out.println("\nSuspicious Transaction:");
            System.out.println("Prediction: " + fraudPrediction);

            System.out.println("\n============================================");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}
