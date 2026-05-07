package com.example.slip5b;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.graphics.Typeface;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText etName;
    CheckBox cbBold, cbItalic, cbUnderline;
    RadioGroup radioGroupColor;
    Button btnShow, btnClear, btnExit;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        cbBold = findViewById(R.id.cbBold);
        cbItalic = findViewById(R.id.cbItalic);
        cbUnderline = findViewById(R.id.cbUnderline);
        radioGroupColor = findViewById(R.id.radioGroupColor);
        btnShow = findViewById(R.id.btnShow);
        btnClear = findViewById(R.id.btnClear);
        btnExit = findViewById(R.id.btnExit);
        tvResult = findViewById(R.id.tvResult);

        // Display Button
        btnShow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = etName.getText().toString();
                String message = "Hello " + name;

                tvResult.setText(message);

                // Style
                int style = Typeface.NORMAL;

                if (cbBold.isChecked() && cbItalic.isChecked()) {
                    style = Typeface.BOLD_ITALIC;
                } else if (cbBold.isChecked()) {
                    style = Typeface.BOLD;
                } else if (cbItalic.isChecked()) {
                    style = Typeface.ITALIC;
                }

                tvResult.setTypeface(null, style);

                // Underline
                if (cbUnderline.isChecked()) {
                    SpannableString content = new SpannableString(message);
                    content.setSpan(new UnderlineSpan(), 0, content.length(), 0);
                    tvResult.setText(content);
                }

                // Color
                int selectedId = radioGroupColor.getCheckedRadioButtonId();

                if (selectedId == R.id.rbRed) {
                    tvResult.setTextColor(Color.RED);
                } else if (selectedId == R.id.rbGreen) {
                    tvResult.setTextColor(Color.GREEN);
                } else if (selectedId == R.id.rbBlue) {
                    tvResult.setTextColor(Color.BLUE);
                }
            }
        });

        // Clear Button
        btnClear.setOnClickListener(v -> {
            etName.setText("");
            tvResult.setText("");
            radioGroupColor.clearCheck();
            cbBold.setChecked(false);
            cbItalic.setChecked(false);
            cbUnderline.setChecked(false);
        });

        // Exit Button
        btnExit.setOnClickListener(v -> {
            finish();
        });
    }
}