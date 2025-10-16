package com.example.test.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.test.R;
import com.example.test.model.Update;

import java.util.List;

public class UpdateAdapter extends RecyclerView.Adapter<UpdateAdapter.UpdateViewHolder> {

    private Context context;
    private List<Update> updateList;

    public UpdateAdapter(Context context, List<Update> updateList) {
        this.context = context;
        this.updateList = updateList;
    }

    @NonNull
    @Override
    public UpdateViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_update, parent, false);
        return new UpdateViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UpdateViewHolder holder, int position) {
        Update update = updateList.get(position);
        holder.tvTitle.setText(update.getTitle());
        holder.tvDescription.setText(update.getDescription());
    }

    @Override
    public int getItemCount() {
        return updateList.size();
    }

    public static class UpdateViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle, tvDescription;

        public UpdateViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_update_title);
            tvDescription = itemView.findViewById(R.id.tv_update_description);
        }
    }
}