package com.example.geekchat20;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Random;

public class MomentsAdapter extends RecyclerView.Adapter<MomentsAdapter.ViewHolder> {
    private List<String> mMomentList;

    public MomentsAdapter(List<String> momentList) {
        mMomentList = momentList;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvFakeImage;
        TextView tvMomentText;

        public ViewHolder(View view) {
            super(view);
            tvFakeImage = view.findViewById(R.id.tv_fake_image);
            tvMomentText = view.findViewById(R.id.tv_moment_text);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_moment, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String text = mMomentList.get(position);
        holder.tvMomentText.setText(text);

        // 随机高度生成瀑布流效果
        ViewGroup.LayoutParams params = holder.tvFakeImage.getLayoutParams();
        params.height = new Random().nextInt(300) + 300;
        holder.tvFakeImage.setLayoutParams(params);
    }

    @Override
    public int getItemCount() {
        return mMomentList.size();
    }
}