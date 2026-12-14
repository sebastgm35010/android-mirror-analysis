package com.google.android.libraries.navigation.internal.aae;

import android.content.SharedPreferences;
import android.os.StrictMode;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f6202b;

    public w(p pVar) {
        this.f6202b = pVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h, com.google.android.libraries.navigation.internal.aae.n
    public final boolean e() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final int h() {
        return 15;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void i(DataOutputStream dataOutputStream) throws IOException {
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void j(DataInputStream dataInputStream) throws IOException {
        long j7 = dataInputStream.readLong();
        com.google.android.libraries.navigation.internal.aad.p.f(p.f6152a, 4);
        p pVar = this.f6202b;
        synchronized (pVar) {
            pVar.f6157c = Long.valueOf(j7);
        }
        SharedPreferences.Editor editorEdit = pVar.f6159e.edit();
        editorEdit.putLong("SessionID", j7);
        StrictMode.ThreadPolicy threadPolicyB = com.google.android.libraries.navigation.internal.aad.w.f6123a.b();
        try {
            editorEdit.commit();
        } finally {
            com.google.android.libraries.navigation.internal.aad.w.f6123a.d(threadPolicyB);
        }
    }
}
