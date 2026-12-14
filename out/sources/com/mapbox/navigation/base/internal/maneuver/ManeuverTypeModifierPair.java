package com.mapbox.navigation.base.internal.maneuver;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/base/internal/maneuver/ManeuverTypeModifierPair;", "", "type", "", "modifier", "(Ljava/lang/String;Ljava/lang/String;)V", "getModifier", "()Ljava/lang/String;", "getType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ManeuverTypeModifierPair {

    @Nullable
    private final String modifier;

    @Nullable
    private final String type;

    public ManeuverTypeModifierPair(@Nullable String str, @Nullable String str2) {
        this.type = str;
        this.modifier = str2;
    }

    public static /* synthetic */ ManeuverTypeModifierPair copy$default(ManeuverTypeModifierPair maneuverTypeModifierPair, String str, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = maneuverTypeModifierPair.type;
        }
        if ((i7 & 2) != 0) {
            str2 = maneuverTypeModifierPair.modifier;
        }
        return maneuverTypeModifierPair.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModifier() {
        return this.modifier;
    }

    @NotNull
    public final ManeuverTypeModifierPair copy(@Nullable String type, @Nullable String modifier) {
        return new ManeuverTypeModifierPair(type, modifier);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManeuverTypeModifierPair)) {
            return false;
        }
        ManeuverTypeModifierPair maneuverTypeModifierPair = (ManeuverTypeModifierPair) other;
        return Intrinsics.e(this.type, maneuverTypeModifierPair.type) && Intrinsics.e(this.modifier, maneuverTypeModifierPair.modifier);
    }

    @Nullable
    public final String getModifier() {
        return this.modifier;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.modifier;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ManeuverTypeModifierPair(type=" + ((Object) this.type) + ", modifier=" + ((Object) this.modifier) + ')';
    }
}
