package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class BannerComponent implements Serializable {

    @Nullable
    private final String abbr;

    @Nullable
    private final Integer abbrPriority;

    @Nullable
    private final Boolean active;

    @Nullable
    private final String activeDirection;

    @Nullable
    private final List<String> directions;

    @Nullable
    private final String imageBaseUrl;

    @Nullable
    private final String imageURL;

    @Nullable
    private final Shield shield;

    @Nullable
    private final BannerComponentSubType subType;

    @NonNull
    private final String text;

    @NonNull
    private final String type;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public BannerComponent(@NonNull String str, @NonNull String str2, @Nullable String str3, @Nullable Integer num, @Nullable String str4, @Nullable Boolean bool, @Nullable List<String> list, @Nullable String str5, @Nullable String str6, @Nullable BannerComponentSubType bannerComponentSubType, @Nullable Shield shield) {
        this.type = str;
        this.text = str2;
        this.abbr = str3;
        this.abbrPriority = num;
        this.imageBaseUrl = str4;
        this.active = bool;
        this.directions = list;
        this.activeDirection = str5;
        this.imageURL = str6;
        this.subType = bannerComponentSubType;
        this.shield = shield;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BannerComponent bannerComponent = (BannerComponent) obj;
        return Objects.equals(this.type, bannerComponent.type) && Objects.equals(this.text, bannerComponent.text) && Objects.equals(this.abbr, bannerComponent.abbr) && Objects.equals(this.abbrPriority, bannerComponent.abbrPriority) && Objects.equals(this.imageBaseUrl, bannerComponent.imageBaseUrl) && Objects.equals(this.active, bannerComponent.active) && Objects.equals(this.directions, bannerComponent.directions) && Objects.equals(this.activeDirection, bannerComponent.activeDirection) && Objects.equals(this.imageURL, bannerComponent.imageURL) && Objects.equals(this.subType, bannerComponent.subType) && Objects.equals(this.shield, bannerComponent.shield);
    }

    @Nullable
    public String getAbbr() {
        return this.abbr;
    }

    @Nullable
    public Integer getAbbrPriority() {
        return this.abbrPriority;
    }

    @Nullable
    public Boolean getActive() {
        return this.active;
    }

    @Nullable
    public String getActiveDirection() {
        return this.activeDirection;
    }

    @Nullable
    public List<String> getDirections() {
        return this.directions;
    }

    @Nullable
    public String getImageBaseUrl() {
        return this.imageBaseUrl;
    }

    @Nullable
    public String getImageURL() {
        return this.imageURL;
    }

    @Nullable
    public Shield getShield() {
        return this.shield;
    }

    @Nullable
    public BannerComponentSubType getSubType() {
        return this.subType;
    }

    @NonNull
    public String getText() {
        return this.text;
    }

    @NonNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.type, this.text, this.abbr, this.abbrPriority, this.imageBaseUrl, this.active, this.directions, this.activeDirection, this.imageURL, this.subType, this.shield);
    }

    public String toString() {
        return "[type: " + RecordUtils.fieldToString(this.type) + ", text: " + RecordUtils.fieldToString(this.text) + ", abbr: " + RecordUtils.fieldToString(this.abbr) + ", abbrPriority: " + RecordUtils.fieldToString(this.abbrPriority) + ", imageBaseUrl: " + RecordUtils.fieldToString(this.imageBaseUrl) + ", active: " + RecordUtils.fieldToString(this.active) + ", directions: " + RecordUtils.fieldToString(this.directions) + ", activeDirection: " + RecordUtils.fieldToString(this.activeDirection) + ", imageURL: " + RecordUtils.fieldToString(this.imageURL) + ", subType: " + RecordUtils.fieldToString(this.subType) + ", shield: " + RecordUtils.fieldToString(this.shield) + "]";
    }
}
