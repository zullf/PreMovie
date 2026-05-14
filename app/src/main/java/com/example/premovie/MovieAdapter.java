package com.example.premovie;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private List<Movie> movieList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Movie movie);
        void onFavoriteClick(Movie movie);
        void onPlayClick(Movie movie);
    }

    public MovieAdapter(List<Movie> movieList, OnItemClickListener listener) {
        this.movieList = movieList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movieList.get(position);
        holder.tvTitle.setText(movie.getTitle());
        holder.tvYear.setText("(" + movie.getYear() + ")");
        holder.tvGenre.setText(movie.getGenre());
        holder.tvRating.setText("★ " + movie.getRating());
        holder.ivPoster.setImageResource(movie.getPosterRes());
        
        int favoriteColor = movie.isFavorite() ? 
            ContextCompat.getColor(holder.itemView.getContext(), R.color.favorite_active) :
            ContextCompat.getColor(holder.itemView.getContext(), R.color.favorite_inactive);
        
        holder.ivFavorite.setColorFilter(favoriteColor);

        holder.ivPlay.setImageResource(movie.isPlaying() ? R.drawable.ic_pause : R.drawable.ic_play);

        holder.itemView.setOnClickListener(v -> listener.onItemClick(movie));
        holder.ivFavorite.setOnClickListener(v -> listener.onFavoriteClick(movie));
        holder.ivPlay.setOnClickListener(v -> listener.onPlayClick(movie));
    }

    @Override
    public int getItemCount() {
        return movieList.size();
    }

    public void updateData(List<Movie> newList) {
        this.movieList = newList;
        notifyDataSetChanged();
    }

    static class MovieViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPoster, ivFavorite, ivPlay;
        TextView tvTitle, tvYear, tvGenre, tvRating;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPoster = itemView.findViewById(R.id.iv_poster);
            ivFavorite = itemView.findViewById(R.id.iv_favorite);
            ivPlay = itemView.findViewById(R.id.iv_play);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvYear = itemView.findViewById(R.id.tv_year);
            tvGenre = itemView.findViewById(R.id.tv_genre);
            tvRating = itemView.findViewById(R.id.tv_rating);
        }
    }
}
