package com.example.final_project;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    ImageView imgBack;
    TextView txtCurrent;
    Button btnEnglish, btnArabic, btnSmall, btnMedium, btnLarge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        imgBack = findViewById(R.id.imgBack);
        txtCurrent = findViewById(R.id.txtCurrent);
        btnEnglish = findViewById(R.id.btnEnglish);
        btnArabic = findViewById(R.id.btnArabic);
        btnSmall = findViewById(R.id.btnSmall);
        btnMedium = findViewById(R.id.btnMedium);
        btnLarge = findViewById(R.id.btnLarge);

        applyPreferences();

        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnEnglish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveChoice("language", "en");
            }
        });

        btnArabic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveChoice("language", "ar");
            }
        });

        btnSmall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveChoice("text_size", "small");
            }
        });

        btnMedium.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveChoice("text_size", "medium");
            }
        });

        btnLarge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveChoice("text_size", "large");
            }
        });
    }

    // save the choice in SharedPreferences then refresh the screen
    private void saveChoice(String key, String value) {
        SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(key, value);
        editor.apply();

        applyPreferences();
        Toast.makeText(this, AppPrefs.pick(this, "Settings saved", "تم حفظ الإعدادات"), Toast.LENGTH_SHORT).show();
    }

    private void applyPreferences() {
        AppPrefs.setText(this, R.id.txtScreenTitle, "Settings", "الإعدادات", 20);
        AppPrefs.setAlignedText(this, R.id.txtLanguageLabel, "Language", "اللغة", 16);
        AppPrefs.setAlignedText(this, R.id.txtSizeLabel, "Text Size", "حجم الخط", 16);
        AppPrefs.setText(this, R.id.btnSmall, "Small", "صغير", 14);
        AppPrefs.setText(this, R.id.btnMedium, "Medium", "متوسط", 14);
        AppPrefs.setText(this, R.id.btnLarge, "Large", "كبير", 14);

        String languageName = "English";
        if (AppPrefs.getLanguage(this).equals("ar")) {
            languageName = "العربية";
        }
        String sizeName = AppPrefs.pick(this, "Medium", "متوسط");
        if (AppPrefs.getTextSize(this).equals("small")) {
            sizeName = AppPrefs.pick(this, "Small", "صغير");
        } else if (AppPrefs.getTextSize(this).equals("large")) {
            sizeName = AppPrefs.pick(this, "Large", "كبير");
        }
        txtCurrent.setText(AppPrefs.pick(this, "Current choice:", "الاختيار الحالي:") + " " + languageName + " / " + sizeName);
        txtCurrent.setTextSize(AppPrefs.size(this, 15));
        AppPrefs.align(this, txtCurrent);

        AppPrefs.setAlignedText(this, R.id.txtPreview, "This is a preview of the selected text size.", "هذه معاينة لحجم الخط المختار.", 15);

        AppPrefs.setAlignedText(this, R.id.itemNotifications, "Notifications", "الإشعارات", 15);
        AppPrefs.setAlignedText(this, R.id.itemClearHistory, "Clear Watch History", "مسح سجل المشاهدة", 15);
        AppPrefs.setAlignedText(this, R.id.itemRateApp, "Rate App", "تقييم التطبيق", 15);
        AppPrefs.setAlignedText(this, R.id.itemShareApp, "Share App", "مشاركة التطبيق", 15);
        AppPrefs.setAlignedText(this, R.id.itemPrivacyPolicy, "Privacy Policy", "سياسة الخصوصية", 15);
        AppPrefs.setAlignedText(this, R.id.itemCookiesPolicy, "Cookies Policy", "سياسة ملفات تعريف الارتباط", 15);
        AppPrefs.setAlignedText(this, R.id.itemFeedback, "Feedback", "إرسال ملاحظات", 15);
    }
}
