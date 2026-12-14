package com.google.android.libraries.navigation.internal.aeu;

import java.io.Closeable;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public interface s extends Closeable {
    t a(SocketAddress socketAddress, r rVar, com.google.android.libraries.navigation.internal.aer.g gVar);

    Collection b();

    ScheduledExecutorService c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();
}
