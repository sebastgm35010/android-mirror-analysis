package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class ag extends IOException {
    private static final long serialVersionUID = -6947486886997889499L;

    ag() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    public ag(String str, Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.valueOf(str)), th);
    }

    public ag(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
