package com.example.todoapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

public class TaskDetailActivity extends Activity {
    @Override protected void onCreate(Bundle state) { super.onCreate(state); setContentView(R.layout.activity_task_detail);
        String id=getIntent().getStringExtra("id"); Task task=TaskStore.find(this,id);
        if(task==null){finish();return;}
        ((TextView)findViewById(R.id.detailTitle)).setText(task.title);
        ((TextView)findViewById(R.id.detailDate)).setText(TaskStore.displayDate(task.date));
        ((TextView)findViewById(R.id.detailDescription)).setText(task.description.isEmpty()?"Aucune description":task.description);
        ((TextView)findViewById(R.id.detailStatus)).setText("Status :  "+(task.done?"Terminée":task.status));
        ((ImageButton)findViewById(R.id.detailDelete)).setOnClickListener(v->{TaskStore.delete(this,id);finish();});
    }
}
