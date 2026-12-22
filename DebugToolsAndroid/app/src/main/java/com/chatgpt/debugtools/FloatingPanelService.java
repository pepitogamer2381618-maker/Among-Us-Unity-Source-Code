package com.chatgpt.debugtools;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;

public class FloatingPanelService extends Service {
    private WindowManager windowManager;
    private View panel;
    private TextView status;
    private final Handler handler = new Handler();
    private WindowManager.LayoutParams params;

    private final Runnable updater = new Runnable() {
        @Override public void run() {
            if (status != null) {
                float hz = 60f;
                if (windowManager != null && windowManager.getDefaultDisplay() != null) {
                    hz = windowManager.getDefaultDisplay().getRefreshRate();
                }
                status.setText(String.format(Locale.US,
                    "Pantalla: %.0f Hz\nFPS internos de juegos: no disponible", hz));
            }
            handler.postDelayed(this, 1000);
        }
    };

    @Override public void onCreate() {
        super.onCreate();
        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        params = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                : WindowManager.LayoutParams.TYPE_PHONE,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT);
        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 24;
        params.y = 120;

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(22, 16, 22, 16);
        box.setBackgroundColor(Color.rgb(28, 30, 38));

        TextView heading = new TextView(this);
        heading.setText("CHATGPT DEBUG  ×");
        heading.setTextColor(Color.WHITE);
        heading.setTextSize(14);
        heading.setOnClickListener(v -> stopSelf());
        box.addView(heading);

        status = new TextView(this);
        status.setTextColor(Color.WHITE);
        status.setTextSize(13);
        box.addView(status);

        box.setOnTouchListener(new View.OnTouchListener() {
            private int startX, startY;
            private float touchX, touchY;
            @Override public boolean onTouch(View v, MotionEvent e) {
                if (e.getAction() == MotionEvent.ACTION_DOWN) {
                    startX = params.x;
                    startY = params.y;
                    touchX = e.getRawX();
                    touchY = e.getRawY();
                    return true;
                }
                if (e.getAction() == MotionEvent.ACTION_MOVE) {
                    params.x = startX + (int)(e.getRawX() - touchX);
                    params.y = startY + (int)(e.getRawY() - touchY);
                    windowManager.updateViewLayout(panel, params);
                    return true;
                }
                return e.getAction() == MotionEvent.ACTION_UP;
            }
        });

        panel = box;
        windowManager.addView(panel, params);
        handler.post(updater);
    }

    @Override public void onDestroy() {
        handler.removeCallbacks(updater);
        if (panel != null && windowManager != null) windowManager.removeView(panel);
        panel = null;
        super.onDestroy();
    }

    @Override public IBinder onBind(Intent intent) { return null; }
}
