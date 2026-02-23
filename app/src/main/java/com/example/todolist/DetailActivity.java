package com.example.todolist;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private static final int EDIT_REQUEST = 100;

    private long taskId;
    private String title;
    private String description;

    private TextView textViewTitle;
    private TextView textViewDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        textViewTitle = findViewById(R.id.textViewTitle);
        textViewDescription = findViewById(R.id.textViewDescription);
        Button buttonEdit = findViewById(R.id.buttonEdit);
        Button buttonDelete = findViewById(R.id.buttonDelete);

        // Получаем данные из Intent
        Intent intent = getIntent();
        taskId = intent.getLongExtra("task_id", -1);
        title = intent.getStringExtra("title");
        description = intent.getStringExtra("description");

        textViewTitle.setText(title);
        textViewDescription.setText(description);

        buttonEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent editIntent = new Intent(DetailActivity.this, AddTaskActivity.class);
                editIntent.putExtra("mode", "edit");
                editIntent.putExtra("task_id", taskId);
                editIntent.putExtra("title", title);
                editIntent.putExtra("description", description);
                startActivityForResult(editIntent, EDIT_REQUEST);
            }
        });

        buttonDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Показываем диалог подтверждения
                new AlertDialog.Builder(DetailActivity.this)
                        .setTitle("Подтверждение удаления")
                        .setMessage("Вы уверены, что хотите удалить задачу?")
                        .setPositiveButton("Удалить", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                // Подтверждено – отправляем результат
                                Intent resultIntent = new Intent();
                                resultIntent.putExtra("action", "delete");
                                resultIntent.putExtra("task_id", taskId);
                                setResult(RESULT_OK, resultIntent);
                                finish();
                            }
                        })
                        .setNegativeButton("Отмена", null)
                        .show();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == EDIT_REQUEST && resultCode == RESULT_OK) {
            String newTitle = data.getStringExtra("title");
            String newDescription = data.getStringExtra("description");

            title = newTitle;
            description = newDescription;
            textViewTitle.setText(title);
            textViewDescription.setText(description);

            Intent resultIntent = new Intent();
            resultIntent.putExtra("action", "update");
            resultIntent.putExtra("task_id", taskId);
            resultIntent.putExtra("title", title);
            resultIntent.putExtra("description", description);
            setResult(RESULT_OK, resultIntent);
        }
    }
}