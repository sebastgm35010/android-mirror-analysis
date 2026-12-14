package org.apache.mina.util;

import i6.a;
import i6.b;

/* JADX INFO: loaded from: classes8.dex */
public class NamePreservingRunnable implements Runnable {
    private static final a LOGGER = b.i(NamePreservingRunnable.class);
    private final String newName;
    private final Runnable runnable;

    public NamePreservingRunnable(Runnable runnable, String str) {
        this.runnable = runnable;
        this.newName = str;
    }

    private void setName(Thread thread, String str) {
        try {
            thread.setName(str);
        } catch (SecurityException e7) {
            if (LOGGER.p()) {
                LOGGER.f("Failed to set the thread name.", e7);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        String str = this.newName;
        if (str != null) {
            setName(threadCurrentThread, str);
        }
        try {
            this.runnable.run();
        } finally {
            setName(threadCurrentThread, name);
        }
    }
}
