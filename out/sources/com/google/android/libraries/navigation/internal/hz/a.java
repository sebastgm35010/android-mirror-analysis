package com.google.android.libraries.navigation.internal.hz;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f26144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f26145c;

    public a(int i7, int i8, int i9) {
        this.f26143a = i7;
        this.f26144b = i8;
        this.f26145c = i9;
    }

    @Override // com.google.android.libraries.navigation.internal.hz.b
    public final int a() {
        return this.f26143a;
    }

    @Override // com.google.android.libraries.navigation.internal.hz.b
    public final int b() {
        return this.f26144b;
    }

    @Override // com.google.android.libraries.navigation.internal.hz.b
    public final int c() {
        return this.f26145c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f26143a == bVar.a() && this.f26144b == bVar.b() && this.f26145c == bVar.c()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f26143a ^ 1000003) * 1000003) ^ this.f26144b) * 1000003) ^ this.f26145c;
    }
}
