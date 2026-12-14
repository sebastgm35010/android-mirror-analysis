package com.google.android.libraries.navigation.internal.br;

import com.google.android.libraries.geo.mapcore.renderer.ax;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ax f20839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f20840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f20841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oj.t f20842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Optional f20843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f20844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f20845g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f20846h = 0.0f;

    public k(ax axVar, List list, com.google.android.libraries.navigation.internal.oj.t tVar, boolean z6, boolean z7, Optional optional) {
        this.f20839a = axVar;
        this.f20840b = list;
        this.f20841c = z6;
        this.f20842d = tVar;
        this.f20844f = z7;
        this.f20843e = optional;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float fExp;
        Optional optional = this.f20843e;
        com.google.android.libraries.navigation.internal.oj.t tVar = this.f20842d;
        if (this.f20844f) {
            fExp = 1.0f;
        } else {
            float fFloatValue = ((Float) optional.map(new Function() { // from class: com.google.android.libraries.navigation.internal.br.i
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Float.valueOf(((com.google.android.libraries.navigation.internal.nz.b) ((com.google.android.libraries.navigation.internal.qo.a) obj).a()).f29705e);
                }
            }).orElse(Float.valueOf(tVar.u().f30062k))).floatValue();
            boolean z6 = this.f20841c;
            float f7 = true != z6 ? 9 : 6;
            fExp = ((float) Math.exp((z6 ? com.google.android.libraries.navigation.internal.pl.l.f32006a : com.google.android.libraries.navigation.internal.pl.l.f32007b) * ((Math.min(Math.max(fFloatValue, f7), 18.0f) - f7) / (true == z6 ? 12 : 9)))) / 2.0f;
        }
        float f8 = -((Float) optional.map(new Function() { // from class: com.google.android.libraries.navigation.internal.br.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Float.valueOf(((com.google.android.libraries.navigation.internal.nz.b) ((com.google.android.libraries.navigation.internal.qo.a) obj).a()).f29702b);
            }
        }).orElse(Float.valueOf(tVar.u().f30064m))).floatValue();
        if (fExp == this.f20845g && f8 == this.f20846h) {
            return;
        }
        int i7 = 0;
        if (f8 != this.f20846h) {
            this.f20846h = f8;
            int i8 = 0;
            while (true) {
                List list = this.f20840b;
                if (i8 >= ((lr) list).f40144c) {
                    break;
                }
                com.google.android.libraries.navigation.internal.nu.i iVarC = ((com.google.android.libraries.navigation.internal.nu.j) list.get(i8)).c();
                iVarC.c(-this.f20846h, iVarC.f29515a);
                ((com.google.android.libraries.navigation.internal.nu.j) this.f20840b.get(i8)).d(iVarC);
                i8++;
            }
        }
        if (fExp != this.f20845g) {
            while (true) {
                List list2 = this.f20840b;
                if (i7 >= ((lr) list2).f40144c) {
                    break;
                }
                com.google.android.libraries.navigation.internal.nu.i iVarC2 = ((com.google.android.libraries.navigation.internal.nu.j) list2.get(i7)).c();
                iVarC2.d((iVarC2.f29516b.f3713b - this.f20845g) + fExp, com.google.android.libraries.navigation.internal.nu.h.PIXEL);
                ((com.google.android.libraries.navigation.internal.nu.j) this.f20840b.get(i7)).d(iVarC2);
                i7++;
            }
            this.f20845g = fExp;
        }
        this.f20839a.o();
    }
}
