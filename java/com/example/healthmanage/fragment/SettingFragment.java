package com.example.healthmanage.fragment;

import static android.content.Intent.getIntent;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.example.healthmanage.ActivityManager.DestroyActivityUtil;
import com.example.healthmanage.LoginActivity;
import com.example.healthmanage.R;


public class SettingFragment extends Fragment {
    private TextView tv2;
private ImageButton button;
    public SettingFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
    View view=inflater.inflate(R.layout.fragment_setting,container,false);
       button=view.findViewById(R.id.offline);
       button.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {
               Intent intent = new Intent(getActivity(), LoginActivity.class);
               intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);		//将DengLuActivity至于栈顶
               startActivity(intent);
               Toast.makeText(getActivity(),"已成功退出登录",Toast.LENGTH_LONG).show();
               DestroyActivityUtil destroyActivityUtil = new DestroyActivityUtil();
               destroyActivityUtil.exit();        // DestroyActivityUtil类是专门用来退出程序的类，利用对象调用exit方法，即可完全退出程序

           }
       });


        return view;
    }
}