package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import com.umeng.analytics.pro.f;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class Incident extends DirectionsJsonObject {
    public static final String IMPACT_CRITICAL = "critical";
    public static final String IMPACT_LOW = "low";
    public static final String IMPACT_MAJOR = "major";
    public static final String IMPACT_MINOR = "minor";
    public static final String IMPACT_UNKNOWN = "unknown";
    public static final String INCIDENT_ACCIDENT = "accident";
    public static final String INCIDENT_CONGESTION = "congestion";
    public static final String INCIDENT_CONSTRUCTION = "construction";
    public static final String INCIDENT_DISABLED_VEHICLE = "disabled_vehicle";
    public static final String INCIDENT_LANE_RESTRICTION = "lane_restriction";
    public static final String INCIDENT_MASS_TRANSIT = "mass_transit";
    public static final String INCIDENT_MISCELLANEOUS = "miscellaneous";
    public static final String INCIDENT_OTHER_NEWS = "other_news";
    public static final String INCIDENT_PLANNED_EVENT = "planned_event";
    public static final String INCIDENT_ROAD_CLOSURE = "road_closure";
    public static final String INCIDENT_ROAD_HAZARD = "road_hazard";
    public static final String INCIDENT_WEATHER = "weather";

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract Builder affectedRoadNames(@Nullable List<String> list);

        @NonNull
        public abstract Builder alertcCodes(@Nullable List<Integer> list);

        @NonNull
        public abstract Incident build();

        @NonNull
        public abstract Builder closed(@Nullable Boolean bool);

        @NonNull
        public abstract Builder congestion(@Nullable Congestion congestion);

        @NonNull
        public abstract Builder countryCodeAlpha2(@Nullable String str);

        @NonNull
        public abstract Builder countryCodeAlpha3(@Nullable String str);

        @NonNull
        public abstract Builder creationTime(@Nullable String str);

        @NonNull
        public abstract Builder description(@Nullable String str);

        @NonNull
        public abstract Builder endTime(@Nullable String str);

        @NonNull
        public abstract Builder geometryIndexEnd(@Nullable Integer num);

        @NonNull
        public abstract Builder geometryIndexStart(@Nullable Integer num);

        @NonNull
        public abstract Builder id(@NonNull String str);

        @NonNull
        public abstract Builder impact(@Nullable @ImpactType String str);

        @NonNull
        public abstract Builder lanesBlocked(@Nullable List<String> list);

        @NonNull
        public abstract Builder longDescription(@Nullable String str);

        @NonNull
        public abstract Builder numLanesBlocked(@Nullable Integer num);

        @NonNull
        public abstract Builder startTime(@Nullable String str);

        @NonNull
        public abstract Builder subType(@Nullable String str);

        @NonNull
        public abstract Builder subTypeDescription(@Nullable String str);

        @NonNull
        public abstract Builder trafficCodes(@Nullable TrafficCodes trafficCodes);

        @NonNull
        public abstract Builder type(@Nullable @IncidentType String str);
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface ImpactType {
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface IncidentType {
    }

    public static Builder builder() {
        return new C$AutoValue_Incident.Builder();
    }

    public static Incident fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (Incident) gsonBuilder.create().fromJson(str, Incident.class);
    }

    public static TypeAdapter<Incident> typeAdapter(Gson gson) {
        return new AutoValue_Incident.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName("affected_road_names")
    public abstract List<String> affectedRoadNames();

    @Nullable
    @SerializedName("alertc_codes")
    public abstract List<Integer> alertcCodes();

    @Nullable
    public abstract Boolean closed();

    @Nullable
    public abstract Congestion congestion();

    @Nullable
    @SerializedName("iso_3166_1_alpha2")
    public abstract String countryCodeAlpha2();

    @Nullable
    @SerializedName("iso_3166_1_alpha3")
    public abstract String countryCodeAlpha3();

    @Nullable
    @SerializedName("creation_time")
    public abstract String creationTime();

    @Nullable
    public abstract String description();

    @Nullable
    @SerializedName(f.f46313q)
    public abstract String endTime();

    @Nullable
    @SerializedName("geometry_index_end")
    public abstract Integer geometryIndexEnd();

    @Nullable
    @SerializedName("geometry_index_start")
    public abstract Integer geometryIndexStart();

    @NonNull
    public abstract String id();

    @Nullable
    @ImpactType
    public abstract String impact();

    @Nullable
    @SerializedName("lanes_blocked")
    public abstract List<String> lanesBlocked();

    @Nullable
    @SerializedName("long_description")
    public abstract String longDescription();

    @Nullable
    @SerializedName("num_lanes_blocked")
    public abstract Integer numLanesBlocked();

    @Nullable
    @SerializedName(f.f46312p)
    public abstract String startTime();

    @Nullable
    @SerializedName("sub_type")
    public abstract String subType();

    @Nullable
    @SerializedName("sub_type_description")
    public abstract String subTypeDescription();

    public abstract Builder toBuilder();

    @Nullable
    @SerializedName("traffic_codes")
    public abstract TrafficCodes trafficCodes();

    @Nullable
    @IncidentType
    public abstract String type();
}
