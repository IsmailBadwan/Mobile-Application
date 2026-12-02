package com.example.final_project;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class GenresActivity extends AppCompatActivity {

    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_genres);

        imgBack = findViewById(R.id.imgBack);

        fillMovieRow(R.id.actionMovie1, "Deadpool & Wolverine", "8.2");
        fillMovieRow(R.id.actionMovie2, "Dune: Part Two", "8.9");

        fillMovieRow(R.id.comedyMovie1, "Barbie", "7.0");
        fillMovieRow(R.id.comedyMovie2, "Zombieland", "7.6");

        fillMovieRow(R.id.dramaMovie1, "The Shawshank Redemption", "9.3");
        fillMovieRow(R.id.dramaMovie2, "Interstellar", "8.6");

        fillMovieRow(R.id.historyMovie1, "Oppenheimer", "8.7");
        fillMovieRow(R.id.historyMovie2, "The Godfather", "9.2");

        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void fillMovieRow(int includeId, String name, String rate) {
        View row = findViewById(includeId);
        ImageView imgCover = row.findViewById(R.id.imgCover);
        TextView txtMovieName = row.findViewById(R.id.txtMovieName);
        TextView txtMovieRate = row.findViewById(R.id.txtMovieRate);

        imgCover.setImageResource(R.drawable.placeholder_cover);
        txtMovieName.setText(name);
        txtMovieRate.setText(rate);
        txtMovieName.setTextSize(AppPrefs.size(this, 18));
        txtMovieRate.setTextSize(AppPrefs.size(this, 14));
    }

    @Override
    protected void onResume() {
        super.onResume();
        AppPrefs.setText(this, R.id.txtScreenTitle, "Genres", "الأنواع", 20);
        AppPrefs.setText(this, R.id.txtActionHeader, "ACTION", "أكشن", 16);
        AppPrefs.setText(this, R.id.txtComedyHeader, "COMEDY", "كوميديا", 16);
        AppPrefs.setText(this, R.id.txtDramaHeader, "DRAMA", "دراما", 16);
        AppPrefs.setText(this, R.id.txtHistoryHeader, "HISTORY", "تاريخي", 16);
    }
}
