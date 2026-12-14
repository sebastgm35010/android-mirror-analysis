package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class ha implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19917b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f19919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    fz f19920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ hc f19921f;

    public ha(hc hcVar) {
        this.f19921f = hcVar;
        this.f19916a = hcVar.f19932d;
        this.f19918c = hcVar.f19935g;
        this.f19919d = hcVar.f19931c;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        hc hcVar = this.f19921f;
        Object[] objArr = hcVar.f19929a;
        if (this.f19919d) {
            this.f19919d = false;
            int i7 = hcVar.f19932d;
            this.f19917b = i7;
            consumer.accept(objArr[i7]);
            this.f19918c--;
        }
        while (this.f19918c != 0) {
            int i8 = this.f19916a - 1;
            this.f19916a = i8;
            if (i8 < 0) {
                this.f19917b = Integer.MIN_VALUE;
                consumer.accept(this.f19920e.get((-i8) - 1));
                this.f19918c--;
            } else {
                Object obj = objArr[i8];
                if (obj != null) {
                    this.f19917b = i8;
                    consumer.accept(obj);
                    this.f19918c--;
                }
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19918c != 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i7;
        Object obj;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19918c--;
        if (this.f19919d) {
            this.f19919d = false;
            hc hcVar = this.f19921f;
            int i8 = hcVar.f19932d;
            this.f19917b = i8;
            return hcVar.f19929a[i8];
        }
        Object[] objArr = this.f19921f.f19929a;
        do {
            i7 = this.f19916a - 1;
            this.f19916a = i7;
            if (i7 < 0) {
                this.f19917b = Integer.MIN_VALUE;
                return this.f19920e.get((-i7) - 1);
            }
            obj = objArr[i7];
        } while (obj == null);
        this.f19917b = i7;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        Object obj;
        int i7 = this.f19917b;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        hc hcVar = this.f19921f;
        int i8 = hcVar.f19932d;
        if (i7 == i8) {
            hcVar.f19931c = false;
            hcVar.f19929a[i8] = null;
        } else {
            int i9 = this.f19916a;
            if (i9 < 0) {
                hcVar.remove(this.f19920e.set((-i9) - 1, null));
                this.f19917b = -1;
                return;
            }
            Object[] objArr = hcVar.f19929a;
            loop0: while (true) {
                int i10 = this.f19921f.f19930b & (i7 + 1);
                while (true) {
                    obj = objArr[i10];
                    if (obj != null) {
                        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                        int i11 = this.f19921f.f19930b;
                        int i12 = iE & i11;
                        if (i7 > i10) {
                            if (i7 >= i12 && i12 > i10) {
                                break;
                            } else {
                                i10 = (i10 + 1) & i11;
                            }
                        } else if (i7 >= i12 || i12 > i10) {
                            break;
                        } else {
                            i10 = (i10 + 1) & i11;
                        }
                    } else {
                        break loop0;
                    }
                }
                if (i10 < i7) {
                    if (this.f19920e == null) {
                        this.f19920e = new fz((byte[]) null);
                    }
                    this.f19920e.add(objArr[i10]);
                }
                objArr[i7] = obj;
                i7 = i10;
            }
            objArr[i7] = null;
        }
        this.f19921f.f19935g--;
        this.f19917b = -1;
    }
}
