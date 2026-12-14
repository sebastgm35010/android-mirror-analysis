package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzcf extends zzbw {
    static final zzbw zza = new zzcf(null, new Object[0], 0);
    final transient Object[] zzb;
    private final transient Object zzc;
    private final transient int zzd;

    private zzcf(Object obj, Object[] objArr, int i7) {
        this.zzc = obj;
        this.zzb = objArr;
        this.zzd = i7;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x012c A[PHI: r4
  0x012c: PHI (r4v3 ??) = (r4v2 ??), (r4v4 short[]) binds: [B:72:0x018b, B:55:0x012a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3 */
    static zzcf zzg(int i7, Object[] objArr, zzbv zzbvVar) {
        int iHighestOneBit;
        short[] sArr;
        int i8 = i7;
        Object[] objArrCopyOf = objArr;
        if (i8 == 0) {
            return (zzcf) zza;
        }
        zzbu zzbuVar = null;
        ?? r6 = 0;
        zzbu zzbuVar2 = null;
        zzbu zzbuVar3 = null;
        if (i8 == 1) {
            Object obj = objArrCopyOf[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArrCopyOf[1];
            Objects.requireNonNull(obj2);
            zzbo.zza(obj, obj2);
            return new zzcf(null, objArrCopyOf, 1);
        }
        zzbg.zzb(i8, objArrCopyOf.length >> 1, "index");
        int iMax = Math.max(i8, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
        } else {
            iHighestOneBit = 1073741824;
            if (iMax >= 1073741824) {
                throw new IllegalArgumentException("collection too large");
            }
        }
        if (i8 == 1) {
            Object obj3 = objArrCopyOf[0];
            Objects.requireNonNull(obj3);
            Object obj4 = objArrCopyOf[1];
            Objects.requireNonNull(obj4);
            zzbo.zza(obj3, obj4);
            i8 = 1;
        } else {
            int i9 = iHighestOneBit - 1;
            byte b7 = -1;
            if (iHighestOneBit <= 128) {
                byte[] bArr = new byte[iHighestOneBit];
                Arrays.fill(bArr, (byte) -1);
                int i10 = 0;
                for (int i11 = 0; i11 < i8; i11++) {
                    int i12 = i10 + i10;
                    int i13 = i11 + i11;
                    Object obj5 = objArrCopyOf[i13];
                    Objects.requireNonNull(obj5);
                    Object obj6 = objArrCopyOf[i13 ^ 1];
                    Objects.requireNonNull(obj6);
                    zzbo.zza(obj5, obj6);
                    int iZza = zzbp.zza(obj5.hashCode());
                    while (true) {
                        int i14 = iZza & i9;
                        int i15 = bArr[i14] & 255;
                        if (i15 == 255) {
                            bArr[i14] = (byte) i12;
                            if (i10 < i11) {
                                objArrCopyOf[i12] = obj5;
                                objArrCopyOf[i12 ^ 1] = obj6;
                            }
                            i10++;
                            break;
                        }
                        if (obj5.equals(objArrCopyOf[i15 == true ? 1 : 0])) {
                            int i16 = ~i15;
                            Object obj7 = objArrCopyOf[i16 == true ? 1 : 0];
                            Objects.requireNonNull(obj7);
                            zzbu zzbuVar4 = new zzbu(obj5, obj6, obj7);
                            objArrCopyOf[i16 == true ? 1 : 0] = obj6;
                            zzbuVar2 = zzbuVar4;
                            break;
                        }
                        iZza = i14 + 1;
                    }
                }
                r6 = i10 == i8 ? bArr : new Object[]{bArr, Integer.valueOf(i10), zzbuVar2};
            } else if (iHighestOneBit <= 32768) {
                sArr = new short[iHighestOneBit];
                Arrays.fill(sArr, (short) -1);
                int i17 = 0;
                for (int i18 = 0; i18 < i8; i18++) {
                    int i19 = i17 + i17;
                    int i20 = i18 + i18;
                    Object obj8 = objArrCopyOf[i20];
                    Objects.requireNonNull(obj8);
                    Object obj9 = objArrCopyOf[i20 ^ 1];
                    Objects.requireNonNull(obj9);
                    zzbo.zza(obj8, obj9);
                    int iZza2 = zzbp.zza(obj8.hashCode());
                    while (true) {
                        int i21 = iZza2 & i9;
                        char c7 = (char) sArr[i21];
                        if (c7 == 65535) {
                            sArr[i21] = (short) i19;
                            if (i17 < i18) {
                                objArrCopyOf[i19] = obj8;
                                objArrCopyOf[i19 ^ 1] = obj9;
                            }
                            i17++;
                            break;
                        }
                        if (obj8.equals(objArrCopyOf[c7])) {
                            int i22 = c7 ^ 1;
                            Object obj10 = objArrCopyOf[i22 == true ? 1 : 0];
                            Objects.requireNonNull(obj10);
                            zzbu zzbuVar5 = new zzbu(obj8, obj9, obj10);
                            objArrCopyOf[i22 == true ? 1 : 0] = obj9;
                            zzbuVar3 = zzbuVar5;
                            break;
                        }
                        iZza2 = i21 + 1;
                    }
                }
                if (i17 == i8) {
                    r6 = sArr;
                } else {
                    r6 = new Object[]{sArr, Integer.valueOf(i17), zzbuVar3};
                }
            } else {
                sArr = new int[iHighestOneBit];
                Arrays.fill((int[]) sArr, -1);
                int i23 = 0;
                int i24 = 0;
                while (i23 < i8) {
                    int i25 = i24 + i24;
                    int i26 = i23 + i23;
                    Object obj11 = objArrCopyOf[i26];
                    Objects.requireNonNull(obj11);
                    Object obj12 = objArrCopyOf[i26 ^ 1];
                    Objects.requireNonNull(obj12);
                    zzbo.zza(obj11, obj12);
                    int iZza3 = zzbp.zza(obj11.hashCode());
                    while (true) {
                        int i27 = iZza3 & i9;
                        ?? r15 = sArr[i27];
                        if (r15 == b7) {
                            sArr[i27] = i25;
                            if (i24 < i23) {
                                objArrCopyOf[i25] = obj11;
                                objArrCopyOf[i25 ^ 1] = obj12;
                            }
                            i24++;
                            break;
                        }
                        if (obj11.equals(objArrCopyOf[r15])) {
                            int i28 = r15 ^ 1;
                            Object obj13 = objArrCopyOf[i28 == true ? 1 : 0];
                            Objects.requireNonNull(obj13);
                            zzbu zzbuVar6 = new zzbu(obj11, obj12, obj13);
                            objArrCopyOf[i28 == true ? 1 : 0] = obj12;
                            zzbuVar = zzbuVar6;
                            break;
                        }
                        iZza3 = i27 + 1;
                        b7 = -1;
                    }
                    i23++;
                    b7 = -1;
                }
                if (i24 == i8) {
                    r6 = sArr;
                } else {
                    r6 = new Object[]{sArr, Integer.valueOf(i24), zzbuVar};
                }
            }
        }
        boolean z6 = r6 instanceof Object[];
        ?? r7 = r6;
        if (z6) {
            Object[] objArr2 = (Object[]) r6;
            zzbu zzbuVar7 = (zzbu) objArr2[2];
            if (zzbvVar == null) {
                throw zzbuVar7.zza();
            }
            zzbvVar.zzc = zzbuVar7;
            Object obj14 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
            r7 = obj14;
            i8 = iIntValue;
        }
        return new zzcf(r7, objArrCopyOf, i8);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // com.google.android.gms.internal.play_billing.zzbw, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            int i7 = this.zzd;
            Object[] objArr = this.zzb;
            if (i7 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.zzc;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iZza = zzbp.zza(obj.hashCode());
                    while (true) {
                        int i8 = iZza & length;
                        int i9 = bArr[i8] & 255;
                        if (i9 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i9])) {
                            obj2 = objArr[i9 ^ 1];
                        } else {
                            iZza = i8 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iZza2 = zzbp.zza(obj.hashCode());
                    while (true) {
                        int i10 = iZza2 & length2;
                        char c7 = (char) sArr[i10];
                        if (c7 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[c7])) {
                            obj2 = objArr[c7 ^ 1];
                        } else {
                            iZza2 = i10 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iZza3 = zzbp.zza(obj.hashCode());
                    while (true) {
                        int i11 = iZza3 & length3;
                        int i12 = iArr[i11];
                        if (i12 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i12])) {
                            obj2 = objArr[i12 ^ 1];
                        } else {
                            iZza3 = i11 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbw
    final zzbq zza() {
        return new zzce(this.zzb, 1, this.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.zzbw
    final zzbx zzd() {
        return new zzcc(this, this.zzb, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.zzbw
    final zzbx zze() {
        return new zzcd(this, new zzce(this.zzb, 0, this.zzd));
    }
}
