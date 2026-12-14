package kotlin.ranges;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.UInt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
final class e implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f49227b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f49228f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final int f49229g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f49230h0;

    public /* synthetic */ e(int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, i8, i9);
    }

    public int f() {
        int i7 = this.f49230h0;
        if (i7 != this.f49227b) {
            this.f49230h0 = UInt.b(this.f49229g0 + i7);
        } else {
            if (!this.f49228f0) {
                throw new NoSuchElementException();
            }
            this.f49228f0 = false;
        }
        return i7;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f49228f0;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return UInt.a(f());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    private e(int i7, int i8, int i9) {
        this.f49227b = i8;
        boolean z6 = true;
        int iCompare = Integer.compare(i7 ^ Integer.MIN_VALUE, i8 ^ Integer.MIN_VALUE);
        if (i9 <= 0 ? iCompare < 0 : iCompare > 0) {
            z6 = false;
        }
        this.f49228f0 = z6;
        this.f49229g0 = UInt.b(i9);
        this.f49230h0 = this.f49228f0 ? i7 : i8;
    }
}
