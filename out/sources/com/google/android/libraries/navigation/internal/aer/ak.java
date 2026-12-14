package com.google.android.libraries.navigation.internal.aer;

import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class ak {
    static {
        Charset.forName(C.ASCII_NAME);
        Logger logger = bo.f18369a;
    }

    public static void a(String str, com.google.android.libraries.navigation.internal.aeu.at atVar) {
        boolean z6 = false;
        if (!str.isEmpty() && str.charAt(0) == ':') {
            z6 = true;
        }
        new bm(str, z6, atVar);
    }
}
