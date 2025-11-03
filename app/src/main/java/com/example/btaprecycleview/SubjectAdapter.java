package com.example.btaprecycleview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SubjectAdapter extends RecyclerView.Adapter<SubjectAdapter.SubjectViewHolder> {
    private List<Subject> subjects;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Subject subject, int position);
        void onItemLongClick(Subject subject, int position);
    }

    public SubjectAdapter(List<Subject> subjects, OnItemClickListener listener) {
        this.subjects = subjects;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SubjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_subject, parent, false);
        return new SubjectViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SubjectViewHolder holder, int position) {
        Subject subject = subjects.get(position);
        holder.tvIcon.setText(subject.getIcon());
        holder.tvName.setText(subject.getName());
        holder.tvTeacher.setText(subject.getTeacher());
        holder.tvSchedule.setText(subject.getSchedule());
        holder.tvTime.setText(subject.getTime());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(subject, position);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) {
                listener.onItemLongClick(subject, position);
            }
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return subjects.size();
    }

    static class SubjectViewHolder extends RecyclerView.ViewHolder {
        TextView tvIcon, tvName, tvTeacher, tvSchedule, tvTime;

        public SubjectViewHolder(@NonNull View itemView) {
            super(itemView);
            tvIcon = itemView.findViewById(R.id.tvIcon);
            tvName = itemView.findViewById(R.id.tvSubjectName);
            tvTeacher = itemView.findViewById(R.id.tvTeacher);
            tvSchedule = itemView.findViewById(R.id.tvSchedule);
            tvTime = itemView.findViewById(R.id.tvTime);
        }
    }
}