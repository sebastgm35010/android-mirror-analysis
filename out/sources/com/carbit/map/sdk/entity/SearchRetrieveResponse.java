package com.carbit.map.sdk.entity;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/carbit/map/sdk/entity/SearchRetrieveResponse;", "", "attribution", "", "features", "", "Lcom/carbit/map/sdk/entity/Feature;", "type", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getAttribution", "()Ljava/lang/String;", "getFeatures", "()Ljava/util/List;", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SearchRetrieveResponse {

    @NotNull
    private final String attribution;

    @NotNull
    private final List<Feature> features;

    @NotNull
    private final String type;

    public SearchRetrieveResponse(@NotNull String attribution, @NotNull List<Feature> features, @NotNull String type) {
        Intrinsics.j(attribution, "attribution");
        Intrinsics.j(features, "features");
        Intrinsics.j(type, "type");
        this.attribution = attribution;
        this.features = features;
        this.type = type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchRetrieveResponse copy$default(SearchRetrieveResponse searchRetrieveResponse, String str, List list, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = searchRetrieveResponse.attribution;
        }
        if ((i7 & 2) != 0) {
            list = searchRetrieveResponse.features;
        }
        if ((i7 & 4) != 0) {
            str2 = searchRetrieveResponse.type;
        }
        return searchRetrieveResponse.copy(str, list, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttribution() {
        return this.attribution;
    }

    @NotNull
    public final List<Feature> component2() {
        return this.features;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final SearchRetrieveResponse copy(@NotNull String attribution, @NotNull List<Feature> features, @NotNull String type) {
        Intrinsics.j(attribution, "attribution");
        Intrinsics.j(features, "features");
        Intrinsics.j(type, "type");
        return new SearchRetrieveResponse(attribution, features, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchRetrieveResponse)) {
            return false;
        }
        SearchRetrieveResponse searchRetrieveResponse = (SearchRetrieveResponse) other;
        return Intrinsics.e(this.attribution, searchRetrieveResponse.attribution) && Intrinsics.e(this.features, searchRetrieveResponse.features) && Intrinsics.e(this.type, searchRetrieveResponse.type);
    }

    @NotNull
    public final String getAttribution() {
        return this.attribution;
    }

    @NotNull
    public final List<Feature> getFeatures() {
        return this.features;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.attribution.hashCode() * 31) + this.features.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchRetrieveResponse(attribution=" + this.attribution + ", features=" + this.features + ", type=" + this.type + ')';
    }
}
