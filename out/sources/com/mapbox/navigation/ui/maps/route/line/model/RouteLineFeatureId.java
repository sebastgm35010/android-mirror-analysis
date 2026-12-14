package com.mapbox.navigation.ui.maps.route.line.model;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0081@\u0018\u00002\u00020\u0001B\u0014\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0005R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u0004\u0018\u00010\u0003ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineFeatureId;", "", "featureId", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "equals", "", "other", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "id", "id-impl", "toString", "toString-impl", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@JvmInline
public final class RouteLineFeatureId {

    @Nullable
    private final String featureId;

    private /* synthetic */ RouteLineFeatureId(String str) {
        this.featureId = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ RouteLineFeatureId m2234boximpl(String str) {
        return new RouteLineFeatureId(str);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m2235constructorimpl(@Nullable String str) {
        return str;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2236equalsimpl(String str, Object obj) {
        return (obj instanceof RouteLineFeatureId) && Intrinsics.e(str, ((RouteLineFeatureId) obj).getFeatureId());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2237equalsimpl0(String str, String str2) {
        return Intrinsics.e(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2238hashCodeimpl(String str) {
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Nullable
    /* JADX INFO: renamed from: id-impl, reason: not valid java name */
    public static final String m2239idimpl(String str) {
        return str;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2240toStringimpl(String str) {
        return "RouteLineFeatureId(featureId=" + ((Object) str) + ')';
    }

    public boolean equals(Object obj) {
        return m2236equalsimpl(this.featureId, obj);
    }

    public int hashCode() {
        return m2238hashCodeimpl(this.featureId);
    }

    public String toString() {
        return m2240toStringimpl(this.featureId);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ String getFeatureId() {
        return this.featureId;
    }
}
