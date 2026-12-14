package com.mapbox.navigation.ui.maps.internal.extensions;

import com.mapbox.maps.Style;
import com.mapbox.navigation.ui.maps.NavigationStyles;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\u00020\u0004\u001a\f\u0010\u0005\u001a\u0004\u0018\u00010\u0003*\u00020\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"STYLE_URI_REGEX", "Lkotlin/text/Regex;", "getStyleId", "", "Lcom/mapbox/maps/Style;", "getUserId", "libnavui-maps_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "MapboxStyleEx")
public final class MapboxStyleEx {

    @NotNull
    private static final Regex STYLE_URI_REGEX = new Regex("mapbox://styles/(.+)/(.+)");

    @Nullable
    public static final String getStyleId(@NotNull Style style) {
        List listB;
        Intrinsics.j(style, "<this>");
        String styleURI = style.getStyleURI();
        if (Intrinsics.e(styleURI, NavigationStyles.NAVIGATION_DAY_STYLE)) {
            return NavigationStyles.NAVIGATION_DAY_STYLE_ID;
        }
        if (Intrinsics.e(styleURI, NavigationStyles.NAVIGATION_NIGHT_STYLE)) {
            return NavigationStyles.NAVIGATION_NIGHT_STYLE_ID;
        }
        MatchResult matchResultB = Regex.b(STYLE_URI_REGEX, style.getStyleURI(), 0, 2, null);
        if (matchResultB == null || (listB = matchResultB.b()) == null) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.t0(listB);
    }

    @Nullable
    public static final String getUserId(@NotNull Style style) {
        List listB;
        Intrinsics.j(style, "<this>");
        String styleURI = style.getStyleURI();
        if (Intrinsics.e(styleURI, NavigationStyles.NAVIGATION_DAY_STYLE) || Intrinsics.e(styleURI, NavigationStyles.NAVIGATION_NIGHT_STYLE)) {
            return "mapbox";
        }
        MatchResult matchResultB = Regex.b(STYLE_URI_REGEX, style.getStyleURI(), 0, 2, null);
        if (matchResultB == null || (listB = matchResultB.b()) == null) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.j0(listB, 1);
    }
}
