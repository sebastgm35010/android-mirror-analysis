package com.google.android.libraries.navigation.internal.gi;

import android.content.Context;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25009a;

    public k(Context context) {
        this.f25009a = context;
    }

    private static a d(FileInputStream fileInputStream, String str) {
        DataInputStream dataInputStream = new DataInputStream(fileInputStream);
        a aVar = null;
        try {
            try {
                long j7 = dataInputStream.readLong();
                String utf = dataInputStream.readUTF();
                try {
                    if (str.equals(dataInputStream.readUTF())) {
                        aVar = new a(utf, j7);
                    }
                } catch (EOFException unused) {
                }
            } finally {
                try {
                    dataInputStream.close();
                } catch (IOException e7) {
                    e7.getMessage();
                }
            }
        } catch (IOException e8) {
            e8.getMessage();
        }
        return aVar;
    }

    final synchronized a a(String str) {
        try {
        } catch (FileNotFoundException unused) {
            return null;
        }
        return d(this.f25009a.openFileInput("_m_t"), str);
    }

    final synchronized void b() {
        this.f25009a.deleteFile("_m_t");
    }

    final synchronized void c(String str, String str2, long j7) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(this.f25009a.openFileOutput("_m_t", 0));
            try {
                try {
                    dataOutputStream.writeLong(j7);
                    dataOutputStream.writeUTF(str2);
                    dataOutputStream.writeUTF(str);
                } catch (Throwable th) {
                    try {
                        dataOutputStream.close();
                    } catch (IOException e7) {
                        e7.getMessage();
                    }
                    throw th;
                }
            } catch (IOException e8) {
                e8.getMessage();
            }
            try {
                dataOutputStream.close();
            } catch (IOException e9) {
                e9.getMessage();
            }
        } catch (FileNotFoundException e10) {
            e10.getMessage();
        }
    }
}
