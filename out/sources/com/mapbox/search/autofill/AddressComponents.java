package com.mapbox.search.autofill;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.search.base.core.ExtensionsKt;
import com.mapbox.search.base.result.BaseSearchAddress;
import com.mapbox.search.internal.bindgen.ResultMetadata;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Parcelize
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0002\u0010\u0007J\t\u0010 \u001a\u00020!HÖ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\r\u0010&\u001a\u00020\tH\u0000¢\u0006\u0002\b'J\b\u0010(\u001a\u00020!H\u0016J\b\u0010)\u001a\u00020\tH\u0016J\u0019\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020!HÖ\u0001R\u0016\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000bR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000bR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000bR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000b¨\u00060"}, d2 = {"Lcom/mapbox/search/autofill/AddressComponents;", "Landroid/os/Parcelable;", "coreSdkAddress", "Lcom/mapbox/search/base/result/BaseSearchAddress;", "coreMetadata", "Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "Lcom/mapbox/search/base/core/CoreResultMetadata;", "(Lcom/mapbox/search/base/result/BaseSearchAddress;Lcom/mapbox/search/internal/bindgen/ResultMetadata;)V", "country", "", "getCountry", "()Ljava/lang/String;", "countryIso1", "getCountryIso1", "countryIso2", "getCountryIso2", "district", "getDistrict", "houseNumber", "getHouseNumber", "locality", "getLocality", "neighborhood", "getNeighborhood", "place", "getPlace", "postcode", "getPostcode", "region", "getRegion", V6FeatureType.STREET, "getStreet", "describeContents", "", "equals", "", "other", "", "formattedAddress", "formattedAddress$autofill_ndk27_release", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "autofill-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AddressComponents implements Parcelable {

    @Nullable
    private final ResultMetadata coreMetadata;

    @NotNull
    private final BaseSearchAddress coreSdkAddress;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<AddressComponents> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u000e\u0010\n\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fR\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/mapbox/search/autofill/AddressComponents$Companion;", "", "()V", "isEmpty", "", "Lcom/mapbox/search/base/result/BaseSearchAddress;", "(Lcom/mapbox/search/base/result/BaseSearchAddress;)Z", "fromCoreSdkAddress", "Lcom/mapbox/search/autofill/AddressComponents;", "address", TtmlNode.TAG_METADATA, "Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "Lcom/mapbox/search/base/core/CoreResultMetadata;", "autofill-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isEmpty(BaseSearchAddress baseSearchAddress) {
            List<String> listN = kotlin.collections.f.n(baseSearchAddress.getHouseNumber(), baseSearchAddress.getStreet(), baseSearchAddress.getNeighborhood(), baseSearchAddress.getLocality(), baseSearchAddress.getPostcode(), baseSearchAddress.getPlace(), baseSearchAddress.getDistrict(), baseSearchAddress.getRegion(), baseSearchAddress.getCountry());
            if ((listN instanceof Collection) && listN.isEmpty()) {
                return true;
            }
            for (String str : listN) {
                if (str != null && str.length() != 0) {
                    return false;
                }
            }
            return true;
        }

        public final /* synthetic */ AddressComponents fromCoreSdkAddress(BaseSearchAddress address, ResultMetadata metadata) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (address == null || isEmpty(address)) {
                return null;
            }
            return new AddressComponents(address, metadata, defaultConstructorMarker);
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AddressComponents> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AddressComponents createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new AddressComponents((BaseSearchAddress) parcel.readParcelable(AddressComponents.class.getClassLoader()), (ResultMetadata) parcel.readSerializable(), null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AddressComponents[] newArray(int i7) {
            return new AddressComponents[i7];
        }
    }

    public /* synthetic */ AddressComponents(BaseSearchAddress baseSearchAddress, ResultMetadata resultMetadata, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseSearchAddress, resultMetadata);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(AddressComponents.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.autofill.AddressComponents");
        }
        AddressComponents addressComponents = (AddressComponents) other;
        return Intrinsics.e(this.coreSdkAddress, addressComponents.coreSdkAddress) && Intrinsics.e(this.coreMetadata, addressComponents.coreMetadata);
    }

    public final /* synthetic */ String formattedAddress$autofill_ndk27_release() {
        List listN = kotlin.collections.f.n(getHouseNumber(), getStreet(), getNeighborhood(), getLocality(), getPostcode(), getPlace(), getDistrict(), getRegion(), getCountry());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            String str = (String) obj;
            if (!(str == null || str.length() == 0)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.p0(arrayList, null, null, null, 0, null, null, 63, null);
    }

    @Nullable
    public final String getCountry() {
        return this.coreSdkAddress.getCountry();
    }

    @Nullable
    public final String getCountryIso1() {
        ResultMetadata resultMetadata = this.coreMetadata;
        if (resultMetadata == null) {
            return null;
        }
        return ExtensionsKt.getCountryIso1(resultMetadata);
    }

    @Nullable
    public final String getCountryIso2() {
        ResultMetadata resultMetadata = this.coreMetadata;
        if (resultMetadata == null) {
            return null;
        }
        return ExtensionsKt.getCountryIso2(resultMetadata);
    }

    @Nullable
    public final String getDistrict() {
        return this.coreSdkAddress.getDistrict();
    }

    @Nullable
    public final String getHouseNumber() {
        return this.coreSdkAddress.getHouseNumber();
    }

    @Nullable
    public final String getLocality() {
        return this.coreSdkAddress.getLocality();
    }

    @Nullable
    public final String getNeighborhood() {
        return this.coreSdkAddress.getNeighborhood();
    }

    @Nullable
    public final String getPlace() {
        return this.coreSdkAddress.getPlace();
    }

    @Nullable
    public final String getPostcode() {
        return this.coreSdkAddress.getPostcode();
    }

    @Nullable
    public final String getRegion() {
        return this.coreSdkAddress.getRegion();
    }

    @Nullable
    public final String getStreet() {
        return this.coreSdkAddress.getStreet();
    }

    public int hashCode() {
        int iHashCode = this.coreSdkAddress.hashCode() * 31;
        ResultMetadata resultMetadata = this.coreMetadata;
        return iHashCode + (resultMetadata == null ? 0 : resultMetadata.hashCode());
    }

    @NotNull
    public String toString() {
        return "AddressComponents(houseNumber=" + ((Object) getHouseNumber()) + ", street=" + ((Object) getStreet()) + ", neighborhood=" + ((Object) getNeighborhood()) + ", locality=" + ((Object) getLocality()) + ", postcode=" + ((Object) getPostcode()) + ", place=" + ((Object) getPlace()) + ", district=" + ((Object) getDistrict()) + ", region=" + ((Object) getRegion()) + ", country=" + ((Object) getCountry()) + ", countryIso1=" + ((Object) getCountryIso1()) + ", countryIso2=" + ((Object) getCountryIso2()) + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeParcelable(this.coreSdkAddress, flags);
        parcel.writeSerializable(this.coreMetadata);
    }

    private AddressComponents(BaseSearchAddress baseSearchAddress, ResultMetadata resultMetadata) {
        this.coreSdkAddress = baseSearchAddress;
        this.coreMetadata = resultMetadata;
        if (!(!INSTANCE.isEmpty(baseSearchAddress))) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }
}
