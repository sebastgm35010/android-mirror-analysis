package com.google.android.libraries.navigation.internal.aex;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class as extends i implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient byte[] f18909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient int f18910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient boolean f18911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient int f18912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f18913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final transient int f18914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f18915g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final float f18916h = 0.75f;

    public as() {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(16, 0.75f);
        this.f18912d = iA;
        this.f18914f = iA;
        this.f18910b = iA - 1;
        this.f18913e = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f18909a = new byte[iA + 1];
    }

    private final void p(long j7) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil(j7 / this.f18916h))));
        if (iMin > this.f18912d) {
            o(iMin);
        }
    }

    private final void q(int i7) {
        byte b7;
        this.f18915g--;
        byte[] bArr = this.f18909a;
        loop0: while (true) {
            int i8 = (i7 + 1) & this.f18910b;
            while (true) {
                b7 = bArr[i8];
                if (b7 != 0) {
                    int i9 = this.f18910b;
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(b7) & i9;
                    if (i7 > i8) {
                        if (i7 >= iE && iE > i8) {
                            break;
                        } else {
                            i8 = (i8 + 1) & i9;
                        }
                    } else if (i7 >= iE || iE > i8) {
                        break;
                    } else {
                        i8 = (i8 + 1) & i9;
                    }
                } else {
                    break loop0;
                }
            }
            bArr[i7] = b7;
            i7 = i8;
        }
        bArr[i7] = 0;
        int i10 = this.f18912d;
        if (i10 <= this.f18914f || this.f18915g >= this.f18913e / 4 || i10 <= 16) {
            return;
        }
        o(i10 >> 1);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int iE;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f18915g, this.f18916h);
        this.f18912d = iA;
        this.f18913e = com.google.android.libraries.navigation.internal.aew.e.d(iA, this.f18916h);
        this.f18910b = iA - 1;
        byte[] bArr = new byte[iA + 1];
        this.f18909a = bArr;
        int i7 = this.f18915g;
        while (true) {
            int i8 = i7 - 1;
            if (i7 == 0) {
                return;
            }
            byte b7 = objectInputStream.readByte();
            if (b7 == 0) {
                iE = this.f18912d;
                this.f18911c = true;
            } else {
                iE = this.f18910b & com.google.android.libraries.navigation.internal.aew.e.e(b7);
                if (bArr[iE] != 0) {
                    do {
                        iE = (iE + 1) & this.f18910b;
                    } while (bArr[iE] != 0);
                }
            }
            bArr[iE] = b7;
            i7 = i8;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        aq aqVar = new aq(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f18915g; i7 != 0; i7--) {
            objectOutputStream.writeByte(aqVar.c());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aex.i, com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    /* JADX INFO: renamed from: a */
    public final ak iterator() {
        return new aq(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a, java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (this.f18916h <= 0.5d) {
            n(collection.size());
        } else {
            p(this.f18915g + collection.size());
        }
        return super.addAll(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.i, com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public final bd b() {
        return new ar(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public final boolean c(byte b7) {
        byte b8;
        if (b7 != 0) {
            byte[] bArr = this.f18909a;
            int iE = this.f18910b & com.google.android.libraries.navigation.internal.aew.e.e(b7);
            byte b9 = bArr[iE];
            if (b9 != 0) {
                if (b9 != b7) {
                    do {
                        iE = (iE + 1) & this.f18910b;
                        b8 = bArr[iE];
                        if (b8 != 0) {
                        }
                    } while (b8 != b7);
                }
                return false;
            }
            bArr[iE] = b7;
        } else {
            if (this.f18911c) {
                return false;
            }
            this.f18911c = true;
        }
        int i7 = this.f18915g;
        this.f18915g = i7 + 1;
        if (i7 >= this.f18913e) {
            o(com.google.android.libraries.navigation.internal.aew.e.a(i7 + 2, this.f18916h));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f18915g == 0) {
            return;
        }
        this.f18915g = 0;
        this.f18911c = false;
        Arrays.fill(this.f18909a, (byte) 0);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a
    public final boolean d(v vVar) {
        if (this.f18916h <= 0.5d) {
            n(vVar.size());
        } else {
            p(this.f18915g + vVar.size());
        }
        ak it = vVar.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (c(it.c())) {
                z6 = true;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public final boolean e(byte b7) {
        byte b8;
        if (b7 == 0) {
            return this.f18911c;
        }
        byte[] bArr = this.f18909a;
        int iE = this.f18910b & com.google.android.libraries.navigation.internal.aew.e.e(b7);
        byte b9 = bArr[iE];
        if (b9 == 0) {
            return false;
        }
        if (b7 != b9) {
            do {
                iE = (iE + 1) & this.f18910b;
                b8 = bArr[iE];
                if (b8 == 0) {
                    return false;
                }
            } while (b7 != b8);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.i, java.util.Collection, java.util.Set
    public final int hashCode() {
        byte b7;
        int i7 = 0;
        int i8 = 0;
        for (int iL = l(); iL != 0; iL--) {
            do {
                b7 = this.f18909a[i8];
                i8++;
            } while (b7 == 0);
            i7 += b7;
        }
        return i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f18915g == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.i, com.google.android.libraries.navigation.internal.aex.a, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new aq(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.i
    public final boolean k(byte b7) {
        byte b8;
        if (b7 == 0) {
            if (!this.f18911c) {
                return false;
            }
            this.f18911c = false;
            byte[] bArr = this.f18909a;
            int i7 = this.f18912d;
            bArr[i7] = 0;
            int i8 = this.f18915g - 1;
            this.f18915g = i8;
            if (i7 > this.f18914f && i8 < this.f18913e / 4 && i7 > 16) {
                o(i7 >> 1);
            }
            return true;
        }
        byte[] bArr2 = this.f18909a;
        int iE = this.f18910b & com.google.android.libraries.navigation.internal.aew.e.e(b7);
        byte b9 = bArr2[iE];
        if (b9 == 0) {
            return false;
        }
        if (b7 == b9) {
            q(iE);
            return true;
        }
        do {
            iE = (iE + 1) & this.f18910b;
            b8 = bArr2[iE];
            if (b8 == 0) {
                return false;
            }
        } while (b7 != b8);
        q(iE);
        return true;
    }

    public final int l() {
        return this.f18911c ? this.f18915g - 1 : this.f18915g;
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final as clone() {
        try {
            as asVar = (as) super.clone();
            asVar.f18909a = (byte[]) this.f18909a.clone();
            asVar.f18911c = this.f18911c;
            return asVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public final void n(int i7) {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(i7, this.f18916h);
        if (iA > this.f18912d) {
            o(iA);
        }
    }

    protected final void o(int i7) {
        byte b7;
        byte[] bArr = this.f18909a;
        byte[] bArr2 = new byte[i7 + 1];
        int i8 = this.f18912d;
        int iL = l();
        while (true) {
            int i9 = i7 - 1;
            if (iL == 0) {
                this.f18912d = i7;
                this.f18910b = i9;
                this.f18913e = com.google.android.libraries.navigation.internal.aew.e.d(i7, this.f18916h);
                this.f18909a = bArr2;
                return;
            }
            do {
                i8--;
                b7 = bArr[i8];
            } while (b7 == 0);
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(b7) & i9;
            if (bArr2[iE] != 0) {
                do {
                    iE = (iE + 1) & i9;
                } while (bArr2[iE] != 0);
            }
            bArr2[iE] = bArr[i8];
            iL--;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f18915g;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.i, com.google.android.libraries.navigation.internal.aex.a, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new ar(this);
    }
}
