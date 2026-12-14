package com.mapbox.search.base.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001bB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchResponse;", "Landroid/os/Parcelable;", "result", "Lcom/mapbox/search/base/result/BaseSearchResponse$Result;", "responseUUID", "", "(Lcom/mapbox/search/base/result/BaseSearchResponse$Result;Ljava/lang/String;)V", "getResponseUUID", "()Ljava/lang/String;", "getResult", "()Lcom/mapbox/search/base/result/BaseSearchResponse$Result;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Result", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BaseSearchResponse implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<BaseSearchResponse> CREATOR = new Creator();

    @NotNull
    private final String responseUUID;

    @NotNull
    private final Result result;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BaseSearchResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseSearchResponse createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new BaseSearchResponse((Result) parcel.readParcelable(BaseSearchResponse.class.getClassLoader()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseSearchResponse[] newArray(int i7) {
            return new BaseSearchResponse[i7];
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchResponse$Result;", "Landroid/os/Parcelable;", "()V", "Error", "Success", "Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Success;", "Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Error;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class Result implements Parcelable {

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Error;", "Lcom/mapbox/search/base/result/BaseSearchResponse$Result;", "()V", "ConnectionError", "HttpError", "InternalError", "RequestCancelled", "Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Error$ConnectionError;", "Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Error$HttpError;", "Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Error$InternalError;", "Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Error$RequestCancelled;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static abstract class Error extends Result {

            @Parcelize
            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Error$ConnectionError;", "Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Error;", CrashHianalyticsData.MESSAGE, "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final /* data */ class ConnectionError extends Error {

                @NotNull
                public static final Parcelable.Creator<ConnectionError> CREATOR = new Creator();

                @NotNull
                private final String message;

                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                public static final class Creator implements Parcelable.Creator<ConnectionError> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    @NotNull
                    public final ConnectionError createFromParcel(@NotNull Parcel parcel) {
                        Intrinsics.j(parcel, "parcel");
                        return new ConnectionError(parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    @NotNull
                    public final ConnectionError[] newArray(int i7) {
                        return new ConnectionError[i7];
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ConnectionError(@NotNull String message) {
                    super(null);
                    Intrinsics.j(message, "message");
                    this.message = message;
                }

                public static /* synthetic */ ConnectionError copy$default(ConnectionError connectionError, String str, int i7, Object obj) {
                    if ((i7 & 1) != 0) {
                        str = connectionError.message;
                    }
                    return connectionError.copy(str);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                @NotNull
                public final ConnectionError copy(@NotNull String message) {
                    Intrinsics.j(message, "message");
                    return new ConnectionError(message);
                }

                @Override // android.os.Parcelable
                public int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof ConnectionError) && Intrinsics.e(this.message, ((ConnectionError) other).message);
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
                    return "ConnectionError(message=" + this.message + ')';
                }

                @Override // android.os.Parcelable
                public void writeToParcel(@NotNull Parcel parcel, int flags) {
                    Intrinsics.j(parcel, "out");
                    parcel.writeString(this.message);
                }
            }

            @Parcelize
            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\u0019\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Error$HttpError;", "Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Error;", "httpCode", "", CrashHianalyticsData.MESSAGE, "", "(ILjava/lang/String;)V", "getHttpCode", "()I", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final /* data */ class HttpError extends Error {

                @NotNull
                public static final Parcelable.Creator<HttpError> CREATOR = new Creator();
                private final int httpCode;

                @NotNull
                private final String message;

                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                public static final class Creator implements Parcelable.Creator<HttpError> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    @NotNull
                    public final HttpError createFromParcel(@NotNull Parcel parcel) {
                        Intrinsics.j(parcel, "parcel");
                        return new HttpError(parcel.readInt(), parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    @NotNull
                    public final HttpError[] newArray(int i7) {
                        return new HttpError[i7];
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public HttpError(int i7, @NotNull String message) {
                    super(null);
                    Intrinsics.j(message, "message");
                    this.httpCode = i7;
                    this.message = message;
                }

                public static /* synthetic */ HttpError copy$default(HttpError httpError, int i7, String str, int i8, Object obj) {
                    if ((i8 & 1) != 0) {
                        i7 = httpError.httpCode;
                    }
                    if ((i8 & 2) != 0) {
                        str = httpError.message;
                    }
                    return httpError.copy(i7, str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final int getHttpCode() {
                    return this.httpCode;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                @NotNull
                public final HttpError copy(int httpCode, @NotNull String message) {
                    Intrinsics.j(message, "message");
                    return new HttpError(httpCode, message);
                }

                @Override // android.os.Parcelable
                public int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof HttpError)) {
                        return false;
                    }
                    HttpError httpError = (HttpError) other;
                    return this.httpCode == httpError.httpCode && Intrinsics.e(this.message, httpError.message);
                }

                public final int getHttpCode() {
                    return this.httpCode;
                }

                @NotNull
                public final String getMessage() {
                    return this.message;
                }

                public int hashCode() {
                    return (Integer.hashCode(this.httpCode) * 31) + this.message.hashCode();
                }

                @NotNull
                public String toString() {
                    return "HttpError(httpCode=" + this.httpCode + ", message=" + this.message + ')';
                }

                @Override // android.os.Parcelable
                public void writeToParcel(@NotNull Parcel parcel, int flags) {
                    Intrinsics.j(parcel, "out");
                    parcel.writeInt(this.httpCode);
                    parcel.writeString(this.message);
                }
            }

            @Parcelize
            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Error$InternalError;", "Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Error;", CrashHianalyticsData.MESSAGE, "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final /* data */ class InternalError extends Error {

                @NotNull
                public static final Parcelable.Creator<InternalError> CREATOR = new Creator();

                @NotNull
                private final String message;

                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                public static final class Creator implements Parcelable.Creator<InternalError> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    @NotNull
                    public final InternalError createFromParcel(@NotNull Parcel parcel) {
                        Intrinsics.j(parcel, "parcel");
                        return new InternalError(parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    @NotNull
                    public final InternalError[] newArray(int i7) {
                        return new InternalError[i7];
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public InternalError(@NotNull String message) {
                    super(null);
                    Intrinsics.j(message, "message");
                    this.message = message;
                }

                public static /* synthetic */ InternalError copy$default(InternalError internalError, String str, int i7, Object obj) {
                    if ((i7 & 1) != 0) {
                        str = internalError.message;
                    }
                    return internalError.copy(str);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                @NotNull
                public final InternalError copy(@NotNull String message) {
                    Intrinsics.j(message, "message");
                    return new InternalError(message);
                }

                @Override // android.os.Parcelable
                public int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof InternalError) && Intrinsics.e(this.message, ((InternalError) other).message);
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
                    return "InternalError(message=" + this.message + ')';
                }

                @Override // android.os.Parcelable
                public void writeToParcel(@NotNull Parcel parcel, int flags) {
                    Intrinsics.j(parcel, "out");
                    parcel.writeString(this.message);
                }
            }

            @Parcelize
            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Error$RequestCancelled;", "Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Error;", "reason", "", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final /* data */ class RequestCancelled extends Error {

                @NotNull
                public static final Parcelable.Creator<RequestCancelled> CREATOR = new Creator();

                @NotNull
                private final String reason;

                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                public static final class Creator implements Parcelable.Creator<RequestCancelled> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    @NotNull
                    public final RequestCancelled createFromParcel(@NotNull Parcel parcel) {
                        Intrinsics.j(parcel, "parcel");
                        return new RequestCancelled(parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    @NotNull
                    public final RequestCancelled[] newArray(int i7) {
                        return new RequestCancelled[i7];
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public RequestCancelled(@NotNull String reason) {
                    super(null);
                    Intrinsics.j(reason, "reason");
                    this.reason = reason;
                }

                public static /* synthetic */ RequestCancelled copy$default(RequestCancelled requestCancelled, String str, int i7, Object obj) {
                    if ((i7 & 1) != 0) {
                        str = requestCancelled.reason;
                    }
                    return requestCancelled.copy(str);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getReason() {
                    return this.reason;
                }

                @NotNull
                public final RequestCancelled copy(@NotNull String reason) {
                    Intrinsics.j(reason, "reason");
                    return new RequestCancelled(reason);
                }

                @Override // android.os.Parcelable
                public int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof RequestCancelled) && Intrinsics.e(this.reason, ((RequestCancelled) other).reason);
                }

                @NotNull
                public final String getReason() {
                    return this.reason;
                }

                public int hashCode() {
                    return this.reason.hashCode();
                }

                @NotNull
                public String toString() {
                    return "RequestCancelled(reason=" + this.reason + ')';
                }

                @Override // android.os.Parcelable
                public void writeToParcel(@NotNull Parcel parcel, int flags) {
                    Intrinsics.j(parcel, "out");
                    parcel.writeString(this.reason);
                }
            }

            public /* synthetic */ Error(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Error() {
                super(null);
            }
        }

        @Parcelize
        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0019\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchResponse$Result$Success;", "Lcom/mapbox/search/base/result/BaseSearchResponse$Result;", "result", "", "Lcom/mapbox/search/base/result/BaseRawSearchResult;", "(Ljava/util/List;)V", "getResult", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Success extends Result {

            @NotNull
            public static final Parcelable.Creator<Success> CREATOR = new Creator();

            @NotNull
            private final List<BaseRawSearchResult> result;

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Success> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Success createFromParcel(@NotNull Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    int i7 = parcel.readInt();
                    ArrayList arrayList = new ArrayList(i7);
                    for (int i8 = 0; i8 != i7; i8++) {
                        arrayList.add(BaseRawSearchResult.CREATOR.createFromParcel(parcel));
                    }
                    return new Success(arrayList);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Success[] newArray(int i7) {
                    return new Success[i7];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull List<BaseRawSearchResult> result) {
                super(null);
                Intrinsics.j(result, "result");
                this.result = result;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Success copy$default(Success success, List list, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    list = success.result;
                }
                return success.copy(list);
            }

            @NotNull
            public final List<BaseRawSearchResult> component1() {
                return this.result;
            }

            @NotNull
            public final Success copy(@NotNull List<BaseRawSearchResult> result) {
                Intrinsics.j(result, "result");
                return new Success(result);
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.e(this.result, ((Success) other).result);
            }

            @NotNull
            public final List<BaseRawSearchResult> getResult() {
                return this.result;
            }

            public int hashCode() {
                return this.result.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(result=" + this.result + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(@NotNull Parcel parcel, int flags) {
                Intrinsics.j(parcel, "out");
                List<BaseRawSearchResult> list = this.result;
                parcel.writeInt(list.size());
                Iterator<BaseRawSearchResult> it = list.iterator();
                while (it.hasNext()) {
                    it.next().writeToParcel(parcel, flags);
                }
            }
        }

        public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Result() {
        }
    }

    public BaseSearchResponse(@NotNull Result result, @NotNull String responseUUID) {
        Intrinsics.j(result, "result");
        Intrinsics.j(responseUUID, "responseUUID");
        this.result = result;
        this.responseUUID = responseUUID;
    }

    public static /* synthetic */ BaseSearchResponse copy$default(BaseSearchResponse baseSearchResponse, Result result, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            result = baseSearchResponse.result;
        }
        if ((i7 & 2) != 0) {
            str = baseSearchResponse.responseUUID;
        }
        return baseSearchResponse.copy(result, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Result getResult() {
        return this.result;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResponseUUID() {
        return this.responseUUID;
    }

    @NotNull
    public final BaseSearchResponse copy(@NotNull Result result, @NotNull String responseUUID) {
        Intrinsics.j(result, "result");
        Intrinsics.j(responseUUID, "responseUUID");
        return new BaseSearchResponse(result, responseUUID);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseSearchResponse)) {
            return false;
        }
        BaseSearchResponse baseSearchResponse = (BaseSearchResponse) other;
        return Intrinsics.e(this.result, baseSearchResponse.result) && Intrinsics.e(this.responseUUID, baseSearchResponse.responseUUID);
    }

    @NotNull
    public final String getResponseUUID() {
        return this.responseUUID;
    }

    @NotNull
    public final Result getResult() {
        return this.result;
    }

    public int hashCode() {
        return (this.result.hashCode() * 31) + this.responseUUID.hashCode();
    }

    @NotNull
    public String toString() {
        return "BaseSearchResponse(result=" + this.result + ", responseUUID=" + this.responseUUID + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeParcelable(this.result, flags);
        parcel.writeString(this.responseUUID);
    }
}
