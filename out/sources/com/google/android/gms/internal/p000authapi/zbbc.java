package com.google.android.gms.internal.p000authapi;

import android.os.Build;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class zbbc {
    public static final int zba;

    static {
        zba = Build.VERSION.SDK_INT >= 31 ? NTLMConstants.FLAG_UNIDENTIFIED_8 : 0;
    }
}
