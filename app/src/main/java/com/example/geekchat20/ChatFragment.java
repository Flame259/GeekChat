package com.example.geekchat20;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ChatFragment extends Fragment {
    private List<Msg> msgList = new ArrayList<>();
    private EditText inputText;
    private ChatAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_chat, container, false);

        // 获取联系人姓名
        Bundle bundle = getArguments();
        if (bundle != null) {
            String name = bundle.getString("name");
            Toast.makeText(requireContext(), "正在与：" + name + "聊天", Toast.LENGTH_SHORT).show();
        }

        initMsgs();
        RecyclerView recyclerView = view.findViewById(R.id.recycler_chat);
        inputText = view.findViewById(R.id.et_chat_input);
        Button sendBtn = view.findViewById(R.id.btn_chat_send);

        LinearLayoutManager manager = new LinearLayoutManager(requireContext());
        recyclerView.setLayoutManager(manager);
        adapter = new ChatAdapter(msgList);
        recyclerView.setAdapter(adapter);

        sendBtn.setOnClickListener(v -> {
            String content = inputText.getText().toString().trim();
            if (!content.isEmpty()) {
                msgList.add(new Msg(content, Msg.TYPE_SENT));
                adapter.notifyItemInserted(msgList.size() - 1);
                recyclerView.scrollToPosition(msgList.size() - 1);
                inputText.setText("");
            }
        });

        return view;
    }

    private void initMsgs() {
        msgList.add(new Msg("你好！", Msg.TYPE_RECEIVED));
        msgList.add(new Msg("你好呀！", Msg.TYPE_SENT));
    }
}