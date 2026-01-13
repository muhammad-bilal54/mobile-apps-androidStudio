package com.example.covitrack;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;

public class welcome extends AppCompatActivity {

    TextView cases, deaths, recovered;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        cases = findViewById(R.id.totalCases);
        deaths = findViewById(R.id.totalDeaths);
        recovered = findViewById(R.id.totalRecovered);

        getCovidData();
    }

    private void getCovidData() {

        String url = "https://disease.sh/v3/covid-19/countries/pakistan";

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try {
                        cases.setText("Cases: " + response.getString("cases"));
                        deaths.setText("Deaths: " + response.getString("deaths"));
                        recovered.setText("Recovered: " + response.getString("recovered"));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> cases.setText("Failed to load data")
        );

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }
}
