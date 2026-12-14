package com.carbit.map.sdk.enums;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"parseMapAreaByName", "Lcom/carbit/map/sdk/enums/MapArea;", "name", "", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapAreaKt {
    @Nullable
    public static final MapArea parseMapAreaByName(@NotNull String name) {
        Intrinsics.j(name, "name");
        MapArea[] mapAreaArrValues = MapArea.values();
        int length = mapAreaArrValues.length;
        int i7 = 0;
        while (i7 < length) {
            MapArea mapArea = mapAreaArrValues[i7];
            i7++;
            String strName = mapArea.name();
            Locale locale = Locale.ROOT;
            String upperCase = strName.toUpperCase(locale);
            Intrinsics.i(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            String upperCase2 = name.toUpperCase(locale);
            Intrinsics.i(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            if (Intrinsics.e(upperCase, upperCase2)) {
                return mapArea;
            }
        }
        return null;
    }
}
