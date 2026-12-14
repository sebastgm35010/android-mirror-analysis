package org.apache.ftpserver;

/* JADX INFO: loaded from: classes8.dex */
public interface ConnectionConfig {
    int getLoginFailureDelay();

    int getMaxAnonymousLogins();

    int getMaxLoginFailures();

    int getMaxLogins();

    int getMaxThreads();

    boolean isAnonymousLoginEnabled();
}
