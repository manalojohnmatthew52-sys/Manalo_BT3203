package com.bocala.manaloapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        EditText prelim = findViewById(R.id.Prelim);
        EditText midterm = findViewById(R.id.Midterm);
        EditText prefinal = findViewById(R.id.prefinal);
        EditText finals = findViewById(R.id.finals);
        Button ave = findViewById(R.id.avebutt);
        Button reset = findViewById(R.id.Reset);
        TextView output = findViewById(R.id.OUTPUT);

        ave.setOnClickListener(view -> {

                String prelim_score = prelim.getText().toString();
                String midterm_score = midterm.getText().toString();
                String prefinal_score = prefinal.getText().toString();
                String finals_score = finals.getText().toString();

            if(prelim_score.isEmpty() || midterm_score.isEmpty() || prefinal_score.isEmpty() || finals_score.isEmpty()) {
                Toast.makeText(MainActivity.this, "please enter score for all fields", Toast.LENGTH_SHORT).show();
            }else{

                int prelim_score_int = Integer.parseInt(prelim_score);
                int midterm_score_int = Integer.parseInt(midterm_score);
                int prefinal_score_int = Integer.parseInt(prefinal_score);
                int finals_score_int = Integer.parseInt(finals_score);

                double averageprelim = prelim_score_int * 0.20;
                double averagemidterm = midterm_score_int * 0.20;
                double averageprefinal = prefinal_score_int * 0.20;
                double averagefinals = finals_score_int * 0.40;

                double average = averageprelim + averagemidterm + averageprefinal + averagefinals;

                output.setText(String.valueOf(average));
            }


        });
        reset.setOnClickListener(view -> {
            prelim.setText("");
            midterm.setText("");
            prefinal.setText("");
            finals.setText("");
            output.setText("00");
        });



    }
}