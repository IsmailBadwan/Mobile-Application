package com.example.final_project;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class WatchHistoryActivity extends AppCompatActivity {

    ListView listWatchHistory;
    ArrayList<Movie> movieList;
    MovieAdapter movieAdapter;
    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_watch_history);

        listWatchHistory = findViewById(R.id.listWatchHistory);
        imgBack = findViewById(R.id.imgBack);

        movieList = new ArrayList<>();
        movieList.add(new Movie("Inception", "8.8", R.drawable.logo));
        movieList.add(new Movie("The Dark Knight", "9.0", R.drawable.logo));
        movieList.add(new Movie("Deadpool & Wolverine", "8.2", R.drawable.logo));

        movieAdapter = new MovieAdapter(this, movieList);
        listWatchHistory.setAdapter(movieAdapter);

        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}