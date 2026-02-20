package com.example.healthmanage.adapter;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.healthmanage.R;
import com.example.healthmanage.entity.NewsItem;

import java.util.List;

public class NewsAdapter extends ArrayAdapter<NewsItem> {
    public NewsAdapter(Context context, List<NewsItem> items) {
        super(context, 0, items);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        NewsItem newsItem = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.news_list, parent, false);
        }

        TextView tvTitle = convertView.findViewById(R.id.article_title);
        TextView tvUrl = convertView.findViewById(R.id.article_url);

        tvTitle.setText(newsItem.getTitle());
        tvUrl.setText(newsItem.getUrl());








        return convertView;
    }
}

