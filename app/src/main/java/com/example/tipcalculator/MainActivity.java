package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etBillAmount;
    private SeekBar seekBarTip;
    private TextView tvTipPercent, tvPeopleCount, tvTipAmount, tvTotalBill, tvPerPerson;
    private Button btnMinus, btnPlus;

    private int tipPercent = 15;
    private int peopleCount = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etBillAmount = findViewById(R.id.etBillAmount);
        seekBarTip = findViewById(R.id.seekBarTip);
        tvTipPercent = findViewById(R.id.tvTipPercent);
        tvPeopleCount = findViewById(R.id.tvPeopleCount);
        tvTipAmount = findViewById(R.id.tvTipAmount);
        tvTotalBill = findViewById(R.id.tvTotalBill);
        tvPerPerson = findViewById(R.id.tvPerPerson);
        btnMinus = findViewById(R.id.btnMinus);
        btnPlus = findViewById(R.id.btnPlus);

        // Live update when bill amount changes
        etBillAmount.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Live update when tip slider moves
        seekBarTip.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tipPercent = progress;
                tvTipPercent.setText(tipPercent + "%");
                calculateTip();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Minus button
        btnMinus.setOnClickListener(v -> {
            if (peopleCount > 1) {
                peopleCount--;
                tvPeopleCount.setText(String.valueOf(peopleCount));
                calculateTip();
            }
        });

        // Plus button
        btnPlus.setOnClickListener(v -> {
            peopleCount++;
            tvPeopleCount.setText(String.valueOf(peopleCount));
            calculateTip();
        });

        calculateTip();
    }

    private void calculateTip() {
        String billText = etBillAmount.getText().toString().trim();
        double billAmount = 0.0;

        if (!billText.isEmpty()) {
            try {
                billAmount = Double.parseDouble(billText);
            } catch (NumberFormatException e) {
                billAmount = 0.0;
            }
        }

        double tipAmount = billAmount * tipPercent / 100.0;
        double totalBill = billAmount + tipAmount;
        double perPerson = totalBill / peopleCount;

        tvTipAmount.setText(String.format(Locale.getDefault(), "₹%.2f", tipAmount));
        tvTotalBill.setText(String.format(Locale.getDefault(), "₹%.2f", totalBill));
        tvPerPerson.setText(String.format(Locale.getDefault(), "₹%.2f", perPerson));
    }
}