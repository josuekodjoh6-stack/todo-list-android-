package com.example.todoapp;

import org.json.JSONException;
import org.json.JSONObject;

public class Task {
    public String id, title, description, date, status;
    public boolean done;

    public Task(String id, String title, String description, String date, String status, boolean done) {
        this.id=id; this.title=title; this.description=description; this.date=date; this.status=status; this.done=done;
    }
    JSONObject toJson() throws JSONException {
        JSONObject o=new JSONObject(); o.put("id",id); o.put("title",title); o.put("description",description);
        o.put("date",date); o.put("status",status); o.put("done",done); return o;
    }
    static Task fromJson(JSONObject o) throws JSONException {
        return new Task(o.getString("id"),o.getString("title"),o.optString("description"),o.optString("date"),o.optString("status","À faire"),o.optBoolean("done",false));
    }
}
