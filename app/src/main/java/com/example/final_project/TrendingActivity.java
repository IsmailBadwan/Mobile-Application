package com.example.final_project;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class TrendingActivity extends AppCompatActivity {

    ListView listTrending;
    ArrayList<Movie> movieList;
    MovieAdapter movieAdapter;
    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trending);

        listTrending = findViewById(R.id.listTrending);
        imgBack = findViewById(R.id.imgBack);

        movieList = new ArrayList<>();
        movieList.add(new Movie("Dune: Part Two", "8.9", R.drawable.logo));
        movieList.add(new Movie("Oppenheimer", "8.7", R.drawable.logo));
        movieList.add(new Movie("Deadpool & Wolverine", "8.2", R.drawable.logo));

        movieAdapter = new MovieAdapter(this, movieList);
        listTrending.setAdapter(movieAdapter);

        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}