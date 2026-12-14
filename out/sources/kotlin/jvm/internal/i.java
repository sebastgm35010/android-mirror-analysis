package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.ShortIterator;

/* JADX INFO: loaded from: classes7.dex */
final class i extends ShortIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final short[] f49155b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f49156f0;

    public i(short[] array) {
        Intrinsics.j(array, "array");
        this.f49155b = array;
    }

    @Override // kotlin.collections.ShortIterator
    public short f() {
        try {
            short[] sArr = this.f49155b;
            int i7 = this.f49156f0;
            this.f49156f0 = i7 + 1;
            return sArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f49156f0--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f49156f0 < this.f49155b.length;
    }
}
