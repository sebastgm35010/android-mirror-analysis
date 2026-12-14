package com.google.android.libraries.navigation.internal.yo;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
final class ab extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f40534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f40535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f40536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f40537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f40538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f40539f;

    public ab(long j7, long j8) {
        super(8, 8);
        this.f40538e = 0L;
        this.f40539f = 0L;
        this.f40534a = 8317987319222330741L ^ j7;
        this.f40535b = 7237128888997146477L ^ j8;
        this.f40536c = j7 ^ 7816392313619706465L;
        this.f40537d = 8387220255154660723L ^ j8;
    }

    private final void k(long j7) {
        this.f40537d ^= j7;
        l(2);
        this.f40534a = j7 ^ this.f40534a;
    }

    private final void l(int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            long j7 = this.f40534a;
            long j8 = this.f40535b;
            long j9 = j7 + j8;
            this.f40534a = j9;
            long j10 = this.f40536c;
            long j11 = this.f40537d;
            long j12 = j10 + j11;
            this.f40536c = j12;
            long jRotateLeft = Long.rotateLeft(j8, 13);
            this.f40535b = jRotateLeft;
            long jRotateLeft2 = Long.rotateLeft(j11, 16);
            long j13 = jRotateLeft ^ j9;
            this.f40535b = j13;
            long j14 = jRotateLeft2 ^ j12;
            this.f40537d = j14;
            long j15 = j12 + j13;
            long jRotateLeft3 = Long.rotateLeft(j9, 32);
            this.f40536c = j15;
            long j16 = jRotateLeft3 + j14;
            this.f40534a = j16;
            long jRotateLeft4 = Long.rotateLeft(j13, 17);
            this.f40535b = jRotateLeft4;
            long jRotateLeft5 = Long.rotateLeft(j14, 21);
            this.f40535b = jRotateLeft4 ^ j15;
            this.f40537d = j16 ^ jRotateLeft5;
            this.f40536c = Long.rotateLeft(j15, 32);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yo.g
    protected final l e() {
        long j7 = this.f40539f ^ (this.f40538e << 56);
        this.f40539f = j7;
        k(j7);
        this.f40536c ^= 255;
        l(4);
        return new k(((this.f40534a ^ this.f40535b) ^ this.f40536c) ^ this.f40537d);
    }

    @Override // com.google.android.libraries.navigation.internal.yo.g
    protected final void i(ByteBuffer byteBuffer) {
        this.f40538e += 8;
        k(byteBuffer.getLong());
    }

    @Override // com.google.android.libraries.navigation.internal.yo.g
    protected final void j(ByteBuffer byteBuffer) {
        this.f40538e += (long) byteBuffer.remaining();
        int i7 = 0;
        while (byteBuffer.hasRemaining()) {
            this.f40539f ^= (((long) byteBuffer.get()) & 255) << i7;
            i7 += 8;
        }
    }
}
