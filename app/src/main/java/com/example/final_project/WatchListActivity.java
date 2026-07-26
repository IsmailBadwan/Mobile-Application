package com.example.final_project;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class WatchListActivity extends AppCompatActivity {

    ListView listWatchList;
    ArrayList<Movie> movieList;
    MovieAdapter movieAdapter;
    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_watch_list);

        listWatchList = findViewById(R.id.listWatchList);
        imgBack = findViewById(R.id.imgBack);

        movieList = new ArrayList<>();
        movieList.add(new Movie("Interstellar", "8.6", R.drawable.logo));
        movieList.add(new Movie("Oppenheimer", "8.7", R.drawable.logo));
        movieList.add(new Movie("The Godfather", "9.2", R.drawable.logo));

        movieAdapter = new MovieAdapter(this, movieList);
        listWatchList.setAdapter(movieAdapter);

        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}