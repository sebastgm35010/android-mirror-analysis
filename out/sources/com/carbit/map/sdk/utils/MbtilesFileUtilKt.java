package com.carbit.map.sdk.utils;

import com.carbit.map.sdk.enums.MapArea;
import com.carbit.map.sdk.enums.MapAreaKt;
import com.carbit.map.server.MapResourceUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0003"}, d2 = {"conversion", "", "fullName", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MbtilesFileUtilKt {
    @NotNull
    public static final String conversion(@NotNull String str) {
        Intrinsics.j(str, "<this>");
        if (MapResourceUtil.INSTANCE.isHideOSM() && Intrinsics.e(str, "osm")) {
            return "BASIC";
        }
        String upperCase = str.toUpperCase();
        Intrinsics.i(upperCase, "this as java.lang.String).toUpperCase()");
        return upperCase;
    }

    @NotNull
    public static final String fullName(@NotNull String str) {
        String fullName;
        Intrinsics.j(str, "<this>");
        MapArea mapAreaByName = MapAreaKt.parseMapAreaByName(str);
        return (mapAreaByName == null || (fullName = mapAreaByName.getFullName()) == null) ? str : fullName;
    }
}
