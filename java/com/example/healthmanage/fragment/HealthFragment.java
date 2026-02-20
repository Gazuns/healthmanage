package com.example.healthmanage.fragment;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import com.example.healthmanage.HealthAddActivity;
import com.example.healthmanage.R;
import com.example.healthmanage.SQliteDB.DatabaseHelper;
import com.example.healthmanage.adapter.HealthDataAdapter;
import com.example.healthmanage.entity.HealthData;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class HealthFragment extends Fragment {
    private ListView listViewHealthData;
    private List<HealthData> healthDataList;
    private HealthDataAdapter adapter;


    private FloatingActionButton fabAddHealthData;

    public HealthFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_health, container, false);

        FloatingActionButton fabAddHealthData = view.findViewById(R.id.fabAddHealthData);
        fabAddHealthData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), HealthAddActivity.class);
                startActivity(intent);
            }
        });

        // ... 其他代码 ...
        listViewHealthData = view.findViewById(R.id.listViewHealthData);
        healthDataList = new ArrayList<>();
        adapter = new HealthDataAdapter(getActivity(), healthDataList);

        // 设置 ListView 使用适配器
        listViewHealthData.setAdapter(adapter);

        // 加载健康数据
        loadHealthData();

        return view;
    }

    private void loadHealthData() {
        DatabaseHelper dbHelper = new DatabaseHelper(getActivity());

        // 假设这是从 DatabaseHelper 获取所有健康数据的方法
        Cursor cursor = dbHelper.getAllHealthData();

        if (cursor != null) {
            int stepCountIndex = cursor.getColumnIndex("step_count");
            int heartRateIndex = cursor.getColumnIndex("heart_rate");
            int weightIndex = cursor.getColumnIndex("weight");
            int heightIndex = cursor.getColumnIndex("height");
            int dateIndex = cursor.getColumnIndex("date");

            while (cursor.moveToNext()) {
                int stepCount = (stepCountIndex != -1) ? cursor.getInt(stepCountIndex) : 0;
                int heartRate = (heartRateIndex != -1) ? cursor.getInt(heartRateIndex) : 0;
                double weight = (weightIndex != -1) ? cursor.getDouble(weightIndex) : 0;
                int height = (heightIndex != -1) ? cursor.getInt(heightIndex) : 0;
                String date = (dateIndex != -1) ? cursor.getString(dateIndex) : null;
                HealthData healthData = new HealthData(weight, height,heartRate,stepCount, date);
                healthDataList.add(healthData);

            }

            // 创建 HealthData 对象并添加到列表中


        cursor.close();
    }

        // 通知数据适配器数据已更改
        adapter.notifyDataSetChanged();
    }







}


