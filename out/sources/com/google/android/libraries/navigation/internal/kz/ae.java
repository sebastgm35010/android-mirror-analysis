package com.google.android.libraries.navigation.internal.kz;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.StrictMode;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ae implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f28106a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28107b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public IBinder f28109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ac f28110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ComponentName f28111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ ag f28112g;

    public ae(ag agVar, ac acVar) {
        this.f28112g = agVar;
        this.f28110e = acVar;
    }

    public final boolean a(ServiceConnection serviceConnection) {
        return this.f28106a.containsKey(serviceConnection);
    }

    public final boolean b() {
        return this.f28106a.isEmpty();
    }

    public final void c(ServiceConnection serviceConnection, ServiceConnection serviceConnection2) {
        this.f28106a.put(serviceConnection, serviceConnection2);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009c A[Catch: all -> 0x004a, TryCatch #2 {all -> 0x004a, blocks: (B:5:0x001d, B:7:0x0028, B:8:0x0034, B:11:0x0046, B:23:0x005e, B:18:0x0052, B:19:0x0059, B:16:0x004e, B:17:0x0051, B:25:0x0069, B:26:0x0076, B:35:0x0094, B:36:0x0098, B:38:0x009c, B:39:0x00b3, B:40:0x00b6, B:29:0x007d, B:30:0x0081), top: B:52:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3 A[Catch: all -> 0x004a, TRY_LEAVE, TryCatch #2 {all -> 0x004a, blocks: (B:5:0x001d, B:7:0x0028, B:8:0x0034, B:11:0x0046, B:23:0x005e, B:18:0x0052, B:19:0x0059, B:16:0x004e, B:17:0x0051, B:25:0x0069, B:26:0x0076, B:35:0x0094, B:36:0x0098, B:38:0x009c, B:39:0x00b3, B:40:0x00b6, B:29:0x007d, B:30:0x0081), top: B:52:0x001d }] */
    public final void d() {
        boolean zBindService;
        Bundle bundleCall;
        this.f28107b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            Context context = this.f28112g.f28115g;
            ac acVar = this.f28110e;
            Intent intent = null;
            if (acVar.f28099e) {
                Bundle bundle = new Bundle();
                bundle.putString("serviceActionBundleKey", acVar.f28096b);
                try {
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(ac.f28095a);
                    if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                        throw new RemoteException("Failed to acquire ContentProviderClient");
                    }
                    try {
                        bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call("serviceIntentCall", null, bundle);
                        try {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                        } catch (RemoteException | IllegalArgumentException unused) {
                        }
                        if (bundleCall != null) {
                            intent = (Intent) bundleCall.getParcelable("serviceResponseIntentKey");
                        }
                    } catch (Throwable th) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th;
                    }
                } catch (RemoteException | IllegalArgumentException unused2) {
                    bundleCall = null;
                }
            }
            if (intent == null) {
                intent = new Intent(acVar.f28096b).setPackage(acVar.f28097c);
            }
            ComponentName component = intent.getComponent();
            if (component != null) {
                try {
                    zBindService = false;
                    if ((com.google.android.libraries.navigation.internal.lf.d.b(context).a(component.getPackageName(), 0).flags & 2097152) == 0) {
                    }
                } catch (PackageManager.NameNotFoundException unused3) {
                }
                this.f28108c = zBindService;
                if (zBindService) {
                    this.f28112g.f28116h.sendMessageDelayed(this.f28112g.f28116h.obtainMessage(1, this.f28110e), this.f28112g.f28118j);
                } else {
                    this.f28107b = 2;
                    try {
                        ag agVar = this.f28112g;
                        agVar.f28117i.a(agVar.f28115g, this);
                    } catch (IllegalArgumentException unused4) {
                    }
                }
                StrictMode.setVmPolicy(vmPolicy);
            }
            zBindService = context.bindService(intent, this, ad.f28101a);
            this.f28108c = zBindService;
            if (zBindService) {
                this.f28112g.f28116h.sendMessageDelayed(this.f28112g.f28116h.obtainMessage(1, this.f28110e), this.f28112g.f28118j);
            } else {
                this.f28107b = 2;
                ag agVar2 = this.f28112g;
                agVar2.f28117i.a(agVar2.f28115g, this);
            }
            StrictMode.setVmPolicy(vmPolicy);
        } catch (Throwable th2) {
            StrictMode.setVmPolicy(vmPolicy);
            throw th2;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f28112g.f28114f) {
            try {
                this.f28112g.f28116h.removeMessages(1, this.f28110e);
                this.f28109d = iBinder;
                this.f28111f = componentName;
                Iterator it = this.f28106a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f28107b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f28112g.f28114f) {
            try {
                this.f28112g.f28116h.removeMessages(1, this.f28110e);
                this.f28109d = null;
                this.f28111f = componentName;
                Iterator it = this.f28106a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f28107b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
