package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class ApproximationBounds<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f52405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f52406b;

    public ApproximationBounds(Object obj, Object obj2) {
        this.f52405a = obj;
        this.f52406b = obj2;
    }

    public final Object a() {
        return this.f52405a;
    }

    public final Object b() {
        return this.f52406b;
    }

    public final Object c() {
        return this.f52405a;
    }

    public final Object d() {
        return this.f52406b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApproximationBounds)) {
            return false;
        }
        ApproximationBounds approximationBounds = (ApproximationBounds) obj;
        return Intrinsics.e(this.f52405a, approximationBounds.f52405a) && Intrinsics.e(this.f52406b, approximationBounds.f52406b);
    }

    public int hashCode() {
        Object obj = this.f52405a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f52406b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "ApproximationBounds(lower=" + this.f52405a + ", upper=" + this.f52406b + ')';
    }
}
