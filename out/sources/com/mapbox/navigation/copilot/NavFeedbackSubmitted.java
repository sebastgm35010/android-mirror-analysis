package com.mapbox.navigation.copilot;

import androidx.annotation.Keep;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/mapbox/navigation/copilot/NavFeedbackSubmitted;", "Lcom/mapbox/navigation/copilot/EventDTO;", "feedbackId", "", "type", "subtype", "", EasyDriveProp.LOC, "Lcom/mapbox/navigation/copilot/HistoryPoint;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/mapbox/navigation/copilot/HistoryPoint;)V", "getFeedbackId", "()Ljava/lang/String;", "getLocation", "()Lcom/mapbox/navigation/copilot/HistoryPoint;", "getSubtype", "()Ljava/util/Set;", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class NavFeedbackSubmitted implements EventDTO {

    @NotNull
    private final String feedbackId;

    @NotNull
    private final HistoryPoint location;

    @NotNull
    private final Set<String> subtype;

    @NotNull
    private final String type;

    public NavFeedbackSubmitted(@NotNull String feedbackId, @NotNull String type, @NotNull Set<String> subtype, @NotNull HistoryPoint location) {
        Intrinsics.j(feedbackId, "feedbackId");
        Intrinsics.j(type, "type");
        Intrinsics.j(subtype, "subtype");
        Intrinsics.j(location, "location");
        this.feedbackId = feedbackId;
        this.type = type;
        this.subtype = subtype;
        this.location = location;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavFeedbackSubmitted copy$default(NavFeedbackSubmitted navFeedbackSubmitted, String str, String str2, Set set, HistoryPoint historyPoint, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = navFeedbackSubmitted.feedbackId;
        }
        if ((i7 & 2) != 0) {
            str2 = navFeedbackSubmitted.type;
        }
        if ((i7 & 4) != 0) {
            set = navFeedbackSubmitted.subtype;
        }
        if ((i7 & 8) != 0) {
            historyPoint = navFeedbackSubmitted.location;
        }
        return navFeedbackSubmitted.copy(str, str2, set, historyPoint);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFeedbackId() {
        return this.feedbackId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final Set<String> component3() {
        return this.subtype;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final HistoryPoint getLocation() {
        return this.location;
    }

    @NotNull
    public final NavFeedbackSubmitted copy(@NotNull String feedbackId, @NotNull String type, @NotNull Set<String> subtype, @NotNull HistoryPoint location) {
        Intrinsics.j(feedbackId, "feedbackId");
        Intrinsics.j(type, "type");
        Intrinsics.j(subtype, "subtype");
        Intrinsics.j(location, "location");
        return new NavFeedbackSubmitted(feedbackId, type, subtype, location);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavFeedbackSubmitted)) {
            return false;
        }
        NavFeedbackSubmitted navFeedbackSubmitted = (NavFeedbackSubmitted) other;
        return Intrinsics.e(this.feedbackId, navFeedbackSubmitted.feedbackId) && Intrinsics.e(this.type, navFeedbackSubmitted.type) && Intrinsics.e(this.subtype, navFeedbackSubmitted.subtype) && Intrinsics.e(this.location, navFeedbackSubmitted.location);
    }

    @NotNull
    public final String getFeedbackId() {
        return this.feedbackId;
    }

    @NotNull
    public final HistoryPoint getLocation() {
        return this.location;
    }

    @NotNull
    public final Set<String> getSubtype() {
        return this.subtype;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((this.feedbackId.hashCode() * 31) + this.type.hashCode()) * 31) + this.subtype.hashCode()) * 31) + this.location.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavFeedbackSubmitted(feedbackId=" + this.feedbackId + ", type=" + this.type + ", subtype=" + this.subtype + ", location=" + this.location + ')';
    }
}
