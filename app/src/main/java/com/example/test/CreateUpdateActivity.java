package com.example.test;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.test.model.Update;
import com.google.firebase.firestore.FirebaseFirestore;

public class CreateUpdateActivity extends AppCompatActivity {

    private EditText etTitle, etDescription, etTarget;
    private Button btnPostUpdate;

    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_update);

        db = FirebaseFirestore.getInstance();

        etTitle = findViewById(R.id.et_update_title);
        etDescription = findViewById(R.id.et_update_description);
        etTarget = findViewById(R.id.et_update_target);
        btnPostUpdate = findViewById(R.id.btn_post_update);

        btnPostUpdate.setOnClickListener(v -> postUpdate());
    }

    private void postUpdate() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String target = etTarget.getText().toString().trim();

        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(description) || TextUtils.isEmpty(target)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Update update = new Update(title, description, target);

        String collectionPath;
        if (target.equalsIgnoreCase("college")) {
            collectionPath = "updates/college/updates";
        } else {
            collectionPath = "updates/class/" + target;
        }

        db.collection(collectionPath).add(update)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(CreateUpdateActivity.this, "Update posted", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> Toast.makeText(CreateUpdateActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}