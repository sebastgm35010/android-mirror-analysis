package com.google.android.libraries.navigation.internal.gb;

import com.google.android.libraries.navigation.internal.kd.y;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Boolean f24622a = Boolean.FALSE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.kc.a f24623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f24624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f24625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y f24626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y f24627f;

    public a(com.google.android.libraries.navigation.internal.kc.a aVar, int i7, int i8, y yVar, y yVar2) {
        this.f24623b = aVar;
        this.f24624c = i7;
        this.f24625d = i8;
        this.f24626e = yVar;
        this.f24627f = yVar2;
    }

    public final synchronized void a() {
        try {
            if (!this.f24622a.booleanValue()) {
                this.f24622a = Boolean.TRUE;
            }
            this.f24623b.e(this.f24626e, this.f24624c);
            this.f24623b.e(this.f24626e, this.f24625d);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        if (this.f24622a.booleanValue()) {
            this.f24623b.e(this.f24627f, this.f24624c);
            this.f24623b.e(this.f24627f, this.f24625d);
        }
    }
}
