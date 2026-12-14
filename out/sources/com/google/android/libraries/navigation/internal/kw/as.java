package com.google.android.libraries.navigation.internal.kw;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes4.dex */
final class as implements com.google.android.libraries.navigation.internal.lw.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ai f27996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f27998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f27999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f28000e;

    @VisibleForTesting
    public as(ai aiVar, int i7, i iVar, long j7, long j8) {
        this.f27996a = aiVar;
        this.f27997b = i7;
        this.f27998c = iVar;
        this.f27999d = j7;
        this.f28000e = j8;
    }

    @Nullable
    public static com.google.android.libraries.navigation.internal.kz.t b(ae aeVar, com.google.android.libraries.navigation.internal.kz.k kVar, int i7) {
        int[] iArr;
        int[] iArr2;
        com.google.android.libraries.navigation.internal.kz.r rVar = kVar.f28195o;
        com.google.android.libraries.navigation.internal.kz.t tVar = rVar == null ? null : rVar.f28225d;
        if (tVar == null || !tVar.f28227b || ((iArr = tVar.f28229d) != null ? !com.google.android.libraries.navigation.internal.ld.b.a(iArr, i7) : !((iArr2 = tVar.f28231f) == null || !com.google.android.libraries.navigation.internal.ld.b.a(iArr2, i7))) || aeVar.f27951h >= tVar.f28230e) {
            return null;
        }
        return tVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lw.g
    @WorkerThread
    public final void a(@NonNull com.google.android.libraries.navigation.internal.lw.o oVar) {
        ae aeVarB;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iElapsedRealtime;
        long j7;
        long j8;
        if (this.f27996a.f()) {
            com.google.android.libraries.navigation.internal.kz.bg bgVar = com.google.android.libraries.navigation.internal.kz.bf.a().f28158a;
            if ((bgVar == null || bgVar.f28160b) && (aeVarB = this.f27996a.b(this.f27998c)) != null) {
                Object obj = aeVarB.f27945b;
                if (obj instanceof com.google.android.libraries.navigation.internal.kz.k) {
                    boolean z6 = this.f27999d > 0;
                    if (bgVar != null) {
                        z6 &= bgVar.f28161c;
                        com.google.android.libraries.navigation.internal.kz.k kVar = (com.google.android.libraries.navigation.internal.kz.k) obj;
                        boolean z7 = kVar.z();
                        i7 = bgVar.f28162d;
                        int i13 = bgVar.f28163e;
                        i8 = bgVar.f28159a;
                        if (z7 && !kVar.m()) {
                            com.google.android.libraries.navigation.internal.kz.t tVarB = b(aeVarB, kVar, this.f27997b);
                            if (tVarB == null) {
                                return;
                            }
                            boolean z8 = tVarB.f28228c && this.f27999d > 0;
                            i13 = tVarB.f28230e;
                            z6 = z8;
                        }
                        i9 = i13;
                    } else {
                        i7 = 5000;
                        i8 = 0;
                        i9 = 100;
                    }
                    ai aiVar = this.f27996a;
                    if (oVar.d()) {
                        i12 = 0;
                        i11 = 0;
                    } else if (((com.google.android.libraries.navigation.internal.lw.u) oVar).f28598d) {
                        i11 = -1;
                        i12 = 100;
                    } else {
                        Exception excB = oVar.b();
                        if (excB instanceof com.google.android.libraries.navigation.internal.kv.l) {
                            com.google.android.libraries.navigation.internal.kv.ac acVar = ((com.google.android.libraries.navigation.internal.kv.l) excB).f27920a;
                            i10 = acVar.f27911e;
                            com.google.android.libraries.navigation.internal.ku.a aVar = acVar.f27914h;
                            if (aVar != null) {
                                i11 = aVar.f27843c;
                            }
                            i12 = i10;
                        } else {
                            i10 = 101;
                        }
                        i11 = -1;
                        i12 = i10;
                    }
                    if (z6) {
                        long j9 = this.f27999d;
                        long j10 = this.f28000e;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j10);
                        j7 = j9;
                        j8 = jCurrentTimeMillis;
                    } else {
                        iElapsedRealtime = -1;
                        j7 = 0;
                        j8 = 0;
                    }
                    int i14 = ((com.google.android.libraries.navigation.internal.kz.k) obj).f28190j;
                    Handler handler = aiVar.f27983p;
                    handler.sendMessage(handler.obtainMessage(18, new at(new com.google.android.libraries.navigation.internal.kz.aw(this.f27997b, i12, i11, j7, j8, null, null, i14, iElapsedRealtime), i8, i7, i9)));
                }
            }
        }
    }
}
