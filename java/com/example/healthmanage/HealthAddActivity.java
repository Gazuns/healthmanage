package com.example.healthmanage;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import com.example.healthmanage.SQliteDB.DatabaseHelper;

public class HealthAddActivity extends AppCompatActivity {
    private EditText editTextWeight;
    private EditText editTextHeight;
    private EditText editTextHeartRate;
    private EditText editTextStepCount;
    private DatePicker datePicker;
    private Button buttonSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_health_add);
        editTextWeight = findViewById(R.id.editTextWeight);
        editTextHeight = findViewById(R.id.editTextHeight);
        editTextHeartRate = findViewById(R.id.editTextHeartRate);
        editTextStepCount = findViewById(R.id.editTextStepCount);
        datePicker = findViewById(R.id.datePicker);
        buttonSave = findViewById(R.id.buttonSave);

        // 为保存按钮设置点击事件监听器
        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 获取用户输入的健康数据
                String weight = editTextWeight.getText().toString();
                String height = editTextHeight.getText().toString();
                String heartRate = editTextHeartRate.getText().toString();
                String stepCount = editTextStepCount.getText().toString();
                if (TextUtils.isEmpty(weight) || TextUtils.isEmpty(height) ||TextUtils.isEmpty(heartRate)||TextUtils.isEmpty(stepCount)) {
                    Toast.makeText(getApplicationContext(), "请检验您输入的信息", Toast.LENGTH_LONG).show();
                }
                // 获取用户选择的日期
               else {
                    int year = datePicker.getYear();
                    int month = datePicker.getMonth() + 1; // 月份从0开始
                    int day = datePicker.getDayOfMonth();
                    String date = String.format("%d-%02d-%02d", year, month, day);

                    DatabaseHelper databaseHelper = new DatabaseHelper(HealthAddActivity.this);


                    int userId = databaseHelper.getUserIdByUsername("13415667265");
                    try {
                        // TODO: 将健康数据插入数据库的代码
                        databaseHelper.insertHealthData(userId, weight, height, heartRate, stepCount, date);
                    } catch (NullPointerException e) {
                        e.printStackTrace(); // 打印异常信息
                        // 处理空指针异常
                    }


                    // 显示成功消息
                    Toast.makeText(HealthAddActivity.this, "健康数据已保存", Toast.LENGTH_SHORT).show();

                    // 清空输入框
                    editTextWeight.setText("");
                    editTextHeight.setText("");
                    editTextHeartRate.setText("");
                    editTextStepCount.setText("");
                    Intent intent = new Intent(HealthAddActivity.this, MainActivity.class);
                   startActivity(intent);
                }    }
        });

    }
}