package com.example.dailyquote;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
import java.text.SimpleDateFormat;
import java.util.*;

public class QuoteStore {
    private static final String PREF = "daily_quote_store";
    private static final String KEY = "quotes";
    static SharedPreferences prefs(Context c) { return c.getSharedPreferences(PREF, Context.MODE_PRIVATE); }

    public static class Quote {
        public String text, author, category;
        Quote(String t, String a, String c) { text=t; author=a; category=c; }
    }

    public static List<Quote> all(Context c) {
        String raw = prefs(c).getString(KEY, null);
        List<Quote> list = new ArrayList<>();
        if (raw == null) {
            list.add(new Quote("生活不止眼前的苟且，还有诗和远方。", "高晓松", "人生"));
            list.add(new Quote("读书不觉已春深，一寸光阴一寸金。", "王贞白", "文学"));
            list.add(new Quote("知之者不如好之者，好之者不如乐之者。", "《论语》", "教育"));
            save(c, list);
            return list;
        }
        try {
            JSONArray arr = new JSONArray(raw);
            for (int i=0;i<arr.length();i++) {
                JSONObject o=arr.getJSONObject(i);
                list.add(new Quote(o.optString("text"), o.optString("author"), o.optString("category","其他")));
            }
        } catch(Exception ignored) {}
        return list;
    }

    public static void save(Context c, List<Quote> list) {
        JSONArray arr = new JSONArray();
        try {
            for (Quote q:list) {
                JSONObject o=new JSONObject();
                o.put("text",q.text); o.put("author",q.author); o.put("category",q.category);
                arr.put(o);
            }
            prefs(c).edit().putString(KEY,arr.toString()).apply();
        } catch(Exception ignored) {}
    }

    public static Quote today(Context c) {
        List<Quote> list=all(c);
        if (list.isEmpty()) return new Quote("添加一句喜欢的话，让它陪伴今天。","每日佳句","提示");
        String day=new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
        SharedPreferences p=prefs(c);
        String savedDay=p.getString("day","");
        int index=p.getInt("index",-1);
        if (!day.equals(savedDay) || index<0 || index>=list.size()) {
            int previous=p.getInt("index",-1);
            if (list.size()>1) {
                index=new Random().nextInt(list.size());
                if (index==previous) index=(index+1)%list.size();
            } else index=0;
            p.edit().putString("day",day).putInt("index",index).apply();
        }
        return list.get(index);
    }

    public static void chooseNew(Context c) {
        List<Quote> list=all(c);
        if (list.isEmpty()) return;
        int old=prefs(c).getInt("index",-1);
        int n=list.size()>1 ? new Random().nextInt(list.size()) : 0;
        if (list.size()>1 && n==old) n=(n+1)%list.size();
        String day=new SimpleDateFormat("yyyyMMdd",Locale.getDefault()).format(new Date());
        prefs(c).edit().putString("day",day).putInt("index",n).apply();
    }
}
