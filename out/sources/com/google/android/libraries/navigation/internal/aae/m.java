package com.google.android.libraries.navigation.internal.aae;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.aef.af;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f6149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.u f6150c;

    public m(p pVar) {
        com.google.android.libraries.navigation.internal.aad.u uVar = com.google.android.libraries.navigation.internal.aad.u.f6120a;
        this.f6149b = pVar;
        this.f6150c = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h, com.google.android.libraries.navigation.internal.aae.n
    public final boolean e() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            return com.google.android.libraries.navigation.internal.aad.r.a(this.f6149b, ((m) obj).f6149b);
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h, com.google.android.libraries.navigation.internal.aae.n
    public final boolean f() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final int h() {
        return 62;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6149b});
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void i(DataOutputStream dataOutputStream) throws IOException {
        this.f6149b.o();
        this.f6150c.b(dataOutputStream, this.f6149b.d());
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void j(DataInputStream dataInputStream) throws IOException {
        this.f6149b.p((af) this.f6150c.a((dg) af.f16317a.H(7), dataInputStream));
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h
    public final String toString() {
        p pVar = this.f6149b;
        return "[" + m.class.getSimpleName() + "@" + String.valueOf(pVar) + "]";
    }
}
