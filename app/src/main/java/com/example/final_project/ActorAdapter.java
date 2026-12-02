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

public class ActorAdapter extends ArrayAdapter<Actor> {

    public ActorAdapter(Context context, ArrayList<Actor> actors) {
        super(context, 0, actors);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        Actor actor = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_actor, parent, false);
        }

        ImageView imgActorPhoto = convertView.findViewById(R.id.imgActorPhoto);
        TextView txtActorName = convertView.findViewById(R.id.txtActorName);

        imgActorPhoto.setImageResource(actor.getPhoto());
        txtActorName.setText(actor.getName());

        txtActorName.setTextSize(AppPrefs.size(getContext(), 14));

        return convertView;
    }
}