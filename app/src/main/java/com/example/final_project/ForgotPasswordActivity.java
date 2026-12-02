package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    Button btnReset;
    TextView txtBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        btnReset = findViewById(R.id.btnReset);
        txtBackToLogin = findViewById(R.id.txtBackToLogin);

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ForgotPasswordActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        txtBackToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ForgotPasswordActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        AppPrefs.setText(this, R.id.txtResetTitle, "Reset Your Password", "إعادة تعيين كلمة المرور", 20);
        AppPrefs.setHint(this, R.id.editEmail, "Enter your email", "أدخل بريدك الإلكتروني", 18);
        AppPrefs.setText(this, R.id.btnReset, "Send Reset Link", "إرسال رابط إعادة التعيين", 14);
        AppPrefs.setText(this, R.id.txtBackToLogin, "Back to Login", "العودة لتسجيل الدخول", 14);
    }
}
