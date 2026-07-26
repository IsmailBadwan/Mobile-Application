package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    ListView listMovies;
    ArrayList<Movie> movieList;
    MovieAdapter movieAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        listMovies = findViewById(R.id.listMovies);

        movieList = new ArrayList<>();
        movieList.add(new Movie("Interstellar", "8.6", R.drawable.logo));
        movieList.add(new Movie("Inception", "8.8", R.drawable.logo));
        movieList.add(new Movie("The Martian", "8.0", R.drawable.logo));

        movieAdapter = new MovieAdapter(this, movieList);
        listMovies.setAdapter(movieAdapter);

        ImageView imgSearch = findViewById(R.id.imgSearch);
        imgSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, SearchActivity.class);
                startActivity(intent);
            }
        });
        ImageView imgMenu = findViewById(R.id.imgMenu);
        imgMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, MenuActivity.class);
                startActivity(intent);
            }
        });
    }
}