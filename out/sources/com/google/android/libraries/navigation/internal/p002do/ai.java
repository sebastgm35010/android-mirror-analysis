package com.google.android.libraries.navigation.internal.p002do;

import com.google.android.libraries.navigation.internal.is.a;
import com.google.android.libraries.navigation.internal.kh.c;
import com.google.android.libraries.navigation.internal.kh.f;
import com.google.android.libraries.navigation.internal.ya.al;

/* JADX INFO: loaded from: classes4.dex */
@a
public final class ai extends c implements com.google.android.libraries.navigation.internal.it.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f22994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f22995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f22997e;

    public ai(int i7, int i8, float f7, float f8, boolean z6) {
        this.f22993a = i7;
        this.f22997e = i8;
        this.f22994b = f7;
        this.f22995c = f8;
        this.f22996d = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final f c() {
        return new f("satellite-status").d("numUsedInFix", this.f22993a).d("numInView", this.f22997e).j("topSnr", this.f22994b).j("fifthOrWorstSnr", this.f22995c).h("maybeDR", this.f22996d);
    }

    public final boolean d() {
        return !Float.isNaN(this.f22995c);
    }

    public final boolean f() {
        return !Float.isNaN(this.f22994b);
    }

    public final String toString() {
        return al.b(this).c("numUsedInFix", this.f22993a).c("numInView", this.f22997e).b("topSnr", this.f22994b).b("fifthOrWorstSnr", this.f22995c).e("maybeDR", this.f22996d).toString();
    }
}
