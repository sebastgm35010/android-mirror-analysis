package com.mapbox.search.analytics.events;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\tJ,\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0019\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016HÖ\u0001R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/mapbox/search/analytics/events/SearchResultsInfo;", "Landroid/os/Parcelable;", "results", "", "Lcom/mapbox/search/analytics/events/SearchResultEntry;", "multiStepSearch", "", "(Ljava/util/List;Ljava/lang/Boolean;)V", "getMultiStepSearch", "()Ljava/lang/Boolean;", "setMultiStepSearch", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getResults", "()Ljava/util/List;", "setResults", "(Ljava/util/List;)V", "component1", "component2", "copy", "(Ljava/util/List;Ljava/lang/Boolean;)Lcom/mapbox/search/analytics/events/SearchResultsInfo;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SearchResultsInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SearchResultsInfo> CREATOR = new Creator();

    @SerializedName("multiStepSearch")
    @Nullable
    private Boolean multiStepSearch;

    @SerializedName("results")
    @Nullable
    private List<SearchResultEntry> results;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SearchResultsInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchResultsInfo createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.j(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i7 = parcel.readInt();
                arrayList = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList.add(SearchResultEntry.CREATOR.createFromParcel(parcel));
                }
            }
            return new SearchResultsInfo(arrayList, parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchResultsInfo[] newArray(int i7) {
            return new SearchResultsInfo[i7];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchResultsInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchResultsInfo copy$default(SearchResultsInfo searchResultsInfo, List list, Boolean bool, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = searchResultsInfo.results;
        }
        if ((i7 & 2) != 0) {
            bool = searchResultsInfo.multiStepSearch;
        }
        return searchResultsInfo.copy(list, bool);
    }

    @Nullable
    public final List<SearchResultEntry> component1() {
        return this.results;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getMultiStepSearch() {
        return this.multiStepSearch;
    }

    @NotNull
    public final SearchResultsInfo copy(@Nullable List<SearchResultEntry> results, @Nullable Boolean multiStepSearch) {
        return new SearchResultsInfo(results, multiStepSearch);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultsInfo)) {
            return false;
        }
        SearchResultsInfo searchResultsInfo = (SearchResultsInfo) other;
        return Intrinsics.e(this.results, searchResultsInfo.results) && Intrinsics.e(this.multiStepSearch, searchResultsInfo.multiStepSearch);
    }

    @Nullable
    public final Boolean getMultiStepSearch() {
        return this.multiStepSearch;
    }

    @Nullable
    public final List<SearchResultEntry> getResults() {
        return this.results;
    }

    public int hashCode() {
        List<SearchResultEntry> list = this.results;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.multiStepSearch;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final void setMultiStepSearch(@Nullable Boolean bool) {
        this.multiStepSearch = bool;
    }

    public final void setResults(@Nullable List<SearchResultEntry> list) {
        this.results = list;
    }

    @NotNull
    public String toString() {
        return "SearchResultsInfo(results=" + this.results + ", multiStepSearch=" + this.multiStepSearch + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        List<SearchResultEntry> list = this.results;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<SearchResultEntry> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, flags);
            }
        }
        Boolean bool = this.multiStepSearch;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public SearchResultsInfo(@Nullable List<SearchResultEntry> list, @Nullable Boolean bool) {
        this.results = list;
        this.multiStepSearch = bool;
    }

    public /* synthetic */ SearchResultsInfo(List list, Boolean bool, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : list, (i7 & 2) != 0 ? null : bool);
    }
}
