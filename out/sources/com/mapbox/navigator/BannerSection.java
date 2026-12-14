package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class BannerSection implements Serializable {

    @Nullable
    private final List<BannerComponent> components;

    @Nullable
    private final Integer degrees;

    @Nullable
    private final String drivingSide;

    @Nullable
    private final String modifier;

    @NonNull
    private final String text;

    @Nullable
    private final String type;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public BannerSection(@NonNull String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable String str4, @Nullable List<BannerComponent> list) {
        this.text = str;
        this.type = str2;
        this.modifier = str3;
        this.degrees = num;
        this.drivingSide = str4;
        this.components = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BannerSection bannerSection = (BannerSection) obj;
        return Objects.equals(this.text, bannerSection.text) && Objects.equals(this.type, bannerSection.type) && Objects.equals(this.modifier, bannerSection.modifier) && Objects.equals(this.degrees, bannerSection.degrees) && Objects.equals(this.drivingSide, bannerSection.drivingSide) && Objects.equals(this.components, bannerSection.components);
    }

    @Nullable
    public List<BannerComponent> getComponents() {
        return this.components;
    }

    @Nullable
    public Integer getDegrees() {
        return this.degrees;
    }

    @Nullable
    public String getDrivingSide() {
        return this.drivingSide;
    }

    @Nullable
    public String getModifier() {
        return this.modifier;
    }

    @NonNull
    public String getText() {
        return this.text;
    }

    @Nullable
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.text, this.type, this.modifier, this.degrees, this.drivingSide, this.components);
    }

    public String toString() {
        return "[text: " + RecordUtils.fieldToString(this.text) + ", type: " + RecordUtils.fieldToString(this.type) + ", modifier: " + RecordUtils.fieldToString(this.modifier) + ", degrees: " + RecordUtils.fieldToString(this.degrees) + ", drivingSide: " + RecordUtils.fieldToString(this.drivingSide) + ", components: " + RecordUtils.fieldToString(this.components) + "]";
    }
}
