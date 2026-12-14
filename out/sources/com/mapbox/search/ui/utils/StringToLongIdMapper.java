package com.mapbox.search.ui.utils;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/search/ui/utils/StringToLongIdMapper;", "", "()V", "currentId", "", "map", "", "", "getId", TypedValues.Custom.S_STRING, "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class StringToLongIdMapper {
    private long currentId;

    @NotNull
    private final Map<String, Long> map = new LinkedHashMap();

    public final long getId(@NotNull String string) {
        Intrinsics.j(string, "string");
        Map<String, Long> map = this.map;
        Long lValueOf = map.get(string);
        if (lValueOf == null) {
            long j7 = this.currentId;
            this.currentId = 1 + j7;
            lValueOf = Long.valueOf(j7);
            map.put(string, lValueOf);
        }
        return lValueOf.longValue();
    }
}
