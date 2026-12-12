package com.example.todoapp;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONException;
import java.util.ArrayList;
import java.util.List;

public final class TaskStore {
    private static final String PREF="todo_data", KEY="tasks";
    private TaskStore() {}
    public static List<Task> load(Context c) {
        List<Task> tasks=new ArrayList<>();
        String raw=c.getSharedPreferences(PREF,Context.MODE_PRIVATE).getString(KEY,"[]");
        try { JSONArray a=new JSONArray(raw); for(int i=0;i<a.length();i++) tasks.add(Task.fromJson(a.getJSONObject(i))); }
        catch(JSONException ignored) { }
        return tasks;
    }
    public static void save(Context c,List<Task> tasks) {
        JSONArray a=new JSONArray();
        try { for(Task t:tasks) a.put(t.toJson()); } catch(JSONException ignored) { }
        SharedPreferences p=c.getSharedPreferences(PREF,Context.MODE_PRIVATE);
        p.edit().putString(KEY,a.toString()).apply();
    }
    public static Task find(Context c,String id) {
        for(Task t:load(c)) if(t.id.equals(id)) return t;
        return null;
    }
    public static void delete(Context c,String id) {
        List<Task> all=load(c); for(int i=all.size()-1;i>=0;i--) if(all.get(i).id.equals(id)) all.remove(i); save(c,all);
    }
    public static String displayDate(String raw) {
        if(raw==null || raw.isEmpty()) return "Sans date";
        try { java.text.SimpleDateFormat in=new java.text.SimpleDateFormat("yyyy-MM-dd",java.util.Locale.getDefault());
            java.text.SimpleDateFormat out=new java.text.SimpleDateFormat("dd MMM 'à' HH'h'mm",java.util.Locale.FRENCH);
            return out.format(in.parse(raw));
        } catch(Exception e) { return raw; }
    }
}
