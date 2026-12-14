package com.mapbox.maps.renderer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.maps.MapboxLogger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0013J\u0014\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u0016J&\u0010\u0017\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00162\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u0004J\u0006\u0010\u001d\u001a\u00020\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u00020\n8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/mapbox/maps/renderer/RenderHandlerThread;", "", "()V", "handler", "Landroid/os/Handler;", "getHandler$sdk_publicRelease", "()Landroid/os/Handler;", "setHandler$sdk_publicRelease", "(Landroid/os/Handler;)V", "handlerThread", "Landroid/os/HandlerThread;", "getHandlerThread$sdk_publicRelease$annotations", "getHandlerThread$sdk_publicRelease", "()Landroid/os/HandlerThread;", "isRunning", "", "isRunning$sdk_publicRelease", "()Z", "clearDefaultMessages", "", "post", "task", "Lkotlin/Function0;", "postDelayed", "delayMillis", "", "eventType", "Lcom/mapbox/maps/renderer/EventType;", TtmlNode.START, "stop", "Companion", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RenderHandlerThread {

    @NotNull
    private static final String HANDLE_THREAD_NAME = "MapboxRenderThread";

    @NotNull
    private static final String TAG = "Mbgl-MapboxRenderThread";

    @Nullable
    private Handler handler;

    @NotNull
    private final HandlerThread handlerThread = new HandlerThread(HANDLE_THREAD_NAME, -4);

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getHandlerThread$sdk_publicRelease$annotations() {
    }

    public static /* synthetic */ void postDelayed$default(RenderHandlerThread renderHandlerThread, Function0 function0, long j7, EventType eventType, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            eventType = EventType.DEFAULT;
        }
        renderHandlerThread.postDelayed(function0, j7, eventType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: postDelayed$lambda-1$lambda-0, reason: not valid java name */
    public static final void m1965postDelayed$lambda1$lambda0(Function0 tmp0) {
        Intrinsics.j(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public final void clearDefaultMessages() {
        Handler handler = this.handler;
        if (handler == null) {
            return;
        }
        handler.removeCallbacksAndMessages(EventType.DEFAULT);
    }

    @Nullable
    /* JADX INFO: renamed from: getHandler$sdk_publicRelease, reason: from getter */
    public final Handler getHandler() {
        return this.handler;
    }

    @NotNull
    /* JADX INFO: renamed from: getHandlerThread$sdk_publicRelease, reason: from getter */
    public final HandlerThread getHandlerThread() {
        return this.handlerThread;
    }

    public final boolean isRunning$sdk_publicRelease() {
        return this.handler != null && this.handlerThread.isAlive();
    }

    public final void post(@NotNull Function0<Unit> task) {
        Intrinsics.j(task, "task");
        postDelayed(task, 0L, EventType.DEFAULT);
    }

    public final void postDelayed(@NotNull final Function0<Unit> task, long delayMillis, @NotNull EventType eventType) {
        Boolean boolValueOf;
        Intrinsics.j(task, "task");
        Intrinsics.j(eventType, "eventType");
        Handler handler = this.handler;
        if (handler == null) {
            boolValueOf = null;
        } else {
            Message messageObtain = Message.obtain(handler, new Runnable() { // from class: com.mapbox.maps.renderer.e
                @Override // java.lang.Runnable
                public final void run() {
                    RenderHandlerThread.m1965postDelayed$lambda1$lambda0(task);
                }
            });
            messageObtain.obj = eventType;
            boolValueOf = Boolean.valueOf(handler.sendMessageDelayed(messageObtain, delayMillis));
        }
        if (boolValueOf == null) {
            MapboxLogger.logW(TAG, "Thread MapboxRenderThread was not started, ignoring event");
        }
    }

    public final void setHandler$sdk_publicRelease(@Nullable Handler handler) {
        this.handler = handler;
    }

    @NotNull
    public final Handler start() {
        this.handlerThread.start();
        Handler handler = new Handler(this.handlerThread.getLooper());
        setHandler$sdk_publicRelease(handler);
        return handler;
    }

    public final void stop() {
        this.handlerThread.quitSafely();
        this.handler = null;
    }
}
