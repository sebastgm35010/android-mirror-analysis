package com.mapbox.search.autofill;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Parcelize
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\u0019\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/mapbox/search/autofill/AddressAutofillResult;", "Landroid/os/Parcelable;", "id", "", "mapboxId", "suggestion", "Lcom/mapbox/search/autofill/AddressAutofillSuggestion;", "coordinate", "Lcom/mapbox/geojson/Point;", "address", "Lcom/mapbox/search/autofill/AddressComponents;", "(Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/search/autofill/AddressAutofillSuggestion;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/autofill/AddressComponents;)V", "getAddress", "()Lcom/mapbox/search/autofill/AddressComponents;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "getId", "()Ljava/lang/String;", "getMapboxId", "getSuggestion", "()Lcom/mapbox/search/autofill/AddressAutofillSuggestion;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "autofill-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AddressAutofillResult implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AddressAutofillResult> CREATOR = new Creator();

    @NotNull
    private final AddressComponents address;

    @NotNull
    private final Point coordinate;

    @NotNull
    private final String id;

    @Nullable
    private final String mapboxId;

    @NotNull
    private final AddressAutofillSuggestion suggestion;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AddressAutofillResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AddressAutofillResult createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new AddressAutofillResult(parcel.readString(), parcel.readString(), AddressAutofillSuggestion.CREATOR.createFromParcel(parcel), (Point) parcel.readSerializable(), AddressComponents.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AddressAutofillResult[] newArray(int i7) {
            return new AddressAutofillResult[i7];
        }
    }

    public AddressAutofillResult(@NotNull String id, @Nullable String str, @NotNull AddressAutofillSuggestion suggestion, @NotNull Point coordinate, @NotNull AddressComponents address) {
        Intrinsics.j(id, "id");
        Intrinsics.j(suggestion, "suggestion");
        Intrinsics.j(coordinate, "coordinate");
        Intrinsics.j(address, "address");
        this.id = id;
        this.mapboxId = str;
        this.suggestion = suggestion;
        this.coordinate = coordinate;
        this.address = address;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(AddressAutofillResult.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.autofill.AddressAutofillResult");
        }
        AddressAutofillResult addressAutofillResult = (AddressAutofillResult) other;
        return Intrinsics.e(this.id, addressAutofillResult.id) && Intrinsics.e(this.mapboxId, addressAutofillResult.mapboxId) && Intrinsics.e(this.suggestion, addressAutofillResult.suggestion) && Intrinsics.e(this.coordinate, addressAutofillResult.coordinate) && Intrinsics.e(this.address, addressAutofillResult.address);
    }

    @NotNull
    public final AddressComponents getAddress() {
        return this.address;
    }

    @NotNull
    public final Point getCoordinate() {
        return this.coordinate;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getMapboxId() {
        return this.mapboxId;
    }

    @NotNull
    public final AddressAutofillSuggestion getSuggestion() {
        return this.suggestion;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.mapboxId;
        return ((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.suggestion.hashCode()) * 31) + this.coordinate.hashCode()) * 31) + this.address.hashCode();
    }

    @NotNull
    public String toString() {
        return "AddressAutofillResult(id=" + this.id + ", mapboxId=" + ((Object) this.mapboxId) + ", suggestion=" + this.suggestion + ", coordinate=" + this.coordinate + ", address=" + this.address + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.id);
        parcel.writeString(this.mapboxId);
        this.suggestion.writeToParcel(parcel, flags);
        parcel.writeSerializable(this.coordinate);
        this.address.writeToParcel(parcel, flags);
    }
}
