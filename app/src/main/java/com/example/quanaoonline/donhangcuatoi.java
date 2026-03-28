package com.example.quanaoonline;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.example.quanaoonline.R;
import androidx.appcompat.app.AppCompatActivity;

public class donhangcuatoi extends AppCompatActivity {

    ImageView btnBack;
    LinearLayout item1, item2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donhangcuatoi);



        // ===== ÁNH XẠ =====
        btnBack = findViewById(R.id.btnBack);



        // 👉 cách an toàn hơn: thêm id trong XML (khuyên dùng bên dưới)

        // ===== NÚT QUAY LẠI =====
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // quay về TaiKhoan
            }
        });

    }
}