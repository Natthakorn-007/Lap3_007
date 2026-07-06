package com.example.lap3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Note noteA = new Note();
        Note noteB = new Note();
        Note noteC = new Note();

        noteA.title = "Do Lab3";
        noteA.content = "create class diagram and code";
        noteA.createdDate = "6 July 2026";
        noteA.getSummary();

        noteB.title = "tum rai";
        noteB.content = "mai tum rai";
        noteB.createdDate = "6 July 2026";
        noteB.getSummary();

        noteC.title = "What you name ?";
        noteC.content = "My Name is dum";
        noteC.createdDate = "6/7/2026";
        noteC.getSummary();

        User user1 = new User();
        user1.userName = "Madee  ";
        user1.userId = "6969";
        user1.getLogin();

    }
}