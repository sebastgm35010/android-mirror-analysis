package com.mapbox.maps;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"CORE_SHARED_LIBRARY_NAME", "", "MAPBOX_ACCESS_TOKEN_RESOURCE_NAME", "MAPBOX_LOCALE", "Ljava/util/Locale;", "getMAPBOX_LOCALE", "()Ljava/util/Locale;", "MAP_SHARED_LIBRARY_NAME", "MAXIMUM_BEARING", "", "MAXIMUM_ZOOM", "", "MINIMUM_BEARING", "MINIMUM_ZOOM", "sdk_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "MapboxConstants")
public final class MapboxConstants {

    @NotNull
    public static final String CORE_SHARED_LIBRARY_NAME = "mapbox-common";

    @NotNull
    public static final String MAPBOX_ACCESS_TOKEN_RESOURCE_NAME = "mapbox_access_token";

    @NotNull
    private static final Locale MAPBOX_LOCALE;

    @NotNull
    public static final String MAP_SHARED_LIBRARY_NAME = "mapbox-maps";
    public static final double MAXIMUM_BEARING = 360.0d;
    public static final float MAXIMUM_ZOOM = 25.5f;
    public static final double MINIMUM_BEARING = 0.0d;
    public static final float MINIMUM_ZOOM = 0.0f;

    static {
        Locale US = Locale.US;
        Intrinsics.i(US, "US");
        MAPBOX_LOCALE = US;
    }

    @NotNull
    public static final Locale getMAPBOX_LOCALE() {
        return MAPBOX_LOCALE;
    }
}
