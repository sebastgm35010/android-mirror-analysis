package com.google.android.libraries.navigation.internal.tw;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.bo;
import com.google.android.libraries.navigation.internal.hw.l;
import com.google.android.libraries.navigation.internal.hw.m;
import com.google.android.libraries.navigation.internal.qh.i;
import com.google.android.libraries.navigation.internal.qi.k;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.go;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m.a f36922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f36925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f36926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextPaint f36927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f36928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f36929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f36930i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f36931j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f36932k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f36933l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f36934m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final bm.a f36935n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f36936o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final SpannableStringBuilder f36937p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final m.a f36938q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final m f36939r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f36940s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f36941t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f36942u;

    static {
        m.a aVar = new m.a();
        aVar.c();
        f36922a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public a(Context context, int i7, int i8, int i9, boolean z6, TextPaint textPaint, boolean z7, int i10, float f7, float f8, float f9, int i11, com.google.android.libraries.navigation.internal.aei.a aVar, bm.a aVar2) {
        boolean z8;
        this.f36923b = i7;
        this.f36924c = i8;
        this.f36925d = i9;
        this.f36926e = z6;
        this.f36927f = textPaint;
        this.f36928g = z7;
        this.f36929h = i10;
        this.f36930i = f7;
        this.f36931j = f8;
        this.f36932k = f9;
        this.f36933l = i11;
        this.f36934m = aVar;
        this.f36935n = aVar2;
        if (i7 <= i8) {
            z8 = i7 > 1;
        }
        this.f36936o = z8;
        m.a aVar3 = new m.a();
        aVar3.e(f8);
        aVar3.d(i10);
        this.f36938q = aVar3;
        this.f36941t = false;
        this.f36942u = false;
        this.f36937p = new SpannableStringBuilder();
        if (context != null) {
            this.f36939r = new m(context.getResources());
        } else {
            this.f36939r = null;
        }
        ArrayList arrayList = new ArrayList();
        this.f36940s = arrayList;
        arrayList.add(new SpannableStringBuilder());
    }

    public static CharSequence b(com.google.android.libraries.navigation.internal.hw.c cVar, int i7, bm.a aVar) {
        return cVar.g(i7, aVar, f36922a, null);
    }

    public static String c(g gVar, bn bnVar) {
        e eVarF = g.f(gVar.f36953e, bnVar, 3);
        a aVar = new a(null, eVarF.f36944a.size(), 1, 0, true, null, true, 0, 1.0f, 1.0f, 1.0f, 0, null, null);
        gVar.e(eVarF.f36944a, eVarF.f36946c, false, null, aVar);
        er erVarA = aVar.a();
        return erVarA.isEmpty() ? "" : ((CharSequence) erVarA.get(0)).toString();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0058  */
    public static Spannable o(Context context, bn bnVar) {
        boolean z6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bnVar.f21048p);
        com.google.android.libraries.navigation.internal.qh.h hVarO = ((i) com.google.android.libraries.navigation.internal.iw.b.a(i.class)).o();
        boolean z7 = false;
        bo[] boVarArr = (bo[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bo.class);
        int length = boVarArr.length;
        int i7 = 0;
        while (i7 < length) {
            bo boVar = boVarArr[i7];
            String strD = boVar.d();
            Drawable drawableD = null;
            if (strD != null && hVarO != null) {
                k kVarD = hVarO.d(strD, g.class.getName().concat("#formatCuesWithIcons()"), null);
                if (kVarD.o() && (kVarD.a() == 3 || kVarD.a() == 6)) {
                    drawableD = kVarD.d(context);
                }
            }
            if (drawableD != null) {
                int spanStart = spannableStringBuilder.getSpanStart(boVar);
                int spanEnd = spannableStringBuilder.getSpanEnd(boVar);
                a aVar = new a(context, 1, 1, -1, true, null, true, 0, 1.0f, 1.0f, 1.0f, 0, null, null);
                g.b(boVar, aVar, drawableD, strD);
                z6 = false;
                spannableStringBuilder.replace(spanStart, spanEnd, (CharSequence) aVar.a().get(0));
            } else {
                z6 = z7;
                spannableStringBuilder.setSpan(new StyleSpan(1), spannableStringBuilder.getSpanStart(boVar), spannableStringBuilder.getSpanEnd(boVar), 33);
            }
            spannableStringBuilder.removeSpan(boVar);
            i7++;
            z7 = z6;
        }
        return spannableStringBuilder;
    }

    private final void p(String str, String str2, Drawable drawable) {
        m mVar = this.f36939r;
        if (mVar == null) {
            return;
        }
        Spannable spannableC = mVar.c(drawable, 1.2f, str);
        if (aq.c(str2)) {
            s(spannableC, true);
            return;
        }
        l lVar = new l(str2);
        float f7 = this.f36932k;
        m.a aVar = lVar.f26098c;
        aVar.e(f7);
        lVar.f26098c = aVar;
        if (this.f36928g) {
            lVar.g();
        }
        l lVar2 = new l(spannableC);
        lVar2.f(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        lVar2.e(lVar);
        s(lVar2.b(), true);
    }

    private final void q(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        r(spannableStringBuilder, 0, spannableStringBuilder.length(), this.f36929h, this.f36931j);
        t(spannableStringBuilder, false, false);
    }

    private static void r(Spannable spannable, int i7, int i8, int i9, float f7) {
        spannable.setSpan(new RelativeSizeSpan(f7), i7, i8, 33);
        spannable.setSpan(new ForegroundColorSpan(i9), i7, i8, 33);
    }

    private final void s(CharSequence charSequence, boolean z6) {
        t(charSequence, z6, true);
    }

    private final void t(CharSequence charSequence, boolean z6, boolean z7) {
        TextPaint textPaint;
        if (this.f36942u) {
            if (z7) {
                return;
            } else {
                z7 = false;
            }
        }
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) go.d(this.f36940s);
        int length = spannableStringBuilder.length();
        if (this.f36937p.length() > 0) {
            spannableStringBuilder.append((CharSequence) this.f36937p);
            this.f36937p.clear();
        }
        spannableStringBuilder.append(charSequence);
        if (this.f36936o && z6) {
            if (this.f36940s.size() < this.f36923b) {
                this.f36940s.add(new SpannableStringBuilder());
                this.f36941t = false;
                return;
            }
        }
        if (!z7 || !this.f36941t || (textPaint = this.f36927f) == null || Layout.getDesiredWidth(spannableStringBuilder, textPaint) <= this.f36925d) {
            this.f36941t |= z6;
            return;
        }
        if (this.f36940s.size() >= this.f36924c) {
            if (!this.f36926e) {
                spannableStringBuilder.delete(length, spannableStringBuilder.length());
            }
            this.f36942u = true;
        } else {
            this.f36940s.add(new SpannableStringBuilder());
            this.f36941t = false;
            spannableStringBuilder.delete(length, spannableStringBuilder.length());
            s(charSequence, z6);
        }
    }

    public final er a() {
        return er.o(this.f36940s);
    }

    @Override // com.google.android.libraries.navigation.internal.tw.f
    public final void d(String str) {
        if (this.f36936o) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (!str.trim().isEmpty()) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f36929h), 0, spannableStringBuilder.length(), 33);
        }
        this.f36937p.append((CharSequence) spannableStringBuilder);
    }

    @Override // com.google.android.libraries.navigation.internal.tw.f
    public final void e(int i7) {
        com.google.android.libraries.navigation.internal.aei.a aVar = this.f36934m;
        if (aVar == null || this.f36935n == null) {
            return;
        }
        s(((com.google.android.libraries.navigation.internal.hw.c) aVar.a()).g(i7, this.f36935n, this.f36928g ? f36922a : null, this.f36938q), true);
    }

    @Override // com.google.android.libraries.navigation.internal.tw.f
    public final void f(String str) {
        s(str, false);
    }

    @Override // com.google.android.libraries.navigation.internal.tw.f
    public final void g(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(this.f36931j), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f36929h), 0, spannableStringBuilder.length(), 33);
        s(spannableStringBuilder, false);
    }

    @Override // com.google.android.libraries.navigation.internal.tw.f
    public final void h(com.google.android.libraries.navigation.internal.bo.d.a aVar) {
        if (this.f36939r == null) {
            return;
        }
        s(this.f36939r.a(com.google.android.libraries.navigation.internal.bo.d.b(aVar, this.f36933l), 1.0f), true);
    }

    @Override // com.google.android.libraries.navigation.internal.tw.f
    public final void i(String str) {
        q(str);
    }

    @Override // com.google.android.libraries.navigation.internal.tw.f
    public final void j(String str) {
        q(str);
    }

    @Override // com.google.android.libraries.navigation.internal.tw.f
    public final void k(String str, String str2, String str3) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!aq.c(str)) {
            spannableStringBuilder.append((CharSequence) str);
            r(spannableStringBuilder, 0, spannableStringBuilder.length(), this.f36929h, this.f36930i);
        }
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str2);
        if (this.f36928g) {
            spannableStringBuilder.setSpan(new StyleSpan(1), length, spannableStringBuilder.length(), 33);
        }
        int length2 = spannableStringBuilder.length();
        if (!aq.c(str3)) {
            spannableStringBuilder.append((CharSequence) str3);
            r(spannableStringBuilder, length2, spannableStringBuilder.length(), this.f36929h, this.f36930i);
        }
        s(spannableStringBuilder, true);
    }

    @Override // com.google.android.libraries.navigation.internal.tw.f
    public final void l(String str, String str2, String str3) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!aq.c(str)) {
            spannableStringBuilder.append((CharSequence) str);
        }
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str2);
        if (this.f36928g) {
            spannableStringBuilder.setSpan(new StyleSpan(1), length, spannableStringBuilder.length(), 33);
        }
        if (!aq.c(str3)) {
            spannableStringBuilder.append((CharSequence) str3);
        }
        s(spannableStringBuilder, true);
    }

    @Override // com.google.android.libraries.navigation.internal.tw.f
    public final void m(String str, String str2, Drawable drawable) {
        p(str, str2, drawable);
    }

    @Override // com.google.android.libraries.navigation.internal.tw.f
    public final void n(String str, String str2, Drawable drawable) {
        p(str, str2, drawable);
    }
}
