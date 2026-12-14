package com.google.android.libraries.navigation.internal.c;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.b.ag;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements com.google.android.libraries.navigation.internal.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f21468a = new LinkedHashMap(16, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f21469b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f21470c = 20971520;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f21471d;

    public h(File file) {
        this.f21471d = new e(file);
    }

    static int e(InputStream inputStream) throws IOException {
        return (n(inputStream) << 24) | n(inputStream) | (n(inputStream) << 8) | (n(inputStream) << 16);
    }

    static long f(InputStream inputStream) throws IOException {
        return (((long) n(inputStream)) & 255) | ((((long) n(inputStream)) & 255) << 8) | ((((long) n(inputStream)) & 255) << 16) | ((((long) n(inputStream)) & 255) << 24) | ((((long) n(inputStream)) & 255) << 32) | ((((long) n(inputStream)) & 255) << 40) | ((((long) n(inputStream)) & 255) << 48) | ((((long) n(inputStream)) & 255) << 56);
    }

    static String h(g gVar) throws IOException {
        return new String(m(gVar, f(gVar)), "UTF-8");
    }

    static void j(OutputStream outputStream, int i7) throws IOException {
        outputStream.write(i7 & 255);
        outputStream.write((i7 >> 8) & 255);
        outputStream.write((i7 >> 16) & 255);
        outputStream.write((i7 >> 24) & 255);
    }

    static void k(OutputStream outputStream, long j7) throws IOException {
        outputStream.write((byte) j7);
        outputStream.write((byte) (j7 >>> 8));
        outputStream.write((byte) (j7 >>> 16));
        outputStream.write((byte) (j7 >>> 24));
        outputStream.write((byte) (j7 >>> 32));
        outputStream.write((byte) (j7 >>> 40));
        outputStream.write((byte) (j7 >>> 48));
        outputStream.write((byte) (j7 >>> 56));
    }

    static void l(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        int length = bytes.length;
        k(outputStream, length);
        outputStream.write(bytes, 0, length);
    }

    @VisibleForTesting
    static byte[] m(g gVar, long j7) throws IOException {
        long jA = gVar.a();
        if (j7 >= 0 && j7 <= jA) {
            int i7 = (int) j7;
            if (i7 == j7) {
                byte[] bArr = new byte[i7];
                new DataInputStream(gVar).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j7 + ", maxLength=" + jA);
    }

    private static int n(InputStream inputStream) throws IOException {
        int i7 = inputStream.read();
        if (i7 != -1) {
            return i7;
        }
        throw new EOFException();
    }

    private final void o(String str, f fVar) {
        if (this.f21468a.containsKey(str)) {
            this.f21469b += fVar.f21458a - ((f) this.f21468a.get(str)).f21458a;
        } else {
            this.f21469b += fVar.f21458a;
        }
        this.f21468a.put(str, fVar);
    }

    private final void p(String str) {
        f fVar = (f) this.f21468a.remove(str);
        if (fVar != null) {
            this.f21469b -= fVar.f21458a;
        }
    }

    private static final String q(String str) {
        int length = str.length() / 2;
        return String.valueOf(String.valueOf(str.substring(0, length).hashCode())).concat(String.valueOf(String.valueOf(str.substring(length).hashCode())));
    }

    @Override // com.google.android.libraries.navigation.internal.b.c
    public final synchronized com.google.android.libraries.navigation.internal.b.b a(String str) {
        f fVar = (f) this.f21468a.get(str);
        if (fVar == null) {
            return null;
        }
        File fileG = g(str);
        try {
            g gVar = new g(new BufferedInputStream(new FileInputStream(fileG)), fileG.length());
            try {
                f fVarA = f.a(gVar);
                if (!TextUtils.equals(str, fVarA.f21459b)) {
                    ag.b("%s: key=%s, found=%s", fileG.getAbsolutePath(), str, fVarA.f21459b);
                    p(str);
                    gVar.close();
                    return null;
                }
                byte[] bArrM = m(gVar, gVar.a());
                com.google.android.libraries.navigation.internal.b.b bVar = new com.google.android.libraries.navigation.internal.b.b();
                bVar.f20378a = bArrM;
                bVar.f20379b = fVar.f21460c;
                bVar.f20380c = fVar.f21461d;
                bVar.f20381d = fVar.f21462e;
                bVar.f20382e = fVar.f21463f;
                bVar.f20383f = fVar.f21464g;
                List<com.google.android.libraries.navigation.internal.b.k> list = fVar.f21465h;
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                for (com.google.android.libraries.navigation.internal.b.k kVar : list) {
                    treeMap.put(kVar.f20404a, kVar.f20405b);
                }
                bVar.f20384g = treeMap;
                bVar.f20385h = Collections.unmodifiableList(fVar.f21465h);
                gVar.close();
                return bVar;
            } catch (Throwable th) {
                gVar.close();
                throw th;
            }
        } catch (IOException e7) {
            ag.b("%s: %s", fileG.getAbsolutePath(), e7.toString());
            i(str);
            return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.b.c
    public final synchronized void b() {
        File file = this.f21471d.f21457a;
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    try {
                        long length = file2.length();
                        g gVar = new g(new BufferedInputStream(new FileInputStream(file2)), length);
                        try {
                            f fVarA = f.a(gVar);
                            fVarA.f21458a = length;
                            o(fVarA.f21459b, fVarA);
                            gVar.close();
                        } catch (Throwable th) {
                            gVar.close();
                            throw th;
                        }
                    } catch (IOException unused) {
                        file2.delete();
                    }
                }
            }
        } else if (!file.mkdirs()) {
            ag.b("Unable to create cache dir %s", file.getAbsolutePath());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.b.c
    public final synchronized void c(String str, com.google.android.libraries.navigation.internal.b.b bVar) {
        List list;
        long j7;
        try {
            long j8 = this.f21469b;
            int length = bVar.f20378a.length;
            if (j8 + ((long) length) <= 20971520 || length <= 1.8874368E7f) {
                File fileG = g(str);
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileG));
                    String str2 = bVar.f20379b;
                    long j9 = bVar.f20380c;
                    long j10 = bVar.f20381d;
                    long j11 = bVar.f20382e;
                    long j12 = bVar.f20383f;
                    List list2 = bVar.f20385h;
                    if (list2 == null) {
                        Map map = bVar.f20384g;
                        ArrayList arrayList = new ArrayList(map.size());
                        for (Iterator it = map.entrySet().iterator(); it.hasNext(); it = it) {
                            Map.Entry entry = (Map.Entry) it.next();
                            arrayList.add(new com.google.android.libraries.navigation.internal.b.k((String) entry.getKey(), (String) entry.getValue()));
                        }
                        list = arrayList;
                        j7 = j10;
                    } else {
                        list = list2;
                        j7 = j10;
                    }
                    f fVar = new f(str, str2, j9, j7, j11, j12, list);
                    try {
                        j(bufferedOutputStream, 538247942);
                        l(bufferedOutputStream, fVar.f21459b);
                        String str3 = fVar.f21460c;
                        if (str3 == null) {
                            str3 = "";
                        }
                        l(bufferedOutputStream, str3);
                        k(bufferedOutputStream, fVar.f21461d);
                        k(bufferedOutputStream, fVar.f21462e);
                        k(bufferedOutputStream, fVar.f21463f);
                        k(bufferedOutputStream, fVar.f21464g);
                        List<com.google.android.libraries.navigation.internal.b.k> list3 = fVar.f21465h;
                        if (list3 != null) {
                            j(bufferedOutputStream, list3.size());
                            for (com.google.android.libraries.navigation.internal.b.k kVar : list3) {
                                l(bufferedOutputStream, kVar.f20404a);
                                l(bufferedOutputStream, kVar.f20405b);
                            }
                        } else {
                            j(bufferedOutputStream, 0);
                        }
                        bufferedOutputStream.flush();
                        bufferedOutputStream.write(bVar.f20378a);
                        bufferedOutputStream.close();
                        fVar.f21458a = fileG.length();
                        o(str, fVar);
                        if (this.f21469b >= 20971520) {
                            if (ag.f20372b) {
                                ag.a("Pruning old cache entries.", new Object[0]);
                            }
                            long j13 = this.f21469b;
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            Iterator it2 = this.f21468a.entrySet().iterator();
                            int i7 = 0;
                            while (it2.hasNext()) {
                                f fVar2 = (f) ((Map.Entry) it2.next()).getValue();
                                if (g(fVar2.f21459b).delete()) {
                                    this.f21469b -= fVar2.f21458a;
                                } else {
                                    String str4 = fVar2.f21459b;
                                    ag.b("Could not delete cache entry for key=%s, filename=%s", str4, q(str4));
                                }
                                it2.remove();
                                i7++;
                                if (this.f21469b < 1.8874368E7f) {
                                    break;
                                }
                            }
                            if (ag.f20372b) {
                                ag.a("pruned %d files, %d bytes, %d ms", Integer.valueOf(i7), Long.valueOf(this.f21469b - j13), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                            }
                        }
                    } catch (IOException e7) {
                        ag.b("%s", e7.toString());
                        bufferedOutputStream.close();
                        ag.b("Failed to write header for %s", fileG.getAbsolutePath());
                        throw new IOException();
                    }
                } catch (IOException unused) {
                    if (!fileG.delete()) {
                        ag.b("Could not clean up file %s", fileG.getAbsolutePath());
                    }
                    if (!this.f21471d.f21457a.exists()) {
                        ag.b("Re-initializing cache after external clearing.", new Object[0]);
                        this.f21468a.clear();
                        this.f21469b = 0L;
                        b();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.b.c
    public final synchronized void d(String str) {
        com.google.android.libraries.navigation.internal.b.b bVarA = a(str);
        if (bVarA != null) {
            bVarA.f20383f = 0L;
            bVarA.f20382e = 0L;
            c(str, bVarA);
        }
    }

    public final File g(String str) {
        return new File(this.f21471d.f21457a, q(str));
    }

    public final synchronized void i(String str) {
        boolean zDelete = g(str).delete();
        p(str);
        if (zDelete) {
            return;
        }
        ag.b("Could not delete cache entry for key=%s, filename=%s", str, q(str));
    }
}
