package com.mapbox.maps.renderer;

import android.os.Handler;
import androidx.annotation.WorkerThread;
import androidx.core.os.HandlerCompat;
import com.mapbox.maps.MapboxLogger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0001\u0018\u0000 ,2\u00020\u0001:\u0001,B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0006\u0010\u001f\u001a\u00020\u001eJ\b\u0010 \u001a\u00020\u001eH\u0002J\u0006\u0010!\u001a\u00020\u001eJ\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0006\u0010$\u001a\u00020\u001eJ\u0018\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u000f2\b\b\u0002\u0010'\u001a\u00020#J\u000e\u0010(\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u0006J\u000e\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u0006J\u0010\u0010+\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u000fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001c¨\u0006-"}, d2 = {"Lcom/mapbox/maps/renderer/FpsManager;", "", "handler", "Landroid/os/Handler;", "(Landroid/os/Handler;)V", "choreographerSkips", "", "choreographerTicks", "fpsChangedListener", "Lcom/mapbox/maps/renderer/OnFpsChangedListener;", "getFpsChangedListener$sdk_publicRelease", "()Lcom/mapbox/maps/renderer/OnFpsChangedListener;", "setFpsChangedListener$sdk_publicRelease", "(Lcom/mapbox/maps/renderer/OnFpsChangedListener;)V", "frameRenderTimeAccumulatedNs", "", "preRenderTimeNs", "previousDrawnFrameIndex", "previousFrameTimeNs", "screenRefreshPeriodNs", "screenRefreshRate", "<set-?>", "skippedNow", "getSkippedNow", "()I", "userRefreshRate", "userToScreenRefreshRateRatio", "", "Ljava/lang/Double;", "calculateFpsAndReset", "", "destroy", "onRenderingPaused", "onSurfaceDestroyed", "performPacing", "", "postRender", "preRender", "frameTimeNs", "recorderStarted", "setScreenRefreshRate", "setUserRefreshRate", "refreshRate", "updateFrameStats", "Companion", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@WorkerThread
public final class FpsManager {
    private static final boolean LOG_STATISTICS = false;
    private static final int SCREEN_METRICS_NOT_DEFINED = -1;

    @NotNull
    private static final String TAG = "Mbgl-FpsManager";
    private static final int USER_DEFINED_REFRESH_RATE_NOT_SET = -1;
    public static final int VSYNC_COUNT_TILL_IDLE = 3;
    private int choreographerSkips;
    private int choreographerTicks;

    @Nullable
    private OnFpsChangedListener fpsChangedListener;
    private long frameRenderTimeAccumulatedNs;

    @NotNull
    private final Handler handler;
    private long preRenderTimeNs;
    private int previousDrawnFrameIndex;
    private long previousFrameTimeNs;
    private long screenRefreshPeriodNs;
    private int screenRefreshRate;
    private int skippedNow;
    private int userRefreshRate;

    @Nullable
    private Double userToScreenRefreshRateRatio;

    @NotNull
    private static final Object fpsManagerToken = new Object();
    private static final long ONE_SECOND_NS = (long) Math.pow(10.0d, 9.0d);
    private static final long ONE_MILLISECOND_NS = (long) Math.pow(10.0d, 6.0d);

    public FpsManager(@NotNull Handler handler) {
        Intrinsics.j(handler, "handler");
        this.handler = handler;
        this.userRefreshRate = -1;
        this.screenRefreshRate = -1;
        this.screenRefreshPeriodNs = -1L;
        this.previousFrameTimeNs = -1L;
        this.preRenderTimeNs = -1L;
    }

    private final void calculateFpsAndReset() {
        int i7 = this.choreographerTicks;
        if (i7 == 0) {
            return;
        }
        OnFpsChangedListener onFpsChangedListener = this.fpsChangedListener;
        if (onFpsChangedListener != null) {
            double d7 = (1.0d - (((double) this.choreographerSkips) / ((double) i7))) * ((double) this.screenRefreshRate);
            onFpsChangedListener.onFpsChanged(d7);
            int i8 = this.choreographerTicks;
            int i9 = this.choreographerSkips;
            if (i8 == i9) {
                MapboxLogger.logI(TAG, "VSYNC based FPS is " + d7 + ", missed " + this.choreographerSkips + " out of " + this.choreographerTicks + " VSYNC pulses");
            } else {
                double d8 = this.frameRenderTimeAccumulatedNs / ((double) (i8 - i9));
                StringBuilder sb = new StringBuilder();
                sb.append("VSYNC based FPS is ");
                sb.append(d7);
                sb.append(", average core rendering time is ");
                sb.append(d8 / ONE_MILLISECOND_NS);
                sb.append(" ms (or ");
                StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf((this.screenRefreshPeriodNs / d8) * ((double) this.screenRefreshRate))}, 1));
                Intrinsics.i(str, "java.lang.String.format(format, *args)");
                sb.append(str);
                sb.append(" FPS), missed ");
                sb.append(this.choreographerSkips);
                sb.append(" out of ");
                sb.append(this.choreographerTicks);
                sb.append(" VSYNC pulses");
                MapboxLogger.logI(TAG, sb.toString());
            }
        }
        this.previousDrawnFrameIndex = 0;
        this.frameRenderTimeAccumulatedNs = 0L;
        this.choreographerTicks = 0;
        this.choreographerSkips = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRenderingPaused() {
        this.handler.removeCallbacksAndMessages(fpsManagerToken);
        calculateFpsAndReset();
        this.previousFrameTimeNs = -1L;
    }

    private final boolean performPacing(double userToScreenRefreshRateRatio) {
        int i7 = (int) (((double) this.choreographerTicks) * userToScreenRefreshRateRatio);
        if (i7 > this.previousDrawnFrameIndex) {
            this.previousDrawnFrameIndex = i7;
            return true;
        }
        this.choreographerSkips++;
        return false;
    }

    public static /* synthetic */ boolean preRender$default(FpsManager fpsManager, long j7, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        return fpsManager.preRender(j7, z6);
    }

    private final void updateFrameStats(long frameTimeNs) {
        this.preRenderTimeNs = System.nanoTime();
        this.skippedNow = 0;
        long j7 = this.previousFrameTimeNs;
        if (j7 != -1) {
            long j8 = frameTimeNs - j7;
            long j9 = this.screenRefreshPeriodNs;
            long j10 = ONE_MILLISECOND_NS;
            if (j8 > j9 + j10) {
                int i7 = (int) ((frameTimeNs - j7) / (j9 + j10));
                this.skippedNow = i7;
                this.choreographerSkips += i7;
            }
        }
        this.previousFrameTimeNs = frameTimeNs;
        this.choreographerTicks += this.skippedNow + 1;
    }

    public final void destroy() {
        this.handler.removeCallbacksAndMessages(fpsManagerToken);
        this.fpsChangedListener = null;
    }

    @Nullable
    /* JADX INFO: renamed from: getFpsChangedListener$sdk_publicRelease, reason: from getter */
    public final OnFpsChangedListener getFpsChangedListener() {
        return this.fpsChangedListener;
    }

    public final int getSkippedNow() {
        return this.skippedNow;
    }

    public final void onSurfaceDestroyed() {
        onRenderingPaused();
    }

    public final void postRender() {
        this.frameRenderTimeAccumulatedNs += System.nanoTime() - this.preRenderTimeNs;
        if (this.choreographerTicks >= this.screenRefreshRate) {
            calculateFpsAndReset();
        } else {
            Handler handler = this.handler;
            long j7 = ((long) 3) * (this.screenRefreshPeriodNs / ONE_MILLISECOND_NS);
            Object obj = fpsManagerToken;
            Runnable runnable = new Runnable() { // from class: com.mapbox.maps.renderer.FpsManager$postRender$$inlined$postDelayed$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0.onRenderingPaused();
                }
            };
            if (obj == null) {
                handler.postDelayed(runnable, j7);
            } else {
                HandlerCompat.postDelayed(handler, runnable, obj, j7);
            }
        }
        this.preRenderTimeNs = -1L;
    }

    public final boolean preRender(long frameTimeNs, boolean recorderStarted) {
        if (this.userToScreenRefreshRateRatio == null && this.fpsChangedListener == null && !recorderStarted) {
            return true;
        }
        this.handler.removeCallbacksAndMessages(fpsManagerToken);
        updateFrameStats(frameTimeNs);
        Double d7 = this.userToScreenRefreshRateRatio;
        if (d7 == null) {
            return true;
        }
        return performPacing(d7.doubleValue());
    }

    public final void setFpsChangedListener$sdk_publicRelease(@Nullable OnFpsChangedListener onFpsChangedListener) {
        this.fpsChangedListener = onFpsChangedListener;
    }

    public final void setScreenRefreshRate(int screenRefreshRate) {
        if (this.screenRefreshRate == screenRefreshRate) {
            return;
        }
        this.screenRefreshRate = screenRefreshRate;
        this.screenRefreshPeriodNs = ONE_SECOND_NS / ((long) screenRefreshRate);
        int i7 = this.userRefreshRate;
        if (i7 != -1) {
            Double dValueOf = Double.valueOf(kotlin.ranges.d.l(((double) i7) / ((double) screenRefreshRate), 0.0d, 1.0d));
            this.userToScreenRefreshRateRatio = dValueOf;
            MapboxLogger.logI(TAG, Intrinsics.s("User defined ratio is ", dValueOf));
        }
    }

    public final void setUserRefreshRate(int refreshRate) {
        if (this.userRefreshRate != refreshRate) {
            this.userRefreshRate = refreshRate;
            MapboxLogger.logI(TAG, Intrinsics.s("User set max FPS to ", Integer.valueOf(refreshRate)));
            int i7 = this.screenRefreshRate;
            if (i7 != -1) {
                Double dValueOf = Double.valueOf(kotlin.ranges.d.l(((double) this.userRefreshRate) / ((double) i7), 0.0d, 1.0d));
                this.userToScreenRefreshRateRatio = dValueOf;
                MapboxLogger.logI(TAG, Intrinsics.s("User defined ratio is ", dValueOf));
            }
        }
    }
}
