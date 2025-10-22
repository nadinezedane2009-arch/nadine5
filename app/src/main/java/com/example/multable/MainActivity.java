package com.example.multable;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private  Button b,m,m2,m3;
    private TextView t1,t2,r,w;
    private EditText a;
    private int cw,n,n2,count ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        a=findViewById(R.id.editTextText);
        m=findViewById(R.id.button6);
        m3=findViewById(R.id.button8);
        m2=findViewById(R.id.button7);
        t1=findViewById(R.id.textView6);
        t2=findViewById(R.id.textView8);
        r=findViewById(R.id.textView4);
        w=findViewById(R.id.textView3);
        b=findViewById(R.id.button9);
        m.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
             n  = (int) (Math.random()*10+1);
             n2=(int) (Math.random()*10+1);
            t1.setText(n2+"");
            t2.setText(n+"");
              b.setOnClickListener(new View.OnClickListener() {
                  @Override
                  public void onClick(View v) {
                      int answer = Integer.valueOf(a.getText().toString());
                    if  (answer==n*n2){
                        count++;
                    r.setText(count+" ");}
                    else{ count=0;
                    cw++;
                      w.setText(cw+" ");}

                  }
              });

            }
        });
        m2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (count >= 10) {
                    n = (int) (Math.random() * 20 + 1);
                    n2 = (int) (Math.random() * 20 + 1);
                    t1.setText(n2+"");
                    t2.setText(n+"");
                    b.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            int answer = Integer.valueOf(a.getText().toString());
                            if (answer == n * n2) {
                                count++;
                                r.setText(count+" ");
                            } else {
                                count = 10;
                                cw++;
                                w.setText(cw+" ");
                            }
                        }
                    });
                } else {
                    Toast.makeText(MainActivity.this, "YOU HAVE TO REACH AT LEAST 10 ANSWER RIGHT IN MULTABLE", Toast.LENGTH_SHORT).show();}
            }


        });
        m3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (count >= 20) {
                    n = (int) (Math.random() * 100 + 1);
                    n2 = (int) (Math.random() * 100 + 1);
                    t1.setText(n2+"");
                    t2.setText(n+"");
                    b.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            int answer = Integer.valueOf(a.getText().toString());
                            if (answer == n * n2) {
                                count++;
                                r.setText(count+" ");
                            } else {

                                cw++;
                                w.setText(cw+" ");
                            }
                        }
                    });
                } else {
                    Toast.makeText(MainActivity.this, "YOU HAVE TO REACH AT LEAST 20 ANSWER RIGHT IN MULTABLE AND 1-20", Toast.LENGTH_SHORT).show();}
            }


        });
    }
}