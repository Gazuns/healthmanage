package com.example.healthmanage.SQliteDB;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "HealthApp.db";
    private static final int DATABASE_VERSION = 1;

    // 用户表
    private static final String TABLE_USER = "yonghu";
    private static final String COLUMN_USER_ID = "user_id"; // 修改为字符串类型
    private static final String COLUMN_USER_NAME = "zhanghao";
    private static final String COLUMN_USER_PASSWORD = "mima";

    // 健康数据表
    private static final String TABLE_HEALTH = "health_data";
    private static final String COLUMN_HEALTH_ID = "health_id"; // 修改为字符串类型
    private static final String COLUMN_WEIGHT = "weight";
    private static final String COLUMN_HEIGHT = "height";
    private static final String COLUMN_HEART_RATE = "heart_rate";
    private static final String COLUMN_STEP_COUNT = "step_count";
    private static final String COLUMN_DATE = "date";

    // ... 其他健康数据字段 ...

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // 创建用户表
        String CREATE_USER_TABLE = "CREATE TABLE " + TABLE_USER + "("
                + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_USER_NAME + " VARCHAR(10), "
                + COLUMN_USER_PASSWORD + " VARCHAR(20))";
        db.execSQL(CREATE_USER_TABLE);


        // 创建健康数据表
        String CREATE_HEALTH_TABLE = "CREATE TABLE " + TABLE_HEALTH + "("
                + COLUMN_HEALTH_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_USER_ID + " INTEGER, "
                + COLUMN_WEIGHT + " TEXT, "
                + COLUMN_HEIGHT + " TEXT, "
                + COLUMN_HEART_RATE + " TEXT, "
                + COLUMN_STEP_COUNT + " TEXT, "
                + COLUMN_DATE + " TEXT, "
                + "FOREIGN KEY(" + COLUMN_USER_ID + ") REFERENCES " + TABLE_USER + "(" + COLUMN_USER_ID + "))";
        db.execSQL(CREATE_HEALTH_TABLE);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // 这里处理数据库升级逻辑
    }

    // 插入健康数据的方法
    public void insertHealthData(int Userid,String weight, String height, String heart_rate, String step_count, String date) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_ID,Userid);
        values.put(COLUMN_WEIGHT, weight);
        values.put(COLUMN_HEIGHT, height);
        values.put(COLUMN_HEART_RATE, heart_rate);
        values.put(COLUMN_STEP_COUNT, step_count);
        values.put(COLUMN_DATE, date);
        // ... 添加其他健康数据 ...
        long newRowId = db.insert(TABLE_HEALTH, null, values);
        if (newRowId == -1) {
            Log.e("DatabaseHelper", "Failed to insert health data");
        } else {
            Log.i("DatabaseHelper", "Health data inserted successfully with ID: " + newRowId);
        }

        db.close(); // 关闭数据库连接
    }
    public Cursor getAllHealthData() {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] projection = {
                "weight",
                "height",
                "heart_rate",
                "step_count",
                "date"
        };

        Cursor cursor = db.query(
                "health_data",   // The table to query
                projection,      // The array of columns to return (pass null to get all)
                null,            // The columns for the WHERE clause
                null,            // The values for the WHERE clause
                null,            // don't group the rows
                null,            // don't filter by row groups
                null             // The sort order
        );

        if (cursor != null) {
            cursor.moveToFirst();
        }

        return cursor;
    }

    public int getUserIdByUsername(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        int userId = -1; // 如果找不到用户，则返回-1

        // 定义选择条件和参数
        String[] projection = {COLUMN_USER_ID};
        String selection = COLUMN_USER_NAME + " = ?";
        String[] selectionArgs = {username};

        // 执行查询
        Cursor cursor = db.query(
                TABLE_USER,   // 要查询的表
                projection,   // 返回的列
                selection,    // 列的WHERE子句
                selectionArgs,// WHERE子句的参数
                null,         // 不分组
                null,         // 不过滤
                null          // 排序方式
        );

        if (cursor != null && cursor.moveToFirst()) {
            userId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USER_ID));
            cursor.close();
        }
        db.close();
        return userId;
    }
}
