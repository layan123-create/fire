package com.example.layan;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {
    EditText em1,pas;
    FirebaseAuth auth;
    Button btnsi,btnl;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        auth = FirebaseAuth.getInstance();
        em1=findViewById(R.id.etEmail);
        pas=findViewById(R.id.user);
        btnl=findViewById(R.id.logBtn);
        btnsi=findViewById(R.id.outBtn);
        btnsi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email=em1.getText().toString().trim();
                String pas1=pas.getText().toString().trim();
                if (email.isEmpty()|| pas1.isEmpty()){
                    Toast.makeText(MainActivity.this,"fillout the info" ,Toast.LENGTH_SHORT).show();
                    return;
                }
                if (pas.length() < 6){
                    Toast.makeText(MainActivity.this,"password is short (must be longer then 6)" ,Toast.LENGTH_SHORT).show();
                    return;
                }
                if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                    Toast.makeText(MainActivity.this,"Invalid email format" ,Toast.LENGTH_SHORT).show();
                    return;
                }
                auth.createUserWithEmailAndPassword(email,pas1
                        )
                        .addOnCompleteListener(new OnCompleteListener<AuthResult>(){
                            public void onComplete(@NonNull Task<AuthResult> task){
                                if(task.isSuccessful()){
                                    Toast.makeText(MainActivity.this,"Signed up successfuly",Toast.LENGTH_SHORT).show();
                                }
                                else{
                                    Toast.makeText(MainActivity.this, "Signed up failed", Toast.LENGTH_SHORT).show();
                                }
                            }
                        });
            }
        });


        btnl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email=em1.getText().toString();
                String pas1=pas.getText().toString();
                if (email.isEmpty()|| pas1.isEmpty()){
                    Toast.makeText(MainActivity.this,"fillout the info" ,Toast.LENGTH_SHORT).show();
                    return;
                }
                if (pas.length() < 6){
                    Toast.makeText(MainActivity.this,"password is short (must be longer then 6)" ,Toast.LENGTH_SHORT).show();
                    return;
                }
                if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                    Toast.makeText(MainActivity.this,"Invalid email format" ,Toast.LENGTH_SHORT).show();
                    return;
                }
                auth.signInWithEmailAndPassword(email,pas1)
                        .addOnCompleteListener(new OnCompleteListener<AuthResult>(){
                            public void onComplete(@NonNull Task<AuthResult> task){
                                if(task.isSuccessful()){
                                    Intent intent=new Intent(MainActivity.this,MainActivity2.class);
                                    startActivity(intent);
                                    Toast.makeText(MainActivity.this,"Logged in successfuly",Toast.LENGTH_SHORT).show();
                                }
                                else{
                                    Toast.makeText(MainActivity.this, "Log in failed", Toast.LENGTH_SHORT).show();
                                }
                            }
                        });
            }
        });


    }
}

