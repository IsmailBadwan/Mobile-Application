package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class FavoriteActivity extends AppCompatActivity {

    ListView listFavorites;
    ArrayList<Movie> movieList;
    MovieAdapter movieAdapter;
    ImageView imgBack, imgHome, imgDownload;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);

        listFavorites = findViewById(R.id.listFavorites);
        imgBack = findViewById(R.id.imgBack);
        imgHome = findViewById(R.id.imgHome);
        imgDownload = findViewById(R.id.imgDownload);

        movieList = new ArrayList<>();
        movieList.add(new Movie("Interstellar", "8.6", R.drawable.placeholder_cover));
        movieList.add(new Movie("The Dark Knight", "9.0", R.drawable.placeholder_cover));
        movieList.add(new Movie("Dune: Part Two", "8.9", R.drawable.placeholder_cover));
        movieList.add(new Movie("Inception", "8.8", R.drawable.placeholder_cover));
        movieList.add(new Movie("The Godfather", "9.2", R.drawable.placeholder_cover));
        movieList.add(new Movie("Oppenheimer", "8.7", R.drawable.placeholder_cover));
        movieList.add(new Movie("The Shawshank Redemption", "9.3", R.drawable.placeholder_cover));
        movieList.add(new Movie("Deadpool & Wolverine", "8.2", R.drawable.placeholder_cover));
        movieList.add(new Movie("The Martian", "8.0", R.drawable.placeholder_cover));
        movieList.add(new Movie("Barbie", "7.0", R.drawable.placeholder_cover));

        movieAdapter = new MovieAdapter(this, movieList, true, false);
        listFavorites.setAdapter(movieAdapter);

        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        imgHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(FavoriteActivity.this, HomeActivity.class);
                startActivity(intent);
                finish();
            }
        });

        imgDownload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(FavoriteActivity.this, DownloadActivity.class);
                startActivity(intent);
                finish();
            }
        });
        ImageView imgProfile = findViewById(R.id.imgProfile);
        imgProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(FavoriteActivity.this, ProfileActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        AppPrefs.setText(this, R.id.txtScreenTitle, "Favorites", "المفضلة", 20);
    }
}
