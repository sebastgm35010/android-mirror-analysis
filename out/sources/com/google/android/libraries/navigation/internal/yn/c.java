package com.google.android.libraries.navigation.internal.yn;

import com.mapbox.search.result.SearchAddress;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    byte f40500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    byte f40501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte f40502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f40503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    double f40504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    double f40505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    double f40506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    double f40507h;

    static {
        a aVar = b.f40497d;
    }

    c() {
    }

    public c(d dVar) {
        this.f40503d = dVar;
        this.f40500a = (byte) dVar.a();
        long jF = dVar.f();
        this.f40502c = (byte) (3 & jF);
        this.f40501b = (byte) dVar.d();
        int iB = d.b(jF);
        int iC = d.c(jF);
        int iD = 30 - dVar.d();
        u uVar = u.f40527e;
        int i7 = 1 << iD;
        this.f40504e = uVar.a(iB, i7);
        this.f40505f = uVar.a(iB + i7, i7);
        this.f40506g = uVar.a(iC, i7);
        this.f40507h = uVar.a(iC + i7, i7);
    }

    public final f a(int i7) {
        int i8 = i7 >> 1;
        return f.b(u.f(this.f40500a, ((i7 & 1) ^ i8) == 0 ? this.f40504e : this.f40505f, i8 == 0 ? this.f40506g : this.f40507h));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f40500a == cVar.f40500a && this.f40501b == cVar.f40501b && this.f40502c == cVar.f40502c && this.f40503d.equals(cVar.f40503d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f40500a + 629) * 37) + this.f40502c) * 37) + this.f40501b) * 37) + this.f40503d.hashCode();
    }

    public final String toString() {
        byte b7 = this.f40500a;
        byte b8 = this.f40501b;
        byte b9 = this.f40502c;
        return "[" + ((int) b7) + SearchAddress.SEPARATOR + ((int) b8) + SearchAddress.SEPARATOR + ((int) b9) + SearchAddress.SEPARATOR + String.valueOf(this.f40503d) + "]";
    }
}
