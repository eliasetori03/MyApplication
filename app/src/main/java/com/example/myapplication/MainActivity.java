package com.example.myfirstapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;

public class MainActivity extends AppCompatActivity {

    // The onCreate method runs when the activity is first created
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Display a Message (Objective: Log.d)
        // This message will appear in the Logcat window when the app starts.
        Log.d("MyTag", "Hello, World!");
        Log.d("MyTag", "--- Java Basics Lab Start ---");

        // ---

        // 2. Add Variables and Control Flow (Objective: Variables & if-else)
        String name = "Alex";
        int age = 22; // Change this to 17 to test the "minor" output

        Log.d("MyTag", "Checking age for: " + name + " (Age: " + age + ")");

        if (age >= 18) {
            Log.d("MyTag", name + " is an adult.");
        } else {
            Log.d("MyTag", name + " is a minor.");
        }

        // ---

        // 3. Array Example (Objective: Array and Loop)
        // Create an array of 5 integers
        int[] numbers = {10, 20, 30, 40, 50};

        Log.d("MyTag", "Array Values:");
        // Loop through the array to print each value
        for (int i = 0; i < numbers.length; i++) {
            Log.d("MyTag", "Index " + i + ": " + numbers[i]);
        }

        // ---

        // 4. Create a Method (Objective: Method call)
        int num1 = 15;
        int num2 = 7;
        // Call the method and store the returned sum
        int sumResult = addTwoNumbers(num1, num2);

        Log.d("MyTag", "Method Call: Sum of " + num1 + " and " + num2 + " is " + sumResult);

        Log.d("MyTag", "--- Java Basics Lab End ---");
    }

    // 5. Create a Method (Objective: Method definition)
    /**
     * Takes two integers, adds them, and returns the sum.
     * @param a The first integer.
     * @param b The second integer.
     * @return The sum of a and b.
     */
    private int addTwoNumbers(int a, int b) {
        return a + b;
    }
}