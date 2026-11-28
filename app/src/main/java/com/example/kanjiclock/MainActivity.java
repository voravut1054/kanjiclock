package com.example.kanjiclock;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

/** หน้าจอเปล่า ๆ บอกวิธีเพิ่มวิดเจ็ต (ต้องมีเพื่อให้แอปเปิดได้และวิดเจ็ตทำงานเสถียร) */
public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView tv = new TextView(this);
        tv.setText("นาฬิกาคันจิ\n\nกดค้างที่หน้าจอหลัก\n→ เลือก \"วิดเจ็ต\"\n→ เลือก \"นาฬิกาคันจิ\"");
        tv.setTextColor(Color.parseColor("#F6C945"));
        tv.setTextSize(22);
        tv.setGravity(Gravity.CENTER);
        tv.setBackgroundColor(Color.BLACK);
        tv.setPadding(48, 48, 48, 48);
        setContentView(tv);
        ClockWidgetProvider.updateAll(this);
    }
}
