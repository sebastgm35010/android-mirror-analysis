package com.google.android.libraries.navigation.internal.pb;

import com.google.android.libraries.geo.mapcore.api.model.i;
import com.google.android.libraries.geo.mapcore.api.model.q;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f31033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final er f31034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f31037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f31038f;

    public a(i iVar, er erVar, int i7, boolean z6, q qVar, a aVar) {
        this.f31033a = iVar;
        this.f31034b = erVar;
        this.f31036d = i7;
        this.f31035c = z6;
        this.f31037e = qVar;
        this.f31038f = aVar;
    }

    public final c a() {
        return b(this.f31036d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c b(int i7) {
        if (i7 < 0) {
            return null;
        }
        er erVar = this.f31034b;
        if (i7 >= ((lr) erVar).f40144c) {
            return null;
        }
        return (c) erVar.get(i7);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        a aVar = (a) obj;
        return am.a(this.f31037e, aVar.f31037e) && am.a(this.f31034b, aVar.f31034b) && am.a(this.f31033a, aVar.f31033a) && this.f31036d == aVar.f31036d && this.f31035c == aVar.f31035c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f31037e, this.f31034b, Integer.valueOf(this.f31036d), this.f31033a, Boolean.valueOf(this.f31035c)});
    }

    public final String toString() {
        return "[Building: " + this.f31033a.f() + "]";
    }
}
