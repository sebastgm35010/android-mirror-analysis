package com.google.android.libraries.navigation.internal.yo;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f40544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f f40545b;

    public d(f fVar, int i7) {
        this.f40545b = fVar;
        this.f40544a = new e(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.yo.n
    public final void c(byte b7) throws IOException {
        this.f40544a.write(b7);
    }

    @Override // com.google.android.libraries.navigation.internal.yo.c, com.google.android.libraries.navigation.internal.yo.n
    public final n d(byte[] bArr, int i7) throws IOException {
        this.f40544a.write(bArr, 0, i7);
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.n
    public final l n() {
        e eVar = this.f40544a;
        return this.f40545b.d(eVar.b(), eVar.a());
    }
}
