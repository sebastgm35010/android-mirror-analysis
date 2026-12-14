package com.mapbox.navigation.base.extensions;

import android.content.Context;
import com.google.android.gms.common.Scopes;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.internal.extensions.ContextEx;
import com.mapbox.navigation.base.internal.extensions.LocaleEx;
import com.mapbox.navigation.base.internal.utils.Constants;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0003\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006\u001a.\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\tH\u0007¨\u0006\r"}, d2 = {"applyDefaultNavigationOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions$Builder;", Scopes.PROFILE, "", "applyLanguageAndVoiceUnitOptions", "context", "Landroid/content/Context;", "coordinates", "origin", "Lcom/mapbox/geojson/Point;", Constants.RouteResponse.KEY_WAYPOINTS, "", RouteLayerConstants.WAYPOINT_DESTINATION_VALUE, "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "RouteOptionsExtensions")
public final class RouteOptionsExtensions {
    @JvmOverloads
    @NotNull
    public static final RouteOptions.Builder applyDefaultNavigationOptions(@NotNull RouteOptions.Builder builder) {
        Intrinsics.j(builder, "<this>");
        return applyDefaultNavigationOptions$default(builder, null, 1, null);
    }

    public static /* synthetic */ RouteOptions.Builder applyDefaultNavigationOptions$default(RouteOptions.Builder builder, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = DirectionsCriteria.PROFILE_DRIVING_TRAFFIC;
        }
        return applyDefaultNavigationOptions(builder, str);
    }

    @NotNull
    public static final RouteOptions.Builder applyLanguageAndVoiceUnitOptions(@NotNull RouteOptions.Builder builder, @NotNull Context context) {
        Intrinsics.j(builder, "<this>");
        Intrinsics.j(context, "context");
        builder.language(ContextEx.inferDeviceLocale(context).getLanguage());
        builder.voiceUnits(LocaleEx.getUnitTypeForLocale(ContextEx.inferDeviceLocale(context)).getValue());
        return builder;
    }

    @JvmOverloads
    @NotNull
    public static final RouteOptions.Builder coordinates(@NotNull RouteOptions.Builder builder, @NotNull Point origin, @NotNull Point destination) {
        Intrinsics.j(builder, "<this>");
        Intrinsics.j(origin, "origin");
        Intrinsics.j(destination, "destination");
        return coordinates$default(builder, origin, null, destination, 2, null);
    }

    public static /* synthetic */ RouteOptions.Builder coordinates$default(RouteOptions.Builder builder, Point point, List list, Point point2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            list = null;
        }
        return coordinates(builder, point, list, point2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0057, code lost:
    
        if (r5.equals("walking") != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0059, code lost:
    
        r4.annotationsList(r0);
        r0 = java.lang.Boolean.FALSE;
        r4.continueStraight(r0);
        r4.enableRefresh(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004e, code lost:
    
        if (r5.equals("cycling") != false) goto L13;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @kotlin.jvm.JvmOverloads
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.mapbox.api.directions.v5.models.RouteOptions.Builder applyDefaultNavigationOptions(@org.jetbrains.annotations.NotNull com.mapbox.api.directions.v5.models.RouteOptions.Builder r4, @com.mapbox.api.directions.v5.DirectionsCriteria.ProfileCriteria @org.jetbrains.annotations.NotNull java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mapbox.navigation.base.extensions.RouteOptionsExtensions.applyDefaultNavigationOptions(com.mapbox.api.directions.v5.models.RouteOptions$Builder, java.lang.String):com.mapbox.api.directions.v5.models.RouteOptions$Builder");
    }

    @JvmOverloads
    @NotNull
    public static final RouteOptions.Builder coordinates(@NotNull RouteOptions.Builder builder, @NotNull Point origin, @Nullable List<Point> list, @NotNull Point destination) {
        Intrinsics.j(builder, "<this>");
        Intrinsics.j(origin, "origin");
        Intrinsics.j(destination, "destination");
        ArrayList arrayList = new ArrayList();
        arrayList.add(origin);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((Point) it.next());
            }
        }
        arrayList.add(destination);
        builder.coordinatesList(arrayList);
        return builder;
    }
}
