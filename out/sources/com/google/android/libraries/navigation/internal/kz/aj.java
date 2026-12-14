package com.google.android.libraries.navigation.internal.kz;

import android.util.SparseIntArray;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseIntArray f28127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ku.i f28128b;

    public aj() {
        this(com.google.android.libraries.navigation.internal.ku.h.f27870a);
    }

    public final void a() {
        synchronized (this.f28127a) {
            this.f28127a.clear();
        }
    }

    public final int b(int i7) {
        int i8;
        synchronized (this.f28127a) {
            i8 = this.f28127a.get(i7, -1);
        }
        return i8;
    }

    public aj(@NonNull com.google.android.libraries.navigation.internal.ku.i iVar) {
        this.f28127a = new SparseIntArray();
        ba.j(iVar);
        this.f28128b = iVar;
    }
}
