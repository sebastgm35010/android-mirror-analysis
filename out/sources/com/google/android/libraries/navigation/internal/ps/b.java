package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public class b extends ca {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final er f32486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f32487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f32489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f32490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final fu f32491f;

    public b(er erVar, String str, String str2, String str3, String str4, fu fuVar) {
        if (erVar == null) {
            throw new NullPointerException("Null spotlightExperiments");
        }
        this.f32486a = erVar;
        this.f32487b = null;
        this.f32488c = str2;
        this.f32489d = str3;
        this.f32490e = str4;
        if (fuVar == null) {
            throw new NullPointerException("Null featuresForRestrictedZoneHighlighting");
        }
        this.f32491f = fuVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final bz a() {
        return new a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final er b() {
        return this.f32486a;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final fu c() {
        return this.f32491f;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final String d() {
        return this.f32488c;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final String e() {
        return this.f32490e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ca) {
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
            if (ht.i(this.f32486a, caVar.b())) {
                caVar.p();
                caVar.g();
                String str = this.f32488c;
                if (str != null ? str.equals(caVar.d()) : caVar.d() == null) {
                    String str2 = this.f32489d;
                    if (str2 != null ? str2.equals(caVar.f()) : caVar.f() == null) {
                        String str3 = this.f32490e;
                        if (str3 != null ? str3.equals(caVar.e()) : caVar.e() == null) {
                            caVar.v();
                            if (this.f32491f.equals(caVar.c())) {
                                caVar.m();
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final String f() {
        return this.f32489d;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final String g() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void h() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public int hashCode() {
        int iHashCode = this.f32486a.hashCode() ^ 474194425;
        String str = this.f32488c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        int i7 = iHashCode * 583896283;
        String str2 = this.f32489d;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        int i8 = i7 ^ iHashCode2;
        String str3 = this.f32490e;
        return ((((((i8 * 1000003) ^ iHashCode3) * 1000003) ^ (str3 != null ? str3.hashCode() : 0)) * (-721379959)) ^ ((lx) this.f32491f).f40162c) * 1000003;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void i() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void j() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void k() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void l() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void m() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void n() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void o() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void p() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void q() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void r() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void s() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void t() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void u() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void v() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ca
    public final void w() {
    }
}
