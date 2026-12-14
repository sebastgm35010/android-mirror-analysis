package com.google.android.libraries.navigation.internal.ff;

import com.google.android.libraries.navigation.internal.aco.gg;
import com.google.android.libraries.navigation.internal.aco.gh;
import com.google.android.libraries.navigation.internal.aco.gu;
import com.google.android.libraries.navigation.internal.aco.ho;
import com.google.android.libraries.navigation.internal.aco.ht;
import com.google.android.libraries.navigation.internal.aco.hu;
import com.google.android.libraries.navigation.internal.aco.hz;
import com.google.android.libraries.navigation.internal.aco.ic;
import com.google.android.libraries.navigation.internal.aco.jz;
import com.google.android.libraries.navigation.internal.aco.kg;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.aef.dy;
import com.google.android.libraries.navigation.internal.aef.dz;
import com.google.android.libraries.navigation.internal.aef.ea;
import com.google.android.libraries.navigation.internal.aef.eb;
import com.google.android.libraries.navigation.internal.aef.hf;
import com.google.android.libraries.navigation.internal.aef.hl;
import com.google.android.libraries.navigation.internal.aef.hp;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.aef.ig;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.google.android.libraries.navigation.internal.jv.l;
import com.google.android.libraries.navigation.internal.mb.b;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final id f24378a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ij f24379d;

    public a(b bVar, id idVar, ij ijVar) {
        super(bVar);
        this.f24378a = idVar;
        int i7 = 5;
        bb bbVar = (bb) ijVar.H(5);
        bbVar.z(ijVar);
        ig igVar = (ig) bbVar;
        hp hpVar = ijVar.f17219c;
        hl hlVar = (hpVar == null ? hp.f17126a : hpVar).f17129c;
        hlVar = hlVar == null ? hl.f17090a : hlVar;
        bb bbVar2 = (bb) hlVar.H(5);
        bbVar2.z(hlVar);
        hf hfVar = (hf) bbVar2;
        int i8 = 0;
        while (i8 < ((hl) hfVar.f15117b).f17094d.size()) {
            kg kgVarC = hfVar.c(i8);
            bb bbVar3 = (bb) kgVarC.H(i7);
            bbVar3.z(kgVarC);
            jz jzVar = (jz) bbVar3;
            int i9 = 0;
            while (true) {
                ho hoVar = null;
                if (i9 >= ((kg) jzVar.f15117b).f14347h.size()) {
                    break;
                }
                gh ghVarC = jzVar.c(i9);
                bb bbVar4 = (bb) ghVarC.H(i7);
                bbVar4.z(ghVarC);
                gg ggVar = (gg) bbVar4;
                int i10 = 0;
                while (i10 < ((gh) ggVar.f15117b).f13943e.size()) {
                    hz hzVarC = ggVar.c(i10);
                    bb bbVar5 = (bb) hzVarC.H(i7);
                    bbVar5.z(hzVarC);
                    hu huVar = (hu) bbVar5;
                    int i11 = 0;
                    while (i11 < ((hz) huVar.f15117b).f14122d.size()) {
                        ht htVarC = huVar.c(i11);
                        bb bbVar6 = (bb) htVarC.H(i7);
                        bbVar6.z(htVarC);
                        gu guVar = (gu) bbVar6;
                        com.google.android.libraries.navigation.internal.aco.id idVar2 = ((ht) guVar.f15117b).f14086d;
                        com.google.android.libraries.navigation.internal.aco.id idVarN = n(idVar2 == null ? com.google.android.libraries.navigation.internal.aco.id.f14135a : idVar2);
                        if (!guVar.f15117b.G()) {
                            guVar.x();
                        }
                        ht htVar = (ht) guVar.f15117b;
                        idVarN.getClass();
                        htVar.f14086d = idVarN;
                        htVar.f14084b |= 2;
                        if (!guVar.f15117b.G()) {
                            guVar.x();
                        }
                        bi biVar = guVar.f15117b;
                        ht htVar2 = (ht) biVar;
                        htVar2.f14088f = hoVar;
                        htVar2.f14084b &= -9;
                        if (!biVar.G()) {
                            guVar.x();
                        }
                        bi biVar2 = guVar.f15117b;
                        ht htVar3 = (ht) biVar2;
                        htVar3.f14089g = null;
                        htVar3.f14084b &= -17;
                        if (!biVar2.G()) {
                            guVar.x();
                        }
                        bi biVar3 = guVar.f15117b;
                        ht htVar4 = (ht) biVar3;
                        htVar4.f14090h = null;
                        htVar4.f14084b &= -33;
                        if (!biVar3.G()) {
                            guVar.x();
                        }
                        bi biVar4 = guVar.f15117b;
                        dj djVar = dj.f15216a;
                        ((ht) biVar4).f14097o = djVar;
                        if (!biVar4.G()) {
                            guVar.x();
                        }
                        bi biVar5 = guVar.f15117b;
                        ((ht) biVar5).f14098p = djVar;
                        if (!biVar5.G()) {
                            guVar.x();
                        }
                        bi biVar6 = guVar.f15117b;
                        ht htVar5 = (ht) biVar6;
                        htVar5.f14099q = null;
                        htVar5.f14084b &= -4097;
                        if (!biVar6.G()) {
                            guVar.x();
                        }
                        bi biVar7 = guVar.f15117b;
                        ((ht) biVar7).f14100r = djVar;
                        if (!biVar7.G()) {
                            guVar.x();
                        }
                        ((ht) guVar.f15117b).f14104v = djVar;
                        huVar.e(i11, (ht) guVar.v());
                        i11++;
                        i7 = 5;
                        hoVar = null;
                    }
                    com.google.android.libraries.navigation.internal.aco.id idVar3 = ((hz) huVar.f15117b).f14121c;
                    com.google.android.libraries.navigation.internal.aco.id idVarN2 = n(idVar3 == null ? com.google.android.libraries.navigation.internal.aco.id.f14135a : idVar3);
                    if (!huVar.f15117b.G()) {
                        huVar.x();
                    }
                    hz hzVar = (hz) huVar.f15117b;
                    idVarN2.getClass();
                    hzVar.f14121c = idVarN2;
                    hzVar.f14120b |= 2;
                    if (!huVar.f15117b.G()) {
                        huVar.x();
                    }
                    bi biVar8 = huVar.f15117b;
                    hz hzVar2 = (hz) biVar8;
                    hzVar2.f14123e = null;
                    hzVar2.f14120b &= -9;
                    if (!biVar8.G()) {
                        huVar.x();
                    }
                    hz hzVar3 = (hz) huVar.f15117b;
                    hzVar3.f14124f = null;
                    hzVar3.f14120b &= -33;
                    ggVar.e(i10, (hz) huVar.v());
                    i10++;
                    i7 = 5;
                    hoVar = null;
                }
                com.google.android.libraries.navigation.internal.aco.id idVar4 = ((gh) ggVar.f15117b).f13941c;
                com.google.android.libraries.navigation.internal.aco.id idVarN3 = n(idVar4 == null ? com.google.android.libraries.navigation.internal.aco.id.f14135a : idVar4);
                if (!ggVar.f15117b.G()) {
                    ggVar.x();
                }
                gh ghVar = (gh) ggVar.f15117b;
                idVarN3.getClass();
                ghVar.f13941c = idVarN3;
                ghVar.f13940b |= 1;
                jzVar.f(i9, (gh) ggVar.v());
                i9++;
                i7 = 5;
            }
            com.google.android.libraries.navigation.internal.aco.id idVar5 = ((kg) jzVar.f15117b).f14346g;
            com.google.android.libraries.navigation.internal.aco.id idVarN4 = n(idVar5 == null ? com.google.android.libraries.navigation.internal.aco.id.f14135a : idVar5);
            if (!jzVar.f15117b.G()) {
                jzVar.x();
            }
            kg kgVar = (kg) jzVar.f15117b;
            idVarN4.getClass();
            kgVar.f14346g = idVarN4;
            kgVar.f14341b |= 16;
            if (!jzVar.f15117b.G()) {
                jzVar.x();
            }
            kg kgVar2 = (kg) jzVar.f15117b;
            kgVar2.f14348i = null;
            kgVar2.f14341b &= -33;
            int size = hfVar.d(kgVarC.f14351l).f17079c.size();
            if (!jzVar.f15117b.G()) {
                jzVar.x();
            }
            bi biVar9 = jzVar.f15117b;
            kg kgVar3 = (kg) biVar9;
            kgVar3.f14341b |= 512;
            kgVar3.f14351l = size;
            if (!biVar9.G()) {
                jzVar.x();
            }
            bi biVar10 = jzVar.f15117b;
            kg kgVar4 = (kg) biVar10;
            kgVar4.f14354o = null;
            kgVar4.f14341b &= -32769;
            if (!biVar10.G()) {
                jzVar.x();
            }
            bi biVar11 = jzVar.f15117b;
            kg kgVar5 = (kg) biVar11;
            kgVar5.f14341b &= -2097153;
            kg kgVar6 = kg.f14340a;
            kgVar5.f14359t = kgVar6.f14359t;
            if (!biVar11.G()) {
                jzVar.x();
            }
            kg kgVar7 = (kg) jzVar.f15117b;
            kgVar7.f14341b &= -4194305;
            kgVar7.f14360u = kgVar6.f14360u;
            hfVar.h(i8, (kg) jzVar.v());
            i8++;
            i7 = 5;
        }
        if (!hfVar.f15117b.G()) {
            hfVar.x();
        }
        ((hl) hfVar.f15117b).f17099i = dj.f15216a;
        hp hpVar2 = ijVar.f17219c;
        hpVar2 = hpVar2 == null ? hp.f17126a : hpVar2;
        bb bbVar7 = (bb) hpVar2.H(5);
        bbVar7.z(hpVar2);
        com.google.android.libraries.navigation.internal.aef.ho hoVar2 = (com.google.android.libraries.navigation.internal.aef.ho) bbVar7;
        if (!hoVar2.f15117b.G()) {
            hoVar2.x();
        }
        hp hpVar3 = (hp) hoVar2.f15117b;
        hl hlVar2 = (hl) hfVar.v();
        hlVar2.getClass();
        hpVar3.f17129c = hlVar2;
        hpVar3.f17128b |= 1;
        if (!igVar.f15117b.G()) {
            igVar.x();
        }
        ij ijVar2 = (ij) igVar.f15117b;
        hp hpVar4 = (hp) hoVar2.v();
        hpVar4.getClass();
        ijVar2.f17219c = hpVar4;
        ijVar2.f17218b |= 1;
        this.f24379d = (ij) igVar.v();
    }

    private static com.google.android.libraries.navigation.internal.aco.id n(com.google.android.libraries.navigation.internal.aco.id idVar) {
        bb bbVar = (bb) idVar.H(5);
        bbVar.z(idVar);
        ic icVar = (ic) bbVar;
        if (!icVar.f15117b.G()) {
            icVar.x();
        }
        bi biVar = icVar.f15117b;
        com.google.android.libraries.navigation.internal.aco.id idVar2 = (com.google.android.libraries.navigation.internal.aco.id) biVar;
        com.google.android.libraries.navigation.internal.aco.id idVar3 = com.google.android.libraries.navigation.internal.aco.id.f14135a;
        idVar2.f14137b &= -3;
        idVar2.f14139d = com.google.android.libraries.navigation.internal.aco.id.f14135a.f14139d;
        if (!biVar.G()) {
            icVar.x();
        }
        bi biVar2 = icVar.f15117b;
        com.google.android.libraries.navigation.internal.aco.id idVar4 = (com.google.android.libraries.navigation.internal.aco.id) biVar2;
        idVar4.f14147l = null;
        idVar4.f14137b &= -8193;
        if (!biVar2.G()) {
            icVar.x();
        }
        ((com.google.android.libraries.navigation.internal.aco.id) icVar.f15117b).f14148m = dj.f15216a;
        return icVar.v();
    }

    @Override // com.google.android.libraries.navigation.internal.jv.l
    public final eb a() {
        ea eaVar = (ea) eb.f16745a.q();
        if (!eaVar.f15117b.G()) {
            eaVar.x();
        }
        eb ebVar = (eb) eaVar.f15117b;
        ebVar.f16747b |= 1;
        ebVar.f16750e = 142;
        dy dyVar = (dy) dz.f16738a.q();
        id idVar = this.f24378a;
        if (!dyVar.f15117b.G()) {
            dyVar.x();
        }
        bi biVar = dyVar.f15117b;
        dz dzVar = (dz) biVar;
        dzVar.f16741c = idVar;
        dzVar.f16740b |= 1;
        ij ijVar = this.f24379d;
        if (!biVar.G()) {
            dyVar.x();
        }
        dz dzVar2 = (dz) dyVar.f15117b;
        ijVar.getClass();
        dzVar2.f16742d = ijVar;
        dzVar2.f16740b |= 2;
        if (!eaVar.f15117b.G()) {
            eaVar.x();
        }
        eb ebVar2 = (eb) eaVar.f15117b;
        dz dzVar3 = (dz) dyVar.v();
        dzVar3.getClass();
        ebVar2.f16749d = dzVar3;
        ebVar2.f16748c = 3;
        return (eb) eaVar.v();
    }
}
