package com.google.android.libraries.navigation.internal.lk;

import android.os.Build;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f28332a;

    static {
        f28332a = Build.VERSION.SDK_INT >= 31 ? NTLMConstants.FLAG_UNIDENTIFIED_8 : 0;
    }
}
