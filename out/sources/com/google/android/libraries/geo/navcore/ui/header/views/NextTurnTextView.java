package com.google.android.libraries.geo.navcore.ui.header.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class NextTurnTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hw.m f5420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.bo.d.a f5421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f5423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f5424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f5425f;

    public NextTurnTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5421b = null;
        this.f5422c = -1;
        this.f5423d = 1.8f;
        this.f5424e = 0.0f;
        this.f5425f = 0.0f;
        this.f5420a = new com.google.android.libraries.navigation.internal.hw.m(context.getResources());
    }

    private final void a() {
        Drawable drawableD = com.google.android.libraries.navigation.internal.bo.d.d(this.f5421b, this.f5422c);
        if (drawableD == null) {
            setText("");
            return;
        }
        Spannable spannableA = this.f5420a.a(drawableD, this.f5423d);
        com.google.android.libraries.navigation.internal.hw.k kVarE = this.f5420a.e(com.google.android.libraries.navigation.internal.ef.h.I);
        kVarE.a(spannableA);
        setText(kVarE.b());
    }

    public final void setColor(@ColorInt int i7) {
        this.f5422c = i7;
        a();
    }

    public final void setManeuver(com.google.android.libraries.navigation.internal.bo.d.a aVar) {
        this.f5421b = aVar;
        a();
    }

    public final void setStyle(i iVar) {
        float f7 = iVar.f5486a;
        this.f5423d = 1.4f;
        this.f5424e = 0.0f;
        this.f5425f = 0.0f;
        a();
    }
}
