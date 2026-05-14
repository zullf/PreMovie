package com.example.premovie;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DetailFragment extends Fragment {

    private static final String ARG_MOVIE = "movie";
    private Movie movie;
    private MusicService musicService;
    private ImageView ivFavorite;
    private Button btnPlaySoundtrack;
    private SeekBar sbSoundtrack;
    private Handler handler = new Handler();
    private Runnable updateSeekBar;

    public static DetailFragment newInstance(Movie movie) {
        DetailFragment fragment = new DetailFragment();
        Bundle args = new Bundle();
        args.putParcelable(ARG_MOVIE, movie);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            movie = getArguments().getParcelable(ARG_MOVIE);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        ImageView ivBack = view.findViewById(R.id.iv_back);
        ImageView ivPoster = view.findViewById(R.id.iv_detail_poster);
        TextView tvTitle = view.findViewById(R.id.tv_detail_title);
        TextView tvInfo = view.findViewById(R.id.tv_detail_info);
        TextView tvRating = view.findViewById(R.id.tv_detail_rating);
        TextView tvDescription = view.findViewById(R.id.tv_detail_description);
        btnPlaySoundtrack = view.findViewById(R.id.btn_play_soundtrack);
        ivFavorite = view.findViewById(R.id.iv_detail_favorite);
        sbSoundtrack = view.findViewById(R.id.sb_soundtrack);

        ivBack.setOnClickListener(v -> {
            if (getParentFragmentManager() != null) {
                getParentFragmentManager().popBackStack();
            }
        });

        if (movie != null) {
            ivPoster.setImageResource(movie.getPosterRes());
            tvTitle.setText(movie.getTitle());
            tvInfo.setText(movie.getYear() + " | " + movie.getGenre());
            tvRating.setText("★ " + movie.getRating());
            tvDescription.setText(movie.getDescription());
            updateFavoriteIcon();

            btnPlaySoundtrack.setOnClickListener(v -> toggleSoundtrack());

            ivFavorite.setOnClickListener(v -> {
                movie.setFavorite(!movie.isFavorite());
                updateFavoriteIcon();
                String message = movie.isFavorite() ? "Added to Favorites" : "Removed from Favorites";
                Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
            });

            setupSeekBar();
        }

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getActivity() instanceof MainActivity) {
            musicService = ((MainActivity) getActivity()).getMusicService();
            updateUIState();
        }
    }

    private void updateUIState() {
        if (musicService != null && musicService.getCurrentAudioRes() == movie.getAudioRes()) {
            boolean isPlaying = musicService.isPlaying();
            updateButtonState(isPlaying);
            if (isPlaying) {
                sbSoundtrack.setMax(musicService.getDuration());
                handler.post(updateSeekBar);
            }
        } else {
            updateButtonState(false);
            sbSoundtrack.setProgress(0);
        }
    }

    private void updateFavoriteIcon() {
        if (movie.isFavorite()) {
            ivFavorite.setImageResource(R.drawable.ic_favorite);
        } else {
            ivFavorite.setImageResource(android.R.drawable.btn_star_big_off);
        }
    }

    private void setupSeekBar() {
        sbSoundtrack.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser && musicService != null && musicService.getCurrentAudioRes() == movie.getAudioRes()) {
                    musicService.seekTo(progress);
                }
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                handler.removeCallbacks(updateSeekBar);
            }
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (musicService != null && musicService.isPlaying()) {
                    handler.post(updateSeekBar);
                }
            }
        });

        updateSeekBar = new Runnable() {
            @Override
            public void run() {
                if (musicService != null && musicService.isPlaying() && musicService.getCurrentAudioRes() == movie.getAudioRes()) {
                    sbSoundtrack.setProgress(musicService.getCurrentPosition());
                    handler.postDelayed(this, 1000);
                }
            }
        };
    }

    private void toggleSoundtrack() {
        if (musicService == null) return;

        if (musicService.isPlaying() && musicService.getCurrentAudioRes() == movie.getAudioRes()) {
            musicService.pauseSong();
            updateButtonState(false);
            handler.removeCallbacks(updateSeekBar);
        } else {
            musicService.playSong(movie);
            updateButtonState(true);
            sbSoundtrack.setMax(musicService.getDuration());
            handler.post(updateSeekBar);
        }
    }

    private void updateButtonState(boolean isPlaying) {
        if (isPlaying) {
            btnPlaySoundtrack.setText("Pause Soundtrack");
            btnPlaySoundtrack.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_pause, 0, 0, 0);
        } else {
            btnPlaySoundtrack.setText("Play Soundtrack");
            btnPlaySoundtrack.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_play, 0, 0, 0);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(updateSeekBar);
    }
}
