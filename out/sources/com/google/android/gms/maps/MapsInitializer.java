package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.lq.cr;

/* JADX INFO: loaded from: classes3.dex */
public final class MapsInitializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f3288a = false;

    public enum Renderer {
        LEGACY,
        LATEST
    }

    private MapsInitializer() {
    }

    public static void a(com.google.android.libraries.navigation.internal.lq.i iVar) {
        try {
            CameraUpdateFactory.f3257a = iVar.a();
            com.google.android.libraries.navigation.internal.lr.b bVarF = iVar.f();
            if (BitmapDescriptorFactory.f3455a != null) {
                return;
            }
            BitmapDescriptorFactory.f3455a = bVarF;
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public static synchronized int initialize(Context context) {
        com.google.android.libraries.navigation.internal.kz.ba.k(context, "Context is null");
        if (f3288a) {
            return 0;
        }
        try {
            a(cr.a(context));
            f3288a = true;
            return 0;
        } catch (com.google.android.libraries.navigation.internal.ku.af e7) {
            return e7.f27850a;
        }
    }

    public static synchronized int initialize(Context context, @Nullable Renderer renderer, @Nullable OnMapsSdkInitializedCallback onMapsSdkInitializedCallback) {
        int iInitialize;
        com.google.android.libraries.navigation.internal.kz.ba.k(context, "Context is null");
        iInitialize = initialize(context);
        if (onMapsSdkInitializedCallback != null) {
            onMapsSdkInitializedCallback.onMapsSdkInitialized(Renderer.LATEST);
        }
        return iInitialize;
    }
}
