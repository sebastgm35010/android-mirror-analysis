package com.mapbox.search.common;

import android.util.Base64;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH\u0007J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/search/common/OsmIdUtils;", "", "()V", "osmTypes", "", "", "", "fromPoiId", "poiId", "", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OsmIdUtils {

    @NotNull
    public static final OsmIdUtils INSTANCE = new OsmIdUtils();

    @NotNull
    private static final Map<Integer, String> osmTypes = t.l(TuplesKt.a(0, "n"), TuplesKt.a(1, "w"), TuplesKt.a(4, "r"));

    private OsmIdUtils() {
    }

    @JvmStatic
    @Nullable
    public static final String fromPoiId(long poiId) {
        long j7 = 10;
        String str = osmTypes.get(Integer.valueOf((int) (poiId % j7)));
        if (str == null) {
            return null;
        }
        String str2 = "urn:mbxpoi-osm:" + str + (poiId / j7);
        Charset charset = Charsets.UTF_8;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = str2.getBytes(charset);
        Intrinsics.i(bytes, "(this as java.lang.String).getBytes(charset)");
        return Base64.encodeToString(bytes, 10);
    }

    @JvmStatic
    @Nullable
    public static final String fromPoiId(@NotNull String poiId) {
        Intrinsics.j(poiId, "poiId");
        try {
            return fromPoiId(Long.parseLong(poiId));
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
