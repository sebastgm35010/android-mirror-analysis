package com.carbit.map.sdk.enums;

import com.mapbox.maps.plugin.scalebar.LocaleUnitResolver;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/carbit/map/sdk/enums/MapArea;", "", "fullName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getFullName", "()Ljava/lang/String;", LocaleUnitResolver.ImperialCountryCode.US, "CA", "EU1", "EU2", "EU3", "OA", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum MapArea {
    US("United States"),
    CA("Canada"),
    EU1("Europe1"),
    EU2("Europe2"),
    EU3("Europe3"),
    OA("Oceania");


    @NotNull
    private final String fullName;

    MapArea(String str) {
        this.fullName = str;
    }

    @NotNull
    public final String getFullName() {
        return this.fullName;
    }
}
