package com.example.final_project;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ContactUsActivity extends AppCompatActivity {

    ImageView imgBack;
    Button btnSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_us);

        imgBack = findViewById(R.id.imgBack);
        btnSend = findViewById(R.id.btnSend);

        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ContactUsActivity.this,
                        AppPrefs.pick(ContactUsActivity.this, "Message sent!", "تم إرسال الرسالة!"),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        AppPrefs.setText(this, R.id.txtScreenTitle, "Contact Us", "تواصل معنا", 20);
        AppPrefs.setText(this, R.id.txtNeedHelp, "Need help? Reach our support team:", "تحتاج مساعدة؟ تواصل مع فريق الدعم:", 15);
        AppPrefs.setText(this, R.id.txtOrSend, "Or send us a message:", "أو أرسل لنا رسالة:", 16);
        AppPrefs.setHint(this, R.id.editName, "Name", "الاسم", 18);
        AppPrefs.setHint(this, R.id.editEmail, "Email", "البريد الإلكتروني", 18);
        AppPrefs.setHint(this, R.id.editSubject, "Subject", "الموضوع", 18);
        AppPrefs.setHint(this, R.id.editMessage, "Message", "الرسالة", 18);
        AppPrefs.setText(this, R.id.btnSend, "Send", "إرسال", 14);
    }
}
