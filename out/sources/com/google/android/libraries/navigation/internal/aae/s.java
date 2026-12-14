package com.google.android.libraries.navigation.internal.aae;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.BuildConfig;
import com.google.android.libraries.navigation.internal.aaf.ba;
import com.google.android.libraries.navigation.internal.b.ad;
import com.google.android.libraries.navigation.internal.ya.br;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6183a = "s";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f6184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f6185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final f f6186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThreadFactory f6187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6189g = BuildConfig.VERSION_NAME;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f6190h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.b.w f6191i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.a f6192j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f6193k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final br f6194l;

    public s(p pVar, List list, String str, @Nullable f fVar, com.google.android.libraries.navigation.internal.b.w wVar, com.google.android.libraries.navigation.internal.aad.a aVar, String str2, String str3, String str4, br brVar, ThreadFactory threadFactory) {
        this.f6184b = pVar;
        this.f6185c = list;
        this.f6190h = str;
        this.f6186d = fVar;
        this.f6191i = wVar;
        this.f6192j = aVar;
        this.f6193k = str2;
        this.f6188f = str3;
        this.f6194l = brVar;
        this.f6187e = threadFactory;
    }

    @VisibleForTesting
    static String a(List list) {
        String[] strArr = new String[list.size()];
        for (int i7 = 0; i7 < list.size(); i7++) {
            strArr[i7] = String.valueOf(((n) list.get(i7)).h());
        }
        return com.google.android.libraries.navigation.internal.aad.x.b(strArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (this.f6184b.y() && !this.f6185c.isEmpty()) {
            try {
                long jC = this.f6184b.c();
                if (jC > 0) {
                    try {
                        synchronized (this) {
                            try {
                                wait(jC);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (InterruptedException unused) {
                    }
                }
                try {
                    try {
                        try {
                            int size = this.f6185c.size();
                            if (!this.f6184b.z()) {
                                throw new IOException("DataRequestDispatcher network disabled.");
                            }
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                            if (this.f6185c.isEmpty() || !(this.f6185c.get(0) instanceof m)) {
                                this.f6185c.add(0, this.f6184b.f6156b);
                            }
                            dataOutputStream.writeShort(23);
                            dataOutputStream.writeLong(this.f6184b.b());
                            dataOutputStream.writeUTF(this.f6190h);
                            dataOutputStream.writeUTF(this.f6188f);
                            dataOutputStream.writeUTF(this.f6189g);
                            dataOutputStream.writeUTF((String) this.f6194l.a());
                            for (n nVar : this.f6185c) {
                                dataOutputStream.writeByte(nVar.h());
                                nVar.i(dataOutputStream);
                            }
                            dataOutputStream.flush();
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            t tVar = new t(this.f6185c, this.f6192j);
                            com.google.android.libraries.navigation.internal.c.p pVar = new com.google.android.libraries.navigation.internal.c.p();
                            r rVar = new r(this, byteArray, tVar, this.f6193k, pVar, false);
                            rVar.f20427i = false;
                            this.f6191i.a(rVar);
                            DataInputStream dataInputStream = null;
                            n nVar2 = null;
                            try {
                                try {
                                    byte[] bArr = (byte[]) pVar.get();
                                    DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream(bArr));
                                    try {
                                        if (dataInputStream2.readUnsignedShort() != 23) {
                                            this.f6184b.n(1);
                                            throw new IOException("Protocol version mismatch with the server");
                                        }
                                        ArrayList arrayList = new ArrayList();
                                        int i7 = 0;
                                        while (i7 < this.f6185c.size()) {
                                            try {
                                                try {
                                                    n nVar3 = (n) this.f6185c.get(i7);
                                                    try {
                                                        p pVar2 = this.f6184b;
                                                        String str = f6183a;
                                                        com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
                                                        int unsignedByte = dataInputStream2.readUnsignedByte();
                                                        if (unsignedByte != nVar3.h()) {
                                                            if (com.google.android.libraries.navigation.internal.aad.p.f(str, 3)) {
                                                                nVar3.h();
                                                            }
                                                            throw new IOException("RequestType: " + unsignedByte + " != " + nVar3.h());
                                                        }
                                                        nVar3.j(dataInputStream2);
                                                        Iterator it = pVar2.f6158d.iterator();
                                                        while (it.hasNext()) {
                                                            ((ba) it.next()).a(nVar3);
                                                        }
                                                        i7++;
                                                        nVar2 = nVar3;
                                                    } catch (IOException e7) {
                                                        e = e7;
                                                        nVar2 = nVar3;
                                                        if (com.google.android.libraries.navigation.internal.aad.p.f(f6183a, 6)) {
                                                            nVar2.h();
                                                        }
                                                        if (e instanceof EOFException) {
                                                            nVar2.c();
                                                        }
                                                        throw e;
                                                    } catch (RuntimeException e8) {
                                                        e = e8;
                                                        nVar2 = nVar3;
                                                        if (com.google.android.libraries.navigation.internal.aad.p.f(f6183a, 6)) {
                                                            nVar2.h();
                                                        }
                                                        throw e;
                                                    }
                                                } catch (Throwable th2) {
                                                    if (i7 < this.f6185c.size()) {
                                                        List list = this.f6185c;
                                                        arrayList.addAll(list.subList(i7, list.size()));
                                                    }
                                                    this.f6185c.clear();
                                                    this.f6185c.addAll(arrayList);
                                                    throw th2;
                                                }
                                            } catch (IOException e9) {
                                                e = e9;
                                            } catch (RuntimeException e10) {
                                                e = e10;
                                            }
                                        }
                                        if (i7 < this.f6185c.size()) {
                                            List list2 = this.f6185c;
                                            arrayList.addAll(list2.subList(i7, list2.size()));
                                        }
                                        this.f6185c.clear();
                                        this.f6185c.addAll(arrayList);
                                        this.f6184b.r();
                                        int length = byteArray.length;
                                        tVar.b(bArr.length);
                                        try {
                                            dataInputStream2.close();
                                        } catch (IOException unused2) {
                                            com.google.android.libraries.navigation.internal.aad.p.f(f6183a, 3);
                                        }
                                        ArrayList arrayList2 = new ArrayList();
                                        for (n nVar4 : this.f6185c) {
                                            if (nVar4.f()) {
                                                com.google.android.libraries.navigation.internal.aad.p.f(f6183a, 3);
                                                arrayList2.add(nVar4);
                                            } else {
                                                com.google.android.libraries.navigation.internal.aad.p.f(f6183a, 3);
                                                this.f6184b.s(nVar4);
                                            }
                                        }
                                        this.f6185c.clear();
                                        this.f6185c.addAll(arrayList2);
                                        if (this.f6185c.size() == size) {
                                            throw new IOException("No requests were processed: " + this.f6185c.size());
                                        }
                                        this.f6184b.t();
                                    } catch (IOException e11) {
                                        e = e11;
                                        com.google.android.libraries.navigation.internal.aad.p.f(f6183a, 5);
                                        throw e;
                                    } catch (ExecutionException e12) {
                                        e = e12;
                                        ad adVar = (ad) e.getCause();
                                        if (adVar instanceof com.google.android.libraries.navigation.internal.b.a) {
                                            this.f6184b.q();
                                        }
                                        if (com.google.android.libraries.navigation.internal.aad.p.f(f6183a, 5)) {
                                            adVar.getCause();
                                        }
                                        throw adVar.getCause();
                                    } catch (Throwable th3) {
                                        th = th3;
                                        dataInputStream = dataInputStream2;
                                        if (dataInputStream != null) {
                                            try {
                                                dataInputStream.close();
                                            } catch (IOException unused3) {
                                                com.google.android.libraries.navigation.internal.aad.p.f(f6183a, 3);
                                            }
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        for (n nVar5 : this.f6185c) {
                                            if (nVar5.f()) {
                                                com.google.android.libraries.navigation.internal.aad.p.f(f6183a, 3);
                                                arrayList3.add(nVar5);
                                            } else {
                                                com.google.android.libraries.navigation.internal.aad.p.f(f6183a, 3);
                                                this.f6184b.s(nVar5);
                                            }
                                        }
                                        this.f6185c.clear();
                                        this.f6185c.addAll(arrayList3);
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } catch (IOException e13) {
                                e = e13;
                            } catch (ExecutionException e14) {
                                e = e14;
                            }
                        } catch (IOException unused4) {
                            this.f6184b.A(3);
                        }
                    } catch (SecurityException unused5) {
                        p pVar3 = this.f6184b;
                        pVar3.v();
                        pVar3.n(0);
                    }
                } catch (u unused6) {
                    this.f6184b.A(4);
                } catch (Throwable unused7) {
                    this.f6184b.A(5);
                }
            } catch (Throwable th5) {
                this.f6184b.k();
                this.f6184b.h();
                throw th5;
            }
        }
        this.f6184b.k();
        this.f6184b.h();
    }
}
