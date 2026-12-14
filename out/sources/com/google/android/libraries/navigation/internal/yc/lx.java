package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
public final class lx extends fu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lx f40159a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object[] f40160e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient Object[] f40161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f40162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient Object[] f40163d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient int f40164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient int f40165g;

    static {
        Object[] objArr = new Object[0];
        f40160e = objArr;
        f40159a = new lx(objArr, 0, objArr, 0, 0);
    }

    public lx(Object[] objArr, int i7, Object[] objArr2, int i8, int i9) {
        this.f40161b = objArr;
        this.f40162c = i7;
        this.f40163d = objArr2;
        this.f40164f = i8;
        this.f40165g = i9;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final int a(Object[] objArr, int i7) {
        System.arraycopy(this.f40161b, 0, objArr, i7, this.f40165g);
        return i7 + this.f40165g;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final int b() {
        return this.f40165g;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final int c() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f40163d;
            if (objArr.length != 0) {
                int iB = ed.b(obj);
                while (true) {
                    int i7 = iB & this.f40164f;
                    Object obj2 = objArr[i7];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iB = i7 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: e */
    public final nj listIterator() {
        return d().iterator();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final Object[] g() {
        return this.f40161b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f40162c;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu
    public final boolean i() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu
    public final er k() {
        return er.l(this.f40161b, this.f40165g);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f40165g;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
