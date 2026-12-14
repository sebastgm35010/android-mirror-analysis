package com.mapbox.api.directions.v5.models;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.Scopes;
import com.google.android.libraries.navigation.SpeedAlertOptions;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.ContainerUtils;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.utils.FormatUtils;
import com.mapbox.api.directions.v5.utils.ParseUtils;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.internal.utils.Constants;
import com.umeng.analytics.pro.bc;
import j$.net.URLDecoder;
import j$.net.URLEncoder;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class RouteOptions extends DirectionsJsonObject {
    private static final String ACCESS_TOKEN_URL_PARAM_NAME = "access_token";
    private static final Set<String> DEPRECATED_SERIALIZED_FIELDS = Collections.unmodifiableSet(new HashSet<String>() { // from class: com.mapbox.api.directions.v5.models.RouteOptions.1
        {
            add("access_token");
            add("uuid");
        }
    });
    private static final String UTF_8 = "UTF-8";

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract Builder alleyBias(@Nullable @FloatRange(from = SpeedAlertOptions.UNKNOWN_TIME, to = 1.0d) Double d7);

        @NonNull
        public abstract Builder alternatives(@Nullable Boolean bool);

        @NonNull
        public abstract Builder annotations(@Nullable String str);

        @NonNull
        public Builder annotationsList(@Nullable List<String> list) {
            annotations(FormatUtils.join(",", list));
            return this;
        }

        @NonNull
        public abstract Builder approaches(@Nullable String str);

        @NonNull
        public Builder approachesList(@Nullable List<String> list) {
            approaches(FormatUtils.join(";", list));
            return this;
        }

        @NonNull
        public abstract Builder arriveBy(@Nullable String str);

        @NonNull
        public abstract Builder avoidManeuverRadius(@Nullable Double d7);

        @NonNull
        public abstract Builder bannerInstructions(@Nullable Boolean bool);

        @NonNull
        public abstract Builder baseUrl(@NonNull String str);

        @NonNull
        public abstract Builder bearings(@Nullable String str);

        @NonNull
        public Builder bearingsList(@Nullable List<Bearing> list) {
            bearings(FormatUtils.formatBearings(list));
            return this;
        }

        @NonNull
        public abstract RouteOptions build();

        @NonNull
        public abstract Builder computeTollCost(@Nullable Boolean bool);

        @NonNull
        public abstract Builder continueStraight(@Nullable Boolean bool);

        @NonNull
        public abstract Builder coordinates(@NonNull String str);

        @NonNull
        public Builder coordinatesList(@NonNull List<Point> list) {
            String pointsList = FormatUtils.formatPointsList(list);
            if (pointsList == null) {
                pointsList = "";
            }
            coordinates(pointsList);
            return this;
        }

        @NonNull
        public abstract Builder departAt(@Nullable String str);

        @NonNull
        public abstract Builder enableRefresh(@Nullable Boolean bool);

        @NonNull
        public abstract Builder exclude(@Nullable @DirectionsCriteria.ExcludeCriteria String str);

        @NonNull
        public Builder excludeList(@Nullable List<String> list) {
            exclude(FormatUtils.join(",", list));
            return this;
        }

        @NonNull
        public Builder excludeObject(@Nullable Exclude exclude) {
            if (exclude != null) {
                exclude(exclude.toUrlQueryParameter());
            } else {
                exclude(null);
            }
            return this;
        }

        @NonNull
        public abstract Builder geometries(@NonNull @DirectionsCriteria.GeometriesCriteria String str);

        @NonNull
        public abstract Builder include(@Nullable @DirectionsCriteria.IncludeCriteria String str);

        @NonNull
        public Builder includeList(@Nullable List<String> list) {
            include(FormatUtils.join(",", list));
            return this;
        }

        @NonNull
        public abstract Builder language(@Nullable String str);

        @NonNull
        public abstract Builder layers(@Nullable String str);

        @NonNull
        public Builder layersList(@Nullable List<Integer> list) {
            layers(FormatUtils.formatIntegers(list));
            return this;
        }

        @NonNull
        public abstract Builder maxHeight(@Nullable @FloatRange(from = 0.0d, to = 10.0d) Double d7);

        @NonNull
        public abstract Builder maxWeight(@Nullable @FloatRange(from = 0.0d, to = 100.0d) Double d7);

        @NonNull
        public abstract Builder maxWidth(@Nullable @FloatRange(from = 0.0d, to = 10.0d) Double d7);

        @NonNull
        public abstract Builder metadata(@Nullable Boolean bool);

        @NonNull
        public abstract Builder overview(@Nullable @DirectionsCriteria.OverviewCriteria String str);

        @NonNull
        public abstract Builder paymentMethods(@Nullable String str);

        @NonNull
        public Builder paymentMethodsList(@Nullable List<String> list) {
            return paymentMethods(FormatUtils.join(",", list));
        }

        @NonNull
        public abstract Builder profile(@NonNull @DirectionsCriteria.ProfileCriteria String str);

        @NonNull
        public abstract Builder radiuses(@Nullable String str);

        @NonNull
        public Builder radiusesList(@Nullable List<Double> list) {
            radiuses(FormatUtils.formatRadiuses(list));
            return this;
        }

        @NonNull
        public abstract Builder roundaboutExits(@Nullable Boolean bool);

        @NonNull
        public abstract Builder snappingIncludeClosures(@Nullable String str);

        @NonNull
        public Builder snappingIncludeClosuresList(@Nullable List<Boolean> list) {
            snappingIncludeClosures(FormatUtils.join(";", list));
            return this;
        }

        @NonNull
        public abstract Builder snappingIncludeStaticClosures(@Nullable String str);

        @NonNull
        public Builder snappingIncludeStaticClosuresList(@Nullable List<Boolean> list) {
            snappingIncludeStaticClosures(FormatUtils.join(";", list));
            return this;
        }

        @NonNull
        public abstract Builder steps(@Nullable Boolean bool);

        @NonNull
        public abstract Builder suppressVoiceInstructionLocalNames(@Nullable Boolean bool);

        @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
        public /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognizedJsonProperties(Map map) {
            return super.unrecognizedJsonProperties(map);
        }

        @NonNull
        public Builder unrecognizedProperties(@Nullable Map<String, String> map) {
            if (map == null) {
                return (Builder) unrecognized(null);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), new SerializableJsonElement(new JsonPrimitive(entry.getValue())));
            }
            return (Builder) unrecognized(linkedHashMap);
        }

        @NonNull
        public abstract Builder user(@NonNull String str);

        @NonNull
        public abstract Builder voiceInstructions(@Nullable Boolean bool);

        @NonNull
        public abstract Builder voiceUnits(@Nullable String str);

        @NonNull
        public abstract Builder walkingSpeed(@Nullable @FloatRange(from = 0.14d, to = 6.94d) Double d7);

        @NonNull
        public abstract Builder walkwayBias(@Nullable @FloatRange(from = SpeedAlertOptions.UNKNOWN_TIME, to = 1.0d) Double d7);

        @NonNull
        public abstract Builder waypointIndices(@Nullable String str);

        @NonNull
        public Builder waypointIndicesList(@Nullable List<Integer> list) {
            waypointIndices(FormatUtils.join(";", list));
            return this;
        }

        @NonNull
        public abstract Builder waypointNames(@Nullable String str);

        @NonNull
        public Builder waypointNamesList(@Nullable List<String> list) {
            waypointNames(FormatUtils.join(";", list));
            return this;
        }

        @NonNull
        public abstract Builder waypointTargets(@Nullable String str);

        @NonNull
        public Builder waypointTargetsList(@Nullable List<Point> list) {
            waypointTargets(FormatUtils.formatPointsList(list));
            return this;
        }

        @NonNull
        public abstract Builder waypointsPerRoute(@Nullable Boolean bool);
    }

    private static void appendQueryParameter(@NonNull StringBuilder sb, @NonNull String str, @Nullable Number number) {
        if (number != null) {
            appendQueryParameter(sb, str, String.valueOf(number));
        }
    }

    public static Builder builder() {
        return new C$AutoValue_RouteOptions.Builder().baseUrl("https://api.mapbox.com").user("mapbox").geometries(DirectionsCriteria.GEOMETRY_POLYLINE6);
    }

    private static String escape(@NonNull String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e7) {
            throw new RuntimeException(e7);
        }
    }

    @NonNull
    public static RouteOptions fromJson(@NonNull String str) {
        return fromJsonString(str);
    }

    @NonNull
    private static RouteOptions fromJsonString(@NonNull String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (RouteOptions) gsonBuilder.create().fromJson(str, RouteOptions.class);
    }

    @NonNull
    public static RouteOptions fromUrl(@NonNull URL url) {
        JsonObject jsonObject = new JsonObject();
        String str = url.getProtocol() + "://" + url.getHost();
        int port = url.getPort();
        if (port != -1) {
            str = str + ":" + port;
        }
        jsonObject.addProperty("baseUrl", str);
        try {
            String[] strArrSplit = url.getPath().split("/");
            jsonObject.addProperty("user", URLDecoder.decode(strArrSplit[3], "UTF-8"));
            jsonObject.addProperty(Scopes.PROFILE, URLDecoder.decode(strArrSplit[4], "UTF-8"));
            jsonObject.addProperty("coordinates", URLDecoder.decode(strArrSplit[5], "UTF-8"));
            for (String str2 : url.getQuery().split(ContainerUtils.FIELD_DELIMITER)) {
                int iIndexOf = str2.indexOf(ContainerUtils.KEY_VALUE_DELIMITER);
                String strDecode = URLDecoder.decode(str2.substring(0, iIndexOf), "UTF-8");
                String strDecode2 = URLDecoder.decode(str2.substring(iIndexOf + 1), "UTF-8");
                if (!strDecode.equals("access_token")) {
                    jsonObject.addProperty(strDecode, strDecode2);
                }
            }
            return fromJsonString(jsonObject.toString());
        } catch (UnsupportedEncodingException e7) {
            throw new RuntimeException(e7);
        }
    }

    public static TypeAdapter<RouteOptions> typeAdapter(Gson gson) {
        return new AutoValue_RouteOptions.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName("alley_bias")
    public abstract Double alleyBias();

    @Nullable
    public abstract Boolean alternatives();

    @Nullable
    public abstract String annotations();

    @Nullable
    public List<String> annotationsList() {
        return ParseUtils.parseToStrings(annotations(), ",");
    }

    @Nullable
    public abstract String approaches();

    @Nullable
    public List<String> approachesList() {
        return ParseUtils.parseToStrings(approaches());
    }

    @Nullable
    @SerializedName("arrive_by")
    public abstract String arriveBy();

    @Nullable
    @SerializedName("avoid_maneuver_radius")
    public abstract Double avoidManeuverRadius();

    @Nullable
    @SerializedName("banner_instructions")
    public abstract Boolean bannerInstructions();

    @NonNull
    public abstract String baseUrl();

    @Nullable
    public abstract String bearings();

    @Nullable
    public List<Bearing> bearingsList() {
        return ParseUtils.parseBearings(bearings());
    }

    @Nullable
    @SerializedName("compute_toll_cost")
    public abstract Boolean computeTollCost();

    @Nullable
    @SerializedName("continue_straight")
    public abstract Boolean continueStraight();

    @NonNull
    public abstract String coordinates();

    @NonNull
    public List<Point> coordinatesList() {
        return ParseUtils.parseToPoints(coordinates());
    }

    @Nullable
    @SerializedName("depart_at")
    public abstract String departAt();

    @Nullable
    @SerializedName("enable_refresh")
    public abstract Boolean enableRefresh();

    @Nullable
    public abstract String exclude();

    @Nullable
    public List<String> excludeList() {
        return ParseUtils.parseToStrings(exclude(), ",");
    }

    @Nullable
    public Exclude excludeObject() {
        return Exclude.fromUrlQueryParameter(exclude());
    }

    @NonNull
    @DirectionsCriteria.GeometriesCriteria
    public abstract String geometries();

    @Nullable
    public abstract String include();

    @Nullable
    public List<String> includeList() {
        return ParseUtils.parseToStrings(include(), ",");
    }

    @Nullable
    public abstract String language();

    @Nullable
    public abstract String layers();

    @Nullable
    public List<Integer> layersList() {
        return ParseUtils.parseToIntegers(layers());
    }

    @Nullable
    @SerializedName("max_height")
    public abstract Double maxHeight();

    @Nullable
    @SerializedName("max_weight")
    public abstract Double maxWeight();

    @Nullable
    @SerializedName("max_width")
    public abstract Double maxWidth();

    @Nullable
    @SerializedName(TtmlNode.TAG_METADATA)
    public abstract Boolean metadata();

    @Nullable
    @DirectionsCriteria.OverviewCriteria
    public abstract String overview();

    @Nullable
    @SerializedName("payment_methods")
    public abstract String paymentMethods();

    @Nullable
    public List<String> paymentMethodsList() {
        return ParseUtils.parseToStrings(paymentMethods(), ",");
    }

    @NonNull
    @DirectionsCriteria.ProfileCriteria
    public abstract String profile();

    @Nullable
    public abstract String radiuses();

    @Nullable
    public List<Double> radiusesList() {
        return ParseUtils.parseToDoubles(radiuses());
    }

    @Nullable
    @SerializedName("roundabout_exits")
    public abstract Boolean roundaboutExits();

    @Nullable
    @SerializedName("snapping_include_closures")
    public abstract String snappingIncludeClosures();

    @Nullable
    public List<Boolean> snappingIncludeClosuresList() {
        return ParseUtils.parseToBooleans(snappingIncludeClosures());
    }

    @Nullable
    @SerializedName("snapping_include_static_closures")
    public abstract String snappingIncludeStaticClosures();

    @Nullable
    public List<Boolean> snappingIncludeStaticClosuresList() {
        return ParseUtils.parseToBooleans(snappingIncludeStaticClosures());
    }

    @Nullable
    public abstract Boolean steps();

    @Nullable
    @SerializedName("suppress_voice_instruction_local_names")
    public abstract Boolean suppressVoiceInstructionLocalNames();

    @NonNull
    public abstract Builder toBuilder();

    @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
    public String toJson() {
        return super.toJson();
    }

    @NonNull
    public URL toUrl(@NonNull String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(baseUrl());
        if (!Character.valueOf(baseUrl().charAt(baseUrl().length() - 1)).equals('/')) {
            sb.append('/');
        }
        sb.append("directions/v5");
        sb.append(String.format("/%s", user()));
        sb.append(String.format("/%s", profile()));
        sb.append(String.format("/%s", coordinates()));
        sb.append(String.format("?%s=%s", "access_token", str));
        sb.append(String.format("&geometries=%s", geometries()));
        appendQueryParameter(sb, "alternatives", alternatives());
        appendQueryParameter(sb, "overview", overview());
        appendQueryParameter(sb, "radiuses", radiuses());
        appendQueryParameter(sb, "steps", steps());
        appendQueryParameter(sb, "avoid_maneuver_radius", avoidManeuverRadius());
        appendQueryParameter(sb, "bearings", bearings());
        appendQueryParameter(sb, "layers", layers());
        appendQueryParameter(sb, "continue_straight", continueStraight());
        appendQueryParameter(sb, "annotations", annotations());
        appendQueryParameter(sb, bc.N, language());
        appendQueryParameter(sb, "roundabout_exits", roundaboutExits());
        appendQueryParameter(sb, "voice_instructions", voiceInstructions());
        appendQueryParameter(sb, "banner_instructions", bannerInstructions());
        appendQueryParameter(sb, "voice_units", voiceUnits());
        appendQueryParameter(sb, "exclude", exclude());
        appendQueryParameter(sb, "include", include());
        appendQueryParameter(sb, "approaches", approaches());
        appendQueryParameter(sb, Constants.RouteResponse.KEY_WAYPOINTS, waypointIndices());
        appendQueryParameter(sb, "waypoint_names", waypointNames());
        appendQueryParameter(sb, "waypoint_targets", waypointTargets());
        appendQueryParameter(sb, "enable_refresh", enableRefresh());
        appendQueryParameter(sb, "walking_speed", walkingSpeed());
        appendQueryParameter(sb, "walkway_bias", walkwayBias());
        appendQueryParameter(sb, "alley_bias", alleyBias());
        appendQueryParameter(sb, "snapping_include_closures", snappingIncludeClosures());
        appendQueryParameter(sb, "snapping_include_static_closures", snappingIncludeStaticClosures());
        appendQueryParameter(sb, "arrive_by", arriveBy());
        appendQueryParameter(sb, "depart_at", departAt());
        appendQueryParameter(sb, "max_height", maxHeight());
        appendQueryParameter(sb, "max_width", maxWidth());
        appendQueryParameter(sb, "max_weight", maxWeight());
        appendQueryParameter(sb, "compute_toll_cost", computeTollCost());
        appendQueryParameter(sb, "waypoints_per_route", waypointsPerRoute());
        appendQueryParameter(sb, TtmlNode.TAG_METADATA, metadata());
        appendQueryParameter(sb, "payment_methods", paymentMethods());
        appendQueryParameter(sb, "suppress_voice_instruction_local_names", suppressVoiceInstructionLocalNames());
        Map<String, SerializableJsonElement> mapUnrecognized = unrecognized();
        if (mapUnrecognized != null) {
            for (Map.Entry<String, SerializableJsonElement> entry : mapUnrecognized.entrySet()) {
                JsonElement element = entry.getValue().getElement();
                if (!DEPRECATED_SERIALIZED_FIELDS.contains(entry.getKey())) {
                    if (!element.isJsonPrimitive()) {
                        throw new IllegalStateException(String.format("RouteOptions.toUrl supports only primitive unrecognized properties. '%s' isn't a primitive value.", entry.getKey()));
                    }
                    appendQueryParameter(sb, entry.getKey(), element.getAsString());
                }
            }
        }
        try {
            return new URL(sb.toString());
        } catch (MalformedURLException e7) {
            throw new RuntimeException(e7);
        }
    }

    @NonNull
    public abstract String user();

    @Nullable
    @SerializedName("voice_instructions")
    public abstract Boolean voiceInstructions();

    @Nullable
    @SerializedName("voice_units")
    @DirectionsCriteria.VoiceUnitCriteria
    public abstract String voiceUnits();

    @Nullable
    @SerializedName("walking_speed")
    public abstract Double walkingSpeed();

    @Nullable
    @SerializedName("walkway_bias")
    public abstract Double walkwayBias();

    @Nullable
    @SerializedName(Constants.RouteResponse.KEY_WAYPOINTS)
    public abstract String waypointIndices();

    @Nullable
    public List<Integer> waypointIndicesList() {
        return ParseUtils.parseToIntegers(waypointIndices());
    }

    @Nullable
    @SerializedName("waypoint_names")
    public abstract String waypointNames();

    @Nullable
    public List<String> waypointNamesList() {
        return ParseUtils.parseToStrings(waypointNames());
    }

    @Nullable
    @SerializedName("waypoint_targets")
    public abstract String waypointTargets();

    @Nullable
    public List<Point> waypointTargetsList() {
        return ParseUtils.parseToPoints(waypointTargets());
    }

    @Nullable
    @SerializedName("waypoints_per_route")
    public abstract Boolean waypointsPerRoute();

    private static void appendQueryParameter(@NonNull StringBuilder sb, @NonNull String str, @Nullable Boolean bool) {
        if (bool != null) {
            appendQueryParameter(sb, str, String.valueOf(bool));
        }
    }

    private static void appendQueryParameter(@NonNull StringBuilder sb, @NonNull String str, @Nullable String str2) {
        if (str2 != null) {
            sb.append(ContainerUtils.FIELD_DELIMITER);
            sb.append(str);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(escape(str2));
        }
    }
}
