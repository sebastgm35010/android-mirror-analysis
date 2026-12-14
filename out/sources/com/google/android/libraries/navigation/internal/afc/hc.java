package com.google.android.libraries.navigation.internal.afc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collector;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class hc extends u implements Serializable, Cloneable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f19928i = 0;
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient Object[] f19929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient int f19930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient boolean f19931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient int f19932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final transient int f19934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final float f19936h;

    static {
        Collector.of(new Supplier() { // from class: com.google.android.libraries.navigation.internal.afc.gz
            @Override // java.util.function.Supplier
            public final Object get() {
                return new hc();
            }
        }, new BiConsumer() { // from class: com.google.android.libraries.navigation.internal.afc.gx
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((hc) obj).add(obj2);
            }
        }, new BinaryOperator() { // from class: com.google.android.libraries.navigation.internal.afc.gy
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                hc hcVar = (hc) obj;
                int i7 = hc.f19928i;
                hcVar.addAll((hc) obj2);
                return hcVar;
            }
        }, Collector.Characteristics.UNORDERED);
    }

    public hc() {
        this(16, null);
    }

    private final void f(int i7) {
        Object obj;
        this.f19935g--;
        Object[] objArr = this.f19929a;
        loop0: while (true) {
            int i8 = (i7 + 1) & this.f19930b;
            while (true) {
                obj = objArr[i8];
                if (obj != null) {
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                    int i9 = this.f19930b;
                    int i10 = iE & i9;
                    if (i7 > i8) {
                        if (i7 >= i10 && i10 > i8) {
                            break;
                        } else {
                            i8 = (i8 + 1) & i9;
                        }
                    } else if (i7 >= i10 || i10 > i8) {
                        break;
                    } else {
                        i8 = (i8 + 1) & i9;
                    }
                } else {
                    break loop0;
                }
            }
            objArr[i7] = obj;
            i7 = i8;
        }
        objArr[i7] = null;
        int i11 = this.f19932d;
        if (i11 <= this.f19934f || this.f19935g >= this.f19933e / 4 || i11 <= 16) {
            return;
        }
        e(i11 >> 1);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int iE;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19935g, this.f19936h);
        this.f19932d = iA;
        this.f19933e = com.google.android.libraries.navigation.internal.aew.e.d(iA, this.f19936h);
        this.f19930b = iA - 1;
        Object[] objArr = new Object[iA + 1];
        this.f19929a = objArr;
        int i7 = this.f19935g;
        while (true) {
            int i8 = i7 - 1;
            if (i7 == 0) {
                return;
            }
            Object object = objectInputStream.readObject();
            if (object == null) {
                iE = this.f19932d;
                this.f19931c = true;
            } else {
                iE = com.google.android.libraries.navigation.internal.aew.e.e(object.hashCode()) & this.f19930b;
                if (objArr[iE] != null) {
                    do {
                        iE = (iE + 1) & this.f19930b;
                    } while (objArr[iE] != null);
                }
            }
            objArr[iE] = object;
            i7 = i8;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        ha haVar = new ha(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19935g; i7 != 0; i7--) {
            objectOutputStream.writeObject(haVar.next());
        }
    }

    public final int a() {
        return this.f19931c ? this.f19935g - 1 : this.f19935g;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Object obj2;
        if (obj != null) {
            Object[] objArr = this.f19929a;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19930b;
            Object obj3 = objArr[iE];
            if (obj3 != null) {
                if (!obj3.equals(obj)) {
                    do {
                        iE = (iE + 1) & this.f19930b;
                        obj2 = objArr[iE];
                        if (obj2 != null) {
                        }
                    } while (!obj2.equals(obj));
                }
                return false;
            }
            objArr[iE] = obj;
        } else {
            if (this.f19931c) {
                return false;
            }
            this.f19931c = true;
        }
        int i7 = this.f19935g;
        this.f19935g = i7 + 1;
        if (i7 >= this.f19933e) {
            e(com.google.android.libraries.navigation.internal.aew.e.a(i7 + 2, this.f19936h));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        if (this.f19936h <= 0.5d) {
            int iA = com.google.android.libraries.navigation.internal.aew.e.a(collection.size(), this.f19936h);
            if (iA > this.f19932d) {
                e(iA);
            }
        } else {
            int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19935g + collection.size()) / this.f19936h))));
            if (iMin > this.f19932d) {
                e(iMin);
            }
        }
        return super.addAll(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: b */
    public final gi iterator() {
        return new ha(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new hb(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f19935g == 0) {
            return;
        }
        this.f19935g = 0;
        this.f19931c = false;
        Arrays.fill(this.f19929a, (Object) null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f19931c;
        }
        Object[] objArr = this.f19929a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19930b;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (!obj.equals(obj3)) {
            do {
                iE = (iE + 1) & this.f19930b;
                obj2 = objArr[iE];
                if (obj2 == null) {
                    return false;
                }
            } while (!obj.equals(obj2));
        }
        return true;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final hc clone() {
        try {
            hc hcVar = (hc) super.clone();
            hcVar.f19929a = (Object[]) this.f19929a.clone();
            hcVar.f19931c = this.f19931c;
            return hcVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    protected final void e(int i7) {
        Object obj;
        Object[] objArr = this.f19929a;
        Object[] objArr2 = new Object[i7 + 1];
        int i8 = this.f19932d;
        int iA = a();
        while (true) {
            int i9 = i7 - 1;
            if (iA == 0) {
                this.f19932d = i7;
                this.f19930b = i9;
                this.f19933e = com.google.android.libraries.navigation.internal.aew.e.d(i7, this.f19936h);
                this.f19929a = objArr2;
                return;
            }
            do {
                i8--;
                obj = objArr[i8];
            } while (obj == null);
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & i9;
            if (objArr2[iE] != null) {
                do {
                    iE = (iE + 1) & i9;
                } while (objArr2[iE] != null);
            }
            objArr2[iE] = objArr[i8];
            iA--;
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        if (this.f19931c) {
            consumer.accept(this.f19929a[this.f19932d]);
        }
        Object[] objArr = this.f19929a;
        int i7 = this.f19932d;
        while (i7 != 0) {
            i7--;
            Object obj = objArr[i7];
            if (obj != null) {
                consumer.accept(obj);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, java.util.Collection, java.util.Set
    public final int hashCode() {
        Object obj;
        int iHashCode = 0;
        int i7 = 0;
        for (int iA = a(); iA != 0; iA--) {
            do {
                obj = this.f19929a[i7];
                i7++;
            } while (obj == null);
            if (this != obj) {
                iHashCode += obj.hashCode();
            }
        }
        return iHashCode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f19935g == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new ha(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Object obj2;
        if (obj == null) {
            if (!this.f19931c) {
                return false;
            }
            this.f19931c = false;
            Object[] objArr = this.f19929a;
            int i7 = this.f19932d;
            objArr[i7] = null;
            int i8 = this.f19935g - 1;
            this.f19935g = i8;
            if (i7 > this.f19934f && i8 < this.f19933e / 4 && i7 > 16) {
                e(i7 >> 1);
            }
            return true;
        }
        Object[] objArr2 = this.f19929a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19930b;
        Object obj3 = objArr2[iE];
        if (obj3 == null) {
            return false;
        }
        if (obj.equals(obj3)) {
            f(iE);
            return true;
        }
        do {
            iE = (iE + 1) & this.f19930b;
            obj2 = objArr2[iE];
            if (obj2 == null) {
                return false;
            }
        } while (!obj.equals(obj2));
        f(iE);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19935g;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Spliterator spliterator() {
        return new hb(this);
    }

    public hc(int i7) {
        this(i7, null);
    }

    public hc(int i7, byte[] bArr) {
        if (i7 >= 0) {
            this.f19936h = 0.75f;
            int iA = com.google.android.libraries.navigation.internal.aew.e.a(i7, 0.75f);
            this.f19932d = iA;
            this.f19934f = iA;
            this.f19930b = iA - 1;
            this.f19933e = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
            this.f19929a = new Object[iA + 1];
            return;
        }
        throw new IllegalArgumentException("The expected number of elements must be nonnegative");
    }
}
