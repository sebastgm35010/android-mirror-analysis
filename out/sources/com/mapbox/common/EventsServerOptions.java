package com.mapbox.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.experimental.DeferredDeliveryServiceOptions;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class EventsServerOptions implements Serializable {

    @Nullable
    private final DeferredDeliveryServiceOptions deferredDeliveryServiceOptions;

    @NonNull
    private final String token;

    @NonNull
    private final String userAgentFragment;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public EventsServerOptions(@NonNull String str, @NonNull String str2, @Nullable DeferredDeliveryServiceOptions deferredDeliveryServiceOptions) {
        this.token = str;
        this.userAgentFragment = str2;
        this.deferredDeliveryServiceOptions = deferredDeliveryServiceOptions;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EventsServerOptions eventsServerOptions = (EventsServerOptions) obj;
        return Objects.equals(this.token, eventsServerOptions.token) && Objects.equals(this.userAgentFragment, eventsServerOptions.userAgentFragment) && Objects.equals(this.deferredDeliveryServiceOptions, eventsServerOptions.deferredDeliveryServiceOptions);
    }

    @Nullable
    public DeferredDeliveryServiceOptions getDeferredDeliveryServiceOptions() {
        return this.deferredDeliveryServiceOptions;
    }

    @NonNull
    public String getToken() {
        return this.token;
    }

    @NonNull
    public String getUserAgentFragment() {
        return this.userAgentFragment;
    }

    public int hashCode() {
        return Objects.hash(this.token, this.userAgentFragment, this.deferredDeliveryServiceOptions);
    }

    public String toString() {
        return "[token: " + RecordUtils.fieldToString(this.token) + ", userAgentFragment: " + RecordUtils.fieldToString(this.userAgentFragment) + ", deferredDeliveryServiceOptions: " + RecordUtils.fieldToString(this.deferredDeliveryServiceOptions) + "]";
    }
}
