package com.example.youtubevideofinder;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.youtubevideofinder.databinding.VideoItemBinding;

import java.util.ArrayList;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoViewHolder> {

    private final ArrayList<Video> videos;

    public VideoAdapter(ArrayList<Video> videos) {
        this.videos = videos;
    }

    @NonNull
    @Override
    public VideoViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        VideoItemBinding binding = VideoItemBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );

        return new VideoViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(
            @NonNull VideoViewHolder holder, int position) {

        Video video = videos.get(position);

        holder.binding.titleTextView.setText(video.getTitle());

        holder.binding.descriptionTextView.setText(
                video.getDescription()
        );

        holder.binding.publishTimeTextView.setText(
                video.getPublishTime()
        );

        holder.binding.channelTitleTextView.setText(
                video.getChannelTitle()
        );

        Glide.with(holder.itemView)
                .load(video.getThumbnail())
                .centerCrop()
                .into(holder.binding.thumbnailImageView);
    }

    @Override
    public int getItemCount() {
        return videos.size();
    }

    public static class VideoViewHolder extends RecyclerView.ViewHolder {

        private final VideoItemBinding binding;

        public VideoViewHolder(VideoItemBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}