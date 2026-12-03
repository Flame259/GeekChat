package com.example.geekchat20;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements ContactsFragment.OnContactClickListener {
    private boolean isTwoPane;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 判断是否平板双屏
        isTwoPane = findViewById(R.id.chat_container) != null;

        ViewPager2 viewPager = findViewById(R.id.view_pager);
        TabLayout tabLayout = findViewById(R.id.tab_layout);

        // 添加Fragment
        List<Fragment> fragments = new ArrayList<>();
        fragments.add(new ContactsFragment());
        fragments.add(new MomentsFragment());
        fragments.add(new ProfileFragment());

        // 设置适配器
        MainPagerAdapter adapter = new MainPagerAdapter(this, fragments);
        viewPager.setAdapter(adapter);

        // Tab绑定
        String[] titles = {"💬 联系人", "🌐 极客圈", "👤 我的"};
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) ->
                tab.setText(titles[position])).attach();
    }

    // 接口回调：接收联系人点击
    @Override
    public void onContactClick(String contactName) {
        if (isTwoPane) {
            // 平板：替换右侧聊天Fragment
            ChatFragment chatFragment = new ChatFragment();
            Bundle bundle = new Bundle();
            bundle.putString("name", contactName);
            chatFragment.setArguments(bundle);

            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.chat_container, chatFragment)
                    .commit();
        } else {
            // 手机：跳转聊天页面
            Intent intent = new Intent(this, ChatActivity.class);
            intent.putExtra("name", contactName);
            startActivity(intent);
        }
    }
}