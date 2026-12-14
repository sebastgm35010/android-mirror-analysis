package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.LatLng;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class gn extends com.google.android.libraries.navigation.internal.aae.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public gl f6812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LatLng f6813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f6814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private gm[] f6815e = null;

    public gn(LatLng latLng, float f7) {
        this.f6813c = latLng;
        this.f6814d = f7;
    }

    private static int m(double d7) {
        return (int) Math.round(d7 * 1000000.0d);
    }

    private static com.google.android.libraries.navigation.internal.aeg.z n(LatLng latLng) {
        com.google.android.libraries.navigation.internal.aeg.y yVar = (com.google.android.libraries.navigation.internal.aeg.y) com.google.android.libraries.navigation.internal.aeg.z.f18100a.q();
        int iM = m(latLng.latitude);
        if (!yVar.f15117b.G()) {
            yVar.x();
        }
        com.google.android.libraries.navigation.internal.aeg.z zVar = (com.google.android.libraries.navigation.internal.aeg.z) yVar.f15117b;
        zVar.f18102b |= 1;
        zVar.f18103c = iM;
        int iM2 = m(latLng.longitude);
        if (!yVar.f15117b.G()) {
            yVar.x();
        }
        com.google.android.libraries.navigation.internal.aeg.z zVar2 = (com.google.android.libraries.navigation.internal.aeg.z) yVar.f15117b;
        zVar2.f18102b |= 2;
        zVar2.f18104d = iM2;
        return (com.google.android.libraries.navigation.internal.aeg.z) yVar.v();
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h, com.google.android.libraries.navigation.internal.aae.n
    public final void a() {
        super.a();
        gl glVar = this.f6812b;
        if (glVar != null) {
            glVar.a(this);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final int h() {
        return 50;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void i(DataOutputStream dataOutputStream) throws IOException {
        com.google.android.libraries.navigation.internal.aef.fn fnVar = (com.google.android.libraries.navigation.internal.aef.fn) com.google.android.libraries.navigation.internal.aef.fo.f16916a.q();
        com.google.android.libraries.navigation.internal.aeg.s sVar = (com.google.android.libraries.navigation.internal.aeg.s) com.google.android.libraries.navigation.internal.aeg.v.f18084a.q();
        int i7 = com.google.android.libraries.navigation.internal.aeg.u.f18078a;
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        LatLng latLng = this.f6813c;
        com.google.android.libraries.navigation.internal.aeg.v vVar = (com.google.android.libraries.navigation.internal.aeg.v) sVar.f15117b;
        if (i7 == 0) {
            throw null;
        }
        vVar.f18087c = i7;
        vVar.f18086b |= 1;
        com.google.android.libraries.navigation.internal.aeg.z zVarN = n(latLng);
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.aeg.v vVar2 = (com.google.android.libraries.navigation.internal.aeg.v) sVar.f15117b;
        zVarN.getClass();
        vVar2.f18088d = zVarN;
        vVar2.f18086b |= 2;
        com.google.android.libraries.navigation.internal.aeg.v vVar3 = (com.google.android.libraries.navigation.internal.aeg.v) sVar.v();
        if (!fnVar.f15117b.G()) {
            fnVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.fo foVar = (com.google.android.libraries.navigation.internal.aef.fo) fnVar.f15117b;
        vVar3.getClass();
        foVar.f16919c = vVar3;
        foVar.f16918b |= 1;
        LatLng latLng2 = this.f6813c;
        float f7 = this.f6814d;
        com.google.android.libraries.navigation.internal.aeg.w wVar = (com.google.android.libraries.navigation.internal.aeg.w) com.google.android.libraries.navigation.internal.aeg.x.f18092a.q();
        com.google.android.libraries.navigation.internal.aeg.z zVarN2 = n(latLng2);
        if (!wVar.f15117b.G()) {
            wVar.x();
        }
        com.google.android.libraries.navigation.internal.aeg.x xVar = (com.google.android.libraries.navigation.internal.aeg.x) wVar.f15117b;
        zVarN2.getClass();
        xVar.f18095c = zVarN2;
        xVar.f18094b |= 1;
        int iM = m(1.0E-6d);
        if (!wVar.f15117b.G()) {
            wVar.x();
        }
        com.google.android.libraries.navigation.internal.aeg.x xVar2 = (com.google.android.libraries.navigation.internal.aeg.x) wVar.f15117b;
        xVar2.f18094b |= 2;
        xVar2.f18096d = iM;
        int iM2 = m(1.0E-6d);
        if (!wVar.f15117b.G()) {
            wVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = wVar.f15117b;
        com.google.android.libraries.navigation.internal.aeg.x xVar3 = (com.google.android.libraries.navigation.internal.aeg.x) biVar;
        xVar3.f18094b |= 4;
        xVar3.f18097e = iM2;
        if (f7 > 0.0f) {
            int i8 = (int) f7;
            if (!biVar.G()) {
                wVar.x();
            }
            com.google.android.libraries.navigation.internal.aeg.x xVar4 = (com.google.android.libraries.navigation.internal.aeg.x) wVar.f15117b;
            xVar4.f18094b |= 8;
            xVar4.f18098f = i8;
        }
        com.google.android.libraries.navigation.internal.aeg.x xVar5 = (com.google.android.libraries.navigation.internal.aeg.x) wVar.v();
        if (!fnVar.f15117b.G()) {
            fnVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.fo foVar2 = (com.google.android.libraries.navigation.internal.aef.fo) fnVar.f15117b;
        xVar5.getClass();
        foVar2.f16920d = xVar5;
        foVar2.f16918b |= 4;
        if (!fnVar.f15117b.G()) {
            fnVar.x();
        }
        com.google.android.libraries.navigation.internal.aef.fo foVar3 = (com.google.android.libraries.navigation.internal.aef.fo) fnVar.f15117b;
        foVar3.f16918b |= 8;
        foVar3.f16921e = true;
        com.google.android.libraries.navigation.internal.aad.u.f6120a.b(dataOutputStream, (com.google.android.libraries.navigation.internal.aef.fo) fnVar.v());
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void j(DataInputStream dataInputStream) throws IOException {
        com.google.android.libraries.navigation.internal.aef.fs fsVar = (com.google.android.libraries.navigation.internal.aef.fs) com.google.android.libraries.navigation.internal.aad.u.f6120a.a((com.google.android.libraries.navigation.internal.adh.dg) com.google.android.libraries.navigation.internal.aef.fs.f16930a.H(7), dataInputStream);
        int iA = com.google.android.libraries.navigation.internal.aef.fr.a(fsVar.f16932b);
        if (iA == 0) {
            iA = com.google.android.libraries.navigation.internal.aef.fr.f16925a;
        }
        if (iA == com.google.android.libraries.navigation.internal.aef.fr.f16925a) {
            this.f6815e = new gm[fsVar.f16933c.size()];
            int i7 = 0;
            for (com.google.android.libraries.navigation.internal.aef.fu fuVar : fsVar.f16933c) {
                String str = fuVar.f16939b.size() > 0 ? (String) fuVar.f16939b.get(0) : "";
                if (fuVar.f16939b.size() > 1) {
                    str = (String) fuVar.f16939b.get(1);
                }
                this.f6815e[i7] = new gm(str);
                i7++;
            }
        }
    }

    public final int k() {
        gm[] gmVarArr = this.f6815e;
        if (gmVarArr != null) {
            return gmVarArr.length;
        }
        return 0;
    }

    @Nullable
    public final gm l() {
        gm[] gmVarArr = this.f6815e;
        if (gmVarArr.length <= 0) {
            return null;
        }
        return gmVarArr[0];
    }
}
