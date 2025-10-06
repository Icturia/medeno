package com.example.medino.medino;

import android.app.Activity;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import java.util.Scanner;
/**
 * Autor Nils
 *
 * Erstellung des Fragenlayout
 * @return Antwort
 */
public class Fragen_Singlechoice extends AppCompatActivity {

    RadioGroup X;
    RadioButton Antwort1;
    RadioButton Antwort2;
    RadioButton Antwort3;
    RadioButton Antwort4;
    RadioButton Antwort5;
    RadioButton Antwort6;
    RadioButton Antwort7;
    RadioButton Antwort8;
    RadioButton Antwort9;
    RadioButton Antwort10;
    RadioButton AntwortX;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragen_singlechoice);

        Intent in = getIntent();
        Bundle b = in.getExtras();
        Boolean last = b.getBoolean("letzteFrage");
        String Frage = b.getString("Frage");
        String Antworten = b.getString("Antworten");

        TextView txtView = (TextView)findViewById(R.id.textView5);
        txtView.setText(Frage);

        Scanner scanner = new Scanner(Antworten);
        int a=0;
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if(a==0) {
                Antwort1 = (RadioButton) findViewById(R.id.radioButton);
                Antwort1.setText(line);
                Antwort1.setVisibility(View.VISIBLE);
            }
            if(a==1) {
                Antwort2 = (RadioButton) findViewById(R.id.radioButton1);
                Antwort2.setText(line);
                Antwort2.setVisibility(View.VISIBLE);
            }
            if(a==2) {
                Antwort3 = (RadioButton) findViewById(R.id.radioButton2);
                Antwort3.setText(line);
                Antwort3.setVisibility(View.VISIBLE);
            }
            if(a==3) {
                Antwort4 = (RadioButton) findViewById(R.id.radioButton3);
                Antwort4.setText(line);
                Antwort4.setVisibility(View.VISIBLE);
            }
            if(a==4) {
                Antwort5 = (RadioButton) findViewById(R.id.radioButton4);
                Antwort5.setText(line);
                Antwort5.setVisibility(View.VISIBLE);
            }
            if(a==5) {
                Antwort6 = (RadioButton) findViewById(R.id.radioButton5);
                Antwort6.setText(line);
                Antwort6.setVisibility(View.VISIBLE);
            }
            if(a==6) {
                Antwort7 = (RadioButton) findViewById(R.id.radioButton6);
                Antwort7.setText(line);
                Antwort7.setVisibility(View.VISIBLE);
            }
            if(a==7) {
                Antwort8 = (RadioButton) findViewById(R.id.radioButton7);
                Antwort8.setText(line);
                Antwort8.setVisibility(View.VISIBLE);
            }
            if(a==8) {
                Antwort9 = (RadioButton) findViewById(R.id.radioButton8);
                Antwort9.setText(line);
                Antwort9.setVisibility(View.VISIBLE);
            }
            if(a==9) {
                Antwort10 = (RadioButton) findViewById(R.id.radioButton9);
                Antwort10.setText(line);
                Antwort10.setVisibility(View.VISIBLE);
            }
            a++;
        }
        scanner.close();
        Button forwardButton = (Button)findViewById(R.id.button2);
        if(last == true){
            forwardButton.setText(getResources().getString(R.string.Fragebogen_versenden));
        }
        X = (RadioGroup) findViewById(R.id.radiogroup);
        forwardButton.setOnClickListener(new View.OnClickListener()
        {
            public void onClick(View v){
                int selectedId = X.getCheckedRadioButtonId();
                AntwortX =(RadioButton)findViewById(selectedId);
                String Answers = "$$$<"+AntwortX.getText()+">";

                Intent returnIntent = new Intent();
                returnIntent.putExtra("Antworten",Answers);
                setResult(Activity.RESULT_OK,returnIntent);
                finish();
            }
        });
    }
}
