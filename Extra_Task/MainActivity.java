package com.example.studentinformationapp;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

public class MainActivity extends Activity {

    ListView studentList;

    String[] students = {
            "Akash Kumar",
            "Rahul Sharma",
            "Amit Kumar",
            "Priya Singh",
            "Neha Verma"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        studentList = findViewById(R.id.studentList);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                students
        );

        studentList.setAdapter(adapter);

        studentList.setOnItemClickListener((parent, view, position, id) -> {

            String selectedStudent = students[position];

            Intent intent = new Intent(
                    MainActivity.this,
                    SecondActivity.class
            );

            intent.putExtra("studentName", selectedStudent);

            startActivity(intent);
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
                    MainActivity.this,
                    MainActivity.class
            );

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