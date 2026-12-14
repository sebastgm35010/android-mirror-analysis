package com.carbit.carboxcore.core;

import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.shadowhook.ShadowHookeer;

/* JADX INFO: loaded from: classes.dex */
public class CarBoxNativeCore {
    static {
        System.loadLibrary("carbitcarbox");
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m834O8oO888(int i7) {
        ShadowHookeer.init(new ShadowHookeer.ConfigBuilder().setMode(ShadowHookeer.Mode.UNIQUE).setDebuggable(false).build());
        init(i7);
        ByteHook.init();
    }

    public static native void addIORedirectRule(String str, String str2, String str3, int i7);

    public static native void enableIORedirect();

    private static native void init(int i7);
}
