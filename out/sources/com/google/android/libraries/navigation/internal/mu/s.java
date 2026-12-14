package com.google.android.libraries.navigation.internal.mu;

import com.google.android.libraries.navigation.SubclassesAreGetClassed;
import com.google.android.libraries.navigation.internal.mk.cw;

/* JADX INFO: loaded from: classes4.dex */
@SubclassesAreGetClassed
public class s implements cw, az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mk.bd f29094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f29095b;

    protected s(boolean z6, Object[] objArr) {
        this.f29094a = new com.google.android.libraries.navigation.internal.mk.bd(getClass(), objArr);
        this.f29095b = z6;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof s) && this.f29094a.equals(((s) obj).f29094a);
    }

    @Override // com.google.android.libraries.navigation.internal.mu.az
    public final boolean f() {
        return this.f29095b;
    }

    public final int hashCode() {
        return this.f29094a.hashCode();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected s(Object[] objArr) {
        boolean z6 = false;
        for (Object obj : objArr) {
            if (bi.b(obj)) {
                z6 = true;
                break;
            }
        }
        this(z6, objArr);
    }
}
