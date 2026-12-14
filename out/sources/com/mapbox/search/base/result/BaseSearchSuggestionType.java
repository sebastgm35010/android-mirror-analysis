package com.mapbox.search.base.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.base.record.BaseIndexableRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchSuggestionType;", "Landroid/os/Parcelable;", "()V", "Brand", "Category", "IndexableRecordItem", "Query", "SearchResultSuggestion", "Lcom/mapbox/search/base/result/BaseSearchSuggestionType$SearchResultSuggestion;", "Lcom/mapbox/search/base/result/BaseSearchSuggestionType$Category;", "Lcom/mapbox/search/base/result/BaseSearchSuggestionType$Brand;", "Lcom/mapbox/search/base/result/BaseSearchSuggestionType$Query;", "Lcom/mapbox/search/base/result/BaseSearchSuggestionType$IndexableRecordItem;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class BaseSearchSuggestionType implements Parcelable {

    @Parcelize
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchSuggestionType$Brand;", "Lcom/mapbox/search/base/result/BaseSearchSuggestionType;", "brandName", "", "brandId", "(Ljava/lang/String;Ljava/lang/String;)V", "getBrandId", "()Ljava/lang/String;", "getBrandName", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class Brand extends BaseSearchSuggestionType {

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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Brand(@NotNull String brandName, @NotNull String brandId) {
            super(null);
            Intrinsics.j(brandName, "brandName");
            Intrinsics.j(brandId, "brandId");
            this.brandName = brandName;
            this.brandId = brandId;
        }

        public static /* synthetic */ Brand copy$default(Brand brand, String str, String str2, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = brand.brandName;
            }
            if ((i7 & 2) != 0) {
                str2 = brand.brandId;
            }
            return brand.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBrandName() {
            return this.brandName;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBrandId() {
            return this.brandId;
        }

        @NotNull
        public final Brand copy(@NotNull String brandName, @NotNull String brandId) {
            Intrinsics.j(brandName, "brandName");
            Intrinsics.j(brandId, "brandId");
            return new Brand(brandName, brandId);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Brand)) {
                return false;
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
            return "Brand(brandName=" + this.brandName + ", brandId=" + this.brandId + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            parcel.writeString(this.brandName);
            parcel.writeString(this.brandId);
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchSuggestionType$Category;", "Lcom/mapbox/search/base/result/BaseSearchSuggestionType;", "canonicalName", "", "(Ljava/lang/String;)V", "getCanonicalName", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class Category extends BaseSearchSuggestionType {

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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Category(@NotNull String canonicalName) {
            super(null);
            Intrinsics.j(canonicalName, "canonicalName");
            this.canonicalName = canonicalName;
        }

        public static /* synthetic */ Category copy$default(Category category, String str, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = category.canonicalName;
            }
            return category.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCanonicalName() {
            return this.canonicalName;
        }

        @NotNull
        public final Category copy(@NotNull String canonicalName) {
            Intrinsics.j(canonicalName, "canonicalName");
            return new Category(canonicalName);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Category) && Intrinsics.e(this.canonicalName, ((Category) other).canonicalName);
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
            return "Category(canonicalName=" + this.canonicalName + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            parcel.writeString(this.canonicalName);
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchSuggestionType$IndexableRecordItem;", "Lcom/mapbox/search/base/result/BaseSearchSuggestionType;", "record", "Lcom/mapbox/search/base/record/BaseIndexableRecord;", "dataProviderName", "", "(Lcom/mapbox/search/base/record/BaseIndexableRecord;Ljava/lang/String;)V", "getDataProviderName", "()Ljava/lang/String;", "getRecord", "()Lcom/mapbox/search/base/record/BaseIndexableRecord;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class IndexableRecordItem extends BaseSearchSuggestionType {

        @NotNull
        public static final Parcelable.Creator<IndexableRecordItem> CREATOR = new Creator();

        @NotNull
        private final String dataProviderName;

        @NotNull
        private final BaseIndexableRecord record;

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<IndexableRecordItem> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final IndexableRecordItem createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new IndexableRecordItem(BaseIndexableRecord.CREATOR.createFromParcel(parcel), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final IndexableRecordItem[] newArray(int i7) {
                return new IndexableRecordItem[i7];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IndexableRecordItem(@NotNull BaseIndexableRecord record, @NotNull String dataProviderName) {
            super(null);
            Intrinsics.j(record, "record");
            Intrinsics.j(dataProviderName, "dataProviderName");
            this.record = record;
            this.dataProviderName = dataProviderName;
        }

        public static /* synthetic */ IndexableRecordItem copy$default(IndexableRecordItem indexableRecordItem, BaseIndexableRecord baseIndexableRecord, String str, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                baseIndexableRecord = indexableRecordItem.record;
            }
            if ((i7 & 2) != 0) {
                str = indexableRecordItem.dataProviderName;
            }
            return indexableRecordItem.copy(baseIndexableRecord, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BaseIndexableRecord getRecord() {
            return this.record;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDataProviderName() {
            return this.dataProviderName;
        }

        @NotNull
        public final IndexableRecordItem copy(@NotNull BaseIndexableRecord record, @NotNull String dataProviderName) {
            Intrinsics.j(record, "record");
            Intrinsics.j(dataProviderName, "dataProviderName");
            return new IndexableRecordItem(record, dataProviderName);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IndexableRecordItem)) {
                return false;
            }
            IndexableRecordItem indexableRecordItem = (IndexableRecordItem) other;
            return Intrinsics.e(this.record, indexableRecordItem.record) && Intrinsics.e(this.dataProviderName, indexableRecordItem.dataProviderName);
        }

        @NotNull
        public final String getDataProviderName() {
            return this.dataProviderName;
        }

        @NotNull
        public final BaseIndexableRecord getRecord() {
            return this.record;
        }

        public int hashCode() {
            return (this.record.hashCode() * 31) + this.dataProviderName.hashCode();
        }

        @NotNull
        public String toString() {
            return "IndexableRecordItem(record=" + this.record + ", dataProviderName=" + this.dataProviderName + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.j(parcel, "out");
            this.record.writeToParcel(parcel, flags);
            parcel.writeString(this.dataProviderName);
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchSuggestionType$Query;", "Lcom/mapbox/search/base/result/BaseSearchSuggestionType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Query extends BaseSearchSuggestionType {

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
            super(null);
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

    public /* synthetic */ BaseSearchSuggestionType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Parcelize
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0015\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003J\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0019\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\rHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchSuggestionType$SearchResultSuggestion;", "Lcom/mapbox/search/base/result/BaseSearchSuggestionType;", "types", "", "Lcom/mapbox/search/base/result/BaseSearchResultType;", "([Lcom/mapbox/search/base/result/BaseSearchResultType;)V", "", "(Ljava/util/List;)V", "getTypes", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class SearchResultSuggestion extends BaseSearchSuggestionType {

        @NotNull
        public static final Parcelable.Creator<SearchResultSuggestion> CREATOR = new Creator();

        @NotNull
        private final List<BaseSearchResultType> types;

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
                    arrayList.add(BaseSearchResultType.valueOf(parcel.readString()));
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SearchResultSuggestion(@NotNull List<? extends BaseSearchResultType> types) {
            super(null);
            Intrinsics.j(types, "types");
            this.types = types;
            if (!types.isEmpty()) {
                return;
            }
            LogKt.logw$default("Provided types should not be empty!".toString(), null, 2, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SearchResultSuggestion copy$default(SearchResultSuggestion searchResultSuggestion, List list, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                list = searchResultSuggestion.types;
            }
            return searchResultSuggestion.copy(list);
        }

        @NotNull
        public final List<BaseSearchResultType> component1() {
            return this.types;
        }

        @NotNull
        public final SearchResultSuggestion copy(@NotNull List<? extends BaseSearchResultType> types) {
            Intrinsics.j(types, "types");
            return new SearchResultSuggestion(types);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SearchResultSuggestion) && Intrinsics.e(this.types, ((SearchResultSuggestion) other).types);
        }

        @NotNull
        public final List<BaseSearchResultType> getTypes() {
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
            List<BaseSearchResultType> list = this.types;
            parcel.writeInt(list.size());
            Iterator<BaseSearchResultType> it = list.iterator();
            while (it.hasNext()) {
                parcel.writeString(it.next().name());
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public SearchResultSuggestion(@NotNull BaseSearchResultType... types) {
            this((List<? extends BaseSearchResultType>) ArraysKt___ArraysJvmKt.f(types));
            Intrinsics.j(types, "types");
        }
    }

    private BaseSearchSuggestionType() {
    }
}
