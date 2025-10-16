package com.example.test;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.test.adapter.UpdateAdapter;
import com.example.test.model.Update;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class UpdatesFragment extends Fragment {

    private RecyclerView recyclerView;
    private UpdateAdapter updateAdapter;
    private List<Update> updateList;

    private FloatingActionButton fabAddUpdate;

    private FirebaseFirestore db;
    private DatabaseReference userDatabase;

    private String userRole;
    private String userClassId;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_updates, container, false);

        recyclerView = view.findViewById(R.id.recycler_view_updates);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        updateList = new ArrayList<>();
        updateAdapter = new UpdateAdapter(getContext(), updateList);
        recyclerView.setAdapter(updateAdapter);

        fabAddUpdate = view.findViewById(R.id.fab_add_update);
        fabAddUpdate.setOnClickListener(v -> startActivity(new Intent(getActivity(), CreateUpdateActivity.class)));

        db = FirebaseFirestore.getInstance();
        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        userDatabase = FirebaseDatabase.getInstance().getReference("users").child(userId);

        fetchUserRoleAndUpdates();

        return view;
    }

    private void fetchUserRoleAndUpdates() {
        userDatabase.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                userRole = snapshot.child("role").getValue(String.class);
                userClassId = snapshot.child("classId").getValue(String.class);

                if (userRole != null && (userRole.equals("Teacher") || userRole.equals("Admin"))) {
                    fabAddUpdate.setVisibility(View.VISIBLE);
                }

                fetchAllUpdates();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // Handle error
            }
        });
    }

    private void fetchAllUpdates() {
        updateList.clear();
        fetchCollegeUpdates();
        if (userClassId != null) {
            fetchClassUpdates(userClassId);
        }
    }

    private void fetchCollegeUpdates() {
        db.collection("updates/college/updates")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            Update update = document.toObject(Update.class);
                            updateList.add(update);
                        }
                        updateAdapter.notifyDataSetChanged();
                    }
                });
    }

    private void fetchClassUpdates(String classId) {
        db.collection("updates/class/" + classId)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            Update update = document.toObject(Update.class);
                            updateList.add(update);
                        }
                        updateAdapter.notifyDataSetChanged();
                    }
                });
    }
}