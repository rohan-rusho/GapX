package com.examples.gapx;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextPriceA, editTextPriceB;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textGapResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00%");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextPriceA = findViewById(R.id.editTextPriceA);
        editTextPriceB = findViewById(R.id.editTextPriceB);
        btnCalc = findViewById(R.id.btnCalculateGap);
        btnCopy = findViewById(R.id.btnCopyGap);
        btnShare = findViewById(R.id.btnShareGap);
        btnReset = findViewById(R.id.btnResetGap);
        resultCard = findViewById(R.id.resultCardGapX);
        textGapResult = findViewById(R.id.textGapResult);

        resultCard.setVisibility(View.VISIBLE);
        textGapResult.setText("Percentage difference will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateGap();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateGap() {
        String priceAStr = editTextPriceA.getText().toString().trim();
        String priceBStr = editTextPriceB.getText().toString().trim();

        if (priceAStr.isEmpty() || priceBStr.isEmpty()) {
            Toast.makeText(this, "Enter both prices.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double a = Double.parseDouble(priceAStr);
            double b = Double.parseDouble(priceBStr);

            if (a < 0 || b < 0) {
                Toast.makeText(this, "Values must be positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            double diff = Math.abs(a - b);
            double percent = (b != 0) ? diff / b : 0;
            resultText = "Gap: " + format.format(percent);
            textGapResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("GapX Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextPriceA.setText("");
        editTextPriceB.setText("");
        resultText = "";
        textGapResult.setText("Percentage difference will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}