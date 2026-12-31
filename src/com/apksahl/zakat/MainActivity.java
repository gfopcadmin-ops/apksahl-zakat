package com.apksahl.zakat;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.apksahl.uikit.Ui;

/** حاسبة الزكاة — APKSahl. النقود والذهب والفضة والديون: النصاب (85 غرام ذهب / 595 غرام فضة) والزكاة 2.5%. */
public class MainActivity extends Activity {
    private Ui u;
    private final int c1 = 0xFF0E5E3A, c2 = 0xFF2E9E62;
    private EditText cash, debt, gold, silver, pg, ps;
    private TextView big, sub, hint, badge;
    private LinearLayout out, res;
    private final TextView[] vals = new TextView[5];

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        u = new Ui(this);
        u.statusBar(c1);
        LinearLayout root = u.col();
        root.setBackgroundColor(u.bg);
        root.addView(u.hero("أدوات APK سهل", "حاسبة الزكاة", "زكاة المال: النقود والذهب والفضة بعد خصم الديون. النصاب 85 غراماً من الذهب أو 595 غراماً من الفضة، والمقدار 2.5%.", c1, c2));

        LinearLayout body = u.body();
        LinearLayout card = u.card();
        card.addView(u.tv("أموالك الزكوية", 16, u.ink, true));

        card.addView(u.label("النقود السائلة في حسابك (ريال)"), u.match(12));
        cash = u.input("مثلاً 50000", true);
        card.addView(cash, u.match(4));

        LinearLayout r1 = u.row();
        r1.setLayoutDirection(LinearLayout.LAYOUT_DIRECTION_LTR);
        LinearLayout cA = u.col(); cA.setLayoutParams(u.weight(1f));
        cA.addView(u.label("الذهب (غرام)"));
        gold = u.input("0", true); cA.addView(gold, u.match(4));
        LinearLayout cB = u.col(); LinearLayout.LayoutParams lpB = u.weight(1f); lpB.setMarginStart(u.dp(10)); cB.setLayoutParams(lpB);
        cB.addView(u.label("الفضة (غرام)"));
        silver = u.input("0", true); cB.addView(silver, u.match(4));
        r1.addView(cA); r1.addView(cB);
        card.addView(r1, u.match(12));

        LinearLayout r2 = u.row();
        r2.setLayoutDirection(LinearLayout.LAYOUT_DIRECTION_LTR);
        LinearLayout cC = u.col(); cC.setLayoutParams(u.weight(1f));
        cC.addView(u.label("سعر غرام الذهب (ريال)"));
        pg = u.input("480", true); pg.setText("480"); cC.addView(pg, u.match(4));
        LinearLayout cD = u.col(); LinearLayout.LayoutParams lpD = u.weight(1f); lpD.setMarginStart(u.dp(10)); cD.setLayoutParams(lpD);
        cD.addView(u.label("سعر غرام الفضة (ريال)"));
        ps = u.input("5.2", true); ps.setText("5.2"); cD.addView(ps, u.match(4));
        r2.addView(cC); r2.addView(cD);
        card.addView(r2, u.match(10));

        card.addView(u.label("الديون المستحقة عليك (تُخصم من النقود)"), u.match(12));
        debt = u.input("0", true);
        card.addView(debt, u.match(4));

        hint = u.tv("أسعار الذهب والفضة تقديرية وقابلة للتعديل حسب سعر السوق يوم وجوب الزكاة.", 12.5f, u.muted, false);
        card.addView(hint, u.match(10));
        TextView btn = u.button("احسب الزكاة", c1, c2);
        card.addView(btn);
        body.addView(card);

        out = u.col();
        out.setBackground(u.rd(0xFF0B2B1F, 22));
        out.setPadding(u.dp(18), u.dp(18), u.dp(18), u.dp(18));
        out.setLayoutParams(u.match(14));
        out.setVisibility(View.GONE);
        badge = u.tv("الزكاة المستحقة", 13, 0xFF8FDCB4, true);
        out.addView(badge);
        big = u.tv("", 28, 0xFFFFFFFF, true);
        out.addView(big, u.match(4));
        sub = u.tv("", 13.5f, 0xFFF6D58E, true);
        out.addView(sub, u.match(6));
        body.addView(out);

        res = u.card();
        res.addView(u.tv("التفصيل", 16, u.ink, true));
        res.addView(u.divider());
        String[] keys = {"إجمالي المال الزكوي", "قيمة الذهب", "قيمة الفضة", "النصاب (85 غ ذهب / 595 غ فضة)", "الزكاة 2.5%"};
        for (int i = 0; i < keys.length; i++) {
            LinearLayout r = u.row();
            r.setPadding(0, u.dp(6), 0, u.dp(6));
            r.addView(u.tv(keys[i], 13.5f, u.muted, false), u.weight(1f));
            vals[i] = u.tv("—", 14, u.ink, true);
            r.addView(vals[i]);
            res.addView(r);
        }
        res.setVisibility(View.GONE);
        body.addView(res);

        btn.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { calc(); } });
        root.addView(body);
        setContentView(u.scroll(root));
    }

    private double n(EditText e, double def) {
        String s = e.getText().toString().trim();
        if (s.isEmpty()) return def;
        double v = Ui.parse(s);
        return Double.isNaN(v) ? Double.NaN : v;
    }

    private void calc() {
        double ca = n(cash, 0), db = n(debt, 0), g = n(gold, 0), s = n(silver, 0), gp = n(pg, 480), sp = n(ps, 5.2);
        if (Double.isNaN(ca) || Double.isNaN(db) || Double.isNaN(g) || Double.isNaN(s) || Double.isNaN(gp) || Double.isNaN(sp)) { hint.setText("تأكد من إدخال أرقام صحيحة في كل الحقول."); hint.setTextColor(u.bad); out.setVisibility(View.GONE); res.setVisibility(View.GONE); return; }
        if (ca < 0 || db < 0 || g < 0 || s < 0 || gp <= 0 || sp <= 0) { hint.setText("القيم لا يمكن أن تكون سالبة والأسعار يجب أن تكون أكبر من صفر."); hint.setTextColor(u.bad); return; }
        hint.setTextColor(u.muted);
        double netCash = Math.max(0, ca - db);
        double gv = g * gp, sv = s * sp;
        double total = netCash + gv + sv;
        double nisabGold = 85 * gp, nisabSilver = 595 * sp;
        double nisab = Math.min(nisabGold, nisabSilver);
        vals[0].setText(Ui.num(total, 2) + " ر.س");
        vals[1].setText(Ui.num(gv, 2) + " ر.س");
        vals[2].setText(Ui.num(sv, 2) + " ر.س");
        vals[3].setText(Ui.num(nisab, 2) + " ر.س" + (nisab == nisabSilver ? " (بالفضة)" : " (بالذهب)"));
        if (total >= nisab) {
            double z = total * 0.025;
            badge.setText("الزكاة المستحقة (2.5%)");
            big.setText(Ui.num(z, 2) + " ر.س");
            sub.setText("بلغ مالك النصاب — عليه زكاة عند تمام الحول (سنة قمرية).");
            vals[4].setText(Ui.num(z, 2) + " ر.س");
        } else {
            double need = nisab - total;
            badge.setText("لم يبلغ النصاب بعد");
            big.setText("لا زكاة");
            sub.setText("ينقصك " + Ui.num(need, 2) + " ر.س لتصل إلى النصاب.");
            vals[4].setText("0");
        }
        out.setVisibility(View.VISIBLE); res.setVisibility(View.VISIBLE);
    }
}
