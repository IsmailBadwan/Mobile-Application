package com.example.final_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MovieGridAdapter extends RecyclerView.Adapter<MovieGridAdapter.ViewHolder> {

    Context context;
    ArrayList<Movie> movies;

    public MovieGridAdapter(Context context, ArrayList<Movie> movies) {
        this.context = context;
        this.movies = movies;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgCover, imgHeart;
        TextView txtMovieName, txtMovieRate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgCover = itemView.findViewById(R.id.imgCover);
            imgHeart = itemView.findViewById(R.id.imgHeart);
            txtMovieName = itemView.findViewById(R.id.txtMovieName);
            txtMovieRate = itemView.findViewById(R.id.txtMovieRate);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_movie_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final Movie movie = movies.get(position);

        holder.imgCover.setImageResource(movie.getCoverImage());
        holder.txtMovieName.setText(movie.getName());
        holder.txtMovieRate.setText(movie.getRate());
        holder.txtMovieName.setTextSize(AppPrefs.size(context, 14));
        holder.txtMovieRate.setTextSize(AppPrefs.size(context, 15));

        holder.imgHeart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, movie.getName() + " added to favorites", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }
}