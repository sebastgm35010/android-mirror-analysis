package kotlin.jvm.internal;

import java.io.Serializable;
import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.4")
public class AdaptedFunctionReference implements FunctionBase, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Object f49081b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Class f49082f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final String f49083g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final String f49084h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final boolean f49085i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final int f49086j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final int f49087k0;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdaptedFunctionReference)) {
            return false;
        }
        AdaptedFunctionReference adaptedFunctionReference = (AdaptedFunctionReference) obj;
        return this.f49085i0 == adaptedFunctionReference.f49085i0 && this.f49086j0 == adaptedFunctionReference.f49086j0 && this.f49087k0 == adaptedFunctionReference.f49087k0 && Intrinsics.e(this.f49081b, adaptedFunctionReference.f49081b) && Intrinsics.e(this.f49082f0, adaptedFunctionReference.f49082f0) && this.f49083g0.equals(adaptedFunctionReference.f49083g0) && this.f49084h0.equals(adaptedFunctionReference.f49084h0);
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.f49086j0;
    }

    public int hashCode() {
        Object obj = this.f49081b;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f49082f0;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.f49083g0.hashCode()) * 31) + this.f49084h0.hashCode()) * 31) + (this.f49085i0 ? 1231 : 1237)) * 31) + this.f49086j0) * 31) + this.f49087k0;
    }

    public String toString() {
        return Reflection.l(this);
    }
}
