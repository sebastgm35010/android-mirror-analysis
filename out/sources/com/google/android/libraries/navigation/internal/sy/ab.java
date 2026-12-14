package com.google.android.libraries.navigation.internal.sy;

import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
final class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f36247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f36248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f36249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicInteger f36250d = new AtomicInteger(0);

    public ab(File file, com.google.android.libraries.navigation.internal.mb.b bVar, Executor executor) {
        this.f36248b = file;
        this.f36247a = executor;
        File file2 = new File(file, "tts-" + bVar.g().toEpochMilli());
        this.f36249c = file2;
        file2.mkdir();
    }

    final File a() {
        return new File(this.f36249c, String.valueOf(this.f36250d.getAndIncrement()));
    }
}
