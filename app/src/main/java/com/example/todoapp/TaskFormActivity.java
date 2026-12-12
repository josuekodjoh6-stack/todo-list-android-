package com.example.todoapp;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public class TaskFormActivity extends Activity {
    private String date="";
    private Button dateButton;
    private final SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd",Locale.US);
    @Override protected void onCreate(Bundle state) { super.onCreate(state); setContentView(R.layout.activity_task_form);
        EditText title=findViewById(R.id.titleInput), description=findViewById(R.id.descriptionInput);
        Spinner status=findViewById(R.id.statusSpinner); dateButton=findViewById(R.id.dateButton);
        dateButton.setOnClickListener(v->{Calendar c=Calendar.getInstance(); new DatePickerDialog(this,(view,y,m,d)->{
            Calendar chosen=Calendar.getInstance(); chosen.set(y,m,d); date=formatter.format(chosen.getTime());
            dateButton.setText(new SimpleDateFormat("dd MMM yyyy",Locale.FRENCH).format(chosen.getTime()));
        },c.get(Calendar.YEAR),c.get(Calendar.MONTH),c.get(Calendar.DAY_OF_MONTH)).show();});
        ((Button)findViewById(R.id.saveButton)).setOnClickListener(v->{String name=title.getText().toString().trim();
            if(name.isEmpty()){title.setError("Le titre est obligatoire");title.requestFocus();return;}
            String selected=status.getSelectedItem().toString(); Task t=new Task(UUID.randomUUID().toString(),name,description.getText().toString().trim(),date,selected,selected.equals("Terminée"));
            List<Task> all=TaskStore.load(this); all.add(t); TaskStore.save(this,all);
            Toast.makeText(this,"Tâche enregistrée",Toast.LENGTH_SHORT).show(); finish();
        });
    }
}
