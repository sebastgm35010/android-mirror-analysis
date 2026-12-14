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
public final class iq extends y implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient Object[] f19985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient int[] f19986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient int f19987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient boolean f19988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f19990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final transient int f19991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient hz f19993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient lb f19994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient Cdo f19995k;

    public iq() {
        this(16);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19992h, 0.75f);
        this.f19989e = iA;
        this.f19990f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19987c = iA - 1;
        int i8 = iA + 1;
        Object[] objArr = new Object[i8];
        this.f19985a = objArr;
        int[] iArr = new int[i8];
        this.f19986b = iArr;
        int i9 = this.f19992h;
        while (true) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                return;
            }
            Object object = objectInputStream.readObject();
            int i11 = objectInputStream.readInt();
            if (object == null) {
                i7 = this.f19989e;
                this.f19988d = true;
            } else {
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(object));
                int i12 = this.f19987c;
                while (true) {
                    i7 = iE & i12;
                    if (objArr[i7] != null) {
                        iE = i7 + 1;
                        i12 = this.f19987c;
                    }
                }
            }
            objArr[i7] = object;
            iArr[i7] = i11;
            i9 = i10;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object[] objArr = this.f19985a;
        int[] iArr = this.f19986b;
        ie ieVar = new ie(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19992h; i7 != 0; i7--) {
            int iC = ieVar.c();
            objectOutputStream.writeObject(objArr[iC]);
            objectOutputStream.writeInt(iArr[iC]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.x, com.google.android.libraries.navigation.internal.afc.ht
    public final int a(Object obj, int i7) {
        int i8;
        if (obj == null) {
            i8 = this.f19988d ? this.f19989e : -(this.f19989e + 1);
        } else {
            Object[] objArr = this.f19985a;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f19987c;
            Object obj2 = objArr[iE];
            if (obj2 != null) {
                if (obj != obj2) {
                    while (true) {
                        iE = (iE + 1) & this.f19987c;
                        Object obj3 = objArr[iE];
                        if (obj3 == null) {
                            i8 = -(iE + 1);
                        } else if (obj == obj3) {
                        }
                    }
                }
                i8 = iE;
            } else {
                i8 = -(iE + 1);
            }
        }
        if (i8 >= 0) {
            int[] iArr = this.f19986b;
            int i9 = iArr[i8];
            iArr[i8] = i7;
            return i9;
        }
        int i10 = (-i8) - 1;
        if (i10 == this.f19989e) {
            this.f19988d = true;
        }
        this.f19985a[i10] = obj;
        this.f19986b[i10] = i7;
        int i11 = this.f19992h;
        this.f19992h = i11 + 1;
        if (i11 < this.f19990f) {
            return 0;
        }
        v(com.google.android.libraries.navigation.internal.aew.e.a(i11 + 2, 0.75f));
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.x, com.google.android.libraries.navigation.internal.afc.ht
    public final int b(Object obj) {
        Object obj2;
        if (obj == null) {
            if (this.f19988d) {
                return s();
            }
            return 0;
        }
        Object[] objArr = this.f19985a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f19987c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return 0;
        }
        if (obj == obj3) {
            return r(iE);
        }
        do {
            iE = (iE + 1) & this.f19987c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return 0;
            }
        } while (obj != obj2);
        return r(iE);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.y, java.util.Map
    public final void clear() {
        if (this.f19992h == 0) {
            return;
        }
        this.f19992h = 0;
        this.f19988d = false;
        Arrays.fill(this.f19985a, (Object) null);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.y, com.google.android.libraries.navigation.internal.afc.x, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f19988d;
        }
        Object[] objArr = this.f19985a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f19987c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (obj != obj3) {
            do {
                iE = (iE + 1) & this.f19987c;
                obj2 = objArr[iE];
                if (obj2 == null) {
                    return false;
                }
            } while (obj != obj2);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.y
    /* JADX INFO: renamed from: d */
    public final Cdo values() {
        if (this.f19995k == null) {
            this.f19995k = new id(this);
        }
        return this.f19995k;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.y
    /* JADX INFO: renamed from: f */
    public final lb keySet() {
        if (this.f19994j == null) {
            this.f19994j = new ii(this);
        }
        return this.f19994j;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.y, java.util.Map
    public final int hashCode() {
        Object obj;
        int i7;
        int iQ = q();
        int i8 = 0;
        int i9 = 0;
        int iIdentityHashCode = 0;
        while (iQ != 0) {
            while (true) {
                obj = this.f19985a[i8];
                i7 = i8 + 1;
                if (obj != null) {
                    break;
                }
                i8 = i7;
            }
            if (this != obj) {
                iIdentityHashCode = System.identityHashCode(obj);
            }
            iQ--;
            iIdentityHashCode ^= this.f19986b[i8];
            i9 += iIdentityHashCode;
            i8 = i7;
        }
        return this.f19988d ? i9 + this.f19986b[this.f19989e] : i9;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.y, java.util.Map
    public final boolean isEmpty() {
        return this.f19992h == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.y, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.y, com.google.android.libraries.navigation.internal.afc.ia
    public final boolean l(int i7) {
        int[] iArr = this.f19986b;
        Object[] objArr = this.f19985a;
        if (this.f19988d && iArr[this.f19989e] == i7) {
            return true;
        }
        int i8 = this.f19989e;
        while (i8 != 0) {
            i8--;
            if (objArr[i8] != null && iArr[i8] == i7) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ht
    public final int o(Object obj) {
        Object obj2;
        if (obj == null) {
            if (this.f19988d) {
                return this.f19986b[this.f19989e];
            }
            return 0;
        }
        Object[] objArr = this.f19985a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f19987c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return 0;
        }
        if (obj == obj3) {
            return this.f19986b[iE];
        }
        do {
            iE = (iE + 1) & this.f19987c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return 0;
            }
        } while (obj != obj2);
        return this.f19986b[iE];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.y, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19992h + map.size()) / 0.75f))));
        if (iMin > this.f19989e) {
            v(iMin);
        }
        if (map instanceof ia) {
            gi giVarA = ic.a((ia) map);
            while (giVarA.hasNext()) {
                ik ikVar = (ik) giVarA.next();
                a(ikVar.getKey(), ikVar.a());
            }
            return;
        }
        int size = map.size();
        Iterator it = map.entrySet().iterator();
        while (size != 0) {
            size--;
            Map.Entry entry = (Map.Entry) it.next();
            hs.b(this, entry.getKey(), (Integer) entry.getValue());
        }
    }

    public final int q() {
        return this.f19988d ? this.f19992h - 1 : this.f19992h;
    }

    public final int r(int i7) {
        Object obj;
        int i8 = this.f19986b[i7];
        this.f19992h--;
        Object[] objArr = this.f19985a;
        loop0: while (true) {
            int i9 = (i7 + 1) & this.f19987c;
            while (true) {
                obj = objArr[i9];
                if (obj != null) {
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj));
                    int i10 = this.f19987c;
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
            int[] iArr = this.f19986b;
            iArr[i7] = iArr[i9];
            i7 = i9;
        }
        objArr[i7] = null;
        int i12 = this.f19989e;
        if (i12 > this.f19991g && this.f19992h < this.f19990f / 4 && i12 > 16) {
            v(i12 >> 1);
        }
        return i8;
    }

    public final int s() {
        this.f19988d = false;
        Object[] objArr = this.f19985a;
        int i7 = this.f19989e;
        objArr[i7] = null;
        int i8 = this.f19986b[i7];
        int i9 = this.f19992h - 1;
        this.f19992h = i9;
        if (i7 > this.f19991g && i9 < this.f19990f / 4 && i7 > 16) {
            v(i7 >> 1);
        }
        return i8;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.x, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19992h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ia
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final hz p() {
        if (this.f19993i == null) {
            this.f19993i = new il(this);
        }
        return this.f19993i;
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final iq clone() {
        try {
            iq iqVar = (iq) super.clone();
            iqVar.f19994j = null;
            iqVar.f19995k = null;
            iqVar.f19993i = null;
            iqVar.f19988d = this.f19988d;
            iqVar.f19985a = (Object[]) this.f19985a.clone();
            iqVar.f19986b = (int[]) this.f19986b.clone();
            return iqVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    protected final void v(int i7) {
        Object obj;
        int i8 = i7 + 1;
        Object[] objArr = this.f19985a;
        int[] iArr = this.f19986b;
        Object[] objArr2 = new Object[i8];
        int[] iArr2 = new int[i8];
        int i9 = this.f19989e;
        int iQ = q();
        while (true) {
            int i10 = i7 - 1;
            if (iQ == 0) {
                iArr2[i7] = iArr[this.f19989e];
                this.f19989e = i7;
                this.f19987c = i10;
                this.f19990f = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
                this.f19985a = objArr2;
                this.f19986b = iArr2;
                return;
            }
            do {
                i9--;
                obj = objArr[i9];
            } while (obj == null);
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & i10;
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

    @Override // com.google.android.libraries.navigation.internal.afc.y, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    public iq(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("The expected number of elements must be nonnegative");
        }
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(i7, 0.75f);
        this.f19989e = iA;
        this.f19991g = iA;
        this.f19987c = iA - 1;
        this.f19990f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i8 = iA + 1;
        this.f19985a = new Object[i8];
        this.f19986b = new int[i8];
    }
}
