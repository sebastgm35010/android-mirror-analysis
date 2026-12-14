package kotlinx.coroutines.internal;

import kotlin.collections.ArraysKt___ArraysJvmKt;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f53059a = new Object[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53061c;

    private final void b() {
        Object[] objArr = this.f53059a;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        ArraysKt___ArraysJvmKt.k(objArr, objArr2, 0, this.f53060b, 0, 10, null);
        Object[] objArr3 = this.f53059a;
        int length2 = objArr3.length;
        int i7 = this.f53060b;
        ArraysKt___ArraysJvmKt.k(objArr3, objArr2, length2 - i7, 0, i7, 4, null);
        this.f53059a = objArr2;
        this.f53060b = 0;
        this.f53061c = length;
    }

    public final void a(Object obj) {
        Object[] objArr = this.f53059a;
        int i7 = this.f53061c;
        objArr[i7] = obj;
        int length = (objArr.length - 1) & (i7 + 1);
        this.f53061c = length;
        if (length == this.f53060b) {
            b();
        }
    }

    public final boolean c() {
        return this.f53060b == this.f53061c;
    }

    public final Object d() {
        int i7 = this.f53060b;
        if (i7 == this.f53061c) {
            return null;
        }
        Object[] objArr = this.f53059a;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f53060b = (i7 + 1) & (objArr.length - 1);
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
    }
}
