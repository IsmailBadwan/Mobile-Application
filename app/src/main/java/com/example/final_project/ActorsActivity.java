package com.example.final_project;

import android.os.Bundle;
import android.view.View;
import android.widget.GridView;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ActorsActivity extends AppCompatActivity {

    GridView gridActors;
    ArrayList<Actor> actorList;
    ActorAdapter actorAdapter;
    ImageView imgBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actors);

        gridActors = findViewById(R.id.gridActors);
        imgBack = findViewById(R.id.imgBack);

        actorList = new ArrayList<>();
        actorList.add(new Actor("Leonardo DiCaprio", R.drawable.placeholder_person));
        actorList.add(new Actor("Cillian Murphy", R.drawable.placeholder_person));
        actorList.add(new Actor("Margot Robbie", R.drawable.placeholder_person));
        actorList.add(new Actor("Ryan Gosling", R.drawable.placeholder_person));
        actorList.add(new Actor("Zendaya", R.drawable.placeholder_person));
        actorList.add(new Actor("Timothée Chalamet", R.drawable.placeholder_person));
        actorList.add(new Actor("Emma Stone", R.drawable.placeholder_person));
        actorList.add(new Actor("Tom Hardy", R.drawable.placeholder_person));
        actorList.add(new Actor("Florence Pugh", R.drawable.placeholder_person));
        actorList.add(new Actor("Michael B. Jordan", R.drawable.placeholder_person));
        actorList.add(new Actor("Anya Taylor-Joy", R.drawable.placeholder_person));
        actorList.add(new Actor("Robert Downey Jr.", R.drawable.placeholder_person));

        actorAdapter = new ActorAdapter(this, actorList);
        gridActors.setAdapter(actorAdapter);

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
        AppPrefs.setText(this, R.id.txtScreenTitle, "Actors", "الممثلون", 20);
    }
}
