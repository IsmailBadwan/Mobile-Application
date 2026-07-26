package com.example.final_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.ArrayList;

public class MovieAdapter extends ArrayAdapter<Movie> {

    public MovieAdapter(Context context, ArrayList<Movie> movies) {
        super(context, 0, movies);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        Movie movie = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_movie, parent, false);
        }

        ImageView imgCover = convertView.findViewById(R.id.imgCover);
        TextView txtMovieName = convertView.findViewById(R.id.txtMovieName);
        TextView txtMovieRate = convertView.findViewById(R.id.txtMovieRate);

        imgCover.setImageResource(movie.getCoverImage());
        txtMovieName.setText(movie.getName());
        txtMovieRate.setText(movie.getRate());

        return convertView;
    }
}