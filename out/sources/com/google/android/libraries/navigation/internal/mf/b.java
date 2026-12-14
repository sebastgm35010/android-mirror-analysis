package com.google.android.libraries.navigation.internal.mf;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f28681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final an f28682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final an f28683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final an f28684d;

    public b(Context context, an anVar, an anVar2, an anVar3) {
        this.f28681a = context;
        this.f28683c = anVar;
        this.f28684d = anVar2;
        this.f28682b = anVar3;
    }

    @Override // com.google.android.libraries.navigation.internal.mf.e
    public final Context a() {
        return this.f28681a;
    }

    @Override // com.google.android.libraries.navigation.internal.mf.e
    public final an b() {
        return this.f28683c;
    }

    @Override // com.google.android.libraries.navigation.internal.mf.e
    public final an c() {
        return this.f28682b;
    }

    @Override // com.google.android.libraries.navigation.internal.mf.e
    public final an d() {
        return this.f28684d;
    }

    @Override // com.google.android.libraries.navigation.internal.mf.e
    public final void e() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f28681a.equals(eVar.a()) && this.f28683c.equals(eVar.b()) && this.f28684d.equals(eVar.d())) {
                eVar.e();
                if (this.f28682b.equals(eVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f28681a.hashCode() ^ 1000003) * 1000003) ^ 2040732332) * 1000003) ^ this.f28684d.hashCode()) * 1000003) ^ 1237) * 1000003) ^ this.f28682b.hashCode();
    }

    public final String toString() {
        an anVar = this.f28682b;
        an anVar2 = this.f28684d;
        an anVar3 = this.f28683c;
        return "CollectionBasisContext{context=" + String.valueOf(this.f28681a) + ", accountNames=" + String.valueOf(anVar3) + ", stacktrace=" + String.valueOf(anVar2) + ", googlerOverridesCheckbox=false, executor=" + String.valueOf(anVar) + "}";
    }
}
