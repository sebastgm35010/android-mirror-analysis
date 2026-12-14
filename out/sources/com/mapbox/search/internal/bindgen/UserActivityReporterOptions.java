package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class UserActivityReporterOptions implements Serializable {

    @NonNull
    private final String accessToken;

    @Nullable
    private final String eventsUrl;
    private final long sendEventsDebounce;
    private final long sendEventsInterval;

    @NonNull
    private final String userAgent;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public UserActivityReporterOptions(@NonNull String str, @NonNull String str2, @Nullable String str3, long j7, long j8) {
        this.accessToken = str;
        this.userAgent = str2;
        this.eventsUrl = str3;
        this.sendEventsDebounce = j7;
        this.sendEventsInterval = j8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UserActivityReporterOptions userActivityReporterOptions = (UserActivityReporterOptions) obj;
        return Objects.equals(this.accessToken, userActivityReporterOptions.accessToken) && Objects.equals(this.userAgent, userActivityReporterOptions.userAgent) && Objects.equals(this.eventsUrl, userActivityReporterOptions.eventsUrl) && this.sendEventsDebounce == userActivityReporterOptions.sendEventsDebounce && this.sendEventsInterval == userActivityReporterOptions.sendEventsInterval;
    }

    @NonNull
    public String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public String getEventsUrl() {
        return this.eventsUrl;
    }

    public long getSendEventsDebounce() {
        return this.sendEventsDebounce;
    }

    public long getSendEventsInterval() {
        return this.sendEventsInterval;
    }

    @NonNull
    public String getUserAgent() {
        return this.userAgent;
    }

    public int hashCode() {
        return Objects.hash(this.accessToken, this.userAgent, this.eventsUrl, Long.valueOf(this.sendEventsDebounce), Long.valueOf(this.sendEventsInterval));
    }

    public String toString() {
        return "[accessToken: " + RecordUtils.fieldToString(this.accessToken) + ", userAgent: " + RecordUtils.fieldToString(this.userAgent) + ", eventsUrl: " + RecordUtils.fieldToString(this.eventsUrl) + ", sendEventsDebounce: " + RecordUtils.fieldToString(Long.valueOf(this.sendEventsDebounce)) + ", sendEventsInterval: " + RecordUtils.fieldToString(Long.valueOf(this.sendEventsInterval)) + "]";
    }

    public UserActivityReporterOptions(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        this.accessToken = str;
        this.userAgent = str2;
        this.eventsUrl = str3;
        this.sendEventsDebounce = 5L;
        this.sendEventsInterval = 86400L;
    }
}
