package com.example.test;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.test.model.Assignment;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

public class CreateAssignmentActivity extends AppCompatActivity {

    private static final int PICK_FILE_REQUEST = 1;

    private EditText etTitle, etDescription, etDueDate;
    private Button btnUploadFile, btnPostAssignment;

    private FirebaseFirestore db;
    private StorageReference storageRef;

    private Uri fileUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_assignment);

        db = FirebaseFirestore.getInstance();
        storageRef = FirebaseStorage.getInstance().getReference();

        etTitle = findViewById(R.id.et_assignment_title);
        etDescription = findViewById(R.id.et_assignment_description);
        etDueDate = findViewById(R.id.et_due_date);
        btnUploadFile = findViewById(R.id.btn_upload_file);
        btnPostAssignment = findViewById(R.id.btn_post_assignment);

        btnUploadFile.setOnClickListener(v -> openFileChooser());
        btnPostAssignment.setOnClickListener(v -> postAssignment());
    }

    private void openFileChooser() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("*/*");
        startActivityForResult(intent, PICK_FILE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_FILE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            fileUri = data.getData();
            Toast.makeText(this, "File selected", Toast.LENGTH_SHORT).show();
        }
    }

    private void postAssignment() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String dueDate = etDueDate.getText().toString().trim();

        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(description) || TextUtils.isEmpty(dueDate)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (fileUri != null) {
            uploadFileAndPostAssignment(title, description, dueDate);
        } else {
            saveAssignmentToFirestore(title, description, dueDate, null);
        }
    }

    private void uploadFileAndPostAssignment(String title, String description, String dueDate) {
        StorageReference fileReference = storageRef.child("assignments/" + System.currentTimeMillis());
        fileReference.putFile(fileUri)
                .addOnSuccessListener(taskSnapshot -> fileReference.getDownloadUrl().addOnSuccessListener(uri -> {
                    String fileUrl = uri.toString();
                    saveAssignmentToFirestore(title, description, dueDate, fileUrl);
                }))
                .addOnFailureListener(e -> Toast.makeText(CreateAssignmentActivity.this, "File upload failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void saveAssignmentToFirestore(String title, String description, String dueDate, @Nullable String fileUrl) {
        String classId = "your_class_id"; // Replace with actual class ID
        Assignment assignment = new Assignment(title, description, dueDate, fileUrl);
        db.collection("assignments").document(classId).collection("assignments").add(assignment)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(CreateAssignmentActivity.this, "Assignment posted", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> Toast.makeText(CreateAssignmentActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}