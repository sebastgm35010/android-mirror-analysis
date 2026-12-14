package com.mapbox.search.autocomplete;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.result.BaseSearchSuggestion;
import com.mapbox.search.base.utils.extension.DoubleKt;
import com.mapbox.search.common.RoutablePoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Parcelize
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u00012Bq\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\t\u0010%\u001a\u00020&HÖ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0096\u0002J\b\u0010+\u001a\u00020&H\u0016J\b\u0010,\u001a\u00020\u0003H\u0016J\u0019\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020&HÖ\u0001R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010\u0011\u001a\u00020\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00063"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion;", "Landroid/os/Parcelable;", "name", "", "formattedAddress", "coordinate", "Lcom/mapbox/geojson/Point;", "routablePoints", "", "Lcom/mapbox/search/common/RoutablePoint;", "makiIcon", "distanceMeters", "", "etaMinutes", "type", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType;", "categories", "underlying", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion$Underlying;", "(Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/geojson/Point;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lcom/mapbox/search/autocomplete/PlaceAutocompleteType;Ljava/util/List;Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion$Underlying;)V", "getCategories", "()Ljava/util/List;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "getDistanceMeters", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getEtaMinutes", "getFormattedAddress", "()Ljava/lang/String;", "getMakiIcon", "getName", "getRoutablePoints", "getType", "()Lcom/mapbox/search/autocomplete/PlaceAutocompleteType;", "getUnderlying$place_autocomplete_ndk27_release", "()Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion$Underlying;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Underlying", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PlaceAutocompleteSuggestion implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PlaceAutocompleteSuggestion> CREATOR = new Creator();

    @Nullable
    private final List<String> categories;

    @Nullable
    private final Point coordinate;

    @Nullable
    private final Double distanceMeters;

    @Nullable
    private final Double etaMinutes;

    @Nullable
    private final String formattedAddress;

    @Nullable
    private final String makiIcon;

    @NotNull
    private final String name;

    @Nullable
    private final List<RoutablePoint> routablePoints;

    @NotNull
    private final PlaceAutocompleteType type;
    private final /* synthetic */ Underlying underlying;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PlaceAutocompleteSuggestion> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PlaceAutocompleteSuggestion createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.j(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Point point = (Point) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i7 = parcel.readInt();
                arrayList = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList.add(parcel.readParcelable(PlaceAutocompleteSuggestion.class.getClassLoader()));
                }
            }
            return new PlaceAutocompleteSuggestion(string, string2, point, arrayList, parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null, (PlaceAutocompleteType) parcel.readParcelable(PlaceAutocompleteSuggestion.class.getClassLoader()), parcel.createStringArrayList(), (Underlying) parcel.readParcelable(PlaceAutocompleteSuggestion.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PlaceAutocompleteSuggestion[] newArray(int i7) {
            return new PlaceAutocompleteSuggestion[i7];
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion$Underlying;", "Landroid/os/Parcelable;", "()V", "Result", "Suggestion", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion$Underlying$Suggestion;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion$Underlying$Result;", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class Underlying implements Parcelable {

        @Parcelize
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0019\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0017"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion$Underlying$Result;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion$Underlying;", "result", "Lcom/mapbox/search/base/result/BaseSearchResult;", "(Lcom/mapbox/search/base/result/BaseSearchResult;)V", "getResult", "()Lcom/mapbox/search/base/result/BaseSearchResult;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Result extends Underlying {

            @NotNull
            public static final Parcelable.Creator<Result> CREATOR = new Creator();

            @NotNull
            private final BaseSearchResult result;

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Result> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Result createFromParcel(@NotNull Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    return new Result((BaseSearchResult) parcel.readParcelable(Result.class.getClassLoader()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Result[] newArray(int i7) {
                    return new Result[i7];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Result(@NotNull BaseSearchResult result) {
                super(null);
                Intrinsics.j(result, "result");
                this.result = result;
            }

            public static /* synthetic */ Result copy$default(Result result, BaseSearchResult baseSearchResult, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    baseSearchResult = result.result;
                }
                return result.copy(baseSearchResult);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final BaseSearchResult getResult() {
                return this.result;
            }

            @NotNull
            public final Result copy(@NotNull BaseSearchResult result) {
                Intrinsics.j(result, "result");
                return new Result(result);
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Result) && Intrinsics.e(this.result, ((Result) other).result);
            }

            @NotNull
            public final BaseSearchResult getResult() {
                return this.result;
            }

            public int hashCode() {
                return this.result.hashCode();
            }

            @NotNull
            public String toString() {
                return "Result(result=" + this.result + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(@NotNull Parcel parcel, int flags) {
                Intrinsics.j(parcel, "out");
                parcel.writeParcelable(this.result, flags);
            }
        }

        @Parcelize
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0019\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0017"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion$Underlying$Suggestion;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion$Underlying;", "suggestion", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "(Lcom/mapbox/search/base/result/BaseSearchSuggestion;)V", "getSuggestion", "()Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Suggestion extends Underlying {

            @NotNull
            public static final Parcelable.Creator<Suggestion> CREATOR = new Creator();

            @NotNull
            private final BaseSearchSuggestion suggestion;

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Suggestion> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Suggestion createFromParcel(@NotNull Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    return new Suggestion((BaseSearchSuggestion) parcel.readParcelable(Suggestion.class.getClassLoader()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Suggestion[] newArray(int i7) {
                    return new Suggestion[i7];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Suggestion(@NotNull BaseSearchSuggestion suggestion) {
                super(null);
                Intrinsics.j(suggestion, "suggestion");
                this.suggestion = suggestion;
            }

            public static /* synthetic */ Suggestion copy$default(Suggestion suggestion, BaseSearchSuggestion baseSearchSuggestion, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    baseSearchSuggestion = suggestion.suggestion;
                }
                return suggestion.copy(baseSearchSuggestion);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final BaseSearchSuggestion getSuggestion() {
                return this.suggestion;
            }

            @NotNull
            public final Suggestion copy(@NotNull BaseSearchSuggestion suggestion) {
                Intrinsics.j(suggestion, "suggestion");
                return new Suggestion(suggestion);
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Suggestion) && Intrinsics.e(this.suggestion, ((Suggestion) other).suggestion);
            }

            @NotNull
            public final BaseSearchSuggestion getSuggestion() {
                return this.suggestion;
            }

            public int hashCode() {
                return this.suggestion.hashCode();
            }

            @NotNull
            public String toString() {
                return "Suggestion(suggestion=" + this.suggestion + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(@NotNull Parcel parcel, int flags) {
                Intrinsics.j(parcel, "out");
                parcel.writeParcelable(this.suggestion, flags);
            }
        }

        public /* synthetic */ Underlying(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Underlying() {
        }
    }

    public PlaceAutocompleteSuggestion(@NotNull String name, @Nullable String str, @Nullable Point point, @Nullable List<RoutablePoint> list, @Nullable String str2, @Nullable Double d7, @Nullable Double d8, @NotNull PlaceAutocompleteType type, @Nullable List<String> list2, @NotNull Underlying underlying) {
        Intrinsics.j(name, "name");
        Intrinsics.j(type, "type");
        Intrinsics.j(underlying, "underlying");
        this.name = name;
        this.formattedAddress = str;
        this.coordinate = point;
        this.routablePoints = list;
        this.makiIcon = str2;
        this.distanceMeters = d7;
        this.etaMinutes = d8;
        this.type = type;
        this.categories = list2;
        this.underlying = underlying;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(PlaceAutocompleteSuggestion.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.autocomplete.PlaceAutocompleteSuggestion");
        }
        PlaceAutocompleteSuggestion placeAutocompleteSuggestion = (PlaceAutocompleteSuggestion) other;
        return Intrinsics.e(this.name, placeAutocompleteSuggestion.name) && Intrinsics.e(this.formattedAddress, placeAutocompleteSuggestion.formattedAddress) && Intrinsics.e(this.coordinate, placeAutocompleteSuggestion.coordinate) && Intrinsics.e(this.routablePoints, placeAutocompleteSuggestion.routablePoints) && Intrinsics.e(this.makiIcon, placeAutocompleteSuggestion.makiIcon) && DoubleKt.safeCompareTo(this.distanceMeters, placeAutocompleteSuggestion.distanceMeters) && DoubleKt.safeCompareTo(this.etaMinutes, placeAutocompleteSuggestion.etaMinutes) && Intrinsics.e(this.type, placeAutocompleteSuggestion.type) && Intrinsics.e(this.categories, placeAutocompleteSuggestion.categories);
    }

    @Nullable
    public final List<String> getCategories() {
        return this.categories;
    }

    @Nullable
    public final Point getCoordinate() {
        return this.coordinate;
    }

    @Nullable
    public final Double getDistanceMeters() {
        return this.distanceMeters;
    }

    @Nullable
    public final Double getEtaMinutes() {
        return this.etaMinutes;
    }

    @Nullable
    public final String getFormattedAddress() {
        return this.formattedAddress;
    }

    @Nullable
    public final String getMakiIcon() {
        return this.makiIcon;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<RoutablePoint> getRoutablePoints() {
        return this.routablePoints;
    }

    @NotNull
    public final PlaceAutocompleteType getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: getUnderlying$place_autocomplete_ndk27_release, reason: from getter */
    public final Underlying getUnderlying() {
        return this.underlying;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.formattedAddress;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Point point = this.coordinate;
        int iHashCode3 = (iHashCode2 + (point == null ? 0 : point.hashCode())) * 31;
        List<RoutablePoint> list = this.routablePoints;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.makiIcon;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d7 = this.distanceMeters;
        int iHashCode6 = (iHashCode5 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.etaMinutes;
        int iHashCode7 = (((iHashCode6 + (d8 == null ? 0 : d8.hashCode())) * 31) + this.type.hashCode()) * 31;
        List<String> list2 = this.categories;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlaceAutocompleteSuggestion(name='" + this.name + "', formattedAddress=" + ((Object) this.formattedAddress) + ", coordinate=" + this.coordinate + ", routablePoints=" + this.routablePoints + ", makiIcon=" + ((Object) this.makiIcon) + ", distanceMeters=" + this.distanceMeters + ", etaMinutes=" + this.etaMinutes + ", type=" + this.type + ", categories=" + this.categories + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.name);
        parcel.writeString(this.formattedAddress);
        parcel.writeSerializable(this.coordinate);
        List<RoutablePoint> list = this.routablePoints;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<RoutablePoint> it = list.iterator();
            while (it.hasNext()) {
                parcel.writeParcelable(it.next(), flags);
            }
        }
        parcel.writeString(this.makiIcon);
        Double d7 = this.distanceMeters;
        if (d7 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d7.doubleValue());
        }
        Double d8 = this.etaMinutes;
        if (d8 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d8.doubleValue());
        }
        parcel.writeParcelable(this.type, flags);
        parcel.writeStringList(this.categories);
        parcel.writeParcelable(this.underlying, flags);
    }
}
