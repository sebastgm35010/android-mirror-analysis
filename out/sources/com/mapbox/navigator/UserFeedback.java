package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class UserFeedback implements Serializable {

    @NonNull
    private final String description;

    @NonNull
    private final List<String> feedbackSubType;

    @NonNull
    private final String feedbackType;

    @Nullable
    private final ScreenshotFormat screenshot;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public UserFeedback(@NonNull String str, @NonNull List<String> list, @NonNull String str2, @Nullable ScreenshotFormat screenshotFormat) {
        this.feedbackType = str;
        this.feedbackSubType = list;
        this.description = str2;
        this.screenshot = screenshotFormat;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UserFeedback userFeedback = (UserFeedback) obj;
        return Objects.equals(this.feedbackType, userFeedback.feedbackType) && Objects.equals(this.feedbackSubType, userFeedback.feedbackSubType) && Objects.equals(this.description, userFeedback.description) && Objects.equals(this.screenshot, userFeedback.screenshot);
    }

    @NonNull
    public String getDescription() {
        return this.description;
    }

    @NonNull
    public List<String> getFeedbackSubType() {
        return this.feedbackSubType;
    }

    @NonNull
    public String getFeedbackType() {
        return this.feedbackType;
    }

    @Nullable
    public ScreenshotFormat getScreenshot() {
        return this.screenshot;
    }

    public int hashCode() {
        return Objects.hash(this.feedbackType, this.feedbackSubType, this.description, this.screenshot);
    }

    public String toString() {
        return "[feedbackType: " + RecordUtils.fieldToString(this.feedbackType) + ", feedbackSubType: " + RecordUtils.fieldToString(this.feedbackSubType) + ", description: " + RecordUtils.fieldToString(this.description) + ", screenshot: " + RecordUtils.fieldToString(this.screenshot) + "]";
    }
}
