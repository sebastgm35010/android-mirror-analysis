package com.google.android.libraries.navigation.internal.yo;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
abstract class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f40546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f40547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f40548c;

    protected g(int i7, int i8) {
        ar.a(i8 % i7 == 0);
        this.f40546a = ByteBuffer.allocate(i8 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f40547b = i8;
        this.f40548c = i7;
    }

    private final void k() {
        this.f40546a.flip();
        while (byteBuffer.remaining() >= this.f40548c) {
            i(this.f40546a);
        }
        this.f40546a.compact();
    }

    private final void l() {
        if (this.f40546a.remaining() < 8) {
            k();
        }
    }

    private final void m(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= this.f40546a.remaining()) {
            this.f40546a.put(byteBuffer);
            l();
            return;
        }
        int iPosition = this.f40547b - this.f40546a.position();
        for (int i7 = 0; i7 < iPosition; i7++) {
            this.f40546a.put(byteBuffer.get());
        }
        k();
        while (byteBuffer.remaining() >= this.f40548c) {
            i(byteBuffer);
        }
        this.f40546a.put(byteBuffer);
    }

    @Override // com.google.android.libraries.navigation.internal.yo.n
    public final void c(byte b7) {
        this.f40546a.put(b7);
        l();
    }

    @Override // com.google.android.libraries.navigation.internal.yo.c, com.google.android.libraries.navigation.internal.yo.n
    public final n d(byte[] bArr, int i7) {
        m(ByteBuffer.wrap(bArr, 0, i7).order(ByteOrder.LITTLE_ENDIAN));
        return this;
    }

    protected abstract l e();

    protected abstract void i(ByteBuffer byteBuffer);

    protected void j(ByteBuffer byteBuffer) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.n
    public final l n() {
        k();
        this.f40546a.flip();
        if (this.f40546a.remaining() > 0) {
            j(this.f40546a);
            ByteBuffer byteBuffer = this.f40546a;
            byteBuffer.position(byteBuffer.limit());
        }
        return e();
    }
}
