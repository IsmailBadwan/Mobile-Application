package com.example.final_project;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class AboutUsActivity extends AppCompatActivity {

    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us);

        imgBack = findViewById(R.id.imgBack);

        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        AppPrefs.setText(this, R.id.txtScreenTitle, "About Us", "من نحن", 20);
        AppPrefs.setAlignedText(this, R.id.txtAboutName, "Movie Galaxy", "مجرة الأفلام", 20);
        AppPrefs.setAlignedText(this, R.id.txtAboutDesc,
                "Movie Galaxy is a movie discovery app that helps users browse thousands of movies, watch trailers.",
                "مجرة الأفلام هو تطبيق لاكتشاف الأفلام يساعد المستخدمين على تصفح آلاف الأفلام ومشاهدة العروض الترويجية.", 15);
        AppPrefs.setAlignedText(this, R.id.txtFeaturesTitle, "Features", "المميزات", 17);
        AppPrefs.setAlignedText(this, R.id.txtFeature1, "✔ Browse Movies", "✔ تصفح الأفلام", 15);
        AppPrefs.setAlignedText(this, R.id.txtFeature2, "✔ Search Movies", "✔ البحث عن الأفلام", 15);
        AppPrefs.setAlignedText(this, R.id.txtFeature3, "✔ Trending", "✔ الأفلام الرائجة", 15);
        AppPrefs.setAlignedText(this, R.id.txtFeature4, "✔ Top Rated", "✔ الأعلى تقييماً", 15);
        AppPrefs.setAlignedText(this, R.id.txtFeature5, "✔ Upcoming", "✔ القادمة قريباً", 15);
        AppPrefs.setAlignedText(this, R.id.txtFeature6, "✔ Favorites", "✔ المفضلة", 15);
        AppPrefs.setAlignedText(this, R.id.txtDeveloperTitle, "Developer", "المطورون", 17);
        AppPrefs.setAlignedText(this, R.id.txtDeveloperNames,
                "Ismail Badwan, Motaz Inshasi, Ahmed Abo Matrood",
                "إسماعيل بدوان، معتز إنشاصي، أحمد أبو مطرود", 15);
        AppPrefs.setAlignedText(this, R.id.txtVersion, "Version 1.0.0", "الإصدار 1.0.0", 15);
        AppPrefs.setAlignedText(this, R.id.txtThanks, "❤️ Thank you for using Movie Galaxy!", "❤️ شكراً لاستخدامك مجرة الأفلام!", 15);
    }
}
