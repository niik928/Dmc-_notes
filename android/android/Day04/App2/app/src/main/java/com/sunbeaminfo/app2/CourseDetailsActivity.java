package com.sunbeaminfo.app2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CourseDetailsActivity extends AppCompatActivity {
    ImageView courseImage;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_details);
        courseImage = findViewById(R.id.courseImage);
        Intent intent = getIntent();
        Course course = (Course) intent.getSerializableExtra("course");
        courseImage.setImageResource(course.getImage());


        // TO-DO
        // Fetch all the TextView Objects and set its value from the course object
    }
}