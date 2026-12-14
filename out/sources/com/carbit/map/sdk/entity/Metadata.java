package com.carbit.map.sdk.entity;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/carbit/map/sdk/entity/Metadata;", "", "wheelchair_accessible", "", "(Z)V", "getWheelchair_accessible", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Metadata {
    private final boolean wheelchair_accessible;

    public Metadata(boolean z6) {
        this.wheelchair_accessible = z6;
    }

    public static /* synthetic */ Metadata copy$default(Metadata metadata, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = metadata.wheelchair_accessible;
        }
        return metadata.copy(z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getWheelchair_accessible() {
        return this.wheelchair_accessible;
    }

    @NotNull
    public final Metadata copy(boolean wheelchair_accessible) {
        return new Metadata(wheelchair_accessible);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Metadata) && this.wheelchair_accessible == ((Metadata) other).wheelchair_accessible;
    }

    public final boolean getWheelchair_accessible() {
        return this.wheelchair_accessible;
    }

    public int hashCode() {
        boolean z6 = this.wheelchair_accessible;
        if (z6) {
            return 1;
        }
        return z6 ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "Metadata(wheelchair_accessible=" + this.wheelchair_accessible + ')';
    }
}
