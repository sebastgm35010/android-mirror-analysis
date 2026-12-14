package com.google.android.libraries.navigation.internal.aau;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final File f8338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f8339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8340c;

    public b(@NonNull File file, @NonNull String str, long j7) {
        s.k(file, "file");
        this.f8338a = file;
        s.k(str, FileDownloadModel.FILENAME);
        this.f8339b = str;
        this.f8340c = j7;
    }

    public static b a(@NonNull File file) {
        s.k(file, "file");
        return new b(file, file.getName(), file.lastModified());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return r.a(this.f8338a, bVar.f8338a) && r.a(this.f8339b, bVar.f8339b) && r.a(Long.valueOf(this.f8340c), Long.valueOf(bVar.f8340c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8338a});
    }

    public final String toString() {
        return String.format("DiskCacheEntry[%s@%s]", this.f8339b, Long.valueOf(this.f8340c));
    }
}
