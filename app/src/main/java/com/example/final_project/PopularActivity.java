package com.example.final_project;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PopularActivity extends AppCompatActivity {

    RecyclerView recyclerMovies;
    ArrayList<Movie> movieList;
    MovieGridAdapter movieGridAdapter;
    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_popular);

        recyclerMovies = findViewById(R.id.recyclerMovies);
        imgBack = findViewById(R.id.imgBack);

        movieList = new ArrayList<>();
        movieList.add(new Movie("Dune: Part Two", "8.9", R.drawable.placeholder_cover));
        movieList.add(new Movie("Oppenheimer", "8.7", R.drawable.placeholder_cover));
        movieList.add(new Movie("Deadpool & Wolverine", "8.2", R.drawable.placeholder_cover));
        movieList.add(new Movie("Barbie", "7.0", R.drawable.placeholder_cover));
        movieList.add(new Movie("Interstellar", "8.6", R.drawable.placeholder_cover));
        movieList.add(new Movie("Inception", "8.8", R.drawable.placeholder_cover));
        movieList.add(new Movie("The Dark Knight", "9.0", R.drawable.placeholder_cover));
        movieList.add(new Movie("The Martian", "8.0", R.drawable.placeholder_cover));
        movieList.add(new Movie("Zombieland", "7.6", R.drawable.placeholder_cover));
        movieList.add(new Movie("Mission Impossible", "7.8", R.drawable.placeholder_cover));
        movieList.add(new Movie("The Godfather", "9.2", R.drawable.placeholder_cover));
        movieList.add(new Movie("The Shawshank Redemption", "9.3", R.drawable.placeholder_cover));

        movieGridAdapter = new MovieGridAdapter(this, movieList);
        recyclerMovies.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerMovies.setAdapter(movieGridAdapter);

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
        AppPrefs.setText(this, R.id.txtScreenTitle, "Most Popular", "الأكثر شعبية", 20);
        AppPrefs.setText(this, R.id.txtFilter, "Filter", "تصفية", 14);
    }
}
