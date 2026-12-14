package com.google.android.libraries.navigation.internal.ci;

import com.google.android.libraries.navigation.internal.ht.b;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final er f21583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bq.a f21584b;

    static {
        new a();
    }

    public a() {
        int i7 = er.f39868d;
        this.f21583a = lr.f40142a;
        this.f21584b = com.google.android.libraries.navigation.internal.bq.a.TRANSIT_AUTO;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return am.a(this.f21583a, aVar.f21583a) && am.a(this.f21584b, aVar.f21584b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21583a, this.f21584b});
    }

    public a(er erVar, com.google.android.libraries.navigation.internal.bq.a aVar) {
        this.f21583a = (er) b.c(erVar, new em());
        this.f21584b = aVar;
    }
}
