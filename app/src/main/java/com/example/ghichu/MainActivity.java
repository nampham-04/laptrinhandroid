package com.example.ghichu;

import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    Database database;
    RecyclerView recyclerView;
    List<GhiChu> ghiChuList;
    GhiChuAdapter adapter;
    FloatingActionButton fab;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        recyclerView = findViewById(R.id.recyclerViewGhiChu);
        fab = findViewById(R.id.fab);

        database = new Database(this);
        ghiChuList = new ArrayList<>();
        adapter = new GhiChuAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        loadData();

        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDialogThem();
            }
        });
    }

    private void loadData() {
        Cursor cursor = database.getAllData();
        ghiChuList.clear();
        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String ten = cursor.getString(1);
            ghiChuList.add(new GhiChu(id, ten));
        }
        adapter.notifyDataSetChanged();
    }

    private void showDialogThem() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = this.getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_add_ghichu, null);
        final EditText edtTenGhiChu = view.findViewById(R.id.edtTenGhiChu);

        builder.setView(view)
                .setTitle("Thêm Ghi Chú")
                .setPositiveButton("Thêm", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String tenGhiChu = edtTenGhiChu.getText().toString();
                        if (!tenGhiChu.isEmpty()) {
                            database.insertData(tenGhiChu);
                            loadData();
                            Toast.makeText(MainActivity.this, "Đã thêm", Toast.LENGTH_SHORT).show();
                        }
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    public void showDialogSua(GhiChu ghiChu) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = this.getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_add_ghichu, null);
        final EditText edtTenGhiChu = view.findViewById(R.id.edtTenGhiChu);
        edtTenGhiChu.setText(ghiChu.getTenGhiChu());

        builder.setView(view)
                .setTitle("Sửa Ghi Chú")
                .setPositiveButton("Lưu", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String tenGhiChuMoi = edtTenGhiChu.getText().toString();
                        if (!tenGhiChuMoi.isEmpty()) {
                            database.updateData(String.valueOf(ghiChu.getId()), tenGhiChuMoi);
                            loadData();
                            Toast.makeText(MainActivity.this, "Đã cập nhật", Toast.LENGTH_SHORT).show();
                        }
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    public void showDialogXoa(GhiChu ghiChu) {
        new AlertDialog.Builder(this)
                .setTitle("Xóa Ghi Chú")
                .setMessage("Bạn có chắc chắn muốn xóa ghi chú này không?")
                .setPositiveButton("Xóa", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        database.deleteData(String.valueOf(ghiChu.getId()));
                        loadData();
                        Toast.makeText(MainActivity.this, "Đã xóa", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    class GhiChuAdapter extends RecyclerView.Adapter<GhiChuAdapter.ViewHolder> {

        private int[] colors = new int[]{
                R.color.note_color_1,
                R.color.note_color_2,
                R.color.note_color_3,
                R.color.note_color_4,
                R.color.note_color_5,
                R.color.note_color_6,
                R.color.note_color_7,
                R.color.note_color_8,
                R.color.note_color_9,
                R.color.note_color_10
        };

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item_ghichu, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            final GhiChu ghiChu = ghiChuList.get(position);
            holder.tvTenGhiChu.setText(ghiChu.getTenGhiChu());

            int color_res_id = colors[position % colors.length];
            holder.cardView.setCardBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), color_res_id));

            holder.ivSua.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showDialogSua(ghiChu);
                }
            });

            holder.ivXoa.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showDialogXoa(ghiChu);
                }
            });
        }

        @Override
        public int getItemCount() {
            return ghiChuList.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvTenGhiChu;
            ImageView ivSua, ivXoa;
            CardView cardView;

            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                tvTenGhiChu = itemView.findViewById(R.id.tvTenGhiChu);
                ivSua = itemView.findViewById(R.id.ivSua);
                ivXoa = itemView.findViewById(R.id.ivXoa);
                cardView = itemView.findViewById(R.id.cardView);
            }
        }
    }
}
