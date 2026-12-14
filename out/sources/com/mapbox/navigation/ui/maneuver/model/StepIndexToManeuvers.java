package com.mapbox.navigation.ui.maneuver.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/StepIndexToManeuvers;", "", "stepIndex", "", "maneuverList", "", "Lcom/mapbox/navigation/ui/maneuver/model/Maneuver;", "(ILjava/util/List;)V", "getManeuverList", "()Ljava/util/List;", "getStepIndex", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class StepIndexToManeuvers {

    @NotNull
    private final List<Maneuver> maneuverList;
    private final int stepIndex;

    public StepIndexToManeuvers(int i7, @NotNull List<Maneuver> maneuverList) {
        Intrinsics.j(maneuverList, "maneuverList");
        this.stepIndex = i7;
        this.maneuverList = maneuverList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StepIndexToManeuvers copy$default(StepIndexToManeuvers stepIndexToManeuvers, int i7, List list, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = stepIndexToManeuvers.stepIndex;
        }
        if ((i8 & 2) != 0) {
            list = stepIndexToManeuvers.maneuverList;
        }
        return stepIndexToManeuvers.copy(i7, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStepIndex() {
        return this.stepIndex;
    }

    @NotNull
    public final List<Maneuver> component2() {
        return this.maneuverList;
    }

    @NotNull
    public final StepIndexToManeuvers copy(int stepIndex, @NotNull List<Maneuver> maneuverList) {
        Intrinsics.j(maneuverList, "maneuverList");
        return new StepIndexToManeuvers(stepIndex, maneuverList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepIndexToManeuvers)) {
            return false;
        }
        StepIndexToManeuvers stepIndexToManeuvers = (StepIndexToManeuvers) other;
        return this.stepIndex == stepIndexToManeuvers.stepIndex && Intrinsics.e(this.maneuverList, stepIndexToManeuvers.maneuverList);
    }

    @NotNull
    public final List<Maneuver> getManeuverList() {
        return this.maneuverList;
    }

    public final int getStepIndex() {
        return this.stepIndex;
    }

    public int hashCode() {
        return (Integer.hashCode(this.stepIndex) * 31) + this.maneuverList.hashCode();
    }

    @NotNull
    public String toString() {
        return "StepIndexToManeuvers(stepIndex=" + this.stepIndex + ", maneuverList=" + this.maneuverList + ')';
    }
}
