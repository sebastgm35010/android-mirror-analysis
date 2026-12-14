package com.google.android.libraries.navigation.internal.adh;

import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bi<MessageType extends bi<MessageType, BuilderType>, BuilderType extends bb<MessageType, BuilderType>> extends c<MessageType, BuilderType> {
    public static final Map al = new ConcurrentHashMap();
    public int am = -1;
    protected eg an = eg.f15265a;

    static Object A(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e7);
        } catch (InvocationTargetException e8) {
            Throwable cause = e8.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static void E(Class cls, bi biVar) {
        biVar.D();
        al.put(cls, biVar);
    }

    protected static final boolean F(bi biVar, boolean z6) {
        byte bByteValue = ((Byte) biVar.H(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zL = di.f15213a.b(biVar).l(biVar);
        if (z6) {
            biVar.a(2, true != zL ? null : biVar);
        }
        return zL;
    }

    public static void I(bi biVar) throws cc {
        if (biVar != null && !biVar.al()) {
            throw new ee().a();
        }
    }

    public static bh J(cy cyVar, cy cyVar2, int i7, es esVar, Class cls) {
        return new bh(cyVar, Collections.emptyList(), cyVar2, new bg(null, i7, esVar, true));
    }

    public static bh s(ap apVar) {
        return (bh) apVar;
    }

    public static bh t(cy cyVar, Object obj, cy cyVar2, bn bnVar, int i7, es esVar, Class cls) {
        return new bh(cyVar, obj, cyVar2, new bg(bnVar, i7, esVar, false));
    }

    public static bi v(bi biVar, byte[] bArr, int i7, int i8, ar arVar) throws cc {
        if (i8 == 0) {
            return biVar;
        }
        bi biVarU = biVar.u();
        try {
            dr drVarB = di.f15213a.b(biVarU);
            drVarB.i(biVarU, bArr, i7, i7 + i8, new h(arVar));
            drVarB.f(biVarU);
            return biVarU;
        } catch (cc e7) {
            if (e7.f15145a) {
                throw new cc(e7);
            }
            throw e7;
        } catch (ee e8) {
            throw e8.a();
        } catch (IOException e9) {
            if (e9.getCause() instanceof cc) {
                throw ((cc) e9.getCause());
            }
            throw new cc(e9);
        } catch (IndexOutOfBoundsException unused) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static bq w(bq bqVar) {
        int size = bqVar.size();
        return bqVar.e(size == 0 ? 10 : size + size);
    }

    public static bt x(bt btVar) {
        int size = btVar.size();
        return btVar.e(size == 0 ? 10 : size + size);
    }

    public static bz y(bz bzVar) {
        int size = bzVar.size();
        return bzVar.e(size == 0 ? 10 : size + size);
    }

    protected final void C() {
        di.f15213a.b(this).f(this);
        D();
    }

    final void D() {
        this.am &= Integer.MAX_VALUE;
    }

    public final boolean G() {
        return (this.am & Integer.MIN_VALUE) != 0;
    }

    public final Object H(int i7) {
        return a(i7, null);
    }

    protected abstract Object a(int i7, Object obj);

    @Override // com.google.android.libraries.navigation.internal.adh.cy
    public final /* synthetic */ cx aH() {
        bb bbVar = (bb) H(5);
        bbVar.z(this);
        return bbVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cy
    public final void aI(ai aiVar) throws IOException {
        dr drVarB = di.f15213a.b(this);
        aj ajVar = aiVar.f15056f;
        if (ajVar == null) {
            ajVar = new aj(aiVar);
        }
        drVarB.j(this, ajVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cz
    public final /* synthetic */ cy ah() {
        return (bi) H(6);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cy
    public final /* synthetic */ cx ak() {
        return (bb) H(5);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cz
    public final boolean al() {
        return F(this, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return di.f15213a.b(this).k(this, (bi) obj);
        }
        return false;
    }

    public final int hashCode() {
        if (G()) {
            return n();
        }
        int i7 = this.ak;
        if (i7 != 0) {
            return i7;
        }
        int iN = n();
        this.ak = iN;
        return iN;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.c
    public final int j(dr drVar) {
        if (G()) {
            int iO = o(drVar);
            if (iO >= 0) {
                return iO;
            }
            throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO, "serialized size must be non-negative, was "));
        }
        int i7 = this.am & Integer.MAX_VALUE;
        if (i7 != Integer.MAX_VALUE) {
            return i7;
        }
        int iO2 = o(drVar);
        if (iO2 < 0) {
            throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO2, "serialized size must be non-negative, was "));
        }
        this.am = (this.am & Integer.MIN_VALUE) | iO2;
        return iO2;
    }

    public final int n() {
        return di.f15213a.b(this).b(this);
    }

    public final int o(dr drVar) {
        return drVar == null ? di.f15213a.b(this).a(this) : drVar.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cy
    public final int p() {
        int iO;
        if (G()) {
            iO = o(null);
            if (iO < 0) {
                throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO, "serialized size must be non-negative, was "));
            }
        } else {
            iO = this.am & Integer.MAX_VALUE;
            if (iO == Integer.MAX_VALUE) {
                iO = o(null);
                if (iO < 0) {
                    throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO, "serialized size must be non-negative, was "));
                }
                this.am = (this.am & Integer.MIN_VALUE) | iO;
            }
        }
        return iO;
    }

    public final bb q() {
        return (bb) H(5);
    }

    public final bb r(bi biVar) {
        bb bbVarQ = q();
        bbVarQ.z(biVar);
        return bbVarQ;
    }

    public final String toString() {
        String string = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        da.b(this, sb, 0);
        return sb.toString();
    }

    public final bi u() {
        return (bi) H(4);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cy
    public final dg z() {
        return (dg) H(7);
    }
}
