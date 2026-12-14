package kotlin.ranges;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
final class f implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f49231b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f49232f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final long f49233g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private long f49234h0;

    public /* synthetic */ f(long j7, long j8, long j9, DefaultConstructorMarker defaultConstructorMarker) {
        this(j7, j8, j9);
    }

    public long f() {
        long j7 = this.f49234h0;
        if (j7 != this.f49231b) {
            this.f49234h0 = ULong.b(this.f49233g0 + j7);
        } else {
            if (!this.f49232f0) {
                throw new NoSuchElementException();
            }
            this.f49232f0 = false;
        }
        return j7;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f49232f0;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return ULong.a(f());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    private f(long j7, long j8, long j9) {
        this.f49231b = j8;
        boolean z6 = true;
        if (j9 <= 0 ? Long.compare(j7 ^ Long.MIN_VALUE, j8 ^ Long.MIN_VALUE) < 0 : Long.compare(j7 ^ Long.MIN_VALUE, j8 ^ Long.MIN_VALUE) > 0) {
            z6 = false;
        }
        this.f49232f0 = z6;
        this.f49233g0 = ULong.b(j9);
        this.f49234h0 = this.f49232f0 ? j7 : j8;
    }
}
