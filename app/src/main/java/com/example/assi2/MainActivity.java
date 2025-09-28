package com.example.assi2;

import android.os.Bundle;
import android.text.InputFilter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    EditText etWeight, etHeight;
    TextView tvResult, tvStatus;
    Button btnCalculate;

    DecimalFormat formatter = new DecimalFormat("#,###.##");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etWeight = findViewById(R.id.etWeight);
        etHeight = findViewById(R.id.etHeight);
        tvResult = findViewById(R.id.tvResult);
        tvStatus = findViewById(R.id.tvStatus);
        btnCalculate = findViewById(R.id.btnCalculate);

        etWeight.setFilters(new InputFilter[]{new digitInput(8, 2)});
        etHeight.setFilters(new InputFilter[]{new digitInput(8, 2)});

        btnCalculate.setOnClickListener(v -> {
            String strWeight = etWeight.getText().toString() ;
            String strHeight = etHeight.getText().toString() ;

            if (!strWeight.isEmpty() && !strHeight.isEmpty()) {
                double weight = Double.parseDouble(strWeight) ;
                double height = Double.parseDouble(strHeight) / 100 ;
                double bmi = weight / (height * height) ;

                String result = getString(R.string.bmi_value) + " " + formatter.format(bmi);
                tvResult.setText(result);

                if (bmi < 18.5) {
                    tvStatus.setText(R.string.underweight);
                    tvStatus.setTextColor(getColor(R.color.blue));
                } else if (bmi < 24.9) {
                    tvStatus.setText(R.string.normal);
                    tvStatus.setTextColor(getColor(R.color.green));
                } else if (bmi < 29.9) {
                    tvStatus.setText(R.string.overweight);
                    tvStatus.setTextColor(getColor(R.color.orange));
                } else {
                    tvStatus.setText(R.string.obese);
                    tvStatus.setTextColor(getColor(R.color.red));
                }
            }
        });
    }
}
