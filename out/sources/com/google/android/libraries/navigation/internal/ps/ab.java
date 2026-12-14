package com.google.android.libraries.navigation.internal.ps;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.libraries.geo.mapcore.renderer.ed;
import com.google.android.libraries.navigation.internal.ace.cr;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ab implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f32329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final er f32330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ed f32331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient Bitmap f32333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ed f32334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f32328h = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ps.ab");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ed f32327a = new com.google.android.libraries.geo.mapcore.renderer.g(0, 0);

    public ab(Bitmap bitmap) {
        this.f32329b = null;
        this.f32332e = 1;
        this.f32330c = null;
        this.f32333f = bitmap;
        this.f32331d = f32327a;
        this.f32334g = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ab a(Collection collection) {
        ed gVar = f32327a;
        em emVarJ = er.j(collection.size());
        Iterator it = collection.iterator();
        int i7 = -1;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            cr crVar = (cr) it.next();
            y yVarH = z.h();
            yVarH.f(crVar.f11709c);
            yVarH.g(crVar.f11710d);
            yVarH.d((crVar.f11708b & 1024) != 0 ? crVar.f11719m : ViewCompat.MEASURED_STATE_MASK);
            yVarH.c(crVar.f11720n);
            yVarH.b((crVar.f11708b & 4096) != 0 ? crVar.f11721o : 0);
            yVarH.e(new j(crVar.f11717k, crVar.f11715i, crVar.f11718l, crVar.f11716j));
            emVarJ.h(yVarH.a());
            if (i7 == -1) {
                i7 = (crVar.f11708b & 8) != 0 ? crVar.f11712f : -1;
            }
            if (!gVar.c()) {
                int i8 = crVar.f11708b;
                if ((i8 & 16) != 0 && (i8 & 32) != 0) {
                    gVar = new com.google.android.libraries.geo.mapcore.renderer.g(crVar.f11713g, crVar.f11714h);
                }
            }
        }
        int iMax = Math.max(i7, 1);
        er erVarG = emVarJ.g();
        if (((lr) erVarG).f40144c == 1) {
            String strF = ((z) erVarG.get(0)).f();
            if (strF.endsWith(".svg")) {
                return new ab(strF, gVar, iMax);
            }
        }
        return new ab(erVarG, iMax);
    }

    public static ab b(List list, Collection collection, com.google.android.libraries.navigation.internal.afa.bj bjVar, com.google.android.libraries.navigation.internal.acf.b bVar) throws com.google.android.libraries.navigation.internal.adh.cc {
        em emVarJ = er.j(collection.size() + list.size());
        int i7 = 0;
        int i8 = -1;
        while (true) {
            int size = list.size();
            int i9 = ViewCompat.MEASURED_STATE_MASK;
            if (i7 >= size) {
                break;
            }
            int iIntValue = ((Integer) list.get(i7)).intValue();
            cr crVar = (cr) ((dg) cr.f11706a.H(7)).j(bVar.f12531t, bVar.f12500j.b(iIntValue), bVar.f12500j.a(iIntValue), bVar.f12491a);
            if (bjVar.c(iIntValue)) {
                emVarJ.h((z) bjVar.p(iIntValue));
            } else {
                String strA = cf.a(crVar.f11709c, (crVar.f11708b & 4) != 0, crVar.f11711e, bVar);
                y yVarH = z.h();
                yVarH.f(strA);
                yVarH.g(crVar.f11710d);
                if ((crVar.f11708b & 1024) != 0) {
                    i9 = crVar.f11719m;
                }
                yVarH.d(i9);
                yVarH.c(crVar.f11720n);
                yVarH.b((crVar.f11708b & 4096) != 0 ? crVar.f11721o : 0);
                yVarH.e(new j(crVar.f11717k, crVar.f11715i, crVar.f11718l, crVar.f11716j));
                z zVarA = yVarH.a();
                bjVar.a(iIntValue, zVarA);
                emVarJ.h(zVarA);
            }
            if (i8 == -1) {
                i8 = (crVar.f11708b & 8) != 0 ? crVar.f11712f : -1;
            }
            i7++;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            cr crVar2 = (cr) it.next();
            String strA2 = cf.a(crVar2.f11709c, (crVar2.f11708b & 4) != 0, crVar2.f11711e, bVar);
            y yVarH2 = z.h();
            yVarH2.f(strA2);
            yVarH2.g(crVar2.f11710d);
            yVarH2.d((crVar2.f11708b & 1024) != 0 ? crVar2.f11719m : -16777216);
            yVarH2.c(crVar2.f11720n);
            yVarH2.b((crVar2.f11708b & 4096) != 0 ? crVar2.f11721o : 0);
            yVarH2.e(new j(crVar2.f11717k, crVar2.f11715i, crVar2.f11718l, crVar2.f11716j));
            emVarJ.h(yVarH2.a());
            if (i8 == -1) {
                i8 = (crVar2.f11708b & 8) != 0 ? crVar2.f11712f : -1;
            }
        }
        return new ab(emVarJ.g(), Math.max(i8, 1));
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i7 = objectInputStream.readInt();
        if (i7 == 0) {
            this.f32333f = null;
            return;
        }
        byte[] bArr = new byte[i7];
        objectInputStream.readFully(bArr);
        ClassLoader classLoader = getClass().getClassLoader();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, i7);
        parcelObtain.setDataPosition(0);
        Parcelable parcelable = parcelObtain.readParcelable(classLoader);
        parcelObtain.recycle();
        this.f32333f = (Bitmap) parcelable;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        Bitmap bitmap = this.f32333f;
        if (bitmap == null) {
            objectOutputStream.writeInt(0);
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeParcelable(bitmap, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        objectOutputStream.writeInt(bArrMarshall.length);
        objectOutputStream.write(bArrMarshall);
    }

    public final boolean c() {
        return this.f32333f != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab)) {
            return false;
        }
        ab abVar = (ab) obj;
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f32329b, abVar.f32329b) && com.google.android.libraries.navigation.internal.ya.am.a(this.f32330c, abVar.f32330c) && com.google.android.libraries.navigation.internal.ya.am.a(this.f32333f, abVar.f32333f) && this.f32332e == abVar.f32332e && com.google.android.libraries.navigation.internal.ya.am.a(this.f32331d, abVar.f32331d);
    }

    public final int hashCode() {
        String str = this.f32329b;
        int iHashCode = str != null ? str.hashCode() + 31 : 1;
        er erVar = this.f32330c;
        if (erVar != null) {
            iHashCode = (iHashCode * 31) + erVar.hashCode();
        }
        Bitmap bitmap = this.f32333f;
        if (bitmap != null) {
            iHashCode = (iHashCode * 31) + bitmap.hashCode();
        }
        return (((iHashCode * 31) + this.f32332e) * 31) + this.f32331d.hashCode();
    }

    public ab(er erVar, int i7) {
        this(erVar, i7, (ed) null);
    }

    public ab(er erVar, int i7, ed edVar) {
        if (i7 <= 0) {
            ((com.google.android.libraries.navigation.internal.ye.h) f32328h.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(AnalyticsListener.EVENT_DRM_KEYS_REMOVED)).q("superSampleRatio must be greater than or equal to %s.", 1);
        }
        this.f32330c = erVar;
        this.f32332e = Math.max(i7, 1);
        this.f32329b = null;
        this.f32333f = null;
        this.f32331d = f32327a;
        this.f32334g = null;
    }

    private ab(String str, ed edVar, int i7) {
        if (i7 <= 0) {
            ((com.google.android.libraries.navigation.internal.ye.h) f32328h.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(AnalyticsListener.EVENT_DRM_SESSION_RELEASED)).q("superSampleRatio must be greater than or equal to %s.", 1);
        }
        this.f32329b = str;
        this.f32332e = Math.max(i7, 1);
        this.f32330c = null;
        this.f32333f = null;
        this.f32331d = edVar;
        this.f32334g = null;
    }
}
