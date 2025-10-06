package com.example.medino.medino;

import android.app.Activity;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
/**
 * Autor Nils
 *
 * Erstellung des Fragenlayout
 * @return Antwort
 */
public class Fragen_Freifeld extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragen_freifeld);

        Intent in = getIntent();
        Bundle b = in.getExtras();
        Boolean last = b.getBoolean("letzteFrage");
        String Frage = b.getString("Frage");

        TextView txtView = (TextView)findViewById(R.id.textView7);
        txtView.setText(Frage);

        Button forwardButton = (Button)findViewById(R.id.button);
        if(last == true){
            forwardButton.setText(getResources().getString(R.string.Fragebogen_versenden));
        }
        final EditText mEdit   = (EditText)findViewById(R.id.editText);

        forwardButton.setOnClickListener(new View.OnClickListener()
                {
                    public void onClick(View v)
                    {
                        String Answers = "$$$<"+mEdit.getText().toString()+">";
                Intent returnIntent = new Intent();
                returnIntent.putExtra("Antworten",Answers);
                setResult(Activity.RESULT_OK,returnIntent);
                finish();
                    }
                });
    }
}