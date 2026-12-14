package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
final class p extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile transient int f32764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile transient boolean f32765i;

    public p(er erVar, String str, String str2, String str3, String str4, fu fuVar) {
        super(erVar, null, str2, str3, str4, fuVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p) || hashCode() != obj.hashCode()) {
            return false;
        }
        if (this != obj) {
            if (!(obj instanceof ca)) {
                return false;
            }
            ca caVar = (ca) obj;
            caVar.s();
            caVar.i();
            caVar.t();
            caVar.r();
            caVar.n();
            caVar.k();
            caVar.o();
            caVar.w();
            caVar.h();
            caVar.q();
            caVar.l();
            caVar.j();
            caVar.u();
            if (!ht.i(this.f32486a, caVar.b())) {
                return false;
            }
            caVar.p();
            caVar.g();
            String str = this.f32488c;
            if (str == null) {
                if (caVar.d() != null) {
                    return false;
                }
            } else if (!str.equals(caVar.d())) {
                return false;
            }
            String str2 = this.f32489d;
            if (str2 == null) {
                if (caVar.f() != null) {
                    return false;
                }
            } else if (!str2.equals(caVar.f())) {
                return false;
            }
            String str3 = this.f32490e;
            if (str3 == null) {
                if (caVar.e() != null) {
                    return false;
                }
            } else if (!str3.equals(caVar.e())) {
                return false;
            }
            caVar.v();
            if (!this.f32491f.equals(caVar.c())) {
                return false;
            }
            caVar.m();
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.b, com.google.android.libraries.navigation.internal.ps.ca
    public final int hashCode() {
        if (!this.f32765i) {
            synchronized (this) {
                try {
                    if (!this.f32765i) {
                        int iHashCode = (this.f32486a.hashCode() ^ 474194425) * 583896283;
                        String str = this.f32488c;
                        int iHashCode2 = 0;
                        int iHashCode3 = iHashCode ^ (str == null ? 0 : str.hashCode());
                        String str2 = this.f32489d;
                        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
                        int i7 = iHashCode3 * 1000003;
                        String str3 = this.f32490e;
                        if (str3 != null) {
                            iHashCode2 = str3.hashCode();
                        }
                        this.f32764h = (((((i7 ^ iHashCode4) * 1000003) ^ iHashCode2) * (-721379959)) ^ ((lx) this.f32491f).f40162c) * 1000003;
                        this.f32765i = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f32764h;
    }
}
