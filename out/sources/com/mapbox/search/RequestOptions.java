package com.mapbox.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.actions.SearchIntents;
import com.mapbox.search.base.result.SearchRequestContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B?\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJS\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\u001aJ\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096\u0002J\b\u0010 \u001a\u00020\u001cH\u0016J\b\u0010!\u001a\u00020\u0003H\u0016J\u0019\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006'"}, d2 = {"Lcom/mapbox/search/RequestOptions;", "Landroid/os/Parcelable;", SearchIntents.EXTRA_QUERY, "", "options", "Lcom/mapbox/search/SearchOptions;", "proximityRewritten", "", "originRewritten", "endpoint", "sessionID", "requestContext", "Lcom/mapbox/search/base/result/SearchRequestContext;", "(Ljava/lang/String;Lcom/mapbox/search/SearchOptions;ZZLjava/lang/String;Ljava/lang/String;Lcom/mapbox/search/base/result/SearchRequestContext;)V", "getEndpoint", "()Ljava/lang/String;", "getOptions", "()Lcom/mapbox/search/SearchOptions;", "getOriginRewritten", "()Z", "getProximityRewritten", "getQuery", "getRequestContext$mapbox_search_android_ndk27_release", "()Lcom/mapbox/search/base/result/SearchRequestContext;", "getSessionID", "copy", "copy$mapbox_search_android_ndk27_release", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RequestOptions implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RequestOptions> CREATOR = new Creator();

    @NotNull
    private final String endpoint;

    @NotNull
    private final SearchOptions options;
    private final boolean originRewritten;
    private final boolean proximityRewritten;

    @NotNull
    private final String query;

    @NotNull
    private final SearchRequestContext requestContext;

    @NotNull
    private final String sessionID;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RequestOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final RequestOptions createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new RequestOptions(parcel.readString(), SearchOptions.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString(), (SearchRequestContext) parcel.readParcelable(RequestOptions.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final RequestOptions[] newArray(int i7) {
            return new RequestOptions[i7];
        }
    }

    public RequestOptions(@NotNull String query, @NotNull SearchOptions options, boolean z6, boolean z7, @NotNull String endpoint, @NotNull String sessionID, @NotNull SearchRequestContext requestContext) {
        Intrinsics.j(query, "query");
        Intrinsics.j(options, "options");
        Intrinsics.j(endpoint, "endpoint");
        Intrinsics.j(sessionID, "sessionID");
        Intrinsics.j(requestContext, "requestContext");
        this.query = query;
        this.options = options;
        this.proximityRewritten = z6;
        this.originRewritten = z7;
        this.endpoint = endpoint;
        this.sessionID = sessionID;
        this.requestContext = requestContext;
    }

    public static /* synthetic */ RequestOptions copy$mapbox_search_android_ndk27_release$default(RequestOptions requestOptions, String str, SearchOptions searchOptions, boolean z6, boolean z7, String str2, String str3, SearchRequestContext searchRequestContext, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = requestOptions.query;
        }
        if ((i7 & 2) != 0) {
            searchOptions = requestOptions.options;
        }
        SearchOptions searchOptions2 = searchOptions;
        if ((i7 & 4) != 0) {
            z6 = requestOptions.proximityRewritten;
        }
        boolean z8 = z6;
        if ((i7 & 8) != 0) {
            z7 = requestOptions.originRewritten;
        }
        boolean z9 = z7;
        if ((i7 & 16) != 0) {
            str2 = requestOptions.endpoint;
        }
        String str4 = str2;
        if ((i7 & 32) != 0) {
            str3 = requestOptions.sessionID;
        }
        String str5 = str3;
        if ((i7 & 64) != 0) {
            searchRequestContext = requestOptions.requestContext;
        }
        return requestOptions.copy$mapbox_search_android_ndk27_release(str, searchOptions2, z8, z9, str4, str5, searchRequestContext);
    }

    public final /* synthetic */ RequestOptions copy$mapbox_search_android_ndk27_release(String query, SearchOptions options, boolean proximityRewritten, boolean originRewritten, String endpoint, String sessionID, SearchRequestContext requestContext) {
        Intrinsics.j(query, "query");
        Intrinsics.j(options, "options");
        Intrinsics.j(endpoint, "endpoint");
        Intrinsics.j(sessionID, "sessionID");
        Intrinsics.j(requestContext, "requestContext");
        return new RequestOptions(query, options, proximityRewritten, originRewritten, endpoint, sessionID, requestContext);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RequestOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.RequestOptions");
        }
        RequestOptions requestOptions = (RequestOptions) other;
        return Intrinsics.e(this.query, requestOptions.query) && Intrinsics.e(this.options, requestOptions.options) && this.proximityRewritten == requestOptions.proximityRewritten && this.originRewritten == requestOptions.originRewritten && Intrinsics.e(this.endpoint, requestOptions.endpoint) && Intrinsics.e(this.sessionID, requestOptions.sessionID) && Intrinsics.e(this.requestContext, requestOptions.requestContext);
    }

    @NotNull
    public final String getEndpoint() {
        return this.endpoint;
    }

    @NotNull
    public final SearchOptions getOptions() {
        return this.options;
    }

    public final boolean getOriginRewritten() {
        return this.originRewritten;
    }

    public final boolean getProximityRewritten() {
        return this.proximityRewritten;
    }

    @NotNull
    public final String getQuery() {
        return this.query;
    }

    /* JADX INFO: renamed from: getRequestContext$mapbox_search_android_ndk27_release, reason: from getter */
    public final /* synthetic */ SearchRequestContext getRequestContext() {
        return this.requestContext;
    }

    @NotNull
    public final String getSessionID() {
        return this.sessionID;
    }

    public int hashCode() {
        return (((((((((((this.query.hashCode() * 31) + this.options.hashCode()) * 31) + Boolean.hashCode(this.proximityRewritten)) * 31) + Boolean.hashCode(this.originRewritten)) * 31) + this.endpoint.hashCode()) * 31) + this.sessionID.hashCode()) * 31) + this.requestContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "RequestOptions(query='" + this.query + "', options=" + this.options + ", proximityRewritten=" + this.proximityRewritten + ", originRewritten=" + this.originRewritten + ", endpoint='" + this.endpoint + "', sessionID='" + this.sessionID + "', requestContext=" + this.requestContext + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.query);
        this.options.writeToParcel(parcel, flags);
        parcel.writeInt(this.proximityRewritten ? 1 : 0);
        parcel.writeInt(this.originRewritten ? 1 : 0);
        parcel.writeString(this.endpoint);
        parcel.writeString(this.sessionID);
        parcel.writeParcelable(this.requestContext, flags);
    }
}
