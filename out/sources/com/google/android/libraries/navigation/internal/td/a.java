package com.google.android.libraries.navigation.internal.td;

import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public an f36379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public an f36380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public an f36381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public an f36382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f36383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f36384h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f36385i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f36386j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f36387k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final an f36388l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final an f36389m;

    public a() {
        com.google.android.libraries.navigation.internal.ya.a aVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        this.f36379c = aVar;
        this.f36380d = aVar;
        this.f36381e = aVar;
        this.f36382f = aVar;
        this.f36388l = aVar;
        this.f36389m = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.td.k
    public final l a() {
        if (this.f36383g == 63) {
            return new b(this.f36384h, this.f36385i, this.f36386j, this.f36387k, this.f36377a, this.f36378b, this.f36379c, this.f36380d, this.f36381e, this.f36382f, this.f36388l, this.f36389m);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f36383g & 1) == 0) {
            sb.append(" primaryBackgroundColor");
        }
        if ((this.f36383g & 2) == 0) {
            sb.append(" secondaryBackgroundColor");
        }
        if ((this.f36383g & 4) == 0) {
            sb.append(" primaryForegroundColor");
        }
        if ((this.f36383g & 8) == 0) {
            sb.append(" secondaryForegroundColor");
        }
        if ((this.f36383g & 16) == 0) {
            sb.append(" outlineColor");
        }
        if ((this.f36383g & 32) == 0) {
            sb.append(" focusOutlineColor");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.td.k
    public final void b(int i7) {
        this.f36384h = i7;
        this.f36383g = (byte) (this.f36383g | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.td.k
    public final void c(int i7) {
        this.f36386j = i7;
        this.f36383g = (byte) (this.f36383g | 4);
    }

    @Override // com.google.android.libraries.navigation.internal.td.k
    public final void d(int i7) {
        this.f36385i = i7;
        this.f36383g = (byte) (this.f36383g | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.td.k
    public final void e() {
        this.f36387k = -1;
        this.f36383g = (byte) (this.f36383g | 8);
    }
}
