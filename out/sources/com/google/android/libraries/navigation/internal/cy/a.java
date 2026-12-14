package com.google.android.libraries.navigation.internal.cy;

import com.google.android.libraries.navigation.internal.yc.er;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class a extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private er f22281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f22282c;

    @Override // com.google.android.libraries.navigation.internal.cy.n
    public final o a() {
        er erVar;
        if (this.f22282c != 1 || (erVar = this.f22281b) == null) {
            throw new IllegalStateException();
        }
        return new b(this.f22280a, erVar);
    }

    @Override // com.google.android.libraries.navigation.internal.cy.n
    public final void b(er erVar) {
        Objects.requireNonNull(erVar);
        this.f22281b = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.n
    public final void c(int i7) {
        this.f22280a = i7;
        this.f22282c = (byte) 1;
    }
}
