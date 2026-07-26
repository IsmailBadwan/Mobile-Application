package com.example.final_project;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class TopRatedActivity extends AppCompatActivity {

    ListView listTopRated;
    ArrayList<Movie> movieList;
    MovieAdapter movieAdapter;
    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_top_rated);

        listTopRated = findViewById(R.id.listTopRated);
        imgBack = findViewById(R.id.imgBack);

        movieList = new ArrayList<>();
        movieList.add(new Movie("The Shawshank Redemption", "9.3", R.drawable.logo));
        movieList.add(new Movie("The Godfather", "9.2", R.drawable.logo));
        movieList.add(new Movie("The Dark Knight", "9.0", R.drawable.logo));

        movieAdapter = new MovieAdapter(this, movieList);
        listTopRated.setAdapter(movieAdapter);

        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}