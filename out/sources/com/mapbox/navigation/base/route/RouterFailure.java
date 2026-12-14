package com.mapbox.navigation.base.route;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.navigation.base.internal.route.RetryableThrowable;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003JD\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\tHÖ\u0001J\t\u0010%\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Lcom/mapbox/navigation/base/route/RouterFailure;", "", "url", "Ljava/net/URL;", "routerOrigin", "Lcom/mapbox/navigation/base/route/RouterOrigin;", CrashHianalyticsData.MESSAGE, "", "code", "", "throwable", "", "(Ljava/net/URL;Lcom/mapbox/navigation/base/route/RouterOrigin;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Throwable;)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "isRetryable", "", "()Z", "getMessage", "()Ljava/lang/String;", "getRouterOrigin", "()Lcom/mapbox/navigation/base/route/RouterOrigin;", "getThrowable", "()Ljava/lang/Throwable;", "getUrl", "()Ljava/net/URL;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/net/URL;Lcom/mapbox/navigation/base/route/RouterOrigin;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Throwable;)Lcom/mapbox/navigation/base/route/RouterFailure;", "equals", "other", "hashCode", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RouterFailure {

    @Nullable
    private final Integer code;

    @NotNull
    private final String message;

    @NotNull
    private final RouterOrigin routerOrigin;

    @Nullable
    private final Throwable throwable;

    @NotNull
    private final URL url;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RouterFailure(@NotNull URL url, @NotNull RouterOrigin routerOrigin, @NotNull String message) {
        this(url, routerOrigin, message, null, null, 24, null);
        Intrinsics.j(url, "url");
        Intrinsics.j(routerOrigin, "routerOrigin");
        Intrinsics.j(message, "message");
    }

    public static /* synthetic */ RouterFailure copy$default(RouterFailure routerFailure, URL url, RouterOrigin routerOrigin, String str, Integer num, Throwable th, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            url = routerFailure.url;
        }
        if ((i7 & 2) != 0) {
            routerOrigin = routerFailure.routerOrigin;
        }
        RouterOrigin routerOrigin2 = routerOrigin;
        if ((i7 & 4) != 0) {
            str = routerFailure.message;
        }
        String str2 = str;
        if ((i7 & 8) != 0) {
            num = routerFailure.code;
        }
        Integer num2 = num;
        if ((i7 & 16) != 0) {
            th = routerFailure.throwable;
        }
        return routerFailure.copy(url, routerOrigin2, str2, num2, th);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final URL getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RouterOrigin getRouterOrigin() {
        return this.routerOrigin;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getCode() {
        return this.code;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    @NotNull
    public final RouterFailure copy(@NotNull URL url, @NotNull RouterOrigin routerOrigin, @NotNull String message, @Nullable Integer code, @Nullable Throwable throwable) {
        Intrinsics.j(url, "url");
        Intrinsics.j(routerOrigin, "routerOrigin");
        Intrinsics.j(message, "message");
        return new RouterFailure(url, routerOrigin, message, code, throwable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouterFailure)) {
            return false;
        }
        RouterFailure routerFailure = (RouterFailure) other;
        return Intrinsics.e(this.url, routerFailure.url) && Intrinsics.e(this.routerOrigin, routerFailure.routerOrigin) && Intrinsics.e(this.message, routerFailure.message) && Intrinsics.e(this.code, routerFailure.code) && Intrinsics.e(this.throwable, routerFailure.throwable);
    }

    @Nullable
    public final Integer getCode() {
        return this.code;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final RouterOrigin getRouterOrigin() {
        return this.routerOrigin;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }

    @NotNull
    public final URL getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((this.url.hashCode() * 31) + this.routerOrigin.hashCode()) * 31) + this.message.hashCode()) * 31;
        Integer num = this.code;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Throwable th = this.throwable;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final boolean isRetryable() {
        return this.throwable instanceof RetryableThrowable;
    }

    @NotNull
    public String toString() {
        return "RouterFailure(url=" + this.url + ", routerOrigin=" + this.routerOrigin + ", message=" + this.message + ", code=" + this.code + ", throwable=" + this.throwable + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RouterFailure(@NotNull URL url, @NotNull RouterOrigin routerOrigin, @NotNull String message, @Nullable Integer num) {
        this(url, routerOrigin, message, num, null, 16, null);
        Intrinsics.j(url, "url");
        Intrinsics.j(routerOrigin, "routerOrigin");
        Intrinsics.j(message, "message");
    }

    @JvmOverloads
    public RouterFailure(@NotNull URL url, @NotNull RouterOrigin routerOrigin, @NotNull String message, @Nullable Integer num, @Nullable Throwable th) {
        Intrinsics.j(url, "url");
        Intrinsics.j(routerOrigin, "routerOrigin");
        Intrinsics.j(message, "message");
        this.url = url;
        this.routerOrigin = routerOrigin;
        this.message = message;
        this.code = num;
        this.throwable = th;
    }

    public /* synthetic */ RouterFailure(URL url, RouterOrigin routerOrigin, String str, Integer num, Throwable th, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(url, routerOrigin, str, (i7 & 8) != 0 ? null : num, (i7 & 16) != 0 ? null : th);
    }
}
