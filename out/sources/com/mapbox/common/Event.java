package com.mapbox.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.experimental.DeferredDeliveryRequestOptions;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class Event implements Serializable {

    @NonNull
    private final Value attributes;

    @Nullable
    private final DeferredDeliveryRequestOptions deferredOptions;

    @NonNull
    private EventPriority priority;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public Event(@NonNull EventPriority eventPriority, @NonNull Value value, @Nullable DeferredDeliveryRequestOptions deferredDeliveryRequestOptions) {
        this.priority = eventPriority;
        this.attributes = value;
        this.deferredOptions = deferredDeliveryRequestOptions;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Event event = (Event) obj;
        return Objects.equals(this.priority, event.priority) && Objects.equals(this.attributes, event.attributes) && Objects.equals(this.deferredOptions, event.deferredOptions);
    }

    @NonNull
    public Value getAttributes() {
        return this.attributes;
    }

    @Nullable
    public DeferredDeliveryRequestOptions getDeferredOptions() {
        return this.deferredOptions;
    }

    @NonNull
    public EventPriority getPriority() {
        return this.priority;
    }

    public int hashCode() {
        return Objects.hash(this.priority, this.attributes, this.deferredOptions);
    }

    public void setPriority(@NonNull EventPriority eventPriority) {
        this.priority = eventPriority;
    }

    public String toString() {
        return "[priority: " + RecordUtils.fieldToString(this.priority) + ", attributes: " + RecordUtils.fieldToString(this.attributes) + ", deferredOptions: " + RecordUtils.fieldToString(this.deferredOptions) + "]";
    }

    public Event(@NonNull Value value, @Nullable DeferredDeliveryRequestOptions deferredDeliveryRequestOptions) {
        this.attributes = value;
        this.deferredOptions = deferredDeliveryRequestOptions;
        this.priority = EventPriority.QUEUED;
    }
}
