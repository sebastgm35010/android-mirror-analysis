package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.ByteIterator;

/* JADX INFO: loaded from: classes7.dex */
final class b extends ByteIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f49141b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f49142f0;

    public b(byte[] array) {
        Intrinsics.j(array, "array");
        this.f49141b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f49142f0 < this.f49141b.length;
    }

    @Override // kotlin.collections.ByteIterator
    public byte nextByte() {
        try {
            byte[] bArr = this.f49141b;
            int i7 = this.f49142f0;
            this.f49142f0 = i7 + 1;
            return bArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f49142f0--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }
}
