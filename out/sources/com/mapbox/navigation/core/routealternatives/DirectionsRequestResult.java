package com.mapbox.navigation.core.routealternatives;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.api.directions.v5.models.DirectionsResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult;", "", "()V", "ErrorResponse", "SuccessfulResponse", "Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult$SuccessfulResponse;", "Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult$ErrorResponse;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class DirectionsRequestResult {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult$ErrorResponse;", "Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult;", "()V", "NotRetryableError", "RetryableError", "RetryableErrorWithDelay", "Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult$ErrorResponse$RetryableError;", "Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult$ErrorResponse$NotRetryableError;", "Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult$ErrorResponse$RetryableErrorWithDelay;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class ErrorResponse extends DirectionsRequestResult {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult$ErrorResponse$NotRetryableError;", "Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult$ErrorResponse;", "()V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class NotRetryableError extends ErrorResponse {

            @NotNull
            public static final NotRetryableError INSTANCE = new NotRetryableError();

            private NotRetryableError() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult$ErrorResponse$RetryableError;", "Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult$ErrorResponse;", "()V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class RetryableError extends ErrorResponse {

            @NotNull
            public static final RetryableError INSTANCE = new RetryableError();

            private RetryableError() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult$ErrorResponse$RetryableErrorWithDelay;", "Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult$ErrorResponse;", "delayMilliseconds", "", "(J)V", "getDelayMilliseconds", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class RetryableErrorWithDelay extends ErrorResponse {
            private final long delayMilliseconds;

            public RetryableErrorWithDelay(long j7) {
                super(null);
                this.delayMilliseconds = j7;
            }

            public static /* synthetic */ RetryableErrorWithDelay copy$default(RetryableErrorWithDelay retryableErrorWithDelay, long j7, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    j7 = retryableErrorWithDelay.delayMilliseconds;
                }
                return retryableErrorWithDelay.copy(j7);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getDelayMilliseconds() {
                return this.delayMilliseconds;
            }

            @NotNull
            public final RetryableErrorWithDelay copy(long delayMilliseconds) {
                return new RetryableErrorWithDelay(delayMilliseconds);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RetryableErrorWithDelay) && this.delayMilliseconds == ((RetryableErrorWithDelay) other).delayMilliseconds;
            }

            public final long getDelayMilliseconds() {
                return this.delayMilliseconds;
            }

            public int hashCode() {
                return Long.hashCode(this.delayMilliseconds);
            }

            @NotNull
            public String toString() {
                return "RetryableErrorWithDelay(delayMilliseconds=" + this.delayMilliseconds + ')';
            }
        }

        public /* synthetic */ ErrorResponse(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ErrorResponse() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult$SuccessfulResponse;", "Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult;", TtmlNode.TAG_BODY, "Lcom/mapbox/api/directions/v5/models/DirectionsResponse;", "(Lcom/mapbox/api/directions/v5/models/DirectionsResponse;)V", "getBody", "()Lcom/mapbox/api/directions/v5/models/DirectionsResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class SuccessfulResponse extends DirectionsRequestResult {

        @NotNull
        private final DirectionsResponse body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SuccessfulResponse(@NotNull DirectionsResponse body) {
            super(null);
            Intrinsics.j(body, "body");
            this.body = body;
        }

        public static /* synthetic */ SuccessfulResponse copy$default(SuccessfulResponse successfulResponse, DirectionsResponse directionsResponse, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                directionsResponse = successfulResponse.body;
            }
            return successfulResponse.copy(directionsResponse);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DirectionsResponse getBody() {
            return this.body;
        }

        @NotNull
        public final SuccessfulResponse copy(@NotNull DirectionsResponse body) {
            Intrinsics.j(body, "body");
            return new SuccessfulResponse(body);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SuccessfulResponse) && Intrinsics.e(this.body, ((SuccessfulResponse) other).body);
        }

        @NotNull
        public final DirectionsResponse getBody() {
            return this.body;
        }

        public int hashCode() {
            return this.body.hashCode();
        }

        @NotNull
        public String toString() {
            return "SuccessfulResponse(body=" + this.body + ')';
        }
    }

    public /* synthetic */ DirectionsRequestResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DirectionsRequestResult() {
    }
}
