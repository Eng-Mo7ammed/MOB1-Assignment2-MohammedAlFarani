package com.example.androidversions;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidversions.databinding.VersionItemBinding;

import java.util.ArrayList;

public class AndroidVersionAdapter
        extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {
    private final Context context;
    private final ArrayList<AndroidVersion> versionList;

    public AndroidVersionAdapter(Context context, ArrayList<AndroidVersion> versionList) {
        this.context = context;
        this.versionList = versionList;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        VersionItemBinding itemBinding = VersionItemBinding.inflate(
                LayoutInflater.from(context), parent, false);
        return new VersionViewHolder(itemBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion item = versionList.get(position);
        holder.itemBinding.versionImage.setImageResource(item.imageResId);
        holder.itemBinding.codeName.setText(item.codeName);
        holder.itemBinding.versionNumber.setText(item.version);

        // Set both colors on bind because RecyclerView reuses the cards.
        int color = position % 2 == 0 ? R.color.card_even : R.color.card_odd;
        holder.itemBinding.getRoot().setCardBackgroundColor(ContextCompat.getColor(context, color));

        holder.itemBinding.getRoot().setOnClickListener(view -> {
            String message = context.getString(R.string.version_selected, item.codeName, item.version);
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    public static class VersionViewHolder extends RecyclerView.ViewHolder {
        private final VersionItemBinding itemBinding;

        public VersionViewHolder(VersionItemBinding itemBinding) {
            super(itemBinding.getRoot());
            this.itemBinding = itemBinding;
        }
    }
}
