package com.mapbox.navigation.ui.maneuver.model;

import com.mapbox.turf.TurfConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\u0018\u00002\u00020\u0001B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/TurnIconError;", "", "errorMessage", "", "type", TurfConstants.UNIT_DEGREES, "", "modifier", "drivingSide", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;)V", "getDegrees", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDrivingSide", "()Ljava/lang/String;", "getErrorMessage", "getModifier", "getType", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TurnIconError {

    @Nullable
    private final Float degrees;

    @Nullable
    private final String drivingSide;

    @NotNull
    private final String errorMessage;

    @Nullable
    private final String modifier;

    @Nullable
    private final String type;

    public TurnIconError(@NotNull String errorMessage, @Nullable String str, @Nullable Float f7, @Nullable String str2, @Nullable String str3) {
        Intrinsics.j(errorMessage, "errorMessage");
        this.errorMessage = errorMessage;
        this.type = str;
        this.degrees = f7;
        this.modifier = str2;
        this.drivingSide = str3;
    }

    @Nullable
    public final Float getDegrees() {
        return this.degrees;
    }

    @Nullable
    public final String getDrivingSide() {
        return this.drivingSide;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final String getModifier() {
        return this.modifier;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }
}
