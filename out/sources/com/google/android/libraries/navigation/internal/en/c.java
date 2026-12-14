package com.google.android.libraries.navigation.internal.en;

import com.google.android.libraries.navigation.internal.ya.an;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class c extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f24021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private an f24024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private an f24027h;

    public c() {
        com.google.android.libraries.navigation.internal.ya.a aVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        this.f24024e = aVar;
        this.f24027h = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.en.n
    public final p a() {
        String str;
        if (this.f24021b != 15 || (str = this.f24022c) == null) {
            throw new IllegalStateException();
        }
        return new d(str, this.f24020a, this.f24023d, this.f24024e, this.f24025f, this.f24026g, this.f24027h);
    }

    @Override // com.google.android.libraries.navigation.internal.en.n
    public final void b(String str) {
        Objects.requireNonNull(str);
        this.f24022c = str;
    }

    @Override // com.google.android.libraries.navigation.internal.en.n
    public final void c(int i7) {
        this.f24024e = an.i(Integer.valueOf(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.en.n
    public final void d(int i7) {
        this.f24023d = i7;
        this.f24021b = (byte) (this.f24021b | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.en.n
    public final void e(o oVar) {
        this.f24027h = an.i(oVar);
    }

    @Override // com.google.android.libraries.navigation.internal.en.n
    public final void f(boolean z6) {
        this.f24026g = z6;
        this.f24021b = (byte) (this.f24021b | 8);
    }

    @Override // com.google.android.libraries.navigation.internal.en.n
    public final void g(boolean z6) {
        this.f24025f = z6;
        this.f24021b = (byte) (this.f24021b | 4);
    }
}
