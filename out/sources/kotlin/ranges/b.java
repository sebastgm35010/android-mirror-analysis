package kotlin.ranges;

/* JADX INFO: loaded from: classes7.dex */
final class b implements ClosedFloatingPointRange {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f49225b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final float f49226f0;

    public b(float f7, float f8) {
        this.f49225b = f7;
        this.f49226f0 = f8;
    }

    public boolean a(float f7) {
        return f7 >= this.f49225b && f7 <= this.f49226f0;
    }

    @Override // kotlin.ranges.ClosedRange
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float getEndInclusive() {
        return Float.valueOf(this.f49226f0);
    }

    @Override // kotlin.ranges.ClosedRange
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Float getStart() {
        return Float.valueOf(this.f49225b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return a(((Number) comparable).floatValue());
    }

    public boolean d() {
        return this.f49225b > this.f49226f0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            if (!d() || !((b) obj).d()) {
                b bVar = (b) obj;
                if (this.f49225b != bVar.f49225b || this.f49226f0 != bVar.f49226f0) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (d()) {
            return -1;
        }
        return (Float.hashCode(this.f49225b) * 31) + Float.hashCode(this.f49226f0);
    }

    public String toString() {
        return this.f49225b + ".." + this.f49226f0;
    }
}
