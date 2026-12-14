package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.afc.hd;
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
public final class aq extends b implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient int[] f19047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient int[] f19048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient int f19049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient boolean f19050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f19052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final transient int f19053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f19054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient ey f19055i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient Cdo f19056j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient al f19057k;

    public aq() {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(16, 0.75f);
        this.f19051e = iA;
        this.f19053g = iA;
        this.f19049c = iA - 1;
        this.f19052f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i7 = iA + 1;
        this.f19047a = new int[i7];
        this.f19048b = new int[i7];
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19054h, 0.75f);
        this.f19051e = iA;
        this.f19052f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19049c = iA - 1;
        int i8 = iA + 1;
        int[] iArr = new int[i8];
        this.f19047a = iArr;
        int[] iArr2 = new int[i8];
        this.f19048b = iArr2;
        int i9 = this.f19054h;
        while (true) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                return;
            }
            int i11 = objectInputStream.readInt();
            int i12 = objectInputStream.readInt();
            if (i11 == 0) {
                i7 = this.f19051e;
                this.f19050d = true;
            } else {
                int i13 = this.f19049c;
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(i11);
                while (true) {
                    i7 = i13 & iE;
                    if (iArr[i7] != 0) {
                        i13 = i7 + 1;
                        iE = this.f19049c;
                    }
                }
            }
            iArr[i7] = i11;
            iArr2[i7] = i12;
            i9 = i10;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        int[] iArr = this.f19047a;
        int[] iArr2 = this.f19048b;
        ae aeVar = new ae(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19054h; i7 != 0; i7--) {
            int iB = aeVar.b();
            objectOutputStream.writeInt(iArr[iB]);
            objectOutputStream.writeInt(iArr2[iB]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.a, com.google.android.libraries.navigation.internal.afa.u
    public final int a(int i7, int i8) {
        int i9;
        if (i7 == 0) {
            i9 = this.f19050d ? this.f19051e : -(this.f19051e + 1);
        } else {
            int[] iArr = this.f19047a;
            int iE = this.f19049c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
            int i10 = iArr[iE];
            if (i10 != 0) {
                if (i7 != i10) {
                    while (true) {
                        iE = (iE + 1) & this.f19049c;
                        int i11 = iArr[iE];
                        if (i11 == 0) {
                            i9 = -(iE + 1);
                        } else if (i7 == i11) {
                        }
                    }
                }
                i9 = iE;
            } else {
                i9 = -(iE + 1);
            }
        }
        if (i9 >= 0) {
            int[] iArr2 = this.f19048b;
            int i12 = iArr2[i9];
            iArr2[i9] = i8;
            return i12;
        }
        int i13 = (-i9) - 1;
        if (i13 == this.f19051e) {
            this.f19050d = true;
        }
        this.f19047a[i13] = i7;
        this.f19048b[i13] = i8;
        int i14 = this.f19054h;
        this.f19054h = i14 + 1;
        if (i14 < this.f19052f) {
            return 0;
        }
        y(com.google.android.libraries.navigation.internal.aew.e.a(i14 + 2, 0.75f));
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.a, com.google.android.libraries.navigation.internal.afa.u
    public final int b(int i7) {
        int i8;
        if (i7 == 0) {
            if (this.f19050d) {
                return w();
            }
            return 0;
        }
        int[] iArr = this.f19047a;
        int iE = this.f19049c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i9 = iArr[iE];
        if (i9 == 0) {
            return 0;
        }
        if (i7 == i9) {
            return v(iE);
        }
        do {
            iE = (iE + 1) & this.f19049c;
            i8 = iArr[iE];
            if (i8 == 0) {
                return 0;
            }
        } while (i7 != i8);
        return v(iE);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.b, java.util.Map
    public final void clear() {
        if (this.f19054h == 0) {
            return;
        }
        this.f19054h = 0;
        this.f19050d = false;
        Arrays.fill(this.f19047a, 0);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.b, com.google.android.libraries.navigation.internal.afa.a, com.google.android.libraries.navigation.internal.afa.u
    public final boolean d(int i7) {
        int i8;
        if (i7 == 0) {
            return this.f19050d;
        }
        int[] iArr = this.f19047a;
        int iE = this.f19049c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i9 = iArr[iE];
        if (i9 == 0) {
            return false;
        }
        if (i7 != i9) {
            do {
                iE = (iE + 1) & this.f19049c;
                i8 = iArr[iE];
                if (i8 == 0) {
                    return false;
                }
            } while (i7 != i8);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.b
    /* JADX INFO: renamed from: e */
    public final Cdo values() {
        if (this.f19056j == null) {
            this.f19056j = new ad(this);
        }
        return this.f19056j;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.b
    /* JADX INFO: renamed from: f */
    public final ey keySet() {
        if (this.f19055i == null) {
            this.f19055i = new ai(this);
        }
        return this.f19055i;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.b, java.util.Map
    public final int hashCode() {
        int i7;
        int i8;
        int iU = u();
        int i9 = 0;
        int i10 = 0;
        while (iU != 0) {
            while (true) {
                i7 = this.f19047a[i10];
                i8 = i10 + 1;
                if (i7 == 0) {
                    i10 = i8;
                }
            }
            i9 += this.f19048b[i10] ^ i7;
            iU--;
            i10 = i8;
        }
        return this.f19050d ? i9 + this.f19048b[this.f19051e] : i9;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.b, java.util.Map
    public final boolean isEmpty() {
        return this.f19054h == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.b, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.b, com.google.android.libraries.navigation.internal.afa.aa
    public final boolean p(int i7) {
        int[] iArr = this.f19048b;
        int[] iArr2 = this.f19047a;
        if (this.f19050d && iArr[this.f19051e] == i7) {
            return true;
        }
        int i8 = this.f19051e;
        while (i8 != 0) {
            i8--;
            if (iArr2[i8] != 0 && iArr[i8] == i7) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.b, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19054h + map.size()) / 0.75f))));
        if (iMin > this.f19051e) {
            y(iMin);
        }
        if (map instanceof aa) {
            gi giVarA = ac.a((aa) map);
            while (giVarA.hasNext()) {
                ak akVar = (ak) giVarA.next();
                a(akVar.a(), akVar.b());
            }
            return;
        }
        int size = map.size();
        Iterator it = map.entrySet().iterator();
        while (size != 0) {
            size--;
            Map.Entry entry = (Map.Entry) it.next();
            t.b(this, (Integer) entry.getKey(), (Integer) entry.getValue());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.u
    public final int s(int i7) {
        int i8;
        if (i7 == 0) {
            if (this.f19050d) {
                return this.f19048b[this.f19051e];
            }
            return 0;
        }
        int[] iArr = this.f19047a;
        int iE = this.f19049c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i9 = iArr[iE];
        if (i9 == 0) {
            return 0;
        }
        if (i7 == i9) {
            return this.f19048b[iE];
        }
        do {
            iE = (iE + 1) & this.f19049c;
            i8 = iArr[iE];
            if (i8 == 0) {
                return 0;
            }
        } while (i7 != i8);
        return this.f19048b[iE];
    }

    @Override // com.google.android.libraries.navigation.internal.afa.a, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19054h;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.aa
    public final /* bridge */ /* synthetic */ hd t() {
        if (this.f19057k == null) {
            this.f19057k = new al(this);
        }
        return this.f19057k;
    }

    public final int u() {
        return this.f19050d ? this.f19054h - 1 : this.f19054h;
    }

    public final int v(int i7) {
        int i8;
        int i9 = this.f19048b[i7];
        this.f19054h--;
        int[] iArr = this.f19047a;
        loop0: while (true) {
            int i10 = (i7 + 1) & this.f19049c;
            while (true) {
                i8 = iArr[i10];
                if (i8 != 0) {
                    int i11 = this.f19049c;
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(i8) & i11;
                    if (i7 > i10) {
                        if (i7 >= iE && iE > i10) {
                            break;
                        }
                        i10 = (i10 + 1) & i11;
                    } else {
                        if (i7 >= iE || iE > i10) {
                            break;
                        }
                        i10 = (i10 + 1) & i11;
                    }
                } else {
                    break loop0;
                }
            }
            iArr[i7] = i8;
            int[] iArr2 = this.f19048b;
            iArr2[i7] = iArr2[i10];
            i7 = i10;
        }
        iArr[i7] = 0;
        int i12 = this.f19051e;
        if (i12 > this.f19053g && this.f19054h < this.f19052f / 4 && i12 > 16) {
            y(i12 >> 1);
        }
        return i9;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.b, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    public final int w() {
        this.f19050d = false;
        int[] iArr = this.f19048b;
        int i7 = this.f19051e;
        int i8 = iArr[i7];
        int i9 = this.f19054h - 1;
        this.f19054h = i9;
        if (i7 > this.f19053g && i9 < this.f19052f / 4 && i7 > 16) {
            y(i7 >> 1);
        }
        return i8;
    }

    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final aq clone() {
        try {
            aq aqVar = (aq) super.clone();
            aqVar.f19055i = null;
            aqVar.f19056j = null;
            aqVar.f19057k = null;
            aqVar.f19050d = this.f19050d;
            aqVar.f19047a = (int[]) this.f19047a.clone();
            aqVar.f19048b = (int[]) this.f19048b.clone();
            return aqVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    protected final void y(int i7) {
        int i8;
        int i9 = i7 + 1;
        int[] iArr = this.f19047a;
        int[] iArr2 = this.f19048b;
        int[] iArr3 = new int[i9];
        int[] iArr4 = new int[i9];
        int i10 = this.f19051e;
        int iU = u();
        while (true) {
            int i11 = i7 - 1;
            if (iU == 0) {
                iArr4[i7] = iArr2[this.f19051e];
                this.f19051e = i7;
                this.f19049c = i11;
                this.f19052f = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
                this.f19047a = iArr3;
                this.f19048b = iArr4;
                return;
            }
            do {
                i10--;
                i8 = iArr[i10];
            } while (i8 == 0);
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(i8) & i11;
            if (iArr3[iE] != 0) {
                do {
                    iE = (iE + 1) & i11;
                } while (iArr3[iE] != 0);
            }
            iArr3[iE] = iArr[i10];
            iArr4[iE] = iArr2[i10];
            iU--;
        }
    }
}
