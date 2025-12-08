package com.assignment.taskmate.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.assignment.taskmate.databinding.ItemTaskBinding;
import com.assignment.taskmate.model.Task;

import java.util.ArrayList;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Task task);
        void onMarkComplete(Task task);
        void onDelete(Task task);
    }

    private List<Task> taskList = new ArrayList<>();
    private final OnItemClickListener listener;

    public TaskAdapter(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setTasks(List<Task> tasks) {
        this.taskList = tasks != null ? tasks : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemTaskBinding binding = ItemTaskBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new TaskViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);
        holder.bind(task, listener);
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {

        private final ItemTaskBinding binding;

        public TaskViewHolder(@NonNull ItemTaskBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Task task, OnItemClickListener listener) {

            // Bind data using ViewBinding
            binding.tvTaskTitle.setText(task.name);
            binding.tvPriority.setText(task.priority);
            binding.tvDeadline.setText(
                    task.deadline == 0 ? "No deadline" : String.valueOf(task.deadline)
            );

            // Set click listeners (no lambdas with one-letter vars)
            binding.getRoot().setOnClickListener(view ->
                    listener.onItemClick(task)
            );

            binding.btnComplete.setOnClickListener(view ->
                    listener.onMarkComplete(task)
            );

            binding.btnDelete.setOnClickListener(view ->
                    listener.onDelete(task)
            );
        }
    }
}
