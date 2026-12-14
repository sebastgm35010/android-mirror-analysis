package com.google.android.libraries.navigation.internal.gh;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f24924a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final aa f24925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f24926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f24929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f24930g;

    public r(aa aaVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f24925b = aaVar;
        this.f24926c = bVar;
    }

    public final void a(int i7, boolean z6) {
        this.f24928e = i7 - ((int) this.f24927d);
        this.f24926c.c();
        z zVar = this.f24924a;
        long j7 = zVar.f24960b;
        int i8 = this.f24928e;
        zVar.f24960b = j7 + ((long) i8);
        zVar.f24962d++;
        this.f24925b.i(i8, z6);
        if (z6) {
            z zVar2 = this.f24924a;
            zVar2.f24961c += (long) this.f24928e;
            zVar2.f24963e++;
        }
    }

    public final void b(long j7) {
        this.f24926c.c();
        long j8 = j7 - this.f24927d;
        this.f24929f = j8;
        this.f24924a.f24959a += j8;
        this.f24925b.h(j8);
    }

    public final void c(long j7) {
        this.f24927d = j7;
        this.f24930g = this.f24926c.c();
    }
}
