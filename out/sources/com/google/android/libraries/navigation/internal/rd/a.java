package com.google.android.libraries.navigation.internal.rd;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f33992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f33993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f33994c;

    @Override // com.google.android.libraries.navigation.internal.rd.c
    public final f a() {
        int i7;
        Boolean bool;
        d dVar = this.f33993b;
        if (dVar != null && (i7 = this.f33994c) != 0 && (bool = this.f33992a) != null) {
            return new b(dVar, i7, bool);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f33993b == null) {
            sb.append(" shape");
        }
        if (this.f33994c == 0) {
            sb.append(" side");
        }
        if (this.f33992a == null) {
            sb.append(" isRecommended");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.rd.c
    public final void b(d dVar) {
        if (dVar == null) {
            throw new NullPointerException("Null shape");
        }
        this.f33993b = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rd.c
    public final void c(int i7) {
        if (i7 == 0) {
            throw new NullPointerException("Null side");
        }
        this.f33994c = i7;
    }
}
