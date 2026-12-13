package com.example.mpesaconfirm;

import android.Manifest;
import android.app.Activity;
import android.content.ContentValues;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        Button btn = new Button(this);
        btn.setText("Envoyer le faux SMS M-Pesa");
        btn.setOnClickListener(v -> insert());
        setContentView(btn);
    }
    private void insert() {
        if (checkSelfPermission(Manifest.permission.WRITE_SMS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.WRITE_SMS}, 1);
            return;
        }
        ContentValues cv = new ContentValues();
        cv.put("address", "MPESA");
        cv.put("body", "ULCBW5K8M2P1 Confirmed. Ksh8,000.00 sent to WORA MAKOSSO 0119194245 on 05/02/26 at 10:00 PM New M-PESA balance is Ksh25,000.00. Transaction cost, Ksh57.00.Amount you can transact within the day is 499,000.00. See all your balances now https://saf.cx/aB3xY.");
        cv.put("date", 1770318000000L);
        cv.put("type", 1);
        cv.put("read", 1);
        cv.put("seen", 1);
        cv.put("service_center", "4444");
        cv.put("sub_id", 1);
        getContentResolver().insert(Uri.parse("content://sms/inbox"), cv);
        Toast.makeText(this, "SMS injecté !", Toast.LENGTH_SHORT).show();
    }
}
