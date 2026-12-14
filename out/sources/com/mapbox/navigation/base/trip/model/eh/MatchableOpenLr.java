package com.mapbox.navigation.base.trip.model.eh;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/eh/MatchableOpenLr;", "", "roadObjectId", "", "openLRLocation", "openLRStandard", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOpenLRLocation", "()Ljava/lang/String;", "getOpenLRStandard", "getRoadObjectId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class MatchableOpenLr {

    @NotNull
    private final String openLRLocation;

    @NotNull
    private final String openLRStandard;

    @NotNull
    private final String roadObjectId;

    public MatchableOpenLr(@NotNull String roadObjectId, @NotNull String openLRLocation, @OpenLRStandard.Type @NotNull String openLRStandard) {
        Intrinsics.j(roadObjectId, "roadObjectId");
        Intrinsics.j(openLRLocation, "openLRLocation");
        Intrinsics.j(openLRStandard, "openLRStandard");
        this.roadObjectId = roadObjectId;
        this.openLRLocation = openLRLocation;
        this.openLRStandard = openLRStandard;
    }

    public static /* synthetic */ MatchableOpenLr copy$default(MatchableOpenLr matchableOpenLr, String str, String str2, String str3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = matchableOpenLr.roadObjectId;
        }
        if ((i7 & 2) != 0) {
            str2 = matchableOpenLr.openLRLocation;
        }
        if ((i7 & 4) != 0) {
            str3 = matchableOpenLr.openLRStandard;
        }
        return matchableOpenLr.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRoadObjectId() {
        return this.roadObjectId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOpenLRLocation() {
        return this.openLRLocation;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOpenLRStandard() {
        return this.openLRStandard;
    }

    @NotNull
    public final MatchableOpenLr copy(@NotNull String roadObjectId, @NotNull String openLRLocation, @OpenLRStandard.Type @NotNull String openLRStandard) {
        Intrinsics.j(roadObjectId, "roadObjectId");
        Intrinsics.j(openLRLocation, "openLRLocation");
        Intrinsics.j(openLRStandard, "openLRStandard");
        return new MatchableOpenLr(roadObjectId, openLRLocation, openLRStandard);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MatchableOpenLr)) {
            return false;
        }
        MatchableOpenLr matchableOpenLr = (MatchableOpenLr) other;
        return Intrinsics.e(this.roadObjectId, matchableOpenLr.roadObjectId) && Intrinsics.e(this.openLRLocation, matchableOpenLr.openLRLocation) && Intrinsics.e(this.openLRStandard, matchableOpenLr.openLRStandard);
    }

    @NotNull
    public final String getOpenLRLocation() {
        return this.openLRLocation;
    }

    @NotNull
    public final String getOpenLRStandard() {
        return this.openLRStandard;
    }

    @NotNull
    public final String getRoadObjectId() {
        return this.roadObjectId;
    }

    public int hashCode() {
        return (((this.roadObjectId.hashCode() * 31) + this.openLRLocation.hashCode()) * 31) + this.openLRStandard.hashCode();
    }

    @NotNull
    public String toString() {
        return "MatchableOpenLr(roadObjectId=" + this.roadObjectId + ", openLRLocation=" + this.openLRLocation + ", openLRStandard=" + this.openLRStandard + ')';
    }
}
