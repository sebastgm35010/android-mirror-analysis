package com.mapbox.search.common;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\u0006\u0010\u0015\u001a\u00020\u0011J\u0006\u0010\u0016\u001a\u00020\u0011J\b\u0010\u0017\u001a\u00020\u0003H\u0016R\u001c\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/mapbox/search/common/SearchRequestException;", "Ljava/lang/RuntimeException;", CrashHianalyticsData.MESSAGE, "", "code", "", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/String;ILjava/lang/Exception;)V", "getCause", "()Ljava/lang/Exception;", "getCode", "()I", "getMessage", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "isClientError", "isServerError", "toString", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchRequestException extends RuntimeException {

    @Nullable
    private final Exception cause;
    private final int code;

    @NotNull
    private final String message;

    public /* synthetic */ SearchRequestException(String str, int i7, Exception exc, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i7, (i8 & 4) != 0 ? null : exc);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SearchRequestException.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.common.SearchRequestException");
        }
        SearchRequestException searchRequestException = (SearchRequestException) other;
        return Intrinsics.e(getMessage(), searchRequestException.getMessage()) && this.code == searchRequestException.code && Intrinsics.e(getCause(), searchRequestException.getCause());
    }

    public final int getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int iHashCode = ((getMessage().hashCode() * 31) + this.code) * 31;
        Exception cause = getCause();
        return iHashCode + (cause == null ? 0 : cause.hashCode());
    }

    public final boolean isClientError() {
        return this.code / 100 == 4;
    }

    public final boolean isServerError() {
        return this.code / 100 == 5;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "SearchRequestException(message='" + getMessage() + "', code=" + this.code + ", cause=" + getCause() + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchRequestException(@NotNull String message, int i7, @Nullable Exception exc) {
        super(message, exc);
        Intrinsics.j(message, "message");
        this.message = message;
        this.code = i7;
        this.cause = exc;
    }

    @Override // java.lang.Throwable
    @Nullable
    public Exception getCause() {
        return this.cause;
    }
}
