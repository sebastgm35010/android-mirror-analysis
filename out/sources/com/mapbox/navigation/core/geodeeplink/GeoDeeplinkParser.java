package com.mapbox.navigation.core.geodeeplink;

import com.google.android.gms.actions.SearchIntents;
import com.mapbox.geojson.Point;
import j$.net.URLDecoder;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.k;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u000e\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\u0006H\u0002J\u000e\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0006H\u0002J\u0014\u0010\n\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0002J\u000e\u0010\f\u001a\u0004\u0018\u00010\b*\u00020\u0006H\u0002J\u000e\u0010\r\u001a\u0004\u0018\u00010\u0006*\u00020\u0006H\u0002J\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u0006H\u0002¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u0004\u0018\u00010\b*\u00020\u0006H\u0002¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/core/geodeeplink/GeoDeeplinkParser;", "", "()V", "parse", "Lcom/mapbox/navigation/core/geodeeplink/GeoDeeplink;", "geoDeeplink", "", "decodeAtSign", "Lcom/mapbox/geojson/Point;", "decodeParenthesis", SearchIntents.EXTRA_QUERY, "", "queryCoordinates", "removeCoordinates", "toCoordinate", "", "(Ljava/lang/String;)Ljava/lang/Double;", "toPoint", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GeoDeeplinkParser {

    @NotNull
    public static final GeoDeeplinkParser INSTANCE = new GeoDeeplinkParser();

    private GeoDeeplinkParser() {
    }

    private final Point decodeAtSign(String str) {
        String str2 = (String) CollectionsKt___CollectionsKt.t0(StringsKt__StringsKt.D0(str, new String[]{"@"}, false, 0, 6, null));
        if (str2 == null) {
            return null;
        }
        return toPoint(str2);
    }

    private final Point decodeParenthesis(String str) {
        String str2 = (String) CollectionsKt___CollectionsKt.i0(StringsKt__StringsKt.D0(str, new String[]{"(", ")"}, false, 0, 6, null));
        if (str2 == null) {
            return null;
        }
        return toPoint(str2);
    }

    @JvmStatic
    @Nullable
    public static final GeoDeeplink parse(@Nullable String geoDeeplink) {
        if (geoDeeplink == null || !m.I(geoDeeplink, "geo:", false, 2, null)) {
            return null;
        }
        String strSubstring = geoDeeplink.substring(4);
        Intrinsics.i(strSubstring, "(this as java.lang.String).substring(startIndex)");
        List<String> listD0 = StringsKt__StringsKt.D0(strSubstring, new String[]{"?"}, false, 0, 6, null);
        GeoDeeplinkParser geoDeeplinkParser = INSTANCE;
        Point point = geoDeeplinkParser.toPoint(listD0.get(0));
        if (point == null) {
            String strQuery = geoDeeplinkParser.query(listD0);
            point = strQuery == null ? null : geoDeeplinkParser.queryCoordinates(strQuery);
        }
        String strQuery2 = geoDeeplinkParser.query(listD0);
        String strRemoveCoordinates = strQuery2 == null ? null : geoDeeplinkParser.removeCoordinates(strQuery2);
        if (point == null && (strRemoveCoordinates == null || strRemoveCoordinates.length() == 0)) {
            return null;
        }
        return new GeoDeeplink(point, strRemoveCoordinates);
    }

    private final String query(List<String> list) {
        Object next;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!m.I((String) next, "q=", false, 2, null));
        String str = (String) next;
        if (str == null) {
            return null;
        }
        String strSubstring = str.substring(2);
        Intrinsics.i(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    private final Point queryCoordinates(String str) throws UnsupportedEncodingException {
        String decode = URLDecoder.decode(str, "UTF-8");
        Intrinsics.i(decode, "decode");
        Point pointDecodeAtSign = decodeAtSign(decode);
        return pointDecodeAtSign == null ? decodeParenthesis(decode) : pointDecodeAtSign;
    }

    private final String removeCoordinates(String str) throws UnsupportedEncodingException {
        String decode = URLDecoder.decode(str, "UTF-8");
        Intrinsics.i(decode, "decode");
        String str2 = (String) CollectionsKt___CollectionsKt.i0(StringsKt__StringsKt.D0(decode, new String[]{"@"}, false, 0, 6, null));
        List listD0 = StringsKt__StringsKt.D0(decode, new String[]{"(", ")"}, false, 0, 6, null);
        String str3 = listD0 == null ? null : (String) CollectionsKt___CollectionsKt.j0(listD0, 1);
        return str3 == null ? str2 : str3;
    }

    private final Double toCoordinate(String str) {
        Double dJ = k.j(str);
        if (dJ != null) {
            double dDoubleValue = dJ.doubleValue();
            if (!Double.isInfinite(dDoubleValue) && !Double.isNaN(dDoubleValue)) {
                return dJ;
            }
        }
        return null;
    }

    private final Point toPoint(String str) {
        List listD0 = StringsKt__StringsKt.D0(str, new String[]{","}, false, 0, 6, null);
        if (listD0.size() < 2) {
            return null;
        }
        Double coordinate = toCoordinate((String) listD0.get(0));
        Double coordinate2 = toCoordinate((String) listD0.get(1));
        if (coordinate2 == null) {
            coordinate2 = toCoordinate(m.E((String) listD0.get(1), "%20", "", false, 4, null));
        }
        if (coordinate == null || coordinate2 == null) {
            return null;
        }
        if (Intrinsics.b(coordinate, 0.0d) && Intrinsics.b(coordinate2, 0.0d)) {
            return null;
        }
        return Point.fromLngLat(coordinate2.doubleValue(), coordinate.doubleValue());
    }
}
