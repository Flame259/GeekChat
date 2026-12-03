package com.example.geekchat20;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // 清除缓存
        Button btnClearCache = findViewById(R.id.btn_clear_cache);
        btnClearCache.setOnClickListener(v -> showClearCacheDialog());

        // 跳转到瀑布流
        Button btnMoments = findViewById(R.id.btn_moments);
        btnMoments.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, MomentsActivity.class);
            startActivity(intent);
        });

        // 跳转到聊天室
        Button btnChat = findViewById(R.id.btn_chat);
        btnChat.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, ChatActivity.class);
            startActivity(intent);
        });
    }

    private void showClearCacheDialog() {
        new AlertDialog.Builder(this)
                .setTitle("危险操作")
                .setMessage("清除缓存将删除所有离线图片，确定吗?")
                .setPositiveButton("确定清除", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(ProfileActivity.this, "缓存已清空", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("取消", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(ProfileActivity.this, "取消操作", Toast.LENGTH_SHORT).show();
                    }
                })
                .show();
    }
}