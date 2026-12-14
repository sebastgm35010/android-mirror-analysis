package com.google.api.client.util;

/* JADX INFO: loaded from: classes5.dex */
public final class Preconditions {
    private Preconditions() {
    }

    public static void checkArgument(boolean z6) {
        com.google.api.client.repackaged.com.google.common.base.Preconditions.checkArgument(z6);
    }

    public static <T> T checkNotNull(T t6) {
        return (T) com.google.api.client.repackaged.com.google.common.base.Preconditions.checkNotNull(t6);
    }

    public static void checkState(boolean z6) {
        com.google.api.client.repackaged.com.google.common.base.Preconditions.checkState(z6);
    }

    public static void checkArgument(boolean z6, Object obj) {
        com.google.api.client.repackaged.com.google.common.base.Preconditions.checkArgument(z6, obj);
    }

    public static <T> T checkNotNull(T t6, Object obj) {
        return (T) com.google.api.client.repackaged.com.google.common.base.Preconditions.checkNotNull(t6, obj);
    }

    public static void checkState(boolean z6, Object obj) {
        com.google.api.client.repackaged.com.google.common.base.Preconditions.checkState(z6, obj);
    }

    public static void checkArgument(boolean z6, String str, Object... objArr) {
        com.google.api.client.repackaged.com.google.common.base.Preconditions.checkArgument(z6, str, objArr);
    }

    public static <T> T checkNotNull(T t6, String str, Object... objArr) {
        return (T) com.google.api.client.repackaged.com.google.common.base.Preconditions.checkNotNull(t6, str, objArr);
    }

    public static void checkState(boolean z6, String str, Object... objArr) {
        com.google.api.client.repackaged.com.google.common.base.Preconditions.checkState(z6, str, objArr);
    }
}
