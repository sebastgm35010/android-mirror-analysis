package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.IntIterator;

/* JADX INFO: loaded from: classes7.dex */
final class f extends IntIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f49149b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f49150f0;

    public f(int[] array) {
        Intrinsics.j(array, "array");
        this.f49149b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f49150f0 < this.f49149b.length;
    }

    @Override // kotlin.collections.IntIterator
    public int nextInt() {
        try {
            int[] iArr = this.f49149b;
            int i7 = this.f49150f0;
            this.f49150f0 = i7 + 1;
            return iArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f49150f0--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }
}
