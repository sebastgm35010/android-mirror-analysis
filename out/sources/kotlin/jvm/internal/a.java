package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.BooleanIterator;

/* JADX INFO: loaded from: classes7.dex */
final class a extends BooleanIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean[] f49139b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f49140f0;

    public a(boolean[] array) {
        Intrinsics.j(array, "array");
        this.f49139b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f49140f0 < this.f49139b.length;
    }

    @Override // kotlin.collections.BooleanIterator
    public boolean nextBoolean() {
        try {
            boolean[] zArr = this.f49139b;
            int i7 = this.f49140f0;
            this.f49140f0 = i7 + 1;
            return zArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f49140f0--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }
}
