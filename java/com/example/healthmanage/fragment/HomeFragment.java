package com.example.healthmanage.fragment;

import static com.example.healthmanage.useAPI.HttpUtil.sendGet;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import com.example.healthmanage.R;
import com.example.healthmanage.adapter.NewsAdapter;
import com.example.healthmanage.entity.NewsItem;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class HomeFragment extends Fragment {

    private ListView listView;
    private List<NewsItem> newsItemList;
    private NewsAdapter adapter;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        listView=view.findViewById(R.id.newsListView);
        newsItemList=new ArrayList<>();
        Map<String, String> map = new HashMap<String, String>();
        map.put("Content-Type", "application/json; charset=utf-8");
        map.put("Cookie", "buvid3=0; CURRENT_FNVAL=4048; _uuid=5B2FD83D-D10FA-3BCD-2B8D-410BF1644384373039infoc; rpdid=|(J~JJ~mYJ~R0J'uYm~u|~Y~J; enable_web_push=DISABLE; header_theme_version=CLOSE; home_feed_column=4; browser_resolution=1232-645; buvid_fp_plain=undefined; PVID=1; bp_video_offset_2064812222=0; fingerprint=81f0e8cce809b5a1e0fb06a5abbb307c; buvid_fp=81f0e8cce809b5a1e0fb06a5abbb307c; innersign=0; b_lsid=3B7A110410_18C5941D29D; bsource=search_bing; buvid4=0754AEEC-21AC-360C-5862-95FF466A5E5E73430-023101218-PTOu6wzLz387oF2d1LAj/A%3D%3D; sid=flmsze37; b_nut=1702304894; buvid3=7429DE09-5901-31C0-0B18-336FE856EC8691697infoc");
        map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36 Edg/120.0.0.0");
        //获取API接口地址
        String result = sendGet("https://api.bilibili.com/x/web-interface/search/all/v2?keyword=%E5%81%A5%E5%BA%B7%E7%AE%A1%E7%90%86", map);
        try {
            JSONObject jsonResponse = new JSONObject(result);
            //获取API数据
            JSONArray newsList = jsonResponse.getJSONObject("data").getJSONArray("result").getJSONObject(11).getJSONArray("data");  //这里的newslist不是newsList
            for(int i = 0; i < 20; i++) {
                JSONObject newsObject = newsList.getJSONObject(i);
                String title = newsObject.getString("title").replaceAll("<em class=.*?>(.*?)</em>", "$1");
                String url = newsObject.getString("arcurl");
                newsItemList.add(new NewsItem(title, url));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        adapter = new NewsAdapter(getContext(), newsItemList);
        listView.setAdapter(adapter);
        adapter.notifyDataSetChanged();


        return view;
    }


}
