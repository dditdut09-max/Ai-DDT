package com.ditdut.floatingaipro;

import android.app.Service;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.IBinder;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

public class FloatingService extends Service {
    private WindowManager wm;
    private View bubble;
    private View panel;
    private WindowManager.LayoutParams bubbleParams;
    private WindowManager.LayoutParams panelParams;
    private static final String CHANNEL = "ditdut_floating";

    @Override public void onCreate() {
        super.onCreate();
        createNotification();
        startForeground(7, buildNotification());
        wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        showBubble();
    }

    private void createNotification() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel channel = new NotificationChannel(CHANNEL, "Floating Assistant", NotificationManager.IMPORTANCE_LOW);
            ((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(channel);
        }
    }

    private Notification buildNotification() {
        Notification.Builder b = Build.VERSION.SDK_INT >= 26
            ? new Notification.Builder(this, CHANNEL) : new Notification.Builder(this);
        return b.setContentTitle("DITDUT FLOATING AI PRO")
            .setContentText("Floating assistant sedang aktif")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setOngoing(true).build();
    }

    private int overlayType() {
        return Build.VERSION.SDK_INT >= 26 ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            : WindowManager.LayoutParams.TYPE_PHONE;
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.CENTER); t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private void showBubble() {
        TextView b = text("AI", 15, Color.WHITE);
        b.setBackground(round(Color.rgb(25, 105, 255), 100));
        b.setElevation(12);
        bubble = b;
        bubbleParams = new WindowManager.LayoutParams(58, 58, overlayType(),
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, PixelFormat.TRANSLUCENT);
        bubbleParams.gravity = Gravity.TOP | Gravity.START;
        bubbleParams.x = 24; bubbleParams.y = 180;
        b.setOnClickListener(v -> togglePanel());
        b.setOnTouchListener(new View.OnTouchListener() {
            float downX, downY; int startX, startY; long downAt;
            public boolean onTouch(View v, MotionEvent e) {
                if (e.getAction() == MotionEvent.ACTION_DOWN) {
                    downX=e.getRawX(); downY=e.getRawY();
                    startX=bubbleParams.x; startY=bubbleParams.y; downAt=System.currentTimeMillis();
                    return true;
                }
                if (e.getAction() == MotionEvent.ACTION_MOVE) {
                    bubbleParams.x=startX+(int)(e.getRawX()-downX);
                    bubbleParams.y=startY+(int)(e.getRawY()-downY);
                    wm.updateViewLayout(bubble,bubbleParams); return true;
                }
                if (e.getAction() == MotionEvent.ACTION_UP) {
                    if (Math.abs(e.getRawX()-downX)<10 && Math.abs(e.getRawY()-downY)<10) togglePanel();
                    return true;
                }
                return false;
            }
        });
        wm.addView(bubble, bubbleParams);
    }

    private android.graphics.drawable.GradientDrawable round(int color, int radius) {
        android.graphics.drawable.GradientDrawable d = new android.graphics.drawable.GradientDrawable();
        d.setColor(color); d.setCornerRadius(radius); d.setStroke(1, Color.rgb(75,145,255)); return d;
    }

    private void togglePanel() {
        if (panel != null) { removePanel(); return; }
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(22,18,22,18);
        box.setBackground(round(Color.rgb(13,16,25), 28));
        box.setElevation(18);

        TextView heading = text("DITDUT AI  •  PRO", 17, Color.WHITE);
        box.addView(heading, new LinearLayout.LayoutParams(-1, 48));

        TextView info = text("Asisten belajar mengambang", 12, Color.LTGRAY);
        box.addView(info, new LinearLayout.LayoutParams(-1, 34));

        EditText input = new EditText(this);
        input.setSingleLine(false);
        input.setHint("Tulis pertanyaan latihan...");
        input.setHintTextColor(Color.GRAY);
        input.setTextColor(Color.WHITE);
        input.setBackground(round(Color.rgb(28,33,47), 16));
        box.addView(input, new LinearLayout.LayoutParams(-1, 54));

        TextView answer = text("Jawaban tutor akan tampil di sini.", 12, Color.WHITE);
        answer.setPadding(8,12,8,12);
        box.addView(answer, new LinearLayout.LayoutParams(-1, 76));

        Button ask = new Button(this); ask.setText("Jelaskan");
        ask.setOnClickListener(v -> {
            String q = input.getText().toString().trim();
            if (q.isEmpty()) answer.setText("Masukkan pertanyaan latihan terlebih dahulu.");
            else answer.setText("Mode offline: pecah pertanyaan menjadi informasi yang diketahui, cari konsep yang sesuai, lalu periksa langkah penyelesaiannya. Untuk penjelasan AI online, hubungkan layanan AI yang memiliki API resmi.");
        });
        box.addView(ask, new LinearLayout.LayoutParams(-1, 48));

        Button close = new Button(this); close.setText("Tutup panel");
        close.setOnClickListener(v -> removePanel());
        box.addView(close, new LinearLayout.LayoutParams(-1, 44));

        panel = box;
        panelParams = new WindowManager.LayoutParams(
            Math.min(getResources().getDisplayMetrics().widthPixels - 32, 340),
            WindowManager.LayoutParams.WRAP_CONTENT, overlayType(),
            WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL, PixelFormat.TRANSLUCENT);
        panelParams.gravity = Gravity.CENTER;
        wm.addView(panel, panelParams);
    }

    private void removePanel() {
        if (panel != null) {
            try { wm.removeView(panel); } catch (Exception ignored) {}
            panel = null;
        }
    }

    @Override public int onStartCommand(Intent intent, int flags, int startId) { return START_STICKY; }

    @Override public void onDestroy() {
        removePanel();
        if (bubble != null) { try { wm.removeView(bubble); } catch (Exception ignored) {} bubble=null; }
        super.onDestroy();
    }

    @Override public IBinder onBind(Intent intent) { return null; }
}
