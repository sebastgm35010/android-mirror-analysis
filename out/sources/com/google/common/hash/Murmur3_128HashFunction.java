package com.google.common.hash;

import com.google.common.primitives.UnsignedBytes;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class Murmur3_128HashFunction extends AbstractHashFunction implements Serializable {
    private static final long serialVersionUID = 0;
    private final int seed;
    static final HashFunction MURMUR3_128 = new Murmur3_128HashFunction(0);
    static final HashFunction GOOD_FAST_HASH_128 = new Murmur3_128HashFunction(Hashing.GOOD_FAST_HASH_SEED);

    private static final class Murmur3_128Hasher extends AbstractStreamingHasher {
        private static final long C1 = -8663945395140668459L;
        private static final long C2 = 5545529020109919103L;
        private static final int CHUNK_SIZE = 16;

        /* JADX INFO: renamed from: h1, reason: collision with root package name */
        private long f42894h1;

        /* JADX INFO: renamed from: h2, reason: collision with root package name */
        private long f42895h2;
        private int length;

        Murmur3_128Hasher(int i7) {
            super(16);
            long j7 = i7;
            this.f42894h1 = j7;
            this.f42895h2 = j7;
            this.length = 0;
        }

        private void bmix64(long j7, long j8) {
            long jMixK1 = mixK1(j7) ^ this.f42894h1;
            this.f42894h1 = jMixK1;
            long jRotateLeft = Long.rotateLeft(jMixK1, 27);
            long j9 = this.f42895h2;
            this.f42894h1 = ((jRotateLeft + j9) * 5) + 1390208809;
            long jMixK2 = mixK2(j8) ^ j9;
            this.f42895h2 = jMixK2;
            this.f42895h2 = ((Long.rotateLeft(jMixK2, 31) + this.f42894h1) * 5) + 944331445;
        }

        private static long fmix64(long j7) {
            long j8 = (j7 ^ (j7 >>> 33)) * (-49064778989728563L);
            long j9 = (j8 ^ (j8 >>> 33)) * (-4265267296055464877L);
            return j9 ^ (j9 >>> 33);
        }

        private static long mixK1(long j7) {
            return Long.rotateLeft(j7 * C1, 31) * C2;
        }

        private static long mixK2(long j7) {
            return Long.rotateLeft(j7 * C2, 33) * C1;
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected HashCode makeHash() {
            long j7 = this.f42894h1;
            int i7 = this.length;
            long j8 = j7 ^ ((long) i7);
            long j9 = this.f42895h2 ^ ((long) i7);
            long j10 = j8 + j9;
            this.f42894h1 = j10;
            this.f42895h2 = j9 + j10;
            this.f42894h1 = fmix64(j10);
            long jFmix64 = fmix64(this.f42895h2);
            long j11 = this.f42894h1 + jFmix64;
            this.f42894h1 = j11;
            this.f42895h2 = jFmix64 + j11;
            return HashCode.fromBytesNoCopy(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f42894h1).putLong(this.f42895h2).array());
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected void process(ByteBuffer byteBuffer) {
            bmix64(byteBuffer.getLong(), byteBuffer.getLong());
            this.length += 16;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.common.hash.AbstractStreamingHasher
        protected void processRemaining(ByteBuffer byteBuffer) {
            long j7;
            long j8;
            long j9;
            long j10;
            long j11;
            long j12;
            long j13;
            this.length += byteBuffer.remaining();
            long j14 = 0;
            switch (byteBuffer.remaining()) {
                case 1:
                    j7 = 0;
                    j13 = j7 ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                case 2:
                    j8 = 0;
                    j7 = j8 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j13 = j7 ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                case 3:
                    j9 = 0;
                    j8 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j9;
                    j7 = j8 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j13 = j7 ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                case 4:
                    j10 = 0;
                    j9 = j10 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(3))) << 24);
                    j8 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j9;
                    j7 = j8 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j13 = j7 ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                case 5:
                    j11 = 0;
                    j10 = j11 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(4))) << 32);
                    j9 = j10 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(3))) << 24);
                    j8 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j9;
                    j7 = j8 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j13 = j7 ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                case 6:
                    j12 = 0;
                    j11 = (((long) UnsignedBytes.toInt(byteBuffer.get(5))) << 40) ^ j12;
                    j10 = j11 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(4))) << 32);
                    j9 = j10 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(3))) << 24);
                    j8 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j9;
                    j7 = j8 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j13 = j7 ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                case 7:
                    j12 = ((long) UnsignedBytes.toInt(byteBuffer.get(6))) << 48;
                    j11 = (((long) UnsignedBytes.toInt(byteBuffer.get(5))) << 40) ^ j12;
                    j10 = j11 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(4))) << 32);
                    j9 = j10 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(3))) << 24);
                    j8 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j9;
                    j7 = j8 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j13 = j7 ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                case 8:
                    j13 = byteBuffer.getLong();
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                case 9:
                    j14 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j13 = byteBuffer.getLong();
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                case 10:
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j14 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j13 = byteBuffer.getLong();
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                case 11:
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j14 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j13 = byteBuffer.getLong();
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                case 12:
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(11))) << 24;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j14 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j13 = byteBuffer.getLong();
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                case 13:
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(12))) << 32;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(11))) << 24;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j14 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j13 = byteBuffer.getLong();
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                case 14:
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(13))) << 40;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(12))) << 32;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(11))) << 24;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j14 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j13 = byteBuffer.getLong();
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                case 15:
                    j14 = ((long) UnsignedBytes.toInt(byteBuffer.get(14))) << 48;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(13))) << 40;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(12))) << 32;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(11))) << 24;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j14 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j14 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j13 = byteBuffer.getLong();
                    this.f42894h1 = mixK1(j13) ^ this.f42894h1;
                    this.f42895h2 ^= mixK2(j14);
                    return;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
    }

    Murmur3_128HashFunction(int i7) {
        this.seed = i7;
    }

    @Override // com.google.common.hash.HashFunction
    public int bits() {
        return 128;
    }

    public boolean equals(@CheckForNull Object obj) {
        return (obj instanceof Murmur3_128HashFunction) && this.seed == ((Murmur3_128HashFunction) obj).seed;
    }

    public int hashCode() {
        return Murmur3_128HashFunction.class.hashCode() ^ this.seed;
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher newHasher() {
        return new Murmur3_128Hasher(this.seed);
    }

    public String toString() {
        int i7 = this.seed;
        StringBuilder sb = new StringBuilder(32);
        sb.append("Hashing.murmur3_128(");
        sb.append(i7);
        sb.append(")");
        return sb.toString();
    }
}
