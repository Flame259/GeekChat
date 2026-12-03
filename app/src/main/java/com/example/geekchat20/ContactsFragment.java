package com.example.geekchat20;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;

public class ContactsFragment extends Fragment {
    private OnContactClickListener mListener;
    private List<Contact> contactList;
    private ContactAdapter adapter;

    // 定义通信接口
    public interface OnContactClickListener {
        void onContactClick(String contactName);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        // 绑定Activity
        try {
            mListener = (OnContactClickListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context + "必须实现OnContactClickListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_contacts, container, false);

        // 初始化数据
        contactList = new ArrayList<>();
        initData();

        ListView listView = view.findViewById(R.id.lv_contacts);
        adapter = new ContactAdapter(requireContext(), contactList);
        listView.setAdapter(adapter);

        // 点击回调
        listView.setOnItemClickListener((parent, view1, position, id) -> {
            String name = contactList.get(position).getName();
            if (mListener != null) {
                mListener.onContactClick(name);
            }
        });

        return view;
    }

    // 初始化联系人
    private void initData() {
        contactList.add(new Contact("Linus", "Talk is cheap", R.mipmap.ic_launcher_round));
        contactList.add(new Contact("Java之父", "代码改变世界", R.mipmap.ic_launcher_round));
        contactList.add(new Contact("极客学长", "欢迎加入GeekChat", R.mipmap.ic_launcher_round));
    }
}