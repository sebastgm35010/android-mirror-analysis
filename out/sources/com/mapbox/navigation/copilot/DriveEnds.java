package com.mapbox.navigation.copilot;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/copilot/DriveEnds;", "Lcom/mapbox/navigation/copilot/EventDTO;", "type", "", "realDuration", "", "(Ljava/lang/String;J)V", "getRealDuration", "()J", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class DriveEnds implements EventDTO {
    private final long realDuration;

    @NotNull
    private final String type;

    public DriveEnds(@NotNull String type, long j7) {
        Intrinsics.j(type, "type");
        this.type = type;
        this.realDuration = j7;
    }

    public static /* synthetic */ DriveEnds copy$default(DriveEnds driveEnds, String str, long j7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = driveEnds.type;
        }
        if ((i7 & 2) != 0) {
            j7 = driveEnds.realDuration;
        }
        return driveEnds.copy(str, j7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getRealDuration() {
        return this.realDuration;
    }

    @NotNull
    public final DriveEnds copy(@NotNull String type, long realDuration) {
        Intrinsics.j(type, "type");
        return new DriveEnds(type, realDuration);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriveEnds)) {
            return false;
        }
        DriveEnds driveEnds = (DriveEnds) other;
        return Intrinsics.e(this.type, driveEnds.type) && this.realDuration == driveEnds.realDuration;
    }

    public final long getRealDuration() {
        return this.realDuration;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + Long.hashCode(this.realDuration);
    }

    @NotNull
    public String toString() {
        return "DriveEnds(type=" + this.type + ", realDuration=" + this.realDuration + ')';
    }
}
