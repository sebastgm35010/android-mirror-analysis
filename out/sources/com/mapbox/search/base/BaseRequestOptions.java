package com.mapbox.search.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.search.base.result.SearchRequestContext;
import com.mapbox.search.internal.bindgen.RequestOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\r\u0010\f\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0019\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/mapbox/search/base/BaseRequestOptions;", "Landroid/os/Parcelable;", "core", "Lcom/mapbox/search/internal/bindgen/RequestOptions;", "Lcom/mapbox/search/base/core/CoreRequestOptions;", "requestContext", "Lcom/mapbox/search/base/result/SearchRequestContext;", "(Lcom/mapbox/search/internal/bindgen/RequestOptions;Lcom/mapbox/search/base/result/SearchRequestContext;)V", "getCore", "()Lcom/mapbox/search/internal/bindgen/RequestOptions;", "getRequestContext", "()Lcom/mapbox/search/base/result/SearchRequestContext;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BaseRequestOptions implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<BaseRequestOptions> CREATOR = new Creator();

    @NotNull
    private final RequestOptions core;

    @NotNull
    private final SearchRequestContext requestContext;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BaseRequestOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseRequestOptions createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new BaseRequestOptions((RequestOptions) parcel.readSerializable(), SearchRequestContext.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseRequestOptions[] newArray(int i7) {
            return new BaseRequestOptions[i7];
        }
    }

    public BaseRequestOptions(@NotNull RequestOptions core, @NotNull SearchRequestContext requestContext) {
        Intrinsics.j(core, "core");
        Intrinsics.j(requestContext, "requestContext");
        this.core = core;
        this.requestContext = requestContext;
    }

    public static /* synthetic */ BaseRequestOptions copy$default(BaseRequestOptions baseRequestOptions, RequestOptions requestOptions, SearchRequestContext searchRequestContext, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            requestOptions = baseRequestOptions.core;
        }
        if ((i7 & 2) != 0) {
            searchRequestContext = baseRequestOptions.requestContext;
        }
        return baseRequestOptions.copy(requestOptions, searchRequestContext);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RequestOptions getCore() {
        return this.core;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SearchRequestContext getRequestContext() {
        return this.requestContext;
    }

    @NotNull
    public final BaseRequestOptions copy(@NotNull RequestOptions core, @NotNull SearchRequestContext requestContext) {
        Intrinsics.j(core, "core");
        Intrinsics.j(requestContext, "requestContext");
        return new BaseRequestOptions(core, requestContext);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseRequestOptions)) {
            return false;
        }
        BaseRequestOptions baseRequestOptions = (BaseRequestOptions) other;
        return Intrinsics.e(this.core, baseRequestOptions.core) && Intrinsics.e(this.requestContext, baseRequestOptions.requestContext);
    }

    @NotNull
    public final RequestOptions getCore() {
        return this.core;
    }

    @NotNull
    public final SearchRequestContext getRequestContext() {
        return this.requestContext;
    }

    public int hashCode() {
        return (this.core.hashCode() * 31) + this.requestContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "BaseRequestOptions(core=" + this.core + ", requestContext=" + this.requestContext + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeSerializable(this.core);
        this.requestContext.writeToParcel(parcel, flags);
    }
}
