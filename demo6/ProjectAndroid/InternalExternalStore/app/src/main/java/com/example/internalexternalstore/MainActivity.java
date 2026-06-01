package com.example.internalexternalstore;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.Scanner;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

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
        findViewById(R.id.button2).setOnClickListener(this);
        findViewById(R.id.button3).setOnClickListener(this);
        findViewById(R.id.button4).setOnClickListener(this);
        findViewById(R.id.button5).setOnClickListener(this);
        findViewById(R.id.button6).setOnClickListener(this);
        findViewById(R.id.button7).setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if(id == R.id.button2){
            String readDataIS= readIS("myfile.txt");

            Toast.makeText(this,"Nội dung file: "+readDataIS, Toast.LENGTH_LONG).show();
        }
        if(id == R.id.button3){
            writeIS("myfile.txt"," Xin chào các bạn");

        }
        if(id == R.id.button4){
            String readDataIS= readFC("mycached.cache");
            Toast.makeText(this, "Data cache: "
                    + readDataIS, Toast.LENGTH_LONG).show();
        }
        if(id == R.id.button5){
            writeFC("mycached.cache","Xin chào các bạn");
        }
        if(id == R.id.button6){
            writeES("mysdcard.txt","Xin chào các bạn");
        }
        if(id == R.id.button7){
            String readDataIS= readES("mysdcard.txt");
            Toast.makeText(this,"Data sdcard: "+readDataIS, Toast.LENGTH_LONG).show();
        }


    }

    private String readES(String file) {
        try (FileInputStream fis = openFileInput(file)) {
            byte[] buffer = new byte[fis.available()];
            int length = fis.read(buffer);
            return new String(buffer, 0, length);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    private void writeES(String file, String data) {
        try (FileOutputStream fos = openFileOutput(file, MODE_PRIVATE)) {
            fos.write(data.getBytes());
            Toast.makeText(this,"Dữ liệu đã được ghi", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void writeFC(String filename, String data) {
        File cacheDir = getCacheDir();

        try (FileOutputStream fout= new FileOutputStream(new File(cacheDir, filename))) {
            fout.write(data.getBytes());
            Toast.makeText(this,"Dữ liệu đã được ghi", Toast.LENGTH_SHORT).show();
        }
        catch (Exception e){
            e.printStackTrace();
            Toast.makeText(this,"Lỗi ghi file", Toast.LENGTH_SHORT).show();
        }

    }

    private String readFC(String filename) {
        File cacheDir= getCacheDir();
        byte[] buffer = new byte[1024];
        int length;
        try(FileInputStream fin = new FileInputStream(new File(cacheDir, filename))){
            length = fin.read(buffer);
            return new String(buffer, 0, length);
        }
        catch (Exception e){
            e.printStackTrace();
            Toast.makeText(this,"Lỗi đọc file", Toast.LENGTH_SHORT).show();
        }
        return null;
    }

    private void writeIS(String file, String s) {
        String sdcard= getExternalFilesDir("")+"/"+file;
        try(OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(sdcard))){
            writer.write(file);
            Toast.makeText(this,"Dữ liệu đã được ghi", Toast.LENGTH_SHORT).show();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    private String readIS(String file) {
        String sdcard = getExternalFilesDir("")+"/"+file;
        try{
            Scanner scan= new Scanner(new File(sdcard));
            String data="";
            while( scan.hasNextLine()){
                data+=scan.nextLine() + "\n";
            }
            return data;
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
}