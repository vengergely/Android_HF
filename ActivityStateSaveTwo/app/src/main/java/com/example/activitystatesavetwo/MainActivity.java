package com.example.activitystatesavetwo;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d("Status:", "onCreate");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("Status:", "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("Status:", "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("Status:", "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("Status:", "onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("Status:", "onDestroy");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d("Status:", "onRestart");
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.d("Status:", "onSaveInstanceState");
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        Log.d("Status:", "onRestoreInstanceState");
    }
}