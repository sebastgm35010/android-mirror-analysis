package com.mapbox.navigation.base.options;

import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0015B+\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/base/options/EventsAppMetadata;", "", "name", "", WiseOpenHianalyticsData.UNION_VERSION, "userId", "sessionId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getSessionId", "getUserId", "getVersion", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/base/options/EventsAppMetadata$Builder;", "toString", "Builder", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EventsAppMetadata {

    @NotNull
    private final String name;

    @Nullable
    private final String sessionId;

    @Nullable
    private final String userId;

    @NotNull
    private final String version;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/base/options/EventsAppMetadata$Builder;", "", "name", "", WiseOpenHianalyticsData.UNION_VERSION, "(Ljava/lang/String;Ljava/lang/String;)V", "sessionId", "userId", "build", "Lcom/mapbox/navigation/base/options/EventsAppMetadata;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private final String name;

        @Nullable
        private String sessionId;

        @Nullable
        private String userId;

        @NotNull
        private final String version;

        public Builder(@NotNull String name, @NotNull String version) {
            Intrinsics.j(name, "name");
            Intrinsics.j(version, "version");
            this.name = name;
            this.version = version;
        }

        @NotNull
        public final EventsAppMetadata build() {
            if (this.name.length() > 0 || this.version.length() > 0) {
                return new EventsAppMetadata(this.name, this.version, this.userId, this.sessionId, null);
            }
            throw new IllegalStateException("Value should be non-empty.".toString());
        }

        @NotNull
        public final Builder sessionId(@Nullable String sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        @NotNull
        public final Builder userId(@Nullable String userId) {
            this.userId = userId;
            return this;
        }
    }

    public /* synthetic */ EventsAppMetadata(String str, String str2, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(EventsAppMetadata.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.options.EventsAppMetadata");
        }
        EventsAppMetadata eventsAppMetadata = (EventsAppMetadata) other;
        return Intrinsics.e(this.name, eventsAppMetadata.name) && Intrinsics.e(this.version, eventsAppMetadata.version) && Intrinsics.e(this.userId, eventsAppMetadata.userId) && Intrinsics.e(this.sessionId, eventsAppMetadata.sessionId);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getSessionId() {
        return this.sessionId;
    }

    @Nullable
    public final String getUserId() {
        return this.userId;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = ((this.name.hashCode() * 31) + this.version.hashCode()) * 31;
        String str = this.userId;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.sessionId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder(this.name, this.version);
        builder.userId(getUserId());
        builder.sessionId(getSessionId());
        return builder;
    }

    @NotNull
    public String toString() {
        return "EventsAppMetadata(name='" + this.name + "', version='" + this.version + "', userId='" + ((Object) this.userId) + "', sessionId='" + ((Object) this.sessionId) + "')";
    }

    private EventsAppMetadata(String str, String str2, String str3, String str4) {
        this.name = str;
        this.version = str2;
        this.userId = str3;
        this.sessionId = str4;
    }
}
