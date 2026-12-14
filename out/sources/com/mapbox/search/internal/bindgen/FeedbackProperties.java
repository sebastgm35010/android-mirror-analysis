package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class FeedbackProperties implements Serializable {

    @Nullable
    private final String appSessionId;

    @Nullable
    private final String appUserId;

    @Nullable
    private final String feedbackId;

    @NonNull
    private final String feedbackReason;

    @Nullable
    private final String feedbackText;
    private final boolean isTest;

    @Nullable
    private final Point reportLocation;

    @Nullable
    private final byte[] screenshot;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public FeedbackProperties(@NonNull String str, @Nullable String str2, @Nullable byte[] bArr, @Nullable Point point, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z6) {
        this.feedbackReason = str;
        this.feedbackText = str2;
        this.screenshot = bArr;
        this.reportLocation = point;
        this.appUserId = str3;
        this.appSessionId = str4;
        this.feedbackId = str5;
        this.isTest = z6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FeedbackProperties feedbackProperties = (FeedbackProperties) obj;
        return Objects.equals(this.feedbackReason, feedbackProperties.feedbackReason) && Objects.equals(this.feedbackText, feedbackProperties.feedbackText) && Objects.equals(this.screenshot, feedbackProperties.screenshot) && Objects.equals(this.reportLocation, feedbackProperties.reportLocation) && Objects.equals(this.appUserId, feedbackProperties.appUserId) && Objects.equals(this.appSessionId, feedbackProperties.appSessionId) && Objects.equals(this.feedbackId, feedbackProperties.feedbackId) && this.isTest == feedbackProperties.isTest;
    }

    @Nullable
    public String getAppSessionId() {
        return this.appSessionId;
    }

    @Nullable
    public String getAppUserId() {
        return this.appUserId;
    }

    @Nullable
    public String getFeedbackId() {
        return this.feedbackId;
    }

    @NonNull
    public String getFeedbackReason() {
        return this.feedbackReason;
    }

    @Nullable
    public String getFeedbackText() {
        return this.feedbackText;
    }

    public boolean getIsTest() {
        return this.isTest;
    }

    @Nullable
    public Point getReportLocation() {
        return this.reportLocation;
    }

    @Nullable
    public byte[] getScreenshot() {
        return this.screenshot;
    }

    public int hashCode() {
        return Objects.hash(this.feedbackReason, this.feedbackText, this.screenshot, this.reportLocation, this.appUserId, this.appSessionId, this.feedbackId, Boolean.valueOf(this.isTest));
    }

    public String toString() {
        return "[feedbackReason: " + RecordUtils.fieldToString(this.feedbackReason) + ", feedbackText: " + RecordUtils.fieldToString(this.feedbackText) + ", screenshot: " + RecordUtils.fieldToString(this.screenshot) + ", reportLocation: " + RecordUtils.fieldToString(this.reportLocation) + ", appUserId: " + RecordUtils.fieldToString(this.appUserId) + ", appSessionId: " + RecordUtils.fieldToString(this.appSessionId) + ", feedbackId: " + RecordUtils.fieldToString(this.feedbackId) + ", isTest: " + RecordUtils.fieldToString(Boolean.valueOf(this.isTest)) + "]";
    }
}
