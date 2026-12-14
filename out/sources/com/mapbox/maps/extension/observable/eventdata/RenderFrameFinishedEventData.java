package com.mapbox.maps.extension.observable.eventdata;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import com.mapbox.maps.extension.observable.model.RenderMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003JB\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/mapbox/maps/extension/observable/eventdata/RenderFrameFinishedEventData;", "", "begin", "", TtmlNode.END, "renderMode", "Lcom/mapbox/maps/extension/observable/model/RenderMode;", "needsRepaint", "", "placementChanged", "(JLjava/lang/Long;Lcom/mapbox/maps/extension/observable/model/RenderMode;ZZ)V", "getBegin", "()J", "getEnd", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNeedsRepaint", "()Z", "getPlacementChanged", "getRenderMode", "()Lcom/mapbox/maps/extension/observable/model/RenderMode;", "component1", "component2", "component3", "component4", "component5", "copy", "(JLjava/lang/Long;Lcom/mapbox/maps/extension/observable/model/RenderMode;ZZ)Lcom/mapbox/maps/extension/observable/eventdata/RenderFrameFinishedEventData;", "equals", "other", "hashCode", "", "toString", "", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RenderFrameFinishedEventData {

    @SerializedName("begin")
    private final long begin;

    @SerializedName(TtmlNode.END)
    @Nullable
    private final Long end;

    @SerializedName("needs-repaint")
    private final boolean needsRepaint;

    @SerializedName("placement-changed")
    private final boolean placementChanged;

    @SerializedName("render-mode")
    @NotNull
    private final RenderMode renderMode;

    public RenderFrameFinishedEventData(long j7, @Nullable Long l6, @NotNull RenderMode renderMode, boolean z6, boolean z7) {
        Intrinsics.j(renderMode, "renderMode");
        this.begin = j7;
        this.end = l6;
        this.renderMode = renderMode;
        this.needsRepaint = z6;
        this.placementChanged = z7;
    }

    public static /* synthetic */ RenderFrameFinishedEventData copy$default(RenderFrameFinishedEventData renderFrameFinishedEventData, long j7, Long l6, RenderMode renderMode, boolean z6, boolean z7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = renderFrameFinishedEventData.begin;
        }
        long j8 = j7;
        if ((i7 & 2) != 0) {
            l6 = renderFrameFinishedEventData.end;
        }
        Long l7 = l6;
        if ((i7 & 4) != 0) {
            renderMode = renderFrameFinishedEventData.renderMode;
        }
        RenderMode renderMode2 = renderMode;
        if ((i7 & 8) != 0) {
            z6 = renderFrameFinishedEventData.needsRepaint;
        }
        boolean z8 = z6;
        if ((i7 & 16) != 0) {
            z7 = renderFrameFinishedEventData.placementChanged;
        }
        return renderFrameFinishedEventData.copy(j8, l7, renderMode2, z8, z7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getBegin() {
        return this.begin;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getEnd() {
        return this.end;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RenderMode getRenderMode() {
        return this.renderMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getNeedsRepaint() {
        return this.needsRepaint;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getPlacementChanged() {
        return this.placementChanged;
    }

    @NotNull
    public final RenderFrameFinishedEventData copy(long begin, @Nullable Long end, @NotNull RenderMode renderMode, boolean needsRepaint, boolean placementChanged) {
        Intrinsics.j(renderMode, "renderMode");
        return new RenderFrameFinishedEventData(begin, end, renderMode, needsRepaint, placementChanged);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RenderFrameFinishedEventData)) {
            return false;
        }
        RenderFrameFinishedEventData renderFrameFinishedEventData = (RenderFrameFinishedEventData) other;
        return this.begin == renderFrameFinishedEventData.begin && Intrinsics.e(this.end, renderFrameFinishedEventData.end) && this.renderMode == renderFrameFinishedEventData.renderMode && this.needsRepaint == renderFrameFinishedEventData.needsRepaint && this.placementChanged == renderFrameFinishedEventData.placementChanged;
    }

    public final long getBegin() {
        return this.begin;
    }

    @Nullable
    public final Long getEnd() {
        return this.end;
    }

    public final boolean getNeedsRepaint() {
        return this.needsRepaint;
    }

    public final boolean getPlacementChanged() {
        return this.placementChanged;
    }

    @NotNull
    public final RenderMode getRenderMode() {
        return this.renderMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = Long.hashCode(this.begin) * 31;
        Long l6 = this.end;
        int iHashCode2 = (((iHashCode + (l6 == null ? 0 : l6.hashCode())) * 31) + this.renderMode.hashCode()) * 31;
        boolean z6 = this.needsRepaint;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int i7 = (iHashCode2 + r6) * 31;
        boolean z7 = this.placementChanged;
        return i7 + (z7 ? 1 : z7);
    }

    @NotNull
    public String toString() {
        return "RenderFrameFinishedEventData(begin=" + this.begin + ", end=" + this.end + ", renderMode=" + this.renderMode + ", needsRepaint=" + this.needsRepaint + ", placementChanged=" + this.placementChanged + ')';
    }
}
