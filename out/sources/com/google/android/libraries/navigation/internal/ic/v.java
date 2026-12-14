package com.google.android.libraries.navigation.internal.ic;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.maps.android.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class v implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f26195b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ic.v");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b f26196a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Serializable f26197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient boolean f26198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient boolean f26199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient List f26200f;

    public v(b bVar, Serializable serializable, boolean z6, boolean z7) {
        int i7 = er.f39868d;
        this.f26200f = lr.f40142a;
        if (bVar != null) {
            this.f26196a = bVar;
        }
        this.f26197c = serializable;
        this.f26198d = z6;
        this.f26199e = z7;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        if (!(objectInputStream instanceof w)) {
            throw new IOException("Deserialize StorageReferences using GmmStorage#getSerializable: ".concat(toString()));
        }
        objectInputStream.defaultReadObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        if (!(objectOutputStream instanceof x)) {
            throw new IOException("Serialize StorageReferences using GmmStorage#putSerializable: ".concat(toString()));
        }
        objectOutputStream.defaultWriteObject();
    }

    public final synchronized Serializable a() {
        while (!this.f26198d) {
            try {
                wait();
            } catch (InterruptedException e7) {
                throw new RuntimeException(e7);
            }
        }
        return this.f26197c;
    }

    final synchronized void b(Serializable serializable) {
        ap.GMM_STORAGE.f();
        if (!this.f26198d) {
            this.f26197c = serializable;
            this.f26198d = true;
            notifyAll();
            if (!this.f26200f.isEmpty()) {
                ((com.google.android.libraries.navigation.internal.ye.h) f26195b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 646)).p("scheduleNotifyStorageListeners: storageListeners is non-empty, but uiExecutor is null");
            }
        }
    }

    public final synchronized void c(final h hVar) {
        ar.q(this.f26196a);
        if (this.f26199e) {
            this.f26199e = false;
            final b bVar = this.f26196a;
            final Serializable serializable = this.f26197c;
            hVar.f26162c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ic.f
                @Override // java.lang.Runnable
                public final void run() {
                    ap.GMM_STORAGE.f();
                    h hVar2 = hVar;
                    t tVar = bVar;
                    Serializable serializable2 = serializable;
                    try {
                        if (serializable2 == null) {
                            hVar2.f26161b.c(tVar);
                            return;
                        }
                        String str = hVar2.f26163d;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        x xVar = new x(byteArrayOutputStream, hVar2);
                        try {
                            xVar.a();
                            xVar.writeUTF(serializable2.getClass().getName());
                            xVar.writeByte(1);
                            if (str != null) {
                                xVar.writeUTF(str);
                            }
                            if (serializable2 instanceof u) {
                                ((u) serializable2).b();
                            } else {
                                xVar.writeObject(serializable2);
                            }
                            xVar.close();
                            hVar2.f26161b.a(tVar, byteArrayOutputStream.toByteArray());
                        } catch (Throwable th) {
                            try {
                                xVar.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Exception e7) {
                        ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) h.f26160a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F(633)).s("Failed to save item: %s", serializable2 == null ? BuildConfig.TRAVIS : serializable2.toString());
                    }
                }
            });
        }
    }

    public final String toString() {
        return "StorageReference(" + String.valueOf(this.f26197c) + ")";
    }
}
