package com.example.apkamobilnav2;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
int numerZdj = 0;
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
        Button buttonpop = findViewById(R.id.button);
        Button buttonn = findViewById(R.id.button2);
        ImageView imageView = findViewById(R.id.imageView);
        Switch switch2 = findViewById(R.id.switch2);
        LinearLayout linearLayout = findViewById(R.id.main);
        EditText editText = findViewById(R.id.editTextNumber);
        switch2.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                        if(b){
                            linearLayout.setBackgroundColor(Color.parseColor("#1565c0"));
                        }
                        else{
                            linearLayout.setBackgroundColor(Color.parseColor("#00796B"));
                        }
                    }
                }
        );
        int[] tabZdj = new int[4];
        tabZdj[0] = R.drawable.e24;
        tabZdj[1] = R.drawable.e30;
        tabZdj[2] = R.drawable.e36;
        tabZdj[3] = R.drawable.e39;
        buttonn.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if(numerZdj<3){
                            numerZdj++;
                        }
                        else{
                            numerZdj=0;
                        }
                        imageView.setImageResource(tabZdj[numerZdj]);
                    }
                }
        );
        buttonpop.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if(numerZdj>0){
                            numerZdj--;
                        }
                        else{
                            numerZdj=3;
                        }
                        imageView.setImageResource(tabZdj[numerZdj]);
                    }
                }
        );
        editText.addTextChangedListener(
                new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if(!charSequence.toString().isEmpty()){
                            numerZdj = Integer.parseInt(charSequence.toString());
                            if(numerZdj>=1 && numerZdj <= 4){
                                imageView.setImageResource(tabZdj[numerZdj-1]);
                            }
                        }
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                }
        );

    }
}