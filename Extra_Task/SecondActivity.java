package com.example.studentinformationapp;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class SecondActivity extends Activity {

    TextView studentDetails;
    Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        studentDetails = findViewById(R.id.studentDetails);
        backButton = findViewById(R.id.backButton);

        String name = getIntent().getStringExtra("studentName");

        studentDetails.setText("Selected Student: " + name);

        backButton.setOnClickListener(v -> {
            finish();
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.main_menu, menu);

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.home) {

            Intent intent = new Intent(
                    SecondActivity.this,
                    MainActivity.class
            );

            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

            startActivity(intent);
            return true;

        } else if (id == R.id.info) {

            Toast.makeText(this,
                    "Student Information App",
                    Toast.LENGTH_LONG).show();

            return true;

        } else if (id == R.id.share) {

            Intent shareIntent = new Intent(Intent.ACTION_SEND);

            shareIntent.setType("text/plain");

            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Check out Student Information App!"
            );

            startActivity(Intent.createChooser(
                    shareIntent,
                    "Share Application"
            ));

            return true;

        } else if (id == R.id.close) {

            finishAffinity();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}