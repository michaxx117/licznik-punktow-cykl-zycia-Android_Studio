package com.example.a2310;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button buttonPlus, buttonMinus;
    TextView textview;
    int punkty = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Log.i("Cykl", "Uruchomiona metoda onCreate");
        buttonPlus = findViewById(R.id.button);
        buttonMinus = findViewById(R.id.button2);
        textview = findViewById(R.id.textView);
        if (savedInstanceState != null){
            punkty = savedInstanceState.getInt("Punkty", 0);
            textview.setText(punkty+"");
        }
        buttonPlus.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        punkty++;
                        textview.setText(punkty+"");
                    }
                }
        );
        buttonMinus.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        punkty--;
                        textview.setText(punkty+"");
                    }
                }
        );


    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i("Cykl", "Uruchomiona metoda onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i("Cykl", "Uruchomiona metoda onResume");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.i("Cykl", "Uruchomiona metoda onRestart");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i("Cykl", "Uruchomiona metoda onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i("Cykl", "Uruchomiona metoda onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i("Cykl", "Uruchomiona metoda onDestroy");
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.i("Cykl", "Uruchomiono metoda onSafeInstanceState");
        outState.putInt("Punkty", punkty);
    }
}