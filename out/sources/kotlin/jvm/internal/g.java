package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
final class g implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f49151b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f49152f0;

    public g(Object[] array) {
        Intrinsics.j(array, "array");
        this.f49151b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f49152f0 < this.f49151b.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f49151b;
            int i7 = this.f49152f0;
            this.f49152f0 = i7 + 1;
            return objArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f49152f0--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
