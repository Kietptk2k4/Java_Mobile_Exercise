package com.example.sqlitedemo.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.sqlitedemo.R;
import com.example.sqlitedemo.adapter.LopHocAdapter;
import com.example.sqlitedemo.model.LopHoc;
import com.example.sqlitedemo.sqlite.LopHocDAO;

import java.util.List;

public class DanhMucLopHocActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText edtTenLopHoc;
    private ListView lvDanhSachLopHoc;
    private List<LopHoc> lopHocList;
    private LopHocAdapter lopHocAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_danh_muc_lop_hoc);
        
        findViewById(R.id.btnLuuLopHoc).setOnClickListener(this);
        findViewById(R.id.btnThoatLopHoc).setOnClickListener(this);
        
        edtTenLopHoc = findViewById(R.id.edtTenLopHoc);
        lvDanhSachLopHoc = findViewById(R.id.lvdanhsachlophoc);
        
        lvDanhSachLopHoc.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                LopHocDAO lopHocDAO = new LopHocDAO(DanhMucLopHocActivity.this);
                LopHoc lopHoc = lopHocList.get(i);
                lopHocDAO.delete(lopHoc.getId());
                fillLopHocListView();
                Toast.makeText(DanhMucLopHocActivity.this, "Đã xóa lớp học", Toast.LENGTH_SHORT).show();
                return true;
            }
        });

        fillLopHocListView();
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.btnLuuLopHoc) {
            String tenLop = edtTenLopHoc.getText().toString().trim();
            if (tenLop.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập tên lớp", Toast.LENGTH_SHORT).show();
                return;
            }
            LopHoc lopHoc = new LopHoc();
            lopHoc.setTenlophoc(tenLop);
            LopHocDAO lopHocDAO = new LopHocDAO(this);
            lopHocDAO.insert(lopHoc);
            fillLopHocListView();
            edtTenLopHoc.setText("");
            Toast.makeText(this, "Đã lưu lớp học", Toast.LENGTH_LONG).show();
        } else if (view.getId() == R.id.btnThoatLopHoc) {
            finish();
        }
    }

    private void fillLopHocListView() {
        LopHocDAO lopHocDAO = new LopHocDAO(this);
        lopHocList = lopHocDAO.getAll();
        lopHocAdapter = new LopHocAdapter(this, lopHocList);
        lvDanhSachLopHoc.setAdapter(lopHocAdapter);
    }
}
