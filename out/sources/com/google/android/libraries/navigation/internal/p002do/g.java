package com.google.android.libraries.navigation.internal.p002do;

import com.google.android.libraries.navigation.internal.it.a;
import com.google.android.libraries.navigation.internal.kh.c;
import com.google.android.libraries.navigation.internal.kh.f;
import com.google.android.libraries.navigation.internal.ya.al;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f23063b;

    public g(long j7, float f7) {
        this.f23062a = j7;
        this.f23063b = f7;
    }

    public static double d(float f7) {
        return 44331.5d - (Math.pow(f7, 0.190263d) * 4946.62d);
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final f c() {
        return new f("pressure").g("timeMs", this.f23062a).c("pascals", this.f23063b);
    }

    public final String toString() {
        return al.b(this).d("timeMs", this.f23062a).b("pascals", this.f23063b).a("relative meters", d(this.f23063b)).toString();
    }
}
