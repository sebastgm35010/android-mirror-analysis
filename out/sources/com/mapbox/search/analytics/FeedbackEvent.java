package com.mapbox.search.analytics;

import android.graphics.Bitmap;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0018B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ@\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/mapbox/search/analytics/FeedbackEvent;", "", "reason", "", "text", "screenshot", "Landroid/graphics/Bitmap;", "sessionId", "feedbackId", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)V", "getFeedbackId", "()Ljava/lang/String;", "getReason", "getScreenshot", "()Landroid/graphics/Bitmap;", "getSessionId", "getText", "copy", "equals", "", "other", "hashCode", "", "toString", "FeedbackReason", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FeedbackEvent {

    @Nullable
    private final String feedbackId;

    @NotNull
    private final String reason;

    @Nullable
    private final Bitmap screenshot;

    @Nullable
    private final String sessionId;

    @Nullable
    private final String text;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/mapbox/search/analytics/FeedbackEvent$FeedbackReason;", "", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface FeedbackReason {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @NotNull
        public static final String INCORRECT_ADDRESS = "incorrect_address";

        @NotNull
        public static final String INCORRECT_LOCATION = "incorrect_location";

        @NotNull
        public static final String INCORRECT_NAME = "incorrect_name";

        @NotNull
        public static final String INCORRECT_PHONE_NUMBER = "incorrect_phone_number";

        @NotNull
        public static final String INCORRECT_RESULT_RANK = "incorrect_result_rank";

        @NotNull
        public static final String OTHER = "other_result_issue";

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/search/analytics/FeedbackEvent$FeedbackReason$Companion;", "", "()V", "INCORRECT_ADDRESS", "", "INCORRECT_LOCATION", "INCORRECT_NAME", "INCORRECT_PHONE_NUMBER", "INCORRECT_RESULT_RANK", "OTHER", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            @NotNull
            public static final String INCORRECT_ADDRESS = "incorrect_address";

            @NotNull
            public static final String INCORRECT_LOCATION = "incorrect_location";

            @NotNull
            public static final String INCORRECT_NAME = "incorrect_name";

            @NotNull
            public static final String INCORRECT_PHONE_NUMBER = "incorrect_phone_number";

            @NotNull
            public static final String INCORRECT_RESULT_RANK = "incorrect_result_rank";

            @NotNull
            public static final String OTHER = "other_result_issue";

            private Companion() {
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FeedbackEvent(@NotNull String reason) {
        this(reason, null, null, null, null, 30, null);
        Intrinsics.j(reason, "reason");
    }

    public static /* synthetic */ FeedbackEvent copy$default(FeedbackEvent feedbackEvent, String str, String str2, Bitmap bitmap, String str3, String str4, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = feedbackEvent.reason;
        }
        if ((i7 & 2) != 0) {
            str2 = feedbackEvent.text;
        }
        String str5 = str2;
        if ((i7 & 4) != 0) {
            bitmap = feedbackEvent.screenshot;
        }
        Bitmap bitmap2 = bitmap;
        if ((i7 & 8) != 0) {
            str3 = feedbackEvent.sessionId;
        }
        String str6 = str3;
        if ((i7 & 16) != 0) {
            str4 = feedbackEvent.feedbackId;
        }
        return feedbackEvent.copy(str, str5, bitmap2, str6, str4);
    }

    public final /* synthetic */ FeedbackEvent copy(String reason, String text, Bitmap screenshot, String sessionId, String feedbackId) {
        Intrinsics.j(reason, "reason");
        return new FeedbackEvent(reason, text, screenshot, sessionId, feedbackId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(FeedbackEvent.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.analytics.FeedbackEvent");
        }
        FeedbackEvent feedbackEvent = (FeedbackEvent) other;
        return Intrinsics.e(this.reason, feedbackEvent.reason) && Intrinsics.e(this.text, feedbackEvent.text) && Intrinsics.e(this.screenshot, feedbackEvent.screenshot) && Intrinsics.e(this.sessionId, feedbackEvent.sessionId) && Intrinsics.e(this.feedbackId, feedbackEvent.feedbackId);
    }

    @Nullable
    public final String getFeedbackId() {
        return this.feedbackId;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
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
        int iHashCode = this.reason.hashCode() * 31;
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
        return "FeedbackEvent(reason='" + this.reason + "', text=" + ((Object) this.text) + ", screenshot=" + this.screenshot + ", sessionId=" + ((Object) this.sessionId) + ", feedbackId=" + ((Object) this.feedbackId) + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FeedbackEvent(@NotNull String reason, @Nullable String str) {
        this(reason, str, null, null, null, 28, null);
        Intrinsics.j(reason, "reason");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FeedbackEvent(@NotNull String reason, @Nullable String str, @Nullable Bitmap bitmap) {
        this(reason, str, bitmap, null, null, 24, null);
        Intrinsics.j(reason, "reason");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FeedbackEvent(@NotNull String reason, @Nullable String str, @Nullable Bitmap bitmap, @Nullable String str2) {
        this(reason, str, bitmap, str2, null, 16, null);
        Intrinsics.j(reason, "reason");
    }

    @JvmOverloads
    public FeedbackEvent(@NotNull String reason, @Nullable String str, @Nullable Bitmap bitmap, @Nullable String str2, @Nullable String str3) {
        Intrinsics.j(reason, "reason");
        this.reason = reason;
        this.text = str;
        this.screenshot = bitmap;
        this.sessionId = str2;
        this.feedbackId = str3;
    }

    public /* synthetic */ FeedbackEvent(String str, String str2, Bitmap bitmap, String str3, String str4, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? null : str2, (i7 & 4) != 0 ? null : bitmap, (i7 & 8) != 0 ? null : str3, (i7 & 16) != 0 ? null : str4);
    }
}
