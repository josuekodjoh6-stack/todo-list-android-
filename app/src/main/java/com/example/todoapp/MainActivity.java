package com.example.todoapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;

public class MainActivity extends Activity {
    private LinearLayout list;
    private TextView empty;
    @Override protected void onCreate(Bundle state) { super.onCreate(state); setContentView(R.layout.activity_main);
        list=findViewById(R.id.taskList); empty=findViewById(R.id.emptyText);
        ((Button)findViewById(R.id.addButton)).setOnClickListener(v->startActivity(new Intent(this,TaskFormActivity.class)));
    }
    @Override protected void onResume() { super.onResume(); render(); }
    private void render() {
        list.removeAllViews(); List<Task> tasks=TaskStore.load(this); empty.setVisibility(tasks.isEmpty()?View.VISIBLE:View.GONE);
        for(Task task:tasks) {
            View row=LayoutInflater.from(this).inflate(R.layout.row_task,list,false);
            TextView title=row.findViewById(R.id.taskTitle), date=row.findViewById(R.id.taskDate);
            CheckBox check=row.findViewById(R.id.taskCheck);
            title.setText(task.title); date.setText(TaskStore.displayDate(task.date)); check.setChecked(task.done);
            if(task.done) title.setPaintFlags(title.getPaintFlags()|Paint.STRIKE_THRU_TEXT_FLAG);
            row.findViewById(R.id.taskContent).setOnClickListener(v->{ Intent i=new Intent(this,TaskDetailActivity.class); i.putExtra("id",task.id); startActivity(i); });
            check.setOnCheckedChangeListener((button,checked)->{ List<Task> all=TaskStore.load(this); for(Task t:all) if(t.id.equals(task.id)){ t.done=checked; t.status=checked?"Terminée":"À faire"; } TaskStore.save(this,all); render(); });
            ((ImageButton)row.findViewById(R.id.deleteButton)).setOnClickListener(v->{TaskStore.delete(this,task.id);render();});
            list.addView(row);
        }
    }
}
