package rx.internal.util.unsafe;

import rx.internal.util.SuppressAnimalSniffer;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes8.dex */
@SuppressAnimalSniffer
public abstract class ConcurrentSequencedCircularArrayQueue<E> extends ConcurrentCircularArrayQueue<E> {
    private static final long ARRAY_BASE;
    private static final int ELEMENT_SHIFT;
    protected final long[] sequenceBuffer;

    static {
        Unsafe unsafe = UnsafeAccess.UNSAFE;
        if (8 != unsafe.arrayIndexScale(long[].class)) {
            throw new IllegalStateException("Unexpected long[] element size");
        }
        int i7 = ConcurrentCircularArrayQueue.SPARSE_SHIFT;
        int i8 = i7 + 3;
        ELEMENT_SHIFT = i8;
        ARRAY_BASE = unsafe.arrayBaseOffset(long[].class) + (32 << (i8 - i7));
    }

    public ConcurrentSequencedCircularArrayQueue(int i7) {
        super(i7);
        int i8 = (int) (this.mask + 1);
        this.sequenceBuffer = new long[(i8 << ConcurrentCircularArrayQueue.SPARSE_SHIFT) + 64];
        for (long j7 = 0; j7 < i8; j7++) {
            soSequence(this.sequenceBuffer, calcSequenceOffset(j7), j7);
        }
    }

    protected final long calcSequenceOffset(long j7) {
        return ARRAY_BASE + ((j7 & this.mask) << ELEMENT_SHIFT);
    }

    protected final long lvSequence(long[] jArr, long j7) {
        return UnsafeAccess.UNSAFE.getLongVolatile(jArr, j7);
    }

    protected final void soSequence(long[] jArr, long j7, long j8) {
        UnsafeAccess.UNSAFE.putOrderedLong(jArr, j7, j8);
    }
}
