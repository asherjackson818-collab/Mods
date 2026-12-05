package com.mods.eventcompanion;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.widget.*;
import android.content.res.ColorStateList;

public class MainActivity extends Activity {
    private LinearLayout content;
    private EditText itemId;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(18,17,28));
        getWindow().setNavigationBarColor(Color.rgb(18,17,28));
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24,20,24,20);
        root.setBackgroundColor(Color.rgb(18,17,28));
        TextView title = new TextView(this);
        title.setText("EVENT COMPANION");
        title.setTextColor(Color.WHITE);
        title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);
        TextView sub = new TextView(this);
        sub.setText("Animal Company • Private event dashboard");
        sub.setTextColor(Color.LTGRAY);
        root.addView(sub);
        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(0,12,0,12);
        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(-1,0,1));
        setContentView(root);

        section("EVENT SETUP");
        input("Event name", "Private event");
        input("Participants", "Enter player names");
        input("Teams", "Enter team names / assignments");
        input("Rules", "Enter event rules");
        EditText announcement = input("Announcement", "Write an announcement");
        button("Save announcement", () -> toast("Announcement saved in this app."));
        section("EVENT TIMER");
        TextView timer = label("Timer ready");
        button("Start / reset timer", () -> timer.setText("Timer started at " + System.currentTimeMillis()));
        section("ITEM REQUEST");
        itemId = input("Item ID", "item_backpack");
        button("Queue spawn request", () -> {
            String id = itemId.getText().toString().trim();
            if (id.isEmpty()) { toast("Enter an item ID."); return; }
            label("Queued locally: " + id);
            toast("Request queued locally: " + id);
        });
        TextView note = label("Requests are stored only in this companion. Actual in-game spawning requires an authorized game integration; this app does not modify Animal Company.");
        note.setTextSize(12);
        note.setTextColor(Color.LTGRAY);
    }
    private void section(String s) {
        TextView v = label(s);
        v.setTextColor(0xFF918AFF);
        v.setTextSize(17);
        v.setTypeface(null,Typeface.BOLD);
        v.setPadding(0,18,0,8);
    }
    private TextView label(String s) {
        TextView v = new TextView(this);
        v.setText(s); v.setTextColor(Color.WHITE); v.setTextSize(15);
        v.setPadding(4,8,4,8); content.addView(v); return v;
    }
    private EditText input(String hint, String value) {
        EditText e = new EditText(this);
        e.setHint(hint); e.setText(value); e.setTextColor(Color.WHITE);
        e.setHintTextColor(Color.LTGRAY); e.setBackgroundColor(0xFF2A283B);
        content.addView(e, new LinearLayout.LayoutParams(-1,-2)); return e;
    }
    private void button(String text, Runnable action) {
        Button b = new Button(this); b.setText(text); b.setAllCaps(false);
        b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(ColorStateList.valueOf(0xFF5B58E0));
        b.setOnClickListener(v -> action.run());
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2);
        p.bottomMargin = 8; content.addView(b,p);
    }
    private void toast(String s) { Toast.makeText(this,s,Toast.LENGTH_SHORT).show(); }
}
