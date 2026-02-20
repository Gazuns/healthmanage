package com.example.healthmanage;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.healthmanage.SQliteDB.DatabaseHelper;
import com.mob.MobSDK;

import cn.smssdk.EventHandler;
import cn.smssdk.SMSSDK;

public class RegisterActivity extends AppCompatActivity {

    EditText phone;
    EditText cord;
    Button getCord;
    Button saveCord;
    DatabaseHelper mhelper;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        init();/*绑定控件*/
        MobSDK.submitPolicyGrantResult(true, null);/*调用smssdk接口*/
        btnOnClick();/*按钮单击事件*/
    }

    public void regist(){   //接口回调函数
        EventHandler eh = new EventHandler() {
            @Override
            public void afterEvent(int event, int result, Object data) {
                if (result == SMSSDK.RESULT_COMPLETE) {   //回调完成
                    if (event == SMSSDK.EVENT_SUBMIT_VERIFICATION_CODE) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                ContentValues values=new ContentValues();
                                values.put("zhanghao",phone.getText().toString());
                                values.put("mima",cord.getText().toString());
                                db.insert("yonghu",null,values);
                                Toast.makeText(getApplication(), "您已验证成功,注册成功，请登录~~", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(RegisterActivity.this,LoginActivity.class);
                                startActivity(intent);
                                finish();
                            }
                        });
                    } else if (event == SMSSDK.EVENT_GET_VERIFICATION_CODE) {    //如果获取到验证码
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(getApplication(), "已发送验证码，请注意查收", Toast.LENGTH_SHORT).show();
                            }
                        });
                    } else if (event == SMSSDK.EVENT_GET_SUPPORTED_COUNTRIES) {}    //返回支持发送验证码的国家列表
                } else {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(getApplication(), "操作失败，重新获取验证码", Toast.LENGTH_SHORT).show();
                        }
                    });
                    ((Throwable) data).printStackTrace();
                }
            }
        };
        SMSSDK.registerEventHandler(eh); //注册短信回调
    }

    private void btnOnClick() {
        getCord.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                regist();//调用注册短信发送的回调接口
                String a = phone.getText().toString().trim();//获取输入的手机号
                if (TextUtils.isEmpty(a))//判断字符串是null或者是“”
                {
                    Toast.makeText(getApplicationContext(), "输入的手机号不能为空",Toast.LENGTH_LONG).show();
                } else {
                    SMSSDK.getVerificationCode("86", a);
                }
            }
        });
        saveCord.setOnClickListener(new View.OnClickListener() {//验证注册
            @Override
            public void onClick(View view) {
                String phoneNumber = phone.getText().toString().trim();//获取输入的手机号
                String code = cord.getText().toString().trim();//获取输入的验证码
                if (TextUtils.isEmpty(phoneNumber) && TextUtils.isEmpty(code)) {
                    Toast.makeText(getApplicationContext(), "请检验您输入的信息", Toast.LENGTH_LONG).show();
                }
                else
                {
                    SMSSDK.submitVerificationCode("86",phoneNumber,code);//对比
                }
            }
        });
    }
    private void init() {
        phone = (EditText) findViewById(R.id.phone);
        cord = (EditText) findViewById(R.id.cord);
        getCord = (Button) findViewById(R.id.getcord);
        saveCord = (Button) findViewById(R.id.savecord);
        mhelper=new DatabaseHelper(RegisterActivity.this);
        db=mhelper.getWritableDatabase();
    }
}