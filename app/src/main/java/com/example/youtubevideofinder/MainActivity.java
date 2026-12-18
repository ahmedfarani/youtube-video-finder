package com.example.youtubevideofinder;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.youtubevideofinder.databinding.ActivityMainBinding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding mainBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(mainBinding.getRoot(),
                (v, insets) -> {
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

            if (isNetworkConnected()) {

                String query = mainBinding.editText.getText()
                        .toString().trim();

                // new FetchVideo().execute(query);

                Snackbar.make(view, "Search: " + query,
                        Snackbar.LENGTH_SHORT).show();

            } else {

                Snackbar.make(view, "Check Network Connection!",
                        Snackbar.LENGTH_SHORT).show();
            }
        });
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

                button.setEnabled(s.toString().trim().length() > 0);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
    }
}