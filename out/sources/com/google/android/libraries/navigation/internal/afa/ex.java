package com.google.android.libraries.navigation.internal.afa;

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
public final class ex extends p implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient int[] f19251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient int f19252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient boolean f19253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient int f19254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final transient int f19256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f19257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final float f19258h;

    public ex() {
        this(16);
    }

    private final void r(long j7) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil(j7 / this.f19258h))));
        if (iMin > this.f19254d) {
            q(iMin);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int iE;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19257g, this.f19258h);
        this.f19254d = iA;
        this.f19255e = com.google.android.libraries.navigation.internal.aew.e.d(iA, this.f19258h);
        this.f19252b = iA - 1;
        int[] iArr = new int[iA + 1];
        this.f19251a = iArr;
        int i7 = this.f19257g;
        while (true) {
            int i8 = i7 - 1;
            if (i7 == 0) {
                return;
            }
            int i9 = objectInputStream.readInt();
            if (i9 == 0) {
                iE = this.f19254d;
                this.f19253c = true;
            } else {
                iE = this.f19252b & com.google.android.libraries.navigation.internal.aew.e.e(i9);
                if (iArr[iE] != 0) {
                    do {
                        iE = (iE + 1) & this.f19252b;
                    } while (iArr[iE] != 0);
                }
            }
            iArr[iE] = i9;
            i7 = i8;
        }
    }

    private final void s(int i7) {
        int i8;
        this.f19257g--;
        int[] iArr = this.f19251a;
        loop0: while (true) {
            int i9 = (i7 + 1) & this.f19252b;
            while (true) {
                i8 = iArr[i9];
                if (i8 != 0) {
                    int i10 = this.f19252b;
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(i8) & i10;
                    if (i7 > i9) {
                        if (i7 >= iE && iE > i9) {
                            break;
                        } else {
                            i9 = (i9 + 1) & i10;
                        }
                    } else if (i7 >= iE || iE > i9) {
                        break;
                    } else {
                        i9 = (i9 + 1) & i10;
                    }
                } else {
                    break loop0;
                }
            }
            iArr[i7] = i8;
            i7 = i9;
        }
        iArr[i7] = 0;
        int i11 = this.f19254d;
        if (i11 <= this.f19256f || this.f19257g >= this.f19255e / 4 || i11 <= 16) {
            return;
        }
        q(i11 >> 1);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        ev evVar = new ev(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19257g; i7 != 0; i7--) {
            objectOutputStream.writeInt(evVar.nextInt());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: a */
    public final eh iterator() {
        return new ev(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (this.f19258h <= 0.5d) {
            p(collection.size());
        } else {
            r(this.f19257g + collection.size());
        }
        return super.addAll(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: b */
    public final fg spliterator() {
        return new ew(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo, com.google.android.libraries.navigation.internal.afa.er
    public final boolean c(int i7) {
        int i8;
        if (i7 != 0) {
            int[] iArr = this.f19251a;
            int iE = this.f19252b & com.google.android.libraries.navigation.internal.aew.e.e(i7);
            int i9 = iArr[iE];
            if (i9 != 0) {
                if (i9 != i7) {
                    do {
                        iE = (iE + 1) & this.f19252b;
                        i8 = iArr[iE];
                        if (i8 != 0) {
                        }
                    } while (i8 != i7);
                }
                return false;
            }
            iArr[iE] = i7;
        } else {
            if (this.f19253c) {
                return false;
            }
            this.f19253c = true;
        }
        int i10 = this.f19257g;
        this.f19257g = i10 + 1;
        if (i10 >= this.f19255e) {
            q(com.google.android.libraries.navigation.internal.aew.e.a(i10 + 2, this.f19258h));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f19257g == 0) {
            return;
        }
        this.f19257g = 0;
        this.f19253c = false;
        Arrays.fill(this.f19251a, 0);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final boolean e(Cdo cdo) {
        if (this.f19258h <= 0.5d) {
            p(cdo.size());
        } else {
            r(this.f19257g + cdo.size());
        }
        return super.e(cdo);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final boolean f(int i7) {
        int i8;
        if (i7 == 0) {
            return this.f19253c;
        }
        int[] iArr = this.f19251a;
        int iE = this.f19252b & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i9 = iArr[iE];
        if (i9 == 0) {
            return false;
        }
        if (i7 != i9) {
            do {
                iE = (iE + 1) & this.f19252b;
                i8 = iArr[iE];
                if (i8 == 0) {
                    return false;
                }
            } while (i7 != i8);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i7;
        int i8 = 0;
        int i9 = 0;
        for (int iN = n(); iN != 0; iN--) {
            do {
                i7 = this.f19251a[i9];
                i9++;
            } while (i7 == 0);
            i8 += i7;
        }
        return i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f19257g == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: iterator */
    public final /* synthetic */ Iterator listIterator() {
        return new ev(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p
    public final boolean m(int i7) {
        int i8;
        if (i7 == 0) {
            if (!this.f19253c) {
                return false;
            }
            this.f19253c = false;
            int[] iArr = this.f19251a;
            int i9 = this.f19254d;
            iArr[i9] = 0;
            int i10 = this.f19257g - 1;
            this.f19257g = i10;
            if (i9 > this.f19256f && i10 < this.f19255e / 4 && i9 > 16) {
                q(i9 >> 1);
            }
            return true;
        }
        int[] iArr2 = this.f19251a;
        int iE = this.f19252b & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i11 = iArr2[iE];
        if (i11 == 0) {
            return false;
        }
        if (i7 == i11) {
            s(iE);
            return true;
        }
        do {
            iE = (iE + 1) & this.f19252b;
            i8 = iArr2[iE];
            if (i8 == 0) {
                return false;
            }
        } while (i7 != i8);
        s(iE);
        return true;
    }

    public final int n() {
        return this.f19253c ? this.f19257g - 1 : this.f19257g;
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final ex clone() {
        try {
            ex exVar = (ex) super.clone();
            exVar.f19251a = (int[]) this.f19251a.clone();
            exVar.f19253c = this.f19253c;
            return exVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public final void p(int i7) {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(i7, this.f19258h);
        if (iA > this.f19254d) {
            q(iA);
        }
    }

    protected final void q(int i7) {
        int i8;
        int[] iArr = this.f19251a;
        int[] iArr2 = new int[i7 + 1];
        int i9 = this.f19254d;
        int iN = n();
        while (true) {
            int i10 = i7 - 1;
            if (iN == 0) {
                this.f19254d = i7;
                this.f19252b = i10;
                this.f19255e = com.google.android.libraries.navigation.internal.aew.e.d(i7, this.f19258h);
                this.f19251a = iArr2;
                return;
            }
            do {
                i9--;
                i8 = iArr[i9];
            } while (i8 == 0);
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(i8) & i10;
            if (iArr2[iE] != 0) {
                do {
                    iE = (iE + 1) & i10;
                } while (iArr2[iE] != 0);
            }
            iArr2[iE] = iArr[i9];
            iN--;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19257g;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new ew(this);
    }

    public ex(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("The expected number of elements must be nonnegative");
        }
        this.f19258h = 0.75f;
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(i7, 0.75f);
        this.f19254d = iA;
        this.f19256f = iA;
        this.f19252b = iA - 1;
        this.f19255e = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19251a = new int[iA + 1];
    }

    public ex(Collection collection) {
        this(collection.size());
        addAll(collection);
    }
}
