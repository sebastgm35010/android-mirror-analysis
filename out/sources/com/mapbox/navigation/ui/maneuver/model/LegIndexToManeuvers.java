package com.mapbox.navigation.ui.maneuver.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/LegIndexToManeuvers;", "", "legIndex", "", "stepIndexToManeuvers", "", "Lcom/mapbox/navigation/ui/maneuver/model/StepIndexToManeuvers;", "(ILjava/util/List;)V", "getLegIndex", "()I", "getStepIndexToManeuvers", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class LegIndexToManeuvers {
    private final int legIndex;

    @NotNull
    private final List<StepIndexToManeuvers> stepIndexToManeuvers;

    public LegIndexToManeuvers(int i7, @NotNull List<StepIndexToManeuvers> stepIndexToManeuvers) {
        Intrinsics.j(stepIndexToManeuvers, "stepIndexToManeuvers");
        this.legIndex = i7;
        this.stepIndexToManeuvers = stepIndexToManeuvers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LegIndexToManeuvers copy$default(LegIndexToManeuvers legIndexToManeuvers, int i7, List list, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = legIndexToManeuvers.legIndex;
        }
        if ((i8 & 2) != 0) {
            list = legIndexToManeuvers.stepIndexToManeuvers;
        }
        return legIndexToManeuvers.copy(i7, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLegIndex() {
        return this.legIndex;
    }

    @NotNull
    public final List<StepIndexToManeuvers> component2() {
        return this.stepIndexToManeuvers;
    }

    @NotNull
    public final LegIndexToManeuvers copy(int legIndex, @NotNull List<StepIndexToManeuvers> stepIndexToManeuvers) {
        Intrinsics.j(stepIndexToManeuvers, "stepIndexToManeuvers");
        return new LegIndexToManeuvers(legIndex, stepIndexToManeuvers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegIndexToManeuvers)) {
            return false;
        }
        LegIndexToManeuvers legIndexToManeuvers = (LegIndexToManeuvers) other;
        return this.legIndex == legIndexToManeuvers.legIndex && Intrinsics.e(this.stepIndexToManeuvers, legIndexToManeuvers.stepIndexToManeuvers);
    }

    public final int getLegIndex() {
        return this.legIndex;
    }

    @NotNull
    public final List<StepIndexToManeuvers> getStepIndexToManeuvers() {
        return this.stepIndexToManeuvers;
    }

    public int hashCode() {
        return (Integer.hashCode(this.legIndex) * 31) + this.stepIndexToManeuvers.hashCode();
    }

    @NotNull
    public String toString() {
        return "LegIndexToManeuvers(legIndex=" + this.legIndex + ", stepIndexToManeuvers=" + this.stepIndexToManeuvers + ')';
    }
}
