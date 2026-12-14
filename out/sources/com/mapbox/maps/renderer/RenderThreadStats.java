package com.mapbox.maps.renderer;

import androidx.annotation.RestrictTo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/mapbox/maps/renderer/RenderThreadStats;", "", "totalTime", "", "totalFrames", "totalDroppedFrames", "frameTimeList", "", "", "(JJJLjava/util/List;)V", "getFrameTimeList", "()Ljava/util/List;", "getTotalDroppedFrames", "()J", "getTotalFrames", "getTotalTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final /* data */ class RenderThreadStats {

    @NotNull
    private final List<Double> frameTimeList;
    private final long totalDroppedFrames;
    private final long totalFrames;
    private final long totalTime;

    public RenderThreadStats(long j7, long j8, long j9, @NotNull List<Double> frameTimeList) {
        Intrinsics.j(frameTimeList, "frameTimeList");
        this.totalTime = j7;
        this.totalFrames = j8;
        this.totalDroppedFrames = j9;
        this.frameTimeList = frameTimeList;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTotalTime() {
        return this.totalTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTotalFrames() {
        return this.totalFrames;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTotalDroppedFrames() {
        return this.totalDroppedFrames;
    }

    @NotNull
    public final List<Double> component4() {
        return this.frameTimeList;
    }

    @NotNull
    public final RenderThreadStats copy(long totalTime, long totalFrames, long totalDroppedFrames, @NotNull List<Double> frameTimeList) {
        Intrinsics.j(frameTimeList, "frameTimeList");
        return new RenderThreadStats(totalTime, totalFrames, totalDroppedFrames, frameTimeList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RenderThreadStats)) {
            return false;
        }
        RenderThreadStats renderThreadStats = (RenderThreadStats) other;
        return this.totalTime == renderThreadStats.totalTime && this.totalFrames == renderThreadStats.totalFrames && this.totalDroppedFrames == renderThreadStats.totalDroppedFrames && Intrinsics.e(this.frameTimeList, renderThreadStats.frameTimeList);
    }

    @NotNull
    public final List<Double> getFrameTimeList() {
        return this.frameTimeList;
    }

    public final long getTotalDroppedFrames() {
        return this.totalDroppedFrames;
    }

    public final long getTotalFrames() {
        return this.totalFrames;
    }

    public final long getTotalTime() {
        return this.totalTime;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.totalTime) * 31) + Long.hashCode(this.totalFrames)) * 31) + Long.hashCode(this.totalDroppedFrames)) * 31) + this.frameTimeList.hashCode();
    }

    @NotNull
    public String toString() {
        return "RenderThreadStats(totalTime=" + this.totalTime + ", totalFrames=" + this.totalFrames + ", totalDroppedFrames=" + this.totalDroppedFrames + ", frameTimeList=" + this.frameTimeList + ')';
    }
}
