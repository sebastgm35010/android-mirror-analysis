package com.google.android.libraries.navigation.internal.nm;

import android.content.Context;
import android.os.StrictMode;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.google.android.libraries.navigation.environment.at;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f29330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinkedHashSet f29332c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f29333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f29334e;

    public b(String str) {
        this.f29331b = str;
    }

    public static synchronized b a() {
        try {
            if (f29330a == null) {
                f29330a = new b(b.class.getName());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f29330a;
    }

    private final void e() {
        File file = new File(this.f29334e);
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
        }
    }

    public final synchronized boolean b(Context context, Lifecycle lifecycle) {
        if (this.f29333d) {
            return false;
        }
        this.f29333d = true;
        String strValueOf = String.valueOf(context.getFilesDir());
        String str = this.f29331b;
        this.f29334e = strValueOf + "/" + File.separator + str;
        File file = new File(this.f29334e);
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        StrictMode.allowThreadDiskWrites();
        try {
            if (file.exists()) {
                Iterator it = this.f29332c.iterator();
                while (it.hasNext()) {
                    ((at) it.next()).a();
                }
                file.delete();
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            lifecycle.addObserver(this);
            if (lifecycle.getState().isAtLeast(Lifecycle.State.RESUMED)) {
                e();
            }
            return true;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    public final synchronized void c(at atVar) {
        this.f29332c.add(atVar);
    }

    public final synchronized void d(Context context) {
        b(context, ProcessLifecycleOwner.get().getLifecycle());
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final synchronized void onPause(LifecycleOwner lifecycleOwner) {
        String str = this.f29334e;
        if (str == null) {
            return;
        }
        File file = new File(str);
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        StrictMode.allowThreadDiskWrites();
        try {
            if (file.exists()) {
                file.delete();
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final synchronized void onResume(LifecycleOwner lifecycleOwner) {
        e();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
    }
}
