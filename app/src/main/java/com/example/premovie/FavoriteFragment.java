package com.example.premovie;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FavoriteFragment extends Fragment implements MovieAdapter.OnItemClickListener {

    private RecyclerView rvFavoriteMovies;
    private TextView tvNoFavorites;
    private MovieAdapter adapter;
    private List<Movie> favoriteMovies;
    private MusicService musicService;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favorite, container, false);
        rvFavoriteMovies = view.findViewById(R.id.rv_favorite_movies);
        tvNoFavorites = view.findViewById(R.id.tv_no_favorites);
        
        rvFavoriteMovies.setLayoutManager(new LinearLayoutManager(getContext()));
        
        favoriteMovies = DataRepository.getFavoriteMovies();
        updateVisibility();

        adapter = new MovieAdapter(favoriteMovies, this);
        rvFavoriteMovies.setAdapter(adapter);
        
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getActivity() instanceof MainActivity) {
            musicService = ((MainActivity) getActivity()).getMusicService();
            updateListState();
        }
    }

    private void updateListState() {
        if (musicService != null && musicService.isPlaying()) {
            int currentRes = musicService.getCurrentAudioRes();
            for (Movie m : favoriteMovies) {
                m.setPlaying(m.getAudioRes() == currentRes);
            }
        } else {
            for (Movie m : favoriteMovies) m.setPlaying(false);
        }
        adapter.notifyDataSetChanged();
    }

    private void updateVisibility() {
        if (favoriteMovies.isEmpty()) {
            tvNoFavorites.setVisibility(View.VISIBLE);
            rvFavoriteMovies.setVisibility(View.GONE);
        } else {
            tvNoFavorites.setVisibility(View.GONE);
            rvFavoriteMovies.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onItemClick(Movie movie) {
        DetailFragment detailFragment = DetailFragment.newInstance(movie);
        getParentFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, detailFragment)
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void onFavoriteClick(Movie movie) {
        movie.setFavorite(!movie.isFavorite());
        favoriteMovies = DataRepository.getFavoriteMovies();
        adapter.updateData(favoriteMovies);
        updateVisibility();
    }

    @Override
    public void onPlayClick(Movie movie) {
        if (musicService == null) return;

        if (movie.isPlaying()) {
            musicService.pauseSong();
            movie.setPlaying(false);
        } else {
            // Reset others in the current list
            for (Movie m : favoriteMovies) m.setPlaying(false);
            
            musicService.playSong(movie);
            movie.setPlaying(true);
        }
        adapter.notifyDataSetChanged();
    }
}
