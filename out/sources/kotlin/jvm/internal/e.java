package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.FloatIterator;

/* JADX INFO: loaded from: classes7.dex */
final class e extends FloatIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f49147b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f49148f0;

    public e(float[] array) {
        Intrinsics.j(array, "array");
        this.f49147b = array;
    }

    @Override // kotlin.collections.FloatIterator
    public float f() {
        try {
            float[] fArr = this.f49147b;
            int i7 = this.f49148f0;
            this.f49148f0 = i7 + 1;
            return fArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f49148f0--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f49148f0 < this.f49147b.length;
    }
}
