package com.mapbox.search.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.record.IndexableRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0000¢\u0006\u0002\u0010\u0002¨\u0006\b"}, d2 = {"Lcom/mapbox/search/result/SearchSuggestionType;", "Landroid/os/Parcelable;", "()V", "Brand", "Category", "IndexableRecordItem", "Query", "SearchResultSuggestion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class SearchSuggestionType implements Parcelable {

    @Parcelize
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mapbox/search/result/SearchSuggestionType$Brand;", "Lcom/mapbox/search/result/SearchSuggestionType;", "brandName", "", "brandId", "(Ljava/lang/String;Ljava/lang/String;)V", "getBrandId", "()Ljava/lang/String;", "getBrandName", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Brand extends SearchSuggestionType {

        @NotNull
        public static final Parcelable.Creator<Brand> CREATOR = new Creator();

        @NotNull
        private final String brandId;

        @NotNull
        private final String brandName;

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Brand> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Brand createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new Brand(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Brand[] newArray(int i7) {
                return new Brand[i7];
            }
        }

        public Brand(@NotNull String brandName, @NotNull String brandId) {
            Intrinsics.j(brandName, "brandName");
            Intrinsics.j(brandId, "brandId");
            this.brandName = brandName;
            this.brandId = brandId;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(Brand.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.result.SearchSuggestionType.Brand");
            }
            Brand brand = (Brand) other;
            return Intrinsics.e(this.brandName, brand.brandName) && Intrinsics.e(this.brandId, brand.brandId);
        }

        @NotNull
        public final String getBrandId() {
            return this.brandId;
        }

        @NotNull
        public final String getBrandName() {
            return this.brandName;
        }

        public int hashCode() {
            return (this.brandName.hashCode() * 31) + this.brandId.hashCode();
        }

        @NotNull
        public String toString() {
            return "Brand(brandName='" + this.brandName + "', brandId='" + this.brandId + "')";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            parcel.writeString(this.brandName);
            parcel.writeString(this.brandId);
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/mapbox/search/result/SearchSuggestionType$Category;", "Lcom/mapbox/search/result/SearchSuggestionType;", "canonicalName", "", "(Ljava/lang/String;)V", "getCanonicalName", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Category extends SearchSuggestionType {

        @NotNull
        public static final Parcelable.Creator<Category> CREATOR = new Creator();

        @NotNull
        private final String canonicalName;

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Category> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Category createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new Category(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Category[] newArray(int i7) {
                return new Category[i7];
            }
        }

        public Category(@NotNull String canonicalName) {
            Intrinsics.j(canonicalName, "canonicalName");
            this.canonicalName = canonicalName;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(Category.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other != null) {
                return Intrinsics.e(this.canonicalName, ((Category) other).canonicalName);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.result.SearchSuggestionType.Category");
        }

        @NotNull
        public final String getCanonicalName() {
            return this.canonicalName;
        }

        public int hashCode() {
            return this.canonicalName.hashCode();
        }

        @NotNull
        public String toString() {
            return "Category(canonicalName='" + this.canonicalName + "')";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            parcel.writeString(this.canonicalName);
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\u0019\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u0011\u0010\f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/mapbox/search/result/SearchSuggestionType$IndexableRecordItem;", "Lcom/mapbox/search/result/SearchSuggestionType;", "record", "Lcom/mapbox/search/record/IndexableRecord;", "dataProviderName", "", "(Lcom/mapbox/search/record/IndexableRecord;Ljava/lang/String;)V", "getDataProviderName", "()Ljava/lang/String;", "isFavoriteRecord", "", "()Z", "isHistoryRecord", "getRecord", "()Lcom/mapbox/search/record/IndexableRecord;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class IndexableRecordItem extends SearchSuggestionType {

        @NotNull
        public static final Parcelable.Creator<IndexableRecordItem> CREATOR = new Creator();

        @NotNull
        private final String dataProviderName;

        @NotNull
        private final IndexableRecord record;

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<IndexableRecordItem> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final IndexableRecordItem createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new IndexableRecordItem((IndexableRecord) parcel.readParcelable(IndexableRecordItem.class.getClassLoader()), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final IndexableRecordItem[] newArray(int i7) {
                return new IndexableRecordItem[i7];
            }
        }

        public IndexableRecordItem(@NotNull IndexableRecord record, @NotNull String dataProviderName) {
            Intrinsics.j(record, "record");
            Intrinsics.j(dataProviderName, "dataProviderName");
            this.record = record;
            this.dataProviderName = dataProviderName;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(IndexableRecordItem.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.result.SearchSuggestionType.IndexableRecordItem");
            }
            IndexableRecordItem indexableRecordItem = (IndexableRecordItem) other;
            return Intrinsics.e(this.record, indexableRecordItem.record) && Intrinsics.e(this.dataProviderName, indexableRecordItem.dataProviderName);
        }

        @NotNull
        public final String getDataProviderName() {
            return this.dataProviderName;
        }

        @NotNull
        public final IndexableRecord getRecord() {
            return this.record;
        }

        public int hashCode() {
            return (this.record.hashCode() * 31) + this.dataProviderName.hashCode();
        }

        public final boolean isFavoriteRecord() {
            return Intrinsics.e(this.dataProviderName, "com.mapbox.search.localProvider.favorite");
        }

        public final boolean isHistoryRecord() {
            return Intrinsics.e(this.dataProviderName, "com.mapbox.search.localProvider.history");
        }

        @NotNull
        public String toString() {
            return "IndexableRecordItem(record=" + this.record + ", dataProviderName='" + this.dataProviderName + "')";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            parcel.writeParcelable(this.record, flags);
            parcel.writeString(this.dataProviderName);
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/result/SearchSuggestionType$Query;", "Lcom/mapbox/search/result/SearchSuggestionType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Query extends SearchSuggestionType {

        @NotNull
        public static final Query INSTANCE = new Query();

        @NotNull
        public static final Parcelable.Creator<Query> CREATOR = new Creator();

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Query> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Query createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                parcel.readInt();
                return Query.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Query[] newArray(int i7) {
                return new Query[i7];
            }
        }

        private Query() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            parcel.writeInt(1);
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0010\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0015\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0019\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/mapbox/search/result/SearchSuggestionType$SearchResultSuggestion;", "Lcom/mapbox/search/result/SearchSuggestionType;", "types", "", "Lcom/mapbox/search/result/SearchResultType;", "([Lcom/mapbox/search/result/SearchResultType;)V", "", "(Ljava/util/List;)V", "getTypes", "()Ljava/util/List;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class SearchResultSuggestion extends SearchSuggestionType {

        @NotNull
        public static final Parcelable.Creator<SearchResultSuggestion> CREATOR = new Creator();

        @NotNull
        private final List<SearchResultType> types;

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SearchResultSuggestion> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final SearchResultSuggestion createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                int i7 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList.add(SearchResultType.valueOf(parcel.readString()));
                }
                return new SearchResultSuggestion(arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final SearchResultSuggestion[] newArray(int i7) {
                return new SearchResultSuggestion[i7];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SearchResultSuggestion(@NotNull List<? extends SearchResultType> types) {
            Intrinsics.j(types, "types");
            this.types = types;
            if (!types.isEmpty()) {
                return;
            }
            LogKt.logw$default("Provided types should not be empty!".toString(), null, 2, null);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(SearchResultSuggestion.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other != null) {
                return Intrinsics.e(this.types, ((SearchResultSuggestion) other).types);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.result.SearchSuggestionType.SearchResultSuggestion");
        }

        @NotNull
        public final List<SearchResultType> getTypes() {
            return this.types;
        }

        public int hashCode() {
            return this.types.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchResultSuggestion(types=" + this.types + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            List<SearchResultType> list = this.types;
            parcel.writeInt(list.size());
            Iterator<SearchResultType> it = list.iterator();
            while (it.hasNext()) {
                parcel.writeString(it.next().name());
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public SearchResultSuggestion(@NotNull SearchResultType... types) {
            this((List<? extends SearchResultType>) ArraysKt___ArraysJvmKt.f(types));
            Intrinsics.j(types, "types");
        }
    }
}
