package com.mapbox.navigation.base.trip.model.roadobject.border;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/border/CountryBorderCrossingAdminInfo;", "", "code", "", "codeAlpha3", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getCodeAlpha3", "equals", "", "other", "hashCode", "", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CountryBorderCrossingAdminInfo {

    @NotNull
    private final String code;

    @NotNull
    private final String codeAlpha3;

    public CountryBorderCrossingAdminInfo(@NotNull String code, @NotNull String codeAlpha3) {
        Intrinsics.j(code, "code");
        Intrinsics.j(codeAlpha3, "codeAlpha3");
        this.code = code;
        this.codeAlpha3 = codeAlpha3;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(CountryBorderCrossingAdminInfo.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.border.CountryBorderCrossingAdminInfo");
        }
        CountryBorderCrossingAdminInfo countryBorderCrossingAdminInfo = (CountryBorderCrossingAdminInfo) other;
        return Intrinsics.e(this.code, countryBorderCrossingAdminInfo.code) && Intrinsics.e(this.codeAlpha3, countryBorderCrossingAdminInfo.codeAlpha3);
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getCodeAlpha3() {
        return this.codeAlpha3;
    }

    public int hashCode() {
        return (this.code.hashCode() * 31) + this.codeAlpha3.hashCode();
    }

    @NotNull
    public String toString() {
        return "CountryBorderCrossingAdminInfo(code='" + this.code + "', codeAlpha3='" + this.codeAlpha3 + "')";
    }
}
