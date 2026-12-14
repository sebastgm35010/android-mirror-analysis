package com.google.android.libraries.navigation.internal.dd;

import com.google.android.libraries.navigation.internal.aef.bu;
import com.google.android.libraries.navigation.internal.yu.an;
import com.google.android.libraries.navigation.internal.yu.aq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f22428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f22429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f22430c;

    public c() {
        int i7 = b.f22422a;
        this.f22428a = i7;
        this.f22429b = i7;
        this.f22430c = i7;
    }

    static int c(int i7) {
        if (i7 == 0) {
            throw null;
        }
        int i8 = i7 - 1;
        if (i8 == 1) {
            return bu.f16519b;
        }
        if (i8 == 2) {
            return bu.f16520c;
        }
        if (i8 != 3) {
            return i8 != 4 ? bu.f16518a : bu.f16522e;
        }
        return bu.f16521d;
    }

    public final aq a() {
        an anVar = (an) aq.f40991a.q();
        int iC = c(this.f22428a);
        if (!anVar.f15117b.G()) {
            anVar.x();
        }
        aq aqVar = (aq) anVar.f15117b;
        int i7 = iC - 1;
        if (iC == 0) {
            throw null;
        }
        aqVar.f40994c = i7;
        aqVar.f40993b |= 1;
        int iC2 = c(this.f22429b);
        if (!anVar.f15117b.G()) {
            anVar.x();
        }
        aq aqVar2 = (aq) anVar.f15117b;
        int i8 = iC2 - 1;
        if (iC2 == 0) {
            throw null;
        }
        aqVar2.f40995d = i8;
        aqVar2.f40993b |= 2;
        int iC3 = c(this.f22430c);
        if (!anVar.f15117b.G()) {
            anVar.x();
        }
        aq aqVar3 = (aq) anVar.f15117b;
        int i9 = iC3 - 1;
        if (iC3 == 0) {
            throw null;
        }
        aqVar3.f40996e = i9;
        aqVar3.f40993b |= 4;
        return (aq) anVar.v();
    }

    public final boolean b() {
        int i7 = b.f22424c;
        return this.f22428a == i7 || this.f22430c == i7 || this.f22429b == i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof c)) {
            c cVar = (c) obj;
            if (this.f22428a == cVar.f22428a && this.f22429b == cVar.f22429b && this.f22430c == cVar.f22430c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f22428a), Integer.valueOf(this.f22429b), Integer.valueOf(this.f22430c)});
    }

    public final String toString() {
        return "GmmLocationControllerState[gps = " + ((Object) b.a(this.f22428a)) + ", cell = " + ((Object) b.a(this.f22429b)) + ", wifi = " + ((Object) b.a(this.f22430c)) + "]";
    }

    public c(c cVar) {
        this.f22428a = cVar.f22428a;
        this.f22429b = cVar.f22429b;
        this.f22430c = cVar.f22430c;
    }
}
