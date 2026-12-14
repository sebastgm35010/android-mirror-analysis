package com.google.android.libraries.navigation.internal.yo;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
final class x extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f40573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f40574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40575c;

    public x(int i7) {
        super(16, 16);
        this.f40573a = 0L;
        this.f40574b = 0L;
        this.f40575c = 0;
    }

    private static long k(long j7) {
        long j8 = (j7 ^ (j7 >>> 33)) * (-49064778989728563L);
        long j9 = (j8 ^ (j8 >>> 33)) * (-4265267296055464877L);
        return j9 ^ (j9 >>> 33);
    }

    private static long l(long j7) {
        return Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
    }

    private static long m(long j7) {
        return Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
    }

    @Override // com.google.android.libraries.navigation.internal.yo.g
    protected final l e() {
        long j7 = this.f40573a;
        long j8 = this.f40575c;
        long j9 = j7 ^ j8;
        long j10 = j8 ^ this.f40574b;
        long j11 = j9 + j10;
        this.f40573a = j11;
        long j12 = j10 + j11;
        this.f40574b = j12;
        long jK = k(j11);
        this.f40573a = jK;
        long jK2 = k(j12);
        long j13 = jK + jK2;
        this.f40573a = j13;
        this.f40574b = jK2 + j13;
        return new i(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f40573a).putLong(this.f40574b).array());
    }

    @Override // com.google.android.libraries.navigation.internal.yo.g
    protected final void i(ByteBuffer byteBuffer) {
        long j7 = byteBuffer.getLong();
        long j8 = byteBuffer.getLong();
        long jL = l(j7) ^ this.f40573a;
        this.f40573a = jL;
        long jRotateLeft = Long.rotateLeft(jL, 27);
        long j9 = this.f40574b;
        long j10 = ((jRotateLeft + j9) * 5) + 1390208809;
        this.f40573a = j10;
        long jM = m(j8) ^ j9;
        this.f40574b = jM;
        this.f40574b = ((Long.rotateLeft(jM, 31) + j10) * 5) + 944331445;
        this.f40575c += 16;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.libraries.navigation.internal.yo.g
    protected final void j(ByteBuffer byteBuffer) {
        long jA;
        long jA2;
        long jA3;
        long jA4;
        long jA5;
        long jA6;
        long jA7;
        this.f40575c += byteBuffer.remaining();
        long jA8 = 0;
        switch (byteBuffer.remaining()) {
            case 1:
                jA = 0;
                jA7 = jA ^ ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(0)));
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            case 2:
                jA2 = 0;
                jA = jA2 ^ (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(1))) << 8);
                jA7 = jA ^ ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(0)));
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            case 3:
                jA3 = 0;
                jA2 = (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(2))) << 16) ^ jA3;
                jA = jA2 ^ (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(1))) << 8);
                jA7 = jA ^ ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(0)));
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            case 4:
                jA4 = 0;
                jA3 = jA4 ^ (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(3))) << 24);
                jA2 = (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(2))) << 16) ^ jA3;
                jA = jA2 ^ (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(1))) << 8);
                jA7 = jA ^ ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(0)));
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            case 5:
                jA5 = 0;
                jA4 = jA5 ^ (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(4))) << 32);
                jA3 = jA4 ^ (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(3))) << 24);
                jA2 = (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(2))) << 16) ^ jA3;
                jA = jA2 ^ (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(1))) << 8);
                jA7 = jA ^ ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(0)));
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            case 6:
                jA6 = 0;
                jA5 = (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(5))) << 40) ^ jA6;
                jA4 = jA5 ^ (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(4))) << 32);
                jA3 = jA4 ^ (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(3))) << 24);
                jA2 = (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(2))) << 16) ^ jA3;
                jA = jA2 ^ (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(1))) << 8);
                jA7 = jA ^ ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(0)));
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            case 7:
                jA6 = ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(6))) << 48;
                jA5 = (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(5))) << 40) ^ jA6;
                jA4 = jA5 ^ (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(4))) << 32);
                jA3 = jA4 ^ (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(3))) << 24);
                jA2 = (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(2))) << 16) ^ jA3;
                jA = jA2 ^ (((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(1))) << 8);
                jA7 = jA ^ ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(0)));
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            case 8:
                jA7 = byteBuffer.getLong();
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            case 9:
                jA8 ^= (long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(8));
                jA7 = byteBuffer.getLong();
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            case 10:
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(9))) << 8;
                jA8 ^= (long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(8));
                jA7 = byteBuffer.getLong();
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            case 11:
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(10))) << 16;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(9))) << 8;
                jA8 ^= (long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(8));
                jA7 = byteBuffer.getLong();
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            case 12:
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(11))) << 24;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(10))) << 16;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(9))) << 8;
                jA8 ^= (long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(8));
                jA7 = byteBuffer.getLong();
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            case 13:
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(12))) << 32;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(11))) << 24;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(10))) << 16;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(9))) << 8;
                jA8 ^= (long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(8));
                jA7 = byteBuffer.getLong();
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            case 14:
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(13))) << 40;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(12))) << 32;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(11))) << 24;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(10))) << 16;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(9))) << 8;
                jA8 ^= (long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(8));
                jA7 = byteBuffer.getLong();
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            case 15:
                jA8 = ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(14))) << 48;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(13))) << 40;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(12))) << 32;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(11))) << 24;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(10))) << 16;
                jA8 ^= ((long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(9))) << 8;
                jA8 ^= (long) com.google.android.libraries.navigation.internal.za.m.a(byteBuffer.get(8));
                jA7 = byteBuffer.getLong();
                this.f40573a = l(jA7) ^ this.f40573a;
                this.f40574b ^= m(jA8);
                return;
            default:
                throw new AssertionError("Should never get here.");
        }
    }
}
