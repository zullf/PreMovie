package com.example.premovie;

import android.os.Parcel;
import android.os.Parcelable;

public class Movie implements Parcelable {
    private String title;
    private String description;
    private double rating;
    private int posterRes;
    private int audioRes;
    private String year;
    private String genre;
    private boolean isFavorite;
    private boolean isPlaying;

    public Movie(String title, String description, double rating, int posterRes, int audioRes, String year, String genre) {
        this.title = title;
        this.description = description;
        this.rating = rating;
        this.posterRes = posterRes;
        this.audioRes = audioRes;
        this.year = year;
        this.genre = genre;
        this.isFavorite = false;
        this.isPlaying = false;
    }

    protected Movie(Parcel in) {
        title = in.readString();
        description = in.readString();
        rating = in.readDouble();
        posterRes = in.readInt();
        audioRes = in.readInt();
        year = in.readString();
        genre = in.readString();
        isFavorite = in.readByte() != 0;
        isPlaying = in.readByte() != 0;
    }

    public static final Creator<Movie> CREATOR = new Creator<Movie>() {
        @Override
        public Movie createFromParcel(Parcel in) {
            return new Movie(in);
        }

        @Override
        public Movie[] newArray(int size) {
            return new Movie[size];
        }
    };

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public double getRating() { return rating; }
    public int getPosterRes() { return posterRes; }
    public int getAudioRes() { return audioRes; }
    public String getYear() { return year; }
    public String getGenre() { return genre; }
    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
    public boolean isPlaying() { return isPlaying; }
    public void setPlaying(boolean playing) { isPlaying = playing; }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(title);
        dest.writeString(description);
        dest.writeDouble(rating);
        dest.writeInt(posterRes);
        dest.writeInt(audioRes);
        dest.writeString(year);
        dest.writeString(genre);
        dest.writeByte((byte) (isFavorite ? 1 : 0));
        dest.writeByte((byte) (isPlaying ? 1 : 0));
    }
}
