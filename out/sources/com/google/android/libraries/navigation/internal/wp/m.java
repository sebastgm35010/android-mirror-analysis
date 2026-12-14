package com.google.android.libraries.navigation.internal.wp;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import androidx.collection.SimpleArrayMap;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.ya.an;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile an f38838a;

    private m() {
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0019, B:20:0x0036, B:73:0x011a, B:15:0x0025, B:17:0x002d, B:21:0x003a, B:23:0x0040, B:25:0x0046, B:26:0x004a, B:72:0x0117, B:74:0x011e, B:75:0x0121, B:76:0x0122, B:27:0x004e, B:29:0x0052, B:30:0x005f, B:32:0x0065, B:37:0x0072, B:39:0x0078, B:40:0x007c, B:59:0x00fc, B:60:0x00ff, B:68:0x010e, B:67:0x010b, B:69:0x010f, B:70:0x0114, B:71:0x0115, B:35:0x006d, B:36:0x0070), top: B:81:0x0007, inners: #4 }] */
    public static an a(Context context) {
        an anVarI;
        an anVarI2;
        an anVar = f38838a;
        if (anVar == null) {
            synchronized (m.class) {
                try {
                    anVar = f38838a;
                    if (anVar == null) {
                        String str = Build.TYPE;
                        String str2 = Build.TAGS;
                        int i7 = o.f38841a;
                        if (!str.equals("eng") && !str.equals("userdebug")) {
                            anVarI2 = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                        } else if (str2.contains("dev-keys") || str2.contains("test-keys")) {
                            if (com.google.android.libraries.navigation.internal.mv.a.c() && !context.isDeviceProtectedStorage()) {
                                context = context.createDeviceProtectedStorageContext();
                            }
                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                StrictMode.allowThreadDiskWrites();
                                try {
                                    File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
                                    anVarI = file.exists() ? an.i(file) : com.google.android.libraries.navigation.internal.ya.a.f39427a;
                                } catch (RuntimeException unused) {
                                    anVarI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                                }
                                if (anVarI.g()) {
                                    try {
                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream((File) anVarI.c())));
                                        try {
                                            SimpleArrayMap simpleArrayMap = new SimpleArrayMap();
                                            HashMap map = new HashMap();
                                            while (true) {
                                                String line = bufferedReader.readLine();
                                                if (line == null) {
                                                    break;
                                                }
                                                String[] strArrSplit = line.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, 3);
                                                if (strArrSplit.length == 3) {
                                                    String str3 = new String(strArrSplit[0]);
                                                    String strDecode = Uri.decode(new String(strArrSplit[1]));
                                                    String strDecode2 = (String) map.get(strArrSplit[2]);
                                                    if (strDecode2 == null) {
                                                        String str4 = new String(strArrSplit[2]);
                                                        strDecode2 = Uri.decode(str4);
                                                        if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                            map.put(str4, strDecode2);
                                                        }
                                                    }
                                                    SimpleArrayMap simpleArrayMap2 = (SimpleArrayMap) simpleArrayMap.get(str3);
                                                    if (simpleArrayMap2 == null) {
                                                        simpleArrayMap2 = new SimpleArrayMap();
                                                        simpleArrayMap.put(str3, simpleArrayMap2);
                                                    }
                                                    simpleArrayMap2.put(strDecode, strDecode2);
                                                }
                                            }
                                            context.getPackageName();
                                            f fVar = new f(simpleArrayMap);
                                            bufferedReader.close();
                                            anVarI2 = an.i(fVar);
                                        } catch (Throwable th) {
                                            try {
                                                bufferedReader.close();
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                            }
                                            throw th;
                                        }
                                    } catch (IOException e7) {
                                        throw new RuntimeException(e7);
                                    }
                                } else {
                                    anVarI2 = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                                }
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            } catch (Throwable th3) {
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                throw th3;
                            }
                        } else {
                            anVarI2 = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                        }
                        f38838a = anVarI2;
                        anVar = anVarI2;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return anVar;
    }
}
