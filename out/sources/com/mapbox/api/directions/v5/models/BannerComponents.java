package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class BannerComponents extends DirectionsJsonObject implements Comparable<BannerComponents> {
    public static final String AFTERTOLL = "aftertoll";
    public static final String CITYREAL = "cityreal";
    public static final String DELIMITER = "delimiter";
    public static final String EXIT = "exit";
    public static final String EXIT_NUMBER = "exit-number";
    public static final String EXPRESSWAY_ENTRANCE = "entrance";
    public static final String EXPRESSWAY_EXIT = "exit";
    public static final String GUIDANCE_VIEW = "guidance-view";
    public static final String ICON = "icon";
    public static final String JCT = "jct";
    public static final String LANE = "lane";
    public static final String SAPA = "sapa";
    public static final String SAPAGUIDEMAP = "sapaguidemap";
    public static final String SIGNBOARD = "signboard";
    public static final String TEXT = "text";
    public static final String TOLLBRANCH = "tollbranch";

    @Retention(RetentionPolicy.CLASS)
    public @interface BannerComponentsSubType {
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface BannerComponentsType {
    }

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        public abstract Builder abbreviation(@Nullable String str);

        public abstract Builder abbreviationPriority(@Nullable Integer num);

        public abstract Builder active(Boolean bool);

        public abstract Builder activeDirection(String str);

        public abstract BannerComponents build();

        public abstract Builder directions(List<String> list);

        public abstract Builder imageBaseUrl(@Nullable String str);

        public abstract Builder imageUrl(@Nullable String str);

        public abstract Builder mapboxShield(@Nullable MapboxShield mapboxShield);

        @NonNull
        @BannerComponentsType
        public abstract Builder subType(@Nullable @BannerComponentsSubType String str);

        public abstract Builder text(@NonNull String str);

        public abstract Builder type(@NonNull @BannerComponentsType String str);
    }

    public static Builder builder() {
        return new C$AutoValue_BannerComponents.Builder();
    }

    public static BannerComponents fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (BannerComponents) gsonBuilder.create().fromJson(str, BannerComponents.class);
    }

    public static TypeAdapter<BannerComponents> typeAdapter(Gson gson) {
        return new AutoValue_BannerComponents.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName("abbr")
    public abstract String abbreviation();

    @Nullable
    @SerializedName("abbr_priority")
    public abstract Integer abbreviationPriority();

    @Nullable
    public abstract Boolean active();

    @Nullable
    @SerializedName("active_direction")
    public abstract String activeDirection();

    @Nullable
    public abstract List<String> directions();

    @Nullable
    @SerializedName("imageBaseURL")
    public abstract String imageBaseUrl();

    @Nullable
    @SerializedName("imageURL")
    public abstract String imageUrl();

    @Nullable
    @SerializedName("mapbox_shield")
    public abstract MapboxShield mapboxShield();

    @Nullable
    @BannerComponentsSubType
    public abstract String subType();

    @NonNull
    public abstract String text();

    public abstract Builder toBuilder();

    @NonNull
    @BannerComponentsType
    public abstract String type();

    @Override // java.lang.Comparable
    public int compareTo(BannerComponents bannerComponents) {
        Integer numAbbreviationPriority = abbreviationPriority();
        Integer numAbbreviationPriority2 = bannerComponents.abbreviationPriority();
        if (numAbbreviationPriority == null && numAbbreviationPriority2 == null) {
            return 0;
        }
        if (numAbbreviationPriority == null) {
            return 1;
        }
        if (numAbbreviationPriority2 == null) {
            return -1;
        }
        return numAbbreviationPriority.compareTo(numAbbreviationPriority2);
    }
}
