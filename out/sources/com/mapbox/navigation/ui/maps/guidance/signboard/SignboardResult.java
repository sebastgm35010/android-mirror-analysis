package com.mapbox.navigation.ui.maps.guidance.signboard;

import android.graphics.Bitmap;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoadRequest;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult;", "", "()V", "SignboardAvailable", "SignboardBitmap", "SignboardRequest", "SignboardSvg", "SignboardUnavailable", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardAvailable;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardUnavailable;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardRequest;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardSvg;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardBitmap;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class SignboardResult {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardAvailable;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult;", "signboardUrl", "", "(Ljava/lang/String;)V", "getSignboardUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class SignboardAvailable extends SignboardResult {

        @NotNull
        private final String signboardUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SignboardAvailable(@NotNull String signboardUrl) {
            super(null);
            Intrinsics.j(signboardUrl, "signboardUrl");
            this.signboardUrl = signboardUrl;
        }

        public static /* synthetic */ SignboardAvailable copy$default(SignboardAvailable signboardAvailable, String str, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = signboardAvailable.signboardUrl;
            }
            return signboardAvailable.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSignboardUrl() {
            return this.signboardUrl;
        }

        @NotNull
        public final SignboardAvailable copy(@NotNull String signboardUrl) {
            Intrinsics.j(signboardUrl, "signboardUrl");
            return new SignboardAvailable(signboardUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SignboardAvailable) && Intrinsics.e(this.signboardUrl, ((SignboardAvailable) other).signboardUrl);
        }

        @NotNull
        public final String getSignboardUrl() {
            return this.signboardUrl;
        }

        public int hashCode() {
            return this.signboardUrl.hashCode();
        }

        @NotNull
        public String toString() {
            return "SignboardAvailable(signboardUrl=" + this.signboardUrl + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardBitmap;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult;", "()V", "Failure", "Success", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardBitmap$Success;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardBitmap$Failure;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class SignboardBitmap extends SignboardResult {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardBitmap$Failure;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardBitmap;", CrashHianalyticsData.MESSAGE, "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Failure extends SignboardBitmap {

            @NotNull
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(@NotNull String message) {
                super(null);
                Intrinsics.j(message, "message");
                this.message = message;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, String str, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    str = failure.message;
                }
                return failure.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final Failure copy(@NotNull String message) {
                Intrinsics.j(message, "message");
                return new Failure(message);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && Intrinsics.e(this.message, ((Failure) other).message);
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(message=" + this.message + ')';
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardBitmap$Success;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardBitmap;", BannerComponents.SIGNBOARD, "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)V", "getSignboard", "()Landroid/graphics/Bitmap;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Success extends SignboardBitmap {

            @NotNull
            private final Bitmap signboard;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull Bitmap signboard) {
                super(null);
                Intrinsics.j(signboard, "signboard");
                this.signboard = signboard;
            }

            public static /* synthetic */ Success copy$default(Success success, Bitmap bitmap, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    bitmap = success.signboard;
                }
                return success.copy(bitmap);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Bitmap getSignboard() {
                return this.signboard;
            }

            @NotNull
            public final Success copy(@NotNull Bitmap signboard) {
                Intrinsics.j(signboard, "signboard");
                return new Success(signboard);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.e(this.signboard, ((Success) other).signboard);
            }

            @NotNull
            public final Bitmap getSignboard() {
                return this.signboard;
            }

            public int hashCode() {
                return this.signboard.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(signboard=" + this.signboard + ')';
            }
        }

        public /* synthetic */ SignboardBitmap(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private SignboardBitmap() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardRequest;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult;", "request", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;", "(Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;)V", "getRequest", "()Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class SignboardRequest extends SignboardResult {

        @NotNull
        private final ResourceLoadRequest request;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SignboardRequest(@NotNull ResourceLoadRequest request) {
            super(null);
            Intrinsics.j(request, "request");
            this.request = request;
        }

        public static /* synthetic */ SignboardRequest copy$default(SignboardRequest signboardRequest, ResourceLoadRequest resourceLoadRequest, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                resourceLoadRequest = signboardRequest.request;
            }
            return signboardRequest.copy(resourceLoadRequest);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ResourceLoadRequest getRequest() {
            return this.request;
        }

        @NotNull
        public final SignboardRequest copy(@NotNull ResourceLoadRequest request) {
            Intrinsics.j(request, "request");
            return new SignboardRequest(request);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SignboardRequest) && Intrinsics.e(this.request, ((SignboardRequest) other).request);
        }

        @NotNull
        public final ResourceLoadRequest getRequest() {
            return this.request;
        }

        public int hashCode() {
            return this.request.hashCode();
        }

        @NotNull
        public String toString() {
            return "SignboardRequest(request=" + this.request + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardSvg;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult;", "()V", "Empty", "Failure", "Success", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardSvg$Empty;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardSvg$Failure;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardSvg$Success;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class SignboardSvg extends SignboardResult {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardSvg$Empty;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardSvg;", "()V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Empty extends SignboardSvg {

            @NotNull
            public static final Empty INSTANCE = new Empty();

            private Empty() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardSvg$Failure;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardSvg;", "error", "", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Failure extends SignboardSvg {

            @Nullable
            private final String error;

            public Failure(@Nullable String str) {
                super(null);
                this.error = str;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, String str, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    str = failure.error;
                }
                return failure.copy(str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getError() {
                return this.error;
            }

            @NotNull
            public final Failure copy(@Nullable String error) {
                return new Failure(error);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && Intrinsics.e(this.error, ((Failure) other).error);
            }

            @Nullable
            public final String getError() {
                return this.error;
            }

            public int hashCode() {
                String str = this.error;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(error=" + ((Object) this.error) + ')';
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardSvg$Success;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardSvg;", "data", "", "([B)V", "getData", "()[B", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Success extends SignboardSvg {

            @NotNull
            private final byte[] data;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull byte[] data) {
                super(null);
                Intrinsics.j(data, "data");
                this.data = data;
            }

            public static /* synthetic */ Success copy$default(Success success, byte[] bArr, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    bArr = success.data;
                }
                return success.copy(bArr);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final byte[] getData() {
                return this.data;
            }

            @NotNull
            public final Success copy(@NotNull byte[] data) {
                Intrinsics.j(data, "data");
                return new Success(data);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!Intrinsics.e(Success.class, other == null ? null : other.getClass())) {
                    return false;
                }
                if (other != null) {
                    return Arrays.equals(this.data, ((Success) other).data);
                }
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.guidance.signboard.SignboardResult.SignboardSvg.Success");
            }

            @NotNull
            public final byte[] getData() {
                return this.data;
            }

            public int hashCode() {
                return Arrays.hashCode(this.data);
            }

            @NotNull
            public String toString() {
                return "Success(data=" + Arrays.toString(this.data) + ')';
            }
        }

        public /* synthetic */ SignboardSvg(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private SignboardSvg() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardUnavailable;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult;", "()V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class SignboardUnavailable extends SignboardResult {

        @NotNull
        public static final SignboardUnavailable INSTANCE = new SignboardUnavailable();

        private SignboardUnavailable() {
            super(null);
        }
    }

    public /* synthetic */ SignboardResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SignboardResult() {
    }
}
