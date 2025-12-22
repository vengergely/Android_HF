package com.example.hazi7;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class CustomRecyclerViewAdapter extends RecyclerView.Adapter<CustomRecyclerViewAdapter.ViewHolder> {

    private String[] names;
    private String[] infos;
    private Integer[] images;
    private Context context;

    public CustomRecyclerViewAdapter(Context context, String[] names, String[] infos, Integer[] images) {
        this.context = context;
        this.names = names;
        this.infos = infos;
        this.images = images;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.list_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.nev.setText(names[position]);
        holder.leiras.setText(infos[position]);
        holder.kep.setImageResource(images[position]);
    }

    @Override
    public int getItemCount() {
        return names.length;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nev;
        TextView leiras;
        ImageView kep;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            nev = itemView.findViewById(R.id.name);
            leiras = itemView.findViewById(R.id.description);
            kep = itemView.findViewById(R.id.image);
        }
    }
}