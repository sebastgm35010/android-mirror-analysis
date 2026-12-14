package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzasy {
    private final zzasx zza;

    private zzasy(zzasx zzasxVar) {
        byte[] bArr = zzaud.zzd;
        this.zza = zzasxVar;
        zzasxVar.zze = this;
    }

    public static zzasy zza(zzasx zzasxVar) {
        zzasy zzasyVar = zzasxVar.zze;
        return zzasyVar != null ? zzasyVar : new zzasy(zzasxVar);
    }

    public final void zzA(int i7, List list, boolean z6) throws IOException {
        int i8 = 0;
        if (!z6) {
            while (i8 < list.size()) {
                this.zza.zzj(i7, ((Long) list.get(i8)).longValue());
                i8++;
            }
            return;
        }
        this.zza.zzs(i7, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            ((Long) list.get(i10)).longValue();
            i9 += 8;
        }
        this.zza.zzu(i9);
        while (i8 < list.size()) {
            this.zza.zzk(((Long) list.get(i8)).longValue());
            i8++;
        }
    }

    public final void zzB(int i7, int i8) throws IOException {
        this.zza.zzt(i7, (i8 >> 31) ^ (i8 + i8));
    }

    public final void zzC(int i7, List list, boolean z6) throws IOException {
        int i8 = 0;
        if (!z6) {
            while (i8 < list.size()) {
                zzasx zzasxVar = this.zza;
                int iIntValue = ((Integer) list.get(i8)).intValue();
                zzasxVar.zzt(i7, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i8++;
            }
            return;
        }
        this.zza.zzs(i7, 2);
        int iZzB = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            int iIntValue2 = ((Integer) list.get(i9)).intValue();
            iZzB += zzasx.zzB((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        this.zza.zzu(iZzB);
        while (i8 < list.size()) {
            zzasx zzasxVar2 = this.zza;
            int iIntValue3 = ((Integer) list.get(i8)).intValue();
            zzasxVar2.zzu((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i8++;
        }
    }

    public final void zzD(int i7, long j7) throws IOException {
        this.zza.zzv(i7, (j7 >> 63) ^ (j7 + j7));
    }

    public final void zzE(int i7, List list, boolean z6) throws IOException {
        int i8 = 0;
        if (!z6) {
            while (i8 < list.size()) {
                zzasx zzasxVar = this.zza;
                long jLongValue = ((Long) list.get(i8)).longValue();
                zzasxVar.zzv(i7, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i8++;
            }
            return;
        }
        this.zza.zzs(i7, 2);
        int iZzC = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            long jLongValue2 = ((Long) list.get(i9)).longValue();
            iZzC += zzasx.zzC((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        this.zza.zzu(iZzC);
        while (i8 < list.size()) {
            zzasx zzasxVar2 = this.zza;
            long jLongValue3 = ((Long) list.get(i8)).longValue();
            zzasxVar2.zzw((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i8++;
        }
    }

    @Deprecated
    public final void zzF(int i7) throws IOException {
        this.zza.zzs(i7, 3);
    }

    public final void zzG(int i7, String str) throws IOException {
        this.zza.zzq(i7, str);
    }

    public final void zzH(int i7, List list) throws IOException {
        int i8 = 0;
        if (!(list instanceof zzaun)) {
            while (i8 < list.size()) {
                this.zza.zzq(i7, (String) list.get(i8));
                i8++;
            }
            return;
        }
        zzaun zzaunVar = (zzaun) list;
        while (i8 < list.size()) {
            Object objZzf = zzaunVar.zzf(i8);
            if (objZzf instanceof String) {
                this.zza.zzq(i7, (String) objZzf);
            } else {
                this.zza.zzM(i7, (zzask) objZzf);
            }
            i8++;
        }
    }

    public final void zzI(int i7, int i8) throws IOException {
        this.zza.zzt(i7, i8);
    }

    public final void zzJ(int i7, List list, boolean z6) throws IOException {
        int i8 = 0;
        if (!z6) {
            while (i8 < list.size()) {
                this.zza.zzt(i7, ((Integer) list.get(i8)).intValue());
                i8++;
            }
            return;
        }
        this.zza.zzs(i7, 2);
        int iZzB = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            iZzB += zzasx.zzB(((Integer) list.get(i9)).intValue());
        }
        this.zza.zzu(iZzB);
        while (i8 < list.size()) {
            this.zza.zzu(((Integer) list.get(i8)).intValue());
            i8++;
        }
    }

    public final void zzK(int i7, long j7) throws IOException {
        this.zza.zzv(i7, j7);
    }

    public final void zzL(int i7, List list, boolean z6) throws IOException {
        int i8 = 0;
        if (!z6) {
            while (i8 < list.size()) {
                this.zza.zzv(i7, ((Long) list.get(i8)).longValue());
                i8++;
            }
            return;
        }
        this.zza.zzs(i7, 2);
        int iZzC = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            iZzC += zzasx.zzC(((Long) list.get(i9)).longValue());
        }
        this.zza.zzu(iZzC);
        while (i8 < list.size()) {
            this.zza.zzw(((Long) list.get(i8)).longValue());
            i8++;
        }
    }

    public final void zzb(int i7, boolean z6) throws IOException {
        this.zza.zzL(i7, z6);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void zzc(int i7, List list, boolean z6) throws IOException {
        int i8 = 0;
        if (!z6) {
            while (i8 < list.size()) {
                this.zza.zzL(i7, ((Boolean) list.get(i8)).booleanValue());
                i8++;
            }
            return;
        }
        this.zza.zzs(i7, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            ((Boolean) list.get(i10)).booleanValue();
            i9++;
        }
        this.zza.zzu(i9);
        while (i8 < list.size()) {
            this.zza.zzK(((Boolean) list.get(i8)).booleanValue() ? (byte) 1 : (byte) 0);
            i8++;
        }
    }

    public final void zzd(int i7, zzask zzaskVar) throws IOException {
        this.zza.zzM(i7, zzaskVar);
    }

    public final void zze(int i7, List list) throws IOException {
        for (int i8 = 0; i8 < list.size(); i8++) {
            this.zza.zzM(i7, (zzask) list.get(i8));
        }
    }

    public final void zzf(int i7, double d7) throws IOException {
        this.zza.zzj(i7, Double.doubleToRawLongBits(d7));
    }

    public final void zzg(int i7, List list, boolean z6) throws IOException {
        int i8 = 0;
        if (!z6) {
            while (i8 < list.size()) {
                this.zza.zzj(i7, Double.doubleToRawLongBits(((Double) list.get(i8)).doubleValue()));
                i8++;
            }
            return;
        }
        this.zza.zzs(i7, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            ((Double) list.get(i10)).doubleValue();
            i9 += 8;
        }
        this.zza.zzu(i9);
        while (i8 < list.size()) {
            this.zza.zzk(Double.doubleToRawLongBits(((Double) list.get(i8)).doubleValue()));
            i8++;
        }
    }

    @Deprecated
    public final void zzh(int i7) throws IOException {
        this.zza.zzs(i7, 4);
    }

    public final void zzi(int i7, int i8) throws IOException {
        this.zza.zzl(i7, i8);
    }

    public final void zzj(int i7, List list, boolean z6) throws IOException {
        int i8 = 0;
        if (!z6) {
            while (i8 < list.size()) {
                this.zza.zzl(i7, ((Integer) list.get(i8)).intValue());
                i8++;
            }
            return;
        }
        this.zza.zzs(i7, 2);
        int iZzC = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            iZzC += zzasx.zzC(((Integer) list.get(i9)).intValue());
        }
        this.zza.zzu(iZzC);
        while (i8 < list.size()) {
            this.zza.zzm(((Integer) list.get(i8)).intValue());
            i8++;
        }
    }

    public final void zzk(int i7, int i8) throws IOException {
        this.zza.zzh(i7, i8);
    }

    public final void zzl(int i7, List list, boolean z6) throws IOException {
        int i8 = 0;
        if (!z6) {
            while (i8 < list.size()) {
                this.zza.zzh(i7, ((Integer) list.get(i8)).intValue());
                i8++;
            }
            return;
        }
        this.zza.zzs(i7, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            ((Integer) list.get(i10)).intValue();
            i9 += 4;
        }
        this.zza.zzu(i9);
        while (i8 < list.size()) {
            this.zza.zzi(((Integer) list.get(i8)).intValue());
            i8++;
        }
    }

    public final void zzm(int i7, long j7) throws IOException {
        this.zza.zzj(i7, j7);
    }

    public final void zzn(int i7, List list, boolean z6) throws IOException {
        int i8 = 0;
        if (!z6) {
            while (i8 < list.size()) {
                this.zza.zzj(i7, ((Long) list.get(i8)).longValue());
                i8++;
            }
            return;
        }
        this.zza.zzs(i7, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            ((Long) list.get(i10)).longValue();
            i9 += 8;
        }
        this.zza.zzu(i9);
        while (i8 < list.size()) {
            this.zza.zzk(((Long) list.get(i8)).longValue());
            i8++;
        }
    }

    public final void zzo(int i7, float f7) throws IOException {
        this.zza.zzh(i7, Float.floatToRawIntBits(f7));
    }

    public final void zzp(int i7, List list, boolean z6) throws IOException {
        int i8 = 0;
        if (!z6) {
            while (i8 < list.size()) {
                this.zza.zzh(i7, Float.floatToRawIntBits(((Float) list.get(i8)).floatValue()));
                i8++;
            }
            return;
        }
        this.zza.zzs(i7, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            ((Float) list.get(i10)).floatValue();
            i9 += 4;
        }
        this.zza.zzu(i9);
        while (i8 < list.size()) {
            this.zza.zzi(Float.floatToRawIntBits(((Float) list.get(i8)).floatValue()));
            i8++;
        }
    }

    public final void zzq(int i7, Object obj, zzavt zzavtVar) throws IOException {
        zzasx zzasxVar = this.zza;
        zzasxVar.zzs(i7, 3);
        zzavtVar.zzj((zzavf) obj, zzasxVar.zze);
        zzasxVar.zzs(i7, 4);
    }

    public final void zzr(int i7, int i8) throws IOException {
        this.zza.zzl(i7, i8);
    }

    public final void zzs(int i7, List list, boolean z6) throws IOException {
        int i8 = 0;
        if (!z6) {
            while (i8 < list.size()) {
                this.zza.zzl(i7, ((Integer) list.get(i8)).intValue());
                i8++;
            }
            return;
        }
        this.zza.zzs(i7, 2);
        int iZzC = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            iZzC += zzasx.zzC(((Integer) list.get(i9)).intValue());
        }
        this.zza.zzu(iZzC);
        while (i8 < list.size()) {
            this.zza.zzm(((Integer) list.get(i8)).intValue());
            i8++;
        }
    }

    public final void zzt(int i7, long j7) throws IOException {
        this.zza.zzv(i7, j7);
    }

    public final void zzu(int i7, List list, boolean z6) throws IOException {
        int i8 = 0;
        if (!z6) {
            while (i8 < list.size()) {
                this.zza.zzv(i7, ((Long) list.get(i8)).longValue());
                i8++;
            }
            return;
        }
        this.zza.zzs(i7, 2);
        int iZzC = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            iZzC += zzasx.zzC(((Long) list.get(i9)).longValue());
        }
        this.zza.zzu(iZzC);
        while (i8 < list.size()) {
            this.zza.zzw(((Long) list.get(i8)).longValue());
            i8++;
        }
    }

    public final void zzv(int i7, Object obj, zzavt zzavtVar) throws IOException {
        this.zza.zzn(i7, (zzavf) obj, zzavtVar);
    }

    public final void zzw(int i7, Object obj) throws IOException {
        if (obj instanceof zzask) {
            this.zza.zzp(i7, (zzask) obj);
        } else {
            this.zza.zzo(i7, (zzavf) obj);
        }
    }

    public final void zzx(int i7, int i8) throws IOException {
        this.zza.zzh(i7, i8);
    }

    public final void zzy(int i7, List list, boolean z6) throws IOException {
        int i8 = 0;
        if (!z6) {
            while (i8 < list.size()) {
                this.zza.zzh(i7, ((Integer) list.get(i8)).intValue());
                i8++;
            }
            return;
        }
        this.zza.zzs(i7, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            ((Integer) list.get(i10)).intValue();
            i9 += 4;
        }
        this.zza.zzu(i9);
        while (i8 < list.size()) {
            this.zza.zzi(((Integer) list.get(i8)).intValue());
            i8++;
        }
    }

    public final void zzz(int i7, long j7) throws IOException {
        this.zza.zzj(i7, j7);
    }
}
