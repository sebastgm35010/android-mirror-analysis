package com.carbit.carbox.CBCore.x;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class I1I {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m662O8oO888(Closeable... closeableArr) {
        if (closeableArr == null) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException unused) {
                }
            }
        }
    }
}
