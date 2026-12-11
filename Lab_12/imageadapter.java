package com.gv.gridview; // Make sure this matches your package name

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.GridView;

public class ImageAdapter extends BaseAdapter {

    private Context mContext;

    // Constructor
    public ImageAdapter(Context c) {
        mContext = c;
    }

    @Override
    public int getCount() {
        return data.length;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    // create a new ImageView for each item referenced by the Adapter
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ImageView imageView;

        // If we don't have a view to reuse, create a new one
        if (convertView == null) {
            // Create a new ImageView
            imageView = new ImageView(mContext);

            // Set layout parameters so the image fills the grid cell
            imageView.setLayoutParams(new GridView.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    200)); // 200 is the height in pixels, adjust as needed

            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setPadding(8, 8, 8, 8); // Add a little space between images
        } else {
            // Reuse the previous view
            imageView = (ImageView) convertView;
        }

        // Set the image resource from the array based on position
        imageView.setImageResource(data[position]);

        return imageView;
    }

    // Your array of images (This is exactly what is in your screenshot)
    private int[] data = {
            R.drawable.india,
            R.drawable.afghanistan,
            R.drawable.australia,
            R.drawable.africa,
            R.drawable.england,
            R.drawable.albania,

    };
}