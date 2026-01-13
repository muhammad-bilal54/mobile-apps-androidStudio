package com.example.healthcareapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;

public class HealthArticles extends AppCompatActivity {

    ListView listView;
    Button btnBack;
    ArrayList<HashMap<String,String>> list;
    SimpleAdapter adapter;

    String[][] articles = {
            {
                    "Benefits of Drinking Water",
                    "Why drinking enough water is important for health",
                    "https://www.healthline.com/nutrition/how-much-water-should-you-drink-per-day"
            },
            {
                    "Healthy Diet Tips",
                    "Simple tips for maintaining a healthy diet",
                    "https://www.medicalnewstoday.com/articles/healthy-diet"
            },
            {
                    "Importance of Exercise",
                    "Daily exercise benefits for body and mind",
                    "https://www.who.int/news-room/fact-sheets/detail/physical-activity"
            },
            {
                    "Mental Health Awareness",
                    "Understanding mental health and well-being",
                    "https://www.who.int/health-topics/mental-health"
            }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_health_articles);

        listView = findViewById(R.id.listViewArticles);
        btnBack = findViewById(R.id.buttonBack);

        list = new ArrayList<>();

        for (int i = 0; i < articles.length; i++) {
            HashMap<String,String> item = new HashMap<>();
            item.put("title", articles[i][0]);
            item.put("desc", articles[i][1]);
            item.put("link", articles[i][2]);
            list.add(item);
        }

        adapter = new SimpleAdapter(
                this,
                list,
                R.layout.article_row,
                new String[]{"title", "desc"},
                new int[]{R.id.articleTitle, R.id.articleDesc}
        );

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((adapterView, view, i, l) -> {
            String url = list.get(i).get("link");
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        });

        btnBack.setOnClickListener(v ->
                startActivity(new Intent(HealthArticles.this, Home.class))
        );
    }
}
