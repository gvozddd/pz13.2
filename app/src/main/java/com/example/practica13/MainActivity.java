package com.example.practica13;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    public boolean Started = false;
    public boolean Finished = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            this.getSupportActionBar().hide();
        } catch (NullPointerException e) {}


        setContentView(R.layout.activity_main);

        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        EdgeToEdge.enable(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void Start(View view) {
        ImageButton button = (ImageButton) findViewById(R.id.btnStart);

        if (!Finished) {
            if (!Started) {

                button.setBackgroundColor(Color.RED);
                Started = true;
            } else {

                button.setBackgroundColor(Color.GREEN);
                Started = false;
            }
        } else {
            Intent intent = new Intent(MainActivity.this, MainActivity.class);
            startActivity(intent);
        }
    }


    public void Drive1(View view) {
        ImageButton button = (ImageButton) findViewById(R.id.btnStart);
        View Car = findViewById(R.id.Car1);
        TextView result = (TextView) findViewById(R.id.tvResult);

        if (Started && !Finished) {
            ViewGroup.MarginLayoutParams margin = (ViewGroup.MarginLayoutParams) Car.getLayoutParams();
            margin.leftMargin += 20;
            margin.rightMargin -= 20;
            Car.requestLayout();


            if (margin.rightMargin <= -1000) {
                result.setText("Победа 1 игрока");
                button.setBackgroundColor(Color.YELLOW);
                result.setTextColor(0xffe91e63);
                Finished = true;
            }
        }
    }


    public void Drive2(View view) {
        ImageButton button = (ImageButton) findViewById(R.id.btnStart);
        View Car = findViewById(R.id.Car2);
        TextView result = (TextView) findViewById(R.id.tvResult);

        if (Started && !Finished) {
            ViewGroup.MarginLayoutParams margin = (ViewGroup.MarginLayoutParams) Car.getLayoutParams();
            margin.leftMargin += 20;
            margin.rightMargin -= 20;
            Car.requestLayout();

            if (margin.rightMargin <= -1000) {
                result.setText("Победа 2 игрока");
                button.setBackgroundColor(Color.YELLOW);
                result.setTextColor(0xfff00000);
                Finished = true;
            }
        }
    }
}