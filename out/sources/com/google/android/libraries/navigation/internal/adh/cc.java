package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class cc extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15145a;

    public cc(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    final void a() {
        this.f15145a = true;
    }

    public cc(String str) {
        super(str);
    }
}
