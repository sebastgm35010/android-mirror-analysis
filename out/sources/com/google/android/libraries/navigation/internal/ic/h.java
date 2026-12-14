package com.google.android.libraries.navigation.internal.ic;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.hu;
import com.google.android.libraries.navigation.internal.ze.bk;
import com.google.android.libraries.navigation.internal.ze.ch;
import java.io.ByteArrayInputStream;
import java.io.InvalidClassException;
import java.io.InvalidObjectException;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f26160a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ic.h");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i f26161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final bk f26162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ConcurrentMap f26164e = new hu().c().f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f26165f = new hu().c().f();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f26166g = new c();

    public h(i iVar, bk bkVar, String str) {
        new AtomicInteger(0);
        this.f26161b = iVar;
        this.f26162c = bkVar;
        this.f26163d = str;
    }

    private final synchronized Serializable e(r rVar, Serializable serializable) {
        Serializable serializable2 = (Serializable) this.f26165f.get(rVar);
        if (serializable2 != null) {
            return serializable2;
        }
        if (serializable != null) {
            this.f26165f.put(rVar, serializable);
        }
        return serializable;
    }

    private final synchronized Serializable f(r rVar) {
        return (Serializable) this.f26165f.get(rVar);
    }

    public final v a(b bVar) {
        v vVar = (v) this.f26164e.get(bVar);
        if (vVar != null) {
            return vVar;
        }
        final v vVar2 = new v(bVar, null, false, false);
        v vVar3 = (v) this.f26164e.putIfAbsent(bVar, vVar2);
        if (vVar3 != null) {
            return vVar3;
        }
        ar.q(vVar2.f26196a);
        final b bVar2 = vVar2.f26196a;
        this.f26162c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ic.e
            @Override // java.lang.Runnable
            public final void run() {
                vVar2.b(this.f26151a.c(bVar2));
            }
        });
        return vVar2;
    }

    @Deprecated
    public final Serializable b(q qVar) {
        final r rVar = new r(qVar);
        Serializable serializableF = f(rVar);
        if (serializableF != null) {
            return serializableF;
        }
        try {
            return e(rVar, (Serializable) this.f26162c.submit(new Callable() { // from class: com.google.android.libraries.navigation.internal.ic.d
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f26149a.c(rVar);
                }
            }).get());
        } catch (InterruptedException e7) {
            Thread.currentThread().interrupt();
            throw new com.google.android.libraries.navigation.internal.io.t(e7);
        } catch (ExecutionException e8) {
            throw new ch(e8.getCause());
        }
    }

    public final Serializable c(t tVar) {
        ap.GMM_STORAGE.f();
        byte[] bArrB = this.f26161b.b(tVar);
        if (bArrB == null) {
            return null;
        }
        try {
            String str = this.f26163d;
            w wVar = new w(new ByteArrayInputStream(bArrB), this);
            wVar.a();
            String utf = wVar.readUTF();
            byte b7 = wVar.readByte();
            if (b7 != 1) {
                throw new InvalidObjectException(com.google.android.libraries.navigation.internal.b.b.k(1, b7, "Object format version '", "' is not the required '", "'."));
            }
            String utf2 = wVar.readUTF();
            if (str.equals(utf2)) {
                Class<?> cls = Class.forName(utf);
                if (!u.class.isAssignableFrom(cls)) {
                    return (Serializable) wVar.readObject();
                }
                u uVar = (u) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                uVar.a();
                return uVar;
            }
            throw new InvalidObjectException("Object build number '" + utf2 + "' is not the required '" + str + "'.");
        } catch (Exception e7) {
            if ((e7 instanceof InvalidClassException) || (e7 instanceof IllegalArgumentException) || (e7 instanceof InvalidObjectException)) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 628)).p("Unable to deserialize storage item; this is expected after an app upgrade if the serialized format of this item changed.");
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 629)).p("Failed to load item");
            }
            this.f26161b.c(tVar);
            return null;
        }
    }

    public final void d(v vVar) {
        b bVar = vVar.f26196a;
        b bVarA = bVar == null ? this.f26166g.a() : new b(bVar.f26194b);
        vVar.f26196a = bVarA;
        this.f26164e.put(bVarA, vVar);
    }
}
