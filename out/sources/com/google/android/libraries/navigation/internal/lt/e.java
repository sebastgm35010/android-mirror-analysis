package com.google.android.libraries.navigation.internal.lt;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.libraries.navigation.internal.kv.ac;
import com.google.android.libraries.navigation.internal.ls.l;
import com.google.android.libraries.navigation.internal.ls.o;
import com.google.android.libraries.navigation.internal.ls.s;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends com.google.android.libraries.navigation.internal.d.b implements f {
    public e() {
        super("com.google.android.gms.phenotype.internal.IPhenotypeCallbacks");
    }

    @Override // com.google.android.libraries.navigation.internal.d.b
    protected final boolean dispatchTransaction(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        switch (i7) {
            case 1:
                ac acVar = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                enforceNoDataAvail(parcel);
                j(acVar);
                return true;
            case 2:
                ac acVar2 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                enforceNoDataAvail(parcel);
                o(acVar2);
                return true;
            case 3:
                ac acVar3 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                enforceNoDataAvail(parcel);
                n(acVar3);
                return true;
            case 4:
                ac acVar4 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                com.google.android.libraries.navigation.internal.ls.c cVar = (com.google.android.libraries.navigation.internal.ls.c) com.google.android.libraries.navigation.internal.d.c.a(parcel, com.google.android.libraries.navigation.internal.ls.c.CREATOR);
                enforceNoDataAvail(parcel);
                f(acVar4, cVar);
                return true;
            case 5:
                ac acVar5 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                enforceNoDataAvail(parcel);
                a(acVar5);
                return true;
            case 6:
                ac acVar6 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                l lVar = (l) com.google.android.libraries.navigation.internal.d.c.a(parcel, l.CREATOR);
                enforceNoDataAvail(parcel);
                d(acVar6, lVar);
                return true;
            case 7:
                ac acVar7 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                com.google.android.libraries.navigation.internal.ls.e eVar = (com.google.android.libraries.navigation.internal.ls.e) com.google.android.libraries.navigation.internal.d.c.a(parcel, com.google.android.libraries.navigation.internal.ls.e.CREATOR);
                enforceNoDataAvail(parcel);
                b(acVar7, eVar);
                return true;
            case 8:
                ac acVar8 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                enforceNoDataAvail(parcel);
                c(acVar8);
                return true;
            case 9:
                ac acVar9 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                o oVar = (o) com.google.android.libraries.navigation.internal.d.c.a(parcel, o.CREATOR);
                enforceNoDataAvail(parcel);
                g(acVar9, oVar);
                return true;
            case 10:
                ac acVar10 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                com.google.android.libraries.navigation.internal.ls.c cVar2 = (com.google.android.libraries.navigation.internal.ls.c) com.google.android.libraries.navigation.internal.d.c.a(parcel, com.google.android.libraries.navigation.internal.ls.c.CREATOR);
                enforceNoDataAvail(parcel);
                e(acVar10, cVar2);
                return true;
            case 11:
                ac acVar11 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                parcel.readLong();
                enforceNoDataAvail(parcel);
                p(acVar11);
                return true;
            case 12:
                ac acVar12 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                enforceNoDataAvail(parcel);
                m(acVar12);
                return true;
            case 13:
                ac acVar13 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                s sVar = (s) com.google.android.libraries.navigation.internal.d.c.a(parcel, s.CREATOR);
                enforceNoDataAvail(parcel);
                i(acVar13, sVar);
                return true;
            case 14:
                ac acVar14 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                enforceNoDataAvail(parcel);
                k(acVar14);
                return true;
            case 15:
                ac acVar15 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                enforceNoDataAvail(parcel);
                l(acVar15);
                return true;
            case 16:
                ac acVar16 = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
                long j7 = parcel.readLong();
                enforceNoDataAvail(parcel);
                h(acVar16, j7);
                return true;
            default:
                return false;
        }
    }
}
