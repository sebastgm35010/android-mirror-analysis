package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.ace.ic;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.afb.cv;

/* JADX INFO: loaded from: classes4.dex */
final class bq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f32573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.afb.ce f32574b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f32575c;

    public bq(int i7, int i8) {
        this.f32573a = i7;
        this.f32575c = i8;
    }

    public final synchronized void a(com.google.android.libraries.navigation.internal.acf.a aVar) {
        com.google.android.libraries.navigation.internal.afb.cg cgVar;
        try {
            int i7 = this.f32575c;
            if (i7 >= 0) {
                try {
                    ic icVar = (ic) ((dg) ic.f12299a.H(7)).j(aVar.f12531t, aVar.f12490c.b(i7), aVar.f12490c.a(i7), aVar.f12488a);
                    if (icVar.f12301b.size() != icVar.f12302c.size()) {
                        cgVar = null;
                    } else {
                        cv cvVar = new cv(icVar.f12301b.size());
                        cvVar.f19490a = -1L;
                        long jD = 0;
                        long jD2 = 0;
                        for (int i8 = 0; i8 < icVar.f12301b.size(); i8++) {
                            jD += (long) icVar.f12301b.d(i8);
                            jD2 += (long) icVar.f12302c.d(i8);
                            if (!cvVar.e(jD)) {
                                cvVar.b(jD, jD2);
                            }
                        }
                        cgVar = new com.google.android.libraries.navigation.internal.afb.cg(cvVar);
                    }
                    this.f32574b = cgVar;
                } catch (com.google.android.libraries.navigation.internal.adh.cc unused) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1043)).p("InternalStyle transform failed parsing");
                }
                this.f32575c = -1;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
