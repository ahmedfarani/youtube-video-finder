package com.example.youtubevideofinder;

import java.io.IOException;

import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class NetworkUtils {

    private static final String BASE_URL =
            "https://www.googleapis.com/youtube/v3/search";

    private static final String API_KEY =
            BuildConfig.YOUTUBE_API_KEY;

    private static final OkHttpClient client =
            new OkHttpClient();

    public static String getVideoInfo(String query, String order,
                                      String duration) throws IOException {

        if (API_KEY.trim().isEmpty()) {
            throw new IOException("YouTube API key is missing.");
        }

        HttpUrl url = HttpUrl.get(BASE_URL)
                .newBuilder()
                .addQueryParameter("part", "snippet")
                .addQueryParameter("type", "video")
                .addQueryParameter("q", query)
                .addQueryParameter("order", order)
                .addQueryParameter("videoDuration", duration)
                .addQueryParameter("maxResults", "10")
                .addQueryParameter("key", API_KEY)
                .build();

        Request request = new Request.Builder()
                .url(url)
                .build();

        try (Response response = client.newCall(request).execute()) {

            ResponseBody body = response.body();

            if (!response.isSuccessful()) {

                if (response.code() == 400 || response.code() == 401) {
                    throw new IOException(
                            "Invalid request. Check your YouTube API key."
                    );
                }

                if (response.code() == 403) {
                    throw new IOException(
                            "Access denied. Check API permissions or quota."
                    );
                }

                throw new IOException(
                        "YouTube API Error: " + response.code()
                );
            }

            if (body == null) {
                throw new IOException("Empty response from YouTube.");
            }

            return body.string();
        }
    }
}