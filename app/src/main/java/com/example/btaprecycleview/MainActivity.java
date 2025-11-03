package com.example.btaprecycleview;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private SubjectAdapter adapter;
    private FloatingActionButton fabAdd;
    private List<Subject> subjects = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initData();
        setupRecyclerView();
        setupFab();
    }

    private void initData() {
        subjects.add(new Subject("Toán Học", "Thầy Nguyễn Văn A", "Thứ 2, 4, 6", "7:30 - 9:00", "⊕"));
        subjects.add(new Subject("Văn Học", "Cô Trần Thị B", "Thứ 3, 5", "9:15 - 10:45", "📖"));
        subjects.add(new Subject("Tiếng Anh", "Cô Lê Thị C", "Thứ 2, 4", "13:30 - 15:00", "🌍"));
        subjects.add(new Subject("Vật Lý", "Thầy Phạm Văn D", "Thứ 3, 6", "7:30 - 9:00", "⚛"));
        subjects.add(new Subject("Hóa Học", "Cô Hoàng Thị E", "Thứ 5", "9:15 - 10:45", "🧪"));
        subjects.add(new Subject("Sinh Học", "Thầy Đặng Văn F", "Thứ 2, 5", "13:30 - 15:00", "🌿"));
    }

    private void setupRecyclerView() {
        recyclerView = findViewById(R.id.recyclerView);
        adapter = new SubjectAdapter(subjects, new SubjectAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Subject subject, int position) {
                showSubjectDetails(subject);
            }

            @Override
            public void onItemLongClick(Subject subject, int position) {
                showDeleteDialog(position);
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private void setupFab() {
        fabAdd = findViewById(R.id.fabAdd);
        fabAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddSubjectDialog();
            }
        });
    }

    private void showSubjectDetails(Subject subject) {
        String message = "Môn học: " + subject.getName() + "\n" +
                "Giáo viên: " + subject.getTeacher() + "\n" +
                "Lịch học: " + subject.getSchedule() + "\n" +
                "Giờ học: " + subject.getTime();

        new AlertDialog.Builder(this)
                .setTitle("Chi tiết môn học")
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }

    private void showDeleteDialog(final int position) {
        new AlertDialog.Builder(this)
                .setTitle("Xóa môn học")
                .setMessage("Bạn có chắc muốn xóa môn học này?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    subjects.remove(position);
                    adapter.notifyItemRemoved(position);
                    Toast.makeText(MainActivity.this, "Đã xóa môn học", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void showAddSubjectDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_subject, null);
        final EditText etName = dialogView.findViewById(R.id.etSubjectName);
        final EditText etTeacher = dialogView.findViewById(R.id.etTeacher);
        final EditText etSchedule = dialogView.findViewById(R.id.etSchedule);
        final EditText etTime = dialogView.findViewById(R.id.etTime);

        new AlertDialog.Builder(this)
                .setTitle("Thêm môn học mới")
                .setView(dialogView)
                .setPositiveButton("Thêm", (dialog, which) -> {
                    String name = etName.getText().toString();
                    String teacher = etTeacher.getText().toString();
                    String schedule = etSchedule.getText().toString();
                    String time = etTime.getText().toString();

                    if (!name.isEmpty()) {
                        Subject newSubject = new Subject(name, teacher, schedule, time, "📚");
                        subjects.add(newSubject);
                        adapter.notifyItemInserted(subjects.size() - 1);
                        Toast.makeText(MainActivity.this, "Đã thêm môn học", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }
}