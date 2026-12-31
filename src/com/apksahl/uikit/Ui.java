package com.apksahl.uikit;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * APK سهل (APKSahl) واجهة مشتركة — com.apksahl.uikit.Ui.
 * ثيم "الواحة": خلفية رملية فاتحة #F7F3EA، بطاقات بيضاء، ترويسة أخضر زمردي متدرج،
 * أقراص اختيار، لوحات نتائج داكنة. كل التطبيقات عربية RTL افتراضياً، بلا إنترنت ولا صلاحيات.
 */
public class Ui {
    public final Activity a;
    public final int bg = 0xFFF7F3EA;
    public final int card = 0xFFFFFFFF;
    public final int ink = 0xFF17251F;
    public final int muted = 0xFF6B7F76;
    public final int line = 0xFFDCE7E0;
    public final int field = 0xFFEEF5F0;
    public final int green = 0xFF0B6E4F;
    public final int green2 = 0xFF17A673;
    public final int gold = 0xFFC98B1E;
    public final int dark = 0xFF0E2A22;
    public final int bad = 0xFFC0392B;

    public Ui(Activity a) {
        this.a = a;
        try { a.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL); } catch (Throwable ignored) {}
    }

    public int dp(float v) { return Math.round(v * a.getResources().getDisplayMetrics().density); }

    public static Typeface heavy() { return Typeface.create("sans-serif-black", Typeface.NORMAL); }
    public static Typeface medium() { return Typeface.create("sans-serif-medium", Typeface.NORMAL); }

    public GradientDrawable rd(int fill, float radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(fill);
        g.setCornerRadius(dp(radiusDp));
        return g;
    }

    public GradientDrawable rdStroke(int fill, float radiusDp, int stroke, float sw) {
        GradientDrawable g = rd(fill, radiusDp);
        g.setStroke(dp(sw), stroke);
        return g;
    }

    public GradientDrawable grad(int c1, int c2, float radiusDp) {
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{c1, c2});
        g.setShape(GradientDrawable.RECTANGLE);
        g.setCornerRadius(dp(radiusDp));
        return g;
    }

    /** تدرّج مع زوايا سفلية مستديرة فقط (ترويسة). */
    public GradientDrawable gradBottom(int c1, int c2, float radiusDp) {
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{c1, c2});
        float r = dp(radiusDp);
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(c1);
        g.setCornerRadii(new float[]{0, 0, 0, 0, r, r, r, r});
        return g;
    }

    public LinearLayout col() {
        LinearLayout l = new LinearLayout(a);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        return l;
    }

    public LinearLayout row() {
        LinearLayout l = new LinearLayout(a);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        l.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        return l;
    }

    public LinearLayout.LayoutParams match(int top) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(top);
        return lp;
    }

    public LinearLayout.LayoutParams wrap(int top) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(top);
        return lp;
    }

    public LinearLayout.LayoutParams weight(float w) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, w);
        return lp;
    }

    public TextView tv(String s, float sp, int color, boolean bold) {
        TextView t = new TextView(a);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(sp);
        t.setTypeface(bold ? heavy() : Typeface.DEFAULT);
        t.setLineSpacing(dp(2), 1.05f);
        return t;
    }

    /** ترويسة متدرجة: عنوان صغير + عنوان + وصف. */
    public LinearLayout hero(String kicker, String title, String sub, int c1, int c2) {
        LinearLayout h = col();
        h.setBackground(gradBottom(c1, c2, 30));
        h.setPadding(dp(22), dp(28), dp(22), dp(26));
        if (kicker != null && kicker.length() > 0) {
            TextView k = tv(kicker, 12, 0xE6FFFFFF, true);
            h.addView(k);
        }
        TextView tt = tv(title, 26, Color.WHITE, true);
        h.addView(tt, match(kicker != null && kicker.length() > 0 ? 6 : 0));
        if (sub != null && sub.length() > 0) {
            TextView ss = tv(sub, 13.5f, 0xD9FFFFFF, false);
            h.addView(ss, match(6));
        }
        return h;
    }

    public LinearLayout card() {
        LinearLayout c = col();
        c.setBackground(rd(card, 22));
        c.setPadding(dp(16), dp(16), dp(16), dp(16));
        c.setElevation(dp(1.5f));
        c.setLayoutParams(match(14));
        return c;
    }

    public LinearLayout panel(int fill, float radius, float pad) {
        LinearLayout c = col();
        c.setBackground(rd(fill, radius));
        c.setPadding(dp(pad), dp(pad), dp(pad), dp(pad));
        return c;
    }

    public EditText input(String hint, boolean numeric) {
        EditText e = new EditText(a);
        e.setHint(hint);
        e.setTextColor(ink);
        e.setHintTextColor(0xFF9AAEA4);
        e.setTextSize(16);
        e.setSingleLine(true);
        e.setBackground(rdStroke(field, 14, line, 1.2f));
        e.setPadding(dp(14), dp(12), dp(14), dp(12));
        e.setInputType(numeric ? InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL : InputType.TYPE_CLASS_TEXT);
        e.setLayoutParams(match(0));
        e.setTextDirection(View.TEXT_DIRECTION_LTR);
        if (numeric) e.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
        return e;
    }

    public TextView button(String s, int c1, int c2) {
        TextView b = tv(s, 16.5f, Color.WHITE, true);
        b.setGravity(Gravity.CENTER);
        b.setBackground(grad(c1, c2, 16));
        b.setPadding(dp(10), dp(15), dp(10), dp(15));
        b.setElevation(dp(2));
        b.setLayoutParams(match(14));
        b.setClickable(true);
        return b;
    }

    public TextView chip(String s, boolean on, int accent) {
        TextView t = tv(s, 13.5f, on ? Color.WHITE : ink, on);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(14), dp(9), dp(14), dp(9));
        t.setBackground(on ? rd(accent, 20) : rdStroke(card, 20, line, 1.2f));
        return t;
    }

    /** صف نتيجة: التسمية + القيمة (القيمة تلتصق بنهاية السطر تلقائياً في RTL). */
    public LinearLayout kv(String k, String v, int vColor, boolean vBold) {
        LinearLayout r = row();
        r.setPadding(0, dp(5), 0, dp(5));
        TextView a1 = tv(k, 14, muted, false);
        r.addView(a1, weight(1f));
        TextView a2 = tv(v, 14.5f, vColor, vBold);
        a2.setGravity(Gravity.END);
        r.addView(a2);
        return r;
    }

    public View divider() {
        View v = new View(a);
        v.setBackgroundColor(line);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(1));
        lp.topMargin = dp(10);
        lp.bottomMargin = dp(4);
        v.setLayoutParams(lp);
        return v;
    }

    public ScrollView scroll(LinearLayout content) {
        ScrollView s = new ScrollView(a);
        s.setBackgroundColor(bg);
        s.setFillViewport(true);
        s.addView(content, new ScrollView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return s;
    }

    public void statusBar(int color) {
        try { a.getWindow().setStatusBarColor(color); } catch (Throwable ignored) {}
        try { a.getWindow().setNavigationBarColor(bg); } catch (Throwable ignored) {}
    }

    public LinearLayout body() {
        LinearLayout b = col();
        b.setPadding(dp(16), dp(4), dp(16), dp(30));
        return b;
    }

    public void toast(String s) {
        android.widget.Toast.makeText(a, s, android.widget.Toast.LENGTH_SHORT).show();
    }

    /** تنسيق رقم بأرقام غربية وفواصل آلاف: 1234.5 → "1,234.50". */
    public static String num(double v, int dec) {
        return String.format(java.util.Locale.US, "%," + "." + dec + "f", v);
    }

    /** 1234 → "1,234" (بدون كسور). */
    public static String ints(long v) {
        return String.format(java.util.Locale.US, "%,d", v);
    }

    /** يقبل الأرقام العربية-الهندية ٠١٢٣ وأرقاماً غربية، والفاصلة أو النقطة أو ٫ كفاصلة عشرية. */
    public static double parse(String s) {
        if (s == null) return Double.NaN;
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 0x0660 && c <= 0x0669) c = (char) ('0' + (c - 0x0660));
            else if (c >= 0x06F0 && c <= 0x06F9) c = (char) ('0' + (c - 0x06F0));
            if (c == 0x066B || c == 0x066C) c = ',';
            if (c >= '0' && c <= '9') b.append(c);
            else if (c == '.' || c == ',') b.append(c);
        }
        String t = b.toString().trim();
        if (t.length() == 0) return Double.NaN;
        int lc = t.lastIndexOf(','), ld = t.lastIndexOf('.');
        if (lc >= 0 && ld >= 0) {
            if (lc > ld) t = t.replace(".", "").replace(',', '.');
            else t = t.replace(",", "");
        } else if (lc >= 0) {
            // "1,234" آلاف أم "12,5" كسور؟
            String after = t.substring(lc + 1);
            if (after.length() == 3 && t.indexOf(',') == t.length() - 4) t = t.replace(",", "");
            else t = t.replace(',', '.');
        } else if (ld >= 0) {
            String after = t.substring(ld + 1);
            if (after.length() == 3 && t.indexOf('.') == t.length() - 4) t = t.replace(".", "");
        }
        try { return Double.parseDouble(t); } catch (Exception e) { return Double.NaN; }
    }

    /** تسمية صغيرة فوق الحقل. */
    public TextView label(String s) {
        return tv(s, 13, muted, false);
    }
}
