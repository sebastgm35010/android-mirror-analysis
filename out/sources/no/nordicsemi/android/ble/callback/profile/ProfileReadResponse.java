package no.nordicsemi.android.ble.callback.profile;

import android.os.Parcel;
import android.os.Parcelable;
import no.nordicsemi.android.ble.response.ReadResponse;
import u5.b;

/* JADX INFO: loaded from: classes8.dex */
public class ProfileReadResponse extends ReadResponse implements b, Parcelable {
    public static final Parcelable.Creator<ProfileReadResponse> CREATOR = new a();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f58731g0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ProfileReadResponse createFromParcel(Parcel parcel) {
            return new ProfileReadResponse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ProfileReadResponse[] newArray(int i7) {
            return new ProfileReadResponse[i7];
        }
    }

    protected ProfileReadResponse(Parcel parcel) {
        super(parcel);
        this.f58731g0 = true;
        this.f58731g0 = parcel.readByte() != 0;
    }

    @Override // no.nordicsemi.android.ble.response.ReadResponse, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeByte(this.f58731g0 ? (byte) 1 : (byte) 0);
    }
}
