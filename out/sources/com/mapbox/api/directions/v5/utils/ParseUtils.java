package com.mapbox.api.directions.v5.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonArray;
import com.mapbox.api.directions.v5.models.Bearing;
import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ParseUtils {
    private static final String COMMA = ",";
    private static final String FALSE = "false";
    private static final String SEMICOLON = ";";
    private static final String TRUE = "true";
    private static final String UNLIMITED = "unlimited";
    private static final ValueParser<Integer> INTEGER_PARSER = new ValueParser<Integer>() { // from class: com.mapbox.api.directions.v5.utils.ParseUtils.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.mapbox.api.directions.v5.utils.ParseUtils.ValueParser
        @NonNull
        public Integer parse(@NonNull String str) {
            return Integer.valueOf(str);
        }
    };
    private static final ValueParser<String> STRING_PARSER = new ValueParser<String>() { // from class: com.mapbox.api.directions.v5.utils.ParseUtils.2
        @Override // com.mapbox.api.directions.v5.utils.ParseUtils.ValueParser
        @NonNull
        public String parse(@NonNull String str) {
            return str;
        }
    };
    private static final ValueParser<Point> POINT_PARSER = new ValueParser<Point>() { // from class: com.mapbox.api.directions.v5.utils.ParseUtils.3
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.mapbox.api.directions.v5.utils.ParseUtils.ValueParser
        @NonNull
        public Point parse(@NonNull String str) {
            String[] strArrSplit = str.split(ParseUtils.COMMA);
            if (strArrSplit.length == 2) {
                return Point.fromLngLat(Double.parseDouble(strArrSplit[0]), Double.parseDouble(strArrSplit[1]));
            }
            throw new RuntimeException("Point list should have exactly 2 values, longitude and latitude.");
        }
    };
    private static final ValueParser<Double> DOUBLE_PARSER = new ValueParser<Double>() { // from class: com.mapbox.api.directions.v5.utils.ParseUtils.4
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.mapbox.api.directions.v5.utils.ParseUtils.ValueParser
        @NonNull
        public Double parse(@NonNull String str) {
            return str.equals(ParseUtils.UNLIMITED) ? Double.valueOf(Double.POSITIVE_INFINITY) : Double.valueOf(str);
        }
    };
    private static final ValueParser<Boolean> BOOLEAN_PARSER = new ValueParser<Boolean>() { // from class: com.mapbox.api.directions.v5.utils.ParseUtils.5
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.mapbox.api.directions.v5.utils.ParseUtils.ValueParser
        @NonNull
        public Boolean parse(@NonNull String str) {
            if (str.equalsIgnoreCase(ParseUtils.TRUE)) {
                return Boolean.TRUE;
            }
            if (str.equalsIgnoreCase("false")) {
                return Boolean.FALSE;
            }
            throw new RuntimeException("Boolean value should be either true or false string but is " + str);
        }
    };
    private static final ValueParser<Bearing> BEARING_PARSER = new ValueParser<Bearing>() { // from class: com.mapbox.api.directions.v5.utils.ParseUtils.6
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.mapbox.api.directions.v5.utils.ParseUtils.ValueParser
        @NonNull
        public Bearing parse(@NonNull String str) {
            String[] strArrSplit = str.split(ParseUtils.COMMA);
            return Bearing.builder().angle(Double.parseDouble(strArrSplit[0])).degrees(Double.parseDouble(strArrSplit[1])).build();
        }
    };

    private interface ValueParser<T> {
        @NonNull
        T parse(@NonNull String str);
    }

    @NonNull
    public static List<String> parseAndInternJsonStringArray(JsonArray jsonArray) {
        ArrayList arrayList = new ArrayList(jsonArray.size());
        for (int i7 = 0; i7 < jsonArray.size(); i7++) {
            arrayList.add(jsonArray.get(i7).getAsString().intern());
        }
        return arrayList;
    }

    @Nullable
    public static List<Bearing> parseBearings(@Nullable String str) {
        return parseToList(SEMICOLON, str, BEARING_PARSER);
    }

    @Nullable
    public static List<Boolean> parseToBooleans(@Nullable String str) {
        return parseToList(SEMICOLON, str, BOOLEAN_PARSER);
    }

    @Nullable
    public static List<Double> parseToDoubles(@Nullable String str) {
        return parseToList(SEMICOLON, str, DOUBLE_PARSER);
    }

    @Nullable
    public static List<Integer> parseToIntegers(@Nullable String str) {
        return parseToList(SEMICOLON, str, INTEGER_PARSER);
    }

    @Nullable
    private static <T> List<T> parseToList(@NonNull String str, @Nullable String str2, @NonNull ValueParser<T> valueParser) {
        if (str2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str3 : str2.split(str, -1)) {
            if (str3.isEmpty()) {
                arrayList.add(null);
            } else {
                arrayList.add(valueParser.parse(str3));
            }
        }
        return arrayList;
    }

    @Nullable
    public static List<Point> parseToPoints(@Nullable String str) {
        return parseToList(SEMICOLON, str, POINT_PARSER);
    }

    @Nullable
    public static List<String> parseToStrings(@Nullable String str) {
        return parseToList(SEMICOLON, str, STRING_PARSER);
    }

    @Nullable
    public static List<String> parseToStrings(@Nullable String str, @NonNull String str2) {
        return parseToList(str2, str, STRING_PARSER);
    }
}
