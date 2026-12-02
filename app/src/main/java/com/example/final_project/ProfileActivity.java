package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    ImageView imgBack, imgHome, imgFavorite, imgDownload;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        imgBack = findViewById(R.id.imgBack);
        imgHome = findViewById(R.id.imgHome);
        imgFavorite = findViewById(R.id.imgFavorite);
        imgDownload = findViewById(R.id.imgDownload);

        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        imgHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileActivity.this, HomeActivity.class);
                startActivity(intent);
                finish();
            }
        });

        imgFavorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileActivity.this, FavoriteActivity.class);
                startActivity(intent);
                finish();
            }
        });

        imgDownload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileActivity.this, DownloadActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        AppPrefs.setText(this, R.id.txtScreenTitle, "Profile", "الملف الشخصي", 20);
        AppPrefs.setText(this, R.id.txtProfileName, "Guest User", "مستخدم ضيف", 20);
        AppPrefs.setText(this, R.id.txtStatsTitle, "📊 Statistics", "📊 الإحصائيات", 16);
        AppPrefs.setAlignedText(this, R.id.txtStat1, "❤️ Favorites        42", "❤️ المفضلة        42", 15);
        AppPrefs.setAlignedText(this, R.id.txtStat2, "🔖 Watchlist        18", "🔖 قائمة المشاهدة        18", 15);
        AppPrefs.setAlignedText(this, R.id.txtStat3, "⭐ Rated        76", "⭐ التقييمات        76", 15);
        AppPrefs.setAlignedText(this, R.id.txtStat4, "🎬 Watched        125", "🎬 تمت مشاهدته        125", 15);
        AppPrefs.setText(this, R.id.txtFavGenresTitle, "🎭 Favorite Genres", "🎭 الأنواع المفضلة", 16);
        AppPrefs.setAlignedText(this, R.id.txtGenre1, "• Action", "• أكشن", 15);
        AppPrefs.setAlignedText(this, R.id.txtGenre2, "• Comedy", "• كوميديا", 15);
        AppPrefs.setAlignedText(this, R.id.txtGenre3, "• Adventure", "• مغامرة", 15);
    }
}
