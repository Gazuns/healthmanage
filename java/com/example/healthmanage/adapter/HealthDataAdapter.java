package com.example.healthmanage.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.DatePicker;
import android.widget.TextView;

import com.example.healthmanage.R;
import com.example.healthmanage.entity.HealthData;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

public class HealthDataAdapter extends BaseAdapter {

    private Context context;
    private List<HealthData> healthDataList; // 健康数据列表

    public HealthDataAdapter(Context context, List<HealthData> healthDataList) {
        this.context = context;
        this.healthDataList = healthDataList;
    }

    @Override
    public int getCount() {
        return healthDataList.size();
    }

    @Override
    public Object getItem(int position) {
        return healthDataList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.activity_health_add, null);
        }

        // 获取健康数据
        // 获取健康数据列表项布局中的控件引用
        TextView weightTextView = convertView.findViewById(R.id.editTextWeight);
        TextView heightTextView = convertView.findViewById(R.id.editTextHeight);
        TextView heartRateTextView = convertView.findViewById(R.id.editTextHeartRate);
        TextView stepCountTextView = convertView.findViewById(R.id.editTextStepCount);// 假设convertView已经通过方法参数提供
        DatePicker datePicker = (DatePicker) convertView.findViewById(R.id.datePicker);
        int day = datePicker.getDayOfMonth();
        int month = datePicker.getMonth();
        int year =  datePicker.getYear();

        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month, day);

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String dateString = format.format(calendar.getTime());

        TextView dateTextView = (TextView) convertView.findViewById(R.id.textViewDate);




// 获取当前位置的健康数据对象
        HealthData healthData = healthDataList.get(position);

// 设置健康数据到相应的控件上
        weightTextView.setText("体重：" + healthData.getWeight() + " kg");
        heightTextView.setText("身高：" + healthData.getHeight() + " cm");
        heartRateTextView.setText("心率：" + healthData.getHeartRate() + " bpm");
        stepCountTextView.setText("步数：" + healthData.getStepCount());
        dateTextView.setText(dateString);


        return convertView;
    }
}

