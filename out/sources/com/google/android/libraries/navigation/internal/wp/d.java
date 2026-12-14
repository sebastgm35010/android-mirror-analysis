package com.google.android.libraries.navigation.internal.wp;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.RemoteException;
import android.os.StrictMode;
import androidx.annotation.GuardedBy;
import androidx.collection.ArrayMap;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("ConfigurationContentLoader.class")
    public static final Map f38823a = new ArrayMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f38824b = {"key", EasyDriveProp.VALUE};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ContentResolver f38825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri f38826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f38827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Map f38828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("this")
    public final List f38829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f38830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ContentObserver f38831i;

    public d(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        c cVar = new c(this);
        this.f38831i = cVar;
        this.f38827e = new Object();
        this.f38829g = new ArrayList();
        ar.q(contentResolver);
        ar.q(uri);
        this.f38825c = contentResolver;
        this.f38826d = uri;
        this.f38830h = runnable;
        contentResolver.registerContentObserver(uri, false, cVar);
    }

    static synchronized void b() {
        try {
            for (d dVar : f38823a.values()) {
                dVar.f38825c.unregisterContentObserver(dVar.f38831i);
            }
            f38823a.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.wp.i
    public final /* bridge */ /* synthetic */ Object a(String str) {
        Map mapEmptyMap;
        Map mapEmptyMap2 = this.f38828f;
        if (mapEmptyMap2 == null) {
            synchronized (this.f38827e) {
                mapEmptyMap2 = this.f38828f;
                if (mapEmptyMap2 == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            mapEmptyMap = (Map) g.a(new h() { // from class: com.google.android.libraries.navigation.internal.wp.b
                                @Override // com.google.android.libraries.navigation.internal.wp.h
                                public final Object a() {
                                    Map mapEmptyMap3;
                                    Map mapEmptyMap4;
                                    d dVar = this.f38821a;
                                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = dVar.f38825c.acquireUnstableContentProviderClient(dVar.f38826d);
                                    try {
                                        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                                            return Collections.emptyMap();
                                        }
                                        try {
                                            Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(dVar.f38826d, d.f38824b, null, null, null);
                                            try {
                                                if (cursorQuery == null) {
                                                    mapEmptyMap3 = Collections.emptyMap();
                                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                                    return mapEmptyMap3;
                                                }
                                                int count = cursorQuery.getCount();
                                                if (count == 0) {
                                                    mapEmptyMap4 = Collections.emptyMap();
                                                } else {
                                                    Map arrayMap = count <= 256 ? new ArrayMap(count) : new HashMap(count, 1.0f);
                                                    while (cursorQuery.moveToNext()) {
                                                        arrayMap.put(cursorQuery.getString(0), cursorQuery.getString(1));
                                                    }
                                                    if (cursorQuery.isAfterLast()) {
                                                        cursorQuery.close();
                                                        contentProviderClientAcquireUnstableContentProviderClient.release();
                                                        return arrayMap;
                                                    }
                                                    mapEmptyMap4 = Collections.emptyMap();
                                                }
                                                cursorQuery.close();
                                                contentProviderClientAcquireUnstableContentProviderClient.release();
                                                return mapEmptyMap4;
                                            } catch (Throwable th) {
                                                if (cursorQuery != null) {
                                                    try {
                                                        cursorQuery.close();
                                                    } catch (Throwable th2) {
                                                        th.addSuppressed(th2);
                                                    }
                                                }
                                                throw th;
                                            }
                                        } catch (RemoteException unused) {
                                            mapEmptyMap3 = Collections.emptyMap();
                                        }
                                    } catch (Throwable th3) {
                                        contentProviderClientAcquireUnstableContentProviderClient.release();
                                        throw th3;
                                    }
                                }
                            });
                        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                            mapEmptyMap = Collections.emptyMap();
                        }
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        this.f38828f = mapEmptyMap;
                        mapEmptyMap2 = mapEmptyMap;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th;
                    }
                }
            }
        }
        if (mapEmptyMap2 == null) {
            mapEmptyMap2 = Collections.emptyMap();
        }
        return (String) mapEmptyMap2.get(str);
    }
}
