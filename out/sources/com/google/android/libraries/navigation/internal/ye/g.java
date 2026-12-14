package com.google.android.libraries.navigation.internal.ye;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends q implements z {
    protected g(Level level) {
        super(level);
    }

    @Override // com.google.android.libraries.navigation.internal.ye.q
    protected final com.google.android.libraries.navigation.internal.yl.d a() {
        return com.google.android.libraries.navigation.internal.yl.b.f40484a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [com.google.android.libraries.navigation.internal.ye.ah] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.google.android.libraries.navigation.internal.ye.ah] */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.google.android.libraries.navigation.internal.ye.ak] */
    @Override // com.google.android.libraries.navigation.internal.ye.q
    protected final boolean b(u uVar) {
        int iA;
        int i7;
        ah ahVar;
        ?? r11;
        com.google.android.libraries.navigation.internal.yg.n nVarI = i();
        int iB = nVarI.b();
        for (int i8 = 0; i8 < iB; i8++) {
            if (nVarI.c(i8).f40244a == "eye3tag") {
                if (nVarI.d(o.f40275a) != null) {
                    break;
                }
                ac acVar = o.f40283i;
                if (nVarI.d(acVar) != null) {
                    break;
                }
                n(acVar, an.SMALL);
                break;
            }
        }
        p pVar = this.f40288c;
        if (pVar != null) {
            if (uVar != null) {
                ah ahVarB = f.b(pVar, uVar, this.f40287b);
                p pVar2 = this.f40288c;
                w wVar = c.f40269a;
                Integer num = (Integer) pVar2.d(o.f40276b);
                if (num == null) {
                    ahVar = null;
                } else {
                    c cVar = (c) c.f40269a.b(uVar, pVar2);
                    AtomicLong atomicLong = cVar.f40270b;
                    ahVar = cVar;
                    if (atomicLong.incrementAndGet() < num.intValue()) {
                        ahVar = ah.f40254c;
                    }
                }
                ah ahVarC = ah.c(ahVarB, ahVar);
                p pVar3 = this.f40288c;
                w wVar2 = ak.f40256a;
                Integer num2 = (Integer) pVar3.d(o.f40277c);
                if (num2 == null || num2.intValue() <= 0) {
                    r11 = 0;
                } else {
                    r11 = (ak) ak.f40256a.b(uVar, pVar3);
                    if ((((Random) ak.f40257b.get()).nextInt(num2.intValue()) == 0 ? r11.f40258e.incrementAndGet() : r11.f40258e.get()) <= 0) {
                        r11 = ah.f40254c;
                    }
                }
                ah ahVarC2 = ah.c(ahVarC, r11);
                this.f40289d = ahVarC2;
                if (ahVarC2 == ah.f40254c) {
                    return false;
                }
            }
            p pVar4 = this.f40288c;
            ac acVar2 = o.f40283i;
            an anVar = (an) pVar4.d(acVar2);
            if (anVar != null) {
                p pVar5 = this.f40288c;
                if (pVar5 != null && (iA = pVar5.a(acVar2)) >= 0) {
                    int i9 = iA + iA;
                    int i10 = i9 + 2;
                    while (true) {
                        i7 = pVar5.f40285b;
                        if (i10 >= i7 + i7) {
                            break;
                        }
                        Object obj = pVar5.f40284a[i10];
                        if (!obj.equals(acVar2)) {
                            Object[] objArr = pVar5.f40284a;
                            objArr[i9] = obj;
                            objArr[i9 + 1] = objArr[i10 + 1];
                            i9 += 2;
                        }
                        i10 += 2;
                    }
                    pVar5.f40285b = i7 - ((i10 - i9) >> 1);
                    while (i9 < i10) {
                        pVar5.f40284a[i9] = null;
                        i9++;
                    }
                }
                com.google.android.libraries.navigation.internal.yg.n nVarI2 = i();
                ac acVar3 = o.f40275a;
                Throwable th = (Throwable) nVarI2.d(acVar3);
                int i11 = anVar.f40268f;
                if (i11 <= 0 && i11 != -1) {
                    throw new IllegalArgumentException("invalid maximum depth: 0");
                }
                n(acVar3, new x(th, anVar, com.google.android.libraries.navigation.internal.ym.a.f40489a.b(q.class, i11)));
            }
        }
        return true;
    }
}
