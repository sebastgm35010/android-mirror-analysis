package com.google.android.libraries.navigation.internal.ht;

import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.ef;
import com.google.android.libraries.navigation.internal.yc.eg;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile transient cy f26053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f26054b;

    private b() {
        this.f26054b = null;
        this.f26053a = null;
    }

    public static b a(cy cyVar) {
        if (cyVar == null) {
            return null;
        }
        return new b(cyVar);
    }

    public static eg b(eg egVar, ef efVar, dg dgVar, cy cyVar) {
        if (egVar != null) {
            nj njVarListIterator = egVar.listIterator();
            while (njVarListIterator.hasNext()) {
                b bVar = (b) njVarListIterator.next();
                ((em) efVar).h(bVar == null ? cyVar : bVar.d(dgVar, cyVar));
            }
        }
        return ((em) efVar).g();
    }

    public static eg c(eg egVar, ef efVar) {
        if (egVar != null) {
            nj njVarListIterator = egVar.listIterator();
            while (njVarListIterator.hasNext()) {
                ((em) efVar).h(a((cy) njVarListIterator.next()));
            }
        }
        return ((em) efVar).g();
    }

    public static cy e(b bVar, dg dgVar, cy cyVar) {
        if (bVar == null) {
            return null;
        }
        return bVar.d(dgVar, cyVar);
    }

    private final synchronized byte[] f() {
        byte[] bArr = this.f26054b;
        if (bArr != null) {
            return bArr;
        }
        cy cyVar = this.f26053a;
        ar.q(cyVar);
        return cyVar.m();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        byte[] bArr = new byte[objectInputStream.readInt()];
        this.f26054b = bArr;
        objectInputStream.readFully(bArr);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        byte[] bArrF = f();
        objectOutputStream.writeInt(bArrF.length);
        objectOutputStream.write(bArrF);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.google.android.libraries.navigation.internal.adh.cy, java.lang.Object] */
    public final cy d(dg dgVar, cy cyVar) {
        cy cyVar2 = this.f26053a;
        if (cyVar2 != null) {
            return cyVar2;
        }
        synchronized (this) {
            try {
                cy cyVar3 = this.f26053a;
                if (cyVar3 != null) {
                    return cyVar3;
                }
                byte[] bArr = this.f26054b;
                ar.q(bArr);
                try {
                    ?? I = dgVar.i(bArr, com.google.android.libraries.navigation.internal.adh.ar.b());
                    this.f26053a = I;
                    this.f26054b = null;
                    return I;
                } catch (cc unused) {
                    return cyVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(f(), ((b) obj).f());
    }

    public final int hashCode() {
        return Arrays.hashCode(f());
    }

    public final synchronized String toString() {
        String string;
        try {
            if (this.f26053a == null) {
                byte[] bArr = this.f26054b;
                ar.q(bArr);
                string = Arrays.toString(bArr);
            } else {
                string = this.f26053a.toString();
            }
        } catch (Throwable th) {
            throw th;
        }
        return com.google.android.libraries.navigation.internal.b.b.g(string, "SerializableProto{", "}");
    }

    public b(cy cyVar) {
        this.f26054b = null;
        this.f26053a = cyVar;
    }
}
