package kotlin.ranges;

/* JADX INFO: loaded from: classes7.dex */
final class a implements ClosedFloatingPointRange {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f49223b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final double f49224f0;

    public a(double d7, double d8) {
        this.f49223b = d7;
        this.f49224f0 = d8;
    }

    public boolean a(double d7) {
        return d7 >= this.f49223b && d7 <= this.f49224f0;
    }

    @Override // kotlin.ranges.ClosedRange
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Double getEndInclusive() {
        return Double.valueOf(this.f49224f0);
    }

    @Override // kotlin.ranges.ClosedRange
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Double getStart() {
        return Double.valueOf(this.f49223b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return a(((Number) comparable).doubleValue());
    }

    public boolean d() {
        return this.f49223b > this.f49224f0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!d() || !((a) obj).d()) {
                a aVar = (a) obj;
                if (this.f49223b != aVar.f49223b || this.f49224f0 != aVar.f49224f0) {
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
        return (Double.hashCode(this.f49223b) * 31) + Double.hashCode(this.f49224f0);
    }

    public String toString() {
        return this.f49223b + ".." + this.f49224f0;
    }
}
