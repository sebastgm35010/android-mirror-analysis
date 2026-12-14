package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class TurnstileEvent implements Serializable {

    @NonNull
    private final String sdkIdentifier;

    @NonNull
    private final String sdkVersion;

    @NonNull
    private final UserSKUIdentifier skuId;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TurnstileEvent(@NonNull UserSKUIdentifier userSKUIdentifier, @NonNull String str, @NonNull String str2) {
        this.skuId = userSKUIdentifier;
        this.sdkIdentifier = str;
        this.sdkVersion = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TurnstileEvent turnstileEvent = (TurnstileEvent) obj;
        return Objects.equals(this.skuId, turnstileEvent.skuId) && Objects.equals(this.sdkIdentifier, turnstileEvent.sdkIdentifier) && Objects.equals(this.sdkVersion, turnstileEvent.sdkVersion);
    }

    @NonNull
    public String getSdkIdentifier() {
        return this.sdkIdentifier;
    }

    @NonNull
    public String getSdkVersion() {
        return this.sdkVersion;
    }

    @NonNull
    public UserSKUIdentifier getSkuId() {
        return this.skuId;
    }

    public int hashCode() {
        return Objects.hash(this.skuId, this.sdkIdentifier, this.sdkVersion);
    }

    public String toString() {
        return "[skuId: " + RecordUtils.fieldToString(this.skuId) + ", sdkIdentifier: " + RecordUtils.fieldToString(this.sdkIdentifier) + ", sdkVersion: " + RecordUtils.fieldToString(this.sdkVersion) + "]";
    }
}
