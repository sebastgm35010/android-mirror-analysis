package com.google.android.libraries.navigation.internal.aac;

import android.content.Context;
import android.os.StrictMode;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.w;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    static final String f6064a = "_m_t";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f6065b = "i";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f6066c;

    public i(Context context) {
        this.f6066c = context;
    }

    @Nullable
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
                    } else {
                        p.f(f6065b, 4);
                    }
                } catch (EOFException unused) {
                    p.f(f6065b, 4);
                }
            } finally {
                try {
                    dataInputStream.close();
                } catch (IOException e7) {
                    if (p.f(f6065b, 5)) {
                        e7.getMessage();
                    }
                }
            }
        } catch (IOException e8) {
            if (p.f(f6065b, 5)) {
                e8.getMessage();
            }
        }
        return aVar;
    }

    @Nullable
    final synchronized a a(String str) {
        a aVarD;
        try {
            StrictMode.ThreadPolicy threadPolicyA = w.f6123a.a();
            try {
                aVarD = d(this.f6066c.openFileInput(f6064a), str);
            } catch (FileNotFoundException unused) {
                aVarD = null;
            } finally {
                w.f6123a.d(threadPolicyA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVarD;
    }

    final synchronized void b() {
        w wVar = w.f6123a;
        StrictMode.ThreadPolicy threadPolicyC = wVar.c();
        try {
            if (this.f6066c.deleteFile(f6064a)) {
                p.f(f6065b, 4);
            } else {
                p.f(f6065b, 6);
            }
            wVar.d(threadPolicyC);
        } catch (Throwable th) {
            w.f6123a.d(threadPolicyC);
            throw th;
        }
    }

    final synchronized void c(String str, String str2, long j7) {
        StrictMode.ThreadPolicy threadPolicyC = w.f6123a.c();
        try {
            try {
                DataOutputStream dataOutputStream = new DataOutputStream(this.f6066c.openFileOutput(f6064a, 0));
                try {
                    try {
                        dataOutputStream.writeLong(j7);
                        dataOutputStream.writeUTF(str2);
                        dataOutputStream.writeUTF(str);
                        try {
                            dataOutputStream.close();
                        } catch (IOException e7) {
                            e = e7;
                            if (p.f(f6065b, 5)) {
                                e.getMessage();
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            dataOutputStream.close();
                        } catch (IOException e8) {
                            if (p.f(f6065b, 5)) {
                                e8.getMessage();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e9) {
                    if (p.f(f6065b, 5)) {
                        e9.getMessage();
                    }
                    try {
                        dataOutputStream.close();
                    } catch (IOException e10) {
                        e = e10;
                        if (p.f(f6065b, 5)) {
                            e.getMessage();
                        }
                    }
                }
                p.f(f6065b, 4);
            } catch (Throwable th2) {
                w.f6123a.d(threadPolicyC);
                throw th2;
            }
        } catch (FileNotFoundException e11) {
            if (p.f(f6065b, 5)) {
                e11.getMessage();
            }
        }
        w.f6123a.d(threadPolicyC);
    }
}
