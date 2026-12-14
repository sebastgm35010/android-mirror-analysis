package com.google.android.apps.gmm.location.navigation;

import com.google.android.libraries.navigation.internal.yc.lw;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2664a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2666c = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2665b = lw.f40155b;

    public k(long j7) {
        this.f2664a = j7;
    }

    private static double b(double d7, double d8, double d9) {
        return ((d8 - d9) * (1.0d - d7)) + ((d8 + d9) * d7);
    }

    public final double a(String str, double d7, double d8) {
        String str2 = (String) this.f2665b.get(str);
        if (str2 != null) {
            return Double.parseDouble(str2);
        }
        long j7 = this.f2664a;
        return j7 == 0 ? d7 : b(new com.google.android.libraries.navigation.internal.za.n(new com.google.android.libraries.navigation.internal.yo.ac(j7, 1L).b(str, Charset.forName("UTF-8")).c()).doubleValue() / com.google.android.libraries.navigation.internal.za.n.f42223a.doubleValue(), d7, d8);
    }
}
