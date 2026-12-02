package com.example.final_project;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class UpcomingActivity extends AppCompatActivity {

    ListView listUpcoming;
    ArrayList<Movie> movieList;
    MovieAdapter movieAdapter;
    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upcoming);

        listUpcoming = findViewById(R.id.listUpcoming);
        imgBack = findViewById(R.id.imgBack);

        movieList = new ArrayList<>();
        movieList.add(new Movie("Avatar 3", "?", R.drawable.placeholder_cover));
        movieList.add(new Movie("Mission Impossible 9", "?", R.drawable.placeholder_cover));
        movieList.add(new Movie("Zombieland 3", "?", R.drawable.placeholder_cover));

        movieAdapter = new MovieAdapter(this, movieList);
        listUpcoming.setAdapter(movieAdapter);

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
        AppPrefs.setText(this, R.id.txtScreenTitle, "Coming Soon", "قريباً", 20);
    }
}
