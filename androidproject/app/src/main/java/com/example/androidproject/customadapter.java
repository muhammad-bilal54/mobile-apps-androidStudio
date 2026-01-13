package com.example.androidproject;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class customadapter extends BaseAdapter {
    Context c;
    String name1[];
    int[] image1;
    LayoutInflater li;
    public customadapter(Context ct,String [] name,int [] image){
        this.c=ct;
        this.image1=image;
        this.name1=name;
        li= LayoutInflater.from(ct);

    }

    @Override
    public int getCount() {
        return name1.length;

    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView=li.inflate(R.layout.activity_custom_list_view,null);
        TextView text=convertView.findViewById(androidx.customview.R.id.text);
        ImageView img=convertView.findViewById(androidx.customview.R.id.action_image);
        text.setText(name1[position]);
        img.setImageResource(image1[position]);
        return convertView;

    }
}
