package com.google.android.libraries.navigation.internal.yr;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends Exception {
    private static final long serialVersionUID = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Exception exc) {
        super(exc);
        ar.q(exc);
    }

    @Override // java.lang.Throwable
    public final /* bridge */ /* synthetic */ Throwable getCause() {
        Throwable cause = super.getCause();
        Objects.requireNonNull(cause);
        return (Exception) cause;
    }
}
