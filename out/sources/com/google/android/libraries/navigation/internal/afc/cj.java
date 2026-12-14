package com.google.android.libraries.navigation.internal.afc;

import com.google.android.libraries.navigation.internal.afa.Cdo;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class cj extends e implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient Object[] f19698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient int[] f19699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient int f19700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient boolean f19701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f19703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final transient int f19704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19705h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient hd f19706i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient Cdo f19707j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient ce f19708k;

    public cj() {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(16, 0.75f);
        this.f19702e = iA;
        this.f19704g = iA;
        this.f19700c = iA - 1;
        this.f19703f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i7 = iA + 1;
        this.f19698a = new Object[i7];
        this.f19699b = new int[i7];
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19705h, 0.75f);
        this.f19702e = iA;
        this.f19703f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19700c = iA - 1;
        int i8 = iA + 1;
        Object[] objArr = new Object[i8];
        this.f19698a = objArr;
        int[] iArr = new int[i8];
        this.f19699b = iArr;
        int i9 = this.f19705h;
        while (true) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                return;
            }
            Object object = objectInputStream.readObject();
            int i11 = objectInputStream.readInt();
            if (object == null) {
                i7 = this.f19702e;
                this.f19701d = true;
            } else {
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(object.hashCode());
                int i12 = this.f19700c;
                while (true) {
                    i7 = iE & i12;
                    if (objArr[i7] != null) {
                        iE = i7 + 1;
                        i12 = this.f19700c;
                    }
                }
            }
            objArr[i7] = object;
            iArr[i7] = i11;
            i9 = i10;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object[] objArr = this.f19698a;
        int[] iArr = this.f19699b;
        bx bxVar = new bx(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19705h; i7 != 0; i7--) {
            int iB = bxVar.b();
            objectOutputStream.writeObject(objArr[iB]);
            objectOutputStream.writeInt(iArr[iB]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.c, com.google.android.libraries.navigation.internal.afc.bk
    public final int a(Object obj, int i7) {
        int i8;
        if (obj == null) {
            i8 = this.f19701d ? this.f19702e : -(this.f19702e + 1);
        } else {
            Object[] objArr = this.f19698a;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19700c;
            Object obj2 = objArr[iE];
            if (obj2 != null) {
                if (!obj.equals(obj2)) {
                    while (true) {
                        iE = (iE + 1) & this.f19700c;
                        Object obj3 = objArr[iE];
                        if (obj3 == null) {
                            i8 = -(iE + 1);
                        } else if (obj.equals(obj3)) {
                        }
                    }
                }
                i8 = iE;
            } else {
                i8 = -(iE + 1);
            }
        }
        if (i8 >= 0) {
            int[] iArr = this.f19699b;
            int i9 = iArr[i8];
            iArr[i8] = i7;
            return i9;
        }
        int i10 = (-i8) - 1;
        if (i10 == this.f19702e) {
            this.f19701d = true;
        }
        this.f19698a[i10] = obj;
        this.f19699b[i10] = i7;
        int i11 = this.f19705h;
        this.f19705h = i11 + 1;
        if (i11 < this.f19703f) {
            return 0;
        }
        u(com.google.android.libraries.navigation.internal.aew.e.a(i11 + 2, 0.75f));
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.c, com.google.android.libraries.navigation.internal.afc.bk
    public final int b(Object obj) {
        Object obj2;
        if (obj == null) {
            if (this.f19701d) {
                return s();
            }
            return 0;
        }
        Object[] objArr = this.f19698a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19700c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return 0;
        }
        if (obj.equals(obj3)) {
            return r(iE);
        }
        do {
            iE = (iE + 1) & this.f19700c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return 0;
            }
        } while (!obj.equals(obj2));
        return r(iE);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.e, java.util.Map
    public final void clear() {
        if (this.f19705h == 0) {
            return;
        }
        this.f19705h = 0;
        this.f19701d = false;
        Arrays.fill(this.f19698a, (Object) null);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.e, com.google.android.libraries.navigation.internal.afc.c, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f19701d;
        }
        Object[] objArr = this.f19698a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19700c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (!obj.equals(obj3)) {
            do {
                iE = (iE + 1) & this.f19700c;
                obj2 = objArr[iE];
                if (obj2 == null) {
                    return false;
                }
            } while (!obj.equals(obj2));
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.e
    /* JADX INFO: renamed from: d */
    public final Cdo values() {
        if (this.f19707j == null) {
            this.f19707j = new bw(this);
        }
        return this.f19707j;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.e
    /* JADX INFO: renamed from: f */
    public final hd keySet() {
        if (this.f19706i == null) {
            this.f19706i = new cb(this);
        }
        return this.f19706i;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.e, java.util.Map
    public final int hashCode() {
        Object obj;
        int i7;
        int iQ = q();
        int i8 = 0;
        int i9 = 0;
        int iHashCode = 0;
        while (iQ != 0) {
            while (true) {
                obj = this.f19698a[i8];
                i7 = i8 + 1;
                if (obj != null) {
                    break;
                }
                i8 = i7;
            }
            if (this != obj) {
                iHashCode = obj.hashCode();
            }
            iQ--;
            iHashCode ^= this.f19699b[i8];
            i9 += iHashCode;
            i8 = i7;
        }
        return this.f19701d ? i9 + this.f19699b[this.f19702e] : i9;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.e, java.util.Map
    public final boolean isEmpty() {
        return this.f19705h == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.e, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.e, com.google.android.libraries.navigation.internal.afc.bs
    public final boolean m(int i7) {
        int[] iArr = this.f19699b;
        Object[] objArr = this.f19698a;
        if (this.f19701d && iArr[this.f19702e] == i7) {
            return true;
        }
        int i8 = this.f19702e;
        while (i8 != 0) {
            i8--;
            if (objArr[i8] != null && iArr[i8] == i7) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bk
    public final int o(Object obj) {
        Object obj2;
        if (obj == null) {
            if (this.f19701d) {
                return this.f19699b[this.f19702e];
            }
            return 0;
        }
        Object[] objArr = this.f19698a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19700c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return 0;
        }
        if (obj.equals(obj3)) {
            return this.f19699b[iE];
        }
        do {
            iE = (iE + 1) & this.f19700c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return 0;
            }
        } while (!obj.equals(obj2));
        return this.f19699b[iE];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bs
    public final /* bridge */ /* synthetic */ hd p() {
        if (this.f19708k == null) {
            this.f19708k = new ce(this);
        }
        return this.f19708k;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.e, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19705h + map.size()) / 0.75f))));
        if (iMin > this.f19702e) {
            u(iMin);
        }
        if (map instanceof bs) {
            gi giVarA = bv.a((bs) map);
            while (giVarA.hasNext()) {
                br brVar = (br) giVarA.next();
                a(brVar.getKey(), brVar.a());
            }
            return;
        }
        int size = map.size();
        Iterator it = map.entrySet().iterator();
        while (size != 0) {
            size--;
            Map.Entry entry = (Map.Entry) it.next();
            bj.b(this, entry.getKey(), (Integer) entry.getValue());
        }
    }

    public final int q() {
        return this.f19701d ? this.f19705h - 1 : this.f19705h;
    }

    public final int r(int i7) {
        Object obj;
        int i8 = this.f19699b[i7];
        this.f19705h--;
        Object[] objArr = this.f19698a;
        loop0: while (true) {
            int i9 = (i7 + 1) & this.f19700c;
            while (true) {
                obj = objArr[i9];
                if (obj != null) {
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                    int i10 = this.f19700c;
                    int i11 = iE & i10;
                    if (i7 > i9) {
                        if (i7 >= i11 && i11 > i9) {
                            break;
                        }
                        i9 = (i9 + 1) & i10;
                    } else {
                        if (i7 >= i11 || i11 > i9) {
                            break;
                        }
                        i9 = (i9 + 1) & i10;
                    }
                } else {
                    break loop0;
                }
            }
            objArr[i7] = obj;
            int[] iArr = this.f19699b;
            iArr[i7] = iArr[i9];
            i7 = i9;
        }
        objArr[i7] = null;
        int i12 = this.f19702e;
        if (i12 > this.f19704g && this.f19705h < this.f19703f / 4 && i12 > 16) {
            u(i12 >> 1);
        }
        return i8;
    }

    public final int s() {
        this.f19701d = false;
        Object[] objArr = this.f19698a;
        int i7 = this.f19702e;
        objArr[i7] = null;
        int i8 = this.f19699b[i7];
        int i9 = this.f19705h - 1;
        this.f19705h = i9;
        if (i7 > this.f19704g && i9 < this.f19703f / 4 && i7 > 16) {
            u(i7 >> 1);
        }
        return i8;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.c, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19705h;
    }

    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final cj clone() {
        try {
            cj cjVar = (cj) super.clone();
            cjVar.f19706i = null;
            cjVar.f19707j = null;
            cjVar.f19708k = null;
            cjVar.f19701d = this.f19701d;
            cjVar.f19698a = (Object[]) this.f19698a.clone();
            cjVar.f19699b = (int[]) this.f19699b.clone();
            return cjVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    protected final void u(int i7) {
        Object obj;
        int i8 = i7 + 1;
        Object[] objArr = this.f19698a;
        int[] iArr = this.f19699b;
        Object[] objArr2 = new Object[i8];
        int[] iArr2 = new int[i8];
        int i9 = this.f19702e;
        int iQ = q();
        while (true) {
            int i10 = i7 - 1;
            if (iQ == 0) {
                iArr2[i7] = iArr[this.f19702e];
                this.f19702e = i7;
                this.f19700c = i10;
                this.f19703f = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
                this.f19698a = objArr2;
                this.f19699b = iArr2;
                return;
            }
            do {
                i9--;
                obj = objArr[i9];
            } while (obj == null);
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & i10;
            if (objArr2[iE] != null) {
                do {
                    iE = (iE + 1) & i10;
                } while (objArr2[iE] != null);
            }
            objArr2[iE] = objArr[i9];
            iArr2[iE] = iArr[i9];
            iQ--;
        }
    }

    public final void v(int i7) {
        int iF = com.google.android.libraries.navigation.internal.aew.e.f((int) Math.ceil(i7 / 0.75f));
        if (iF >= this.f19702e || this.f19705h > com.google.android.libraries.navigation.internal.aew.e.d(iF, 0.75f)) {
            return;
        }
        try {
            u(iF);
        } catch (OutOfMemoryError unused) {
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.e, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }
}
