package com.sajjaj35.slateai;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final int INK = Color.rgb(31, 41, 55);
    private static final int MUTED = Color.rgb(107, 114, 128);
    private static final int PURPLE = Color.rgb(105, 78, 220);
    private static final int CANVAS = Color.rgb(247, 247, 251);

    private LinearLayout messages;
    private ScrollView scrollView;
    private LinearLayout welcome;
    private EditText composer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().setNavigationBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(
                android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
                        | android.view.View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);

        LinearLayout screen = new LinearLayout(this);
        screen.setOrientation(LinearLayout.VERTICAL);
        screen.setBackgroundColor(CANVAS);
        setContentView(screen);

        screen.addView(createHeader(), new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(68)));

        scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(dp(18), dp(20), dp(18), dp(18));
        messages = new LinearLayout(this);
        messages.setOrientation(LinearLayout.VERTICAL);
        scrollView.addView(messages);
        screen.addView(scrollView, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1));

        welcome = createWelcome();
        messages.addView(welcome);

        screen.addView(createComposer(), new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
    }

    private LinearLayout createHeader() {
        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(dp(18), 0, dp(16), 0);
        header.setBackgroundColor(Color.WHITE);

        TextView mark = new TextView(this);
        mark.setText("✦");
        mark.setTextColor(Color.WHITE);
        mark.setTextSize(21);
        mark.setGravity(Gravity.CENTER);
        mark.setBackground(background(PURPLE, 16));
        header.addView(mark, new LinearLayout.LayoutParams(dp(42), dp(42)));

        LinearLayout titleBlock = new LinearLayout(this);
        titleBlock.setOrientation(LinearLayout.VERTICAL);
        titleBlock.setPadding(dp(11), 0, 0, 0);
        TextView title = label("Slate AI", 17, INK, true);
        TextView status = label("আপনার সহায়ক · ডেমো মোড", 12, MUTED, false);
        titleBlock.addView(title);
        titleBlock.addView(status);
        header.addView(titleBlock, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1));

        TextView clear = label("নতুন চ্যাট", 13, PURPLE, true);
        clear.setPadding(dp(8), dp(10), 0, dp(10));
        clear.setOnClickListener(view -> resetChat());
        header.addView(clear);
        return header;
    }

    private LinearLayout createWelcome() {
        LinearLayout section = new LinearLayout(this);
        section.setOrientation(LinearLayout.VERTICAL);
        section.setPadding(0, dp(18), 0, dp(12));

        TextView title = label("হ্যালো! আমি Slate AI", 25, INK, true);
        section.addView(title);

        TextView subtitle = label(
                "আপনার ভাবনা, লেখা আর দৈনন্দিন কাজের জন্য পাশে আছি। কী নিয়ে শুরু করব?",
                15, MUTED, false);
        subtitle.setLineSpacing(dp(4), 1f);
        LinearLayout.LayoutParams subtitleParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        subtitleParams.topMargin = dp(8);
        section.addView(subtitle, subtitleParams);

        TextView note = label("ডেমো সংস্করণ · উত্তরগুলো নমুনা, প্রকৃত AI নয়", 12, MUTED, false);
        LinearLayout.LayoutParams noteParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        noteParams.topMargin = dp(12);
        section.addView(note, noteParams);

        String[] suggestions = {"একটি কবিতা লেখো", "পড়ার পরিকল্পনা", "তুমি কী করতে পারো?"};
        for (String suggestion : suggestions) {
            TextView chip = label(suggestion + "  ›", 14, PURPLE, true);
            chip.setPadding(dp(14), dp(11), dp(14), dp(11));
            chip.setBackground(background(Color.WHITE, 14));
            LinearLayout.LayoutParams chipParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            chipParams.topMargin = dp(10);
            section.addView(chip, chipParams);
            chip.setOnClickListener(view -> sendMessage(suggestion));
        }
        return section;
    }

    private LinearLayout createComposer() {
        LinearLayout container = new LinearLayout(this);
        container.setGravity(Gravity.CENTER_VERTICAL);
        container.setPadding(dp(14), dp(12), dp(14), dp(14));
        container.setBackgroundColor(Color.WHITE);

        composer = new EditText(this);
        composer.setSingleLine(true);
        composer.setTextSize(15);
        composer.setTextColor(INK);
        composer.setHintTextColor(MUTED);
        composer.setHint("এখানে লিখুন...");
        composer.setPadding(dp(16), 0, dp(12), 0);
        composer.setBackground(background(CANVAS, 24));
        composer.setImeOptions(EditorInfo.IME_ACTION_SEND);
        composer.setOnEditorActionListener((view, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEND) {
                sendMessage(composer.getText().toString());
                return true;
            }
            return false;
        });
        container.addView(composer, new LinearLayout.LayoutParams(0, dp(50), 1));

        Button send = new Button(this);
        send.setText("পাঠান");
        send.setTextColor(Color.WHITE);
        send.setTextSize(13);
        send.setAllCaps(false);
        send.setBackground(background(PURPLE, 18));
        LinearLayout.LayoutParams sendParams = new LinearLayout.LayoutParams(dp(76), dp(48));
        sendParams.leftMargin = dp(9);
        container.addView(send, sendParams);
        send.setOnClickListener(view -> sendMessage(composer.getText().toString()));
        return container;
    }

    private void sendMessage(String text) {
        String question = text.trim();
        if (question.isEmpty()) return;

        if (welcome.getParent() == messages) messages.removeView(welcome);
        composer.setText("");
        addBubble(question, true);
        addBubble(makeDemoReply(question), false);
    }

    private String makeDemoReply(String question) {
        String text = question.toLowerCase();
        if (text.contains("কবিতা") || text.contains("poem")) {
            return "ভোরের আলো জানায়, শুরু হোক নতুন দিন,\n"
                    + "ছোট্ট স্বপ্ন পাখা মেলে, ছুঁয়ে যাক রঙিন।\n"
                    + "এক পা করে এগিয়ে চলো, পথ হবে সহজ,\n"
                    + "তোমার ভেতরেই লুকিয়ে আছে সাহস অগণন।";
        }
        if (text.contains("পড়া") || text.contains("পরিকল্পনা")
                || text.contains("study") || text.contains("plan")) {
            return "একটি সহজ পড়ার পরিকল্পনা:\n\n"
                    + "১. লক্ষ্য ঠিক করুন — আজ কোন বিষয়টি শেষ করবেন।\n"
                    + "২. ২৫ মিনিট মনোযোগ দিয়ে পড়ুন।\n"
                    + "৩. ৫ মিনিট বিরতি নিন, তারপর গুরুত্বপূর্ণ বিষয়গুলো ঝালিয়ে নিন।\n\n"
                    + "আপনার বিষয় ও সময় জানালে পরিকল্পনাটি সাজিয়ে দিতে পারি।";
        }
        if (text.contains("কী করতে") || text.contains("কি করতে")
                || text.contains("তুমি কে") || text.contains("what can you")) {
            return "এই ডেমোতে আমি ছোট কবিতা লিখতে, পড়ার পরিকল্পনা সাজাতে "
                    + "এবং সাধারণ প্রশ্নের নমুনা উত্তর দিতে পারি। মনে রাখবেন, "
                    + "এটি এখনো কোনো AI মডেলের সঙ্গে যুক্ত নয়।";
        }
        if (text.contains("হ্যালো") || text.contains("হাই")
                || text.contains("hello") || text.contains("hi")) {
            return "হ্যালো! 😊 কী নিয়ে সাহায্য চান? কবিতা, পড়ার পরিকল্পনা "
                    + "বা কোনো সাধারণ প্রশ্ন দিয়ে শুরু করতে পারেন।";
        }
        return "আপনার প্রশ্নটি পেয়েছি: “" + question + "”\n\n"
                + "এটি Slate AI-এর অফলাইন ডেমো। এখানে উত্তরগুলো সীমিত নমুনা "
                + "নিয়ম থেকে আসে—এখনো প্রকৃত AI দিয়ে তৈরি নয়।";
    }

    private void addBubble(String text, boolean isUser) {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(isUser ? Gravity.END : Gravity.START);
        LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        rowParams.bottomMargin = dp(12);
        messages.addView(row, rowParams);

        TextView bubble = label(text, 15, isUser ? Color.WHITE : INK, false);
        bubble.setLineSpacing(dp(3), 1f);
        bubble.setPadding(dp(15), dp(12), dp(15), dp(12));
        bubble.setBackground(background(isUser ? PURPLE : Color.WHITE, 18));
        row.addView(bubble, new LinearLayout.LayoutParams(
                Math.min(getResources().getDisplayMetrics().widthPixels - dp(80), dp(310)),
                LinearLayout.LayoutParams.WRAP_CONTENT));
        scrollView.post(() -> scrollView.fullScroll(ScrollView.FOCUS_DOWN));
    }

    private void resetChat() {
        messages.removeAllViews();
        messages.addView(welcome);
        scrollView.post(() -> scrollView.scrollTo(0, 0));
    }

    private TextView label(String text, int size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(size);
        view.setTextColor(color);
        if (bold) view.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return view;
    }

    private GradientDrawable background(int color, int radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radius));
        return drawable;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
