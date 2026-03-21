package com.example.quanao;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class Tatcasanpham extends AppCompatActivity {

    RecyclerView rv;
    List<SanPham> list;
    SanPhamAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tatcasanpham);

        rv = findViewById(R.id.rvTatCaSanPham);

        list = new ArrayList<>();

        list.add(new SanPham(R.drawable.ao1,"Áo thun nữ","199.000đ"));
        list.add(new SanPham(R.drawable.vay,"Váy hoa","250.000đ"));
        list.add(new SanPham(R.drawable.jen,"Quần jean","350.000đ"));
        list.add(new SanPham(R.drawable.ao1,"Áo sơ mi","220.000đ"));
        list.add(new SanPham(R.drawable.vay,"Váy nữ","280.000đ"));
        list.add(new SanPham(R.drawable.jen,"Quần jean nam","390.000đ"));

        adapter = new SanPhamAdapter(list);

        rv.setLayoutManager(new GridLayoutManager(this,2));
        rv.setAdapter(adapter);
    }
}