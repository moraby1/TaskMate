package com.assignment.taskmate.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.assignment.taskmate.R;
import com.assignment.taskmate.model.Task;

import java.util.ArrayList;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Task task);
        void onMarkComplete(Task task);
        void onDelete(Task task);
    }

    private List<Task> tasks = new ArrayList<>();
    private final OnItemClickListener listener;

    public TaskAdapter(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks != null ? tasks : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task t = tasks.get(position);
        holder.title.setText(t.name);               // corrected
        holder.priority.setText(t.priority);
        holder.deadline.setText(t.deadline == 0 ? "No deadline" : String.valueOf(t.deadline));
        holder.bind(t, listener);
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView title, priority, deadline;
        ImageButton btnComplete, btnDelete;

        TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tvTaskTitle);
            priority = itemView.findViewById(R.id.tvPriority);
            deadline = itemView.findViewById(R.id.tvDeadline);
            btnComplete = itemView.findViewById(R.id.btnComplete);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }

        void bind(Task t, OnItemClickListener listener) {
            itemView.setOnClickListener(v -> listener.onItemClick(t));
            btnComplete.setOnClickListener(v -> listener.onMarkComplete(t));
            btnDelete.setOnClickListener(v -> listener.onDelete(t));
        }
    }
}
