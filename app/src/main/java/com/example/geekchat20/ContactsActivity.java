package com.example.geekchat20;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class ContactsActivity extends AppCompatActivity {
    private List<Contact> contactList;
    private ContactAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacts);

        // 初始化数据
        contactList = new ArrayList<>();
        initData();

        ListView listView = findViewById(R.id.lv_contacts);
        adapter = new ContactAdapter(this, contactList);
        listView.setAdapter(adapter);

        // 长按删除
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            showDeleteDialog(position);
            return true;
        });

        // ============== 实验四 页面跳转 ==============
        Button toMoments = findViewById(R.id.to_moments);
        Button toChat = findViewById(R.id.to_chat);

        // 跳转到瀑布流
        toMoments.setOnClickListener(v -> {
            Intent intent = new Intent(ContactsActivity.this, MomentsActivity.class);
            startActivity(intent);
        });

        // 跳转到聊天室
        toChat.setOnClickListener(v -> {
            Intent intent = new Intent(ContactsActivity.this, ChatActivity.class);
            startActivity(intent);
        });
    }

    // 初始化联系人数据
    private void initData() {
        contactList.add(new Contact("Linus", "Talk is cheap", R.mipmap.ic_launcher_round));
        contactList.add(new Contact("Java之父", "代码改变世界", R.mipmap.ic_launcher_round));
        contactList.add(new Contact("极客学长", "欢迎加入GeekChat", R.mipmap.ic_launcher_round));
        contactList.add(new Contact("校园管理员", "系统维护中", R.mipmap.ic_launcher_round));
    }

    // 删除对话框
    private void showDeleteDialog(int position) {
        new AlertDialog.Builder(this)
                .setTitle("删除联系人")
                .setMessage("确定删除此联系人？")
                .setPositiveButton("删除", (dialog, which) -> {
                    contactList.remove(position);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, "删除成功", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("取消", null)
                .show();
    }
}