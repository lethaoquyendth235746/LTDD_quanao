package com.example.quanaoonline;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class taikhoan extends AppCompatActivity {

    TextView txtTen, txtSDT;
    Button btnDangXuat;
    LinearLayout itemDonHang; // CLICK cả dòng

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_taikhoan);

        // Ánh xạ
        txtTen = findViewById(R.id.txtTen);
        txtSDT = findViewById(R.id.txtSDT);
        btnDangXuat = findViewById(R.id.btnDangXuat);

        // ⚠️ QUAN TRỌNG: lấy LinearLayout chứa item
        itemDonHang = (LinearLayout) findViewById(R.id.txtDonHang).getParent();

        // Hiển thị
        txtTen.setText("Nguyễn Văn An");
        txtSDT.setText("09******67");

        // 🔥 CLICK → chuyển trang
        itemDonHang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(taikhoan.this, donhangcuatoi.class);
                startActivity(intent);

            }
        });

        // Đăng xuất
        btnDangXuat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                new androidx.appcompat.app.AlertDialog.Builder(taikhoan.this)
                        .setTitle("Xác nhận")
                        .setMessage("Bạn chắc chắn muốn đăng xuất không?")
                        .setPositiveButton("Đồng ý", (dialog, which) -> {
                            // 👉 logout thật sự
                            finish();

                            // nếu có màn đăng nhập thì dùng:
                            // Intent i = new Intent(taikhoan.this, dangnhap.class);
                            // i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            // startActivity(i);
                        })
                        .setNegativeButton("Hủy", null)
                        .show();
            }
        });
    }
}