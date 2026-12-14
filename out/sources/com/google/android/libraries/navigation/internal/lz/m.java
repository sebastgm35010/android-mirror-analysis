package com.google.android.libraries.navigation.internal.lz;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f28653a = new AtomicBoolean();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    @GuardedBy("this")
    private HashMap f28658f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("this")
    private final HashMap f28659g = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public final HashMap f28654b = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public final HashMap f28655c = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @GuardedBy("this")
    private final HashMap f28660h = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    @GuardedBy("this")
    public Object f28656d = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @GuardedBy("this")
    private boolean f28661i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @GuardedBy("this")
    private final String[] f28662j = new String[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f28657e = new j();

    public static final void d(@Nullable ContentResolver contentResolver) {
        if (contentResolver == null) {
            throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
    }

    @GuardedBy("this")
    public static final Object e(Map map, String str, Object obj) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj2 = map.get(str);
        return obj2 != null ? obj2 : obj;
    }

    @Override // com.google.android.libraries.navigation.internal.lz.e
    @Nullable
    public final String a(@Nullable ContentResolver contentResolver, String str) {
        String string;
        d(contentResolver);
        synchronized (this) {
            try {
                b(contentResolver);
                Object obj = this.f28656d;
                String str2 = null;
                if (this.f28658f.containsKey(str)) {
                    String str3 = (String) this.f28658f.get(str);
                    if (str3 != null) {
                        str2 = str3;
                    }
                    return str2;
                }
                try {
                    Uri uri = d.f28648a;
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                    try {
                        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                            throw new l("Unable to acquire ContentProviderClient");
                        }
                        try {
                            Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, new String[]{str}, null);
                            try {
                                if (cursorQuery == null) {
                                    throw new l("ContentProvider query returned null cursor");
                                }
                                if (cursorQuery.moveToFirst()) {
                                    string = cursorQuery.getString(1);
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                } else {
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                    string = null;
                                }
                                if (string != null && string.equals(null)) {
                                    string = null;
                                }
                                synchronized (this) {
                                    try {
                                        if (obj == this.f28656d) {
                                            this.f28658f.put(str, string);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (string != null) {
                                    return string;
                                }
                                return null;
                            } catch (Throwable th2) {
                                if (cursorQuery != null) {
                                    try {
                                        cursorQuery.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                }
                                throw th2;
                            }
                        } catch (RemoteException e7) {
                            throw new l(e7);
                        }
                    } catch (Throwable th4) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th4;
                    }
                } catch (l unused) {
                    return null;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    @GuardedBy("this")
    public final void b(ContentResolver contentResolver) {
        if (this.f28658f == null) {
            this.f28653a.set(false);
            this.f28658f = new HashMap(16, 1.0f);
            this.f28656d = new Object();
            contentResolver.registerContentObserver(d.f28648a, true, new i(this));
            return;
        }
        if (this.f28653a.getAndSet(false)) {
            this.f28658f.clear();
            this.f28659g.clear();
            this.f28654b.clear();
            this.f28655c.clear();
            this.f28660h.clear();
            this.f28656d = new Object();
            this.f28661i = false;
        }
    }

    @GuardedBy("this")
    public final void c(Object obj, Map map, String str, Object obj2) {
        if (obj == this.f28656d) {
            map.put(str, obj2);
            this.f28658f.remove(str);
        }
    }
}
