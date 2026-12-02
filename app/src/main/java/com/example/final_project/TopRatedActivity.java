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
        movieList.add(new Movie("The Shawshank Redemption", "9.3", R.drawable.placeholder_cover));
        movieList.add(new Movie("The Godfather", "9.2", R.drawable.placeholder_cover));
        movieList.add(new Movie("The Dark Knight", "9.0", R.drawable.placeholder_cover));
        movieList.add(new Movie("Dune: Part Two", "8.9", R.drawable.placeholder_cover));
        movieList.add(new Movie("Inception", "8.8", R.drawable.placeholder_cover));
        movieList.add(new Movie("Oppenheimer", "8.7", R.drawable.placeholder_cover));
        movieList.add(new Movie("Interstellar", "8.6", R.drawable.placeholder_cover));
        movieList.add(new Movie("Deadpool & Wolverine", "8.2", R.drawable.placeholder_cover));
        movieList.add(new Movie("The Martian", "8.0", R.drawable.placeholder_cover));
        movieList.add(new Movie("Mission Impossible", "7.8", R.drawable.placeholder_cover));

        movieAdapter = new MovieAdapter(this, movieList);
        listTopRated.setAdapter(movieAdapter);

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
        AppPrefs.setText(this, R.id.txtScreenTitle, "Top Rated Movies", "الأفلام الأعلى تقييماً", 20);
    }
}
