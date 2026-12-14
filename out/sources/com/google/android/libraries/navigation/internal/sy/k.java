package com.google.android.libraries.navigation.internal.sy;

import java.io.File;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f36284b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f36287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f36288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f36289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f36290h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Executor f36293k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f36294l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f36295m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f36283a = 1000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f36285c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f36286d = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f36291i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f36292j = -1;

    public k(Executor executor, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.gk.d dVar, String str, long j7, int i7) {
        this.f36293k = executor;
        this.f36294l = bVar;
        this.f36295m = dVar;
        this.f36284b = new File(str);
        this.f36287e = j7;
        this.f36288f = j7 >> 1;
        this.f36289g = i7;
        this.f36290h = i7 >> 1;
    }

    private final long h() {
        return this.f36294l.g().toEpochMilli();
    }

    private static String i(String str, long j7) {
        return str + "_" + j7;
    }

    private final String j(String str) {
        if (str == null || !this.f36284b.exists()) {
            return null;
        }
        return this.f36284b.getAbsolutePath() + File.separator + str;
    }

    private static Map.Entry k(String str) {
        String[] strArrSplit = str.split("_");
        if (strArrSplit.length != 2) {
            return null;
        }
        try {
            return new AbstractMap.SimpleImmutableEntry(strArrSplit[0], Long.valueOf(Long.parseLong(strArrSplit[1])));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private final synchronized void l(String str) {
        Map.Entry entryK = k(str);
        if (entryK != null) {
            this.f36286d.put((String) entryK.getKey(), (Long) entryK.getValue());
        }
    }

    private final synchronized void m(int i7, long j7) {
        this.f36291i += i7;
        this.f36292j += j7;
    }

    final synchronized String a(String str) {
        String strI;
        strI = null;
        if (str != null) {
            Long l6 = (Long) this.f36286d.get(str);
            if (l6 != null) {
                strI = i(str, l6.longValue());
            }
        }
        return j(strI);
    }

    final synchronized void b(String str) {
        try {
            Integer num = (Integer) this.f36285c.get(str);
            this.f36285c.put(str, num == null ? 1 : Integer.valueOf(num.intValue() + 1));
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void c(String str) {
        Integer num = (Integer) this.f36285c.get(str);
        if (num == null) {
            this.f36285c.remove(str);
        } else if (num.intValue() == 1) {
            this.f36285c.remove(str);
        } else if (num.intValue() > 1) {
            this.f36285c.put(str, Integer.valueOf(num.intValue() - 1));
        }
    }

    public final synchronized void d() {
        try {
            if (this.f36291i < 0 || this.f36292j < 0) {
                this.f36291i = 0;
                this.f36292j = 0L;
                File[] fileArrListFiles = this.f36284b.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (file.isFile()) {
                            m(1, file.length());
                            l(file.getName());
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e() {
        try {
            if (this.f36292j > this.f36287e || this.f36291i > this.f36289g) {
                long j7 = this.f36288f;
                int i7 = this.f36290h;
                File[] fileArrListFiles = this.f36284b.listFiles();
                if (fileArrListFiles != null) {
                    int length = fileArrListFiles.length;
                    j[] jVarArr = new j[length];
                    for (int i8 = 0; i8 < fileArrListFiles.length; i8++) {
                        jVarArr[i8] = new j(fileArrListFiles[i8]);
                    }
                    Arrays.sort(jVarArr);
                    long jC = this.f36294l.c();
                    for (int i9 = 0; i9 < length; i9++) {
                        File file = jVarArr[i9].f36281a;
                        if (file.isFile()) {
                            if (!this.f36285c.containsKey(file.getAbsolutePath())) {
                                long length2 = file.length();
                                if (file.delete()) {
                                    m(-1, -length2);
                                    Map.Entry entryK = k(file.getName());
                                    String str = entryK == null ? null : (String) entryK.getKey();
                                    if (str != null) {
                                        this.f36286d.remove(str);
                                    }
                                    file.getName();
                                } else {
                                    file.getName();
                                }
                                if ((this.f36292j <= j7 && this.f36291i <= i7) || (this.f36294l.c() - jC > 1000 && this.f36292j <= this.f36287e && this.f36291i <= this.f36289g)) {
                                    break;
                                }
                            } else {
                                file.getAbsolutePath();
                                this.f36285c.get(file.getAbsolutePath());
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized boolean f(String str) {
        Long l6;
        String strA = a(str);
        boolean z6 = false;
        if (strA == null) {
            return false;
        }
        try {
            b(strA);
            File file = new File(strA);
            if (file.exists() && file.length() != 0 && ((l6 = (Long) this.f36286d.get(str)) == null || l6.longValue() >= this.f36294l.g().toEpochMilli() - TimeUnit.DAYS.toMillis(this.f36295m.O().f17371f))) {
                file.setLastModified(h());
                z6 = true;
            }
            c(strA);
            return z6;
        } catch (Throwable th) {
            c(strA);
            throw th;
        }
    }

    final synchronized boolean g(File file, String str) {
        d();
        long jH = h();
        String strJ = j(i(str, jH));
        boolean z6 = false;
        if (strJ == null) {
            return false;
        }
        try {
            b(strJ);
            String strA = a(str);
            if (this.f36286d.get(str) != null && strA != null) {
                File file2 = new File(strA);
                m(-1, -file2.length());
                file2.delete();
            }
            File file3 = new File(strJ);
            if (file.renameTo(file3)) {
                this.f36286d.put(str, Long.valueOf(jH));
                file3.setLastModified(jH);
                z6 = true;
                m(1, file3.length());
                this.f36293k.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.sy.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f36279a.e();
                    }
                });
            } else {
                file.getAbsolutePath();
            }
            c(strJ);
            return z6;
        } catch (Throwable th) {
            c(strJ);
            throw th;
        }
    }
}
