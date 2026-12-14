package com.mapbox.navigation.ui.speedlimit.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006\""}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/model/ViewConstraints;", "", "startId", "", "startSide", "endId", "endSide", "viewId", "anchor", "shouldConnect", "", "(IIIIIIZ)V", "getAnchor", "()I", "getEndId", "getEndSide", "getShouldConnect", "()Z", "getStartId", "getStartSide", "getViewId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ViewConstraints {
    private final int anchor;
    private final int endId;
    private final int endSide;
    private final boolean shouldConnect;
    private final int startId;
    private final int startSide;
    private final int viewId;

    public ViewConstraints() {
        this(0, 0, 0, 0, 0, 0, false, 127, null);
    }

    public static /* synthetic */ ViewConstraints copy$default(ViewConstraints viewConstraints, int i7, int i8, int i9, int i10, int i11, int i12, boolean z6, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i7 = viewConstraints.startId;
        }
        if ((i13 & 2) != 0) {
            i8 = viewConstraints.startSide;
        }
        int i14 = i8;
        if ((i13 & 4) != 0) {
            i9 = viewConstraints.endId;
        }
        int i15 = i9;
        if ((i13 & 8) != 0) {
            i10 = viewConstraints.endSide;
        }
        int i16 = i10;
        if ((i13 & 16) != 0) {
            i11 = viewConstraints.viewId;
        }
        int i17 = i11;
        if ((i13 & 32) != 0) {
            i12 = viewConstraints.anchor;
        }
        int i18 = i12;
        if ((i13 & 64) != 0) {
            z6 = viewConstraints.shouldConnect;
        }
        return viewConstraints.copy(i7, i14, i15, i16, i17, i18, z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStartId() {
        return this.startId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStartSide() {
        return this.startSide;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getEndId() {
        return this.endId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getEndSide() {
        return this.endSide;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getViewId() {
        return this.viewId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAnchor() {
        return this.anchor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShouldConnect() {
        return this.shouldConnect;
    }

    @NotNull
    public final ViewConstraints copy(int startId, int startSide, int endId, int endSide, int viewId, int anchor, boolean shouldConnect) {
        return new ViewConstraints(startId, startSide, endId, endSide, viewId, anchor, shouldConnect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewConstraints)) {
            return false;
        }
        ViewConstraints viewConstraints = (ViewConstraints) other;
        return this.startId == viewConstraints.startId && this.startSide == viewConstraints.startSide && this.endId == viewConstraints.endId && this.endSide == viewConstraints.endSide && this.viewId == viewConstraints.viewId && this.anchor == viewConstraints.anchor && this.shouldConnect == viewConstraints.shouldConnect;
    }

    public final int getAnchor() {
        return this.anchor;
    }

    public final int getEndId() {
        return this.endId;
    }

    public final int getEndSide() {
        return this.endSide;
    }

    public final boolean getShouldConnect() {
        return this.shouldConnect;
    }

    public final int getStartId() {
        return this.startId;
    }

    public final int getStartSide() {
        return this.startSide;
    }

    public final int getViewId() {
        return this.viewId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.startId) * 31) + Integer.hashCode(this.startSide)) * 31) + Integer.hashCode(this.endId)) * 31) + Integer.hashCode(this.endSide)) * 31) + Integer.hashCode(this.viewId)) * 31) + Integer.hashCode(this.anchor)) * 31;
        boolean z6 = this.shouldConnect;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        return iHashCode + r6;
    }

    @NotNull
    public String toString() {
        return "ViewConstraints(startId=" + this.startId + ", startSide=" + this.startSide + ", endId=" + this.endId + ", endSide=" + this.endSide + ", viewId=" + this.viewId + ", anchor=" + this.anchor + ", shouldConnect=" + this.shouldConnect + ')';
    }

    public ViewConstraints(int i7, int i8, int i9, int i10, int i11, int i12, boolean z6) {
        this.startId = i7;
        this.startSide = i8;
        this.endId = i9;
        this.endSide = i10;
        this.viewId = i11;
        this.anchor = i12;
        this.shouldConnect = z6;
    }

    public /* synthetic */ ViewConstraints(int i7, int i8, int i9, int i10, int i11, int i12, boolean z6, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i7, (i13 & 2) != 0 ? 0 : i8, (i13 & 4) != 0 ? 0 : i9, (i13 & 8) != 0 ? 0 : i10, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) == 0 ? i12 : 0, (i13 & 64) != 0 ? true : z6);
    }
}
