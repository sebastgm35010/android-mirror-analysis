package net.easyconn.carman.phone.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class PinyinUnit implements Cloneable, Parcelable, Serializable {
    public static final Parcelable.Creator<PinyinUnit> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f56718b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f56719f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private List f56720g0;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PinyinUnit createFromParcel(Parcel parcel) {
            return new PinyinUnit(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PinyinUnit[] newArray(int i7) {
            return new PinyinUnit[i7];
        }
    }

    public PinyinUnit() {
        this.f56718b = false;
        this.f56719f0 = -1;
        this.f56720g0 = new ArrayList();
    }

    public Object clone() {
        PinyinUnit pinyinUnit = (PinyinUnit) super.clone();
        pinyinUnit.f56720g0 = new ArrayList();
        Iterator it = this.f56720g0.iterator();
        while (it.hasNext()) {
            pinyinUnit.f56720g0.add((PinyinBaseUnit) ((PinyinBaseUnit) it.next()).clone());
        }
        return pinyinUnit;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List f() {
        return this.f56720g0;
    }

    public boolean g() {
        return this.f56718b;
    }

    public void h(boolean z6) {
        this.f56718b = z6;
    }

    public void i(int i7) {
        this.f56719f0 = i7;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeByte(this.f56718b ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f56719f0);
        parcel.writeTypedList(this.f56720g0);
    }

    protected PinyinUnit(Parcel parcel) {
        this.f56718b = parcel.readByte() != 0;
        this.f56719f0 = parcel.readInt();
        this.f56720g0 = parcel.createTypedArrayList(PinyinBaseUnit.CREATOR);
    }
}
