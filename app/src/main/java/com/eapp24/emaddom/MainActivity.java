package com.eapp24.emaddom;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

public class MainActivity extends AppCompatActivity {

    private EditText inputText;
    private Button btnCount;
    private CardView inputCard, resultCard;
    private AppCompatButton btnCopy, btnShare, btnReset;
    private TextView textResult, textResultLabel;
    private LinearLayout actionButtons;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputText       = findViewById(R.id.inputText);
        btnCount        = findViewById(R.id.btnCount);
        inputCard       = findViewById(R.id.inputCard);
        resultCard      = findViewById(R.id.resultCard);
        btnCopy         = findViewById(R.id.btnCopy);
        btnShare        = findViewById(R.id.btnShare);
        btnReset        = findViewById(R.id.btnReset);
        textResult      = findViewById(R.id.textResult);
        textResultLabel = findViewById(R.id.textResultLabel);
        actionButtons   = findViewById(R.id.actionButtons);

        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCount.setOnClickListener(v -> {
            String text = inputText.getText().toString();
            if (TextUtils.isEmpty(text)) {
                Toast.makeText(this, "Please enter some text.", Toast.LENGTH_SHORT).show();
                return;
            }
            String result = countVowelsAndConsonants(text);
            textResult.setText(result);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        });

        btnCopy.setOnClickListener(v -> {
            String result = textResult.getText().toString();
            if (!result.isEmpty()) {
                ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("Vowel & Consonant Count", result);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
            }
        });

        btnShare.setOnClickListener(v -> {
            String result = textResult.getText().toString();
            if (!result.isEmpty()) {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, "Vowel & Consonant Count:\n" + result);
                startActivity(Intent.createChooser(shareIntent, "Share count"));
            }
        });

        btnReset.setOnClickListener(v -> {
            inputText.setText("");
            textResult.setText("");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        });
    }

    private String countVowelsAndConsonants(String text) {
        int vowels = 0;
        int consonants = 0;
        text = text.toLowerCase();
        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                if ("aeiou".indexOf(c) >= 0) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        return "Vowels: " + vowels + "\nConsonants: " + consonants;
    }
}