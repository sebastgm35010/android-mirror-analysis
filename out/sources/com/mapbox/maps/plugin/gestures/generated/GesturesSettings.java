package com.mapbox.maps.plugin.gestures.generated;

import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.plugin.ScrollMode;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\bA\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B³\u0001\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003¢\u0006\u0002\u0010\u0017J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0015HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\tHÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003Jµ\u0001\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0003HÆ\u0001J\u0013\u0010T\u001a\u00020\u00032\b\u0010U\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010V\u001a\u00020WHÖ\u0001J\t\u0010X\u001a\u00020YHÖ\u0001R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010\u001bR\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u0010\u001bR\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0019\"\u0004\b5\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u0010\u001bR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010\u001bR\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006Z"}, d2 = {"Lcom/mapbox/maps/plugin/gestures/generated/GesturesSettings;", "", "rotateEnabled", "", "pinchToZoomEnabled", "scrollEnabled", "simultaneousRotateAndPinchToZoomEnabled", "pitchEnabled", "scrollMode", "Lcom/mapbox/maps/plugin/ScrollMode;", "doubleTapToZoomInEnabled", "doubleTouchToZoomOutEnabled", "quickZoomEnabled", "focalPoint", "Lcom/mapbox/maps/ScreenCoordinate;", "pinchToZoomDecelerationEnabled", "rotateDecelerationEnabled", "scrollDecelerationEnabled", "increaseRotateThresholdWhenPinchingToZoom", "increasePinchToZoomThresholdWhenRotating", "zoomAnimationAmount", "", "pinchScrollEnabled", "(ZZZZZLcom/mapbox/maps/plugin/ScrollMode;ZZZLcom/mapbox/maps/ScreenCoordinate;ZZZZZFZ)V", "getDoubleTapToZoomInEnabled", "()Z", "setDoubleTapToZoomInEnabled", "(Z)V", "getDoubleTouchToZoomOutEnabled", "setDoubleTouchToZoomOutEnabled", "getFocalPoint", "()Lcom/mapbox/maps/ScreenCoordinate;", "setFocalPoint", "(Lcom/mapbox/maps/ScreenCoordinate;)V", "getIncreasePinchToZoomThresholdWhenRotating", "setIncreasePinchToZoomThresholdWhenRotating", "getIncreaseRotateThresholdWhenPinchingToZoom", "setIncreaseRotateThresholdWhenPinchingToZoom", "getPinchScrollEnabled", "setPinchScrollEnabled", "getPinchToZoomDecelerationEnabled", "setPinchToZoomDecelerationEnabled", "getPinchToZoomEnabled", "setPinchToZoomEnabled", "getPitchEnabled", "setPitchEnabled", "getQuickZoomEnabled", "setQuickZoomEnabled", "getRotateDecelerationEnabled", "setRotateDecelerationEnabled", "getRotateEnabled", "setRotateEnabled", "getScrollDecelerationEnabled", "setScrollDecelerationEnabled", "getScrollEnabled", "setScrollEnabled", "getScrollMode", "()Lcom/mapbox/maps/plugin/ScrollMode;", "setScrollMode", "(Lcom/mapbox/maps/plugin/ScrollMode;)V", "getSimultaneousRotateAndPinchToZoomEnabled", "setSimultaneousRotateAndPinchToZoomEnabled", "getZoomAnimationAmount", "()F", "setZoomAnimationAmount", "(F)V", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class GesturesSettings {
    private boolean doubleTapToZoomInEnabled;
    private boolean doubleTouchToZoomOutEnabled;

    @Nullable
    private ScreenCoordinate focalPoint;
    private boolean increasePinchToZoomThresholdWhenRotating;
    private boolean increaseRotateThresholdWhenPinchingToZoom;
    private boolean pinchScrollEnabled;
    private boolean pinchToZoomDecelerationEnabled;
    private boolean pinchToZoomEnabled;
    private boolean pitchEnabled;
    private boolean quickZoomEnabled;
    private boolean rotateDecelerationEnabled;
    private boolean rotateEnabled;
    private boolean scrollDecelerationEnabled;
    private boolean scrollEnabled;

    @NotNull
    private ScrollMode scrollMode;
    private boolean simultaneousRotateAndPinchToZoomEnabled;
    private float zoomAnimationAmount;

    @JvmOverloads
    public GesturesSettings() {
        this(false, false, false, false, false, null, false, false, false, null, false, false, false, false, false, 0.0f, false, 131071, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRotateEnabled() {
        return this.rotateEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ScreenCoordinate getFocalPoint() {
        return this.focalPoint;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getPinchToZoomDecelerationEnabled() {
        return this.pinchToZoomDecelerationEnabled;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getRotateDecelerationEnabled() {
        return this.rotateDecelerationEnabled;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getScrollDecelerationEnabled() {
        return this.scrollDecelerationEnabled;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIncreaseRotateThresholdWhenPinchingToZoom() {
        return this.increaseRotateThresholdWhenPinchingToZoom;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIncreasePinchToZoomThresholdWhenRotating() {
        return this.increasePinchToZoomThresholdWhenRotating;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final float getZoomAnimationAmount() {
        return this.zoomAnimationAmount;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getPinchScrollEnabled() {
        return this.pinchScrollEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPinchToZoomEnabled() {
        return this.pinchToZoomEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getScrollEnabled() {
        return this.scrollEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSimultaneousRotateAndPinchToZoomEnabled() {
        return this.simultaneousRotateAndPinchToZoomEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getPitchEnabled() {
        return this.pitchEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ScrollMode getScrollMode() {
        return this.scrollMode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getDoubleTapToZoomInEnabled() {
        return this.doubleTapToZoomInEnabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getDoubleTouchToZoomOutEnabled() {
        return this.doubleTouchToZoomOutEnabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getQuickZoomEnabled() {
        return this.quickZoomEnabled;
    }

    @NotNull
    public final GesturesSettings copy(boolean rotateEnabled, boolean pinchToZoomEnabled, boolean scrollEnabled, boolean simultaneousRotateAndPinchToZoomEnabled, boolean pitchEnabled, @NotNull ScrollMode scrollMode, boolean doubleTapToZoomInEnabled, boolean doubleTouchToZoomOutEnabled, boolean quickZoomEnabled, @Nullable ScreenCoordinate focalPoint, boolean pinchToZoomDecelerationEnabled, boolean rotateDecelerationEnabled, boolean scrollDecelerationEnabled, boolean increaseRotateThresholdWhenPinchingToZoom, boolean increasePinchToZoomThresholdWhenRotating, float zoomAnimationAmount, boolean pinchScrollEnabled) {
        Intrinsics.j(scrollMode, "scrollMode");
        return new GesturesSettings(rotateEnabled, pinchToZoomEnabled, scrollEnabled, simultaneousRotateAndPinchToZoomEnabled, pitchEnabled, scrollMode, doubleTapToZoomInEnabled, doubleTouchToZoomOutEnabled, quickZoomEnabled, focalPoint, pinchToZoomDecelerationEnabled, rotateDecelerationEnabled, scrollDecelerationEnabled, increaseRotateThresholdWhenPinchingToZoom, increasePinchToZoomThresholdWhenRotating, zoomAnimationAmount, pinchScrollEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GesturesSettings)) {
            return false;
        }
        GesturesSettings gesturesSettings = (GesturesSettings) other;
        return this.rotateEnabled == gesturesSettings.rotateEnabled && this.pinchToZoomEnabled == gesturesSettings.pinchToZoomEnabled && this.scrollEnabled == gesturesSettings.scrollEnabled && this.simultaneousRotateAndPinchToZoomEnabled == gesturesSettings.simultaneousRotateAndPinchToZoomEnabled && this.pitchEnabled == gesturesSettings.pitchEnabled && this.scrollMode == gesturesSettings.scrollMode && this.doubleTapToZoomInEnabled == gesturesSettings.doubleTapToZoomInEnabled && this.doubleTouchToZoomOutEnabled == gesturesSettings.doubleTouchToZoomOutEnabled && this.quickZoomEnabled == gesturesSettings.quickZoomEnabled && Intrinsics.e(this.focalPoint, gesturesSettings.focalPoint) && this.pinchToZoomDecelerationEnabled == gesturesSettings.pinchToZoomDecelerationEnabled && this.rotateDecelerationEnabled == gesturesSettings.rotateDecelerationEnabled && this.scrollDecelerationEnabled == gesturesSettings.scrollDecelerationEnabled && this.increaseRotateThresholdWhenPinchingToZoom == gesturesSettings.increaseRotateThresholdWhenPinchingToZoom && this.increasePinchToZoomThresholdWhenRotating == gesturesSettings.increasePinchToZoomThresholdWhenRotating && Intrinsics.e(Float.valueOf(this.zoomAnimationAmount), Float.valueOf(gesturesSettings.zoomAnimationAmount)) && this.pinchScrollEnabled == gesturesSettings.pinchScrollEnabled;
    }

    public final boolean getDoubleTapToZoomInEnabled() {
        return this.doubleTapToZoomInEnabled;
    }

    public final boolean getDoubleTouchToZoomOutEnabled() {
        return this.doubleTouchToZoomOutEnabled;
    }

    @Nullable
    public final ScreenCoordinate getFocalPoint() {
        return this.focalPoint;
    }

    public final boolean getIncreasePinchToZoomThresholdWhenRotating() {
        return this.increasePinchToZoomThresholdWhenRotating;
    }

    public final boolean getIncreaseRotateThresholdWhenPinchingToZoom() {
        return this.increaseRotateThresholdWhenPinchingToZoom;
    }

    public final boolean getPinchScrollEnabled() {
        return this.pinchScrollEnabled;
    }

    public final boolean getPinchToZoomDecelerationEnabled() {
        return this.pinchToZoomDecelerationEnabled;
    }

    public final boolean getPinchToZoomEnabled() {
        return this.pinchToZoomEnabled;
    }

    public final boolean getPitchEnabled() {
        return this.pitchEnabled;
    }

    public final boolean getQuickZoomEnabled() {
        return this.quickZoomEnabled;
    }

    public final boolean getRotateDecelerationEnabled() {
        return this.rotateDecelerationEnabled;
    }

    public final boolean getRotateEnabled() {
        return this.rotateEnabled;
    }

    public final boolean getScrollDecelerationEnabled() {
        return this.scrollDecelerationEnabled;
    }

    public final boolean getScrollEnabled() {
        return this.scrollEnabled;
    }

    @NotNull
    public final ScrollMode getScrollMode() {
        return this.scrollMode;
    }

    public final boolean getSimultaneousRotateAndPinchToZoomEnabled() {
        return this.simultaneousRotateAndPinchToZoomEnabled;
    }

    public final float getZoomAnimationAmount() {
        return this.zoomAnimationAmount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v33, types: [int] */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22, types: [int] */
    /* JADX WARN: Type inference failed for: r2v24, types: [int] */
    /* JADX WARN: Type inference failed for: r2v26, types: [int] */
    /* JADX WARN: Type inference failed for: r2v28, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    public int hashCode() {
        boolean z6 = this.rotateEnabled;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int i7 = r6 * 31;
        boolean z7 = this.pinchToZoomEnabled;
        ?? r7 = z7;
        if (z7) {
            r7 = 1;
        }
        int i8 = (i7 + r7) * 31;
        boolean z8 = this.scrollEnabled;
        ?? r8 = z8;
        if (z8) {
            r8 = 1;
        }
        int i9 = (i8 + r8) * 31;
        boolean z9 = this.simultaneousRotateAndPinchToZoomEnabled;
        ?? r9 = z9;
        if (z9) {
            r9 = 1;
        }
        int i10 = (i9 + r9) * 31;
        boolean z10 = this.pitchEnabled;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int iHashCode = (((i10 + r10) * 31) + this.scrollMode.hashCode()) * 31;
        boolean z11 = this.doubleTapToZoomInEnabled;
        ?? r11 = z11;
        if (z11) {
            r11 = 1;
        }
        int i11 = (iHashCode + r11) * 31;
        boolean z12 = this.doubleTouchToZoomOutEnabled;
        ?? r12 = z12;
        if (z12) {
            r12 = 1;
        }
        int i12 = (i11 + r12) * 31;
        boolean z13 = this.quickZoomEnabled;
        ?? r13 = z13;
        if (z13) {
            r13 = 1;
        }
        int i13 = (i12 + r13) * 31;
        ScreenCoordinate screenCoordinate = this.focalPoint;
        int iHashCode2 = (i13 + (screenCoordinate == null ? 0 : screenCoordinate.hashCode())) * 31;
        boolean z14 = this.pinchToZoomDecelerationEnabled;
        ?? r14 = z14;
        if (z14) {
            r14 = 1;
        }
        int i14 = (iHashCode2 + r14) * 31;
        boolean z15 = this.rotateDecelerationEnabled;
        ?? r15 = z15;
        if (z15) {
            r15 = 1;
        }
        int i15 = (i14 + r15) * 31;
        boolean z16 = this.scrollDecelerationEnabled;
        ?? r16 = z16;
        if (z16) {
            r16 = 1;
        }
        int i16 = (i15 + r16) * 31;
        boolean z17 = this.increaseRotateThresholdWhenPinchingToZoom;
        ?? r17 = z17;
        if (z17) {
            r17 = 1;
        }
        int i17 = (i16 + r17) * 31;
        boolean z18 = this.increasePinchToZoomThresholdWhenRotating;
        ?? r18 = z18;
        if (z18) {
            r18 = 1;
        }
        int iHashCode3 = (((i17 + r18) * 31) + Float.hashCode(this.zoomAnimationAmount)) * 31;
        boolean z19 = this.pinchScrollEnabled;
        return iHashCode3 + (z19 ? 1 : z19);
    }

    public final void setDoubleTapToZoomInEnabled(boolean z6) {
        this.doubleTapToZoomInEnabled = z6;
    }

    public final void setDoubleTouchToZoomOutEnabled(boolean z6) {
        this.doubleTouchToZoomOutEnabled = z6;
    }

    public final void setFocalPoint(@Nullable ScreenCoordinate screenCoordinate) {
        this.focalPoint = screenCoordinate;
    }

    public final void setIncreasePinchToZoomThresholdWhenRotating(boolean z6) {
        this.increasePinchToZoomThresholdWhenRotating = z6;
    }

    public final void setIncreaseRotateThresholdWhenPinchingToZoom(boolean z6) {
        this.increaseRotateThresholdWhenPinchingToZoom = z6;
    }

    public final void setPinchScrollEnabled(boolean z6) {
        this.pinchScrollEnabled = z6;
    }

    public final void setPinchToZoomDecelerationEnabled(boolean z6) {
        this.pinchToZoomDecelerationEnabled = z6;
    }

    public final void setPinchToZoomEnabled(boolean z6) {
        this.pinchToZoomEnabled = z6;
    }

    public final void setPitchEnabled(boolean z6) {
        this.pitchEnabled = z6;
    }

    public final void setQuickZoomEnabled(boolean z6) {
        this.quickZoomEnabled = z6;
    }

    public final void setRotateDecelerationEnabled(boolean z6) {
        this.rotateDecelerationEnabled = z6;
    }

    public final void setRotateEnabled(boolean z6) {
        this.rotateEnabled = z6;
    }

    public final void setScrollDecelerationEnabled(boolean z6) {
        this.scrollDecelerationEnabled = z6;
    }

    public final void setScrollEnabled(boolean z6) {
        this.scrollEnabled = z6;
    }

    public final void setScrollMode(@NotNull ScrollMode scrollMode) {
        Intrinsics.j(scrollMode, "<set-?>");
        this.scrollMode = scrollMode;
    }

    public final void setSimultaneousRotateAndPinchToZoomEnabled(boolean z6) {
        this.simultaneousRotateAndPinchToZoomEnabled = z6;
    }

    public final void setZoomAnimationAmount(float f7) {
        this.zoomAnimationAmount = f7;
    }

    @NotNull
    public String toString() {
        return "GesturesSettings(rotateEnabled=" + this.rotateEnabled + ", pinchToZoomEnabled=" + this.pinchToZoomEnabled + ", scrollEnabled=" + this.scrollEnabled + ", simultaneousRotateAndPinchToZoomEnabled=" + this.simultaneousRotateAndPinchToZoomEnabled + ", pitchEnabled=" + this.pitchEnabled + ", scrollMode=" + this.scrollMode + ", doubleTapToZoomInEnabled=" + this.doubleTapToZoomInEnabled + ", doubleTouchToZoomOutEnabled=" + this.doubleTouchToZoomOutEnabled + ", quickZoomEnabled=" + this.quickZoomEnabled + ", focalPoint=" + this.focalPoint + ", pinchToZoomDecelerationEnabled=" + this.pinchToZoomDecelerationEnabled + ", rotateDecelerationEnabled=" + this.rotateDecelerationEnabled + ", scrollDecelerationEnabled=" + this.scrollDecelerationEnabled + ", increaseRotateThresholdWhenPinchingToZoom=" + this.increaseRotateThresholdWhenPinchingToZoom + ", increasePinchToZoomThresholdWhenRotating=" + this.increasePinchToZoomThresholdWhenRotating + ", zoomAnimationAmount=" + this.zoomAnimationAmount + ", pinchScrollEnabled=" + this.pinchScrollEnabled + ')';
    }

    @JvmOverloads
    public GesturesSettings(boolean z6) {
        this(z6, false, false, false, false, null, false, false, false, null, false, false, false, false, false, 0.0f, false, 131070, null);
    }

    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7) {
        this(z6, z7, false, false, false, null, false, false, false, null, false, false, false, false, false, 0.0f, false, 131068, null);
    }

    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8) {
        this(z6, z7, z8, false, false, null, false, false, false, null, false, false, false, false, false, 0.0f, false, 131064, null);
    }

    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9) {
        this(z6, z7, z8, z9, false, null, false, false, false, null, false, false, false, false, false, 0.0f, false, 131056, null);
    }

    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this(z6, z7, z8, z9, z10, null, false, false, false, null, false, false, false, false, false, 0.0f, false, 131040, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, @NotNull ScrollMode scrollMode) {
        this(z6, z7, z8, z9, z10, scrollMode, false, false, false, null, false, false, false, false, false, 0.0f, false, 131008, null);
        Intrinsics.j(scrollMode, "scrollMode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, @NotNull ScrollMode scrollMode, boolean z11) {
        this(z6, z7, z8, z9, z10, scrollMode, z11, false, false, null, false, false, false, false, false, 0.0f, false, 130944, null);
        Intrinsics.j(scrollMode, "scrollMode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, @NotNull ScrollMode scrollMode, boolean z11, boolean z12) {
        this(z6, z7, z8, z9, z10, scrollMode, z11, z12, false, null, false, false, false, false, false, 0.0f, false, 130816, null);
        Intrinsics.j(scrollMode, "scrollMode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, @NotNull ScrollMode scrollMode, boolean z11, boolean z12, boolean z13) {
        this(z6, z7, z8, z9, z10, scrollMode, z11, z12, z13, null, false, false, false, false, false, 0.0f, false, 130560, null);
        Intrinsics.j(scrollMode, "scrollMode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, @NotNull ScrollMode scrollMode, boolean z11, boolean z12, boolean z13, @Nullable ScreenCoordinate screenCoordinate) {
        this(z6, z7, z8, z9, z10, scrollMode, z11, z12, z13, screenCoordinate, false, false, false, false, false, 0.0f, false, 130048, null);
        Intrinsics.j(scrollMode, "scrollMode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, @NotNull ScrollMode scrollMode, boolean z11, boolean z12, boolean z13, @Nullable ScreenCoordinate screenCoordinate, boolean z14) {
        this(z6, z7, z8, z9, z10, scrollMode, z11, z12, z13, screenCoordinate, z14, false, false, false, false, 0.0f, false, 129024, null);
        Intrinsics.j(scrollMode, "scrollMode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, @NotNull ScrollMode scrollMode, boolean z11, boolean z12, boolean z13, @Nullable ScreenCoordinate screenCoordinate, boolean z14, boolean z15) {
        this(z6, z7, z8, z9, z10, scrollMode, z11, z12, z13, screenCoordinate, z14, z15, false, false, false, 0.0f, false, 126976, null);
        Intrinsics.j(scrollMode, "scrollMode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, @NotNull ScrollMode scrollMode, boolean z11, boolean z12, boolean z13, @Nullable ScreenCoordinate screenCoordinate, boolean z14, boolean z15, boolean z16) {
        this(z6, z7, z8, z9, z10, scrollMode, z11, z12, z13, screenCoordinate, z14, z15, z16, false, false, 0.0f, false, 122880, null);
        Intrinsics.j(scrollMode, "scrollMode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, @NotNull ScrollMode scrollMode, boolean z11, boolean z12, boolean z13, @Nullable ScreenCoordinate screenCoordinate, boolean z14, boolean z15, boolean z16, boolean z17) {
        this(z6, z7, z8, z9, z10, scrollMode, z11, z12, z13, screenCoordinate, z14, z15, z16, z17, false, 0.0f, false, 114688, null);
        Intrinsics.j(scrollMode, "scrollMode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, @NotNull ScrollMode scrollMode, boolean z11, boolean z12, boolean z13, @Nullable ScreenCoordinate screenCoordinate, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        this(z6, z7, z8, z9, z10, scrollMode, z11, z12, z13, screenCoordinate, z14, z15, z16, z17, z18, 0.0f, false, 98304, null);
        Intrinsics.j(scrollMode, "scrollMode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, @NotNull ScrollMode scrollMode, boolean z11, boolean z12, boolean z13, @Nullable ScreenCoordinate screenCoordinate, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, float f7) {
        this(z6, z7, z8, z9, z10, scrollMode, z11, z12, z13, screenCoordinate, z14, z15, z16, z17, z18, f7, false, 65536, null);
        Intrinsics.j(scrollMode, "scrollMode");
    }

    @JvmOverloads
    public GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, @NotNull ScrollMode scrollMode, boolean z11, boolean z12, boolean z13, @Nullable ScreenCoordinate screenCoordinate, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, float f7, boolean z19) {
        Intrinsics.j(scrollMode, "scrollMode");
        this.rotateEnabled = z6;
        this.pinchToZoomEnabled = z7;
        this.scrollEnabled = z8;
        this.simultaneousRotateAndPinchToZoomEnabled = z9;
        this.pitchEnabled = z10;
        this.scrollMode = scrollMode;
        this.doubleTapToZoomInEnabled = z11;
        this.doubleTouchToZoomOutEnabled = z12;
        this.quickZoomEnabled = z13;
        this.focalPoint = screenCoordinate;
        this.pinchToZoomDecelerationEnabled = z14;
        this.rotateDecelerationEnabled = z15;
        this.scrollDecelerationEnabled = z16;
        this.increaseRotateThresholdWhenPinchingToZoom = z17;
        this.increasePinchToZoomThresholdWhenRotating = z18;
        this.zoomAnimationAmount = f7;
        this.pinchScrollEnabled = z19;
    }

    public /* synthetic */ GesturesSettings(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, ScrollMode scrollMode, boolean z11, boolean z12, boolean z13, ScreenCoordinate screenCoordinate, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, float f7, boolean z19, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? true : z6, (i7 & 2) != 0 ? true : z7, (i7 & 4) != 0 ? true : z8, (i7 & 8) != 0 ? true : z9, (i7 & 16) != 0 ? true : z10, (i7 & 32) != 0 ? ScrollMode.HORIZONTAL_AND_VERTICAL : scrollMode, (i7 & 64) != 0 ? true : z11, (i7 & 128) != 0 ? true : z12, (i7 & 256) != 0 ? true : z13, (i7 & 512) != 0 ? null : screenCoordinate, (i7 & 1024) != 0 ? true : z14, (i7 & 2048) != 0 ? true : z15, (i7 & 4096) != 0 ? true : z16, (i7 & 8192) != 0 ? true : z17, (i7 & 16384) != 0 ? true : z18, (i7 & 32768) != 0 ? 1.0f : f7, (i7 & 65536) != 0 ? true : z19);
    }
}
