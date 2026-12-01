package com.example.egz062023_2;

import android.os.Bundle;
import android.util.TypedValue;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final String[] quotes = {
            "Dzień dobry",
            "Good morning",
            "Buenos dias"
    };

    private int currentQuoteIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvSizeLabel = findViewById(R.id.tvSizeLabel);
        SeekBar sbFontSize = findViewById(R.id.sbFontSize);
        TextView tvQuote = findViewById(R.id.tvQuote);
        Button btnNextQuote = findViewById(R.id.btnNextQuote);

        tvQuote.setText(quotes[currentQuoteIndex]);

        sbFontSize.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (progress == 0) {
                    tvSizeLabel.setText("Rozmiar:");
                } else {
                    tvSizeLabel.setText("Rozmiar: " + progress);
                    tvQuote.setTextSize(TypedValue.COMPLEX_UNIT_SP, progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        btnNextQuote.setOnClickListener(view -> {
            currentQuoteIndex = (currentQuoteIndex + 1) % quotes.length;
            tvQuote.setText(quotes[currentQuoteIndex]);
        });
    }
}