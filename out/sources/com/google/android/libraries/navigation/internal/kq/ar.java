package com.google.android.libraries.navigation.internal.kq;

import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;
import com.google.android.libraries.navigation.internal.yc.ml;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes4.dex */
public final class ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ar f27736a = new ar(ml.b(EnumSet.allOf(as.class)));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ar f27737b = new ar(lx.f40159a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ar f27738c = new ar(ml.c(as.ZWIEBACK, new as[0]));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fu f27739d;

    @VisibleForTesting
    public ar(fu fuVar) {
        this.f27739d = fuVar;
    }

    public final boolean a(as asVar) {
        return this.f27739d.contains(asVar);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ar) && this.f27739d.equals(((ar) obj).f27739d);
    }

    public final int hashCode() {
        return this.f27739d.hashCode();
    }
}
