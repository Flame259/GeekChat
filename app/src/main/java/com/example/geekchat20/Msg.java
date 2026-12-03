package com.example.geekchat20;

public class Msg {
    public static final int TYPE_RECEIVED = 0; // 接收
    public static final int TYPE_SENT = 1;     // 发送

    private String content;
    private int type;

    public Msg(String content, int type) {
        this.content = content;
        this.type = type;
    }

    public String getContent() {
        return content;
    }

    public int getType() {
        return type;
    }
}