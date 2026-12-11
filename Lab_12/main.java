package com.gv.gridview; // Make sure this matches your package name

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    GridView gridView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Find the GridView
        gridView = findViewById(R.id.gridview);

        // 2. Set the Adapter
        ImageAdapter imageAdapter = new ImageAdapter(this);
        gridView.setAdapter(imageAdapter);

        // 3. Handle Clicks (Updated here)
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Show a toast with the position number (e.g., "Flag Position: 0")
                Toast.makeText(MainActivity.this, "Flag Position: " + position, Toast.LENGTH_SHORT).show();
            }
        });
    }
}