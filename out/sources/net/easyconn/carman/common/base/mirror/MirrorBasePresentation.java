package net.easyconn.carman.common.base.mirror;

import android.app.Presentation;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MirrorBasePresentation extends Presentation implements LifecycleOwner {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static String f54465g0 = "DEFAULT";

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected static int f54466h0 = -1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    protected static int f54467i0 = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f54468b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private LifecycleRegistry f54469f0;

    public MirrorBasePresentation(Context context, Display display, int i7) {
        super(context, display, i7);
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.easyconn.carman.common.base.mirror.w
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f54541b.h(dialogInterface);
            }
        });
    }

    protected static JSONObject e(DisplayMetrics displayMetrics) {
        JSONObject jSONObject = new JSONObject();
        try {
            Field[] declaredFields = displayMetrics.getClass().getDeclaredFields();
            if (declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    if (!Modifier.isStatic(field.getModifiers())) {
                        field.setAccessible(true);
                        jSONObject.put(field.getName(), field.get(displayMetrics));
                    }
                }
            }
        } catch (IllegalAccessException e7) {
            L.e("MirrorBasePresentation", e7);
        } catch (JSONException e8) {
            L.e("MirrorBasePresentation", e8);
        }
        return jSONObject;
    }

    public static int g() {
        return f54466h0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(DialogInterface dialogInterface) {
        k();
    }

    public static void m() {
        L.d("MirrorBasePresentation", "resetLaunchBluetoothDialogPage() sDialogPage: " + f54467i0);
        if (f54467i0 == 1) {
            f54467i0 = -1;
        }
    }

    public static void n() {
        L.d("MirrorBasePresentation", "resetLaunchLayerPage()");
        f54466h0 = -2;
    }

    public static void o(int i7) {
        L.d("MirrorBasePresentation", "setLaunchDialogPage() page:" + i7);
        f54467i0 = i7;
    }

    public static void p(int i7) {
        L.d("MirrorBasePresentation", "setLaunchLayerPage() page:" + i7);
        f54466h0 = i7;
    }

    public abstract String b();

    public MirrorDialog c() {
        return null;
    }

    public int d() {
        return this.f54468b;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
            L.d(b(), "dismiss() --- >>>");
            l();
        } catch (Throwable th) {
            L.e(b(), th);
        }
    }

    public abstract View f();

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.f54469f0;
    }

    public void i() {
    }

    public void j() {
    }

    public void k() {
        L.d(b(), "onShow() --- >>>");
    }

    public void l() {
        L.d(b(), "release() --- >>>");
        setOnShowListener(null);
        setOnDismissListener(null);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f54469f0 = lifecycleRegistry;
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @Override // android.app.Presentation, android.app.Dialog
    protected void onStart() {
        super.onStart();
        ViewTreeLifecycleOwner.set(getWindow().getDecorView(), this);
        LifecycleRegistry lifecycleRegistry = this.f54469f0;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
        }
    }

    @Override // android.app.Presentation, android.app.Dialog
    protected void onStop() {
        LifecycleRegistry lifecycleRegistry = this.f54469f0;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            this.f54469f0.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        }
        try {
            super.onStop();
        } catch (Exception e7) {
            L.e(b(), "e = " + e7);
        }
    }

    public boolean q(int i7) {
        return false;
    }

    public boolean r(int i7) {
        return false;
    }

    @Override // android.app.Presentation, android.app.Dialog
    public void show() {
        super.show();
        L.d(b(), "show() --- >>>");
    }

    public String toString() {
        return "MirrorBasePresentation{displayId=" + this.f54468b + '}';
    }
}
