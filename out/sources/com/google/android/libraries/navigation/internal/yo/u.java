package com.google.android.libraries.navigation.internal.yo;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class u extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MessageDigest f40563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f40564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f40565c;

    public u(MessageDigest messageDigest, int i7) {
        this.f40563a = messageDigest;
        this.f40564b = i7;
    }

    private final void i() {
        ar.l(!this.f40565c, "Cannot re-use a Hasher after calling hash() on it");
    }

    @Override // com.google.android.libraries.navigation.internal.yo.a
    protected final void b(byte b7) {
        i();
        this.f40563a.update(b7);
    }

    @Override // com.google.android.libraries.navigation.internal.yo.a
    protected final void e(byte[] bArr, int i7) {
        i();
        this.f40563a.update(bArr, 0, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.yo.n
    public final l n() {
        i();
        this.f40565c = true;
        if (this.f40564b == this.f40563a.getDigestLength()) {
            return new i(this.f40563a.digest());
        }
        MessageDigest messageDigest = this.f40563a;
        return new i(Arrays.copyOf(messageDigest.digest(), this.f40564b));
    }
}
