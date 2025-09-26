package com.example.myfirstapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log; // Import the Log class

public class MainActivity extends AppCompatActivity {

    // -----------------------------------------------------------
    // Method for Addition (Requirement: Create a Method)
    // -----------------------------------------------------------
    private int addNumbers(int num1, int num2) {
        return num1 + num2;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // -----------------------------------------------------------
        // 1. Display a Message in the Log (Requirement: Display a Message)
        // -----------------------------------------------------------
        Log.d("MyTag", "Hello, World!");
        Log.d("MyTag", "--- Java Basics Implementation ---");

        // -----------------------------------------------------------
        // 2. Variables and Control Flow (Requirement: Add Variables and Control Flow)
        // -----------------------------------------------------------
        String personName = "Alex";
        int personAge = 25; // Change this to < 18 to test the minor case

        Log.i("MyTag", "Person: " + personName + ", Age: " + personAge);

        if (personAge >= 18) {
            Log.d("MyTag", personName + " is an adult.");
        } else {
            Log.d("MyTag", personName + " is a minor.");
        }

        // -----------------------------------------------------------
        // 3. Array Example (Requirement: Array Example)
        // -----------------------------------------------------------
        int[] numberArray = new int[]{10, 20, 30, 40, 50}; // Array of 5 integers

        Log.d("MyTag", "Array Elements:");
        // Loop through the array
        for (int i = 0; i < numberArray.length; i++) {
            Log.d("MyTag", "Element at index " + i + ": " + numberArray[i]);
        }

        // -----------------------------------------------------------
        // 4. Calling the Custom Method (Requirement: Call this method in MainActivity)
        // -----------------------------------------------------------
        int a = 15;
        int b = 7;
        int sumResult = addNumbers(a, b);

        Log.d("MyTag", "Method Call: Sum of " + a + " and " + b + " is " + sumResult);
    }
}