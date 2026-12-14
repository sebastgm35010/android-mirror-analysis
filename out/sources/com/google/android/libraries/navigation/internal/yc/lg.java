package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class lg extends kr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f40124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f40125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ lh f40126c;

    public lg(lh lhVar, int i7) {
        this.f40126c = lhVar;
        this.f40124a = lhVar.f40127a[i7];
        this.f40125b = i7;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    @Override // com.google.android.libraries.navigation.internal.yc.kp
    public final int a() {
        int i7 = this.f40125b;
        if (i7 != -1) {
            lh lhVar = this.f40126c;
            if (i7 >= lhVar.f40129c || !com.google.android.libraries.navigation.internal.ya.am.a(this.f40124a, lhVar.f40127a[i7])) {
                this.f40125b = this.f40126c.e(this.f40124a);
            }
        } else {
            this.f40125b = this.f40126c.e(this.f40124a);
        }
        int i8 = this.f40125b;
        if (i8 == -1) {
            return 0;
        }
        return this.f40126c.f40128b[i8];
    }

    @Override // com.google.android.libraries.navigation.internal.yc.kp
    public final Object b() {
        return this.f40124a;
    }
}
