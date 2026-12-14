package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import com.mapbox.search.result.SearchAddress;
import java.io.Serializable;
import java.nio.ByteBuffer;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class SipHashFunction extends AbstractHashFunction implements Serializable {
    static final HashFunction SIP_HASH_24 = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f42897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f42898d;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final long f42899k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private final long f42900k1;

    private static final class SipHasher extends AbstractStreamingHasher {
        private static final int CHUNK_SIZE = 8;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f42901b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f42902c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f42903d;
        private long finalM;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        private long f42904v0;

        /* JADX INFO: renamed from: v1, reason: collision with root package name */
        private long f42905v1;

        /* JADX INFO: renamed from: v2, reason: collision with root package name */
        private long f42906v2;

        /* JADX INFO: renamed from: v3, reason: collision with root package name */
        private long f42907v3;

        SipHasher(int i7, int i8, long j7, long j8) {
            super(8);
            this.f42901b = 0L;
            this.finalM = 0L;
            this.f42902c = i7;
            this.f42903d = i8;
            this.f42904v0 = 8317987319222330741L ^ j7;
            this.f42905v1 = 7237128888997146477L ^ j8;
            this.f42906v2 = 7816392313619706465L ^ j7;
            this.f42907v3 = 8387220255154660723L ^ j8;
        }

        private void processM(long j7) {
            this.f42907v3 ^= j7;
            sipRound(this.f42902c);
            this.f42904v0 = j7 ^ this.f42904v0;
        }

        private void sipRound(int i7) {
            for (int i8 = 0; i8 < i7; i8++) {
                long j7 = this.f42904v0;
                long j8 = this.f42905v1;
                this.f42904v0 = j7 + j8;
                this.f42906v2 += this.f42907v3;
                this.f42905v1 = Long.rotateLeft(j8, 13);
                long jRotateLeft = Long.rotateLeft(this.f42907v3, 16);
                long j9 = this.f42905v1;
                long j10 = this.f42904v0;
                this.f42905v1 = j9 ^ j10;
                this.f42907v3 = jRotateLeft ^ this.f42906v2;
                long jRotateLeft2 = Long.rotateLeft(j10, 32);
                long j11 = this.f42906v2;
                long j12 = this.f42905v1;
                this.f42906v2 = j11 + j12;
                this.f42904v0 = jRotateLeft2 + this.f42907v3;
                this.f42905v1 = Long.rotateLeft(j12, 17);
                long jRotateLeft3 = Long.rotateLeft(this.f42907v3, 21);
                long j13 = this.f42905v1;
                long j14 = this.f42906v2;
                this.f42905v1 = j13 ^ j14;
                this.f42907v3 = jRotateLeft3 ^ this.f42904v0;
                this.f42906v2 = Long.rotateLeft(j14, 32);
            }
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected HashCode makeHash() {
            long j7 = this.finalM ^ (this.f42901b << 56);
            this.finalM = j7;
            processM(j7);
            this.f42906v2 ^= 255;
            sipRound(this.f42903d);
            return HashCode.fromLong(((this.f42904v0 ^ this.f42905v1) ^ this.f42906v2) ^ this.f42907v3);
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected void process(ByteBuffer byteBuffer) {
            this.f42901b += 8;
            processM(byteBuffer.getLong());
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected void processRemaining(ByteBuffer byteBuffer) {
            this.f42901b += (long) byteBuffer.remaining();
            int i7 = 0;
            while (byteBuffer.hasRemaining()) {
                this.finalM ^= (((long) byteBuffer.get()) & 255) << i7;
                i7 += 8;
            }
        }
    }

    SipHashFunction(int i7, int i8, long j7, long j8) {
        Preconditions.checkArgument(i7 > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", i7);
        Preconditions.checkArgument(i8 > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i8);
        this.f42897c = i7;
        this.f42898d = i8;
        this.f42899k0 = j7;
        this.f42900k1 = j8;
    }

    @Override // com.google.common.hash.HashFunction
    public int bits() {
        return 64;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof SipHashFunction)) {
            return false;
        }
        SipHashFunction sipHashFunction = (SipHashFunction) obj;
        return this.f42897c == sipHashFunction.f42897c && this.f42898d == sipHashFunction.f42898d && this.f42899k0 == sipHashFunction.f42899k0 && this.f42900k1 == sipHashFunction.f42900k1;
    }

    public int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ this.f42897c) ^ this.f42898d)) ^ this.f42899k0) ^ this.f42900k1);
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher newHasher() {
        return new SipHasher(this.f42897c, this.f42898d, this.f42899k0, this.f42900k1);
    }

    public String toString() {
        int i7 = this.f42897c;
        int i8 = this.f42898d;
        long j7 = this.f42899k0;
        long j8 = this.f42900k1;
        StringBuilder sb = new StringBuilder(81);
        sb.append("Hashing.sipHash");
        sb.append(i7);
        sb.append(i8);
        sb.append("(");
        sb.append(j7);
        sb.append(SearchAddress.SEPARATOR);
        sb.append(j8);
        sb.append(")");
        return sb.toString();
    }
}
