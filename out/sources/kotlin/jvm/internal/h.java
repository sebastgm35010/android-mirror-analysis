package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.LongIterator;

/* JADX INFO: loaded from: classes7.dex */
final class h extends LongIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f49153b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f49154f0;

    public h(long[] array) {
        Intrinsics.j(array, "array");
        this.f49153b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f49154f0 < this.f49153b.length;
    }

    @Override // kotlin.collections.LongIterator
    public long nextLong() {
        try {
            long[] jArr = this.f49153b;
            int i7 = this.f49154f0;
            this.f49154f0 = i7 + 1;
            return jArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f49154f0--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }
}
