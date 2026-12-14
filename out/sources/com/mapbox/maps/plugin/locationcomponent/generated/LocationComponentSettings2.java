package com.mapbox.maps.plugin.locationcomponent.generated;

import android.graphics.Color;
import com.mapbox.maps.plugin.PuckBearingSource;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014¨\u0006&"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings2;", "", "showAccuracyRing", "", "accuracyRingColor", "", "accuracyRingBorderColor", "puckBearingEnabled", "puckBearingSource", "Lcom/mapbox/maps/plugin/PuckBearingSource;", "(ZIIZLcom/mapbox/maps/plugin/PuckBearingSource;)V", "getAccuracyRingBorderColor", "()I", "setAccuracyRingBorderColor", "(I)V", "getAccuracyRingColor", "setAccuracyRingColor", "getPuckBearingEnabled", "()Z", "setPuckBearingEnabled", "(Z)V", "getPuckBearingSource", "()Lcom/mapbox/maps/plugin/PuckBearingSource;", "setPuckBearingSource", "(Lcom/mapbox/maps/plugin/PuckBearingSource;)V", "getShowAccuracyRing", "setShowAccuracyRing", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class LocationComponentSettings2 {
    private int accuracyRingBorderColor;
    private int accuracyRingColor;
    private boolean puckBearingEnabled;

    @NotNull
    private PuckBearingSource puckBearingSource;
    private boolean showAccuracyRing;

    @JvmOverloads
    public LocationComponentSettings2() {
        this(false, 0, 0, false, null, 31, null);
    }

    public static /* synthetic */ LocationComponentSettings2 copy$default(LocationComponentSettings2 locationComponentSettings2, boolean z6, int i7, int i8, boolean z7, PuckBearingSource puckBearingSource, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            z6 = locationComponentSettings2.showAccuracyRing;
        }
        if ((i9 & 2) != 0) {
            i7 = locationComponentSettings2.accuracyRingColor;
        }
        int i10 = i7;
        if ((i9 & 4) != 0) {
            i8 = locationComponentSettings2.accuracyRingBorderColor;
        }
        int i11 = i8;
        if ((i9 & 8) != 0) {
            z7 = locationComponentSettings2.puckBearingEnabled;
        }
        boolean z8 = z7;
        if ((i9 & 16) != 0) {
            puckBearingSource = locationComponentSettings2.puckBearingSource;
        }
        return locationComponentSettings2.copy(z6, i10, i11, z8, puckBearingSource);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowAccuracyRing() {
        return this.showAccuracyRing;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAccuracyRingColor() {
        return this.accuracyRingColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAccuracyRingBorderColor() {
        return this.accuracyRingBorderColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getPuckBearingEnabled() {
        return this.puckBearingEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PuckBearingSource getPuckBearingSource() {
        return this.puckBearingSource;
    }

    @NotNull
    public final LocationComponentSettings2 copy(boolean showAccuracyRing, int accuracyRingColor, int accuracyRingBorderColor, boolean puckBearingEnabled, @NotNull PuckBearingSource puckBearingSource) {
        Intrinsics.j(puckBearingSource, "puckBearingSource");
        return new LocationComponentSettings2(showAccuracyRing, accuracyRingColor, accuracyRingBorderColor, puckBearingEnabled, puckBearingSource);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationComponentSettings2)) {
            return false;
        }
        LocationComponentSettings2 locationComponentSettings2 = (LocationComponentSettings2) other;
        return this.showAccuracyRing == locationComponentSettings2.showAccuracyRing && this.accuracyRingColor == locationComponentSettings2.accuracyRingColor && this.accuracyRingBorderColor == locationComponentSettings2.accuracyRingBorderColor && this.puckBearingEnabled == locationComponentSettings2.puckBearingEnabled && this.puckBearingSource == locationComponentSettings2.puckBearingSource;
    }

    public final int getAccuracyRingBorderColor() {
        return this.accuracyRingBorderColor;
    }

    public final int getAccuracyRingColor() {
        return this.accuracyRingColor;
    }

    public final boolean getPuckBearingEnabled() {
        return this.puckBearingEnabled;
    }

    @NotNull
    public final PuckBearingSource getPuckBearingSource() {
        return this.puckBearingSource;
    }

    public final boolean getShowAccuracyRing() {
        return this.showAccuracyRing;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        boolean z6 = this.showAccuracyRing;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int iHashCode = ((((r6 * 31) + Integer.hashCode(this.accuracyRingColor)) * 31) + Integer.hashCode(this.accuracyRingBorderColor)) * 31;
        boolean z7 = this.puckBearingEnabled;
        return ((iHashCode + (z7 ? 1 : z7)) * 31) + this.puckBearingSource.hashCode();
    }

    public final void setAccuracyRingBorderColor(int i7) {
        this.accuracyRingBorderColor = i7;
    }

    public final void setAccuracyRingColor(int i7) {
        this.accuracyRingColor = i7;
    }

    public final void setPuckBearingEnabled(boolean z6) {
        this.puckBearingEnabled = z6;
    }

    public final void setPuckBearingSource(@NotNull PuckBearingSource puckBearingSource) {
        Intrinsics.j(puckBearingSource, "<set-?>");
        this.puckBearingSource = puckBearingSource;
    }

    public final void setShowAccuracyRing(boolean z6) {
        this.showAccuracyRing = z6;
    }

    @NotNull
    public String toString() {
        return "LocationComponentSettings2(showAccuracyRing=" + this.showAccuracyRing + ", accuracyRingColor=" + this.accuracyRingColor + ", accuracyRingBorderColor=" + this.accuracyRingBorderColor + ", puckBearingEnabled=" + this.puckBearingEnabled + ", puckBearingSource=" + this.puckBearingSource + ')';
    }

    @JvmOverloads
    public LocationComponentSettings2(boolean z6) {
        this(z6, 0, 0, false, null, 30, null);
    }

    @JvmOverloads
    public LocationComponentSettings2(boolean z6, int i7) {
        this(z6, i7, 0, false, null, 28, null);
    }

    @JvmOverloads
    public LocationComponentSettings2(boolean z6, int i7, int i8) {
        this(z6, i7, i8, false, null, 24, null);
    }

    @JvmOverloads
    public LocationComponentSettings2(boolean z6, int i7, int i8, boolean z7) {
        this(z6, i7, i8, z7, null, 16, null);
    }

    @JvmOverloads
    public LocationComponentSettings2(boolean z6, int i7, int i8, boolean z7, @NotNull PuckBearingSource puckBearingSource) {
        Intrinsics.j(puckBearingSource, "puckBearingSource");
        this.showAccuracyRing = z6;
        this.accuracyRingColor = i7;
        this.accuracyRingBorderColor = i8;
        this.puckBearingEnabled = z7;
        this.puckBearingSource = puckBearingSource;
    }

    public /* synthetic */ LocationComponentSettings2(boolean z6, int i7, int i8, boolean z7, PuckBearingSource puckBearingSource, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? false : z6, (i9 & 2) != 0 ? Color.parseColor("#4d89cff0") : i7, (i9 & 4) != 0 ? Color.parseColor("#4d89cff0") : i8, (i9 & 8) != 0 ? true : z7, (i9 & 16) != 0 ? PuckBearingSource.HEADING : puckBearingSource);
    }
}
