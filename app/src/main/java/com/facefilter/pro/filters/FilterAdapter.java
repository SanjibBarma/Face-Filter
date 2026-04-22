package com.facefilter.pro.filters;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.facefilter.pro.R;
import com.facefilter.pro.model.FilterItem;

import java.util.List;

public class FilterAdapter extends RecyclerView.Adapter<FilterAdapter.FilterViewHolder> {

    private final List<FilterItem> filters;
    private int selectedPosition = 0;
    private OnFilterSelectedListener listener;

    public interface OnFilterSelectedListener {
        void onFilterSelected(FilterItem filterItem, int position);
    }

    public FilterAdapter(List<FilterItem> filters) {
        this.filters = filters;
        if (!filters.isEmpty()) {
            filters.get(0).setSelected(true);
        }
    }

    public void setOnFilterSelectedListener(OnFilterSelectedListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public FilterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_filter, parent, false);
        return new FilterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FilterViewHolder holder, int position) {
        FilterItem item = filters.get(position);
        holder.bind(item, position);
    }

    @Override
    public int getItemCount() {
        return filters.size();
    }

    class FilterViewHolder extends RecyclerView.ViewHolder {

        private final FrameLayout filterContainer;
        private final TextView tvFilterEmoji;
        private final TextView tvFilterName;
        private final View selectionIndicator;

        FilterViewHolder(@NonNull View itemView) {
            super(itemView);
            filterContainer = itemView.findViewById(R.id.filterContainer);
            tvFilterEmoji = itemView.findViewById(R.id.tvFilterEmoji);
            tvFilterName = itemView.findViewById(R.id.tvFilterName);
            selectionIndicator = itemView.findViewById(R.id.selectionIndicator);
        }

        void bind(FilterItem item, int position) {
            tvFilterEmoji.setText(item.getEmoji());
            tvFilterName.setText(item.getName());

            // Selection state
            if (position == selectedPosition) {
                filterContainer.setBackgroundResource(R.drawable.bg_filter_selected);
                tvFilterName.setTextColor(
                        itemView.getContext().getColor(R.color.primary_light));
                selectionIndicator.setVisibility(View.VISIBLE);
                selectionIndicator.setBackgroundResource(R.drawable.splash_logo);

                // Scale animation
                filterContainer.setScaleX(1.05f);
                filterContainer.setScaleY(1.05f);
            } else {
                filterContainer.setBackgroundResource(R.drawable.bg_filter_unselected);
                tvFilterName.setTextColor(
                        itemView.getContext().getColor(R.color.text_secondary));
                selectionIndicator.setVisibility(View.GONE);
                filterContainer.setScaleX(1.0f);
                filterContainer.setScaleY(1.0f);
            }

            // Click listener
            itemView.setOnClickListener(v -> {
                int previousSelected = selectedPosition;
                selectedPosition = getAdapterPosition();

                // Animate selection
                animateSelection(filterContainer);

                // Notify changes
                notifyItemChanged(previousSelected);
                notifyItemChanged(selectedPosition);

                if (listener != null) {
                    listener.onFilterSelected(item, selectedPosition);
                }
            });
        }

        private void animateSelection(View view) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator scaleX = ObjectAnimator.ofFloat(view, "scaleX", 0.8f, 1.05f);
            ObjectAnimator scaleY = ObjectAnimator.ofFloat(view, "scaleY", 0.8f, 1.05f);
            animatorSet.playTogether(scaleX, scaleY);
            animatorSet.setDuration(300);
            animatorSet.setInterpolator(new OvershootInterpolator());
            animatorSet.start();
        }
    }
}