package com.mapbox.navigation.core;

import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/core/RoadGraphVersionInfo;", "", "dataset", "", WiseOpenHianalyticsData.UNION_VERSION, "(Ljava/lang/String;Ljava/lang/String;)V", "getDataset", "()Ljava/lang/String;", "getVersion", "equals", "", "other", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadGraphVersionInfo {

    @NotNull
    private final String dataset;

    @NotNull
    private final String version;

    public RoadGraphVersionInfo(@NotNull String dataset, @NotNull String version) {
        Intrinsics.j(dataset, "dataset");
        Intrinsics.j(version, "version");
        this.dataset = dataset;
        this.version = version;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoadGraphVersionInfo.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.RoadGraphVersionInfo");
        }
        RoadGraphVersionInfo roadGraphVersionInfo = (RoadGraphVersionInfo) other;
        return Intrinsics.e(this.dataset, roadGraphVersionInfo.dataset) && Intrinsics.e(this.version, roadGraphVersionInfo.version);
    }

    @NotNull
    public final String getDataset() {
        return this.dataset;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (this.dataset.hashCode() * 31) + this.version.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoadGraphVersionInfo(dataset='" + this.dataset + "', version='" + this.version + "')";
    }
}
