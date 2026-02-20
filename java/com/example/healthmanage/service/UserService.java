package com.example.healthmanage.service;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.healthmanage.SQliteDB.DatabaseHelper;

public class UserService {
    private DatabaseHelper dbHelper;
    public UserService(Context context){
        dbHelper=new DatabaseHelper(context);
    }

    public boolean login(String zhanghao,String mima){
        SQLiteDatabase sdb=dbHelper.getReadableDatabase();
        String sql="select * from yonghu where zhanghao=? and mima=?";
        Cursor cursor=sdb.rawQuery(sql, new String[]{zhanghao,mima});
        if(cursor.moveToFirst()==true){
            cursor.close();
            return true;
        }
        return false;
    }
}
