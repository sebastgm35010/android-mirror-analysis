package com.mapbox.search.autocomplete;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.search.base.result.BaseSearchResultType;
import com.mapbox.search.internal.bindgen.QueryType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 \t2\u00020\u0001:\u0003\b\t\nB\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005R\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteType;", "Landroid/os/Parcelable;", "coreType", "Lcom/mapbox/search/internal/bindgen/QueryType;", "Lcom/mapbox/search/base/core/CoreQueryType;", "(Lcom/mapbox/search/internal/bindgen/QueryType;)V", "getCoreType$place_autocomplete_ndk27_release", "()Lcom/mapbox/search/internal/bindgen/QueryType;", "AdministrativeUnit", "Companion", "Poi", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class PlaceAutocompleteType implements Parcelable {
    private final /* synthetic */ QueryType coreType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<List<PlaceAutocompleteType>> ALL_DECLARED_TYPES$delegate = LazyKt__LazyJVMKt.b(new Function0<List<? extends PlaceAutocompleteType>>() { // from class: com.mapbox.search.autocomplete.PlaceAutocompleteType$Companion$ALL_DECLARED_TYPES$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final List<PlaceAutocompleteType> invoke() {
            return kotlin.collections.f.n(PlaceAutocompleteType.Poi.INSTANCE, PlaceAutocompleteType.AdministrativeUnit.Country.INSTANCE, PlaceAutocompleteType.AdministrativeUnit.Region.INSTANCE, PlaceAutocompleteType.AdministrativeUnit.Postcode.INSTANCE, PlaceAutocompleteType.AdministrativeUnit.District.INSTANCE, PlaceAutocompleteType.AdministrativeUnit.Place.INSTANCE, PlaceAutocompleteType.AdministrativeUnit.Locality.INSTANCE, PlaceAutocompleteType.AdministrativeUnit.Neighborhood.INSTANCE, PlaceAutocompleteType.AdministrativeUnit.Street.INSTANCE, PlaceAutocompleteType.AdministrativeUnit.Address.INSTANCE);
        }
    });

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001:\t\u0006\u0007\b\t\n\u000b\f\r\u000eB\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u000f"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType;", "type", "Lcom/mapbox/search/internal/bindgen/QueryType;", "Lcom/mapbox/search/base/core/CoreQueryType;", "(Lcom/mapbox/search/internal/bindgen/QueryType;)V", "Address", "Country", "District", "Locality", "Neighborhood", "Place", "Postcode", "Region", "Street", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class AdministrativeUnit extends PlaceAutocompleteType {

        @Parcelize
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit$Address;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Address extends AdministrativeUnit {

            @NotNull
            public static final Address INSTANCE = new Address();

            @NotNull
            public static final Parcelable.Creator<Address> CREATOR = new Creator();

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Address> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Address createFromParcel(@NotNull Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    parcel.readInt();
                    return Address.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Address[] newArray(int i7) {
                    return new Address[i7];
                }
            }

            private Address() {
                super(QueryType.ADDRESS);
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
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit$Country;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Country extends AdministrativeUnit {

            @NotNull
            public static final Country INSTANCE = new Country();

            @NotNull
            public static final Parcelable.Creator<Country> CREATOR = new Creator();

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Country> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Country createFromParcel(@NotNull Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    parcel.readInt();
                    return Country.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Country[] newArray(int i7) {
                    return new Country[i7];
                }
            }

            private Country() {
                super(QueryType.COUNTRY);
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
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit$District;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class District extends AdministrativeUnit {

            @NotNull
            public static final District INSTANCE = new District();

            @NotNull
            public static final Parcelable.Creator<District> CREATOR = new Creator();

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<District> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final District createFromParcel(@NotNull Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    parcel.readInt();
                    return District.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final District[] newArray(int i7) {
                    return new District[i7];
                }
            }

            private District() {
                super(QueryType.DISTRICT);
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
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit$Locality;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Locality extends AdministrativeUnit {

            @NotNull
            public static final Locality INSTANCE = new Locality();

            @NotNull
            public static final Parcelable.Creator<Locality> CREATOR = new Creator();

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Locality> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Locality createFromParcel(@NotNull Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    parcel.readInt();
                    return Locality.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Locality[] newArray(int i7) {
                    return new Locality[i7];
                }
            }

            private Locality() {
                super(QueryType.LOCALITY);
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
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit$Neighborhood;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Neighborhood extends AdministrativeUnit {

            @NotNull
            public static final Neighborhood INSTANCE = new Neighborhood();

            @NotNull
            public static final Parcelable.Creator<Neighborhood> CREATOR = new Creator();

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Neighborhood> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Neighborhood createFromParcel(@NotNull Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    parcel.readInt();
                    return Neighborhood.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Neighborhood[] newArray(int i7) {
                    return new Neighborhood[i7];
                }
            }

            private Neighborhood() {
                super(QueryType.NEIGHBORHOOD);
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
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit$Place;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Place extends AdministrativeUnit {

            @NotNull
            public static final Place INSTANCE = new Place();

            @NotNull
            public static final Parcelable.Creator<Place> CREATOR = new Creator();

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Place> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Place createFromParcel(@NotNull Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    parcel.readInt();
                    return Place.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Place[] newArray(int i7) {
                    return new Place[i7];
                }
            }

            private Place() {
                super(QueryType.PLACE);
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
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit$Postcode;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Postcode extends AdministrativeUnit {

            @NotNull
            public static final Postcode INSTANCE = new Postcode();

            @NotNull
            public static final Parcelable.Creator<Postcode> CREATOR = new Creator();

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Postcode> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Postcode createFromParcel(@NotNull Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    parcel.readInt();
                    return Postcode.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Postcode[] newArray(int i7) {
                    return new Postcode[i7];
                }
            }

            private Postcode() {
                super(QueryType.POSTCODE);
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
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit$Region;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Region extends AdministrativeUnit {

            @NotNull
            public static final Region INSTANCE = new Region();

            @NotNull
            public static final Parcelable.Creator<Region> CREATOR = new Creator();

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Region> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Region createFromParcel(@NotNull Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    parcel.readInt();
                    return Region.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Region[] newArray(int i7) {
                    return new Region[i7];
                }
            }

            private Region() {
                super(QueryType.REGION);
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
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit$Street;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$AdministrativeUnit;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Street extends AdministrativeUnit {

            @NotNull
            public static final Street INSTANCE = new Street();

            @NotNull
            public static final Parcelable.Creator<Street> CREATOR = new Creator();

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Street> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Street createFromParcel(@NotNull Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    parcel.readInt();
                    return Street.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                @NotNull
                public final Street[] newArray(int i7) {
                    return new Street[i7];
                }
            }

            private Street() {
                super(QueryType.STREET);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdministrativeUnit(@NotNull QueryType type) {
            super(type);
            Intrinsics.j(type, "type");
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fR!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$Companion;", "", "()V", "ALL_DECLARED_TYPES", "", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType;", "getALL_DECLARED_TYPES$place_autocomplete_ndk27_release", "()Ljava/util/List;", "ALL_DECLARED_TYPES$delegate", "Lkotlin/Lazy;", "createFromBaseType", "baseType", "Lcom/mapbox/search/base/result/BaseSearchResultType;", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[BaseSearchResultType.values().length];
                iArr[BaseSearchResultType.POI.ordinal()] = 1;
                iArr[BaseSearchResultType.COUNTRY.ordinal()] = 2;
                iArr[BaseSearchResultType.REGION.ordinal()] = 3;
                iArr[BaseSearchResultType.POSTCODE.ordinal()] = 4;
                iArr[BaseSearchResultType.PLACE.ordinal()] = 5;
                iArr[BaseSearchResultType.DISTRICT.ordinal()] = 6;
                iArr[BaseSearchResultType.LOCALITY.ordinal()] = 7;
                iArr[BaseSearchResultType.NEIGHBORHOOD.ordinal()] = 8;
                iArr[BaseSearchResultType.STREET.ordinal()] = 9;
                iArr[BaseSearchResultType.ADDRESS.ordinal()] = 10;
                iArr[BaseSearchResultType.BLOCK.ordinal()] = 11;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final /* synthetic */ PlaceAutocompleteType createFromBaseType(BaseSearchResultType baseType) {
            Intrinsics.j(baseType, "baseType");
            switch (WhenMappings.$EnumSwitchMapping$0[baseType.ordinal()]) {
                case 1:
                    return Poi.INSTANCE;
                case 2:
                    return AdministrativeUnit.Country.INSTANCE;
                case 3:
                    return AdministrativeUnit.Region.INSTANCE;
                case 4:
                    return AdministrativeUnit.Postcode.INSTANCE;
                case 5:
                    return AdministrativeUnit.Place.INSTANCE;
                case 6:
                    return AdministrativeUnit.District.INSTANCE;
                case 7:
                    return AdministrativeUnit.Locality.INSTANCE;
                case 8:
                    return AdministrativeUnit.Neighborhood.INSTANCE;
                case 9:
                    return AdministrativeUnit.Street.INSTANCE;
                case 10:
                case 11:
                    return AdministrativeUnit.Address.INSTANCE;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @NotNull
        public final List<PlaceAutocompleteType> getALL_DECLARED_TYPES$place_autocomplete_ndk27_release() {
            return (List) PlaceAutocompleteType.ALL_DECLARED_TYPES$delegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
        }

        private Companion() {
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteType$Poi;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Poi extends PlaceAutocompleteType {

        @NotNull
        public static final Poi INSTANCE = new Poi();

        @NotNull
        public static final Parcelable.Creator<Poi> CREATOR = new Creator();

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Poi> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Poi createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                parcel.readInt();
                return Poi.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Poi[] newArray(int i7) {
                return new Poi[i7];
            }
        }

        private Poi() {
            super(QueryType.POI);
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

    public PlaceAutocompleteType(@NotNull QueryType coreType) {
        Intrinsics.j(coreType, "coreType");
        this.coreType = coreType;
    }

    @NotNull
    /* JADX INFO: renamed from: getCoreType$place_autocomplete_ndk27_release, reason: from getter */
    public final QueryType getCoreType() {
        return this.coreType;
    }
}
