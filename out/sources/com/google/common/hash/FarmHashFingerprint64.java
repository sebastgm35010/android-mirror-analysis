package com.google.common.hash;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
final class FarmHashFingerprint64 extends AbstractNonStreamingHashFunction {
    static final HashFunction FARMHASH_FINGERPRINT_64 = new FarmHashFingerprint64();
    private static final long K0 = -4348849565147123417L;
    private static final long K1 = -5435081209227447693L;
    private static final long K2 = -7286425919675154353L;

    FarmHashFingerprint64() {
    }

    @VisibleForTesting
    static long fingerprint(byte[] bArr, int i7, int i8) {
        if (i8 <= 32) {
            return i8 <= 16 ? hashLength0to16(bArr, i7, i8) : hashLength17to32(bArr, i7, i8);
        }
        return i8 <= 64 ? hashLength33To64(bArr, i7, i8) : hashLength65Plus(bArr, i7, i8);
    }

    private static long hashLength0to16(byte[] bArr, int i7, int i8) {
        if (i8 >= 8) {
            long j7 = ((long) (i8 * 2)) + K2;
            long jLoad64 = LittleEndianByteArray.load64(bArr, i7) + K2;
            long jLoad65 = LittleEndianByteArray.load64(bArr, (i7 + i8) - 8);
            return hashLength16((Long.rotateRight(jLoad65, 37) * j7) + jLoad64, (Long.rotateRight(jLoad64, 25) + jLoad65) * j7, j7);
        }
        if (i8 >= 4) {
            return hashLength16(((long) i8) + ((((long) LittleEndianByteArray.load32(bArr, i7)) & 4294967295L) << 3), ((long) LittleEndianByteArray.load32(bArr, (i7 + i8) - 4)) & 4294967295L, ((long) (i8 * 2)) + K2);
        }
        if (i8 <= 0) {
            return K2;
        }
        return shiftMix((((long) ((bArr[i7] & 255) + ((bArr[(i8 >> 1) + i7] & 255) << 8))) * K2) ^ (((long) (i8 + ((bArr[i7 + (i8 - 1)] & 255) << 2))) * K0)) * K2;
    }

    private static long hashLength16(long j7, long j8, long j9) {
        long j10 = (j7 ^ j8) * j9;
        long j11 = ((j10 ^ (j10 >>> 47)) ^ j8) * j9;
        return (j11 ^ (j11 >>> 47)) * j9;
    }

    private static long hashLength17to32(byte[] bArr, int i7, int i8) {
        long j7 = ((long) (i8 * 2)) + K2;
        long jLoad64 = LittleEndianByteArray.load64(bArr, i7) * K1;
        long jLoad65 = LittleEndianByteArray.load64(bArr, i7 + 8);
        int i9 = i7 + i8;
        long jLoad66 = LittleEndianByteArray.load64(bArr, i9 - 8) * j7;
        return hashLength16((LittleEndianByteArray.load64(bArr, i9 - 16) * K2) + Long.rotateRight(jLoad64 + jLoad65, 43) + Long.rotateRight(jLoad66, 30), jLoad64 + Long.rotateRight(jLoad65 + K2, 18) + jLoad66, j7);
    }

    private static long hashLength33To64(byte[] bArr, int i7, int i8) {
        long j7 = ((long) (i8 * 2)) + K2;
        long jLoad64 = LittleEndianByteArray.load64(bArr, i7) * K2;
        long jLoad65 = LittleEndianByteArray.load64(bArr, i7 + 8);
        int i9 = i7 + i8;
        long jLoad66 = LittleEndianByteArray.load64(bArr, i9 - 8) * j7;
        long jRotateRight = Long.rotateRight(jLoad64 + jLoad65, 43) + Long.rotateRight(jLoad66, 30) + (LittleEndianByteArray.load64(bArr, i9 - 16) * K2);
        long jHashLength16 = hashLength16(jRotateRight, jLoad66 + Long.rotateRight(jLoad65 + K2, 18) + jLoad64, j7);
        long jLoad67 = LittleEndianByteArray.load64(bArr, i7 + 16) * j7;
        long jLoad68 = LittleEndianByteArray.load64(bArr, i7 + 24);
        long jLoad69 = (jRotateRight + LittleEndianByteArray.load64(bArr, i9 - 32)) * j7;
        return hashLength16(((jHashLength16 + LittleEndianByteArray.load64(bArr, i9 - 24)) * j7) + Long.rotateRight(jLoad67 + jLoad68, 43) + Long.rotateRight(jLoad69, 30), jLoad67 + Long.rotateRight(jLoad68 + jLoad64, 18) + jLoad69, j7);
    }

    private static long hashLength65Plus(byte[] bArr, int i7, int i8) {
        long jShiftMix = shiftMix(-7956866745689871395L) * K2;
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long jLoad64 = 95310865018149119L + LittleEndianByteArray.load64(bArr, i7);
        int i9 = i8 - 1;
        int i10 = i7 + ((i9 / 64) * 64);
        int i11 = i9 & 63;
        int i12 = i10 + i11;
        int i13 = i12 - 63;
        long j7 = 2480279821605975764L;
        int i14 = i7;
        while (true) {
            long jRotateRight = Long.rotateRight(jLoad64 + j7 + jArr[0] + LittleEndianByteArray.load64(bArr, i14 + 8), 37) * K1;
            long jRotateRight2 = Long.rotateRight(j7 + jArr[1] + LittleEndianByteArray.load64(bArr, i14 + 48), 42) * K1;
            long j8 = jRotateRight ^ jArr2[1];
            long jLoad65 = jRotateRight2 + jArr[0] + LittleEndianByteArray.load64(bArr, i14 + 40);
            long jRotateRight3 = Long.rotateRight(jShiftMix + jArr2[0], 33) * K1;
            weakHashLength32WithSeeds(bArr, i14, jArr[1] * K1, j8 + jArr2[0], jArr);
            weakHashLength32WithSeeds(bArr, i14 + 32, jRotateRight3 + jArr2[1], jLoad65 + LittleEndianByteArray.load64(bArr, i14 + 16), jArr2);
            i14 += 64;
            if (i14 == i10) {
                long j9 = ((j8 & 255) << 1) + K1;
                long j10 = jArr2[0] + ((long) i11);
                jArr2[0] = j10;
                long j11 = jArr[0] + j10;
                jArr[0] = j11;
                jArr2[0] = jArr2[0] + j11;
                long jRotateRight4 = Long.rotateRight(jRotateRight3 + jLoad65 + jArr[0] + LittleEndianByteArray.load64(bArr, i12 - 55), 37) * j9;
                long jRotateRight5 = Long.rotateRight(jLoad65 + jArr[1] + LittleEndianByteArray.load64(bArr, i12 - 15), 42) * j9;
                long j12 = jRotateRight4 ^ (jArr2[1] * 9);
                long jLoad66 = jRotateRight5 + (jArr[0] * 9) + LittleEndianByteArray.load64(bArr, i12 - 23);
                long jRotateRight6 = Long.rotateRight(j8 + jArr2[0], 33) * j9;
                weakHashLength32WithSeeds(bArr, i13, jArr[1] * j9, j12 + jArr2[0], jArr);
                weakHashLength32WithSeeds(bArr, i12 - 31, jRotateRight6 + jArr2[1], LittleEndianByteArray.load64(bArr, i12 - 47) + jLoad66, jArr2);
                return hashLength16(hashLength16(jArr[0], jArr2[0], j9) + (shiftMix(jLoad66) * K0) + j12, hashLength16(jArr[1], jArr2[1], j9) + jRotateRight6, j9);
            }
            jShiftMix = j8;
            j7 = jLoad65;
            jLoad64 = jRotateRight3;
        }
    }

    private static long shiftMix(long j7) {
        return j7 ^ (j7 >>> 47);
    }

    private static void weakHashLength32WithSeeds(byte[] bArr, int i7, long j7, long j8, long[] jArr) {
        long jLoad64 = LittleEndianByteArray.load64(bArr, i7);
        long jLoad65 = LittleEndianByteArray.load64(bArr, i7 + 8);
        long jLoad66 = LittleEndianByteArray.load64(bArr, i7 + 16);
        long jLoad67 = LittleEndianByteArray.load64(bArr, i7 + 24);
        long j9 = j7 + jLoad64;
        long j10 = jLoad65 + j9 + jLoad66;
        long jRotateRight = Long.rotateRight(j8 + j9 + jLoad67, 21) + Long.rotateRight(j10, 44);
        jArr[0] = j10 + jLoad67;
        jArr[1] = jRotateRight + j9;
    }

    @Override // com.google.common.hash.HashFunction
    public int bits() {
        return 64;
    }

    @Override // com.google.common.hash.AbstractNonStreamingHashFunction, com.google.common.hash.AbstractHashFunction, com.google.common.hash.HashFunction
    public HashCode hashBytes(byte[] bArr, int i7, int i8) {
        Preconditions.checkPositionIndexes(i7, i7 + i8, bArr.length);
        return HashCode.fromLong(fingerprint(bArr, i7, i8));
    }

    public String toString() {
        return "Hashing.farmHashFingerprint64()";
    }
}
