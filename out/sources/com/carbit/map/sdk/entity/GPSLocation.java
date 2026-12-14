package com.carbit.map.sdk.entity;

import android.location.Location;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.umeng.analytics.pro.f;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004¨\u0006\f"}, d2 = {"Lcom/carbit/map/sdk/entity/GPSLocation;", "Landroid/location/Location;", f.M, "", "(Ljava/lang/String;)V", "locationName", "getLocationName", "()Ljava/lang/String;", "setLocationName", "hasLocationName", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GPSLocation extends Location {

    @Nullable
    private String locationName;

    public GPSLocation(@Nullable String str) {
        super(str);
    }

    private final boolean hasLocationName() {
        String str = this.locationName;
        if (str != null) {
            Intrinsics.g(str);
            if (str.length() > 0) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final String getLocationName() {
        return this.locationName;
    }

    public final void setLocationName(@Nullable String str) {
        this.locationName = str;
    }

    @Override // android.location.Location
    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Location[");
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
        String str = String.format(Locale.ROOT, "%.6f,%.6f", Arrays.copyOf(new Object[]{Double.valueOf(getLatitude()), Double.valueOf(getLongitude())}, 2));
        Intrinsics.i(str, "format(locale, format, *args)");
        sb.append(str);
        sb.append(" locationName = ");
        if (hasLocationName()) {
            sb.append(this.locationName);
        }
        sb.append(']');
        String string = sb.toString();
        Intrinsics.i(string, "location.toString()");
        return string;
    }
}
