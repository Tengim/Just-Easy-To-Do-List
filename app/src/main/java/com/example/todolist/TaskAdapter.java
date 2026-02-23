package com.example.todolist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.TextView;

import java.util.List;

public class TaskAdapter extends BaseAdapter {
    private List<Task> taskList;
    private LayoutInflater inflater;
    private ListView listView;
    private MainActivity activity; // ссылка на активность

    public TaskAdapter(MainActivity activity, List<Task> taskList, ListView listView) {
        this.activity = activity;
        this.taskList = taskList;
        this.inflater = activity.getLayoutInflater();
        this.listView = listView;
    }

    @Override
    public int getCount() {
        return taskList.size();
    }

    @Override
    public Object getItem(int position) {
        return taskList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_task, parent, false);
        }

        Task task = taskList.get(position);

        TextView titleView = convertView.findViewById(R.id.textViewTitle);
        TextView descriptionView = convertView.findViewById(R.id.textViewDescription);
        CheckBox checkBox = convertView.findViewById(R.id.checkBoxCompleted);

        titleView.setText(task.getTitle());
        descriptionView.setText(task.getDescription());
        checkBox.setChecked(task.isCompleted());

        // Обработка чекбокса: сохраняем состояние и вызываем сохранение
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            task.setCompleted(isChecked);
            activity.saveTasks(); // Сохраняем изменения сразу
        });

        // Обработчик клика на всю строку (для открытия деталей)
        convertView.setOnClickListener(v -> {
            listView.performItemClick(v, position, getItemId(position));
        });

        return convertView;
    }
}