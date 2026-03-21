package com.example.quanao;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SanPhamAdapter extends RecyclerView.Adapter<SanPhamAdapter.ViewHolder> {

    List<SanPham> list;

    public SanPhamAdapter(List<SanPham> list) {
        this.list = list;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgSanPham;
        TextView txtTen, txtGia;

        public ViewHolder(View itemView) {
            super(itemView);

            imgSanPham = itemView.findViewById(R.id.imgSanPham);
            txtTen = itemView.findViewById(R.id.txtTen);
            txtGia = itemView.findViewById(R.id.txtGia);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sanpham, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        SanPham sp = list.get(position);

        holder.imgSanPham.setImageResource(sp.getHinh());
        holder.txtTen.setText(sp.getTen());
        holder.txtGia.setText(sp.getGia());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}

