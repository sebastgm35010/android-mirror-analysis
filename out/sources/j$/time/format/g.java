package j$.time.format;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h[] f48234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f48235b;

    g(ArrayList arrayList, boolean z6) {
        this((h[]) arrayList.toArray(new h[arrayList.size()]), z6);
    }

    g(h[] hVarArr, boolean z6) {
        this.f48234a = hVarArr;
        this.f48235b = z6;
    }

    public final g a() {
        return !this.f48235b ? this : new g(this.f48234a, false);
    }

    @Override // j$.time.format.h
    public final boolean n(s sVar, StringBuilder sb) {
        int length = sb.length();
        boolean z6 = this.f48235b;
        if (z6) {
            sVar.g();
        }
        try {
            for (h hVar : this.f48234a) {
                if (!hVar.n(sVar, sb)) {
                    sb.setLength(length);
                    return true;
                }
            }
            return true;
        } finally {
            if (z6) {
                sVar.a();
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        h[] hVarArr = this.f48234a;
        if (hVarArr != null) {
            boolean z6 = this.f48235b;
            sb.append(z6 ? "[" : "(");
            for (h hVar : hVarArr) {
                sb.append(hVar);
            }
            sb.append(z6 ? "]" : ")");
        }
        return sb.toString();
    }
}
