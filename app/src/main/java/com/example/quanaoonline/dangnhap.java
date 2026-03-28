package com.example.quanaoonline;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class dangnhap extends AppCompatActivity {

    private EditText edtSDT;
    private EditText edtMatKhau;
    private Button btnDangNhap;
    private Button btnDangKy;
    private boolean isPasswordVisible = false; // Biến kiểm tra ẩn/hiện mật khẩu

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dangnhap);

        // Ánh xạ View
        edtSDT = findViewById(R.id.edtSDT);
        edtMatKhau = findViewById(R.id.edtMatKhau);
        btnDangNhap = findViewById(R.id.btnDangNhap);
        btnDangKy = findViewById(R.id.btnDangKy);

        // Xử lý ẩn/hiện mật khẩu khi chạm vào icon con mắt
        edtMatKhau.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                final int DRAWABLE_END = 2;
                if (event.getAction() == MotionEvent.ACTION_UP) {
                    if (edtMatKhau.getCompoundDrawables()[DRAWABLE_END] != null) {
                        if (event.getRawX() >= (edtMatKhau.getRight() - edtMatKhau.getCompoundDrawables()[DRAWABLE_END].getBounds().width())) {

                            isPasswordVisible = !isPasswordVisible;

                            if (isPasswordVisible) {
                                // Hiện mật khẩu
                                edtMatKhau.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                                edtMatKhau.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.eye, 0);
                            } else {
                                // Ẩn mật khẩu
                                edtMatKhau.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                                edtMatKhau.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.eye__, 0);
                            }

                            // Di chuyển con trỏ xuống cuối dòng
                            edtMatKhau.setSelection(edtMatKhau.getText().length());
                            return true;
                        }
                    }
                }
                return false;
            }
        });

        // Sự kiện nút Đăng Nhập
        btnDangNhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleLogin();
            }
        });

        // Sự kiện nút Đăng Ký
        btnDangKy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(dangnhap.this, "Chuyển sang đăng ký", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void handleLogin() {
        String sdt = edtSDT.getText().toString().trim();
        String mk = edtMatKhau.getText().toString().trim();

        if (sdt.isEmpty()) {
            edtSDT.setError("Nhập số điện thoại");
            return;
        }

        if (mk.isEmpty()) {
            edtMatKhau.setError("Nhập mật khẩu");
            return;
        }

        // Kiểm tra tài khoản giả định
        if (sdt.equals("123") && mk.equals("123")) {
            Toast.makeText(this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
            // Chuyển sang MainActivity (Hãy chắc chắn bạn đã tạo MainActivity.java)
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Sai tài khoản hoặc mật khẩu", Toast.LENGTH_SHORT).show();
        }
    }
}