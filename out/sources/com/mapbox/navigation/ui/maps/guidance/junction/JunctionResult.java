package com.mapbox.navigation.ui.maps.guidance.junction;

import android.graphics.Bitmap;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoadRequest;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult;", "", "()V", "JunctionAvailable", "JunctionBitmap", "JunctionRaster", "JunctionRequest", "JunctionUnavailable", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionAvailable;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionUnavailable;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionRequest;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionRaster;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionBitmap;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class JunctionResult {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionAvailable;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult;", "junctionUrl", "", "(Ljava/lang/String;)V", "getJunctionUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class JunctionAvailable extends JunctionResult {

        @NotNull
        private final String junctionUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JunctionAvailable(@NotNull String junctionUrl) {
            super(null);
            Intrinsics.j(junctionUrl, "junctionUrl");
            this.junctionUrl = junctionUrl;
        }

        public static /* synthetic */ JunctionAvailable copy$default(JunctionAvailable junctionAvailable, String str, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = junctionAvailable.junctionUrl;
            }
            return junctionAvailable.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getJunctionUrl() {
            return this.junctionUrl;
        }

        @NotNull
        public final JunctionAvailable copy(@NotNull String junctionUrl) {
            Intrinsics.j(junctionUrl, "junctionUrl");
            return new JunctionAvailable(junctionUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof JunctionAvailable) && Intrinsics.e(this.junctionUrl, ((JunctionAvailable) other).junctionUrl);
        }

        @NotNull
        public final String getJunctionUrl() {
            return this.junctionUrl;
        }

        public int hashCode() {
            return this.junctionUrl.hashCode();
        }

        @NotNull
        public String toString() {
            return "JunctionAvailable(junctionUrl=" + this.junctionUrl + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionBitmap;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult;", "()V", "Failure", "Success", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionBitmap$Success;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionBitmap$Failure;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class JunctionBitmap extends JunctionResult {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionBitmap$Failure;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionBitmap;", CrashHianalyticsData.MESSAGE, "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Failure extends JunctionBitmap {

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

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionBitmap$Success;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionBitmap;", "junction", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)V", "getJunction", "()Landroid/graphics/Bitmap;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Success extends JunctionBitmap {

            @NotNull
            private final Bitmap junction;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull Bitmap junction) {
                super(null);
                Intrinsics.j(junction, "junction");
                this.junction = junction;
            }

            public static /* synthetic */ Success copy$default(Success success, Bitmap bitmap, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    bitmap = success.junction;
                }
                return success.copy(bitmap);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Bitmap getJunction() {
                return this.junction;
            }

            @NotNull
            public final Success copy(@NotNull Bitmap junction) {
                Intrinsics.j(junction, "junction");
                return new Success(junction);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.e(this.junction, ((Success) other).junction);
            }

            @NotNull
            public final Bitmap getJunction() {
                return this.junction;
            }

            public int hashCode() {
                return this.junction.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(junction=" + this.junction + ')';
            }
        }

        public /* synthetic */ JunctionBitmap(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private JunctionBitmap() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionRaster;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult;", "()V", "Empty", "Failure", "Success", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionRaster$Empty;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionRaster$Failure;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionRaster$Success;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class JunctionRaster extends JunctionResult {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionRaster$Empty;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionRaster;", "()V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Empty extends JunctionRaster {

            @NotNull
            public static final Empty INSTANCE = new Empty();

            private Empty() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionRaster$Failure;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionRaster;", "error", "", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Failure extends JunctionRaster {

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

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionRaster$Success;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionRaster;", "data", "", "([B)V", "getData", "()[B", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Success extends JunctionRaster {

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
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.guidance.junction.JunctionResult.JunctionRaster.Success");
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

        public /* synthetic */ JunctionRaster(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private JunctionRaster() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionRequest;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult;", "request", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;", "(Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;)V", "getRequest", "()Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class JunctionRequest extends JunctionResult {

        @NotNull
        private final ResourceLoadRequest request;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JunctionRequest(@NotNull ResourceLoadRequest request) {
            super(null);
            Intrinsics.j(request, "request");
            this.request = request;
        }

        public static /* synthetic */ JunctionRequest copy$default(JunctionRequest junctionRequest, ResourceLoadRequest resourceLoadRequest, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                resourceLoadRequest = junctionRequest.request;
            }
            return junctionRequest.copy(resourceLoadRequest);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ResourceLoadRequest getRequest() {
            return this.request;
        }

        @NotNull
        public final JunctionRequest copy(@NotNull ResourceLoadRequest request) {
            Intrinsics.j(request, "request");
            return new JunctionRequest(request);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof JunctionRequest) && Intrinsics.e(this.request, ((JunctionRequest) other).request);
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
            return "JunctionRequest(request=" + this.request + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionUnavailable;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult;", "()V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class JunctionUnavailable extends JunctionResult {

        @NotNull
        public static final JunctionUnavailable INSTANCE = new JunctionUnavailable();

        private JunctionUnavailable() {
            super(null);
        }
    }

    public /* synthetic */ JunctionResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private JunctionResult() {
    }
}
