package com.example.geekchat20;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

public class ContactAdapter extends BaseAdapter {
    private Context mContext;
    private List<Contact> mContactList;

    public ContactAdapter(Context context, List<Contact> contactList) {
        this.mContext = context;
        this.mContactList = contactList;
    }

    @Override
    public int getCount() {
        return mContactList.size();
    }

    @Override
    public Object getItem(int position) {
        return mContactList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(mContext).inflate(R.layout.item_contact, parent, false);
            holder = new ViewHolder();
            holder.imgAvatar = convertView.findViewById(R.id.img_avatar);
            holder.tvName = convertView.findViewById(R.id.tv_name);
            holder.tvSign = convertView.findViewById(R.id.tv_sign);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        // 绑定数据
        Contact contact = mContactList.get(position);
        holder.imgAvatar.setImageResource(contact.getImageId());
        holder.tvName.setText(contact.getName());
        holder.tvSign.setText(contact.getSignature());

        return convertView;
    }

    // ViewHolder缓存
    static class ViewHolder {
        ImageView imgAvatar;
        TextView tvName;
        TextView tvSign;
    }
}