package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gf;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class bz extends d implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient int[] f19117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient Object[] f19118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient int f19119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient boolean f19120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f19122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final transient int f19123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19124h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient bi f19125i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient ey f19126j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient gf f19127k;

    public bz() {
        this(16, null);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19124h, 0.75f);
        this.f19121e = iA;
        this.f19122f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19119c = iA - 1;
        int i8 = iA + 1;
        int[] iArr = new int[i8];
        this.f19117a = iArr;
        Object[] objArr = new Object[i8];
        this.f19118b = objArr;
        int i9 = this.f19124h;
        while (true) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                return;
            }
            int i11 = objectInputStream.readInt();
            Object object = objectInputStream.readObject();
            if (i11 == 0) {
                i7 = this.f19121e;
                this.f19120d = true;
            } else {
                int i12 = this.f19119c;
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(i11);
                while (true) {
                    i7 = i12 & iE;
                    if (iArr[i7] != 0) {
                        i12 = i7 + 1;
                        iE = this.f19119c;
                    }
                }
            }
            iArr[i7] = i11;
            objArr[i7] = object;
            i9 = i10;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        int[] iArr = this.f19117a;
        Object[] objArr = this.f19118b;
        bn bnVar = new bn(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19124h; i7 != 0; i7--) {
            int iB = bnVar.b();
            objectOutputStream.writeInt(iArr[iB]);
            objectOutputStream.writeObject(objArr[iB]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.c, com.google.android.libraries.navigation.internal.afa.as
    public final Object a(int i7, Object obj) {
        int i8;
        if (i7 == 0) {
            i8 = this.f19120d ? this.f19121e : -(this.f19121e + 1);
        } else {
            int[] iArr = this.f19117a;
            int iE = this.f19119c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
            int i9 = iArr[iE];
            if (i9 != 0) {
                if (i7 != i9) {
                    while (true) {
                        iE = (iE + 1) & this.f19119c;
                        int i10 = iArr[iE];
                        if (i10 == 0) {
                            i8 = -(iE + 1);
                        } else if (i7 == i10) {
                        }
                    }
                }
                i8 = iE;
            } else {
                i8 = -(iE + 1);
            }
        }
        if (i8 >= 0) {
            Object[] objArr = this.f19118b;
            Object obj2 = objArr[i8];
            objArr[i8] = obj;
            return obj2;
        }
        int i11 = (-i8) - 1;
        if (i11 == this.f19121e) {
            this.f19120d = true;
        }
        this.f19117a[i11] = i7;
        this.f19118b[i11] = obj;
        int i12 = this.f19124h;
        this.f19124h = i12 + 1;
        if (i12 < this.f19122f) {
            return null;
        }
        n(com.google.android.libraries.navigation.internal.aew.e.a(i12 + 2, 0.75f));
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.c, com.google.android.libraries.navigation.internal.afa.as
    public final Object b(int i7) {
        int i8;
        if (i7 == 0) {
            if (this.f19120d) {
                return m();
            }
            return null;
        }
        int[] iArr = this.f19117a;
        int iE = this.f19119c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i9 = iArr[iE];
        if (i9 == 0) {
            return null;
        }
        if (i7 == i9) {
            return k(iE);
        }
        do {
            iE = (iE + 1) & this.f19119c;
            i8 = iArr[iE];
            if (i8 == 0) {
                return null;
            }
        } while (i7 != i8);
        return k(iE);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, com.google.android.libraries.navigation.internal.afa.c, com.google.android.libraries.navigation.internal.afa.as
    public final boolean c(int i7) {
        int i8;
        if (i7 == 0) {
            return this.f19120d;
        }
        int[] iArr = this.f19117a;
        int iE = this.f19119c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i9 = iArr[iE];
        if (i9 == 0) {
            return false;
        }
        if (i7 != i9) {
            do {
                iE = (iE + 1) & this.f19119c;
                i8 = iArr[iE];
                if (i8 == 0) {
                    return false;
                }
            } while (i7 != i8);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, com.google.android.libraries.navigation.internal.afa.bj, java.util.Map
    public final void clear() {
        if (this.f19124h == 0) {
            return;
        }
        this.f19124h = 0;
        this.f19120d = false;
        Arrays.fill(this.f19117a, 0);
        Arrays.fill(this.f19118b, (Object) null);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, java.util.Map
    public final boolean containsValue(Object obj) {
        Object[] objArr = this.f19118b;
        int[] iArr = this.f19117a;
        if (this.f19120d && Objects.equals(objArr[this.f19121e], obj)) {
            return true;
        }
        int i7 = this.f19121e;
        while (i7 != 0) {
            i7--;
            if (iArr[i7] != 0 && Objects.equals(objArr[i7], obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d
    /* JADX INFO: renamed from: d */
    public final ey keySet() {
        if (this.f19126j == null) {
            this.f19126j = new br(this);
        }
        return this.f19126j;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, com.google.android.libraries.navigation.internal.afa.bj
    /* JADX INFO: renamed from: e */
    public final gf values() {
        if (this.f19127k == null) {
            this.f19127k = new bm(this);
        }
        return this.f19127k;
    }

    public final int h() {
        return this.f19120d ? this.f19124h - 1 : this.f19124h;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, java.util.Map
    public final int hashCode() {
        int iHashCode;
        int i7;
        int iH = h();
        int i8 = 0;
        int i9 = 0;
        while (iH != 0) {
            while (true) {
                iHashCode = this.f19117a[i8];
                i7 = i8 + 1;
                if (iHashCode != 0) {
                    break;
                }
                i8 = i7;
            }
            Object obj = this.f19118b[i8];
            if (this != obj) {
                iHashCode ^= obj == null ? 0 : obj.hashCode();
            }
            i9 += iHashCode;
            iH--;
            i8 = i7;
        }
        if (!this.f19120d) {
            return i9;
        }
        Object obj2 = this.f19118b[this.f19121e];
        return i9 + (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bj
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final bi l() {
        if (this.f19125i == null) {
            this.f19125i = new bu(this);
        }
        return this.f19125i;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, java.util.Map
    public final boolean isEmpty() {
        return this.f19124h == 0;
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final bz clone() {
        try {
            bz bzVar = (bz) super.clone();
            bzVar.f19126j = null;
            bzVar.f19127k = null;
            bzVar.f19125i = null;
            bzVar.f19120d = this.f19120d;
            bzVar.f19117a = (int[]) this.f19117a.clone();
            bzVar.f19118b = (Object[]) this.f19118b.clone();
            return bzVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public final Object k(int i7) {
        int i8;
        Object[] objArr = this.f19118b;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f19124h--;
        int[] iArr = this.f19117a;
        loop0: while (true) {
            int i9 = (i7 + 1) & this.f19119c;
            while (true) {
                i8 = iArr[i9];
                if (i8 != 0) {
                    int i10 = this.f19119c;
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(i8) & i10;
                    if (i7 > i9) {
                        if (i7 >= iE && iE > i9) {
                            break;
                        }
                        i9 = (i9 + 1) & i10;
                    } else {
                        if (i7 >= iE || iE > i9) {
                            break;
                        }
                        i9 = (i9 + 1) & i10;
                    }
                } else {
                    break loop0;
                }
            }
            iArr[i7] = i8;
            Object[] objArr2 = this.f19118b;
            objArr2[i7] = objArr2[i9];
            i7 = i9;
        }
        iArr[i7] = 0;
        this.f19118b[i7] = null;
        int i11 = this.f19121e;
        if (i11 > this.f19123g && this.f19124h < this.f19122f / 4 && i11 > 16) {
            n(i11 >> 1);
        }
        return obj;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, java.util.Map, java.util.SortedMap
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    public final Object m() {
        this.f19120d = false;
        Object[] objArr = this.f19118b;
        int i7 = this.f19121e;
        Object obj = objArr[i7];
        objArr[i7] = null;
        int i8 = this.f19124h - 1;
        this.f19124h = i8;
        if (i7 > this.f19123g && i8 < this.f19122f / 4 && i7 > 16) {
            n(i7 >> 1);
        }
        return obj;
    }

    protected final void n(int i7) {
        int i8;
        int i9 = i7 + 1;
        int[] iArr = this.f19117a;
        Object[] objArr = this.f19118b;
        int[] iArr2 = new int[i9];
        Object[] objArr2 = new Object[i9];
        int i10 = this.f19121e;
        int iH = h();
        while (true) {
            int i11 = i7 - 1;
            if (iH == 0) {
                objArr2[i7] = objArr[this.f19121e];
                this.f19121e = i7;
                this.f19119c = i11;
                this.f19122f = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
                this.f19117a = iArr2;
                this.f19118b = objArr2;
                return;
            }
            do {
                i10--;
                i8 = iArr[i10];
            } while (i8 == 0);
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(i8) & i11;
            if (iArr2[iE] != 0) {
                do {
                    iE = (iE + 1) & i11;
                } while (iArr2[iE] != 0);
            }
            iArr2[iE] = iArr[i10];
            objArr2[iE] = objArr[i10];
            iH--;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.as
    public final Object p(int i7) {
        int i8;
        if (i7 == 0) {
            if (this.f19120d) {
                return this.f19118b[this.f19121e];
            }
            return null;
        }
        int[] iArr = this.f19117a;
        int iE = this.f19119c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i9 = iArr[iE];
        if (i9 == 0) {
            return null;
        }
        if (i7 == i9) {
            return this.f19118b[iE];
        }
        do {
            iE = (iE + 1) & this.f19119c;
            i8 = iArr[iE];
            if (i8 == 0) {
                return null;
            }
        } while (i7 != i8);
        return this.f19118b[iE];
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19124h + map.size()) / 0.75f))));
        if (iMin > this.f19121e) {
            n(iMin);
        }
        super.putAll(map);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.c, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19124h;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, java.util.Map, java.util.SortedMap
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    public bz(int i7) {
        this(i7, null);
    }

    public bz(int i7, byte[] bArr) {
        if (i7 >= 0) {
            int iA = com.google.android.libraries.navigation.internal.aew.e.a(i7, 0.75f);
            this.f19121e = iA;
            this.f19123g = iA;
            this.f19119c = iA - 1;
            this.f19122f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
            int i8 = iA + 1;
            this.f19117a = new int[i8];
            this.f19118b = new Object[i8];
            return;
        }
        throw new IllegalArgumentException("The expected number of elements must be nonnegative");
    }
}
