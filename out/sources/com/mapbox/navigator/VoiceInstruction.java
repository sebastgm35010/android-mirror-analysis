package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class VoiceInstruction implements Serializable {

    @NonNull
    private final String announcement;
    private final int index;
    private final float remainingStepDistance;

    @NonNull
    private final String ssmlAnnouncement;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public VoiceInstruction(@NonNull String str, @NonNull String str2, float f7, int i7) {
        this.ssmlAnnouncement = str;
        this.announcement = str2;
        this.remainingStepDistance = f7;
        this.index = i7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VoiceInstruction voiceInstruction = (VoiceInstruction) obj;
        return Objects.equals(this.ssmlAnnouncement, voiceInstruction.ssmlAnnouncement) && Objects.equals(this.announcement, voiceInstruction.announcement) && Double.compare((double) this.remainingStepDistance, (double) voiceInstruction.remainingStepDistance) == 0 && this.index == voiceInstruction.index;
    }

    @NonNull
    public String getAnnouncement() {
        return this.announcement;
    }

    public int getIndex() {
        return this.index;
    }

    public float getRemainingStepDistance() {
        return this.remainingStepDistance;
    }

    @NonNull
    public String getSsmlAnnouncement() {
        return this.ssmlAnnouncement;
    }

    public int hashCode() {
        return Objects.hash(this.ssmlAnnouncement, this.announcement, Float.valueOf(this.remainingStepDistance), Integer.valueOf(this.index));
    }

    public String toString() {
        return "[ssmlAnnouncement: " + RecordUtils.fieldToString(this.ssmlAnnouncement) + ", announcement: " + RecordUtils.fieldToString(this.announcement) + ", remainingStepDistance: " + RecordUtils.fieldToString(Float.valueOf(this.remainingStepDistance)) + ", index: " + RecordUtils.fieldToString(Integer.valueOf(this.index)) + "]";
    }
}
