package net.easyconn.carman.utils;

import android.app.Application;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes8.dex */
public class ReflectUtil {
    private static final String TAG = "ReflectUtil";

    public static void ecMirrorProjectionSuccess() {
        try {
            Method declaredMethod = q2.h0.class.getDeclaredMethod("l0", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(q2.h0.F(), new Object[0]);
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    public static void ecPXCConnected() {
        try {
            Method declaredMethod = q2.h0.class.getDeclaredMethod("m0", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(q2.h0.F(), new Object[0]);
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    public static void ecPXCDisconnected() {
        try {
            Method declaredMethod = q2.h0.class.getDeclaredMethod("n0", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(q2.h0.F(), new Object[0]);
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    public static void ecPreInit(Application application, String str, String str2, m2.i iVar) {
        try {
            Method declaredMethod = q2.h0.class.getDeclaredMethod("w0", Application.class, String.class, String.class, m2.i.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(q2.h0.F(), application, str, str2, iVar);
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    public static void ecStartPXCByAccessory() {
        try {
            Method declaredMethod = q2.h0.class.getDeclaredMethod("O0", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(q2.h0.F(), new Object[0]);
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    public static void ecVirtualProjectionSuccess() {
        try {
            Method declaredMethod = q2.h0.class.getDeclaredMethod("t0", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(q2.h0.F(), new Object[0]);
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    public static void onEasyConnect() {
        try {
            Method declaredMethod = q2.h0.class.getDeclaredMethod("i0", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(q2.h0.F(), new Object[0]);
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    public static void onEasyDisconnect() {
        try {
            Method declaredMethod = q2.h0.class.getDeclaredMethod("j0", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(q2.h0.F(), new Object[0]);
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    public static void onReceiveBluetoothIsConnected(boolean z6) {
        r2.e eVarY = q2.h0.y();
        L.d(TAG, "onReceiveBluetoothIsConnected() isConnect=" + z6 + " ,bluetoothConnectManager:" + eVarY);
        if (eVarY instanceof r2.d) {
            ((r2.d) eVarY).i(z6);
        }
    }

    public static void onReceiveCustomProtocol(int i7, @NonNull byte[] bArr) {
        s2.b bVarZ = q2.h0.z();
        if (bVarZ instanceof s2.a) {
            ((s2.a) bVarZ).a(i7, bArr);
        }
    }

    public static void onReceiveHuid(String str) {
        try {
            Method declaredMethod = q2.h0.class.getDeclaredMethod("q0", String.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(q2.h0.F(), str);
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    public static void onReceiveRequestBluetoothEnable(String str) {
        r2.e eVarY = q2.h0.y();
        L.d(TAG, "onReceiveRequestBluetoothEnable() bluetoothConnectManager:" + eVarY);
        if (eVarY instanceof r2.d) {
            ((r2.d) eVarY).d(str);
        }
    }

    public static void onReceiveRequestBluetoothPermission(String str) {
        r2.e eVarY = q2.h0.y();
        L.d(TAG, "onReceiveRequestBluetoothPermission() bluetoothConnectManager:" + eVarY);
        if (eVarY instanceof r2.d) {
            ((r2.d) eVarY).e(str);
        }
    }

    public static void onUpdateLockTimerWhenScreenOff() {
        try {
            Method declaredMethod = q2.h0.class.getDeclaredMethod("Q0", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(q2.h0.F(), new Object[0]);
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    public static void ecPreInit(Application application, String str, String str2, String str3, m2.b bVar) {
        try {
            Method declaredMethod = q2.h0.class.getDeclaredMethod("v0", Application.class, String.class, String.class, String.class, m2.b.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(q2.h0.F(), application, str, str2, str3, bVar);
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }
}
