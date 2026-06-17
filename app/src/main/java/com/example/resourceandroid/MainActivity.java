package com.example.resourceandroid;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Resources resources;

    int colourRed;

    int[] numbers;

    String welcomeAndroid;

    String[] Students;

    float width;

    float style;

    int valueOfOne;

    TypedArray ColorNames;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        resources = getResources();
        colourRed = resources.getColor(R.color.Red, null);
        numbers = resources.getIntArray(R.array.Numbers);
        Students = resources.getStringArray(R.array.Students);
        welcomeAndroid = resources.getString(R.string.welcome_android);
        width = resources.getDimension(R.dimen.Width);
        valueOfOne = resources.getInteger(R.integer.one);
        style = resources.getDimension(R.dimen.CornerRadius);
        ColorNames = resources.obtainTypedArray(R.array.Color_name);


        for (int i = 0; i < numbers.length; i++) {
            Log.e("tag", numbers[i] + "");
        }

        Log.e("tag", "===============================================");

        //for each loop
        for (int i : numbers) {
            Log.e("tag", i + "");
        }

        Log.e("tag", "===============================================");

        for (String i : Students) {
            Log.e("tag", i);
        }

        Log.e("tag", "===============================================");


        Log.e("tag", welcomeAndroid);

        Log.e("tag", "===============================================");

        for (String i : Students) {
            Log.e("tag", i);
        }

        Log.e("tag", "===============================================");

        Log.e("tag", style + "");

        Log.e("tag", "===============================================");

        Log.e("tag", valueOfOne + "");

        Log.e("tag", "===============================================");

    }
}