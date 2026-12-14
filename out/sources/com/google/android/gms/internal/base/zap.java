package com.google.android.gms.internal.base;

import android.os.Build;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class zap {
    public static final int zaa;

    static {
        zaa = Build.VERSION.SDK_INT >= 31 ? NTLMConstants.FLAG_UNIDENTIFIED_8 : 0;
    }
}
