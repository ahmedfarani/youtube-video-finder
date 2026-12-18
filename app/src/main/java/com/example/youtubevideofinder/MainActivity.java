package com.example.youtubevideofinder;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.youtubevideofinder.databinding.ActivityMainBinding;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity
        implements FetchVideo.VideoListener {

    private ActivityMainBinding mainBinding;
    private FetchVideo fetchVideo;

    private static final String[] SORT_VALUES = {
            "relevance",
            "viewCount",
            "rating",
            "date"
    };

    private static final String[] DURATION_VALUES = {
            "any",
            "short",
            "medium",
            "long"
    };

    private boolean isLoading = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());

        mainBinding.recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        ViewCompat.setOnApplyWindowInsetsListener(
                mainBinding.getRoot(), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);

                    return insets;
                });

        mainBinding.searchButton.setEnabled(false);

        textWatcher(mainBinding.editText, mainBinding.searchButton);

        mainBinding.searchButton.setOnClickListener(view -> {
            searchVideos();
        });

        AdapterView.OnItemSelectedListener filterListener =
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(AdapterView<?> parent,
                                               View view,
                                               int position,
                                               long id) {

                        if (fetchVideo != null && !isLoading) {
                            searchVideos();
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {

                    }
                };

        mainBinding.sortSpinner.setOnItemSelectedListener(filterListener);

        mainBinding.durationSpinner.setOnItemSelectedListener(filterListener);
    }

    private void searchVideos() {

        String query = mainBinding.editText.getText()
                .toString().trim();

        if (query.isEmpty() || isLoading) {
            return;
        }

        if (!isNetworkConnected()) {

            Snackbar.make(mainBinding.getRoot(),
                    "Check Network Connection!",
                    Snackbar.LENGTH_SHORT).show();

            return;
        }

        int sortPosition =
                mainBinding.sortSpinner.getSelectedItemPosition();

        int durationPosition =
                mainBinding.durationSpinner.getSelectedItemPosition();

        String order = SORT_VALUES[sortPosition];

        String duration = DURATION_VALUES[durationPosition];

        fetchVideo = new FetchVideo(this);

        fetchVideo.execute(query, order, duration);
    }

    public boolean isNetworkConnected() {

        ConnectivityManager connMgr =
                getSystemService(ConnectivityManager.class);

        if (connMgr == null) {
            return false;
        }

        NetworkCapabilities capabilities =
                connMgr.getNetworkCapabilities(connMgr.getActiveNetwork());

        return capabilities != null &&
                capabilities.hasCapability(
                        NetworkCapabilities.NET_CAPABILITY_INTERNET
                );
    }

    public void textWatcher(EditText editText, Button button) {

        editText.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {

                button.setEnabled(!isLoading &&
                        s.toString().trim().length() > 0);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
    }

    @Override
    public void onLoading() {

        isLoading = true;

        mainBinding.sortSpinner.setEnabled(!isLoading);

        mainBinding.durationSpinner.setEnabled(!isLoading);

        mainBinding.progressBar.setVisibility(View.VISIBLE);

        mainBinding.searchButton.setEnabled(false);

        mainBinding.recyclerView.setAdapter(null);
    }

    @Override
    public void onSuccess(ArrayList<Video> videos) {

        stopLoading();

        VideoAdapter adapter = new VideoAdapter(videos);

        mainBinding.recyclerView.setAdapter(adapter);
    }

    @Override
    public void onError(String message) {

        stopLoading();

        Snackbar.make(mainBinding.getRoot(), message,
                Snackbar.LENGTH_LONG).show();
    }

    private void stopLoading() {

        isLoading = false;

        mainBinding.sortSpinner.setEnabled(!isLoading);

        mainBinding.durationSpinner.setEnabled(!isLoading);

        mainBinding.progressBar.setVisibility(View.INVISIBLE);

        mainBinding.searchButton.setEnabled(
                !mainBinding.editText.getText()
                        .toString().trim().isEmpty()
        );
    }

    @Override
    protected void onDestroy() {

        if (fetchVideo != null) {
            fetchVideo.cancel(true);
        }

        super.onDestroy();
    }
}