package com.google.android.libraries.navigation.internal.bh;

import com.google.android.libraries.geo.mapcore.api.model.ak;
import com.google.android.libraries.geo.mapcore.api.model.z;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f20518a = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator f20519d = kotlin.comparisons.b.b(b.f20516a, c.f20517a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f20521c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ak f20522e;

    public e(int i7, double d7, ak polyline) {
        Intrinsics.j(polyline, "polyline");
        this.f20520b = i7;
        this.f20521c = d7;
        this.f20522e = polyline;
    }

    public final double a() {
        double d7 = this.f20521c;
        if (d7 < 0.0d) {
            return d7;
        }
        if (this.f20520b != this.f20522e.e() - 2) {
            return 0.0d;
        }
        return Math.max(0.0d, this.f20521c - ((double) this.f20522e.c(this.f20520b)));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compareTo(e other) {
        Intrinsics.j(other, "other");
        if (this.f20522e == other.f20522e) {
            return f20519d.compare(this, other);
        }
        throw new IllegalArgumentException("PolylinePosition.compareTo requires other position to be on same polyline instance");
    }

    public final e c() {
        if (a() < 0.0d) {
            ak akVar = this.f20522e;
            Intrinsics.j(akVar, "<this>");
            e eVarA = f20518a.a(akVar, 0, 0.0d);
            Intrinsics.g(eVarA);
            return eVarA;
        }
        if (a() <= 0.0d) {
            return this;
        }
        ak akVar2 = this.f20522e;
        Intrinsics.j(akVar2, "<this>");
        e eVarA2 = f20518a.a(akVar2, akVar2.e() - 1, 0.0d);
        Intrinsics.g(eVarA2);
        return eVarA2;
    }

    public final z d() {
        z zVarB = ((z) this.f20522e.p().get(this.f20520b)).B((z) this.f20522e.p().get(this.f20520b + 1), (float) (this.f20521c / ((double) this.f20522e.c(this.f20520b))));
        Intrinsics.i(zVarB, "interpolate(...)");
        return zVarB;
    }

    public final ak e(e end) {
        Intrinsics.j(end, "end");
        if (this.f20522e != end.f20522e) {
            throw new IllegalArgumentException("PolylinePosition.getPolylineBetweenPositions requires other position to be on same polyline instance");
        }
        List listQ = f.q(d());
        if (end.compareTo(this) <= 0) {
            ak akVarL = ak.l(listQ);
            Intrinsics.i(akVarL, "fromPoints(...)");
            return akVarL;
        }
        if (end.a() < 0.0d || a() > 0.0d) {
            listQ.add(end.d());
            ak akVarL2 = ak.l(listQ);
            Intrinsics.i(akVarL2, "fromPoints(...)");
            return akVarL2;
        }
        if (a() < 0.0d) {
            List listP = this.f20522e.p();
            Intrinsics.i(listP, "getVertices(...)");
            listQ.add(CollectionsKt___CollectionsKt.g0(listP));
        }
        int i7 = this.f20520b + 1;
        int i8 = end.f20520b;
        if (i7 <= i8) {
            while (true) {
                listQ.add(this.f20522e.p().get(i7));
                if (i7 == i8) {
                    break;
                }
                i7++;
            }
        }
        if (end.a() > 0.0d) {
            List listP2 = this.f20522e.p();
            Intrinsics.i(listP2, "getVertices(...)");
            listQ.add(CollectionsKt___CollectionsKt.r0(listP2));
        }
        z zVarD = end.d();
        if (!Intrinsics.e(zVarD, CollectionsKt___CollectionsKt.r0(listQ))) {
            listQ.add(zVarD);
        }
        ak akVarL3 = ak.l(listQ);
        Intrinsics.i(akVarL3, "fromPoints(...)");
        return akVarL3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f20522e == eVar.f20522e && this.f20520b == eVar.f20520b && this.f20521c == eVar.f20521c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f20520b), Double.valueOf(this.f20521c), Integer.valueOf(System.identityHashCode(this.f20522e)));
    }

    public final String toString() {
        return "PolylinePosition(routePolylineSegmentIndex=" + this.f20520b + ", routePolylineSegmentDistanceWu=" + this.f20521c + ")";
    }
}
