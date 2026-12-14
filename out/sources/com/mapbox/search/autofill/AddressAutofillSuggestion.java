package com.mapbox.search.autofill;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.result.BaseSearchSuggestion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Parcelize
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B3\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\u0019\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016HÖ\u0001R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/mapbox/search/autofill/AddressAutofillSuggestion;", "Landroid/os/Parcelable;", "name", "", "formattedAddress", "coordinate", "Lcom/mapbox/geojson/Point;", "address", "Lcom/mapbox/search/autofill/AddressComponents;", "underlying", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "(Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/autofill/AddressComponents;Lcom/mapbox/search/base/result/BaseSearchSuggestion;)V", "getAddress$autofill_ndk27_release", "()Lcom/mapbox/search/autofill/AddressComponents;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "getFormattedAddress", "()Ljava/lang/String;", "getName", "getUnderlying$autofill_ndk27_release", "()Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "autofill-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AddressAutofillSuggestion implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AddressAutofillSuggestion> CREATOR = new Creator();
    private final /* synthetic */ AddressComponents address;

    @Nullable
    private final Point coordinate;

    @NotNull
    private final String formattedAddress;

    @NotNull
    private final String name;
    private final /* synthetic */ BaseSearchSuggestion underlying;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AddressAutofillSuggestion> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AddressAutofillSuggestion createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new AddressAutofillSuggestion(parcel.readString(), parcel.readString(), (Point) parcel.readSerializable(), AddressComponents.CREATOR.createFromParcel(parcel), (BaseSearchSuggestion) parcel.readParcelable(AddressAutofillSuggestion.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AddressAutofillSuggestion[] newArray(int i7) {
            return new AddressAutofillSuggestion[i7];
        }
    }

    public AddressAutofillSuggestion(@NotNull String name, @NotNull String formattedAddress, @Nullable Point point, @NotNull AddressComponents address, @Nullable BaseSearchSuggestion baseSearchSuggestion) {
        Intrinsics.j(name, "name");
        Intrinsics.j(formattedAddress, "formattedAddress");
        Intrinsics.j(address, "address");
        this.name = name;
        this.formattedAddress = formattedAddress;
        this.coordinate = point;
        this.address = address;
        this.underlying = baseSearchSuggestion;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(AddressAutofillSuggestion.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.autofill.AddressAutofillSuggestion");
        }
        AddressAutofillSuggestion addressAutofillSuggestion = (AddressAutofillSuggestion) other;
        return Intrinsics.e(this.name, addressAutofillSuggestion.name) && Intrinsics.e(this.formattedAddress, addressAutofillSuggestion.formattedAddress) && Intrinsics.e(this.coordinate, addressAutofillSuggestion.coordinate);
    }

    @NotNull
    /* JADX INFO: renamed from: getAddress$autofill_ndk27_release, reason: from getter */
    public final AddressComponents getAddress() {
        return this.address;
    }

    @Nullable
    public final Point getCoordinate() {
        return this.coordinate;
    }

    @NotNull
    public final String getFormattedAddress() {
        return this.formattedAddress;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: getUnderlying$autofill_ndk27_release, reason: from getter */
    public final BaseSearchSuggestion getUnderlying() {
        return this.underlying;
    }

    public int hashCode() {
        int iHashCode = ((this.name.hashCode() * 31) + this.formattedAddress.hashCode()) * 31;
        Point point = this.coordinate;
        return iHashCode + (point == null ? 0 : point.hashCode());
    }

    @NotNull
    public String toString() {
        return "AddressAutofillSuggestion(name='" + this.name + "', formattedAddress='" + this.formattedAddress + "', coordinate=" + this.coordinate + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.name);
        parcel.writeString(this.formattedAddress);
        parcel.writeSerializable(this.coordinate);
        this.address.writeToParcel(parcel, flags);
        parcel.writeParcelable(this.underlying, flags);
    }
}
