package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class EngineOptions implements Serializable {

    @NonNull
    private final String accessToken;

    @Nullable
    private final ApiType apiType;

    @Nullable
    private final String baseUrl;

    @Nullable
    private final String eventsUrl;

    @Nullable
    private final String userAgent;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public EngineOptions(@NonNull String str, @Nullable String str2, @Nullable ApiType apiType, @Nullable String str3, @Nullable String str4) {
        this.accessToken = str;
        this.baseUrl = str2;
        this.apiType = apiType;
        this.userAgent = str3;
        this.eventsUrl = str4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EngineOptions engineOptions = (EngineOptions) obj;
        return Objects.equals(this.accessToken, engineOptions.accessToken) && Objects.equals(this.baseUrl, engineOptions.baseUrl) && Objects.equals(this.apiType, engineOptions.apiType) && Objects.equals(this.userAgent, engineOptions.userAgent) && Objects.equals(this.eventsUrl, engineOptions.eventsUrl);
    }

    @NonNull
    public String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public ApiType getApiType() {
        return this.apiType;
    }

    @Nullable
    public String getBaseUrl() {
        return this.baseUrl;
    }

    @Nullable
    public String getEventsUrl() {
        return this.eventsUrl;
    }

    @Nullable
    public String getUserAgent() {
        return this.userAgent;
    }

    public int hashCode() {
        return Objects.hash(this.accessToken, this.baseUrl, this.apiType, this.userAgent, this.eventsUrl);
    }

    public String toString() {
        return "[accessToken: " + RecordUtils.fieldToString(this.accessToken) + ", baseUrl: " + RecordUtils.fieldToString(this.baseUrl) + ", apiType: " + RecordUtils.fieldToString(this.apiType) + ", userAgent: " + RecordUtils.fieldToString(this.userAgent) + ", eventsUrl: " + RecordUtils.fieldToString(this.eventsUrl) + "]";
    }
}
