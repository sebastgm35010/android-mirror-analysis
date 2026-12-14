package com.mapbox.search.base.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.search.base.BaseRequestOptions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0019\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0015HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/mapbox/search/base/result/BaseServerSearchSuggestion;", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "rawSearchResult", "Lcom/mapbox/search/base/result/BaseRawSearchResult;", "requestOptions", "Lcom/mapbox/search/base/BaseRequestOptions;", "(Lcom/mapbox/search/base/result/BaseRawSearchResult;Lcom/mapbox/search/base/BaseRequestOptions;)V", "getRawSearchResult", "()Lcom/mapbox/search/base/result/BaseRawSearchResult;", "getRequestOptions", "()Lcom/mapbox/search/base/BaseRequestOptions;", "type", "Lcom/mapbox/search/base/result/BaseSearchSuggestionType;", "getType$annotations", "()V", "getType", "()Lcom/mapbox/search/base/result/BaseSearchSuggestionType;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BaseServerSearchSuggestion extends BaseSearchSuggestion {

    @NotNull
    public static final Parcelable.Creator<BaseServerSearchSuggestion> CREATOR = new Creator();

    @NotNull
    private final BaseRawSearchResult rawSearchResult;

    @NotNull
    private final BaseRequestOptions requestOptions;

    @NotNull
    private final BaseSearchSuggestionType type;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BaseServerSearchSuggestion> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseServerSearchSuggestion createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new BaseServerSearchSuggestion(BaseRawSearchResult.CREATOR.createFromParcel(parcel), BaseRequestOptions.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseServerSearchSuggestion[] newArray(int i7) {
            return new BaseServerSearchSuggestion[i7];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:43:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:52:0x0110  */
    /* JADX WARN: Code duplicated, block: B:54:0x011a  */
    /* JADX WARN: Code duplicated, block: B:55:0x011e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0128  */
    /* JADX WARN: Code duplicated, block: B:59:0x0132  */
    /* JADX WARN: Code duplicated, block: B:61:0x013e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0143  */
    public BaseServerSearchSuggestion(@NotNull BaseRawSearchResult rawSearchResult, @NotNull BaseRequestOptions requestOptions) {
        BaseSearchSuggestionType brand;
        String extractedBrandName;
        String extractedBrandId;
        String categoryCanonicalName;
        super(rawSearchResult, null);
        Intrinsics.j(rawSearchResult, "rawSearchResult");
        Intrinsics.j(requestOptions, "requestOptions");
        this.rawSearchResult = rawSearchResult;
        this.requestOptions = requestOptions;
        boolean z6 = true;
        if (!(getRawSearchResult().getAction() != null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(getRawSearchResult().getType() != BaseRawResultType.CATEGORY || getRawSearchResult().isValidCategoryType())) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (getRawSearchResult().getType() == BaseRawResultType.BRAND && !getRawSearchResult().isValidBrandType()) {
            z6 = false;
        }
        if (!z6) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (BaseRawResultTypeKt.isValidMultiType(getRawSearchResult().getTypes())) {
            List<BaseRawResultType> types = getRawSearchResult().getTypes();
            if (!(types instanceof Collection) || !types.isEmpty()) {
                Iterator<T> it = types.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((BaseRawResultType) it.next()).isSearchResultType()) {
                            if (getRawSearchResult().getType() == BaseRawResultType.CATEGORY) {
                                categoryCanonicalName = getRawSearchResult().getCategoryCanonicalName();
                                if (categoryCanonicalName != null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                brand = new BaseSearchSuggestionType.Category(categoryCanonicalName);
                            } else if (getRawSearchResult().getType() == BaseRawResultType.BRAND) {
                                extractedBrandName = getRawSearchResult().getExtractedBrandName();
                                if (extractedBrandName != null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                extractedBrandId = getRawSearchResult().getExtractedBrandId();
                                if (extractedBrandId != null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                brand = new BaseSearchSuggestionType.Brand(extractedBrandName, extractedBrandId);
                            } else {
                                if (getRawSearchResult().getType() == BaseRawResultType.QUERY) {
                                    throw new IllegalStateException(Intrinsics.s("Illegal raw search result type: ", getRawSearchResult().getType()).toString());
                                }
                                brand = BaseSearchSuggestionType.Query.INSTANCE;
                            }
                        }
                    }
                }
            }
            List<BaseRawResultType> types2 = getRawSearchResult().getTypes();
            ArrayList arrayList = new ArrayList(g.v(types2, 10));
            Iterator<T> it2 = types2.iterator();
            while (it2.hasNext()) {
                BaseSearchResultType baseSearchResultTypeTryMapToSearchResultType = ((BaseRawResultType) it2.next()).tryMapToSearchResultType();
                Intrinsics.g(baseSearchResultTypeTryMapToSearchResultType);
                arrayList.add(baseSearchResultTypeTryMapToSearchResultType);
            }
            brand = new BaseSearchSuggestionType.SearchResultSuggestion(arrayList);
        } else if (getRawSearchResult().getType() == BaseRawResultType.CATEGORY) {
            categoryCanonicalName = getRawSearchResult().getCategoryCanonicalName();
            if (categoryCanonicalName != null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            brand = new BaseSearchSuggestionType.Category(categoryCanonicalName);
        } else if (getRawSearchResult().getType() == BaseRawResultType.BRAND) {
            extractedBrandName = getRawSearchResult().getExtractedBrandName();
            if (extractedBrandName != null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            extractedBrandId = getRawSearchResult().getExtractedBrandId();
            if (extractedBrandId != null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            brand = new BaseSearchSuggestionType.Brand(extractedBrandName, extractedBrandId);
        } else {
            if (getRawSearchResult().getType() == BaseRawResultType.QUERY) {
                throw new IllegalStateException(Intrinsics.s("Illegal raw search result type: ", getRawSearchResult().getType()).toString());
            }
            brand = BaseSearchSuggestionType.Query.INSTANCE;
        }
        this.type = brand;
    }

    public static /* synthetic */ BaseServerSearchSuggestion copy$default(BaseServerSearchSuggestion baseServerSearchSuggestion, BaseRawSearchResult baseRawSearchResult, BaseRequestOptions baseRequestOptions, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            baseRawSearchResult = baseServerSearchSuggestion.getRawSearchResult();
        }
        if ((i7 & 2) != 0) {
            baseRequestOptions = baseServerSearchSuggestion.getRequestOptions();
        }
        return baseServerSearchSuggestion.copy(baseRawSearchResult, baseRequestOptions);
    }

    public static /* synthetic */ void getType$annotations() {
    }

    @NotNull
    public final BaseRawSearchResult component1() {
        return getRawSearchResult();
    }

    @NotNull
    public final BaseRequestOptions component2() {
        return getRequestOptions();
    }

    @NotNull
    public final BaseServerSearchSuggestion copy(@NotNull BaseRawSearchResult rawSearchResult, @NotNull BaseRequestOptions requestOptions) {
        Intrinsics.j(rawSearchResult, "rawSearchResult");
        Intrinsics.j(requestOptions, "requestOptions");
        return new BaseServerSearchSuggestion(rawSearchResult, requestOptions);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseServerSearchSuggestion)) {
            return false;
        }
        BaseServerSearchSuggestion baseServerSearchSuggestion = (BaseServerSearchSuggestion) other;
        return Intrinsics.e(getRawSearchResult(), baseServerSearchSuggestion.getRawSearchResult()) && Intrinsics.e(getRequestOptions(), baseServerSearchSuggestion.getRequestOptions());
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @NotNull
    public BaseRawSearchResult getRawSearchResult() {
        return this.rawSearchResult;
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @NotNull
    public BaseRequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    @Override // com.mapbox.search.base.result.BaseSearchSuggestion
    @NotNull
    public BaseSearchSuggestionType getType() {
        return this.type;
    }

    public int hashCode() {
        return (getRawSearchResult().hashCode() * 31) + getRequestOptions().hashCode();
    }

    @NotNull
    public String toString() {
        return "BaseServerSearchSuggestion(rawSearchResult=" + getRawSearchResult() + ", requestOptions=" + getRequestOptions() + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        this.rawSearchResult.writeToParcel(parcel, flags);
        this.requestOptions.writeToParcel(parcel, flags);
    }
}
