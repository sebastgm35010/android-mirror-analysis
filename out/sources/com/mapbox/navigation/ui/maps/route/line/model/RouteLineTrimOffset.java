package com.mapbox.navigation.ui.maps.route.line.model;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineTrimOffset;", "", "offset", "", "constructor-impl", "(D)D", "getOffset", "()D", "equals", "", "other", "equals-impl", "(DLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(D)I", "toString", "", "toString-impl", "(D)Ljava/lang/String;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@JvmInline
public final class RouteLineTrimOffset {
    private final double offset;

    private /* synthetic */ RouteLineTrimOffset(double d7) {
        this.offset = d7;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ RouteLineTrimOffset m2249boximpl(double d7) {
        return new RouteLineTrimOffset(d7);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static double m2250constructorimpl(double d7) {
        return d7;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2251equalsimpl(double d7, Object obj) {
        if (obj instanceof RouteLineTrimOffset) {
            return Intrinsics.e(Double.valueOf(d7), Double.valueOf(((RouteLineTrimOffset) obj).m2255unboximpl()));
        }
        return false;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2252equalsimpl0(double d7, double d8) {
        return Intrinsics.e(Double.valueOf(d7), Double.valueOf(d8));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2253hashCodeimpl(double d7) {
        return Double.hashCode(d7);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2254toStringimpl(double d7) {
        return "RouteLineTrimOffset(offset=" + d7 + ')';
    }

    public boolean equals(Object obj) {
        return m2251equalsimpl(this.offset, obj);
    }

    public final double getOffset() {
        return this.offset;
    }

    public int hashCode() {
        return m2253hashCodeimpl(this.offset);
    }

    public String toString() {
        return m2254toStringimpl(this.offset);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ double m2255unboximpl() {
        return this.offset;
    }
}
