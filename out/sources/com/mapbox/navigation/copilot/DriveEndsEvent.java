package com.mapbox.navigation.copilot;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/copilot/DriveEndsEvent;", "Lcom/mapbox/navigation/copilot/HistoryEvent;", "driveEnds", "Lcom/mapbox/navigation/copilot/DriveEnds;", "(Lcom/mapbox/navigation/copilot/DriveEnds;)V", "getDriveEnds", "()Lcom/mapbox/navigation/copilot/DriveEnds;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class DriveEndsEvent extends HistoryEvent {

    @NotNull
    private final DriveEnds driveEnds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DriveEndsEvent(@NotNull DriveEnds driveEnds) {
        super(HistoryEventsKt.DRIVE_ENDS_EVENT_NAME, driveEnds, null);
        Intrinsics.j(driveEnds, "driveEnds");
        this.driveEnds = driveEnds;
    }

    public static /* synthetic */ DriveEndsEvent copy$default(DriveEndsEvent driveEndsEvent, DriveEnds driveEnds, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            driveEnds = driveEndsEvent.driveEnds;
        }
        return driveEndsEvent.copy(driveEnds);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DriveEnds getDriveEnds() {
        return this.driveEnds;
    }

    @NotNull
    public final DriveEndsEvent copy(@NotNull DriveEnds driveEnds) {
        Intrinsics.j(driveEnds, "driveEnds");
        return new DriveEndsEvent(driveEnds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DriveEndsEvent) && Intrinsics.e(this.driveEnds, ((DriveEndsEvent) other).driveEnds);
    }

    @NotNull
    public final DriveEnds getDriveEnds() {
        return this.driveEnds;
    }

    public int hashCode() {
        return this.driveEnds.hashCode();
    }

    @NotNull
    public String toString() {
        return "DriveEndsEvent(driveEnds=" + this.driveEnds + ')';
    }
}
