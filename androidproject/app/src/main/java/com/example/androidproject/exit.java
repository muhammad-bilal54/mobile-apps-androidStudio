package com.example.androidproject;

import android.app.Activity;
import android.os.Bundle;

public class exit extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // App ko band karne ka code
        finishAffinity();  // sab activities close
        System.exit(0);    // app process completely exit
    }
}
