package com.google.android.libraries.navigation.internal.sz;

import com.google.android.libraries.navigation.internal.sy.r;
import com.google.android.libraries.navigation.internal.yc.cg;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f36365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f36366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f36367c;

    public b(r rVar, c cVar, long j7) {
        this.f36365a = rVar;
        this.f36366b = cVar;
        this.f36367c = j7;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        b bVar = (b) obj;
        return cg.f39791b.e(bVar.f36366b, this.f36366b).d(this.f36367c, bVar.f36367c).a();
    }
}
