package com.rutvik.docscanner.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rutvik.docscanner.databinding.ItemOnboardingBinding;
import com.rutvik.docscanner.model.OnBoardingItem;

import java.util.List;

public class OnBoardingAdapter extends RecyclerView.Adapter<OnBoardingAdapter.OnBoardingViewHolder> {
    private final List<OnBoardingItem> items;

    public OnBoardingAdapter(List<OnBoardingItem> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public OnBoardingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemOnboardingBinding binding = ItemOnboardingBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new OnBoardingViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull OnBoardingViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items != null ? items.size() : 0;
    }

    public static class OnBoardingViewHolder extends RecyclerView.ViewHolder {
        private final ItemOnboardingBinding binding;

        public OnBoardingViewHolder(@NonNull ItemOnboardingBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(OnBoardingItem item) {
            binding.ivIllustration.setImageResource(item.getImageRes());
            binding.tvTitle.setText(item.getTitle());
            binding.tvDescription.setText(item.getDescription());
        }
    }
}
