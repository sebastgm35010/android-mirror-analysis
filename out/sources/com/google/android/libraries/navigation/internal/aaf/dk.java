package com.google.android.libraries.navigation.internal.aaf;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ArrayAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.text.MessageFormat;

/* JADX INFO: loaded from: classes4.dex */
final class dk extends ArrayAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dm f6507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final be f6508b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public dk(dm dmVar, be beVar, com.google.android.libraries.navigation.internal.aak.ac acVar) {
        super(beVar.f6308a, -1);
        this.f6507a = dmVar;
        this.f6508b = beVar;
        if (acVar.d()) {
            add(new dl(null));
        }
        com.google.android.libraries.navigation.internal.yc.er erVarB = acVar.b();
        int size = erVarB.size();
        for (int i7 = 0; i7 < size; i7++) {
            add(new dl((com.google.android.libraries.navigation.internal.aak.ad) erVarB.get(i7)));
        }
    }

    private final int a(int i7) {
        return Math.round(TypedValue.applyDimension(1, i7, this.f6508b.f6308a.getResources().getDisplayMetrics()));
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        if (view == null) {
            relativeLayout = new RelativeLayout(this.f6508b.f6308a);
            relativeLayout.setLayoutParams(new AbsListView.LayoutParams(-1, a(44)));
        }
        TextView textView = (TextView) relativeLayout.getTag();
        if (textView == null) {
            TextView textView2 = new TextView(this.f6508b.i());
            textView2.setPadding(0, 0, 0, 0);
            textView2.setClickable(false);
            textView2.setTextSize(0, this.f6508b.c() * 18.0f);
            textView2.setTextColor(this.f6508b.d(com.google.android.gms.maps.aj.f3330d));
            textView2.setGravity(17);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, a(36));
            layoutParams.addRule(10);
            relativeLayout.addView(textView2, layoutParams);
            relativeLayout.setTag(textView2);
            textView = textView2;
        }
        String strValueOf = String.valueOf(getItem(i7));
        textView.setText(strValueOf);
        textView.setContentDescription(MessageFormat.format(this.f6508b.n(com.google.android.gms.maps.am.f3369e), strValueOf));
        if (i7 == this.f6507a.f6510a) {
            textView.setTextColor(this.f6508b.d(com.google.android.gms.maps.aj.f3329c));
            relativeLayout.setBackgroundDrawable(this.f6508b.l(com.google.android.gms.maps.al.f3357p));
            relativeLayout.destroyDrawingCache();
        } else {
            textView.setTextColor(this.f6508b.d(com.google.android.gms.maps.aj.f3330d));
            if (relativeLayout.getBackground() != null) {
                relativeLayout.setBackgroundDrawable(null);
                relativeLayout.destroyDrawingCache();
            }
        }
        return relativeLayout;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
