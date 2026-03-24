package com.example.quanao;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.TextView;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class TrangChu extends AppCompatActivity {

    RecyclerView rvSanPham;
    List<SanPham> list;
    SanPhamAdapter adapter;
    TextView txtXemThem;

    BottomNavigationView bottomNav; // 🔥 menu mới

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trang_chu);

        rvSanPham = findViewById(R.id.rvSanPham);
        txtXemThem = findViewById(R.id.txtXemThem);
        bottomNav = findViewById(R.id.bottomNav); // 🔥 ánh xạ menu mới

        list = new ArrayList<>();

        list.add(new SanPham(R.drawable.ao1,"Áo thun nữ","199.000đ"));
        list.add(new SanPham(R.drawable.vay,"Áo SocCaRo","250.000đ"));

        list.add(new SanPham(R.drawable.ao1,"Áo Thun bé gấu","199.000đ"));
        list.add(new SanPham(R.drawable.vay,"Váy đen","350.000đ"));

        list.add(new SanPham(R.drawable.ao1,"Áo Xanh","150.000đ"));
        list.add(new SanPham(R.drawable.vay,"Chân váy ngắn","350.000đ"));
        adapter = new SanPhamAdapter(list);

        rvSanPham.setLayoutManager(new GridLayoutManager(this,2));
        rvSanPham.setAdapter(adapter);

        // 👉 Xem thêm sản phẩm
        txtXemThem.setOnClickListener(v -> {
            Intent intent = new Intent(TrangChu.this, Tatcasanpham.class);
            startActivity(intent);
        });

        // =========================
        // 🔥 XỬ LÝ BOTTOM NAVIGATION
        // =========================
        bottomNav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                return true; // đang ở trang chủ
            }
            else if (id == R.id.nav_search) {
                startActivity(new Intent(TrangChu.this, Tatcasanpham.class));
                return true;
            }
            else if (id == R.id.nav_cart) {
                startActivity(new Intent(TrangChu.this, giohangActivity.class));
                return true;
            }
            else if (id == R.id.nav_user) {
                startActivity(new Intent(TrangChu.this, mntaikhoanActivity.class));
                return true;
            }

            return false;
        });

        // 🔥 chọn mặc định tab Trang chủ
        bottomNav.setSelectedItemId(R.id.nav_home);
    }
}