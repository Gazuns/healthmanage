package com.example.healthmanage.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.example.healthmanage.R;
import com.example.healthmanage.adapter.MessageAdapter;
import com.example.healthmanage.entity.Message;


import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;



public class AIchatFragment extends Fragment {
    RecyclerView recyclerView;
    TextView welcomeTextView;
    EditText messageEditText;
    ImageButton sendButton;
    List<Message> messageList;
    MessageAdapter messageAdapter;
    public  static final MediaType JSON = MediaType.get("application/json");

    OkHttpClient client=new OkHttpClient();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_aichat, container, false);
        messageList=new ArrayList<>();

        recyclerView=view.findViewById(R.id.recycle_view);
        welcomeTextView=view.findViewById(R.id.welcome_text);
        messageEditText=view.findViewById(R.id.message_edit_text);
        sendButton=view.findViewById(R.id.send_btn);

        //setup recycle view
        messageAdapter=new MessageAdapter(messageList);
        recyclerView.setAdapter(messageAdapter);
        LinearLayoutManager llm = new LinearLayoutManager(getActivity());
        llm.setStackFromEnd(true);
        recyclerView.setLayoutManager(llm);

        //




        sendButton.setOnClickListener((v)-> {
            String question=messageEditText.getText().toString().trim();
            addToChat(question, Message.SENT_BY_ME);
            messageEditText.setText("");
            callAPI(question);

            welcomeTextView.setVisibility(View.GONE);

        });

        return view;
    }

    void addToChat(String message,String sentBy){
       getActivity().runOnUiThread(new Runnable() {
            @Override
            public void run() {
                messageList.add(new Message(message,sentBy));
                messageAdapter.notifyDataSetChanged();
                recyclerView.smoothScrollToPosition(messageAdapter.getItemCount());
            }
        });
    }
    void addResponse(String response){
        messageList.remove(messageList.size()-1);

        addToChat(response,Message.SENT_BY_BOT);
    }


    private static final long COOL_DOWN_PERIOD = 1000; // 1秒冷却时间
    private long lastRequestTime = 0;
    void callAPI(String question){
        long currentTime = System.currentTimeMillis();
        if(currentTime - lastRequestTime < COOL_DOWN_PERIOD){
            // 如果在冷却时间内尝试发送请求，就显示消息并返回

            return;
        }
        // 更新上次请求时间
        lastRequestTime = currentTime;
        messageList.add(new Message("正在输入中...",Message.SENT_BY_BOT));
        //okhttp
        JSONObject jsonBody=new JSONObject();
        JSONArray messagesArray = new JSONArray();
        JSONObject messageContent = new JSONObject();
        try {
            messageContent.put("role", "user");
            messageContent.put("content", question);
            messagesArray.put(messageContent);

            jsonBody.put("model","gpt-3.5-turbo");
            jsonBody.put("messages", messagesArray);
            jsonBody.put("temperature",0.7);

        } catch (JSONException e) {
            e.printStackTrace();
            // Handle exception properly
        }
        RequestBody body = RequestBody.create(jsonBody.toString(), JSON);
        Request request = new Request.Builder()
                .url("https://api.chatanywhere.com.cn/v1/chat/completions")
                .header("Content-Type", "application/json")
                .header("Authorization","Bearer sk-f7ab2XIE7YBV5Rexj2NhXXZvNEX6HBqfaSzoTjRyyBJ9rah3")
                .post(body)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                addResponse("Failed to load response due to "+e.getMessage());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                try{
                    if(response.isSuccessful()){
                        JSONObject jsonObject=null;
                        try {

                            jsonObject = new JSONObject(response.body().string());
                            JSONArray jsonArray = jsonObject.getJSONArray("choices");
                            String result = jsonArray.getJSONObject(0).getJSONObject("message").getString("content");
                            addResponse(result.trim());
                        }
                        catch (JSONException e){
                            e.printStackTrace();
                        }



                    }else if(response.code() == 429) {
                        // 请求过多，重试逻辑
                        Log.e("APIError", "Retrying after 429 response code.");

                    }
                    else {
//               addResponse("Failed to load response due to"+response.body().toString());
                        Log.e("APIError", "Failed with response code " + response.code());
                        addResponse("无法加载回应，请稍后再试。");
                    }

                }finally {
                    response.close();
                }

            }
        });


    }





}



