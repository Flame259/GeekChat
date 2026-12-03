package com.example.geekchat20;

import android.os.Bundle;
import android.view.Gravity; // 关键：导入Gravity包
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class TwoFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        TextView textView = new TextView(requireContext());
        textView.setText("第二页Fragment");
        textView.setTextSize(26);
        // 修正：使用Gravity.CENTER（而非View.GRAVITY_CENTER）
        textView.setGravity(Gravity.CENTER);

        // 点击交互
        textView.setOnClickListener(v -> {
            Toast.makeText(requireContext(), "第二页被点击啦！", Toast.LENGTH_SHORT).show();
        });
        return textView;
    }
}