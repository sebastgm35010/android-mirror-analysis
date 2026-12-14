package com.google.android.libraries.navigation.internal.lh;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.huawei.hms.framework.common.ExceptionCode;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f28308a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static r f28309b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f28310c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f28311d = new ThreadLocal();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadLocal f28312e = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f28313f = new e();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f28314g = new f();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static p f28315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f28316i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f28317j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Boolean f28318k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Context f28319l;

    public n(Context context) {
        this.f28319l = context;
    }

    public static p a(Context context) {
        p oVar;
        synchronized (n.class) {
            p pVar = f28315h;
            if (pVar != null) {
                return pVar;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    oVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    oVar = iInterfaceQueryLocalInterface instanceof p ? (p) iInterfaceQueryLocalInterface : new o(iBinder);
                }
                if (oVar != null) {
                    f28315h = oVar;
                    return oVar;
                }
            } catch (Exception e7) {
                e7.getMessage();
            }
            return null;
        }
    }

    public static boolean b(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f28318k)) {
            return true;
        }
        boolean z6 = false;
        if (f28318k == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", Build.VERSION.SDK_INT < 29 ? 0 : 268435456);
            if (com.google.android.libraries.navigation.internal.ku.i.f27874d.f(context, ExceptionCode.CRASH_EXCEPTION) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z6 = true;
            }
            f28318k = Boolean.valueOf(z6);
            if (z6 && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                f28317j = true;
            }
        }
        return z6;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0140 A[Catch: all -> 0x00cc, TRY_LEAVE, TryCatch #10 {all -> 0x00cc, blocks: (B:3:0x0002, B:59:0x00c1, B:61:0x00c7, B:68:0x00d4, B:98:0x0135, B:103:0x0140, B:118:0x016a, B:119:0x016d, B:114:0x0163, B:66:0x00d0, B:121:0x016f, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:57:0x00be, B:21:0x0049, B:45:0x00a0, B:48:0x00a3, B:55:0x00bb, B:58:0x00c0, B:56:0x00bc), top: B:137:0x0002, inners: #2, #9 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x016a A[Catch: all -> 0x00cc, TryCatch #10 {all -> 0x00cc, blocks: (B:3:0x0002, B:59:0x00c1, B:61:0x00c7, B:68:0x00d4, B:98:0x0135, B:103:0x0140, B:118:0x016a, B:119:0x016d, B:114:0x0163, B:66:0x00d0, B:121:0x016f, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:57:0x00be, B:21:0x0049, B:45:0x00a0, B:48:0x00a3, B:55:0x00bb, B:58:0x00c0, B:56:0x00bc), top: B:137:0x0002, inners: #2, #9 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00af A[Catch: all -> 0x0036, TryCatch #3 {, blocks: (B:9:0x0026, B:11:0x0032, B:52:0x00b8, B:16:0x003b, B:18:0x0042, B:20:0x0048, B:25:0x004e, B:27:0x0052, B:31:0x005c, B:33:0x0064, B:36:0x006b, B:43:0x0097, B:44:0x009f, B:39:0x0072, B:41:0x0078, B:42:0x0089, B:47:0x00a2, B:50:0x00a5, B:51:0x00af, B:17:0x003e), top: B:129:0x0026, inners: #7 }] */
    public static int c(Context context, boolean z6) {
        Throwable th;
        RemoteException e7;
        Cursor cursor;
        try {
            synchronized (n.class) {
                Boolean bool = f28308a;
                Cursor cursor2 = null;
                int iJ = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(h.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                            if (classLoader == ClassLoader.getSystemClassLoader()) {
                                bool = Boolean.FALSE;
                            } else {
                                if (classLoader == null) {
                                    if (!b(context)) {
                                        return 0;
                                    }
                                    if (f28317j) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iG = g(context, z6, true);
                                                String str = f28316i;
                                                if (str != null && !str.isEmpty()) {
                                                    ClassLoader classLoaderA = b.a();
                                                    if (classLoaderA == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            com.google.android.gms.dynamite.b.a();
                                                            String str2 = f28316i;
                                                            ba.j(str2);
                                                            classLoaderA = com.google.android.gms.dynamite.a.a(str2, ClassLoader.getSystemClassLoader());
                                                        } else {
                                                            String str3 = f28316i;
                                                            ba.j(str3);
                                                            classLoaderA = new c(str3, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    e(classLoaderA);
                                                    declaredField.set(null, classLoaderA);
                                                    f28308a = bool2;
                                                    return iG;
                                                }
                                                return iG;
                                            } catch (j unused) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                    com.google.android.libraries.navigation.internal.ld.c.a(context);
                                    throw th;
                                }
                                try {
                                    e(classLoader);
                                } catch (j unused2) {
                                }
                                bool = Boolean.TRUE;
                            }
                            f28308a = bool;
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused3) {
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return g(context, z6, false);
                    } catch (j e8) {
                        e8.getMessage();
                        return 0;
                    }
                }
                p pVarA = a(context);
                if (pVarA != null) {
                    try {
                        int iE = pVarA.e();
                        if (iE >= 3) {
                            g gVar = (g) f28311d.get();
                            if (gVar == null || (cursor = gVar.f28303a) == null) {
                                Cursor cursor3 = (Cursor) com.google.android.libraries.navigation.internal.lg.n.a(pVarA.k(new com.google.android.libraries.navigation.internal.lg.n(context), z6, ((Long) f28312e.get()).longValue()));
                                if (cursor3 != null) {
                                    try {
                                        if (cursor3.moveToFirst()) {
                                            int i7 = cursor3.getInt(0);
                                            cursor2 = (i7 <= 0 || !f(cursor3)) ? cursor3 : null;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            iJ = i7;
                                        } else if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    } catch (RemoteException e9) {
                                        e7 = e9;
                                        cursor2 = cursor3;
                                        try {
                                            e7.getMessage();
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        cursor2 = cursor3;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        throw th;
                                    }
                                } else if (cursor3 != null) {
                                    cursor3.close();
                                }
                            } else {
                                iJ = cursor.getInt(0);
                            }
                        } else {
                            iJ = iE == 2 ? pVarA.j(new com.google.android.libraries.navigation.internal.lg.n(context), z6) : pVarA.i(new com.google.android.libraries.navigation.internal.lg.n(context), z6);
                        }
                    } catch (RemoteException e10) {
                        e7 = e10;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                return iJ;
            }
        } catch (Throwable th5) {
            com.google.android.libraries.navigation.internal.ld.c.a(context);
            throw th5;
        }
    }

    private static void e(ClassLoader classLoader) throws j {
        r qVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                qVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                qVar = iInterfaceQueryLocalInterface instanceof r ? (r) iInterfaceQueryLocalInterface : new q(iBinder);
            }
            f28309b = qVar;
        } catch (ClassNotFoundException e7) {
            e = e7;
            throw new j("Failed to instantiate dynamite loader", e);
        } catch (IllegalAccessException e8) {
            e = e8;
            throw new j("Failed to instantiate dynamite loader", e);
        } catch (InstantiationException e9) {
            e = e9;
            throw new j("Failed to instantiate dynamite loader", e);
        } catch (NoSuchMethodException e10) {
            e = e10;
            throw new j("Failed to instantiate dynamite loader", e);
        } catch (InvocationTargetException e11) {
            e = e11;
            throw new j("Failed to instantiate dynamite loader", e);
        }
    }

    private static boolean f(Cursor cursor) {
        g gVar = (g) f28311d.get();
        if (gVar == null || gVar.f28303a != null) {
            return false;
        }
        gVar.f28303a = cursor;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0125 A[PHI: r1
  0x0125: PHI (r1v7 boolean) = (r1v6 boolean), (r1v9 boolean) binds: [B:58:0x00ee, B:75:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    private static int g(Context context, boolean z6, boolean z7) throws Throwable {
        MatrixCursor matrixCursor;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean z8 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z6 ? "api" : "api_force_staging").appendPath("com.google.android.gms.googlecertificates").appendQueryParameter("requestStartUptime", String.valueOf(((Long) f28312e.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z9 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i7 = 0; i7 < count; i7++) {
                                    if (!cursorQuery.moveToPosition(i7)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i8 = 0; i8 < columnCount; i8++) {
                                        int type = cursorQuery.getType(i8);
                                        if (type == 0) {
                                            objArr[i8] = null;
                                        } else if (type == 1) {
                                            objArr[i8] = Long.valueOf(cursorQuery.getLong(i8));
                                        } else if (type == 2) {
                                            objArr[i8] = Double.valueOf(cursorQuery.getDouble(i8));
                                        } else if (type == 3) {
                                            objArr[i8] = cursorQuery.getString(i8);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i8] = cursorQuery.getBlob(i8);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th) {
                                try {
                                    cursorQuery.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th3) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th3;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i9 = matrixCursor.getInt(0);
                            if (i9 > 0) {
                                synchronized (n.class) {
                                    try {
                                        f28316i = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f28310c = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (matrixCursor.getInt(columnIndex2) == 0) {
                                                z8 = false;
                                            }
                                            f28317j = z8;
                                            z9 = z8;
                                        }
                                    } catch (Throwable th4) {
                                        throw th4;
                                    }
                                }
                                matrixCursor2 = f(matrixCursor) ? null : matrixCursor;
                            }
                            if (z7 && z9) {
                                throw new j("forcing fallback to container DynamiteLoader impl");
                            }
                            if (matrixCursor2 != null) {
                                matrixCursor2.close();
                            }
                            return i9;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        if (e instanceof j) {
                            throw e;
                        }
                        throw new j("V2 version check failed: " + e.getMessage(), e);
                    } catch (Throwable th5) {
                        th = th5;
                        matrixCursor2 = matrixCursor;
                        if (matrixCursor2 != null) {
                            matrixCursor2.close();
                        }
                        throw th;
                    }
                }
                throw new j("Failed to connect to dynamite module ContentResolver.");
            } catch (Exception e8) {
                e = e8;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public final IBinder d() throws j {
        try {
            return (IBinder) this.f28319l.getClassLoader().loadClass("com.google.android.gms.common.GoogleCertificatesImpl").newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e7) {
            throw new j("Failed to instantiate module class: ".concat("com.google.android.gms.common.GoogleCertificatesImpl"), e7);
        }
    }
}
