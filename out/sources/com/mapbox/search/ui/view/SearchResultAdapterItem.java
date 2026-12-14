package com.mapbox.search.ui.view;

import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import com.mapbox.search.ResponseInfo;
import com.mapbox.search.base.utils.extension.DoubleKt;
import com.mapbox.search.record.HistoryRecord;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b&\u0018\u00002\u00020\u0001:\b\u0003\u0004\u0005\u0006\u0007\b\t\nB\u0007\b\u0000¢\u0006\u0002\u0010\u0002¨\u0006\u000b"}, d2 = {"Lcom/mapbox/search/ui/view/SearchResultAdapterItem;", "", "()V", "EmptyHistory", "EmptySearchResults", "Error", "History", "Loading", "MissingResultFeedback", "RecentSearchesHeader", "Result", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class SearchResultAdapterItem {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/search/ui/view/SearchResultAdapterItem$EmptyHistory;", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem;", "()V", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class EmptyHistory extends SearchResultAdapterItem {

        @NotNull
        public static final EmptyHistory INSTANCE = new EmptyHistory();

        private EmptyHistory() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/search/ui/view/SearchResultAdapterItem$EmptySearchResults;", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem;", "()V", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class EmptySearchResults extends SearchResultAdapterItem {

        @NotNull
        public static final EmptySearchResults INSTANCE = new EmptySearchResults();

        private EmptySearchResults() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/mapbox/search/ui/view/SearchResultAdapterItem$Error;", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem;", "uiError", "Lcom/mapbox/search/ui/view/UiError;", "(Lcom/mapbox/search/ui/view/UiError;)V", "getUiError", "()Lcom/mapbox/search/ui/view/UiError;", "equals", "", "other", "", "hashCode", "", "toString", "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Error extends SearchResultAdapterItem {

        @NotNull
        private final UiError uiError;

        public Error(@NotNull UiError uiError) {
            Intrinsics.j(uiError, "uiError");
            this.uiError = uiError;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(Error.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other != null) {
                return Intrinsics.e(this.uiError, ((Error) other).uiError);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.ui.view.SearchResultAdapterItem.Error");
        }

        @NotNull
        public final UiError getUiError() {
            return this.uiError;
        }

        public int hashCode() {
            return this.uiError.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(uiError=" + this.uiError + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/mapbox/search/ui/view/SearchResultAdapterItem$History;", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem;", "record", "Lcom/mapbox/search/record/HistoryRecord;", "isFavorite", "", "(Lcom/mapbox/search/record/HistoryRecord;Z)V", "()Z", "getRecord", "()Lcom/mapbox/search/record/HistoryRecord;", "equals", "other", "", "hashCode", "", "toString", "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class History extends SearchResultAdapterItem {
        private final boolean isFavorite;

        @NotNull
        private final HistoryRecord record;

        public History(@NotNull HistoryRecord record, boolean z6) {
            Intrinsics.j(record, "record");
            this.record = record;
            this.isFavorite = z6;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(History.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.ui.view.SearchResultAdapterItem.History");
            }
            History history = (History) other;
            return Intrinsics.e(this.record, history.record) && this.isFavorite == history.isFavorite;
        }

        @NotNull
        public final HistoryRecord getRecord() {
            return this.record;
        }

        public int hashCode() {
            return (this.record.hashCode() * 31) + Boolean.hashCode(this.isFavorite);
        }

        /* JADX INFO: renamed from: isFavorite, reason: from getter */
        public final boolean getIsFavorite() {
            return this.isFavorite;
        }

        @NotNull
        public String toString() {
            return "History(record=" + this.record + ", isFavorite=" + this.isFavorite + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/search/ui/view/SearchResultAdapterItem$Loading;", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem;", "()V", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Loading extends SearchResultAdapterItem {

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/mapbox/search/ui/view/SearchResultAdapterItem$MissingResultFeedback;", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem;", "responseInfo", "Lcom/mapbox/search/ResponseInfo;", "(Lcom/mapbox/search/ResponseInfo;)V", "getResponseInfo", "()Lcom/mapbox/search/ResponseInfo;", "equals", "", "other", "", "hashCode", "", "toString", "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class MissingResultFeedback extends SearchResultAdapterItem {

        @NotNull
        private final ResponseInfo responseInfo;

        public MissingResultFeedback(@NotNull ResponseInfo responseInfo) {
            Intrinsics.j(responseInfo, "responseInfo");
            this.responseInfo = responseInfo;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(MissingResultFeedback.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other != null) {
                return Intrinsics.e(this.responseInfo, ((MissingResultFeedback) other).responseInfo);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.ui.view.SearchResultAdapterItem.MissingResultFeedback");
        }

        @NotNull
        public final ResponseInfo getResponseInfo() {
            return this.responseInfo;
        }

        public int hashCode() {
            return this.responseInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "MissingResultFeedback(responseInfo=" + this.responseInfo + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/search/ui/view/SearchResultAdapterItem$RecentSearchesHeader;", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem;", "()V", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class RecentSearchesHeader extends SearchResultAdapterItem {

        @NotNull
        public static final RecentSearchesHeader INSTANCE = new RecentSearchesHeader();

        private RecentSearchesHeader() {
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001BO\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u001f\u001a\u00020\bH\u0016J\b\u0010 \u001a\u00020!H\u0016R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006\""}, d2 = {"Lcom/mapbox/search/ui/view/SearchResultAdapterItem$Result;", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem;", H5PersonalNormalWebCover.KEY_TITLE, "", "subtitle", "distanceMeters", "", "drawable", "", "drawableColor", "isPopulateQueryVisible", "", "payload", "", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Double;ILjava/lang/Integer;ZLjava/lang/Object;)V", "getDistanceMeters", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDrawable", "()I", "getDrawableColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "getPayload", "()Ljava/lang/Object;", "getSubtitle", "()Ljava/lang/CharSequence;", "getTitle", "equals", "other", "hashCode", "toString", "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Result extends SearchResultAdapterItem {

        @Nullable
        private final Double distanceMeters;
        private final int drawable;

        @Nullable
        private final Integer drawableColor;
        private final boolean isPopulateQueryVisible;

        @Nullable
        private final Object payload;

        @Nullable
        private final CharSequence subtitle;

        @NotNull
        private final CharSequence title;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Result(@NotNull CharSequence title, @Nullable CharSequence charSequence, @Nullable Double d7, @DrawableRes int i7) {
            this(title, charSequence, d7, i7, null, false, null, 112, null);
            Intrinsics.j(title, "title");
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(Result.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.ui.view.SearchResultAdapterItem.Result");
            }
            Result result = (Result) other;
            return Intrinsics.e(this.title, result.title) && Intrinsics.e(this.subtitle, result.subtitle) && DoubleKt.safeCompareTo(this.distanceMeters, result.distanceMeters) && this.drawable == result.drawable && Intrinsics.e(this.drawableColor, result.drawableColor) && this.isPopulateQueryVisible == result.isPopulateQueryVisible && Intrinsics.e(this.payload, result.payload);
        }

        @Nullable
        public final Double getDistanceMeters() {
            return this.distanceMeters;
        }

        public final int getDrawable() {
            return this.drawable;
        }

        @Nullable
        public final Integer getDrawableColor() {
            return this.drawableColor;
        }

        @Nullable
        public final Object getPayload() {
            return this.payload;
        }

        @Nullable
        public final CharSequence getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final CharSequence getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            CharSequence charSequence = this.subtitle;
            int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            Double d7 = this.distanceMeters;
            int iHashCode3 = (((iHashCode2 + (d7 == null ? 0 : d7.hashCode())) * 31) + this.drawable) * 31;
            Integer num = this.drawableColor;
            int iHashCode4 = (((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.isPopulateQueryVisible)) * 31;
            Object obj = this.payload;
            return iHashCode4 + (obj != null ? obj.hashCode() : 0);
        }

        /* JADX INFO: renamed from: isPopulateQueryVisible, reason: from getter */
        public final boolean getIsPopulateQueryVisible() {
            return this.isPopulateQueryVisible;
        }

        @NotNull
        public String toString() {
            return "Result(title=" + ((Object) this.title) + ", subtitle=" + ((Object) this.subtitle) + ", distanceMeters=" + this.distanceMeters + ", drawable=" + this.drawable + ", drawableColor=" + this.drawableColor + ", isPopulateQueryVisible=" + this.isPopulateQueryVisible + ", payload=" + this.payload + ')';
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Result(@NotNull CharSequence title, @Nullable CharSequence charSequence, @Nullable Double d7, @DrawableRes int i7, @ColorInt @Nullable Integer num) {
            this(title, charSequence, d7, i7, num, false, null, 96, null);
            Intrinsics.j(title, "title");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Result(@NotNull CharSequence title, @Nullable CharSequence charSequence, @Nullable Double d7, @DrawableRes int i7, @ColorInt @Nullable Integer num, boolean z6) {
            this(title, charSequence, d7, i7, num, z6, null, 64, null);
            Intrinsics.j(title, "title");
        }

        public /* synthetic */ Result(CharSequence charSequence, CharSequence charSequence2, Double d7, int i7, Integer num, boolean z6, Object obj, int i8, DefaultConstructorMarker defaultConstructorMarker) {
            this(charSequence, charSequence2, d7, i7, (i8 & 16) != 0 ? null : num, (i8 & 32) != 0 ? false : z6, (i8 & 64) != 0 ? null : obj);
        }

        @JvmOverloads
        public Result(@NotNull CharSequence title, @Nullable CharSequence charSequence, @Nullable Double d7, @DrawableRes int i7, @ColorInt @Nullable Integer num, boolean z6, @Nullable Object obj) {
            Intrinsics.j(title, "title");
            this.title = title;
            this.subtitle = charSequence;
            this.distanceMeters = d7;
            this.drawable = i7;
            this.drawableColor = num;
            this.isPopulateQueryVisible = z6;
            this.payload = obj;
        }
    }
}
