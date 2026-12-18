package com.example.youtubevideofinder;

import android.os.AsyncTask;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;

public class FetchVideo extends AsyncTask<String, Void, ArrayList<Video>> {

    private final VideoListener listener;
    private String errorMessage;

    public interface VideoListener {

        void onLoading();

        void onSuccess(ArrayList<Video> videos);

        void onError(String message);
    }

    public FetchVideo(VideoListener listener) {
        this.listener = listener;
    }

    @Override
    protected void onPreExecute() {
        super.onPreExecute();

        listener.onLoading();
    }

    @Override
    protected ArrayList<Video> doInBackground(String... strings) {

        ArrayList<Video> videos = new ArrayList<>();

        try {

            String query = strings[0];
            String order = strings.length > 1 ? strings[1] : "relevance";
            String duration = strings.length > 2 ? strings[2] : "any";

            String result = NetworkUtils.getVideoInfo(query, order, duration);

            JSONObject jsonObject = new JSONObject(result);

            JSONArray itemsArray = jsonObject.getJSONArray("items");

            for (int i = 0; i < itemsArray.length(); i++) {

                JSONObject videoObject =
                        itemsArray.getJSONObject(i);

                JSONObject snippet =
                        videoObject.getJSONObject("snippet");

                String title = snippet.optString("title");

                String description =
                        snippet.optString("description");

                String publishTime =
                        snippet.optString("publishedAt");

                String channelTitle =
                        snippet.optString("channelTitle");

                String thumbnail = "";

                JSONObject thumbnails =
                        snippet.optJSONObject("thumbnails");

                if (thumbnails != null) {

                    JSONObject image =
                            thumbnails.optJSONObject("medium");

                    if (image == null) {
                        image = thumbnails.optJSONObject("default");
                    }

                    if (image != null) {
                        thumbnail = image.optString("url");
                    }
                }

                Video video = new Video(
                        title,
                        description,
                        publishTime,
                        channelTitle,
                        thumbnail
                );

                videos.add(video);
            }

        } catch (JSONException e) {

            errorMessage = "Unable to read YouTube results.";

        } catch (IOException e) {

            if (e instanceof java.net.UnknownHostException ||
                    e instanceof java.net.SocketTimeoutException) {

                errorMessage = "Check your internet connection.";

            } else {

                errorMessage = e.getMessage();

                if (errorMessage == null) {
                    errorMessage = "Network request failed.";
                }
            }
        }

        return videos;
    }

    @Override
    protected void onPostExecute(ArrayList<Video> videos) {
        super.onPostExecute(videos);

        if (errorMessage != null) {

            listener.onError(errorMessage);

        } else if (videos.isEmpty()) {

            listener.onError("No videos found.");

        } else {

            listener.onSuccess(videos);
        }
    }
}