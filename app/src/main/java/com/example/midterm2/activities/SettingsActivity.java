package com.example.midterm2.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.example.midterm2.R;
import com.example.midterm2.utils.SharedPrefManager;

public class SettingsActivity extends AppCompatActivity {

    private Switch switchDark;
    private SeekBar seekFont;
    private TextView tvFont;

    private void applyTheme() {
        boolean dark = SharedPrefManager.isDarkMode(this);
        AppCompatDelegate.setDefaultNightMode(
                dark ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
        );
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        applyTheme();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        switchDark = findViewById(R.id.switchDarkMode);
        seekFont = findViewById(R.id.seekFontSize);
        tvFont = findViewById(R.id.tvFontSize);
        Button btnSave = findViewById(R.id.btnSaveSettings);

        boolean dark = SharedPrefManager.isDarkMode(this);
        int font = SharedPrefManager.getFontSizeSp(this);

        switchDark.setChecked(dark);
        seekFont.setProgress(Math.max(0, font - 10)); // range 10..30 via progress 0..20
        tvFont.setText(getString(R.string.font_size) + " (" + font + "sp)");

        seekFont.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int f = 10 + progress;
                tvFont.setText(getString(R.string.font_size) + " (" + f + "sp)");
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        btnSave.setOnClickListener(v -> {
            boolean d = switchDark.isChecked();
            int f = 10 + seekFont.getProgress();
            SharedPrefManager.setDarkMode(this, d);
            SharedPrefManager.setFontSizeSp(this, f);
            Toast.makeText(this, "Saved. Restart activities to apply.", Toast.LENGTH_SHORT).show();
            // Apply immediately for next activities:
            AppCompatDelegate.setDefaultNightMode(
                    d ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
            );
        });
    }
}