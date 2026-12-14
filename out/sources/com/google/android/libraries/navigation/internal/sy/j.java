package com.google.android.libraries.navigation.internal.sy;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
final class j implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final File f36281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f36282b;

    public j(File file) {
        this.f36281a = file;
        this.f36282b = file.lastModified();
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        long j7 = ((j) obj).f36282b;
        long j8 = this.f36282b;
        if (j8 < j7) {
            return -1;
        }
        return j8 == j7 ? 0 : 1;
    }
}
