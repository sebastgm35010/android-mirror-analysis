package net.easyconn.carman.ChinesePinYinUtils;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.navigation.internal.zi.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class PinyinUnit implements Cloneable, Parcelable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f53632b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f53633f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private List f53634g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static Pattern f53628h0 = Pattern.compile("(\\d+)");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static String[] f53629i0 = {"零", "一", "二", "三", "四", "五", "六", "七", "八", "九"};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static String[] f53630j0 = {"", "十", "百", "千"};

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static String[] f53631k0 = {"", "万", "亿"};
    public static final Parcelable.Creator<PinyinUnit> CREATOR = new a();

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

    protected PinyinUnit(Parcel parcel) {
        this.f53632b = parcel.readByte() != 0;
        this.f53633f0 = parcel.readInt();
    }

    public Object clone() {
        PinyinUnit pinyinUnit = (PinyinUnit) super.clone();
        pinyinUnit.f53634g0 = new ArrayList();
        Iterator it = this.f53634g0.iterator();
        if (!it.hasNext()) {
            return pinyinUnit;
        }
        q.a(it.next());
        throw null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeByte(this.f53632b ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f53633f0);
    }
}
