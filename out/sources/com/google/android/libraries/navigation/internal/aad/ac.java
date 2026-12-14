package com.google.android.libraries.navigation.internal.aad;

/* JADX INFO: loaded from: classes4.dex */
public final class ac extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f6069a;

    public ac(int i7) {
        this.f6069a = i7;
    }

    @Override // java.lang.ThreadLocal
    protected final /* bridge */ /* synthetic */ Object initialValue() {
        return new float[this.f6069a];
    }
}
