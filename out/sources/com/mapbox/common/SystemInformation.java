package com.mapbox.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class SystemInformation implements Serializable {

    @NonNull
    private final String applicationBuildNumber;

    @NonNull
    private final String applicationCachePath;

    @NonNull
    private final String applicationDataPath;

    @NonNull
    private final String applicationName;

    @Nullable
    private final String applicationPackage;

    @NonNull
    private final String applicationVersion;

    @Nullable
    private final String defaultMapboxAccessToken;

    @NonNull
    private final String device;
    private final boolean isPhysicalDevice;

    @NonNull
    private final Platform platform;

    @NonNull
    private final String platformName;

    @NonNull
    private final String platformVersion;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public SystemInformation(@NonNull Platform platform, @NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable String str4, @NonNull String str5, @NonNull String str6, @NonNull String str7, @NonNull String str8, boolean z6, @Nullable String str9, @NonNull String str10) {
        this.platform = platform;
        this.platformName = str;
        this.platformVersion = str2;
        this.applicationName = str3;
        this.applicationPackage = str4;
        this.applicationVersion = str5;
        this.applicationBuildNumber = str6;
        this.device = str7;
        this.applicationDataPath = str8;
        this.isPhysicalDevice = z6;
        this.defaultMapboxAccessToken = str9;
        this.applicationCachePath = str10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SystemInformation systemInformation = (SystemInformation) obj;
        return Objects.equals(this.platform, systemInformation.platform) && Objects.equals(this.platformName, systemInformation.platformName) && Objects.equals(this.platformVersion, systemInformation.platformVersion) && Objects.equals(this.applicationName, systemInformation.applicationName) && Objects.equals(this.applicationPackage, systemInformation.applicationPackage) && Objects.equals(this.applicationVersion, systemInformation.applicationVersion) && Objects.equals(this.applicationBuildNumber, systemInformation.applicationBuildNumber) && Objects.equals(this.device, systemInformation.device) && Objects.equals(this.applicationDataPath, systemInformation.applicationDataPath) && this.isPhysicalDevice == systemInformation.isPhysicalDevice && Objects.equals(this.defaultMapboxAccessToken, systemInformation.defaultMapboxAccessToken) && Objects.equals(this.applicationCachePath, systemInformation.applicationCachePath);
    }

    @NonNull
    public String getApplicationBuildNumber() {
        return this.applicationBuildNumber;
    }

    @NonNull
    public String getApplicationCachePath() {
        return this.applicationCachePath;
    }

    @NonNull
    public String getApplicationDataPath() {
        return this.applicationDataPath;
    }

    @NonNull
    public String getApplicationName() {
        return this.applicationName;
    }

    @Nullable
    public String getApplicationPackage() {
        return this.applicationPackage;
    }

    @NonNull
    public String getApplicationVersion() {
        return this.applicationVersion;
    }

    @Nullable
    public String getDefaultMapboxAccessToken() {
        return this.defaultMapboxAccessToken;
    }

    @NonNull
    public String getDevice() {
        return this.device;
    }

    public boolean getIsPhysicalDevice() {
        return this.isPhysicalDevice;
    }

    @NonNull
    public Platform getPlatform() {
        return this.platform;
    }

    @NonNull
    public String getPlatformName() {
        return this.platformName;
    }

    @NonNull
    public String getPlatformVersion() {
        return this.platformVersion;
    }

    public int hashCode() {
        return Objects.hash(this.platform, this.platformName, this.platformVersion, this.applicationName, this.applicationPackage, this.applicationVersion, this.applicationBuildNumber, this.device, this.applicationDataPath, Boolean.valueOf(this.isPhysicalDevice), this.defaultMapboxAccessToken, this.applicationCachePath);
    }

    public String toString() {
        return "[platform: " + RecordUtils.fieldToString(this.platform) + ", platformName: " + RecordUtils.fieldToString(this.platformName) + ", platformVersion: " + RecordUtils.fieldToString(this.platformVersion) + ", applicationName: " + RecordUtils.fieldToString(this.applicationName) + ", applicationPackage: " + RecordUtils.fieldToString(this.applicationPackage) + ", applicationVersion: " + RecordUtils.fieldToString(this.applicationVersion) + ", applicationBuildNumber: " + RecordUtils.fieldToString(this.applicationBuildNumber) + ", device: " + RecordUtils.fieldToString(this.device) + ", applicationDataPath: " + RecordUtils.fieldToString(this.applicationDataPath) + ", isPhysicalDevice: " + RecordUtils.fieldToString(Boolean.valueOf(this.isPhysicalDevice)) + ", defaultMapboxAccessToken: " + RecordUtils.fieldToString(this.defaultMapboxAccessToken) + ", applicationCachePath: " + RecordUtils.fieldToString(this.applicationCachePath) + "]";
    }
}
