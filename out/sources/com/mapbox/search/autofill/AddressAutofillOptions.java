package com.mapbox.search.autofill;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.search.base.IsoLanguageKt;
import com.mapbox.search.common.Country;
import com.mapbox.search.common.Language;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Parcelize
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0019\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\rHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/mapbox/search/autofill/AddressAutofillOptions;", "Landroid/os/Parcelable;", "countries", "", "Lcom/mapbox/search/common/IsoCountryCode;", bc.N, "Lcom/mapbox/search/common/IsoLanguageCode;", "(Ljava/util/List;Lcom/mapbox/search/common/IsoLanguageCode;)V", "getCountries", "()Ljava/util/List;", "getLanguage", "()Lcom/mapbox/search/common/IsoLanguageCode;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "autofill-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AddressAutofillOptions implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AddressAutofillOptions> CREATOR = new Creator();

    @Nullable
    private final List<Country> countries;

    @Nullable
    private final Language language;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AddressAutofillOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AddressAutofillOptions createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.j(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i7 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList2.add(parcel.readParcelable(AddressAutofillOptions.class.getClassLoader()));
                }
                arrayList = arrayList2;
            }
            return new AddressAutofillOptions(arrayList, (Language) parcel.readParcelable(AddressAutofillOptions.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AddressAutofillOptions[] newArray(int i7) {
            return new AddressAutofillOptions[i7];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public AddressAutofillOptions() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(AddressAutofillOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.autofill.AddressAutofillOptions");
        }
        AddressAutofillOptions addressAutofillOptions = (AddressAutofillOptions) other;
        return Intrinsics.e(this.countries, addressAutofillOptions.countries) && Intrinsics.e(this.language, addressAutofillOptions.language);
    }

    @Nullable
    public final List<Country> getCountries() {
        return this.countries;
    }

    @Nullable
    public final Language getLanguage() {
        return this.language;
    }

    public int hashCode() {
        List<Country> list = this.countries;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Language language = this.language;
        return iHashCode + (language != null ? language.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AddressAutofillOptions(countries=" + this.countries + ", language=" + this.language + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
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
        parcel.writeParcelable(this.language, flags);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public AddressAutofillOptions(@Nullable List<Country> list) {
        this(list, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public AddressAutofillOptions(@Nullable List<Country> list, @Nullable Language language) {
        this.countries = list;
        this.language = language;
    }

    public /* synthetic */ AddressAutofillOptions(List list, Language language, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : list, (i7 & 2) != 0 ? IsoLanguageKt.defaultLocaleLanguage() : language);
    }
}
