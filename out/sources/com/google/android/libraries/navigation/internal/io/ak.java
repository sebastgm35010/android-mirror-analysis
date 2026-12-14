package com.google.android.libraries.navigation.internal.io;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import androidx.core.app.ActivityManagerCompat;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class ak implements ai, am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f26575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f26576b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f26577f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f26578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ConcurrentHashMap f26579d = new ConcurrentHashMap(ap.values().length);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f26580e;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f26575a = iAvailableProcessors;
        int i7 = iAvailableProcessors + iAvailableProcessors + (iAvailableProcessors / 2);
        f26577f = i7;
        f26576b = Math.max(4, Math.min(8, i7));
    }

    public ak(Context context, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f26578c = bVar;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY);
        ar.q(activityManager);
        this.f26580e = ActivityManagerCompat.isLowRamDevice(activityManager);
        ap.J = this;
        a(ap.UI_THREAD);
    }

    @Override // com.google.android.libraries.navigation.internal.io.ai
    public final Executor a(ap apVar) {
        Executor executorB = b(apVar, new aj(this));
        ar.q(executorB);
        return executorB;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object, java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.concurrent.Executor] */
    final Executor b(ap apVar, aj ajVar) {
        AbstractExecutorService adVar;
        Object objB;
        Executor executor;
        Looper looper;
        ar.a(apVar != ap.CURRENT);
        Executor executor2 = (Executor) this.f26579d.get(apVar);
        boolean z6 = executor2 instanceof ExecutorService;
        ?? r6 = executor2;
        if (z6) {
            boolean zIsShutdown = ((ExecutorService) executor2).isShutdown();
            r6 = executor2;
            if (zIsShutdown) {
                this.f26579d.remove(apVar, executor2);
                r6 = (Executor) this.f26579d.get(apVar);
            }
        }
        if (r6 == 0) {
            int iA = apVar.a();
            ar.k(iA > 0);
            ap apVarD = apVar.d();
            int i7 = apVar.L & 2;
            ak akVar = ajVar.f26574a;
            if (i7 != 0) {
                ar.k(iA == 1);
                if (apVar == ap.UI_THREAD) {
                    looper = Looper.getMainLooper();
                } else {
                    z zVar = new z(apVar);
                    zVar.start();
                    looper = zVar.getLooper();
                }
                adVar = new aa(looper, apVar, akVar.f26578c);
            } else {
                ap apVar2 = ap.SCHEDULER;
                if (apVar == apVar2) {
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(iA, new w(apVar2));
                    scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
                    objB = scheduledThreadPoolExecutor;
                } else if (apVarD != null) {
                    objB = ((b) akVar.a(apVarD)).b(apVar.M, iA, apVar);
                } else {
                    Executor executorB = akVar.b(apVar2, new aj(akVar));
                    ar.q(executorB);
                    adVar = new ad(apVar, akVar.f26578c, (ScheduledExecutorService) executorB);
                }
                r6 = objB;
                executor = (Executor) this.f26579d.putIfAbsent(apVar, r6);
                if (executor == null) {
                    r6.getClass();
                    r6.hashCode();
                    r6.shutdown();
                    return executor;
                }
                r6.getClass();
                r6.hashCode();
            }
            r6 = adVar;
            executor = (Executor) this.f26579d.putIfAbsent(apVar, r6);
            if (executor == null) {
                r6.getClass();
                r6.hashCode();
                r6.shutdown();
                return executor;
            }
            r6.getClass();
            r6.hashCode();
        }
        return r6;
    }
}
