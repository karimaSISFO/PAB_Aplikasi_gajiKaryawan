package com.example.gajikaryawan;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtGajiPokok, edtJamLembur;
    RadioGroup radioGroupJabatan;

    RadioButton rbStaff, rbManager;

    TextView txtTotalGaji;
    Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtGajiPokok = findViewById(R.id.edtGajiPokok);
        edtJamLembur = findViewById(R.id.edtJamLembur);

        radioGroupJabatan = findViewById(R.id.radioGroupJabatan);

        rbStaff = findViewById(R.id.rbStaff);
        rbManager = findViewById(R.id.rbManager);

        txtTotalGaji = findViewById(R.id.txtTotalGaji);

        btnReset = findViewById(R.id.btnReset);

        // Event TextWatcher
        edtGajiPokok.addTextChangedListener(textWatcher);
        edtJamLembur.addTextChangedListener(textWatcher);

        // Event Radio Button
        radioGroupJabatan.setOnCheckedChangeListener((group, checkedId) -> hitungGaji());

        // Tombol Reset
        btnReset.setOnClickListener(v -> {

            edtGajiPokok.setText("");
            edtJamLembur.setText("");

            radioGroupJabatan.clearCheck();

            txtTotalGaji.setText("Total Gaji : 0");
        });
    }

    TextWatcher textWatcher = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {

        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            hitungGaji();
        }

        @Override
        public void afterTextChanged(Editable s) {

        }
    };

    private void hitungGaji() {

        String gajiStr = edtGajiPokok.getText().toString();
        String lemburStr = edtJamLembur.getText().toString();

        if (gajiStr.isEmpty() || lemburStr.isEmpty()) {

            txtTotalGaji.setText("Total Gaji : 0");
            return;
        }

        double gajiPokok = Double.parseDouble(gajiStr);
        int jamLembur = Integer.parseInt(lemburStr);

        double bonusJabatan = 0;
        double uangLembur = jamLembur * 50000;

        // Bonus jabatan
        if (rbStaff.isChecked()) {

            bonusJabatan = 200000;

        } else if (rbManager.isChecked()) {

            bonusJabatan = 500000;
        }

        double totalGaji = gajiPokok + uangLembur + bonusJabatan;

        txtTotalGaji.setText("Total Gaji : Rp " + totalGaji);
    }
}