package com.mapbox.navigation.core.internal.telemetry;

import com.mapbox.geojson.Point;
import com.mapbox.navigation.core.telemetry.events.FeedbackEvent;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001BK\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0003H\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001b\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/mapbox/navigation/core/internal/telemetry/UserFeedback;", "", "feedbackId", "", "feedbackType", "source", "description", "screenshot", "feedbackSubType", "", EasyDriveProp.LOC, "Lcom/mapbox/geojson/Point;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Lcom/mapbox/geojson/Point;)V", "getDescription", "()Ljava/lang/String;", "getFeedbackId", "getFeedbackSubType", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getFeedbackType", "getLocation", "()Lcom/mapbox/geojson/Point;", "getScreenshot", "getSource", "equals", "", "other", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UserFeedback {

    @NotNull
    private final String description;

    @NotNull
    private final String feedbackId;

    @Nullable
    private final String[] feedbackSubType;

    @NotNull
    private final String feedbackType;

    @NotNull
    private final Point location;

    @Nullable
    private final String screenshot;

    @NotNull
    private final String source;

    public UserFeedback(@NotNull String feedbackId, @NotNull String feedbackType, @FeedbackEvent.Source @NotNull String source, @NotNull String description, @Nullable String str, @Nullable String[] strArr, @NotNull Point location) {
        Intrinsics.j(feedbackId, "feedbackId");
        Intrinsics.j(feedbackType, "feedbackType");
        Intrinsics.j(source, "source");
        Intrinsics.j(description, "description");
        Intrinsics.j(location, "location");
        this.feedbackId = feedbackId;
        this.feedbackType = feedbackType;
        this.source = source;
        this.description = description;
        this.screenshot = str;
        this.feedbackSubType = strArr;
        this.location = location;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(UserFeedback.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.internal.telemetry.UserFeedback");
        }
        UserFeedback userFeedback = (UserFeedback) other;
        return Intrinsics.e(this.feedbackId, userFeedback.feedbackId) && Intrinsics.e(this.feedbackType, userFeedback.feedbackType) && Intrinsics.e(this.source, userFeedback.source) && Intrinsics.e(this.description, userFeedback.description) && Intrinsics.e(this.screenshot, userFeedback.screenshot) && Arrays.equals(this.feedbackSubType, userFeedback.feedbackSubType) && Intrinsics.e(this.location, userFeedback.location);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getFeedbackId() {
        return this.feedbackId;
    }

    @Nullable
    public final String[] getFeedbackSubType() {
        return this.feedbackSubType;
    }

    @NotNull
    public final String getFeedbackType() {
        return this.feedbackType;
    }

    @NotNull
    public final Point getLocation() {
        return this.location;
    }

    @Nullable
    public final String getScreenshot() {
        return this.screenshot;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        int iHashCode = ((((((this.feedbackId.hashCode() * 31) + this.feedbackType.hashCode()) * 31) + this.source.hashCode()) * 31) + this.description.hashCode()) * 31;
        String str = this.screenshot;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.feedbackSubType)) * 31) + this.location.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("UserFeedback(feedbackId='");
        sb.append(this.feedbackId);
        sb.append("', feedbackType='");
        sb.append(this.feedbackType);
        sb.append("', source='");
        sb.append(this.source);
        sb.append("', description='");
        sb.append(this.description);
        sb.append("', screenshot=");
        sb.append((Object) this.screenshot);
        sb.append(", feedbackSubType=");
        String string = Arrays.toString(this.feedbackSubType);
        Intrinsics.i(string, "java.util.Arrays.toString(this)");
        sb.append(string);
        sb.append(", location=");
        sb.append(this.location);
        sb.append(')');
        return sb.toString();
    }
}
