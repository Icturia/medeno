package com.example.medino.medino;

import android.app.Activity;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import java.util.Scanner;
/**
 * Autor Nils
 *
 * Erstellung des Fragenlayout
 * @return Antwort
 */
public class Fragen_Multiplechoice extends AppCompatActivity{


    CheckBox Antwort1;
    CheckBox Antwort2;
    CheckBox Antwort3;
    CheckBox Antwort4;
    CheckBox Antwort5;
    CheckBox Antwort6;
    CheckBox Antwort7;
    CheckBox Antwort8;
    CheckBox Antwort9;
    CheckBox Antwort10;
    String Answers;
    String A1;
    String A2;
    String A3;
    String A4;
    String A5;
    String A6;
    String A7;
    String A8;
    String A9;
    String A10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragen_multiplechoice);

        Intent in = getIntent();
        Bundle b = in.getExtras();
        Boolean last = b.getBoolean("letzteFrage");
        String Frage = b.getString("Frage");
        String Antworten = b.getString("Antworten");

        TextView txtView = (TextView) findViewById(R.id.textView);
        txtView.setText(Frage);

        Scanner scanner = new Scanner(Antworten);
        int a = 0;
        Antwort1 = (CheckBox) findViewById(R.id.checkBox);
        Antwort2 = (CheckBox) findViewById(R.id.checkBox2);
        Antwort3 = (CheckBox) findViewById(R.id.checkBox3);
        Antwort4 = (CheckBox) findViewById(R.id.checkBox4);
        Antwort5 = (CheckBox) findViewById(R.id.checkBox5);
        Antwort6 = (CheckBox) findViewById(R.id.checkBox6);
        Antwort7 = (CheckBox) findViewById(R.id.checkBox7);
        Antwort8 = (CheckBox) findViewById(R.id.checkBox8);
        Antwort9 = (CheckBox) findViewById(R.id.checkBox9);
        Antwort10 = (CheckBox) findViewById(R.id.checkBox10);

        while (scanner.hasNextLine()) {
           String Line = scanner.nextLine();
            if (a == 0) {
                Antwort1.setText(Line);
                Antwort1.setVisibility(View.VISIBLE);
                A1 = Line;
            }
            if (a == 1) {
                Antwort2.setText(Line);
                Antwort2.setVisibility(View.VISIBLE);
                A2 = Line;
            }
            if (a == 2) {
                Antwort3.setText(Line);
                Antwort3.setVisibility(View.VISIBLE);
                A3 = Line;
            }
            if (a == 3) {
                Antwort4.setText(Line);
                Antwort4.setVisibility(View.VISIBLE);
                A4 = Line;
            }
            if (a == 4) {
                Antwort5.setText(Line);
                Antwort5.setVisibility(View.VISIBLE);
                A5 = Line;
            }
            if (a == 5) {
                Antwort6.setText(Line);
                Antwort6.setVisibility(View.VISIBLE);
                A6 = Line;
            }
            if (a == 6) {
                Antwort7.setText(Line);
                Antwort7.setVisibility(View.VISIBLE);
                A7 = Line;
            }
            if (a == 7) {
                Antwort8.setText(Line);
                Antwort8.setVisibility(View.VISIBLE);
                A8 = Line;
            }
            if (a == 8) {
                Antwort9.setText(Line);
                Antwort9.setVisibility(View.VISIBLE);
                A9 = Line;
            }
            if (a == 9) {
                Antwort10.setText(Line);
                Antwort10.setVisibility(View.VISIBLE);
                A10 = Line;
            }
            a++;
        }
        scanner.close();
        Button forwardButton = (Button)findViewById(R.id.button3);

        if(last == true){
            forwardButton.setText(getResources().getString(R.string.Fragebogen_versenden));
        }

        forwardButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                StringBuilder stringbuilder = new StringBuilder();

                if (Antwort1.isChecked()) {
                    stringbuilder.append("$$$<");
                    stringbuilder.append(A1);
                    stringbuilder.append(">");
                }

                if (Antwort2.isChecked()) {
                    stringbuilder.append("$$$<");
                    stringbuilder.append(A2);
                    stringbuilder.append(">");
                }

                if (Antwort3.isChecked()) {
                    stringbuilder.append("$$$<");
                    stringbuilder.append(A3);
                    stringbuilder.append(">");
                }
                if (Antwort4.isChecked()) {
                    stringbuilder.append("$$$<");
                    stringbuilder.append(A4);
                    stringbuilder.append(">");
                }
                if (Antwort5.isChecked()) {
                    stringbuilder.append("$$$<");
                    stringbuilder.append(A5);
                    stringbuilder.append(">");
                }
                if (Antwort6.isChecked()) {
                    stringbuilder.append("$$$<");
                    stringbuilder.append(A6);
                    stringbuilder.append(">");
                }
                if (Antwort7.isChecked()) {
                    stringbuilder.append("$$$<");
                    stringbuilder.append(A7);
                    stringbuilder.append(">");
                }
                if (Antwort8.isChecked()) {
                    stringbuilder.append("$$$<");
                    stringbuilder.append(A8);
                    stringbuilder.append(">");
                }
                if (Antwort9.isChecked()) {
                    stringbuilder.append("$$$<");
                    stringbuilder.append(A9);
                    stringbuilder.append(">");
                }
                if (Antwort10.isChecked()) {
                    stringbuilder.append("$$$<");
                    stringbuilder.append(A10);
                    stringbuilder.append(">");
                }
                Answers=stringbuilder.toString();

                Intent returnIntent = new Intent();
                returnIntent.putExtra("Antworten",Answers);
                setResult(Activity.RESULT_OK,returnIntent);
                finish();
            }
        });
    }
}
