package com.google.android.libraries.navigation.internal.lq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class cr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    private static Context f28465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static i f28466b;

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 4 */
    public static i a(Context context) throws com.google.android.libraries.navigation.internal.ku.af {
        com.google.android.libraries.navigation.internal.kz.ba.j(context);
        i iVar = f28466b;
        if (iVar != null) {
            return iVar;
        }
        com.google.android.libraries.navigation.internal.ku.ai.c();
        int iB = com.google.android.libraries.navigation.internal.ku.ai.b(context, 12451000);
        if (iB != 0) {
            throw new com.google.android.libraries.navigation.internal.ku.af(iB);
        }
        i iVar2 = (i) b(c.class);
        f28466b = iVar2;
        try {
            Context applicationContext = f28465a;
            if (applicationContext == null) {
                applicationContext = context.getApplicationContext();
                f28465a = applicationContext;
            }
            iVar2.g(new com.google.android.libraries.navigation.internal.lg.n(applicationContext.getResources()), 0);
            return f28466b;
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    private static Object b(Class cls) {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e7) {
            throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()), e7);
        } catch (InstantiationException e8) {
            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls.getName()), e8);
        }
    }
}
