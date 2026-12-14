package com.google.android.libraries.navigation.internal.aau;

import android.os.StrictMode;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.aad.w;
import com.google.android.libraries.navigation.internal.yq.r;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f8344a = "f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final File f8345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f8346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aad.a f8347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final w f8348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final d f8349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final e f8350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f8351h;

    @VisibleForTesting
    public f(@NonNull File file, @NonNull a aVar, long j7, @NonNull com.google.android.libraries.navigation.internal.aad.a aVar2, @NonNull w wVar, @NonNull d dVar, @NonNull e eVar) {
        this.f8345b = file;
        this.f8351h = aVar;
        this.f8346c = j7;
        this.f8347d = aVar2;
        s.k(wVar, "strictModeUtil");
        this.f8348e = wVar;
        this.f8349f = dVar;
        this.f8350g = eVar;
    }

    @Nullable
    public static f a(@NonNull String str, int i7, long j7, @Nullable FileFilter fileFilter) {
        f fVar;
        s.k(str, "cacheDirPath");
        w wVar = w.f6123a;
        StrictMode.ThreadPolicy threadPolicyB = wVar.b();
        try {
            File file = new File(str);
            file.mkdirs();
            if (file.exists() && file.isDirectory()) {
                fVar = new f(file, new a(i7), j7, com.google.android.libraries.navigation.internal.aad.a.f6067a, wVar, d.f8342a, e.f8343a);
                if (fileFilter != null) {
                    fVar.b(fileFilter);
                }
            } else {
                p.f(f8344a, 6);
                fVar = null;
            }
            return fVar;
        } finally {
            w.f6123a.d(threadPolicyB);
        }
    }

    public final synchronized void b(@NonNull FileFilter fileFilter) {
        int length;
        String str = f8344a;
        p.f(str, 4);
        StrictMode.ThreadPolicy threadPolicyB = this.f8348e.b();
        try {
            File[] fileArrListFiles = this.f8345b.listFiles(fileFilter);
            if (fileArrListFiles != null && (length = fileArrListFiles.length) != 0) {
                p.f(str, 4);
                b[] bVarArr = new b[length];
                for (int i7 = 0; i7 < fileArrListFiles.length; i7++) {
                    bVarArr[i7] = b.a(fileArrListFiles[i7]);
                }
                Arrays.sort(bVarArr, c.f8341a);
                for (int i8 = 0; i8 < length; i8++) {
                    b bVar = bVarArr[i8];
                    this.f8351h.put(bVar.f8339b, bVar);
                }
                if (p.f(f8344a, 4)) {
                    this.f8351h.size();
                    this.f8351h.maxSize();
                }
            }
            this.f8348e.d(threadPolicyB);
        } catch (Throwable th) {
            this.f8348e.d(threadPolicyB);
            throw th;
        }
    }

    public final synchronized void c(@NonNull String str, @NonNull byte[] bArr) {
        try {
            s.k(str, FileDownloadModel.FILENAME);
            s.k(bArr, "fileBytes");
            if (p.f(f8344a, 3)) {
                int length = bArr.length;
            }
            StrictMode.ThreadPolicy threadPolicyB = this.f8348e.b();
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    File file = new File(this.f8345b, str);
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        fileOutputStream2.write(bArr);
                        this.f8351h.put(str, b.a(file));
                        com.google.android.libraries.navigation.internal.ld.h.a(fileOutputStream2);
                        this.f8348e.d(threadPolicyB);
                    } catch (IOException unused) {
                        fileOutputStream = fileOutputStream2;
                        p.f(f8344a, 6);
                        this.f8351h.remove(str);
                        if (fileOutputStream != null) {
                            com.google.android.libraries.navigation.internal.ld.h.a(fileOutputStream);
                        }
                        this.f8348e.d(threadPolicyB);
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            com.google.android.libraries.navigation.internal.ld.h.a(fileOutputStream);
                        }
                        this.f8348e.d(threadPolicyB);
                        throw th;
                    }
                } catch (IOException unused2) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final synchronized void d(@NonNull String str) {
        s.k(str, FileDownloadModel.FILENAME);
        String str2 = f8344a;
        p.f(str2, 3);
        StrictMode.ThreadPolicy threadPolicyB = this.f8348e.b();
        try {
            p.f(str2, 3);
            this.f8348e.d(threadPolicyB);
        } catch (Throwable th) {
            this.f8348e.d(threadPolicyB);
            throw th;
        }
    }

    @Nullable
    public final synchronized byte[] e(@NonNull String str) {
        byte[] bArr;
        s.k(str, FileDownloadModel.FILENAME);
        String str2 = f8344a;
        p.f(str2, 2);
        StrictMode.ThreadPolicy threadPolicyB = this.f8348e.b();
        bArr = null;
        try {
            try {
                b bVar = (b) this.f8351h.get(str);
                if (bVar == null) {
                    p.f(str2, 2);
                } else if (System.currentTimeMillis() - bVar.f8340c > this.f8346c) {
                    p.f(str2, 3);
                    this.f8351h.remove(str);
                } else {
                    byte[] bArrB = r.b(bVar.f8338a);
                    if (bArrB == null) {
                        p.f(str2, 6);
                        this.f8351h.remove(str);
                    } else {
                        p.f(str2, 3);
                        bArr = bArrB;
                    }
                }
            } catch (IOException unused) {
                p.f(f8344a, 6);
                this.f8351h.remove(str);
            }
            this.f8348e.d(threadPolicyB);
        } catch (Throwable th) {
            this.f8348e.d(threadPolicyB);
            throw th;
        }
        return bArr;
    }
}
