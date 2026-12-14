package com.google.android.libraries.navigation.internal.ro;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class ca implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cb f34386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bz f34387b;

    public ca(cb cbVar, bz bzVar) {
        this.f34386a = cbVar;
        this.f34387b = bzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        synchronized (this.f34386a) {
            this.f34386a.c(this.f34387b);
            this.f34386a.f34393f = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        com.google.android.libraries.navigation.internal.aeg.aj ajVar = (com.google.android.libraries.navigation.internal.aeg.aj) obj;
        synchronized (this.f34386a) {
            try {
                if (ajVar.f17715b.size() == 0) {
                    bz bzVar = this.f34387b;
                    if (bzVar.f34384d > 0) {
                        this.f34386a.e(bzVar);
                    } else {
                        this.f34386a.c(bzVar);
                        this.f34386a.f34393f = null;
                    }
                    return;
                }
                com.google.android.libraries.navigation.internal.aeg.ai aiVar = (com.google.android.libraries.navigation.internal.aeg.ai) ajVar.f17715b.get(0);
                int i7 = aiVar.f17708d;
                if (i7 == 200) {
                    bz bzVar2 = this.f34387b;
                    Locale locale = bzVar2.f34381a;
                    String str = bzVar2.f34382b;
                    long j7 = aiVar.f17709e;
                    String str2 = this.f34386a.f34389a;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.f34386a.d(this.f34387b, new bx(locale.toString(), str, j7, jCurrentTimeMillis, jCurrentTimeMillis, str2), aiVar.f17710f.B());
                } else if (i7 == 304) {
                    bz bzVar3 = this.f34387b;
                    bx bxVar = bzVar3.f34383c;
                    if (bxVar != null) {
                        bxVar.f34376d = System.currentTimeMillis();
                        this.f34386a.f();
                    } else {
                        this.f34386a.c(bzVar3);
                    }
                } else {
                    this.f34386a.c(this.f34387b);
                }
                this.f34386a.f34393f = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
