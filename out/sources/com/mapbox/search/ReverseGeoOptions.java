package com.mapbox.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.search.base.IsoLanguageKt;
import com.mapbox.search.common.Country;
import com.mapbox.search.common.Language;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001,B]\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJc\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\u0002\u0010\u001cJ\t\u0010\u001d\u001a\u00020\nHÖ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0096\u0002J\b\u0010\"\u001a\u00020\nH\u0016J\u0006\u0010#\u001a\u00020$J\b\u0010%\u001a\u00020&H\u0016J\u0019\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013¨\u0006-"}, d2 = {"Lcom/mapbox/search/ReverseGeoOptions;", "Landroid/os/Parcelable;", TtmlNode.CENTER, "Lcom/mapbox/geojson/Point;", "countries", "", "Lcom/mapbox/search/common/IsoCountryCode;", "languages", "Lcom/mapbox/search/common/IsoLanguageCode;", MapboxMap.QFE_LIMIT, "", "reverseMode", "Lcom/mapbox/search/ReverseMode;", "types", "Lcom/mapbox/search/QueryType;", "(Lcom/mapbox/geojson/Point;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Lcom/mapbox/search/ReverseMode;Ljava/util/List;)V", "getCenter", "()Lcom/mapbox/geojson/Point;", "getCountries", "()Ljava/util/List;", "getLanguages", "getLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReverseMode", "()Lcom/mapbox/search/ReverseMode;", "getTypes", "copy", "(Lcom/mapbox/geojson/Point;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Lcom/mapbox/search/ReverseMode;Ljava/util/List;)Lcom/mapbox/search/ReverseGeoOptions;", "describeContents", "equals", "", "other", "", "hashCode", "toBuilder", "Lcom/mapbox/search/ReverseGeoOptions$Builder;", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Builder", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReverseGeoOptions implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ReverseGeoOptions> CREATOR = new Creator();

    @NotNull
    private final Point center;

    @Nullable
    private final List<Country> countries;

    @Nullable
    private final List<Language> languages;

    @Nullable
    private final Integer limit;

    @Nullable
    private final ReverseMode reverseMode;

    @Nullable
    private final List<QueryType> types;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0014\u001a\u00020\u0003J\u001f\u0010\b\u001a\u00020\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0015\"\u00020\n¢\u0006\u0002\u0010\u0016J\u0014\u0010\b\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u001f\u0010\u000b\u001a\u00020\u00002\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u0015\"\u00020\f¢\u0006\u0002\u0010\u0017J\u0014\u0010\u000b\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011J\u001f\u0010\u0012\u001a\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u0015\"\u00020\u0013¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0012\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\tR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mapbox/search/ReverseGeoOptions$Builder;", "", "options", "Lcom/mapbox/search/ReverseGeoOptions;", "(Lcom/mapbox/search/ReverseGeoOptions;)V", TtmlNode.CENTER, "Lcom/mapbox/geojson/Point;", "(Lcom/mapbox/geojson/Point;)V", "countries", "", "Lcom/mapbox/search/common/IsoCountryCode;", "languages", "Lcom/mapbox/search/common/IsoLanguageCode;", MapboxMap.QFE_LIMIT, "", "Ljava/lang/Integer;", "reverseMode", "Lcom/mapbox/search/ReverseMode;", "types", "Lcom/mapbox/search/QueryType;", "build", "", "([Lcom/mapbox/search/common/IsoCountryCode;)Lcom/mapbox/search/ReverseGeoOptions$Builder;", "([Lcom/mapbox/search/common/IsoLanguageCode;)Lcom/mapbox/search/ReverseGeoOptions$Builder;", "([Lcom/mapbox/search/QueryType;)Lcom/mapbox/search/ReverseGeoOptions$Builder;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private final Point center;

        @Nullable
        private List<Country> countries;

        @Nullable
        private List<Language> languages;

        @Nullable
        private Integer limit;

        @Nullable
        private ReverseMode reverseMode;

        @Nullable
        private List<? extends QueryType> types;

        public Builder(@NotNull Point center) {
            Intrinsics.j(center, "center");
            this.center = center;
            this.languages = kotlin.collections.e.e(IsoLanguageKt.defaultLocaleLanguage());
        }

        @NotNull
        public final ReverseGeoOptions build() {
            return new ReverseGeoOptions(this.center, this.countries, this.languages, this.limit, this.reverseMode, this.types);
        }

        @NotNull
        public final Builder countries(@NotNull Country... countries) {
            Intrinsics.j(countries, "countries");
            this.countries = ArraysKt___ArraysKt.z0(countries);
            return this;
        }

        @NotNull
        public final Builder languages(@NotNull Language... languages) {
            Intrinsics.j(languages, "languages");
            this.languages = ArraysKt___ArraysKt.z0(languages);
            return this;
        }

        @NotNull
        public final Builder limit(int limit) {
            this.limit = Integer.valueOf(limit);
            return this;
        }

        @NotNull
        public final Builder reverseMode(@NotNull ReverseMode reverseMode) {
            Intrinsics.j(reverseMode, "reverseMode");
            this.reverseMode = reverseMode;
            return this;
        }

        @NotNull
        public final Builder types(@NotNull QueryType... types) {
            Intrinsics.j(types, "types");
            this.types = ArraysKt___ArraysKt.z0(types);
            return this;
        }

        @NotNull
        public final Builder countries(@NotNull List<Country> countries) {
            Intrinsics.j(countries, "countries");
            this.countries = countries;
            return this;
        }

        @NotNull
        public final Builder languages(@NotNull List<Language> languages) {
            Intrinsics.j(languages, "languages");
            this.languages = languages;
            return this;
        }

        @NotNull
        public final Builder types(@NotNull List<? extends QueryType> types) {
            Intrinsics.j(types, "types");
            this.types = types;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull ReverseGeoOptions options) {
            this(options.getCenter());
            Intrinsics.j(options, "options");
            this.countries = options.getCountries();
            this.languages = options.getLanguages();
            this.limit = options.getLimit();
            this.reverseMode = options.getReverseMode();
            this.types = options.getTypes();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ReverseGeoOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ReverseGeoOptions createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.j(parcel, "parcel");
            Point point = (Point) parcel.readSerializable();
            ArrayList arrayList3 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i7 = parcel.readInt();
                arrayList = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList.add(parcel.readParcelable(ReverseGeoOptions.class.getClassLoader()));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i9 = parcel.readInt();
                arrayList2 = new ArrayList(i9);
                for (int i10 = 0; i10 != i9; i10++) {
                    arrayList2.add(parcel.readParcelable(ReverseGeoOptions.class.getClassLoader()));
                }
            }
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            ReverseMode reverseModeValueOf = parcel.readInt() == 0 ? null : ReverseMode.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                int i11 = parcel.readInt();
                arrayList3 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList3.add(QueryType.valueOf(parcel.readString()));
                }
            }
            return new ReverseGeoOptions(point, arrayList, arrayList2, numValueOf, reverseModeValueOf, arrayList3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ReverseGeoOptions[] newArray(int i7) {
            return new ReverseGeoOptions[i7];
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReverseGeoOptions(@NotNull Point center) {
        this(center, null, null, null, null, null, 62, null);
        Intrinsics.j(center, "center");
    }

    public static /* synthetic */ ReverseGeoOptions copy$default(ReverseGeoOptions reverseGeoOptions, Point point, List list, List list2, Integer num, ReverseMode reverseMode, List list3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            point = reverseGeoOptions.center;
        }
        if ((i7 & 2) != 0) {
            list = reverseGeoOptions.countries;
        }
        List list4 = list;
        if ((i7 & 4) != 0) {
            list2 = reverseGeoOptions.languages;
        }
        List list5 = list2;
        if ((i7 & 8) != 0) {
            num = reverseGeoOptions.limit;
        }
        Integer num2 = num;
        if ((i7 & 16) != 0) {
            reverseMode = reverseGeoOptions.reverseMode;
        }
        ReverseMode reverseMode2 = reverseMode;
        if ((i7 & 32) != 0) {
            list3 = reverseGeoOptions.types;
        }
        return reverseGeoOptions.copy(point, list4, list5, num2, reverseMode2, list3);
    }

    public final /* synthetic */ ReverseGeoOptions copy(Point center, List countries, List languages, Integer limit, ReverseMode reverseMode, List types) {
        Intrinsics.j(center, "center");
        return new ReverseGeoOptions(center, countries, languages, limit, reverseMode, types);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ReverseGeoOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.ReverseGeoOptions");
        }
        ReverseGeoOptions reverseGeoOptions = (ReverseGeoOptions) other;
        return Intrinsics.e(this.center, reverseGeoOptions.center) && Intrinsics.e(this.countries, reverseGeoOptions.countries) && Intrinsics.e(this.languages, reverseGeoOptions.languages) && Intrinsics.e(this.limit, reverseGeoOptions.limit) && this.reverseMode == reverseGeoOptions.reverseMode && Intrinsics.e(this.types, reverseGeoOptions.types);
    }

    @NotNull
    public final Point getCenter() {
        return this.center;
    }

    @Nullable
    public final List<Country> getCountries() {
        return this.countries;
    }

    @Nullable
    public final List<Language> getLanguages() {
        return this.languages;
    }

    @Nullable
    public final Integer getLimit() {
        return this.limit;
    }

    @Nullable
    public final ReverseMode getReverseMode() {
        return this.reverseMode;
    }

    @Nullable
    public final List<QueryType> getTypes() {
        return this.types;
    }

    public int hashCode() {
        int iHashCode = this.center.hashCode() * 31;
        List<Country> list = this.countries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Language> list2 = this.languages;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.limit;
        int iIntValue = (iHashCode3 + (num == null ? 0 : num.intValue())) * 31;
        ReverseMode reverseMode = this.reverseMode;
        int iHashCode4 = (iIntValue + (reverseMode == null ? 0 : reverseMode.hashCode())) * 31;
        List<QueryType> list3 = this.types;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder(this);
    }

    @NotNull
    public String toString() {
        return "ReverseGeoOptions(center=" + this.center + ", countries=" + this.countries + ", languages=" + this.languages + ", limit=" + this.limit + ", reverseMode=" + this.reverseMode + ", types=" + this.types + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeSerializable(this.center);
        List<Country> list = this.countries;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<Country> it = list.iterator();
            while (it.hasNext()) {
                parcel.writeParcelable(it.next(), flags);
            }
        }
        List<Language> list2 = this.languages;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            Iterator<Language> it2 = list2.iterator();
            while (it2.hasNext()) {
                parcel.writeParcelable(it2.next(), flags);
            }
        }
        Integer num = this.limit;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        ReverseMode reverseMode = this.reverseMode;
        if (reverseMode == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(reverseMode.name());
        }
        List<QueryType> list3 = this.types;
        if (list3 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list3.size());
        Iterator<QueryType> it3 = list3.iterator();
        while (it3.hasNext()) {
            parcel.writeString(it3.next().name());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReverseGeoOptions(@NotNull Point center, @Nullable List<Country> list) {
        this(center, list, null, null, null, null, 60, null);
        Intrinsics.j(center, "center");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReverseGeoOptions(@NotNull Point center, @Nullable List<Country> list, @Nullable List<Language> list2) {
        this(center, list, list2, null, null, null, 56, null);
        Intrinsics.j(center, "center");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReverseGeoOptions(@NotNull Point center, @Nullable List<Country> list, @Nullable List<Language> list2, @Nullable Integer num) {
        this(center, list, list2, num, null, null, 48, null);
        Intrinsics.j(center, "center");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReverseGeoOptions(@NotNull Point center, @Nullable List<Country> list, @Nullable List<Language> list2, @Nullable Integer num, @Nullable ReverseMode reverseMode) {
        this(center, list, list2, num, reverseMode, null, 32, null);
        Intrinsics.j(center, "center");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ReverseGeoOptions(@NotNull Point center, @Nullable List<Country> list, @Nullable List<Language> list2, @Nullable Integer num, @Nullable ReverseMode reverseMode, @Nullable List<? extends QueryType> list3) {
        Intrinsics.j(center, "center");
        this.center = center;
        this.countries = list;
        this.languages = list2;
        this.limit = num;
        this.reverseMode = reverseMode;
        this.types = list3;
        if (num == null || num.intValue() > 0) {
            return;
        }
        throw new IllegalStateException(("Provided limit should be greater than 0 (was found: " + getLimit() + ").").toString());
    }

    public /* synthetic */ ReverseGeoOptions(Point point, List list, List list2, Integer num, ReverseMode reverseMode, List list3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(point, (i7 & 2) != 0 ? null : list, (i7 & 4) != 0 ? kotlin.collections.e.e(IsoLanguageKt.defaultLocaleLanguage()) : list2, (i7 & 8) != 0 ? null : num, (i7 & 16) != 0 ? null : reverseMode, (i7 & 32) == 0 ? list3 : null);
    }
}
