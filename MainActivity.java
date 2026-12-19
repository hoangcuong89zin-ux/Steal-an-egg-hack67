package com.example.stealanegg;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int BG = Color.rgb(13, 10, 24);
    private final int PURPLE = Color.rgb(180, 110, 255);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(26, 40, 26, 24);
        root.setBackgroundColor(BG);
        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText("STEAL AN EGG VIP");
        title.setTextColor(PURPLE);
        title.setTextSize(27);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("ANDROID EDITION  •  POCO F1");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(12);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 26);
        root.addView(subtitle);

        addButton(root, "OPEN ROBLOX", v -> openRoblox());
        addButton(root, "FLY  •  DEMO", v -> demo("Fly is a visual demo only."));
        addButton(root, "EGG ESP  •  DEMO", v -> demo("Egg ESP is a visual demo only."));
        addButton(root, "BEST EGG FINDER  •  DEMO", v -> demo("Egg Finder is a visual demo only."));
        addButton(root, "AUTO FARM  •  DEMO", v -> demo("Auto Farm is a visual demo only."));

        TextView note = new TextView(this);
        note.setText("Companion menu only. It does not modify Roblox, automate gameplay, bypass anti-cheat, or access game servers.");
        note.setTextColor(Color.LTGRAY);
        note.setTextSize(12);
        note.setGravity(Gravity.CENTER);
        note.setPadding(8, 24, 8, 8);
        root.addView(note);
        setContentView(scroll);
    }

    private void addButton(LinearLayout root, String label, View.OnClickListener click) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(Color.WHITE);
        b.setAllCaps(false);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(83, 42, 145)));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, 58);
        p.setMargins(0, 8, 0, 8);
        root.addView(b, p);
        b.setOnClickListener(click);
    }

    private void demo(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void openRoblox() {
        Intent launch = getPackageManager().getLaunchIntentForPackage("com.roblox.client");
        if (launch != null) startActivity(launch);
        else Toast.makeText(this, "Roblox was not found. Open the installed Roblox app manually.", Toast.LENGTH_LONG).show();
    }
}
