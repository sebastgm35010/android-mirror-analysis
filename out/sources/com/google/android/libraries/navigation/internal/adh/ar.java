package com.google.android.libraries.navigation.internal.adh;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ar f15069a = new ar(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f15070b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile ar f15071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f15072d;

    public ar() {
        this.f15072d = new HashMap();
    }

    public static ar b() {
        ar arVar = f15071c;
        if (arVar != null) {
            return arVar;
        }
        synchronized (ar.class) {
            try {
                ar arVar2 = f15071c;
                if (arVar2 != null) {
                    return arVar2;
                }
                di diVar = di.f15213a;
                ar arVarB = az.b(ar.class);
                f15071c = arVarB;
                return arVarB;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ar c() {
        di diVar = di.f15213a;
        return new ar();
    }

    public bh a(cy cyVar, int i7) {
        return (bh) this.f15072d.get(new aq(cyVar, i7));
    }

    public final void d(bh bhVar) {
        this.f15072d.put(new aq(bhVar.f15123a, bhVar.a()), bhVar);
    }

    public ar(byte[] bArr) {
        this.f15072d = Collections.emptyMap();
    }
}
