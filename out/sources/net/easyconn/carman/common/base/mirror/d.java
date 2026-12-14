package net.easyconn.carman.common.base.mirror;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import java.lang.reflect.Constructor;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static DialogContainer f54484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static DialogContainer f54485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ToastContainer f54486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ToastContainer f54487d;

    public static MirrorDialog a(Class cls) {
        return e(f54485b, cls);
    }

    public static MirrorToast b(Class cls) {
        return j(f54487d, cls);
    }

    public static MirrorDialog c(Context context, Class cls) {
        DialogContainer dialogContainer;
        if ((context instanceof Activity) || (dialogContainer = f54485b) == null) {
            dialogContainer = f54484a;
        }
        return e(dialogContainer, cls);
    }

    public static MirrorDialog d(Class cls) {
        return c(null, cls);
    }

    private static MirrorDialog e(DialogContainer dialogContainer, Class cls) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            L.e("MirrorLayerFactory", new net.easyconn.carman.common.dialog.d("create must on thread main"));
            return null;
        }
        if (dialogContainer == null) {
            L.e("MirrorLayerFactory", new NullPointerException("dialogContainer null"));
            return null;
        }
        try {
            L.ps("MirrorLayerFactory", "createDialog() container: " + dialogContainer + " class:" + cls);
            Constructor declaredConstructor = cls.getDeclaredConstructor(DialogContainer.class);
            declaredConstructor.setAccessible(true);
            return (MirrorDialog) declaredConstructor.newInstance(dialogContainer);
        } catch (Throwable th) {
            L.e("MirrorLayerFactory", th);
            return null;
        }
    }

    public static MirrorDialog f(Class cls) {
        return e(f54484a, cls);
    }

    public static MirrorToast g(Class cls) {
        return j(f54486c, cls);
    }

    public static MirrorToast h(Context context, Class cls) {
        ToastContainer toastContainer;
        if ((context instanceof Activity) || (toastContainer = f54487d) == null) {
            toastContainer = f54486c;
        }
        return j(toastContainer, cls);
    }

    public static MirrorToast i(Class cls) {
        return h(null, cls);
    }

    private static MirrorToast j(ToastContainer toastContainer, Class cls) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            L.e("MirrorLayerFactory", new net.easyconn.carman.common.dialog.d("create must on thread main"));
            return null;
        }
        if (toastContainer == null) {
            L.e("MirrorLayerFactory", new NullPointerException("toastContainer null"));
            return null;
        }
        try {
            L.p("MirrorLayerFactory", "createToast() container: " + toastContainer + " class:" + cls);
            Constructor constructor = cls.getConstructor(ToastContainer.class);
            constructor.setAccessible(true);
            return (MirrorToast) constructor.newInstance(toastContainer);
        } catch (Throwable th) {
            L.e("MirrorLayerFactory", th);
            return null;
        }
    }

    public static void k() {
        DialogContainer dialogContainer = f54485b;
        if (dialogContainer != null) {
            dialogContainer.dismissAll();
            f54485b = null;
        }
        ToastContainer toastContainer = f54487d;
        if (toastContainer != null) {
            toastContainer.dismiss();
            f54487d = null;
        }
    }

    public static void l(Context context) {
        DialogContainer dialogContainer = context instanceof Activity ? f54484a : f54485b;
        if (dialogContainer != null) {
            dialogContainer.dismissAll();
        }
    }

    public static void m(DialogContainer dialogContainer) {
        L.ps("MirrorLayerFactory", "setCarDialogContainer: " + dialogContainer);
        f54485b = dialogContainer;
    }

    public static void n(ToastContainer toastContainer) {
        f54487d = toastContainer;
    }

    public static void o(DialogContainer dialogContainer) {
        f54484a = dialogContainer;
    }

    public static void p(ToastContainer toastContainer) {
        L.ps("MirrorLayerFactory", "setPhoneToastContainer: " + toastContainer);
        f54486c = toastContainer;
    }
}
