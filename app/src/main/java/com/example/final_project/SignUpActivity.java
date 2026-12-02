package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SignUpActivity extends AppCompatActivity {

    Button btnSignUp;
    TextView txtBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        btnSignUp = findViewById(R.id.btnSignUp);
        txtBackToLogin = findViewById(R.id.txtBackToLogin);

        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignUpActivity.this, HomeActivity.class);
                startActivity(intent);
            }
        });

        txtBackToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        AppPrefs.setHint(this, R.id.editUsername, "Username", "اسم المستخدم", 18);
        AppPrefs.setHint(this, R.id.editEmail, "Email", "البريد الإلكتروني", 18);
        AppPrefs.setHint(this, R.id.editPassword, "Password", "كلمة المرور", 18);
        AppPrefs.setHint(this, R.id.editConfirmPassword, "Confirm Password", "تأكيد كلمة المرور", 18);
        AppPrefs.setText(this, R.id.btnSignUp, "Sign Up", "إنشاء حساب", 14);
        AppPrefs.setText(this, R.id.txtBackToLogin, "Already have an account? Login", "لديك حساب بالفعل؟ تسجيل الدخول", 14);
    }
}
