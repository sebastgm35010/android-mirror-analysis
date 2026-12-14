package com.google.android.libraries.navigation.internal.aaf;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class ig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RelativeLayout f6980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f6981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final be f6983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f6984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f6985f;

    public ig(be beVar, String str, boolean z6, boolean z7) {
        RelativeLayout relativeLayout = new RelativeLayout(beVar.i());
        this.f6980a = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f6983d = beVar;
        this.f6982c = z6;
        this.f6985f = z7;
        ImageView imageView = new ImageView(beVar.i());
        this.f6984e = imageView;
        imageView.setImageDrawable(beVar.l(com.google.android.gms.maps.al.f3363v));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(20);
        layoutParams.addRule(12);
        int iE = beVar.e(com.google.android.gms.maps.ak.f3341j);
        layoutParams.setMargins(iE, iE, iE, iE);
        this.f6984e.setLayoutParams(layoutParams);
        this.f6984e.setTag("GoogleWatermark");
        this.f6984e.setVisibility(true != z7 ? 8 : 0);
        relativeLayout.addView(this.f6984e);
        this.f6981b = new TextView(beVar.i());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(21);
        layoutParams2.addRule(12);
        this.f6981b.setLayoutParams(layoutParams2);
        this.f6981b.setTextSize(0, beVar.e(com.google.android.gms.maps.ak.f3338g));
        this.f6981b.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.f6981b.setSingleLine(true);
        this.f6981b.setTag("GoogleCopyrights");
        this.f6981b.setVisibility(true == z6 ? 0 : 8);
        relativeLayout.addView(this.f6981b);
        String strConcat = com.google.android.libraries.navigation.internal.aeo.v.c() ? "".concat(String.format("InternalOnly[%s%s%s]", str, str, str)) : "";
        if (com.google.android.libraries.navigation.internal.aeo.v.f18282a.a().c()) {
            strConcat = (strConcat.isEmpty() ? strConcat : strConcat.concat(String.valueOf(com.google.android.libraries.navigation.internal.ya.bk.LINE_SEPARATOR.a()))).concat(String.format(Locale.US, "[%s] Renderer version: %d", "CONFIDENTIAL", 0));
        }
        if (strConcat.isEmpty()) {
            return;
        }
        TextView textView = new TextView(beVar.i());
        textView.setClickable(false);
        textView.setBackgroundColor(-1862270977);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        textView.setTextSize(10.0f);
        textView.setPadding(5, 0, 5, 0);
        textView.setText(strConcat);
        textView.setTag("MapViewDebugWatermark");
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(12);
        layoutParams3.addRule(11);
        layoutParams3.setMargins(10, 0, 10, 0);
        relativeLayout.addView(textView, layoutParams3);
    }

    public final void a(boolean z6) {
        this.f6984e.setImageDrawable(this.f6983d.l(z6 ? com.google.android.gms.maps.al.f3364w : com.google.android.gms.maps.al.f3363v));
    }
}
