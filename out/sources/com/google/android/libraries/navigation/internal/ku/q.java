package com.google.android.libraries.navigation.internal.ku;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
abstract class q extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final WeakReference f27880a = new WeakReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference f27881b;

    public q(byte[] bArr) {
        super(bArr);
        this.f27881b = f27880a;
    }

    protected abstract byte[] a();

    @Override // com.google.android.libraries.navigation.internal.ku.o
    public final byte[] e() {
        byte[] bArrA;
        synchronized (this) {
            try {
                bArrA = (byte[]) this.f27881b.get();
                if (bArrA == null) {
                    bArrA = a();
                    this.f27881b = new WeakReference(bArrA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrA;
    }
}
