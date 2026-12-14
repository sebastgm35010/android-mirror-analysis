package com.mapbox.search.ui.view.place;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.search.ResponseInfo;
import com.mapbox.search.record.FavoriteRecord;
import com.mapbox.search.record.HistoryRecord;
import com.mapbox.search.result.SearchResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/mapbox/search/ui/view/place/IncorrectSearchPlaceFeedback;", "Landroid/os/Parcelable;", "()V", "FavoriteFeedback", "HistoryFeedback", "SearchResultFeedback", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class IncorrectSearchPlaceFeedback implements Parcelable {

    @Parcelize
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0019\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/mapbox/search/ui/view/place/IncorrectSearchPlaceFeedback$FavoriteFeedback;", "Lcom/mapbox/search/ui/view/place/IncorrectSearchPlaceFeedback;", "favoriteRecord", "Lcom/mapbox/search/record/FavoriteRecord;", "(Lcom/mapbox/search/record/FavoriteRecord;)V", "getFavoriteRecord", "()Lcom/mapbox/search/record/FavoriteRecord;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class FavoriteFeedback extends IncorrectSearchPlaceFeedback {

        @NotNull
        public static final Parcelable.Creator<FavoriteFeedback> CREATOR = new Creator();

        @NotNull
        private final FavoriteRecord favoriteRecord;

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FavoriteFeedback> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final FavoriteFeedback createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new FavoriteFeedback((FavoriteRecord) parcel.readParcelable(FavoriteFeedback.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final FavoriteFeedback[] newArray(int i7) {
                return new FavoriteFeedback[i7];
            }
        }

        public FavoriteFeedback(@NotNull FavoriteRecord favoriteRecord) {
            Intrinsics.j(favoriteRecord, "favoriteRecord");
            this.favoriteRecord = favoriteRecord;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(FavoriteFeedback.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other != null) {
                return Intrinsics.e(this.favoriteRecord, ((FavoriteFeedback) other).favoriteRecord);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.ui.view.place.IncorrectSearchPlaceFeedback.FavoriteFeedback");
        }

        @NotNull
        public final FavoriteRecord getFavoriteRecord() {
            return this.favoriteRecord;
        }

        public int hashCode() {
            return this.favoriteRecord.hashCode();
        }

        @NotNull
        public String toString() {
            return "FavoriteFeedback(favoriteRecord=" + this.favoriteRecord + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            parcel.writeParcelable(this.favoriteRecord, flags);
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0019\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/mapbox/search/ui/view/place/IncorrectSearchPlaceFeedback$HistoryFeedback;", "Lcom/mapbox/search/ui/view/place/IncorrectSearchPlaceFeedback;", "historyRecord", "Lcom/mapbox/search/record/HistoryRecord;", "(Lcom/mapbox/search/record/HistoryRecord;)V", "getHistoryRecord", "()Lcom/mapbox/search/record/HistoryRecord;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class HistoryFeedback extends IncorrectSearchPlaceFeedback {

        @NotNull
        public static final Parcelable.Creator<HistoryFeedback> CREATOR = new Creator();

        @NotNull
        private final HistoryRecord historyRecord;

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<HistoryFeedback> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final HistoryFeedback createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new HistoryFeedback((HistoryRecord) parcel.readParcelable(HistoryFeedback.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final HistoryFeedback[] newArray(int i7) {
                return new HistoryFeedback[i7];
            }
        }

        public HistoryFeedback(@NotNull HistoryRecord historyRecord) {
            Intrinsics.j(historyRecord, "historyRecord");
            this.historyRecord = historyRecord;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(HistoryFeedback.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other != null) {
                return Intrinsics.e(this.historyRecord, ((HistoryFeedback) other).historyRecord);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.ui.view.place.IncorrectSearchPlaceFeedback.HistoryFeedback");
        }

        @NotNull
        public final HistoryRecord getHistoryRecord() {
            return this.historyRecord;
        }

        public int hashCode() {
            return this.historyRecord.hashCode();
        }

        @NotNull
        public String toString() {
            return "HistoryFeedback(historyRecord=" + this.historyRecord + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            parcel.writeParcelable(this.historyRecord, flags);
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/mapbox/search/ui/view/place/IncorrectSearchPlaceFeedback$SearchResultFeedback;", "Lcom/mapbox/search/ui/view/place/IncorrectSearchPlaceFeedback;", "searchResult", "Lcom/mapbox/search/result/SearchResult;", "responseInfo", "Lcom/mapbox/search/ResponseInfo;", "(Lcom/mapbox/search/result/SearchResult;Lcom/mapbox/search/ResponseInfo;)V", "getResponseInfo", "()Lcom/mapbox/search/ResponseInfo;", "getSearchResult", "()Lcom/mapbox/search/result/SearchResult;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class SearchResultFeedback extends IncorrectSearchPlaceFeedback {

        @NotNull
        public static final Parcelable.Creator<SearchResultFeedback> CREATOR = new Creator();

        @NotNull
        private final ResponseInfo responseInfo;

        @NotNull
        private final SearchResult searchResult;

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SearchResultFeedback> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final SearchResultFeedback createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new SearchResultFeedback((SearchResult) parcel.readParcelable(SearchResultFeedback.class.getClassLoader()), (ResponseInfo) parcel.readParcelable(SearchResultFeedback.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final SearchResultFeedback[] newArray(int i7) {
                return new SearchResultFeedback[i7];
            }
        }

        public SearchResultFeedback(@NotNull SearchResult searchResult, @NotNull ResponseInfo responseInfo) {
            Intrinsics.j(searchResult, "searchResult");
            Intrinsics.j(responseInfo, "responseInfo");
            this.searchResult = searchResult;
            this.responseInfo = responseInfo;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(SearchResultFeedback.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.ui.view.place.IncorrectSearchPlaceFeedback.SearchResultFeedback");
            }
            SearchResultFeedback searchResultFeedback = (SearchResultFeedback) other;
            return Intrinsics.e(this.searchResult, searchResultFeedback.searchResult) && Intrinsics.e(this.responseInfo, searchResultFeedback.responseInfo);
        }

        @NotNull
        public final ResponseInfo getResponseInfo() {
            return this.responseInfo;
        }

        @NotNull
        public final SearchResult getSearchResult() {
            return this.searchResult;
        }

        public int hashCode() {
            return (this.searchResult.hashCode() * 31) + this.responseInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchResultFeedback(searchResult=" + this.searchResult + ", responseInfo=" + this.responseInfo + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            parcel.writeParcelable(this.searchResult, flags);
            parcel.writeParcelable(this.responseInfo, flags);
        }
    }
}
