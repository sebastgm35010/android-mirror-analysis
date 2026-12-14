package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.utils.ParseUtils;
import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class Exclude extends DirectionsJsonObject {
    private static final Set<String> VALID_EXCLUDE_CRITERIA = new HashSet<String>() { // from class: com.mapbox.api.directions.v5.models.Exclude.1
        {
            add(DirectionsCriteria.EXCLUDE_FERRY);
            add(DirectionsCriteria.EXCLUDE_MOTORWAY);
            add(DirectionsCriteria.EXCLUDE_TOLL);
            add(DirectionsCriteria.EXCLUDE_TUNNEL);
            add("restricted");
            add(DirectionsCriteria.EXCLUDE_CASH_ONLY_TOLLS);
            add(DirectionsCriteria.EXCLUDE_UNPAVED);
        }
    };

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        public abstract Exclude build();

        public abstract Builder criteria(@Nullable List<String> list);

        public abstract Builder points(@Nullable List<Point> list);
    }

    private void appendCriterias(StringBuilder sb) {
        if (criteria() != null) {
            for (String str : criteria()) {
                if (sb.length() != 0) {
                    sb.append(',');
                }
                sb.append(str);
            }
        }
    }

    private void appendPoint(StringBuilder sb, Point point) {
        sb.append("point(");
        sb.append(point.longitude());
        sb.append(' ');
        sb.append(point.latitude());
        sb.append(')');
    }

    private void appendPoints(StringBuilder sb) {
        if (points() != null) {
            for (Point point : points()) {
                if (sb.length() != 0) {
                    sb.append(",");
                }
                appendPoint(sb, point);
            }
        }
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_Exclude.Builder();
    }

    @Nullable
    static Exclude fromUrlQueryParameter(@Nullable String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<String> toStrings = ParseUtils.parseToStrings(str, ",");
        if (toStrings != null) {
            for (String str2 : toStrings) {
                if (str2.startsWith("point(") && str2.endsWith(")")) {
                    Point pointOrNull = parsePointOrNull(str2);
                    if (pointOrNull != null) {
                        arrayList.add(pointOrNull);
                    }
                } else if (VALID_EXCLUDE_CRITERIA.contains(str2)) {
                    arrayList2.add(str2);
                }
            }
        }
        if (arrayList2.size() == 0) {
            arrayList2 = null;
        }
        if (arrayList.size() == 0) {
            arrayList = null;
        }
        if (arrayList2 == null && arrayList == null) {
            return null;
        }
        return builder().criteria(arrayList2).points(arrayList).build();
    }

    @Nullable
    private static Point parsePointOrNull(String str) {
        int iIndexOf = str.indexOf(32);
        if (iIndexOf != -1) {
            try {
                return Point.fromLngLat(Double.parseDouble(str.substring(6, iIndexOf)), Double.parseDouble(str.substring(iIndexOf + 1, str.length() - 1)));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    @Nullable
    public abstract List<String> criteria();

    @Nullable
    public abstract List<Point> points();

    @Nullable
    String toUrlQueryParameter() {
        if (points() == null && criteria() == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        appendPoints(sb);
        appendCriterias(sb);
        return sb.toString();
    }
}
