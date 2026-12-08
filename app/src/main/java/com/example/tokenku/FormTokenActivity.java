package com.example.tokenku;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class FormTokenActivity extends AppCompatActivity {

    private TextView tvJudulForm;
    private EditText etNamaMeteran, etNomorMeteran, etNomorToken, etNominal, etJumlahKwh, etTanggal;
    private Button btnSimpan;
    private FirebaseFirestore db;
    private FirebaseAuth mAuth;
    private String tokenId = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_token);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        tvJudulForm = findViewById(R.id.tvJudulForm);
        etNamaMeteran = findViewById(R.id.etNamaMeteran);
        etNomorMeteran = findViewById(R.id.etNomorMeteran);
        etNomorToken = findViewById(R.id.etNomorToken);
        etNominal = findViewById(R.id.etNominal);
        etJumlahKwh = findViewById(R.id.etJumlahKwh);
        etTanggal = findViewById(R.id.etTanggal);
        btnSimpan = findViewById(R.id.btnSimpanToken);

        // Isi otomatis tanggal hari ini
        String today = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
        etTanggal.setText(today);

        // Cek apakah mode Edit
        if (getIntent().hasExtra("id")) {
            tokenId = getIntent().getStringExtra("id");
            tvJudulForm.setText("Edit Catatan Token");
            btnSimpan.setText("Perbarui Data Token");
            etNamaMeteran.setText(getIntent().getStringExtra("namaMeteran"));
            etNomorMeteran.setText(getIntent().getStringExtra("nomorMeteran"));
            etNomorToken.setText(getIntent().getStringExtra("nomorToken"));
            etNominal.setText(getIntent().getStringExtra("nominal"));
            etJumlahKwh.setText(getIntent().getStringExtra("jumlahKwh"));
            etTanggal.setText(getIntent().getStringExtra("tanggal"));
        }

        btnSimpan.setOnClickListener(v -> simpanData());
    }

    private void simpanData() {
        String nama = etNamaMeteran.getText().toString().trim();
        String noMeter = etNomorMeteran.getText().toString().trim();
        String noToken = etNomorToken.getText().toString().trim();
        String nominal = etNominal.getText().toString().trim();
        String kwh = etJumlahKwh.getText().toString().trim();
        String tanggal = etTanggal.getText().toString().trim();

        if (TextUtils.isEmpty(nama) || TextUtils.isEmpty(noToken) || TextUtils.isEmpty(nominal)) {
            Toast.makeText(this, "Nama meteran, nomor token, dan nominal wajib diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        btnSimpan.setEnabled(false);
        String userId = mAuth.getCurrentUser().getUid();

        Map<String, Object> data = new HashMap<>();
        data.put("userId", userId);
        data.put("namaMeteran", nama);
        data.put("nomorMeteran", noMeter);
        data.put("nomorToken", noToken);
        data.put("nominal", nominal);
        data.put("jumlahKwh", kwh);
        data.put("tanggal", tanggal);

        if (tokenId == null) {
            // Tambah Data Baru
            db.collection("tokens").add(data)
                    .addOnSuccessListener(doc -> {
                        Toast.makeText(this, "Token berhasil disimpan!", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        btnSimpan.setEnabled(true);
                        Toast.makeText(this, "Gagal menyimpan: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        } else {
            // Update Data Lama
            db.collection("tokens").document(tokenId).update(data)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Token berhasil diperbarui!", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        btnSimpan.setEnabled(true);
                        Toast.makeText(this, "Gagal memperbarui: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        }
    }
}