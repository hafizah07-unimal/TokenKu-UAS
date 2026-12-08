package com.example.tokenku;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvToken;
    private FloatingActionButton fabTambah;
    private Button btnLogout;
    private TokenAdapter adapter;
    private List<TokenModel> listToken;
    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        if (mAuth.getCurrentUser() == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        rvToken = findViewById(R.id.rvToken);
        fabTambah = findViewById(R.id.fabTambahToken);
        btnLogout = findViewById(R.id.btnLogout);

        listToken = new ArrayList<>();
        adapter = new TokenAdapter(this, listToken);
        rvToken.setLayoutManager(new LinearLayoutManager(this));
        rvToken.setAdapter(adapter);

        fabTambah.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, FormTokenActivity.class)));

        btnLogout.setOnClickListener(v -> {
            mAuth.signOut();
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
        });

        ambilDataToken();
    }

    private void ambilDataToken() {
        String userId = mAuth.getCurrentUser().getUid();
        db.collection("tokens")
                .whereEqualTo("userId", userId)
                .addSnapshotListener((value, error) -> {
                    if (error != null) {
                        Toast.makeText(this, "Gagal memuat data: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (value != null) {
                        listToken.clear();
                        for (DocumentSnapshot doc : value.getDocuments()) {
                            TokenModel model = doc.toObject(TokenModel.class);
                            if (model != null) {
                                model.setId(doc.getId());
                                listToken.add(model);
                            }
                        }
                        adapter.notifyDataSetChanged();
                    }
                });
    }
}