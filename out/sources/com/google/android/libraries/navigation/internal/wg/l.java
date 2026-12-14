package com.google.android.libraries.navigation.internal.wg;

import android.os.SystemClock;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.ys.av;
import com.google.android.libraries.navigation.internal.ys.bc;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class l implements com.google.android.libraries.navigation.internal.vg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f38672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m f38673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aav.b f38674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f38675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vg.b f38676e;

    public l(m mVar, com.google.android.libraries.navigation.internal.aav.b bVar) {
        this.f38673b = mVar;
        com.google.android.libraries.navigation.internal.vg.c cVar = mVar.f38678a;
        Objects.requireNonNull(cVar);
        this.f38676e = new com.google.android.libraries.navigation.internal.vg.b(cVar, bVar, null);
        this.f38674c = bVar;
        this.f38675d = SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.libraries.navigation.internal.vg.d
    public final com.google.android.libraries.navigation.internal.aav.b a() {
        return this.f38674c;
    }

    @Override // com.google.android.libraries.navigation.internal.vg.d
    public final void b(int i7) {
        if (this.f38673b.f38678a.k(this)) {
            this.f38673b.f38678a.j(this);
            int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f38675d);
            this.f38672a = iElapsedRealtime;
            m mVar = this.f38673b;
            av avVarC = mVar.f38678a.c(this.f38674c, iElapsedRealtime, i7);
            this.f38676e.c(avVarC);
            bi biVar = avVarC.f15117b;
            int i8 = ((bc) biVar).f40723r;
            int i9 = ((bc) biVar).f40724s;
            this.f38673b.c(avVarC);
        }
    }
}
