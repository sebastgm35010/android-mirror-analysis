package com.mapbox.navigation.ui.maneuver.model;

import androidx.annotation.StyleRes;
import com.mapbox.navigation.ui.maneuver.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0019\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/ManeuverSecondaryOptions;", "", "textAppearance", "", "exitOptions", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverExitOptions;", "(ILcom/mapbox/navigation/ui/maneuver/model/ManeuverExitOptions;)V", "getExitOptions", "()Lcom/mapbox/navigation/ui/maneuver/model/ManeuverExitOptions;", "getTextAppearance", "()I", "equals", "", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverSecondaryOptions$Builder;", "toString", "", "Builder", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ManeuverSecondaryOptions {

    @NotNull
    private final ManeuverExitOptions exitOptions;
    private final int textAppearance;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00002\b\b\u0001\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/ManeuverSecondaryOptions$Builder;", "", "()V", "exitOptions", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverExitOptions;", "textAppearance", "", "build", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverSecondaryOptions;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private int textAppearance = R.style.MapboxStyleSecondaryManeuver;

        @NotNull
        private ManeuverExitOptions exitOptions = new ManeuverExitOptions.Builder().textAppearance(R.style.MapboxStyleExitTextForSecondary).build();

        @NotNull
        public final ManeuverSecondaryOptions build() {
            return new ManeuverSecondaryOptions(this.textAppearance, this.exitOptions, null);
        }

        @NotNull
        public final Builder exitOptions(@NotNull ManeuverExitOptions exitOptions) {
            Intrinsics.j(exitOptions, "exitOptions");
            this.exitOptions = exitOptions;
            return this;
        }

        @NotNull
        public final Builder textAppearance(@StyleRes int textAppearance) {
            this.textAppearance = textAppearance;
            return this;
        }
    }

    public /* synthetic */ ManeuverSecondaryOptions(int i7, ManeuverExitOptions maneuverExitOptions, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, maneuverExitOptions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ManeuverSecondaryOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.ManeuverSecondaryOptions");
        }
        ManeuverSecondaryOptions maneuverSecondaryOptions = (ManeuverSecondaryOptions) other;
        return this.textAppearance == maneuverSecondaryOptions.textAppearance && Intrinsics.e(this.exitOptions, maneuverSecondaryOptions.exitOptions);
    }

    @NotNull
    public final ManeuverExitOptions getExitOptions() {
        return this.exitOptions;
    }

    public final int getTextAppearance() {
        return this.textAppearance;
    }

    public int hashCode() {
        return (Integer.hashCode(this.textAppearance) * 31) + this.exitOptions.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().textAppearance(this.textAppearance).exitOptions(this.exitOptions);
    }

    @NotNull
    public String toString() {
        return "ManeuverSecondaryOptions(textAppearance=" + this.textAppearance + ", exitOptions=" + this.exitOptions + ')';
    }

    private ManeuverSecondaryOptions(@StyleRes int i7, ManeuverExitOptions maneuverExitOptions) {
        this.textAppearance = i7;
        this.exitOptions = maneuverExitOptions;
    }
}
