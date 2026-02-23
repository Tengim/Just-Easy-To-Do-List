package com.example.todolist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AddTaskActivity extends AppCompatActivity {

    private EditText editTitle, editDescription;
    private Button buttonSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        editTitle = findViewById(R.id.editTitle);
        editDescription = findViewById(R.id.editDescription);
        buttonSave = findViewById(R.id.buttonSave);

        // Получаем Intent и проверяем режим редактирования
        Intent intent = getIntent();
        if (intent != null && "edit".equals(intent.getStringExtra("mode"))) {
            // Режим редактирования: заполняем поля
            String title = intent.getStringExtra("title");
            String description = intent.getStringExtra("description");
            editTitle.setText(title);
            editDescription.setText(description);
            buttonSave.setText("Обновить");
        }

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = editTitle.getText().toString().trim();
                String description = editDescription.getText().toString().trim();

                if (title.isEmpty()) {
                    editTitle.setError("Введите заголовок");
                    return;
                }

                Intent resultIntent = new Intent();
                resultIntent.putExtra("title", title);
                resultIntent.putExtra("description", description);

                // Если мы в режиме редактирования, добавляем task_id в результат
                if ("edit".equals(getIntent().getStringExtra("mode"))) {
                    long taskId = getIntent().getLongExtra("task_id", -1);
                    resultIntent.putExtra("task_id", taskId);
                }

                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
    }
}