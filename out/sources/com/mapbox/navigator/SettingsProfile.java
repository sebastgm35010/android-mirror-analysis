package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class SettingsProfile implements Serializable {

    @NonNull
    private final ProfileApplication application;

    @NonNull
    private final ProfilePlatform platform;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public SettingsProfile(@NonNull ProfileApplication profileApplication, @NonNull ProfilePlatform profilePlatform) {
        this.application = profileApplication;
        this.platform = profilePlatform;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SettingsProfile settingsProfile = (SettingsProfile) obj;
        return Objects.equals(this.application, settingsProfile.application) && Objects.equals(this.platform, settingsProfile.platform);
    }

    @NonNull
    public ProfileApplication getApplication() {
        return this.application;
    }

    @NonNull
    public ProfilePlatform getPlatform() {
        return this.platform;
    }

    public int hashCode() {
        return Objects.hash(this.application, this.platform);
    }

    public String toString() {
        return "[application: " + RecordUtils.fieldToString(this.application) + ", platform: " + RecordUtils.fieldToString(this.platform) + "]";
    }
}
