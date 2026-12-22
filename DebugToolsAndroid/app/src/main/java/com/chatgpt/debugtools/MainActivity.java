package com.chatgpt.debugtools;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final int OVERLAY_REQUEST = 42;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 48, 32, 32);

        TextView title = new TextView(this);
        title.setText("ChatGPT Debug Tools");
        title.setTextSize(24);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("Panel flotante independiente. Muestra la frecuencia de pantalla (Hz), no los FPS internos de otros juegos.");
        info.setTextSize(16);
        layout.addView(info);

        Button start = new Button(this);
        start.setText("Activar menú flotante");
        layout.addView(start);
        start.setOnClickListener(v -> enableOverlay());

        Button stop = new Button(this);
        stop.setText("Cerrar menú flotante");
        layout.addView(stop);
        stop.setOnClickListener(v -> stopService(new Intent(this, FloatingPanelService.class)));

        setContentView(layout);
    }

    private void enableOverlay() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(this)) {
            Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName()));
            startActivityForResult(intent, OVERLAY_REQUEST);
        } else {
            startService(new Intent(this, FloatingPanelService.class));
        }
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == OVERLAY_REQUEST &&
                (Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(this))) {
            startService(new Intent(this, FloatingPanelService.class));
        }
    }
}
