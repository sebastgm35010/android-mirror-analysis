package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        String strCreateString = null;
        int i7 = 0;
        short s6 = 0;
        int i8 = 0;
        double d7 = 0.0d;
        double d8 = 0.0d;
        float f7 = 0.0f;
        long j7 = 0;
        int i9 = -1;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(header)) {
                case 1:
                    strCreateString = SafeParcelReader.createString(parcel, header);
                    break;
                case 2:
                    j7 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 3:
                    s6 = SafeParcelReader.readShort(parcel, header);
                    break;
                case 4:
                    d7 = SafeParcelReader.readDouble(parcel, header);
                    break;
                case 5:
                    d8 = SafeParcelReader.readDouble(parcel, header);
                    break;
                case 6:
                    f7 = SafeParcelReader.readFloat(parcel, header);
                    break;
                case 7:
                    i7 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 8:
                    i8 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 9:
                    i9 = SafeParcelReader.readInt(parcel, header);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new zzdh(strCreateString, i7, s6, d7, d8, f7, j7, i8, i9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zzdh[i7];
    }
}
