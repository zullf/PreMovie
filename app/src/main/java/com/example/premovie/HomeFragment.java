package com.example.premovie;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import android.widget.FrameLayout;
import java.util.List;

public class HomeFragment extends Fragment implements MovieAdapter.OnItemClickListener {

    private RecyclerView rvMovies;
    private MovieAdapter adapter;
    private List<Movie> movieList;
    private MusicService musicService;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        
        rvMovies = view.findViewById(R.id.rv_movies);
        ImageView ivProfile = view.findViewById(R.id.iv_profile);
        
        rvMovies.setLayoutManager(new LinearLayoutManager(getContext()));
        
        movieList = DataRepository.getMovies();
        adapter = new MovieAdapter(movieList, this);
        rvMovies.setAdapter(adapter);

        ivProfile.setOnClickListener(v -> showStudentBottomSheet());
        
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
            for (Movie m : movieList) {
                m.setPlaying(m.getAudioRes() == currentRes);
            }
        } else {
            for (Movie m : movieList) m.setPlaying(false);
        }
        adapter.notifyDataSetChanged();
    }

    private void showStudentBottomSheet() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        View bottomSheetView = LayoutInflater.from(getContext()).inflate(R.layout.layout_student_info, null);
        bottomSheetDialog.setContentView(bottomSheetView);
        
        bottomSheetDialog.setOnShowListener(dialog -> {
            BottomSheetDialog d = (BottomSheetDialog) dialog;
            FrameLayout bottomSheet = d.findViewById(com.google.android.material.R.id.design_bottom_sheet);
            if (bottomSheet != null) {
                BottomSheetBehavior.from(bottomSheet).setState(BottomSheetBehavior.STATE_EXPANDED);
            }
        });

        bottomSheetDialog.show();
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
        adapter.notifyDataSetChanged();
    }

    @Override
    public void onPlayClick(Movie movie) {
        if (musicService == null) return;

        if (movie.isPlaying()) {
            musicService.pauseSong();
            movie.setPlaying(false);
        } else {
            for (Movie m : movieList) m.setPlaying(false);
            
            musicService.playSong(movie);
            movie.setPlaying(true);
        }
        adapter.notifyDataSetChanged();
    }
}
