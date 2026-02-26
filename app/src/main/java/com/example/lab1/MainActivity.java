package com.example.lab1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RadioGroup rgProductType = findViewById(R.id.rgProductType);
        RadioGroup rgCompany = findViewById(R.id.rgCompany);
        TextView tvResult = findViewById(R.id.tvResult);
        Button btnOk = findViewById(R.id.btnOk);
        Button btnCancel = findViewById(R.id.btnCancel);

        btnOk.setOnClickListener(v -> {
            int typeId = rgProductType.getCheckedRadioButtonId();
            int companyId = rgCompany.getCheckedRadioButtonId();

            if (typeId == -1 || companyId == -1) {
                Toast.makeText(this,
                        "Будь ласка, виберіть тип товару та фірму",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            String typeText = ((RadioButton) findViewById(typeId)).getText().toString();
            String companyText = ((RadioButton) findViewById(companyId)).getText().toString();

            tvResult.setText("Вибрано: " + typeText + ", фірма: " + companyText);
        });

        btnCancel.setOnClickListener(v -> {
            tvResult.setText("");
            rgProductType.clearCheck();
            rgCompany.clearCheck();
        });
    }
}