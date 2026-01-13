package com.example.androidproject;

import android.os.Bundle;
import android.util.Log;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

public class reginfo extends AppCompatActivity {

    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reginfo);

        db = FirebaseFirestore.getInstance();
        fetchUserData();
    }

    private void fetchUserData() {
        db.collection("users")
                .get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        for (QueryDocumentSnapshot documentSnapshot : queryDocumentSnapshots) {
                            String username = documentSnapshot.getString("username");
                            String email = documentSnapshot.getString("email");
                            String password = documentSnapshot.getString("password");

                            addRowToTable(username, email, password);
                        }
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.e("Firestore", "Error fetching data", e);
                    }
                });
    }

    private void addRowToTable(String username, String email, String password) {
        TableLayout tableLayout = findViewById(R.id.tableLayout);

        TableRow row = new TableRow(this);

        TextView tvUsername = new TextView(this);
        TextView tvEmail = new TextView(this);
        TextView tvPassword = new TextView(this);

        tvUsername.setText(username);
        tvEmail.setText(email);
        tvPassword.setText(password);

        int padding = getResources().getDimensionPixelSize(R.dimen.table_cell_padding);

        tvUsername.setPadding(padding, padding, padding, padding);
        tvEmail.setPadding(padding, padding, padding, padding);
        tvPassword.setPadding(padding, padding, padding, padding);

        tvUsername.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));
        tvEmail.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));
        tvPassword.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));

        row.addView(tvUsername);
        row.addView(tvEmail);
        row.addView(tvPassword);

        tableLayout.addView(row);
    }
}
