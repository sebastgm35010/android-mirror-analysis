package com.google.android.libraries.navigation.internal.hw;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f26097b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ClickableSpan f26099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f26100e = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m.a f26098c = new m.a();

    public l(Object obj) {
        this.f26097b = obj;
    }

    public final Spannable b() {
        return c("%s");
    }

    public final SpannableStringBuilder c(String str) {
        SpannableStringBuilder spannableStringBuilder;
        Object obj = this.f26097b;
        if (obj instanceof SpannableStringBuilder) {
            spannableStringBuilder = (SpannableStringBuilder) obj;
        } else {
            spannableStringBuilder = (str.equals("%s") && (obj instanceof CharSequence)) ? new SpannableStringBuilder((CharSequence) obj) : new SpannableStringBuilder(String.format(str, obj));
        }
        this.f26098c.a(spannableStringBuilder, this.f26100e, 0, spannableStringBuilder.length());
        m.a aVar = this.f26098c;
        aVar.f26103a.clear();
        aVar.f26104b.clear();
        ClickableSpan clickableSpan = this.f26099d;
        if (clickableSpan != null) {
            spannableStringBuilder.setSpan(clickableSpan, 0, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void d(m.a aVar) {
        m.a aVar2 = this.f26098c;
        aVar2.b(aVar);
        this.f26098c = aVar2;
    }

    public final void e(l lVar) {
        SpannableStringBuilder spannableStringBuilderC = c("%s");
        spannableStringBuilderC.append((CharSequence) lVar.b());
        this.f26097b = spannableStringBuilderC;
    }

    public final void f(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilderC = c("%s");
        spannableStringBuilderC.append(charSequence);
        this.f26097b = spannableStringBuilderC;
    }

    public final void g() {
        m.a aVar = this.f26098c;
        aVar.c();
        this.f26098c = aVar;
    }

    public final void h(ClickableSpan clickableSpan) {
        ar.l(this.f26099d == null, "Cannot add multiple click listeners to the same span.");
        this.f26099d = clickableSpan;
    }

    public final void i(int i7) {
        m.a aVar = this.f26098c;
        aVar.d(i7);
        this.f26098c = aVar;
    }
}
