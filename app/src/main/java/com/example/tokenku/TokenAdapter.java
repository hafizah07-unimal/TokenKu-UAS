package com.example.tokenku;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

public class TokenAdapter extends RecyclerView.Adapter<TokenAdapter.ViewHolder> {

    private Context context;
    private List<TokenModel> listToken;
    private FirebaseFirestore db;

    public TokenAdapter(Context context, List<TokenModel> listToken) {
        this.context = context;
        this.listToken = listToken;
        this.db = FirebaseFirestore.getInstance();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_token, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TokenModel item = listToken.get(position);

        holder.tvNama.setText(item.getNamaMeteran());
        holder.tvTanggal.setText(item.getTanggal());
        holder.tvNoMeter.setText("ID Pelanggan: " + item.getNomorMeteran());
        holder.tvNoToken.setText(item.getNomorToken());
        holder.tvDetail.setText("Rp " + item.getNominal() + "  |  " + item.getJumlahKwh() + " kWh");

        holder.btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(context, FormTokenActivity.class);
            intent.putExtra("id", item.getId());
            intent.putExtra("namaMeteran", item.getNamaMeteran());
            intent.putExtra("nomorMeteran", item.getNomorMeteran());
            intent.putExtra("nomorToken", item.getNomorToken());
            intent.putExtra("nominal", item.getNominal());
            intent.putExtra("jumlahKwh", item.getJumlahKwh());
            intent.putExtra("tanggal", item.getTanggal());
            context.startActivity(intent);
        });

        holder.btnHapus.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Hapus Catatan")
                    .setMessage("Yakin ingin menghapus token " + item.getNamaMeteran() + "?")
                    .setPositiveButton("Hapus", (dialog, which) -> {
                        db.collection("tokens").document(item.getId()).delete()
                                .addOnSuccessListener(unused -> Toast.makeText(context, "Data dihapus", Toast.LENGTH_SHORT).show());
                    })
                    .setNegativeButton("Batal", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return listToken.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvTanggal, tvNoMeter, tvNoToken, tvDetail;
        Button btnEdit, btnHapus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tvItemNamaMeteran);
            tvTanggal = itemView.findViewById(R.id.tvItemTanggal);
            tvNoMeter = itemView.findViewById(R.id.tvItemNomorMeteran);
            tvNoToken = itemView.findViewById(R.id.tvItemNomorToken);
            tvDetail = itemView.findViewById(R.id.tvItemDetail);
            btnEdit = itemView.findViewById(R.id.btnItemEdit);
            btnHapus = itemView.findViewById(R.id.btnItemHapus);
        }
    }
}