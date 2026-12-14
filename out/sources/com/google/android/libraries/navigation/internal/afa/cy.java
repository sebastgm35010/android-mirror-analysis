package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.afc.hd;
import com.google.android.libraries.navigation.internal.afc.kx;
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
public final class cy extends g implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient int[] f19157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient Object[] f19158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient int f19159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient boolean f19160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f19162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final transient int f19163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f19164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient ey f19165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient kx f19166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient ct f19167k;

    public cy() {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(16, 0.75f);
        this.f19161e = iA;
        this.f19163g = iA;
        this.f19159c = iA - 1;
        this.f19162f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i7 = iA + 1;
        this.f19157a = new int[i7];
        this.f19158b = new Object[i7];
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19164h, 0.75f);
        this.f19161e = iA;
        this.f19162f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19159c = iA - 1;
        int i8 = iA + 1;
        int[] iArr = new int[i8];
        this.f19157a = iArr;
        Object[] objArr = new Object[i8];
        this.f19158b = objArr;
        int i9 = this.f19164h;
        while (true) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                return;
            }
            int i11 = objectInputStream.readInt();
            Object object = objectInputStream.readObject();
            if (i11 == 0) {
                i7 = this.f19161e;
                this.f19160d = true;
            } else {
                int i12 = this.f19159c;
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(i11);
                while (true) {
                    i7 = i12 & iE;
                    if (iArr[i7] != 0) {
                        i12 = i7 + 1;
                        iE = this.f19159c;
                    }
                }
            }
            iArr[i7] = i11;
            objArr[i7] = object;
            i9 = i10;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        int[] iArr = this.f19157a;
        Object[] objArr = this.f19158b;
        cm cmVar = new cm(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19164h; i7 != 0; i7--) {
            int iB = cmVar.b();
            objectOutputStream.writeInt(iArr[iB]);
            objectOutputStream.writeObject(objArr[iB]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.f, com.google.android.libraries.navigation.internal.afa.cd
    public final Object a(int i7, Object obj) {
        int i8;
        if (i7 == 0) {
            i8 = this.f19160d ? this.f19161e : -(this.f19161e + 1);
        } else {
            int[] iArr = this.f19157a;
            int iE = this.f19159c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
            int i9 = iArr[iE];
            if (i9 != 0) {
                if (i7 != i9) {
                    while (true) {
                        iE = (iE + 1) & this.f19159c;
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
            Object[] objArr = this.f19158b;
            Object obj2 = objArr[i8];
            objArr[i8] = obj;
            return obj2;
        }
        int i11 = (-i8) - 1;
        if (i11 == this.f19161e) {
            this.f19160d = true;
        }
        this.f19157a[i11] = i7;
        this.f19158b[i11] = obj;
        int i12 = this.f19164h;
        this.f19164h = i12 + 1;
        if (i12 < this.f19162f) {
            return null;
        }
        n(com.google.android.libraries.navigation.internal.aew.e.a(i12 + 2, 0.75f));
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.f, com.google.android.libraries.navigation.internal.afa.cd
    public final Object b(int i7) {
        int i8;
        if (i7 == 0) {
            if (this.f19160d) {
                return m();
            }
            return null;
        }
        int[] iArr = this.f19157a;
        int iE = this.f19159c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i9 = iArr[iE];
        if (i9 == 0) {
            return null;
        }
        if (i7 == i9) {
            return l(iE);
        }
        do {
            iE = (iE + 1) & this.f19159c;
            i8 = iArr[iE];
            if (i8 == 0) {
                return null;
            }
        } while (i7 != i8);
        return l(iE);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.g, com.google.android.libraries.navigation.internal.afa.f, com.google.android.libraries.navigation.internal.afa.cd
    public final boolean c(int i7) {
        int i8;
        if (i7 == 0) {
            return this.f19160d;
        }
        int[] iArr = this.f19157a;
        int iE = this.f19159c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i9 = iArr[iE];
        if (i9 == 0) {
            return false;
        }
        if (i7 != i9) {
            do {
                iE = (iE + 1) & this.f19159c;
                i8 = iArr[iE];
                if (i8 == 0) {
                    return false;
                }
            } while (i7 != i8);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.g, java.util.Map
    public final void clear() {
        if (this.f19164h == 0) {
            return;
        }
        this.f19164h = 0;
        this.f19160d = false;
        Arrays.fill(this.f19157a, 0);
        Arrays.fill(this.f19158b, (Object) null);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.g, java.util.Map
    public final boolean containsValue(Object obj) {
        Object[] objArr = this.f19158b;
        int[] iArr = this.f19157a;
        if (this.f19160d && objArr[this.f19161e] == obj) {
            return true;
        }
        int i7 = this.f19161e;
        while (i7 != 0) {
            i7--;
            if (iArr[i7] != 0 && objArr[i7] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.g
    /* JADX INFO: renamed from: d */
    public final ey keySet() {
        if (this.f19165i == null) {
            this.f19165i = new cq(this);
        }
        return this.f19165i;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.g
    /* JADX INFO: renamed from: f */
    public final kx values() {
        if (this.f19166j == null) {
            this.f19166j = new cl(this);
        }
        return this.f19166j;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.cd
    public final Object h(int i7) {
        int i8;
        if (i7 == 0) {
            if (this.f19160d) {
                return this.f19158b[this.f19161e];
            }
            return null;
        }
        int[] iArr = this.f19157a;
        int iE = this.f19159c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i9 = iArr[iE];
        if (i9 == 0) {
            return null;
        }
        if (i7 == i9) {
            return this.f19158b[iE];
        }
        do {
            iE = (iE + 1) & this.f19159c;
            i8 = iArr[iE];
            if (i8 == 0) {
                return null;
            }
        } while (i7 != i8);
        return this.f19158b[iE];
    }

    @Override // com.google.android.libraries.navigation.internal.afa.g, java.util.Map
    public final int hashCode() {
        int iIdentityHashCode;
        int i7;
        int iJ = j();
        int i8 = 0;
        int i9 = 0;
        while (iJ != 0) {
            while (true) {
                iIdentityHashCode = this.f19157a[i8];
                i7 = i8 + 1;
                if (iIdentityHashCode != 0) {
                    break;
                }
                i8 = i7;
            }
            Object obj = this.f19158b[i8];
            if (this != obj) {
                iIdentityHashCode ^= obj == null ? 0 : System.identityHashCode(obj);
            }
            i9 += iIdentityHashCode;
            iJ--;
            i8 = i7;
        }
        if (!this.f19160d) {
            return i9;
        }
        Object obj2 = this.f19158b[this.f19161e];
        return i9 + (obj2 != null ? System.identityHashCode(obj2) : 0);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ci
    public final /* bridge */ /* synthetic */ hd i() {
        if (this.f19167k == null) {
            this.f19167k = new ct(this);
        }
        return this.f19167k;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.g, java.util.Map
    public final boolean isEmpty() {
        return this.f19164h == 0;
    }

    public final int j() {
        return this.f19160d ? this.f19164h - 1 : this.f19164h;
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final cy clone() {
        try {
            cy cyVar = (cy) super.clone();
            cyVar.f19165i = null;
            cyVar.f19166j = null;
            cyVar.f19167k = null;
            cyVar.f19160d = this.f19160d;
            cyVar.f19157a = (int[]) this.f19157a.clone();
            cyVar.f19158b = (Object[]) this.f19158b.clone();
            return cyVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.g, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    public final Object l(int i7) {
        int i8;
        Object[] objArr = this.f19158b;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f19164h--;
        int[] iArr = this.f19157a;
        loop0: while (true) {
            int i9 = (i7 + 1) & this.f19159c;
            while (true) {
                i8 = iArr[i9];
                if (i8 != 0) {
                    int i10 = this.f19159c;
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
            Object[] objArr2 = this.f19158b;
            objArr2[i7] = objArr2[i9];
            i7 = i9;
        }
        iArr[i7] = 0;
        this.f19158b[i7] = null;
        int i11 = this.f19161e;
        if (i11 > this.f19163g && this.f19164h < this.f19162f / 4 && i11 > 16) {
            n(i11 >> 1);
        }
        return obj;
    }

    public final Object m() {
        this.f19160d = false;
        Object[] objArr = this.f19158b;
        int i7 = this.f19161e;
        Object obj = objArr[i7];
        objArr[i7] = null;
        int i8 = this.f19164h - 1;
        this.f19164h = i8;
        if (i7 > this.f19163g && i8 < this.f19162f / 4 && i7 > 16) {
            n(i7 >> 1);
        }
        return obj;
    }

    protected final void n(int i7) {
        int i8;
        int i9 = i7 + 1;
        int[] iArr = this.f19157a;
        Object[] objArr = this.f19158b;
        int[] iArr2 = new int[i9];
        Object[] objArr2 = new Object[i9];
        int i10 = this.f19161e;
        int iJ = j();
        while (true) {
            int i11 = i7 - 1;
            if (iJ == 0) {
                objArr2[i7] = objArr[this.f19161e];
                this.f19161e = i7;
                this.f19159c = i11;
                this.f19162f = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
                this.f19157a = iArr2;
                this.f19158b = objArr2;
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
            iJ--;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.g, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19164h + map.size()) / 0.75f))));
        if (iMin > this.f19161e) {
            n(iMin);
        }
        if (map instanceof ci) {
            gi giVarA = ck.a((ci) map);
            while (giVarA.hasNext()) {
                cs csVar = (cs) giVarA.next();
                a(csVar.a(), csVar.getValue());
            }
            return;
        }
        int size = map.size();
        Iterator it = map.entrySet().iterator();
        while (size != 0) {
            size--;
            Map.Entry entry = (Map.Entry) it.next();
            cc.b(this, (Integer) entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.f, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19164h;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.g, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }
}
