package com.google.android.libraries.navigation.internal.wp;

import android.os.Binder;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g {
    public static Object a(h hVar) {
        try {
            return hVar.a();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return hVar.a();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }
}
