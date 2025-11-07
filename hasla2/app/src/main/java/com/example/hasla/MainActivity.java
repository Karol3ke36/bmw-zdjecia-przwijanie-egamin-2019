package com.example.hasla;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    char literka;
    int iloscDobrych;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText email = findViewById(R.id.email);
        EditText haslo = findViewById(R.id.haslo);
        EditText powtorzHaslo = findViewById(R.id.powtorzHaslo);
        TextView komunikat = findViewById(R.id.komunikat);
        Button zatwierdz = findViewById(R.id.zatwierdz);

        zatwierdz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                iloscDobrych = 0;
                if (email.getText().toString().contains("@")) {
                    for (int i = 0; i < haslo.getText().toString().length(); i++) {
                        literka = haslo.getText().charAt(i);
                        if (Character.isUpperCase(literka)) {
                            iloscDobrych++;

                            if (haslo.getText().toString().equals(powtorzHaslo.getText().toString())) {
                                komunikat.setText("witaj " + email.getText());
                            } else {
                                komunikat.setText("hasla sie roznia");
                            }
                        } else {
                            komunikat.setText("haslo jest nieprawidlowe");
                        }

                    }
                    else{
                        komunikat.setText("nieprawidlowy adres email");
                    }
                }
            }
        });
    }
}