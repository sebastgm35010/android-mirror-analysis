package com.mapbox.navigation.copilot;

import androidx.annotation.Keep;
import com.mapbox.common.TelemetrySystemUtils;
import com.umeng.analytics.AnalyticsConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jn\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\nHÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000f\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000f¨\u0006/"}, d2 = {"Lcom/mapbox/navigation/copilot/AttachmentMetadata;", "", "name", "", "created", "fileId", "format", "type", "sessionId", "size", "", AnalyticsConfig.RTD_START_TIME, "endTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getCreated", "()Ljava/lang/String;", "getEndTime", "setEndTime", "(Ljava/lang/String;)V", "getFileId", "getFormat", "getName", "getSessionId", "getSize", "()Ljava/lang/Integer;", "setSize", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getStartTime", "setStartTime", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/mapbox/navigation/copilot/AttachmentMetadata;", "equals", "", "other", "hashCode", "toString", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class AttachmentMetadata {

    @NotNull
    private final String created;

    @Nullable
    private String endTime;

    @NotNull
    private final String fileId;

    @NotNull
    private final String format;

    @NotNull
    private final String name;

    @NotNull
    private final String sessionId;

    @Nullable
    private Integer size;

    @Nullable
    private String startTime;

    @NotNull
    private final String type;

    public AttachmentMetadata(@NotNull String name, @NotNull String created, @NotNull String fileId, @NotNull String format, @NotNull String type, @NotNull String sessionId, @Nullable Integer num, @Nullable String str, @Nullable String str2) {
        Intrinsics.j(name, "name");
        Intrinsics.j(created, "created");
        Intrinsics.j(fileId, "fileId");
        Intrinsics.j(format, "format");
        Intrinsics.j(type, "type");
        Intrinsics.j(sessionId, "sessionId");
        this.name = name;
        this.created = created;
        this.fileId = fileId;
        this.format = format;
        this.type = type;
        this.sessionId = sessionId;
        this.size = num;
        this.startTime = str;
        this.endTime = str2;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCreated() {
        return this.created;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFileId() {
        return this.fileId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFormat() {
        return this.format;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getSize() {
        return this.size;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final AttachmentMetadata copy(@NotNull String name, @NotNull String created, @NotNull String fileId, @NotNull String format, @NotNull String type, @NotNull String sessionId, @Nullable Integer size, @Nullable String startTime, @Nullable String endTime) {
        Intrinsics.j(name, "name");
        Intrinsics.j(created, "created");
        Intrinsics.j(fileId, "fileId");
        Intrinsics.j(format, "format");
        Intrinsics.j(type, "type");
        Intrinsics.j(sessionId, "sessionId");
        return new AttachmentMetadata(name, created, fileId, format, type, sessionId, size, startTime, endTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttachmentMetadata)) {
            return false;
        }
        AttachmentMetadata attachmentMetadata = (AttachmentMetadata) other;
        return Intrinsics.e(this.name, attachmentMetadata.name) && Intrinsics.e(this.created, attachmentMetadata.created) && Intrinsics.e(this.fileId, attachmentMetadata.fileId) && Intrinsics.e(this.format, attachmentMetadata.format) && Intrinsics.e(this.type, attachmentMetadata.type) && Intrinsics.e(this.sessionId, attachmentMetadata.sessionId) && Intrinsics.e(this.size, attachmentMetadata.size) && Intrinsics.e(this.startTime, attachmentMetadata.startTime) && Intrinsics.e(this.endTime, attachmentMetadata.endTime);
    }

    @NotNull
    public final String getCreated() {
        return this.created;
    }

    @Nullable
    public final String getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final String getFileId() {
        return this.fileId;
    }

    @NotNull
    public final String getFormat() {
        return this.format;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @Nullable
    public final Integer getSize() {
        return this.size;
    }

    @Nullable
    public final String getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.name.hashCode() * 31) + this.created.hashCode()) * 31) + this.fileId.hashCode()) * 31) + this.format.hashCode()) * 31) + this.type.hashCode()) * 31) + this.sessionId.hashCode()) * 31;
        Integer num = this.size;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.startTime;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.endTime;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setEndTime(@Nullable String str) {
        this.endTime = str;
    }

    public final void setSize(@Nullable Integer num) {
        this.size = num;
    }

    public final void setStartTime(@Nullable String str) {
        this.startTime = str;
    }

    @NotNull
    public String toString() {
        return "AttachmentMetadata(name=" + this.name + ", created=" + this.created + ", fileId=" + this.fileId + ", format=" + this.format + ", type=" + this.type + ", sessionId=" + this.sessionId + ", size=" + this.size + ", startTime=" + ((Object) this.startTime) + ", endTime=" + ((Object) this.endTime) + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AttachmentMetadata(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        String str9;
        if ((i7 & 2) != 0) {
            String strObtainCurrentDate = TelemetrySystemUtils.obtainCurrentDate();
            Intrinsics.i(strObtainCurrentDate, "obtainCurrentDate()");
            str9 = strObtainCurrentDate;
        } else {
            str9 = str2;
        }
        this(str, str9, str3, str4, str5, str6, (i7 & 64) != 0 ? null : num, (i7 & 128) != 0 ? null : str7, (i7 & 256) != 0 ? null : str8);
    }
}
