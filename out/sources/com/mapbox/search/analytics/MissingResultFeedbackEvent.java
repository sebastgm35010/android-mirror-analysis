package com.mapbox.search.analytics;

import android.graphics.Bitmap;
import com.mapbox.search.ResponseInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nJ@\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/mapbox/search/analytics/MissingResultFeedbackEvent;", "", "responseInfo", "Lcom/mapbox/search/ResponseInfo;", "text", "", "screenshot", "Landroid/graphics/Bitmap;", "sessionId", "feedbackId", "(Lcom/mapbox/search/ResponseInfo;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)V", "getFeedbackId", "()Ljava/lang/String;", "getResponseInfo", "()Lcom/mapbox/search/ResponseInfo;", "getScreenshot", "()Landroid/graphics/Bitmap;", "getSessionId", "getText", "copy", "equals", "", "other", "hashCode", "", "toString", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MissingResultFeedbackEvent {

    @Nullable
    private final String feedbackId;

    @NotNull
    private final ResponseInfo responseInfo;

    @Nullable
    private final Bitmap screenshot;

    @Nullable
    private final String sessionId;

    @Nullable
    private final String text;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MissingResultFeedbackEvent(@NotNull ResponseInfo responseInfo) {
        this(responseInfo, null, null, null, null, 30, null);
        Intrinsics.j(responseInfo, "responseInfo");
    }

    public static /* synthetic */ MissingResultFeedbackEvent copy$default(MissingResultFeedbackEvent missingResultFeedbackEvent, ResponseInfo responseInfo, String str, Bitmap bitmap, String str2, String str3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            responseInfo = missingResultFeedbackEvent.responseInfo;
        }
        if ((i7 & 2) != 0) {
            str = missingResultFeedbackEvent.text;
        }
        String str4 = str;
        if ((i7 & 4) != 0) {
            bitmap = missingResultFeedbackEvent.screenshot;
        }
        Bitmap bitmap2 = bitmap;
        if ((i7 & 8) != 0) {
            str2 = missingResultFeedbackEvent.sessionId;
        }
        String str5 = str2;
        if ((i7 & 16) != 0) {
            str3 = missingResultFeedbackEvent.feedbackId;
        }
        return missingResultFeedbackEvent.copy(responseInfo, str4, bitmap2, str5, str3);
    }

    public final /* synthetic */ MissingResultFeedbackEvent copy(ResponseInfo responseInfo, String text, Bitmap screenshot, String sessionId, String feedbackId) {
        Intrinsics.j(responseInfo, "responseInfo");
        return new MissingResultFeedbackEvent(responseInfo, text, screenshot, sessionId, feedbackId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(MissingResultFeedbackEvent.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.analytics.MissingResultFeedbackEvent");
        }
        MissingResultFeedbackEvent missingResultFeedbackEvent = (MissingResultFeedbackEvent) other;
        return Intrinsics.e(this.responseInfo, missingResultFeedbackEvent.responseInfo) && Intrinsics.e(this.text, missingResultFeedbackEvent.text) && Intrinsics.e(this.screenshot, missingResultFeedbackEvent.screenshot) && Intrinsics.e(this.sessionId, missingResultFeedbackEvent.sessionId) && Intrinsics.e(this.feedbackId, missingResultFeedbackEvent.feedbackId);
    }

    @Nullable
    public final String getFeedbackId() {
        return this.feedbackId;
    }

    @NotNull
    public final ResponseInfo getResponseInfo() {
        return this.responseInfo;
    }

    @Nullable
    public final Bitmap getScreenshot() {
        return this.screenshot;
    }

    @Nullable
    public final String getSessionId() {
        return this.sessionId;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.responseInfo.hashCode() * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Bitmap bitmap = this.screenshot;
        int iHashCode3 = (iHashCode2 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str2 = this.sessionId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.feedbackId;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MissingResultFeedbackEvent(responseInfo=" + this.responseInfo + ", text=" + ((Object) this.text) + ", screenshot=" + this.screenshot + ", sessionId=" + ((Object) this.sessionId) + ", feedbackId=" + ((Object) this.feedbackId) + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MissingResultFeedbackEvent(@NotNull ResponseInfo responseInfo, @Nullable String str) {
        this(responseInfo, str, null, null, null, 28, null);
        Intrinsics.j(responseInfo, "responseInfo");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MissingResultFeedbackEvent(@NotNull ResponseInfo responseInfo, @Nullable String str, @Nullable Bitmap bitmap) {
        this(responseInfo, str, bitmap, null, null, 24, null);
        Intrinsics.j(responseInfo, "responseInfo");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MissingResultFeedbackEvent(@NotNull ResponseInfo responseInfo, @Nullable String str, @Nullable Bitmap bitmap, @Nullable String str2) {
        this(responseInfo, str, bitmap, str2, null, 16, null);
        Intrinsics.j(responseInfo, "responseInfo");
    }

    @JvmOverloads
    public MissingResultFeedbackEvent(@NotNull ResponseInfo responseInfo, @Nullable String str, @Nullable Bitmap bitmap, @Nullable String str2, @Nullable String str3) {
        Intrinsics.j(responseInfo, "responseInfo");
        this.responseInfo = responseInfo;
        this.text = str;
        this.screenshot = bitmap;
        this.sessionId = str2;
        this.feedbackId = str3;
    }

    public /* synthetic */ MissingResultFeedbackEvent(ResponseInfo responseInfo, String str, Bitmap bitmap, String str2, String str3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(responseInfo, (i7 & 2) != 0 ? null : str, (i7 & 4) != 0 ? null : bitmap, (i7 & 8) != 0 ? null : str2, (i7 & 16) != 0 ? null : str3);
    }
}
