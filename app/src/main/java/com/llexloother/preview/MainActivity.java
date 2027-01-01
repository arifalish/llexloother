package com.llexloother.preview;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private int tapCount = 0;

    private int dp(int value) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                value,
                getResources().getDisplayMetrics()
        );
    }

    private GradientDrawable roundedBox(int fillColor, int radiusDp, int strokeColor, int strokeDp) {
        GradientDrawable gd = new GradientDrawable();
        gd.setColor(fillColor);
        gd.setCornerRadius(dp(radiusDp));
        if (strokeDp > 0) {
            gd.setStroke(dp(strokeDp), strokeColor);
        }
        return gd;
    }

    private LinearLayout infoRow(String label, String value) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(0, dp(10), 0, dp(10));

        TextView k = new TextView(this);
        k.setText(label);
        k.setTextColor(Color.parseColor("#94A3B8"));
        k.setTextSize(14);
        LinearLayout.LayoutParams kp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        k.setLayoutParams(kp);

        TextView v = new TextView(this);
        v.setText(value);
        v.setTextColor(Color.parseColor("#F8FAFC"));
        v.setTextSize(14);
        v.setTypeface(null, Typeface.BOLD);

        row.addView(k);
        row.addView(v);
        return row;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.parseColor("#0B1020"));
        scroll.setFillViewport(true);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(dp(24), dp(56), dp(24), dp(36));

        TextView badge = new TextView(this);
        badge.setText("GITHUB ACTIONS APK BUILD");
        badge.setTextColor(Color.parseColor("#38BDF8"));
        badge.setTextSize(11);
        badge.setTypeface(null, Typeface.BOLD);
        badge.setPadding(dp(14), dp(6), dp(14), dp(6));
        badge.setBackground(roundedBox(Color.parseColor("#13203A"), 20, Color.parseColor("#1E3A5F"), 1));
        root.addView(badge);

        TextView title = new TextView(this);
        title.setText("Llexloother Preview");
        title.setTextColor(Color.parseColor("#FFFFFF"));
        title.setTextSize(28);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, dp(22), 0, dp(10));
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Ye native Android APK automatically GitHub Actions workflow se build hua hai — zero manual local Android Studio build.");
        subtitle.setTextColor(Color.parseColor("#CBD5E1"));
        subtitle.setTextSize(15);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setLineSpacing(dp(4), 1f);
        subtitle.setPadding(dp(8), 0, dp(8), dp(28));
        root.addView(subtitle);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(20), dp(14), dp(20), dp(14));
        card.setBackground(roundedBox(Color.parseColor("#111827"), 18, Color.parseColor("#243047"), 1));
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cardParams.setMargins(0, 0, 0, dp(24));
        card.setLayoutParams(cardParams);

        card.addView(infoRow("Repository", "arifalish/llexloother"));
        card.addView(infoRow("Version", "1.0.0 (Debug)"));
        card.addView(infoRow("Build Engine", "Gradle 8.7 + SDK 34"));
        card.addView(infoRow("Min Android", "7.0 (API 24)"));
        root.addView(card);

        Button btn = new Button(this);
        btn.setText("Test Native Tap (0)");
        btn.setAllCaps(false);
        btn.setTextColor(Color.parseColor("#0B1020"));
        btn.setTextSize(16);
        btn.setTypeface(null, Typeface.BOLD);
        btn.setPadding(dp(24), dp(14), dp(24), dp(14));
        btn.setBackground(roundedBox(Color.parseColor("#38BDF8"), 14, 0, 0));
        LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        btn.setLayoutParams(btnParams);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tapCount++;
                btn.setText("Test Native Tap (" + tapCount + ")");
                Toast.makeText(MainActivity.this,
                        "Verified! Tap #" + tapCount + " native Android par chal raha hai.",
                        Toast.LENGTH_SHORT).show();
            }
        });
        root.addView(btn);

        TextView footer = new TextView(this);
        footer.setText("Package: com.llexloother.preview");
        footer.setTextColor(Color.parseColor("#64748B"));
        footer.setTextSize(12);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(24), 0, 0);
        root.addView(footer);

        scroll.addView(root);
        setContentView(scroll);
    }
}
