package com.google.android.libraries.navigation.internal.np;

import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f29392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f29393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public er f29394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f29395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f29396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.geo.mapcore.api.model.r f29398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private s f29399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f29400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final an f29401k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f29402l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f29403m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final an f29404n;

    public a() {
        com.google.android.libraries.navigation.internal.ya.a aVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        this.f29401k = aVar;
        this.f29404n = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.np.o
    public final p a() {
        if (this.f29396f == 63 && this.f29398h != null && this.f29399i != null && this.f29397g != 0 && this.f29392b != null && this.f29393c != null && this.f29394d != null && this.f29395e != null) {
            return new e(this.f29398h, this.f29399i, this.f29400j, this.f29401k, this.f29402l, this.f29391a, this.f29397g, this.f29392b, this.f29393c, this.f29394d, this.f29403m, this.f29395e, this.f29404n);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f29398h == null) {
            sb.append(" position");
        }
        if (this.f29399i == null) {
            sb.append(" pinType");
        }
        if ((this.f29396f & 1) == 0) {
            sb.append(" fprint");
        }
        if ((this.f29396f & 2) == 0) {
            sb.append(" ordinal");
        }
        if ((this.f29396f & 4) == 0) {
            sb.append(" anchorAtBottom");
        }
        if (this.f29397g == 0) {
            sb.append(" drawOrder");
        }
        if (this.f29392b == null) {
            sb.append(" iconNamedStyleId");
        }
        if (this.f29393c == null) {
            sb.append(" layoutNamedStyleId");
        }
        if (this.f29394d == null) {
            sb.append(" indoorLevelReferences");
        }
        if ((this.f29396f & 8) == 0) {
            sb.append(" searchResult");
        }
        if ((this.f29396f & 16) == 0) {
            sb.append(" placemarkFinalResult");
        }
        if ((this.f29396f & 32) == 0) {
            sb.append(" imprecisionCircleInMeters");
        }
        if (this.f29395e == null) {
            sb.append(" imprecisionCircleNamedStyleId");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.np.o
    public final void b(long j7) {
        this.f29400j = j7;
        this.f29396f = (byte) (this.f29396f | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.np.o
    public final void c(int i7) {
        this.f29403m = i7;
        this.f29396f = (byte) (this.f29396f | 32);
    }

    @Override // com.google.android.libraries.navigation.internal.np.o
    public final void d(int i7) {
        this.f29402l = i7;
        this.f29396f = (byte) (this.f29396f | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.np.o
    public final void e(s sVar) {
        if (sVar == null) {
            throw new NullPointerException("Null pinType");
        }
        this.f29399i = sVar;
    }

    @Override // com.google.android.libraries.navigation.internal.np.o
    public final void f(com.google.android.libraries.geo.mapcore.api.model.r rVar) {
        this.f29398h = rVar;
    }
}
