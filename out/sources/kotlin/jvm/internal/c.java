package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.CharIterator;

/* JADX INFO: loaded from: classes7.dex */
final class c extends CharIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f49143b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f49144f0;

    public c(char[] array) {
        Intrinsics.j(array, "array");
        this.f49143b = array;
    }

    @Override // kotlin.collections.CharIterator
    public char f() {
        try {
            char[] cArr = this.f49143b;
            int i7 = this.f49144f0;
            this.f49144f0 = i7 + 1;
            return cArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f49144f0--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f49144f0 < this.f49143b.length;
    }
}
