package com.mapbox.navigation.ui.maps.route.line.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0000J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/api/SourceIdAndDataId;", "", "sourceId", "", "dataId", "", "(Ljava/lang/String;I)V", "getDataId", "()I", "getSourceId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "isOutdatedBy", "toString", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final /* data */ class SourceIdAndDataId {
    private final int dataId;

    @NotNull
    private final String sourceId;

    public SourceIdAndDataId(@NotNull String sourceId, int i7) {
        Intrinsics.j(sourceId, "sourceId");
        this.sourceId = sourceId;
        this.dataId = i7;
    }

    public static /* synthetic */ SourceIdAndDataId copy$default(SourceIdAndDataId sourceIdAndDataId, String str, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = sourceIdAndDataId.sourceId;
        }
        if ((i8 & 2) != 0) {
            i7 = sourceIdAndDataId.dataId;
        }
        return sourceIdAndDataId.copy(str, i7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDataId() {
        return this.dataId;
    }

    @NotNull
    public final SourceIdAndDataId copy(@NotNull String sourceId, int dataId) {
        Intrinsics.j(sourceId, "sourceId");
        return new SourceIdAndDataId(sourceId, dataId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SourceIdAndDataId)) {
            return false;
        }
        SourceIdAndDataId sourceIdAndDataId = (SourceIdAndDataId) other;
        return Intrinsics.e(this.sourceId, sourceIdAndDataId.sourceId) && this.dataId == sourceIdAndDataId.dataId;
    }

    public final int getDataId() {
        return this.dataId;
    }

    @NotNull
    public final String getSourceId() {
        return this.sourceId;
    }

    public int hashCode() {
        return (this.sourceId.hashCode() * 31) + Integer.hashCode(this.dataId);
    }

    public final boolean isOutdatedBy(@NotNull SourceIdAndDataId other) {
        Intrinsics.j(other, "other");
        return Intrinsics.e(this.sourceId, other.sourceId) && this.dataId < other.dataId;
    }

    @NotNull
    public String toString() {
        return "SourceIdAndDataId(sourceId=" + this.sourceId + ", dataId=" + this.dataId + ')';
    }
}
