package com.example.layan;

import android.os.Bundle;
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

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class MainActivity3 extends AppCompatActivity {
    FirebaseFirestore db1;
    EditText na,add,phoneN,ag;
    Button bt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseApp.initializeApp(this);
        setContentView(R.layout.activity_main3);
        FirebaseAuth auth = FirebaseAuth.getInstance();
        bt=findViewById(R.id.adbt);
        na=findViewById(R.id.nm);
        add=findViewById(R.id.ad);
        phoneN=findViewById(R.id.ph);
        ag=findViewById(R.id.ageCl);
        db1 = FirebaseFirestore.getInstance();
        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name1=na.getText().toString();
                String age1=ag.getText().toString();
                String address1=add.getText().toString();
                String phone1=phoneN.getText().toString();
                Map<String, Object> client = new HashMap<>();
                client.put("Name", name1);
                client.put("Age", age1);
                client.put("Address", address1);
                client.put("Phone", phone1);

                db1.collection("Clients")
                        .add(client)
                        .addOnSuccessListener(new OnSuccessListener<DocumentReference>() {
                            @Override
                            public void onSuccess(DocumentReference documentReference) {
                                Toast.makeText(MainActivity3.this, "success", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                Toast.makeText(MainActivity3.this, "not success", Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });

    }
}
