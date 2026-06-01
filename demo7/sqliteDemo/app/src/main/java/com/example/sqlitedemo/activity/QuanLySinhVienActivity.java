package com.example.sqlitedemo.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.sqlitedemo.R;
import com.example.sqlitedemo.adapter.LopHocAdapter;
import com.example.sqlitedemo.adapter.SinhVienAdapter;
import com.example.sqlitedemo.helper.DateTimeHelper;
import com.example.sqlitedemo.model.LopHoc;
import com.example.sqlitedemo.model.SinhVien;
import com.example.sqlitedemo.sqlite.LopHocDAO;
import com.example.sqlitedemo.sqlite.SinhVienDAO;

import java.util.List;

public class QuanLySinhVienActivity extends AppCompatActivity implements View.OnClickListener {
    EditText edtMaSV, edtHotenSV, edtNgaySinhSV;
    ListView lvDanhsachSinhvien;
    Spinner spLopHoc;
    SinhVienAdapter sinhVienAdapter;
    private List<LopHoc> lopHocList;
    private List<SinhVien> sinhVienList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quan_ly_sinhvien);

        findViewById(R.id.btnLuuSinhVien).setOnClickListener(this);
        findViewById(R.id.btnThoatSinhVien).setOnClickListener(this);

        edtMaSV = findViewById(R.id.edtMaSV);
        edtHotenSV = findViewById(R.id.edtHotenSV);
        edtNgaySinhSV = findViewById(R.id.edtNgaySinhSV);
        spLopHoc = findViewById(R.id.spLopHoc);

        fillLopHocToSpinner();

        lvDanhsachSinhvien = findViewById(R.id.lvDanhsachSinhvien);

        spLopHoc.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                fillLopHocToListView();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });
        
        fillLopHocToListView();
    }

    private void fillLopHocToListView() {
        SinhVienDAO sinhVienDAO = new SinhVienDAO(this);
        try {
            if (lopHocList != null && !lopHocList.isEmpty()) {
                int lopHocid = lopHocList.get(spLopHoc.getSelectedItemPosition()).getId();
                sinhVienList = sinhVienDAO.getAllByLophoc(lopHocid);
                sinhVienAdapter = new SinhVienAdapter(this, sinhVienList);
                lvDanhsachSinhvien.setAdapter(sinhVienAdapter);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void fillLopHocToSpinner() {
        LopHocDAO lopHocDAO = new LopHocDAO(this);
        lopHocList = lopHocDAO.getAll();
        LopHocAdapter lopHocAdapter = new LopHocAdapter(this, lopHocList);
        spLopHoc.setAdapter(lopHocAdapter);
    }

    @Override
    public void onClick(View view) {
        SinhVienDAO sinhVienDAO = new SinhVienDAO(this);
        if (view.getId() == R.id.btnLuuSinhVien) {
            try {
                SinhVien sinhVien = new SinhVien();
                sinhVien.setId(edtMaSV.getText().toString());
                sinhVien.setHoten(edtHotenSV.getText().toString());
                sinhVien.setNgaysinh(DateTimeHelper.toDate(edtNgaySinhSV.getText().toString()));
                
                int lopHocPos = spLopHoc.getSelectedItemPosition();
                if (lopHocPos != AdapterView.INVALID_POSITION) {
                    sinhVien.setLophocid(lopHocList.get(lopHocPos).getId());
                    sinhVienDAO.insert(sinhVien);
                    Toast.makeText(this, "Sinh viên đã được lưu", Toast.LENGTH_LONG).show();
                    fillLopHocToListView();
                } else {
                    Toast.makeText(this, "Vui lòng chọn lớp học", Toast.LENGTH_LONG).show();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                Toast.makeText(this, "Lỗi: " + ex.getMessage(), Toast.LENGTH_LONG).show();
            }
        } else if (view.getId() == R.id.btnThoatSinhVien) {
            finish();
        }
    }
}
