package com.mapbox.navigation.base.trip.model.eh;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/eh/EHorizonPosition;", "", "eHorizonGraphPosition", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPosition;", "eHorizon", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizon;", "eHorizonResultType", "", "(Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPosition;Lcom/mapbox/navigation/base/trip/model/eh/EHorizon;Ljava/lang/String;)V", "getEHorizon", "()Lcom/mapbox/navigation/base/trip/model/eh/EHorizon;", "getEHorizonGraphPosition", "()Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPosition;", "getEHorizonResultType", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EHorizonPosition {

    @NotNull
    private final EHorizon eHorizon;

    @NotNull
    private final EHorizonGraphPosition eHorizonGraphPosition;

    @NotNull
    private final String eHorizonResultType;

    public EHorizonPosition(@NotNull EHorizonGraphPosition eHorizonGraphPosition, @NotNull EHorizon eHorizon, @EHorizonResultType.Type @NotNull String eHorizonResultType) {
        Intrinsics.j(eHorizonGraphPosition, "eHorizonGraphPosition");
        Intrinsics.j(eHorizon, "eHorizon");
        Intrinsics.j(eHorizonResultType, "eHorizonResultType");
        this.eHorizonGraphPosition = eHorizonGraphPosition;
        this.eHorizon = eHorizon;
        this.eHorizonResultType = eHorizonResultType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(EHorizonPosition.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.eh.EHorizonPosition");
        }
        EHorizonPosition eHorizonPosition = (EHorizonPosition) other;
        return Intrinsics.e(this.eHorizonGraphPosition, eHorizonPosition.eHorizonGraphPosition) && Intrinsics.e(this.eHorizon, eHorizonPosition.eHorizon) && Intrinsics.e(this.eHorizonResultType, eHorizonPosition.eHorizonResultType);
    }

    @NotNull
    public final EHorizon getEHorizon() {
        return this.eHorizon;
    }

    @NotNull
    public final EHorizonGraphPosition getEHorizonGraphPosition() {
        return this.eHorizonGraphPosition;
    }

    @NotNull
    public final String getEHorizonResultType() {
        return this.eHorizonResultType;
    }

    public int hashCode() {
        return (((this.eHorizonGraphPosition.hashCode() * 31) + this.eHorizon.hashCode()) * 31) + this.eHorizonResultType.hashCode();
    }

    @NotNull
    public String toString() {
        return "EHorizonPosition(eHorizonGraphPosition=" + this.eHorizonGraphPosition + ", eHorizon=" + this.eHorizon + ", eHorizonResultType=" + this.eHorizonResultType + ')';
    }
}
