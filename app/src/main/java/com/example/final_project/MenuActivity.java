package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        imgBack = findViewById(R.id.imgBack);

        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        findViewById(R.id.itemTrending).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, TrendingActivity.class);
                startActivity(intent);
            }
        });

        findViewById(R.id.itemLogout).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
        findViewById(R.id.itemTopRated).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, TopRatedActivity.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.itemUpcoming).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, UpcomingActivity.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.itemWatchList).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, WatchListActivity.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.itemWatchHistory).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, WatchHistoryActivity.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.itemGenres).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, GenresActivity.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.itemActors).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, ActorsActivity.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.itemSettings).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, SettingsActivity.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.itemContactUs).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, ContactUsActivity.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.itemAboutUs).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, AboutUsActivity.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.itemPopular).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, PopularActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        AppPrefs.setText(this, R.id.txtScreenTitle, "Menu", "القائمة", 20);
        AppPrefs.setText(this, R.id.txtMainHeader, "MAIN", "الرئيسية", 16);
        AppPrefs.setText(this, R.id.txtTrending, "Trending", "الرائج", 15);
        AppPrefs.setText(this, R.id.txtTopRated, "Top Rated", "الأعلى تقييماً", 15);
        AppPrefs.setText(this, R.id.txtUpcoming, "Upcoming", "القادمة", 15);
        AppPrefs.setText(this, R.id.txtPopular, "Most Popular", "الأكثر شعبية", 15);
        AppPrefs.setText(this, R.id.txtLibraryHeader, "LIBRARY", "المكتبة", 16);
        AppPrefs.setText(this, R.id.txtWatchList, "Watch List", "قائمة المشاهدة", 15);
        AppPrefs.setText(this, R.id.txtWatchHistory, "Watch History", "سجل المشاهدة", 15);
        AppPrefs.setText(this, R.id.txtBrowseHeader, "BROWSE", "استكشاف", 16);
        AppPrefs.setText(this, R.id.txtGenres, "Genres", "الأنواع", 15);
        AppPrefs.setText(this, R.id.txtActors, "Actors", "الممثلون", 15);
        AppPrefs.setText(this, R.id.txtOtherHeader, "OTHER", "أخرى", 16);
        AppPrefs.setText(this, R.id.txtSettings, "Settings", "الإعدادات", 15);
        AppPrefs.setText(this, R.id.txtContactUs, "Contact Us", "تواصل معنا", 15);
        AppPrefs.setText(this, R.id.txtAboutUs, "About Us", "من نحن", 15);
        AppPrefs.setText(this, R.id.txtLogout, "Logout", "تسجيل الخروج", 15);
    }
}
