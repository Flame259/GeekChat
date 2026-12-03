package com.example.geekchat20;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.List;

public class MomentsActivity extends AppCompatActivity {
    private List<String> momentList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_moments);
        initMoments();

        RecyclerView recyclerView = findViewById(R.id.recycler_moments);
        // 2列垂直瀑布流
        StaggeredGridLayoutManager manager = new StaggeredGridLayoutManager(
                2, StaggeredGridLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(manager);
        recyclerView.setAdapter(new MomentsAdapter(momentList));
    }

    private void initMoments() {
        for (int i = 0; i < 20; i++) {
            momentList.add("极客圈动态：代码编写中~");
            momentList.add("RecyclerView瀑布流太丝滑啦！");
            momentList.add("校园极客冲鸭！");
        }
    }
}