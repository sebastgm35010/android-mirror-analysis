package com.mapbox.navigation.base.options;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0013B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/base/options/DeviceProfile;", "", "customConfig", "", "deviceType", "Lcom/mapbox/navigation/base/options/DeviceType;", "(Ljava/lang/String;Lcom/mapbox/navigation/base/options/DeviceType;)V", "getCustomConfig", "()Ljava/lang/String;", "getDeviceType", "()Lcom/mapbox/navigation/base/options/DeviceType;", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/base/options/DeviceProfile$Builder;", "toString", "Builder", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DeviceProfile {

    @NotNull
    private final String customConfig;

    @NotNull
    private final DeviceType deviceType;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/base/options/DeviceProfile$Builder;", "", "()V", "customConfig", "", "deviceType", "Lcom/mapbox/navigation/base/options/DeviceType;", "build", "Lcom/mapbox/navigation/base/options/DeviceProfile;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private String customConfig = "";

        @NotNull
        private DeviceType deviceType = DeviceType.HANDHELD;

        @NotNull
        public final DeviceProfile build() {
            return new DeviceProfile(this.customConfig, this.deviceType, null);
        }

        @NotNull
        public final Builder customConfig(@NotNull String customConfig) {
            Intrinsics.j(customConfig, "customConfig");
            this.customConfig = customConfig;
            return this;
        }

        @NotNull
        public final Builder deviceType(@NotNull DeviceType deviceType) {
            Intrinsics.j(deviceType, "deviceType");
            this.deviceType = deviceType;
            return this;
        }
    }

    public /* synthetic */ DeviceProfile(String str, DeviceType deviceType, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, deviceType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(DeviceProfile.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.options.DeviceProfile");
        }
        DeviceProfile deviceProfile = (DeviceProfile) other;
        return Intrinsics.e(this.customConfig, deviceProfile.customConfig) && this.deviceType == deviceProfile.deviceType;
    }

    @NotNull
    public final String getCustomConfig() {
        return this.customConfig;
    }

    @NotNull
    public final DeviceType getDeviceType() {
        return this.deviceType;
    }

    public int hashCode() {
        return (this.customConfig.hashCode() * 31) + this.deviceType.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().customConfig(this.customConfig).deviceType(this.deviceType);
    }

    @NotNull
    public String toString() {
        return "DeviceProfile(customConfig='" + this.customConfig + "', deviceType=" + this.deviceType + ')';
    }

    private DeviceProfile(String str, DeviceType deviceType) {
        this.customConfig = str;
        this.deviceType = deviceType;
    }
}
