package com.mapbox.maps.renderer;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/mapbox/maps/renderer/RenderEvent;", "", "runnable", "Ljava/lang/Runnable;", "needRender", "", "eventType", "Lcom/mapbox/maps/renderer/EventType;", "(Ljava/lang/Runnable;ZLcom/mapbox/maps/renderer/EventType;)V", "getEventType", "()Lcom/mapbox/maps/renderer/EventType;", "getNeedRender", "()Z", "getRunnable", "()Ljava/lang/Runnable;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RenderEvent {

    @NotNull
    private final EventType eventType;
    private final boolean needRender;

    @Nullable
    private final Runnable runnable;

    public RenderEvent(@Nullable Runnable runnable, boolean z6, @NotNull EventType eventType) {
        Intrinsics.j(eventType, "eventType");
        this.runnable = runnable;
        this.needRender = z6;
        this.eventType = eventType;
    }

    public static /* synthetic */ RenderEvent copy$default(RenderEvent renderEvent, Runnable runnable, boolean z6, EventType eventType, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            runnable = renderEvent.runnable;
        }
        if ((i7 & 2) != 0) {
            z6 = renderEvent.needRender;
        }
        if ((i7 & 4) != 0) {
            eventType = renderEvent.eventType;
        }
        return renderEvent.copy(runnable, z6, eventType);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Runnable getRunnable() {
        return this.runnable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getNeedRender() {
        return this.needRender;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EventType getEventType() {
        return this.eventType;
    }

    @NotNull
    public final RenderEvent copy(@Nullable Runnable runnable, boolean needRender, @NotNull EventType eventType) {
        Intrinsics.j(eventType, "eventType");
        return new RenderEvent(runnable, needRender, eventType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RenderEvent)) {
            return false;
        }
        RenderEvent renderEvent = (RenderEvent) other;
        return Intrinsics.e(this.runnable, renderEvent.runnable) && this.needRender == renderEvent.needRender && this.eventType == renderEvent.eventType;
    }

    @NotNull
    public final EventType getEventType() {
        return this.eventType;
    }

    public final boolean getNeedRender() {
        return this.needRender;
    }

    @Nullable
    public final Runnable getRunnable() {
        return this.runnable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        Runnable runnable = this.runnable;
        int iHashCode = (runnable == null ? 0 : runnable.hashCode()) * 31;
        boolean z6 = this.needRender;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        return ((iHashCode + r6) * 31) + this.eventType.hashCode();
    }

    @NotNull
    public String toString() {
        return "RenderEvent(runnable=" + this.runnable + ", needRender=" + this.needRender + ", eventType=" + this.eventType + ')';
    }
}
