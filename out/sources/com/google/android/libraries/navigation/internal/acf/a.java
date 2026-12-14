package com.google.android.libraries.navigation.internal.acf;

import com.google.android.libraries.navigation.internal.adh.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ar f12488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f12489b = new d(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f12490c = new f();

    public a(ar arVar) {
        this.f12488a = arVar;
    }

    public final int a() {
        return this.f12490c.f12524b;
    }

    @Override // com.google.android.libraries.navigation.internal.acf.k
    public final void b() {
        super.b();
        this.f12489b.c();
        this.f12490c.c();
    }

    @Override // com.google.android.libraries.navigation.internal.acf.k
    protected final void c(int i7, int i8, int i9) {
        if (i7 == 1) {
            this.f12490c.f(i8, i9);
        } else if (i7 == 2) {
            this.f12489b.d(0, i8, i9);
        } else {
            if (i7 != 3) {
                return;
            }
            this.f12489b.d(1, i8, i9);
        }
    }
}
