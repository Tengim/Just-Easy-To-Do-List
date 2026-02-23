package com.example.todolist;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final int ADD_TASK_REQUEST = 1;
    private static final int DETAIL_REQUEST = 2;

    private static final String PREFS_NAME = "TodoPrefs";
    private static final String KEY_TASKS = "tasks";

    private ListView listView;
    private TaskAdapter adapter;
    private List<Task> taskList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        listView = findViewById(R.id.listView);

        // Загружаем задачи из SharedPreferences
        loadTasks();

        adapter = new TaskAdapter(this, taskList, listView); // если адаптер требует listView
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Task task = taskList.get(position);
                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("task_id", task.getId());
                intent.putExtra("title", task.getTitle());
                intent.putExtra("description", task.getDescription());
                startActivityForResult(intent, DETAIL_REQUEST);
            }
        });
    }

    public void AddTask(View view) {
        Intent intent = new Intent(this, AddTaskActivity.class);
        startActivityForResult(intent, ADD_TASK_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ADD_TASK_REQUEST && resultCode == RESULT_OK) {
            String title = data.getStringExtra("title");
            String description = data.getStringExtra("description");
            Task newTask = new Task(title, description, false);
            taskList.add(newTask);
            adapter.notifyDataSetChanged();
            saveTasks(); // сохраняем после добавления

        } else if (requestCode == DETAIL_REQUEST && resultCode == RESULT_OK) {
            String action = data.getStringExtra("action");
            long taskId = data.getLongExtra("task_id", -1);

            if ("delete".equals(action)) {
                Task taskToRemove = findTaskById(taskId);
                if (taskToRemove != null) {
                    taskList.remove(taskToRemove);
                    adapter.notifyDataSetChanged();
                    saveTasks(); // сохраняем после удаления
                }
            } else if ("update".equals(action)) {
                Task taskToUpdate = findTaskById(taskId);
                if (taskToUpdate != null) {
                    String newTitle = data.getStringExtra("title");
                    String newDescription = data.getStringExtra("description");
                    taskToUpdate.setTitle(newTitle);
                    taskToUpdate.setDescription(newDescription);
                    adapter.notifyDataSetChanged();
                    saveTasks(); // сохраняем после изменения
                }
            }
        }
    }

    private Task findTaskById(long id) {
        for (Task task : taskList) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    // Сохранение списка задач в SharedPreferences
    public void saveTasks() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        Gson gson = new Gson();
        String json = gson.toJson(taskList);
        editor.putString(KEY_TASKS, json);
        editor.apply();
    }

    // Загрузка списка задач из SharedPreferences
    private void loadTasks() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        Gson gson = new Gson();
        String json = prefs.getString(KEY_TASKS, null);
        Type type = new TypeToken<ArrayList<Task>>(){}.getType();
        taskList = gson.fromJson(json, type);

        if (taskList == null) {
            // При первом запуске создаём тестовые задачи
            taskList = new ArrayList<>();
            taskList.add(new Task("Купить продукты", "Молоко, хлеб, яйца", false));
            taskList.add(new Task("Сделать зарядку", "30 минут", false));
        }
    }
}