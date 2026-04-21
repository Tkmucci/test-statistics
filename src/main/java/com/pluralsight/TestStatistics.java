package com.pluralsight;

public class TestStatistics {

    public static void main(String[] args) {

        //Array of test results
        int[] testsResults = {85, 90, 78, 92, 88, 97, 100, 70, 90, 99};

        //variables to store the sum and average of the test results
        int sum = 0;
        int average = 0;


        System.out.println("Test results:");

        //printing out the test results
        //using a for loop to iterate through the array and print each test result
        //this is a simple way to print out the array not using the enhanced for loop

        for (int i = 0; i < testsResults.length; i++) {


            sum += testsResults[i];
            System.out.println(testsResults[i]);


        }

        //calculating the average
        for (int Result : testsResults) {


            sum += Result;

            average = sum / testsResults.length;


        }

        //finding the max value

        int max = testsResults[0];

        for (int Result : testsResults) {

            if (Result > max) {
                max = Result;
            }

        }

        // finding the min value
        int min = testsResults[0];
        for (int Result : testsResults) {

            if (Result < min) {
                min = Result;
            }

        }

        //find the median value
        int median = 0;
        int middle = testsResults.length / 2;

        if (testsResults.length % 2 == 0) {
            median = (testsResults[middle - 1] + testsResults[middle]) / 2;
        } else {
            median = testsResults[middle];
        }

        //printing out my results
        System.out.println("\nAverage test result: " + average);
        System.out.println("Max test result: " + max);
        System.out.println("Min test result: " + min);
        System.out.println("Median test result: " + median);

    }


}
