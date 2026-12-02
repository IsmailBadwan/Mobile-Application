package com.example.final_project;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.Gravity;
import android.widget.TextView;

public class AppPrefs {

    // get the saved language ("en" or "ar")
    public static String getLanguage(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE);
        return prefs.getString("language", "en");
    }

    // get the saved text size ("small", "medium" or "large")
    public static String getTextSize(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE);
        return prefs.getString("text_size", "medium");
    }

    // returns the english or the arabic text depending on the language
    public static String pick(Context context, String en, String ar) {
        if (getLanguage(context).equals("ar")) {
            return ar;
        }
        return en;
    }

    // changes the normal (medium) size depending on the saved text size
    public static float size(Context context, float mediumSize) {
        String textSize = getTextSize(context);
        if (textSize.equals("small")) {
            return mediumSize * 0.85f;
        } else if (textSize.equals("large")) {
            return mediumSize * 1.25f;
        }
        return mediumSize;
    }

    public static void setText(Activity activity, int viewId, String en, String ar, float mediumSize) {
        TextView view = activity.findViewById(viewId);
        view.setText(pick(activity, en, ar));
        view.setTextSize(size(activity, mediumSize));
    }

    // same as setText but also aligns the text
    public static void setAlignedText(Activity activity, int viewId, String en, String ar, float mediumSize) {
        setText(activity, viewId, en, ar, mediumSize);
        align(activity, (TextView) activity.findViewById(viewId));
    }

    public static void setHint(Activity activity, int viewId, String en, String ar, float mediumSize) {
        TextView view = activity.findViewById(viewId);
        view.setHint(pick(activity, en, ar));
        view.setTextSize(size(activity, mediumSize));
        align(activity, view);
    }

    // right for arabic, left for english (keeps the vertical gravity as it is)
    public static void align(Context context, TextView view) {
        int vertical = view.getGravity() & Gravity.VERTICAL_GRAVITY_MASK;
        if (getLanguage(context).equals("ar")) {
            view.setGravity(Gravity.RIGHT | vertical);
        } else {
            view.setGravity(Gravity.LEFT | vertical);
        }
    }
}
