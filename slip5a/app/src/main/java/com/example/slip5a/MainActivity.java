package com.example.slip5a;

import androidx.appcompat.app.AppCompatActivity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
public class MainActivity extends AppCompatActivity {
    Button but;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        but = findViewById(R.id.button); but.setOnClickListener(v -> {
            AlertDialog.Builder builder = new
                    AlertDialog.Builder(MainActivity.this);
            builder.setTitle("Alert Dialog"); builder.setMessage("Lalit Patil");
                    builder.setPositiveButton("OK", (dialog, which) ->
                            Toast.makeText(MainActivity.this, "OK Clicked",
                                    Toast.LENGTH_SHORT).show()
                    );
            builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss()
            );
            AlertDialog dialog = builder.create();
            dialog.show();
        });
    }
}