package com.google.android.libraries.geo.navcore.ui.header.views;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.apps.gmm.base.views.squeezedlabel.SqueezedLabelView;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.Collection;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class StepCueView extends LinearLayout implements com.google.android.libraries.navigation.internal.qi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SqueezedLabelView f5426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SqueezedLabelView f5427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private bn f5428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.tw.g f5429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5434i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f5435j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f5436k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5437l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f5438m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f5439n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f5440o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.tw.e f5441p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private k f5442q;

    public StepCueView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5442q = k.SHOW_ALWAYS;
        LayoutInflater.from(context).inflate(com.google.android.libraries.navigation.internal.ef.e.f23798e, (ViewGroup) this, true);
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        SqueezedLabelView squeezedLabelView = (SqueezedLabelView) findViewById(com.google.android.libraries.navigation.internal.ef.d.f23785r);
        this.f5426a = squeezedLabelView;
        SqueezedLabelView squeezedLabelView2 = (SqueezedLabelView) findViewById(com.google.android.libraries.navigation.internal.ef.d.f23786s);
        this.f5427b = squeezedLabelView2;
        squeezedLabelView.setMaxLines(2);
        squeezedLabelView2.setSingleLine();
        squeezedLabelView.setLayoutDirection(3);
        squeezedLabelView2.setLayoutDirection(3);
        this.f5430e = true;
    }

    private final er c(SqueezedLabelView squeezedLabelView, float f7, int i7, int i8, Collection collection, int i9, boolean z6) {
        TextPaint textPaint = new TextPaint(squeezedLabelView.getPaint());
        textPaint.setTextScaleX(1.0f);
        textPaint.setTextSize(f7);
        com.google.android.libraries.navigation.internal.tw.a aVar = new com.google.android.libraries.navigation.internal.tw.a(getContext(), collection.size(), i7, i8, z6, textPaint, this.f5436k, this.f5437l, this.f5438m, this.f5439n, this.f5440o, 0, null, null);
        this.f5429d.e(collection, i9, true, this, aVar);
        return aVar.a();
    }

    private final void d() {
        this.f5426a.setVisibility(8);
        this.f5427b.setVisibility(8);
    }

    private final void e() {
        int i7;
        if (this.f5431f) {
            i7 = 3;
        } else {
            i7 = this.f5430e ? 1 : 2;
        }
        if (this.f5428c != null) {
            this.f5441p = com.google.android.libraries.navigation.internal.tw.g.f(getContext(), this.f5428c, i7);
            return;
        }
        int i8 = er.f39868d;
        er erVar = lr.f40142a;
        this.f5441p = new com.google.android.libraries.navigation.internal.tw.e(erVar, erVar, 0, 0);
    }

    private static void f(SqueezedLabelView squeezedLabelView, CharSequence charSequence, float f7) {
        squeezedLabelView.setText(charSequence);
        squeezedLabelView.setDesiredTextSize(f7);
    }

    private final void g() {
        setBaselineAlignedChildIndex(1);
        this.f5426a.setVisibility(0);
        this.f5427b.setVisibility(0);
    }

    private final void h() {
        setBaselineAlignedChildIndex(0);
        this.f5426a.setVisibility(0);
        this.f5427b.setVisibility(8);
    }

    @Override // com.google.android.libraries.navigation.internal.qi.g
    public final void a(com.google.android.libraries.navigation.internal.qi.k kVar) {
        if (kVar.o()) {
            post(new j(this));
        }
    }

    public final void b() {
        com.google.android.libraries.navigation.internal.tw.e eVar = this.f5441p;
        boolean z6 = eVar != null;
        boolean z7 = z6 && eVar.f36945b.isEmpty();
        if (this.f5428c == null || !z6 || (!z7 ? this.f5442q != k.SHOW_IF_NO_SECONDARY_CUES_PRESENT : this.f5442q != k.SHOW_IF_SECONDARY_CUES_PRESENT)) {
            d();
        } else if (this.f5441p.f36944a.isEmpty()) {
            h();
            this.f5426a.setDesiredTextSize(this.f5430e ? this.f5432g : this.f5433h);
            CharSequence charSequenceB = this.f5428c.f21048p;
            if (this.f5436k) {
                Pattern pattern = com.google.android.libraries.navigation.internal.hw.m.f26101a;
                getResources();
                com.google.android.libraries.navigation.internal.hw.l lVar = new com.google.android.libraries.navigation.internal.hw.l(charSequenceB);
                lVar.g();
                charSequenceB = lVar.b();
            }
            this.f5426a.setText(charSequenceB);
        } else if (this.f5441p.f36945b.isEmpty()) {
            float width = getWidth() * this.f5435j;
            float f7 = (this.f5430e && this.f5441p.f36944a.size() == 1) ? this.f5432g : this.f5433h;
            int i7 = (int) width;
            SqueezedLabelView squeezedLabelView = this.f5426a;
            int i8 = true != this.f5430e ? 1 : 2;
            com.google.android.libraries.navigation.internal.tw.e eVar2 = this.f5441p;
            er erVarC = c(squeezedLabelView, f7, i8, i7, eVar2.f36944a, eVar2.f36946c, true);
            int size = erVarC.size();
            if (size == 0) {
                d();
            } else if (size == 1) {
                f(this.f5426a, (CharSequence) erVarC.get(0), f7);
                h();
            } else if (size == 2) {
                f(this.f5426a, (CharSequence) erVarC.get(0), f7);
                f(this.f5427b, (CharSequence) erVarC.get(1), f7);
                g();
            }
        } else if (this.f5430e) {
            float width2 = getWidth() * this.f5435j;
            SqueezedLabelView squeezedLabelView2 = this.f5426a;
            float f8 = this.f5432g;
            com.google.android.libraries.navigation.internal.tw.e eVar3 = this.f5441p;
            int i9 = (int) width2;
            CharSequence charSequence = (CharSequence) go.c(c(squeezedLabelView2, f8, 1, i9, eVar3.f36944a, eVar3.f36946c, true), "");
            SqueezedLabelView squeezedLabelView3 = this.f5427b;
            float f9 = this.f5434i;
            com.google.android.libraries.navigation.internal.tw.e eVar4 = this.f5441p;
            CharSequence charSequence2 = (CharSequence) go.c(c(squeezedLabelView3, f9, 1, i9, eVar4.f36945b, eVar4.f36947d, true), "");
            f(this.f5426a, charSequence, this.f5432g);
            f(this.f5427b, charSequence2, this.f5434i);
            g();
        } else {
            float width3 = (getWidth() / 2.0f) * this.f5435j;
            SqueezedLabelView squeezedLabelView4 = this.f5426a;
            float f10 = this.f5433h;
            com.google.android.libraries.navigation.internal.tw.e eVar5 = this.f5441p;
            int i10 = (int) width3;
            CharSequence charSequence3 = (CharSequence) go.c(c(squeezedLabelView4, f10, 1, i10, eVar5.f36944a, eVar5.f36946c, false), "");
            SqueezedLabelView squeezedLabelView5 = this.f5426a;
            float f11 = this.f5433h;
            com.google.android.libraries.navigation.internal.tw.e eVar6 = this.f5441p;
            f(this.f5426a, TextUtils.concat(charSequence3, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, (CharSequence) go.c(c(squeezedLabelView5, f11, 1, i10, eVar6.f36945b, eVar6.f36947d, true), "")), this.f5433h);
            h();
        }
        if (this.f5430e && this.f5427b.getVisibility() == 8) {
            this.f5426a.setMaxLines(2);
        } else {
            this.f5426a.setMaxLines(1);
        }
        this.f5426a.setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        if (z6) {
            b();
        }
    }

    public final void setAllowTwoLines(boolean z6) {
        this.f5430e = z6;
        e();
        b();
    }

    public final void setFirstRowTextSize(ap apVar) {
        if (apVar != null) {
            int iE = apVar.e(getContext());
            this.f5432g = iE;
            if (this.f5433h > iE) {
                this.f5433h = iE;
            }
            SqueezedLabelView squeezedLabelView = this.f5426a;
            float f7 = iE;
            if (squeezedLabelView.f2352a > f7) {
                squeezedLabelView.setMinTextSize(f7);
            }
            SqueezedLabelView squeezedLabelView2 = this.f5427b;
            float f8 = squeezedLabelView2.f2352a;
            float f9 = this.f5432g;
            if (f8 > f9) {
                squeezedLabelView2.setMinTextSize(f9);
            }
        }
    }

    public final void setIncludeFontPadding(Boolean bool) {
        this.f5426a.setIncludeFontPadding(bool.booleanValue());
        this.f5427b.setIncludeFontPadding(bool.booleanValue());
    }

    public final void setProperties(l lVar) {
        if (lVar == null) {
            this.f5428c = null;
        } else {
            this.f5428c = lVar.f5494a;
            this.f5429d = lVar.f5495b;
        }
        e();
        b();
    }

    public final void setSecondRowTextSize(ap apVar) {
        if (apVar != null) {
            this.f5434i = apVar.e(getContext());
            e();
            b();
        }
    }

    public final void setSecondaryTextColor(ColorStateList colorStateList) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(0);
        if (colorStateList == null || colorStateList.equals(colorStateListValueOf)) {
            return;
        }
        this.f5437l = colorStateList.getDefaultColor();
    }

    public final void setShowSingleCue(boolean z6) {
        this.f5431f = z6;
        e();
        b();
    }

    public final void setStepCueShowingPolicy(k kVar) {
        this.f5442q = kVar;
        e();
        b();
    }

    public final void setStyle(m mVar) {
        int iE = mVar.f5496a.e(getContext());
        int iE2 = mVar.f5497b.e(getContext());
        int iE3 = mVar.f5498c.e(getContext());
        int iE4 = mVar.f5499d.e(getContext());
        int iB = mVar.f5502g.b(getContext());
        Typeface typeface = mVar.f5506k;
        int iE5 = mVar.f5508m.e(getContext());
        this.f5432g = iE;
        this.f5433h = iE2;
        float f7 = iE3;
        this.f5426a.setMinTextSize(f7);
        this.f5427b.setMinTextSize(f7);
        this.f5434i = iE4;
        this.f5435j = 1.5f;
        this.f5426a.setMinScaleX(0.6666667f);
        this.f5427b.setMinScaleX(0.6666667f);
        this.f5436k = true;
        this.f5437l = iB;
        this.f5438m = 0.6f;
        this.f5439n = 0.6f;
        this.f5440o = 0.75f;
        this.f5426a.setTypeface(typeface);
        this.f5427b.setTypeface(typeface);
        this.f5426a.setTextAlignment(5);
        this.f5427b.setTextAlignment(5);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f5427b.getLayoutParams();
        marginLayoutParams.topMargin = iE5;
        this.f5427b.setLayoutParams(marginLayoutParams);
        b();
    }

    public final void setTextColor(ColorStateList colorStateList) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(0);
        if (colorStateList == null || colorStateList.equals(colorStateListValueOf)) {
            return;
        }
        this.f5426a.setTextColor(colorStateList);
        this.f5427b.setTextColor(colorStateList);
    }

    public final void setTypeface(Typeface typeface) {
        this.f5426a.setTypeface(typeface);
        this.f5427b.setTypeface(typeface);
    }
}
