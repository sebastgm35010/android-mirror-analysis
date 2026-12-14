package com.mapbox.maps.renderer;

import android.os.SystemClock;
import androidx.annotation.RestrictTo;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.maps.MapView;
import com.umeng.analytics.AnalyticsConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u000eR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mapbox/maps/renderer/RenderThreadRecorder;", "", "()V", "frameTimeList", "", "", "recording", "", "getRecording", "()Z", AnalyticsConfig.RTD_START_TIME, "", "totalDroppedFrames", "addFrameStats", "", "frameTime", "droppedFrames", "", "addFrameStats$sdk_publicRelease", TtmlNode.END, "Lcom/mapbox/maps/renderer/RenderThreadStats;", TtmlNode.START, "Companion", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class RenderThreadRecorder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final List<Double> frameTimeList;
    private long startTime;
    private long totalDroppedFrames;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/maps/renderer/RenderThreadRecorder$Companion;", "", "()V", "create", "Lcom/mapbox/maps/renderer/RenderThreadRecorder;", "mapView", "Lcom/mapbox/maps/MapView;", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RenderThreadRecorder create(@NotNull MapView mapView) {
            Intrinsics.j(mapView, "mapView");
            RenderThreadRecorder renderThreadRecorder = new RenderThreadRecorder(null);
            mapView.getMapController$sdk_publicRelease().getRenderer().getRenderThread$sdk_publicRelease().setRenderThreadRecorder$sdk_publicRelease(renderThreadRecorder);
            return renderThreadRecorder;
        }

        private Companion() {
        }
    }

    public /* synthetic */ RenderThreadRecorder(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void addFrameStats$sdk_publicRelease(double frameTime, int droppedFrames) {
        this.totalDroppedFrames += (long) droppedFrames;
        this.frameTimeList.add(Double.valueOf(frameTime));
    }

    @NotNull
    public final RenderThreadStats end() {
        if (this.startTime == 0) {
            throw new RuntimeException("RendererStatRecorder: start() was not called!");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.startTime;
        long size = this.frameTimeList.size();
        long j7 = this.totalDroppedFrames;
        RenderThreadStats renderThreadStats = new RenderThreadStats(jElapsedRealtime, size + j7, j7, CollectionsKt___CollectionsKt.S0(this.frameTimeList));
        this.startTime = 0L;
        this.totalDroppedFrames = 0L;
        this.frameTimeList.clear();
        return renderThreadStats;
    }

    public final boolean getRecording() {
        return this.startTime != 0;
    }

    public final void start() {
        if (this.startTime != 0) {
            throw new RuntimeException("RendererStatRecorder: end() was not called after previous start()!");
        }
        this.startTime = SystemClock.elapsedRealtime();
    }

    private RenderThreadRecorder() {
        this.frameTimeList = new ArrayList();
    }
}
