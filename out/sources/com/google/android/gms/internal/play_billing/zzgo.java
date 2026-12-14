package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzgo<T> implements zzgv<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzho.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzgl zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzhh zzl;
    private final zzev zzm;

    private zzgo(int[] iArr, Object[] objArr, int i7, int i8, zzgl zzglVar, boolean z6, int[] iArr2, int i9, int i10, zzgq zzgqVar, zzfy zzfyVar, zzhh zzhhVar, zzev zzevVar, zzgg zzggVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i7;
        this.zzf = i8;
        boolean z7 = false;
        if (zzevVar != null && (zzglVar instanceof zzff)) {
            z7 = true;
        }
        this.zzh = z7;
        this.zzi = iArr2;
        this.zzj = i9;
        this.zzk = i10;
        this.zzl = zzhhVar;
        this.zzm = zzevVar;
        this.zzg = zzglVar;
    }

    private static void zzA(Object obj) {
        if (!zzL(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzB(Object obj, Object obj2, int i7) {
        if (zzI(obj2, i7)) {
            int iZzs = zzs(i7) & 1048575;
            Unsafe unsafe = zzb;
            long j7 = iZzs;
            Object object = unsafe.getObject(obj2, j7);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i7] + " is present but null: " + obj2.toString());
            }
            zzgv zzgvVarZzv = zzv(i7);
            if (!zzI(obj, i7)) {
                if (zzL(object)) {
                    Object objZze = zzgvVarZzv.zze();
                    zzgvVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j7, objZze);
                } else {
                    unsafe.putObject(obj, j7, object);
                }
                zzD(obj, i7);
                return;
            }
            Object object2 = unsafe.getObject(obj, j7);
            if (!zzL(object2)) {
                Object objZze2 = zzgvVarZzv.zze();
                zzgvVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j7, objZze2);
                object2 = objZze2;
            }
            zzgvVarZzv.zzg(object2, object);
        }
    }

    private final void zzC(Object obj, Object obj2, int i7) {
        int[] iArr = this.zzc;
        int i8 = iArr[i7];
        if (zzM(obj2, i8, i7)) {
            int iZzs = zzs(i7) & 1048575;
            Unsafe unsafe = zzb;
            long j7 = iZzs;
            Object object = unsafe.getObject(obj2, j7);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i7] + " is present but null: " + obj2.toString());
            }
            zzgv zzgvVarZzv = zzv(i7);
            if (!zzM(obj, i8, i7)) {
                if (zzL(object)) {
                    Object objZze = zzgvVarZzv.zze();
                    zzgvVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j7, objZze);
                } else {
                    unsafe.putObject(obj, j7, object);
                }
                zzE(obj, i8, i7);
                return;
            }
            Object object2 = unsafe.getObject(obj, j7);
            if (!zzL(object2)) {
                Object objZze2 = zzgvVarZzv.zze();
                zzgvVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j7, objZze2);
                object2 = objZze2;
            }
            zzgvVarZzv.zzg(object2, object);
        }
    }

    private final void zzD(Object obj, int i7) {
        int iZzp = zzp(i7);
        long j7 = 1048575 & iZzp;
        if (j7 == 1048575) {
            return;
        }
        zzho.zzq(obj, j7, (1 << (iZzp >>> 20)) | zzho.zzc(obj, j7));
    }

    private final void zzE(Object obj, int i7, int i8) {
        zzho.zzq(obj, zzp(i8) & 1048575, i7);
    }

    private final void zzF(Object obj, int i7, Object obj2) {
        zzb.putObject(obj, zzs(i7) & 1048575, obj2);
        zzD(obj, i7);
    }

    private final void zzG(Object obj, int i7, int i8, Object obj2) {
        zzb.putObject(obj, zzs(i8) & 1048575, obj2);
        zzE(obj, i7, i8);
    }

    private final boolean zzH(Object obj, Object obj2, int i7) {
        return zzI(obj, i7) == zzI(obj2, i7);
    }

    private final boolean zzI(Object obj, int i7) {
        int iZzp = zzp(i7);
        long j7 = iZzp & 1048575;
        if (j7 != 1048575) {
            return (zzho.zzc(obj, j7) & (1 << (iZzp >>> 20))) != 0;
        }
        int iZzs = zzs(i7);
        long j8 = iZzs & 1048575;
        switch (zzr(iZzs)) {
            case 0:
                return Double.doubleToRawLongBits(zzho.zza(obj, j8)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzho.zzb(obj, j8)) != 0;
            case 2:
                return zzho.zzd(obj, j8) != 0;
            case 3:
                return zzho.zzd(obj, j8) != 0;
            case 4:
                return zzho.zzc(obj, j8) != 0;
            case 5:
                return zzho.zzd(obj, j8) != 0;
            case 6:
                return zzho.zzc(obj, j8) != 0;
            case 7:
                return zzho.zzw(obj, j8);
            case 8:
                Object objZzf = zzho.zzf(obj, j8);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzei) {
                    return !zzei.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzho.zzf(obj, j8) != null;
            case 10:
                return !zzei.zzb.equals(zzho.zzf(obj, j8));
            case 11:
                return zzho.zzc(obj, j8) != 0;
            case 12:
                return zzho.zzc(obj, j8) != 0;
            case 13:
                return zzho.zzc(obj, j8) != 0;
            case 14:
                return zzho.zzd(obj, j8) != 0;
            case 15:
                return zzho.zzc(obj, j8) != 0;
            case 16:
                return zzho.zzd(obj, j8) != 0;
            case 17:
                return zzho.zzf(obj, j8) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzJ(Object obj, int i7, int i8, int i9, int i10) {
        if (i8 == 1048575) {
            return zzI(obj, i7);
        }
        return (i9 & i10) != 0;
    }

    private static boolean zzK(Object obj, int i7, zzgv zzgvVar) {
        return zzgvVar.zzk(zzho.zzf(obj, i7 & 1048575));
    }

    private static boolean zzL(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzfi) {
            return ((zzfi) obj).zzz();
        }
        return true;
    }

    private final boolean zzM(Object obj, int i7, int i8) {
        return zzho.zzc(obj, (long) (zzp(i8) & 1048575)) == i7;
    }

    private static boolean zzN(Object obj, long j7) {
        return ((Boolean) zzho.zzf(obj, j7)).booleanValue();
    }

    private static final void zzO(int i7, Object obj, zzhu zzhuVar) throws IOException {
        if (obj instanceof String) {
            zzhuVar.zzG(i7, (String) obj);
        } else {
            zzhuVar.zzd(i7, (zzei) obj);
        }
    }

    static zzhi zzd(Object obj) {
        zzfi zzfiVar = (zzfi) obj;
        zzhi zzhiVar = zzfiVar.zzc;
        if (zzhiVar != zzhi.zzc()) {
            return zzhiVar;
        }
        zzhi zzhiVarZzf = zzhi.zzf();
        zzfiVar.zzc = zzhiVarZzf;
        return zzhiVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0266  */
    /* JADX WARN: Code duplicated, block: B:126:0x0269  */
    /* JADX WARN: Code duplicated, block: B:129:0x0280  */
    /* JADX WARN: Code duplicated, block: B:131:0x0284  */
    /* JADX WARN: Code duplicated, block: B:170:0x0349  */
    /* JADX WARN: Code duplicated, block: B:185:0x0396  */
    /* JADX WARN: Code duplicated, block: B:188:0x039f  */
    static zzgo zzl(Class cls, zzgi zzgiVar, zzgq zzgqVar, zzfy zzfyVar, zzhh zzhhVar, zzev zzevVar, zzgg zzggVar) {
        int i7;
        int iCharAt;
        int iCharAt2;
        int i8;
        int i9;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        char cCharAt;
        int i14;
        char cCharAt2;
        int i15;
        char cCharAt3;
        int i16;
        char cCharAt4;
        int i17;
        char cCharAt5;
        int i18;
        char cCharAt6;
        int i19;
        char cCharAt7;
        int i20;
        char cCharAt8;
        int i21;
        int i22;
        int i23;
        int i24;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i25;
        int i26;
        int i27;
        Field fieldZzz;
        int i28;
        char cCharAt9;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        Object obj;
        Field fieldZzz2;
        int i34;
        Object obj2;
        Field fieldZzz3;
        int i35;
        char cCharAt10;
        int i36;
        char cCharAt11;
        int i37;
        char cCharAt12;
        int i38;
        char cCharAt13;
        if (!(zzgiVar instanceof zzgu)) {
            throw null;
        }
        zzgu zzguVar = (zzgu) zzgiVar;
        String strZzd = zzguVar.zzd();
        int length = strZzd.length();
        char c7 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i39 = 1;
            while (true) {
                i7 = i39 + 1;
                if (strZzd.charAt(i39) < 55296) {
                    break;
                }
                i39 = i7;
            }
        } else {
            i7 = 1;
        }
        int i40 = i7 + 1;
        int iCharAt3 = strZzd.charAt(i7);
        if (iCharAt3 >= 55296) {
            int i41 = iCharAt3 & 8191;
            int i42 = 13;
            while (true) {
                i38 = i40 + 1;
                cCharAt13 = strZzd.charAt(i40);
                if (cCharAt13 < 55296) {
                    break;
                }
                i41 |= (cCharAt13 & 8191) << i42;
                i42 += 13;
                i40 = i38;
            }
            iCharAt3 = i41 | (cCharAt13 << i42);
            i40 = i38;
        }
        if (iCharAt3 == 0) {
            i10 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i8 = 0;
            i11 = 0;
            i9 = 0;
            iArr = zza;
            i12 = 0;
        } else {
            int i43 = i40 + 1;
            int iCharAt4 = strZzd.charAt(i40);
            if (iCharAt4 >= 55296) {
                int i44 = iCharAt4 & 8191;
                int i45 = 13;
                while (true) {
                    i20 = i43 + 1;
                    cCharAt8 = strZzd.charAt(i43);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt8 & 8191) << i45;
                    i45 += 13;
                    i43 = i20;
                }
                iCharAt4 = i44 | (cCharAt8 << i45);
                i43 = i20;
            }
            int i46 = i43 + 1;
            int iCharAt5 = strZzd.charAt(i43);
            if (iCharAt5 >= 55296) {
                int i47 = iCharAt5 & 8191;
                int i48 = 13;
                while (true) {
                    i19 = i46 + 1;
                    cCharAt7 = strZzd.charAt(i46);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt7 & 8191) << i48;
                    i48 += 13;
                    i46 = i19;
                }
                iCharAt5 = i47 | (cCharAt7 << i48);
                i46 = i19;
            }
            int i49 = i46 + 1;
            int iCharAt6 = strZzd.charAt(i46);
            if (iCharAt6 >= 55296) {
                int i50 = iCharAt6 & 8191;
                int i51 = 13;
                while (true) {
                    i18 = i49 + 1;
                    cCharAt6 = strZzd.charAt(i49);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt6 & 8191) << i51;
                    i51 += 13;
                    i49 = i18;
                }
                iCharAt6 = i50 | (cCharAt6 << i51);
                i49 = i18;
            }
            int i52 = i49 + 1;
            int iCharAt7 = strZzd.charAt(i49);
            if (iCharAt7 >= 55296) {
                int i53 = iCharAt7 & 8191;
                int i54 = 13;
                while (true) {
                    i17 = i52 + 1;
                    cCharAt5 = strZzd.charAt(i52);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt5 & 8191) << i54;
                    i54 += 13;
                    i52 = i17;
                }
                iCharAt7 = i53 | (cCharAt5 << i54);
                i52 = i17;
            }
            int i55 = i52 + 1;
            iCharAt = strZzd.charAt(i52);
            if (iCharAt >= 55296) {
                int i56 = iCharAt & 8191;
                int i57 = 13;
                while (true) {
                    i16 = i55 + 1;
                    cCharAt4 = strZzd.charAt(i55);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt4 & 8191) << i57;
                    i57 += 13;
                    i55 = i16;
                }
                iCharAt = i56 | (cCharAt4 << i57);
                i55 = i16;
            }
            int i58 = i55 + 1;
            iCharAt2 = strZzd.charAt(i55);
            if (iCharAt2 >= 55296) {
                int i59 = iCharAt2 & 8191;
                int i60 = 13;
                while (true) {
                    i15 = i58 + 1;
                    cCharAt3 = strZzd.charAt(i58);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt3 & 8191) << i60;
                    i60 += 13;
                    i58 = i15;
                }
                iCharAt2 = i59 | (cCharAt3 << i60);
                i58 = i15;
            }
            int i61 = i58 + 1;
            int iCharAt8 = strZzd.charAt(i58);
            if (iCharAt8 >= 55296) {
                int i62 = iCharAt8 & 8191;
                int i63 = 13;
                while (true) {
                    i14 = i61 + 1;
                    cCharAt2 = strZzd.charAt(i61);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt2 & 8191) << i63;
                    i63 += 13;
                    i61 = i14;
                }
                iCharAt8 = i62 | (cCharAt2 << i63);
                i61 = i14;
            }
            int i64 = i61 + 1;
            int iCharAt9 = strZzd.charAt(i61);
            if (iCharAt9 >= 55296) {
                int i65 = iCharAt9 & 8191;
                int i66 = 13;
                while (true) {
                    i13 = i64 + 1;
                    cCharAt = strZzd.charAt(i64);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i65 |= (cCharAt & 8191) << i66;
                    i66 += 13;
                    i64 = i13;
                }
                iCharAt9 = i65 | (cCharAt << i66);
                i64 = i13;
            }
            int i67 = iCharAt4 + iCharAt4 + iCharAt5;
            int[] iArr2 = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i8 = iCharAt6;
            i9 = iCharAt9;
            i10 = i67;
            iArr = iArr2;
            i11 = iCharAt7;
            i12 = iCharAt4;
            i40 = i64;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzguVar.zze();
        Class<?> cls2 = zzguVar.zza().getClass();
        int i68 = i9 + iCharAt2;
        int i69 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i69];
        int i70 = i9;
        int i71 = i68;
        int i72 = 0;
        int i73 = 0;
        while (i40 < length) {
            int i74 = i40 + 1;
            int iCharAt10 = strZzd.charAt(i40);
            if (iCharAt10 >= c7) {
                int i75 = iCharAt10 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i37 = i76 + 1;
                    cCharAt12 = strZzd.charAt(i76);
                    if (cCharAt12 < c7) {
                        break;
                    }
                    i75 |= (cCharAt12 & 8191) << i77;
                    i77 += 13;
                    i76 = i37;
                }
                iCharAt10 = i75 | (cCharAt12 << i77);
                i21 = i37;
            } else {
                i21 = i74;
            }
            int i78 = i21 + 1;
            int iCharAt11 = strZzd.charAt(i21);
            if (iCharAt11 >= c7) {
                int i79 = iCharAt11 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i36 = i80 + 1;
                    cCharAt11 = strZzd.charAt(i80);
                    if (cCharAt11 < c7) {
                        break;
                    }
                    i79 |= (cCharAt11 & 8191) << i81;
                    i81 += 13;
                    i80 = i36;
                }
                iCharAt11 = i79 | (cCharAt11 << i81);
                i22 = i36;
            } else {
                i22 = i78;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i72] = i73;
                i72++;
            }
            int i82 = iCharAt11 & 255;
            int i83 = length;
            int i84 = iCharAt11 & 2048;
            int i85 = i11;
            if (i82 >= 51) {
                int i86 = i22 + 1;
                int iCharAt12 = strZzd.charAt(i22);
                if (iCharAt12 >= 55296) {
                    int i87 = iCharAt12 & 8191;
                    int i88 = i86;
                    int i89 = 13;
                    while (true) {
                        i35 = i88 + 1;
                        cCharAt10 = strZzd.charAt(i88);
                        i23 = i8;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i87 |= (cCharAt10 & 8191) << i89;
                        i89 += 13;
                        i88 = i35;
                        i8 = i23;
                    }
                    iCharAt12 = i87 | (cCharAt10 << i89);
                    i31 = i35;
                } else {
                    i23 = i8;
                    i31 = i86;
                }
                int i90 = i82 - 51;
                int i91 = i31;
                if (i90 == 9 || i90 == 17) {
                    i32 = i10 + 1;
                    int i92 = i73 / 3;
                    objArr[i92 + i92 + 1] = objArrZze[i10];
                } else {
                    if (i90 == 12) {
                        if (zzguVar.zzc() == 1 || i84 != 0) {
                            i32 = i10 + 1;
                            int i93 = i73 / 3;
                            objArr[i93 + i93 + 1] = objArrZze[i10];
                        } else {
                            i84 = 0;
                        }
                    }
                    i33 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i33];
                    if (obj instanceof Field) {
                        fieldZzz2 = (Field) obj;
                    } else {
                        fieldZzz2 = zzz(cls2, (String) obj);
                        objArrZze[i33] = fieldZzz2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzz2);
                    i34 = i33 + 1;
                    obj2 = objArrZze[i34];
                    int i94 = i84;
                    if (obj2 instanceof Field) {
                        fieldZzz3 = (Field) obj2;
                    } else {
                        fieldZzz3 = zzz(cls2, (String) obj2);
                        objArrZze[i34] = fieldZzz3;
                    }
                    i24 = i10;
                    i25 = i91;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz3);
                    i26 = 0;
                    strZzd = strZzd;
                    zzguVar = zzguVar;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i27 = i94;
                }
                i10 = i32;
                i33 = iCharAt12 + iCharAt12;
                obj = objArrZze[i33];
                if (obj instanceof Field) {
                    fieldZzz2 = (Field) obj;
                } else {
                    fieldZzz2 = zzz(cls2, (String) obj);
                    objArrZze[i33] = fieldZzz2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzz2);
                i34 = i33 + 1;
                obj2 = objArrZze[i34];
                int i95 = i84;
                if (obj2 instanceof Field) {
                    fieldZzz3 = (Field) obj2;
                } else {
                    fieldZzz3 = zzz(cls2, (String) obj2);
                    objArrZze[i34] = fieldZzz3;
                }
                i24 = i10;
                i25 = i91;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz3);
                i26 = 0;
                strZzd = strZzd;
                zzguVar = zzguVar;
                iObjectFieldOffset = iObjectFieldOffset4;
                i27 = i95;
            } else {
                i23 = i8;
                i24 = i10 + 1;
                Field fieldZzz4 = zzz(cls2, (String) objArrZze[i10]);
                if (i82 == 9 || i82 == 17) {
                    int i96 = i73 / 3;
                    objArr[i96 + i96 + 1] = fieldZzz4.getType();
                } else {
                    if (i82 != 27) {
                        if (i82 == 49) {
                            i30 = i10 + 2;
                            i29 = 1;
                        } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                            zzguVar = zzguVar;
                            if (zzguVar.zzc() == 1 || i84 != 0) {
                                i30 = i10 + 2;
                                int i97 = i73 / 3;
                                objArr[i97 + i97 + 1] = objArrZze[i24];
                                i24 = i30;
                            } else {
                                i84 = 0;
                            }
                        } else if (i82 == 50) {
                            int i98 = i10 + 2;
                            int i99 = i70 + 1;
                            iArr[i70] = i73;
                            int i100 = i73 / 3;
                            int i101 = i100 + i100;
                            objArr[i101] = objArrZze[i24];
                            if (i84 != 0) {
                                i24 = i10 + 3;
                                objArr[i101 + 1] = objArrZze[i98];
                                i70 = i99;
                                zzguVar = zzguVar;
                            } else {
                                i24 = i98;
                                i70 = i99;
                                i84 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i82 > 17) {
                            i25 = i22;
                            i26 = 0;
                        } else {
                            int i102 = i22 + 1;
                            int iCharAt13 = strZzd.charAt(i22);
                            if (iCharAt13 >= 55296) {
                                int i103 = iCharAt13 & 8191;
                                int i104 = 13;
                                while (true) {
                                    i28 = i102 + 1;
                                    cCharAt9 = strZzd.charAt(i102);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i103 |= (cCharAt9 & 8191) << i104;
                                    i104 += 13;
                                    i102 = i28;
                                }
                                iCharAt13 = i103 | (cCharAt9 << i104);
                                i102 = i28;
                            }
                            int i105 = i12 + i12 + (iCharAt13 / 32);
                            Object obj3 = objArrZze[i105];
                            i25 = i102;
                            if (obj3 instanceof Field) {
                                fieldZzz = (Field) obj3;
                            } else {
                                fieldZzz = zzz(cls2, (String) obj3);
                                objArrZze[i105] = fieldZzz;
                            }
                            i26 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz);
                        }
                        if (i82 >= 18 && i82 <= 49) {
                            iArr[i71] = iObjectFieldOffset;
                            i71++;
                        }
                        i27 = i84;
                    } else {
                        i29 = 1;
                        i30 = i10 + 2;
                    }
                    int i106 = i73 / 3;
                    objArr[i106 + i106 + i29] = objArrZze[i24];
                    i24 = i30;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) != 0) {
                        i25 = i22;
                        i26 = 0;
                    } else {
                        i25 = i22;
                        i26 = 0;
                    }
                    if (i82 >= 18) {
                        iArr[i71] = iObjectFieldOffset;
                        i71++;
                    }
                    i27 = i84;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    i25 = i22;
                    i26 = 0;
                } else {
                    i25 = i22;
                    i26 = 0;
                }
                if (i82 >= 18) {
                    iArr[i71] = iObjectFieldOffset;
                    i71++;
                }
                i27 = i84;
            }
            int i107 = i73 + 1;
            iArr3[i73] = iCharAt10;
            int i108 = i73 + 2;
            Class<?> cls3 = cls2;
            iArr3[i107] = iObjectFieldOffset | (i27 != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i82 << 20);
            i73 += 3;
            iArr3[i108] = (i26 << 20) | iObjectFieldOffset2;
            strZzd = strZzd;
            i10 = i24;
            length = i83;
            i11 = i85;
            cls2 = cls3;
            zzguVar = zzguVar;
            i40 = i25;
            i8 = i23;
            c7 = 55296;
        }
        return new zzgo(iArr3, objArr, i8, i11, zzguVar.zza(), false, iArr, i9, i68, zzgqVar, zzfyVar, zzhhVar, zzevVar, zzggVar);
    }

    private static double zzm(Object obj, long j7) {
        return ((Double) zzho.zzf(obj, j7)).doubleValue();
    }

    private static float zzn(Object obj, long j7) {
        return ((Float) zzho.zzf(obj, j7)).floatValue();
    }

    private static int zzo(Object obj, long j7) {
        return ((Integer) zzho.zzf(obj, j7)).intValue();
    }

    private final int zzp(int i7) {
        return this.zzc[i7 + 2];
    }

    private final int zzq(int i7, int i8) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i8 <= length) {
            int i9 = (length + i8) >>> 1;
            int i10 = i9 * 3;
            int i11 = iArr[i10];
            if (i7 == i11) {
                return i10;
            }
            if (i7 < i11) {
                length = i9 - 1;
            } else {
                i8 = i9 + 1;
            }
        }
        return -1;
    }

    private static int zzr(int i7) {
        return (i7 >>> 20) & 255;
    }

    private final int zzs(int i7) {
        return this.zzc[i7 + 1];
    }

    private static long zzt(Object obj, long j7) {
        return ((Long) zzho.zzf(obj, j7)).longValue();
    }

    private final zzfl zzu(int i7) {
        int i8 = i7 / 3;
        return (zzfl) this.zzd[i8 + i8 + 1];
    }

    private final zzgv zzv(int i7) {
        Object[] objArr = this.zzd;
        int i8 = i7 / 3;
        int i9 = i8 + i8;
        zzgv zzgvVar = (zzgv) objArr[i9];
        if (zzgvVar != null) {
            return zzgvVar;
        }
        zzgv zzgvVarZzb = zzgs.zza().zzb((Class) objArr[i9 + 1]);
        objArr[i9] = zzgvVarZzb;
        return zzgvVarZzb;
    }

    private final Object zzw(int i7) {
        int i8 = i7 / 3;
        return this.zzd[i8 + i8];
    }

    private final Object zzx(Object obj, int i7) {
        zzgv zzgvVarZzv = zzv(i7);
        int iZzs = zzs(i7) & 1048575;
        if (!zzI(obj, i7)) {
            return zzgvVarZzv.zze();
        }
        Object object = zzb.getObject(obj, iZzs);
        if (zzL(object)) {
            return object;
        }
        Object objZze = zzgvVarZzv.zze();
        if (object != null) {
            zzgvVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzy(Object obj, int i7, int i8) {
        zzgv zzgvVarZzv = zzv(i8);
        if (!zzM(obj, i7, i8)) {
            return zzgvVarZzv.zze();
        }
        Object object = zzb.getObject(obj, zzs(i8) & 1048575);
        if (zzL(object)) {
            return object;
        }
        Object objZze = zzgvVarZzv.zze();
        if (object != null) {
            zzgvVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzz(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e7) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x038c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0482  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v118, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v120, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v137 */
    /* JADX WARN: Type inference failed for: r0v185, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v256, types: [int] */
    /* JADX WARN: Type inference failed for: r0v265 */
    /* JADX WARN: Type inference failed for: r0v266 */
    /* JADX WARN: Type inference failed for: r0v267 */
    /* JADX WARN: Type inference failed for: r0v268 */
    /* JADX WARN: Type inference failed for: r0v269 */
    /* JADX WARN: Type inference failed for: r0v270 */
    /* JADX WARN: Type inference failed for: r0v271 */
    /* JADX WARN: Type inference failed for: r0v272 */
    /* JADX WARN: Type inference failed for: r0v273 */
    /* JADX WARN: Type inference failed for: r0v274 */
    /* JADX WARN: Type inference failed for: r0v275 */
    /* JADX WARN: Type inference failed for: r0v276 */
    /* JADX WARN: Type inference failed for: r0v277 */
    /* JADX WARN: Type inference failed for: r0v278 */
    /* JADX WARN: Type inference failed for: r0v279 */
    /* JADX WARN: Type inference failed for: r0v280 */
    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5, types: [int] */
    /* JADX WARN: Type inference failed for: r12v6, types: [int] */
    /* JADX WARN: Type inference failed for: r12v7, types: [int] */
    /* JADX WARN: Type inference failed for: r12v9, types: [int] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v116, types: [int] */
    /* JADX WARN: Type inference failed for: r1v119, types: [int] */
    /* JADX WARN: Type inference failed for: r1v158 */
    /* JADX WARN: Type inference failed for: r1v161 */
    /* JADX WARN: Type inference failed for: r1v162 */
    /* JADX WARN: Type inference failed for: r1v163 */
    /* JADX WARN: Type inference failed for: r1v164 */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v167 */
    /* JADX WARN: Type inference failed for: r1v168 */
    /* JADX WARN: Type inference failed for: r1v76, types: [int] */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r2v31, types: [int] */
    /* JADX WARN: Type inference failed for: r2v36, types: [int] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v41, types: [int] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int] */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54, types: [int] */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31, types: [int] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v40, types: [int] */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v47, types: [int] */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30, types: [int] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v37, types: [int] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final int zza(Object obj) {
        int i7;
        ?? r16;
        ?? r6;
        int iZzC;
        int iZzC2;
        int iZzC3;
        int iZzD;
        int iZzC4;
        int iZzC5;
        int iZzd;
        int iZzC6;
        ?? Zzg;
        int size;
        int iZzC7;
        int iZzB;
        int iZzB2;
        ?? ZzC;
        int iZzA;
        ?? ZzC2;
        ?? Zzh;
        int iZze;
        int iZzC8;
        int iZzC9;
        ?? r7;
        Unsafe unsafe = zzb;
        boolean z6 = false;
        int i8 = 1048575;
        ?? r8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (true) {
            int[] iArr = this.zzc;
            if (i9 >= iArr.length) {
                int iZza = i10 + ((zzfi) obj).zzc.zza();
                if (!this.zzh) {
                    return iZza;
                }
                zzhd zzhdVar = ((zzff) obj).zzb.zza;
                int iZzc = zzhdVar.zzc();
                int iZzc2 = 0;
                for (int i12 = 0; i12 < iZzc; i12++) {
                    Map.Entry entryZzg = zzhdVar.zzg(i12);
                    iZzc2 += zzez.zzc((zzey) ((zzgz) entryZzg).zza(), entryZzg.getValue());
                }
                for (Map.Entry entry : zzhdVar.zzd()) {
                    iZzc2 += zzez.zzc((zzey) entry.getKey(), entry.getValue());
                }
                return iZza + iZzc2;
            }
            int iZzs = zzs(i9);
            int iZzr = zzr(iZzs);
            int i13 = iArr[i9];
            int i14 = iArr[i9 + 2];
            int i15 = i14 & i8;
            ?? r9 = r8;
            if (iZzr <= 17) {
                if (i15 != i11) {
                    i11 = i15;
                    r9 = i15 == i8 ? z6 : unsafe.getInt(obj, i15);
                }
                i7 = i11;
                r16 = r9;
                r6 = 1 << (i14 >>> 20);
            } else {
                i7 = i11;
                r16 = r8;
                r6 = z6;
            }
            int i16 = iZzs & i8;
            if (iZzr >= zzfa.zzJ.zza()) {
                zzfa.zzW.zza();
            }
            long j7 = i16;
            switch (iZzr) {
                case 0:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        iZzC = zzep.zzC(i13 << 3);
                        Zzh = iZzC + 8;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 1:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        iZzC2 = zzep.zzC(i13 << 3);
                        Zzh = iZzC2 + 4;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 2:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        long j8 = unsafe.getLong(obj, j7);
                        iZzC3 = zzep.zzC(i13 << 3);
                        iZzD = zzep.zzD(j8);
                        Zzh = iZzC3 + iZzD;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 3:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        long j9 = unsafe.getLong(obj, j7);
                        iZzC3 = zzep.zzC(i13 << 3);
                        iZzD = zzep.zzD(j9);
                        Zzh = iZzC3 + iZzD;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 4:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        long j10 = unsafe.getInt(obj, j7);
                        iZzC3 = zzep.zzC(i13 << 3);
                        iZzD = zzep.zzD(j10);
                        Zzh = iZzC3 + iZzD;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 5:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        iZzC = zzep.zzC(i13 << 3);
                        Zzh = iZzC + 8;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 6:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        iZzC2 = zzep.zzC(i13 << 3);
                        Zzh = iZzC2 + 4;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 7:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        iZzC4 = zzep.zzC(i13 << 3);
                        Zzh = iZzC4 + 1;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 8:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        int i17 = i13 << 3;
                        Object object = unsafe.getObject(obj, j7);
                        if (object instanceof zzei) {
                            iZzC5 = zzep.zzC(i17);
                            iZzd = ((zzei) object).zzd();
                            iZzC6 = zzep.zzC(iZzd);
                            Zzh = iZzC5 + iZzC6 + iZzd;
                            i10 += Zzh;
                        } else {
                            iZzC3 = zzep.zzC(i17);
                            iZzD = zzep.zzB((String) object);
                            Zzh = iZzC3 + iZzD;
                            i10 += Zzh;
                        }
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 9:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        Zzh = zzgx.zzh(i13, unsafe.getObject(obj, j7), zzv(i9));
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 10:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        zzei zzeiVar = (zzei) unsafe.getObject(obj, j7);
                        iZzC5 = zzep.zzC(i13 << 3);
                        iZzd = zzeiVar.zzd();
                        iZzC6 = zzep.zzC(iZzd);
                        Zzh = iZzC5 + iZzC6 + iZzd;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 11:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        int i18 = unsafe.getInt(obj, j7);
                        iZzC3 = zzep.zzC(i13 << 3);
                        iZzD = zzep.zzC(i18);
                        Zzh = iZzC3 + iZzD;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 12:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        long j11 = unsafe.getInt(obj, j7);
                        iZzC3 = zzep.zzC(i13 << 3);
                        iZzD = zzep.zzD(j11);
                        Zzh = iZzC3 + iZzD;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 13:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        iZzC2 = zzep.zzC(i13 << 3);
                        Zzh = iZzC2 + 4;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 14:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        iZzC = zzep.zzC(i13 << 3);
                        Zzh = iZzC + 8;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 15:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        int i19 = unsafe.getInt(obj, j7);
                        iZzC3 = zzep.zzC(i13 << 3);
                        iZzD = zzep.zzC((i19 >> 31) ^ (i19 + i19));
                        Zzh = iZzC3 + iZzD;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 16:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        long j12 = unsafe.getLong(obj, j7);
                        iZzC3 = zzep.zzC(i13 << 3);
                        iZzD = zzep.zzD((j12 >> 63) ^ (j12 + j12));
                        Zzh = iZzC3 + iZzD;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 17:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        Zzh = zzep.zzy(i13, (zzgl) unsafe.getObject(obj, j7), zzv(i9));
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 18:
                    Zzh = zzgx.zzd(i13, (List) unsafe.getObject(obj, j7), z6);
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 19:
                    Zzh = zzgx.zzb(i13, (List) unsafe.getObject(obj, j7), z6);
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j7);
                    int i20 = zzgx.zza;
                    if (list.size() == 0) {
                        Zzg = z6;
                    } else {
                        Zzg = zzgx.zzg(list) + (list.size() * zzep.zzC(i13 << 3));
                    }
                    i10 += Zzg;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j7);
                    int i21 = zzgx.zza;
                    size = list2.size();
                    if (size == 0) {
                        Zzh = z6;
                    } else {
                        iZzC3 = zzgx.zzl(list2);
                        iZzC7 = zzep.zzC(i13 << 3);
                        iZzD = size * iZzC7;
                        Zzh = iZzC3 + iZzD;
                    }
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j7);
                    int i22 = zzgx.zza;
                    size = list3.size();
                    if (size == 0) {
                        Zzh = z6;
                    } else {
                        iZzC3 = zzgx.zzf(list3);
                        iZzC7 = zzep.zzC(i13 << 3);
                        iZzD = size * iZzC7;
                        Zzh = iZzC3 + iZzD;
                    }
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 23:
                    Zzh = zzgx.zzd(i13, (List) unsafe.getObject(obj, j7), z6);
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 24:
                    Zzh = zzgx.zzb(i13, (List) unsafe.getObject(obj, j7), z6);
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j7);
                    int i23 = zzgx.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        Zzh = z6;
                    } else {
                        Zzh = size2 * (zzep.zzC(i13 << 3) + 1);
                    }
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 26:
                    ?? r10 = (List) unsafe.getObject(obj, j7);
                    int i24 = zzgx.zza;
                    int size3 = r10.size();
                    if (size3 == 0) {
                        Zzg = z6;
                    } else {
                        int iZzC10 = zzep.zzC(i13 << 3) * size3;
                        if (r10 instanceof zzfx) {
                            zzfx zzfxVar = (zzfx) r10;
                            Zzg = iZzC10;
                            for (?? r11 = z6; r11 < size3; r11++) {
                                Object objZza = zzfxVar.zza();
                                if (objZza instanceof zzei) {
                                    int iZzd2 = ((zzei) objZza).zzd();
                                    iZzB2 = Zzg + zzep.zzC(iZzd2) + iZzd2;
                                } else {
                                    iZzB2 = Zzg + zzep.zzB((String) objZza);
                                }
                                Zzg = iZzB2;
                            }
                        } else {
                            Zzg = iZzC10;
                            for (?? r12 = z6; r12 < size3; r12++) {
                                Object obj2 = r10.get(r12);
                                if (obj2 instanceof zzei) {
                                    int iZzd3 = ((zzei) obj2).zzd();
                                    iZzB = Zzg + zzep.zzC(iZzd3) + iZzd3;
                                } else {
                                    iZzB = Zzg + zzep.zzB((String) obj2);
                                }
                                Zzg = iZzB;
                            }
                        }
                    }
                    i10 += Zzg;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 27:
                    ?? r13 = (List) unsafe.getObject(obj, j7);
                    zzgv zzgvVarZzv = zzv(i9);
                    int i25 = zzgx.zza;
                    int size4 = r13.size();
                    if (size4 == 0) {
                        ZzC = z6;
                    } else {
                        ZzC = zzep.zzC(i13 << 3) * size4;
                        for (?? r14 = z6; r14 < size4; r14++) {
                            Object obj3 = r13.get(r14);
                            if (obj3 instanceof zzfw) {
                                int iZza2 = ((zzfw) obj3).zza();
                                iZzA = (ZzC == true ? 1 : 0) + zzep.zzC(iZza2) + iZza2;
                            } else {
                                iZzA = (ZzC == true ? 1 : 0) + zzep.zzA((zzgl) obj3, zzgvVarZzv);
                            }
                            ZzC = iZzA;
                        }
                    }
                    i10 += ZzC;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 28:
                    ?? r15 = (List) unsafe.getObject(obj, j7);
                    int i26 = zzgx.zza;
                    int size5 = r15.size();
                    if (size5 == 0) {
                        ZzC2 = z6;
                    } else {
                        ZzC2 = size5 * zzep.zzC(i13 << 3);
                        for (?? r17 = z6; r17 < r15.size(); r17++) {
                            int iZzd4 = ((zzei) r15.get(r17)).zzd();
                            ZzC2 += zzep.zzC(iZzd4) + iZzd4;
                        }
                    }
                    i10 += ZzC2;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j7);
                    int i27 = zzgx.zza;
                    size = list5.size();
                    if (size == 0) {
                        Zzh = z6;
                    } else {
                        iZzC3 = zzgx.zzk(list5);
                        iZzC7 = zzep.zzC(i13 << 3);
                        iZzD = size * iZzC7;
                        Zzh = iZzC3 + iZzD;
                    }
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j7);
                    int i28 = zzgx.zza;
                    size = list6.size();
                    if (size == 0) {
                        Zzh = z6;
                    } else {
                        iZzC3 = zzgx.zza(list6);
                        iZzC7 = zzep.zzC(i13 << 3);
                        iZzD = size * iZzC7;
                        Zzh = iZzC3 + iZzD;
                    }
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 31:
                    Zzh = zzgx.zzb(i13, (List) unsafe.getObject(obj, j7), z6);
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 32:
                    Zzh = zzgx.zzd(i13, (List) unsafe.getObject(obj, j7), z6);
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j7);
                    int i29 = zzgx.zza;
                    size = list7.size();
                    if (size == 0) {
                        Zzh = z6;
                    } else {
                        iZzC3 = zzgx.zzi(list7);
                        iZzC7 = zzep.zzC(i13 << 3);
                        iZzD = size * iZzC7;
                        Zzh = iZzC3 + iZzD;
                    }
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j7);
                    int i30 = zzgx.zza;
                    size = list8.size();
                    if (size == 0) {
                        Zzh = z6;
                    } else {
                        iZzC3 = zzgx.zzj(list8);
                        iZzC7 = zzep.zzC(i13 << 3);
                        iZzD = size * iZzC7;
                        Zzh = iZzC3 + iZzD;
                    }
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 35:
                    iZze = zzgx.zze((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzC8 = zzep.zzC(i13 << 3);
                        iZzC9 = zzep.zzC(iZze);
                        ZzC2 = iZzC8 + iZzC9 + iZze;
                        i10 += ZzC2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 36:
                    iZze = zzgx.zzc((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzC8 = zzep.zzC(i13 << 3);
                        iZzC9 = zzep.zzC(iZze);
                        ZzC2 = iZzC8 + iZzC9 + iZze;
                        i10 += ZzC2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 37:
                    iZze = zzgx.zzg((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzC8 = zzep.zzC(i13 << 3);
                        iZzC9 = zzep.zzC(iZze);
                        ZzC2 = iZzC8 + iZzC9 + iZze;
                        i10 += ZzC2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 38:
                    iZze = zzgx.zzl((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzC8 = zzep.zzC(i13 << 3);
                        iZzC9 = zzep.zzC(iZze);
                        ZzC2 = iZzC8 + iZzC9 + iZze;
                        i10 += ZzC2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 39:
                    iZze = zzgx.zzf((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzC8 = zzep.zzC(i13 << 3);
                        iZzC9 = zzep.zzC(iZze);
                        ZzC2 = iZzC8 + iZzC9 + iZze;
                        i10 += ZzC2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 40:
                    iZze = zzgx.zze((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzC8 = zzep.zzC(i13 << 3);
                        iZzC9 = zzep.zzC(iZze);
                        ZzC2 = iZzC8 + iZzC9 + iZze;
                        i10 += ZzC2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 41:
                    iZze = zzgx.zzc((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzC8 = zzep.zzC(i13 << 3);
                        iZzC9 = zzep.zzC(iZze);
                        ZzC2 = iZzC8 + iZzC9 + iZze;
                        i10 += ZzC2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j7);
                    int i31 = zzgx.zza;
                    iZze = list9.size();
                    if (iZze > 0) {
                        iZzC8 = zzep.zzC(i13 << 3);
                        iZzC9 = zzep.zzC(iZze);
                        ZzC2 = iZzC8 + iZzC9 + iZze;
                        i10 += ZzC2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 43:
                    iZze = zzgx.zzk((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzC8 = zzep.zzC(i13 << 3);
                        iZzC9 = zzep.zzC(iZze);
                        ZzC2 = iZzC8 + iZzC9 + iZze;
                        i10 += ZzC2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 44:
                    iZze = zzgx.zza((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzC8 = zzep.zzC(i13 << 3);
                        iZzC9 = zzep.zzC(iZze);
                        ZzC2 = iZzC8 + iZzC9 + iZze;
                        i10 += ZzC2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 45:
                    iZze = zzgx.zzc((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzC8 = zzep.zzC(i13 << 3);
                        iZzC9 = zzep.zzC(iZze);
                        ZzC2 = iZzC8 + iZzC9 + iZze;
                        i10 += ZzC2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 46:
                    iZze = zzgx.zze((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzC8 = zzep.zzC(i13 << 3);
                        iZzC9 = zzep.zzC(iZze);
                        ZzC2 = iZzC8 + iZzC9 + iZze;
                        i10 += ZzC2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 47:
                    iZze = zzgx.zzi((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzC8 = zzep.zzC(i13 << 3);
                        iZzC9 = zzep.zzC(iZze);
                        ZzC2 = iZzC8 + iZzC9 + iZze;
                        i10 += ZzC2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 48:
                    iZze = zzgx.zzj((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzC8 = zzep.zzC(i13 << 3);
                        iZzC9 = zzep.zzC(iZze);
                        ZzC2 = iZzC8 + iZzC9 + iZze;
                        i10 += ZzC2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 49:
                    ?? r18 = (List) unsafe.getObject(obj, j7);
                    zzgv zzgvVarZzv2 = zzv(i9);
                    int i32 = zzgx.zza;
                    int size6 = r18.size();
                    if (size6 == 0) {
                        r7 = z6;
                    } else {
                        boolean z7 = z6;
                        r7 = z7;
                        ?? r19 = z7;
                        while (r19 < size6) {
                            int iZzy = zzep.zzy(i13, (zzgl) r18.get(r19), zzgvVarZzv2);
                            r19++;
                            r7 = (r7 == true ? 1 : 0) + iZzy;
                        }
                    }
                    i10 += r7;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 50:
                    zzgf zzgfVar = (zzgf) unsafe.getObject(obj, j7);
                    if (zzgfVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzgfVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            entry2.getKey();
                            entry2.getValue();
                            throw null;
                        }
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                case 51:
                    if (zzM(obj, i13, i9)) {
                        iZzC = zzep.zzC(i13 << 3);
                        Zzh = iZzC + 8;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 52:
                    if (zzM(obj, i13, i9)) {
                        iZzC2 = zzep.zzC(i13 << 3);
                        Zzh = iZzC2 + 4;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 53:
                    if (zzM(obj, i13, i9)) {
                        long jZzt = zzt(obj, j7);
                        iZzC3 = zzep.zzC(i13 << 3);
                        iZzD = zzep.zzD(jZzt);
                        Zzh = iZzC3 + iZzD;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 54:
                    if (zzM(obj, i13, i9)) {
                        long jZzt2 = zzt(obj, j7);
                        iZzC3 = zzep.zzC(i13 << 3);
                        iZzD = zzep.zzD(jZzt2);
                        Zzh = iZzC3 + iZzD;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 55:
                    if (zzM(obj, i13, i9)) {
                        long jZzo = zzo(obj, j7);
                        iZzC3 = zzep.zzC(i13 << 3);
                        iZzD = zzep.zzD(jZzo);
                        Zzh = iZzC3 + iZzD;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 56:
                    if (zzM(obj, i13, i9)) {
                        iZzC = zzep.zzC(i13 << 3);
                        Zzh = iZzC + 8;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 57:
                    if (zzM(obj, i13, i9)) {
                        iZzC2 = zzep.zzC(i13 << 3);
                        Zzh = iZzC2 + 4;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 58:
                    if (zzM(obj, i13, i9)) {
                        iZzC4 = zzep.zzC(i13 << 3);
                        Zzh = iZzC4 + 1;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 59:
                    if (zzM(obj, i13, i9)) {
                        int i33 = i13 << 3;
                        Object object2 = unsafe.getObject(obj, j7);
                        if (object2 instanceof zzei) {
                            iZzC5 = zzep.zzC(i33);
                            iZzd = ((zzei) object2).zzd();
                            iZzC6 = zzep.zzC(iZzd);
                            Zzh = iZzC5 + iZzC6 + iZzd;
                            i10 += Zzh;
                        } else {
                            iZzC3 = zzep.zzC(i33);
                            iZzD = zzep.zzB((String) object2);
                            Zzh = iZzC3 + iZzD;
                            i10 += Zzh;
                        }
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 60:
                    if (zzM(obj, i13, i9)) {
                        Zzh = zzgx.zzh(i13, unsafe.getObject(obj, j7), zzv(i9));
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 61:
                    if (zzM(obj, i13, i9)) {
                        zzei zzeiVar2 = (zzei) unsafe.getObject(obj, j7);
                        iZzC5 = zzep.zzC(i13 << 3);
                        iZzd = zzeiVar2.zzd();
                        iZzC6 = zzep.zzC(iZzd);
                        Zzh = iZzC5 + iZzC6 + iZzd;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 62:
                    if (zzM(obj, i13, i9)) {
                        int iZzo = zzo(obj, j7);
                        iZzC3 = zzep.zzC(i13 << 3);
                        iZzD = zzep.zzC(iZzo);
                        Zzh = iZzC3 + iZzD;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 63:
                    if (zzM(obj, i13, i9)) {
                        long jZzo2 = zzo(obj, j7);
                        iZzC3 = zzep.zzC(i13 << 3);
                        iZzD = zzep.zzD(jZzo2);
                        Zzh = iZzC3 + iZzD;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 64:
                    if (zzM(obj, i13, i9)) {
                        iZzC2 = zzep.zzC(i13 << 3);
                        Zzh = iZzC2 + 4;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 65:
                    if (zzM(obj, i13, i9)) {
                        iZzC = zzep.zzC(i13 << 3);
                        Zzh = iZzC + 8;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 66:
                    if (zzM(obj, i13, i9)) {
                        int iZzo2 = zzo(obj, j7);
                        iZzC3 = zzep.zzC(i13 << 3);
                        iZzD = zzep.zzC((iZzo2 >> 31) ^ (iZzo2 + iZzo2));
                        Zzh = iZzC3 + iZzD;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 67:
                    if (zzM(obj, i13, i9)) {
                        long jZzt3 = zzt(obj, j7);
                        iZzC3 = zzep.zzC(i13 << 3);
                        iZzD = zzep.zzD((jZzt3 >> 63) ^ (jZzt3 + jZzt3));
                        Zzh = iZzC3 + iZzD;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 68:
                    if (zzM(obj, i13, i9)) {
                        Zzh = zzep.zzy(i13, (zzgl) unsafe.getObject(obj, j7), zzv(i9));
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                default:
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final int zzb(Object obj) {
        int i7;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i8;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i9 >= iArr.length) {
                int iHashCode = (i10 * 53) + ((zzfi) obj).zzc.hashCode();
                return this.zzh ? (iHashCode * 53) + ((zzff) obj).zzb.zza.hashCode() : iHashCode;
            }
            int iZzs = zzs(i9);
            int i11 = 1048575 & iZzs;
            int iZzr = zzr(iZzs);
            int i12 = iArr[i9];
            long j7 = i11;
            int iHashCode2 = 37;
            switch (iZzr) {
                case 0:
                    i7 = i10 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzho.zza(obj, j7));
                    byte[] bArr = zzfo.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 1:
                    i7 = i10 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzho.zzb(obj, j7));
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 2:
                    i7 = i10 * 53;
                    jDoubleToLongBits = zzho.zzd(obj, j7);
                    byte[] bArr2 = zzfo.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 3:
                    i7 = i10 * 53;
                    jDoubleToLongBits = zzho.zzd(obj, j7);
                    byte[] bArr3 = zzfo.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 4:
                    i7 = i10 * 53;
                    iFloatToIntBits = zzho.zzc(obj, j7);
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 5:
                    i7 = i10 * 53;
                    jDoubleToLongBits = zzho.zzd(obj, j7);
                    byte[] bArr4 = zzfo.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 6:
                    i7 = i10 * 53;
                    iFloatToIntBits = zzho.zzc(obj, j7);
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 7:
                    i7 = i10 * 53;
                    iFloatToIntBits = zzfo.zza(zzho.zzw(obj, j7));
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 8:
                    i7 = i10 * 53;
                    iFloatToIntBits = ((String) zzho.zzf(obj, j7)).hashCode();
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 9:
                    i8 = i10 * 53;
                    Object objZzf = zzho.zzf(obj, j7);
                    if (objZzf != null) {
                        iHashCode2 = objZzf.hashCode();
                    }
                    i10 = i8 + iHashCode2;
                    break;
                case 10:
                    i7 = i10 * 53;
                    iFloatToIntBits = zzho.zzf(obj, j7).hashCode();
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 11:
                    i7 = i10 * 53;
                    iFloatToIntBits = zzho.zzc(obj, j7);
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 12:
                    i7 = i10 * 53;
                    iFloatToIntBits = zzho.zzc(obj, j7);
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 13:
                    i7 = i10 * 53;
                    iFloatToIntBits = zzho.zzc(obj, j7);
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 14:
                    i7 = i10 * 53;
                    jDoubleToLongBits = zzho.zzd(obj, j7);
                    byte[] bArr5 = zzfo.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 15:
                    i7 = i10 * 53;
                    iFloatToIntBits = zzho.zzc(obj, j7);
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 16:
                    i7 = i10 * 53;
                    jDoubleToLongBits = zzho.zzd(obj, j7);
                    byte[] bArr6 = zzfo.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 17:
                    i8 = i10 * 53;
                    Object objZzf2 = zzho.zzf(obj, j7);
                    if (objZzf2 != null) {
                        iHashCode2 = objZzf2.hashCode();
                    }
                    i10 = i8 + iHashCode2;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i7 = i10 * 53;
                    iFloatToIntBits = zzho.zzf(obj, j7).hashCode();
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 50:
                    i7 = i10 * 53;
                    iFloatToIntBits = zzho.zzf(obj, j7).hashCode();
                    i10 = i7 + iFloatToIntBits;
                    break;
                case 51:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzm(obj, j7));
                        byte[] bArr7 = zzfo.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzn(obj, j7));
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        jDoubleToLongBits = zzt(obj, j7);
                        byte[] bArr8 = zzfo.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        jDoubleToLongBits = zzt(obj, j7);
                        byte[] bArr9 = zzfo.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        iFloatToIntBits = zzo(obj, j7);
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        jDoubleToLongBits = zzt(obj, j7);
                        byte[] bArr10 = zzfo.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        iFloatToIntBits = zzo(obj, j7);
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        iFloatToIntBits = zzfo.zza(zzN(obj, j7));
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        iFloatToIntBits = ((String) zzho.zzf(obj, j7)).hashCode();
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        iFloatToIntBits = zzho.zzf(obj, j7).hashCode();
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        iFloatToIntBits = zzho.zzf(obj, j7).hashCode();
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        iFloatToIntBits = zzo(obj, j7);
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        iFloatToIntBits = zzo(obj, j7);
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        iFloatToIntBits = zzo(obj, j7);
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        jDoubleToLongBits = zzt(obj, j7);
                        byte[] bArr11 = zzfo.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        iFloatToIntBits = zzo(obj, j7);
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        jDoubleToLongBits = zzt(obj, j7);
                        byte[] bArr12 = zzfo.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (zzM(obj, i12, i9)) {
                        i7 = i10 * 53;
                        iFloatToIntBits = zzho.zzf(obj, j7).hashCode();
                        i10 = i7 + iFloatToIntBits;
                    }
                    break;
            }
            i9 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:124:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:125:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:133:0x0427  */
    /* JADX WARN: Code duplicated, block: B:136:0x043a  */
    /* JADX WARN: Code duplicated, block: B:138:0x043d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0460  */
    /* JADX WARN: Code duplicated, block: B:142:0x0468 A[LOOP:2: B:139:0x045e->B:142:0x0468, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x048e  */
    /* JADX WARN: Code duplicated, block: B:149:0x049f  */
    /* JADX WARN: Code duplicated, block: B:151:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:153:0x04b9 A[LOOP:3: B:152:0x04b7->B:153:0x04b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:158:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:160:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:162:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:164:0x04f1 A[LOOP:4: B:161:0x04e7->B:164:0x04f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:167:0x0504  */
    /* JADX WARN: Code duplicated, block: B:169:0x0511  */
    /* JADX WARN: Code duplicated, block: B:171:0x051e A[LOOP:5: B:170:0x051c->B:171:0x051e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:176:0x0535 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x0537  */
    /* JADX WARN: Code duplicated, block: B:179:0x054a  */
    /* JADX WARN: Code duplicated, block: B:181:0x0552 A[LOOP:6: B:178:0x0548->B:181:0x0552, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:182:0x0560  */
    /* JADX WARN: Code duplicated, block: B:184:0x056d  */
    /* JADX WARN: Code duplicated, block: B:185:0x0572 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x0574  */
    /* JADX WARN: Code duplicated, block: B:189:0x058b  */
    /* JADX WARN: Code duplicated, block: B:191:0x058f  */
    /* JADX WARN: Code duplicated, block: B:193:0x059a  */
    /* JADX WARN: Code duplicated, block: B:195:0x05ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:196:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:198:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:202:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:203:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:206:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:209:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:213:0x0613  */
    /* JADX WARN: Code duplicated, block: B:215:0x0622  */
    /* JADX WARN: Code duplicated, block: B:217:0x062a  */
    /* JADX WARN: Code duplicated, block: B:219:0x062e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x0630  */
    /* JADX WARN: Code duplicated, block: B:221:0x0636  */
    /* JADX WARN: Code duplicated, block: B:224:0x0640  */
    /* JADX WARN: Code duplicated, block: B:226:0x0648  */
    /* JADX WARN: Code duplicated, block: B:228:0x0650  */
    /* JADX WARN: Code duplicated, block: B:230:0x0654 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:242:0x067f  */
    /* JADX WARN: Code duplicated, block: B:243:0x0682  */
    /* JADX WARN: Code duplicated, block: B:245:0x0691  */
    /* JADX WARN: Code duplicated, block: B:247:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:248:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:250:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:252:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:254:0x06e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:255:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:256:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:259:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:261:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:263:0x0704 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    /* JADX WARN: Code duplicated, block: B:272:0x0728  */
    /* JADX WARN: Code duplicated, block: B:274:0x0730 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:275:0x0732  */
    /* JADX WARN: Code duplicated, block: B:276:0x0736  */
    /* JADX WARN: Code duplicated, block: B:278:0x073e  */
    /* JADX WARN: Code duplicated, block: B:280:0x074e  */
    /* JADX WARN: Code duplicated, block: B:282:0x0756  */
    /* JADX WARN: Code duplicated, block: B:284:0x075e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:288:0x076c  */
    /* JADX WARN: Code duplicated, block: B:298:0x079e  */
    /* JADX WARN: Code duplicated, block: B:300:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:302:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:304:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:306:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:307:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:30:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:313:0x07e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:314:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:316:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:317:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    /* JADX WARN: Code duplicated, block: B:320:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:322:0x0801  */
    /* JADX WARN: Code duplicated, block: B:324:0x080b  */
    /* JADX WARN: Code duplicated, block: B:325:0x080d  */
    /* JADX WARN: Code duplicated, block: B:329:0x081b  */
    /* JADX WARN: Code duplicated, block: B:331:0x082b  */
    /* JADX WARN: Code duplicated, block: B:333:0x083a  */
    /* JADX WARN: Code duplicated, block: B:335:0x0846 A[LOOP:14: B:334:0x0844->B:335:0x0846, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:342:0x085f  */
    /* JADX WARN: Code duplicated, block: B:344:0x0862  */
    /* JADX WARN: Code duplicated, block: B:346:0x0871  */
    /* JADX WARN: Code duplicated, block: B:348:0x0879 A[LOOP:15: B:345:0x086f->B:348:0x0879, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:350:0x0888  */
    /* JADX WARN: Code duplicated, block: B:352:0x0898  */
    /* JADX WARN: Code duplicated, block: B:354:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:356:0x08b3 A[LOOP:16: B:355:0x08b1->B:356:0x08b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:363:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:365:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:367:0x08df  */
    /* JADX WARN: Code duplicated, block: B:369:0x08e7 A[LOOP:17: B:366:0x08dd->B:369:0x08e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:370:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:372:0x0901  */
    /* JADX WARN: Code duplicated, block: B:373:0x0907 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:374:0x0909  */
    /* JADX WARN: Code duplicated, block: B:376:0x091d  */
    /* JADX WARN: Code duplicated, block: B:378:0x092e  */
    /* JADX WARN: Code duplicated, block: B:380:0x093b A[LOOP:18: B:379:0x0939->B:380:0x093b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:385:0x094f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:386:0x0951  */
    /* JADX WARN: Code duplicated, block: B:388:0x0960  */
    /* JADX WARN: Code duplicated, block: B:390:0x0968 A[LOOP:19: B:387:0x095e->B:390:0x0968, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:391:0x0972  */
    /* JADX WARN: Code duplicated, block: B:393:0x0983  */
    /* JADX WARN: Code duplicated, block: B:395:0x0992  */
    /* JADX WARN: Code duplicated, block: B:397:0x099e A[LOOP:20: B:396:0x099c->B:397:0x099e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:404:0x09bc  */
    /* JADX WARN: Code duplicated, block: B:406:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:408:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:410:0x09da A[LOOP:21: B:407:0x09d0->B:410:0x09da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:411:0x09e8  */
    /* JADX WARN: Code duplicated, block: B:413:0x09f9  */
    /* JADX WARN: Code duplicated, block: B:415:0x0a08  */
    /* JADX WARN: Code duplicated, block: B:417:0x0a14 A[LOOP:22: B:416:0x0a12->B:417:0x0a14, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:424:0x0a31  */
    /* JADX WARN: Code duplicated, block: B:426:0x0a34  */
    /* JADX WARN: Code duplicated, block: B:428:0x0a47  */
    /* JADX WARN: Code duplicated, block: B:430:0x0a4f A[LOOP:23: B:427:0x0a45->B:430:0x0a4f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:431:0x0a5d A[PHI: r0 r8 r9 r10 r11 r14 r15 r26 r29
  0x0a5d: PHI (r0v66 byte[]) = (r0v20 byte[]), (r0v23 byte[]), (r0v26 byte[]), (r0v42 byte[]), (r0v53 byte[]), (r14v39 byte[]) binds: [B:425:0x0a32, B:405:0x09bd, B:385:0x094f, B:299:0x07a1, B:247:0x06b5, B:148:0x049b] A[DONT_GENERATE, DONT_INLINE]
  0x0a5d: PHI (r8v85 com.google.android.gms.internal.play_billing.zzdw) = 
  (r8v49 com.google.android.gms.internal.play_billing.zzdw)
  (r8v50 com.google.android.gms.internal.play_billing.zzdw)
  (r8v51 com.google.android.gms.internal.play_billing.zzdw)
  (r8v69 com.google.android.gms.internal.play_billing.zzdw)
  (r8v74 com.google.android.gms.internal.play_billing.zzdw)
  (r8v86 com.google.android.gms.internal.play_billing.zzdw)
 binds: [B:425:0x0a32, B:405:0x09bd, B:385:0x094f, B:299:0x07a1, B:247:0x06b5, B:148:0x049b] A[DONT_GENERATE, DONT_INLINE]
  0x0a5d: PHI (r9v71 int) = (r9v40 int), (r9v41 int), (r9v42 int), (r9v46 int), (r9v58 int), (r9v72 int) binds: [B:425:0x0a32, B:405:0x09bd, B:385:0x094f, B:299:0x07a1, B:247:0x06b5, B:148:0x049b] A[DONT_GENERATE, DONT_INLINE]
  0x0a5d: PHI (r10v90 int) = (r10v49 int), (r10v50 int), (r10v51 int), (r10v61 int), (r10v74 int), (r10v91 int) binds: [B:425:0x0a32, B:405:0x09bd, B:385:0x094f, B:299:0x07a1, B:247:0x06b5, B:148:0x049b] A[DONT_GENERATE, DONT_INLINE]
  0x0a5d: PHI (r11v61 'this' com.google.android.gms.internal.play_billing.zzgo<T>) = 
  (r11v31 'this' com.google.android.gms.internal.play_billing.zzgo<T>)
  (r11v32 'this' com.google.android.gms.internal.play_billing.zzgo<T>)
  (r11v33 'this' com.google.android.gms.internal.play_billing.zzgo<T>)
  (r33v0 'this' com.google.android.gms.internal.play_billing.zzgo<T> A[IMMUTABLE_TYPE, THIS])
  (r11v47 'this' com.google.android.gms.internal.play_billing.zzgo<T>)
  (r11v62 'this' com.google.android.gms.internal.play_billing.zzgo<T>)
 binds: [B:425:0x0a32, B:405:0x09bd, B:385:0x094f, B:299:0x07a1, B:247:0x06b5, B:148:0x049b] A[DONT_GENERATE, DONT_INLINE]
  0x0a5d: PHI (r14v59 int) = (r14v40 int), (r14v41 int), (r14v42 int), (r14v52 int), (r14v56 int), (r14v60 int) binds: [B:425:0x0a32, B:405:0x09bd, B:385:0x094f, B:299:0x07a1, B:247:0x06b5, B:148:0x049b] A[DONT_GENERATE, DONT_INLINE]
  0x0a5d: PHI (r15v72 int) = (r15v46 int), (r15v47 int), (r15v48 int), (r15v58 int), (r15v62 int), (r15v73 int) binds: [B:425:0x0a32, B:405:0x09bd, B:385:0x094f, B:299:0x07a1, B:247:0x06b5, B:148:0x049b] A[DONT_GENERATE, DONT_INLINE]
  0x0a5d: PHI (r26v34 sun.misc.Unsafe) = 
  (r26v8 sun.misc.Unsafe)
  (r26v9 sun.misc.Unsafe)
  (r26v10 sun.misc.Unsafe)
  (r26v20 sun.misc.Unsafe)
  (r26v24 sun.misc.Unsafe)
  (r26v35 sun.misc.Unsafe)
 binds: [B:425:0x0a32, B:405:0x09bd, B:385:0x094f, B:299:0x07a1, B:247:0x06b5, B:148:0x049b] A[DONT_GENERATE, DONT_INLINE]
  0x0a5d: PHI (r29v36 int) = (r29v24 int), (r29v24 int), (r29v24 int), (r29v24 int), (r29v27 int), (r29v37 int) binds: [B:425:0x0a32, B:405:0x09bd, B:385:0x094f, B:299:0x07a1, B:247:0x06b5, B:148:0x049b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:443:0x0aa6  */
    /* JADX WARN: Code duplicated, block: B:446:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:448:0x0ac4  */
    /* JADX WARN: Code duplicated, block: B:450:0x0ad4 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:451:0x0ae5  */
    /* JADX WARN: Code duplicated, block: B:453:0x0ae8  */
    /* JADX WARN: Code duplicated, block: B:454:0x0b1c  */
    /* JADX WARN: Code duplicated, block: B:455:0x0b1e  */
    /* JADX WARN: Code duplicated, block: B:457:0x0b2e  */
    /* JADX WARN: Code duplicated, block: B:460:0x0b53  */
    /* JADX WARN: Code duplicated, block: B:461:0x0b5f  */
    /* JADX WARN: Code duplicated, block: B:463:0x0b70  */
    /* JADX WARN: Code duplicated, block: B:467:0x0b93  */
    /* JADX WARN: Code duplicated, block: B:469:0x0ba4  */
    /* JADX WARN: Code duplicated, block: B:475:0x0bc4  */
    /* JADX WARN: Code duplicated, block: B:476:0x0bcf  */
    /* JADX WARN: Code duplicated, block: B:478:0x0be1  */
    /* JADX WARN: Code duplicated, block: B:479:0x0bee  */
    /* JADX WARN: Code duplicated, block: B:481:0x0bfc  */
    /* JADX WARN: Code duplicated, block: B:482:0x0c21  */
    /* JADX WARN: Code duplicated, block: B:483:0x0c2c  */
    /* JADX WARN: Code duplicated, block: B:485:0x0c42  */
    /* JADX WARN: Code duplicated, block: B:487:0x0c4a  */
    /* JADX WARN: Code duplicated, block: B:488:0x0c4e  */
    /* JADX WARN: Code duplicated, block: B:497:0x0c72  */
    /* JADX WARN: Code duplicated, block: B:499:0x0c87  */
    /* JADX WARN: Code duplicated, block: B:501:0x0c91  */
    /* JADX WARN: Code duplicated, block: B:502:0x0c93  */
    /* JADX WARN: Code duplicated, block: B:505:0x0ca2  */
    /* JADX WARN: Code duplicated, block: B:507:0x0cb8  */
    /* JADX WARN: Code duplicated, block: B:508:0x0cc9  */
    /* JADX WARN: Code duplicated, block: B:510:0x0cdf  */
    /* JADX WARN: Code duplicated, block: B:511:0x0cf0  */
    /* JADX WARN: Code duplicated, block: B:513:0x0d05  */
    /* JADX WARN: Code duplicated, block: B:514:0x0d16  */
    /* JADX WARN: Code duplicated, block: B:516:0x0d2b  */
    /* JADX WARN: Code duplicated, block: B:517:0x0d3d  */
    /* JADX WARN: Code duplicated, block: B:519:0x0d53  */
    /* JADX WARN: Code duplicated, block: B:520:0x0d69  */
    /* JADX WARN: Code duplicated, block: B:522:0x0d7f  */
    /* JADX WARN: Code duplicated, block: B:523:0x0d95 A[PHI: r3 r4 r10 r12 r15 r20 r26
  0x0d95: PHI (r3v112 com.google.android.gms.internal.play_billing.zzdw) = 
  (r3v85 com.google.android.gms.internal.play_billing.zzdw)
  (r3v86 com.google.android.gms.internal.play_billing.zzdw)
  (r3v87 com.google.android.gms.internal.play_billing.zzdw)
  (r3v88 com.google.android.gms.internal.play_billing.zzdw)
  (r3v89 com.google.android.gms.internal.play_billing.zzdw)
  (r3v90 com.google.android.gms.internal.play_billing.zzdw)
  (r3v92 com.google.android.gms.internal.play_billing.zzdw)
  (r3v93 com.google.android.gms.internal.play_billing.zzdw)
  (r3v100 com.google.android.gms.internal.play_billing.zzdw)
  (r3v106 com.google.android.gms.internal.play_billing.zzdw)
  (r3v113 com.google.android.gms.internal.play_billing.zzdw)
 binds: [B:521:0x0d7d, B:518:0x0d51, B:515:0x0d29, B:512:0x0d03, B:509:0x0cdd, B:506:0x0cb6, B:498:0x0c85, B:484:0x0c40, B:466:0x0b90, B:460:0x0b53, B:450:0x0ad4] A[DONT_GENERATE, DONT_INLINE]
  0x0d95: PHI (r4v92 int) = 
  (r4v66 int)
  (r4v67 int)
  (r4v68 int)
  (r4v69 int)
  (r4v70 int)
  (r4v71 int)
  (r4v73 int)
  (r4v74 int)
  (r38v0 int A[IMMUTABLE_TYPE, METHOD_ARGUMENT])
  (r4v86 int)
  (r4v93 int)
 binds: [B:521:0x0d7d, B:518:0x0d51, B:515:0x0d29, B:512:0x0d03, B:509:0x0cdd, B:506:0x0cb6, B:498:0x0c85, B:484:0x0c40, B:466:0x0b90, B:460:0x0b53, B:450:0x0ad4] A[DONT_GENERATE, DONT_INLINE]
  0x0d95: PHI (r10v125 sun.misc.Unsafe) = 
  (r10v102 sun.misc.Unsafe)
  (r10v103 sun.misc.Unsafe)
  (r10v104 sun.misc.Unsafe)
  (r10v105 sun.misc.Unsafe)
  (r10v106 sun.misc.Unsafe)
  (r10v107 sun.misc.Unsafe)
  (r10v109 sun.misc.Unsafe)
  (r10v110 sun.misc.Unsafe)
  (r10v114 sun.misc.Unsafe)
  (r10v120 sun.misc.Unsafe)
  (r10v126 sun.misc.Unsafe)
 binds: [B:521:0x0d7d, B:518:0x0d51, B:515:0x0d29, B:512:0x0d03, B:509:0x0cdd, B:506:0x0cb6, B:498:0x0c85, B:484:0x0c40, B:466:0x0b90, B:460:0x0b53, B:450:0x0ad4] A[DONT_GENERATE, DONT_INLINE]
  0x0d95: PHI (r12v78 int) = 
  (r12v50 int)
  (r12v51 int)
  (r12v52 int)
  (r12v53 int)
  (r12v54 int)
  (r12v55 int)
  (r12v57 int)
  (r12v58 int)
  (r12v64 int)
  (r12v73 int)
  (r12v79 int)
 binds: [B:521:0x0d7d, B:518:0x0d51, B:515:0x0d29, B:512:0x0d03, B:509:0x0cdd, B:506:0x0cb6, B:498:0x0c85, B:484:0x0c40, B:466:0x0b90, B:460:0x0b53, B:450:0x0ad4] A[DONT_GENERATE, DONT_INLINE]
  0x0d95: PHI (r15v110 int) = 
  (r15v86 int)
  (r15v87 int)
  (r15v88 int)
  (r15v89 int)
  (r15v90 int)
  (r15v91 int)
  (r15v93 int)
  (r15v94 int)
  (r15v98 int)
  (r15v105 int)
  (r15v111 int)
 binds: [B:521:0x0d7d, B:518:0x0d51, B:515:0x0d29, B:512:0x0d03, B:509:0x0cdd, B:506:0x0cb6, B:498:0x0c85, B:484:0x0c40, B:466:0x0b90, B:460:0x0b53, B:450:0x0ad4] A[DONT_GENERATE, DONT_INLINE]
  0x0d95: PHI (r20v23 int) = 
  (r20v5 int)
  (r20v6 int)
  (r20v7 int)
  (r20v8 int)
  (r20v9 int)
  (r20v10 int)
  (r20v12 int)
  (r20v13 int)
  (r20v16 int)
  (r20v20 int)
  (r20v24 int)
 binds: [B:521:0x0d7d, B:518:0x0d51, B:515:0x0d29, B:512:0x0d03, B:509:0x0cdd, B:506:0x0cb6, B:498:0x0c85, B:484:0x0c40, B:466:0x0b90, B:460:0x0b53, B:450:0x0ad4] A[DONT_GENERATE, DONT_INLINE]
  0x0d95: PHI (r26v64 int) = 
  (r26v46 int)
  (r26v47 int)
  (r26v48 int)
  (r26v49 int)
  (r26v50 int)
  (r26v51 int)
  (r26v53 int)
  (r26v54 int)
  (r26v57 int)
  (r26v61 int)
  (r26v65 int)
 binds: [B:521:0x0d7d, B:518:0x0d51, B:515:0x0d29, B:512:0x0d03, B:509:0x0cdd, B:506:0x0cb6, B:498:0x0c85, B:484:0x0c40, B:466:0x0b90, B:460:0x0b53, B:450:0x0ad4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:533:0x0dc6  */
    /* JADX WARN: Code duplicated, block: B:535:0x0dd0  */
    /* JADX WARN: Code duplicated, block: B:537:0x0dda  */
    /* JADX WARN: Code duplicated, block: B:541:0x0df4  */
    /* JADX WARN: Code duplicated, block: B:573:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:574:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:575:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:576:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:577:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:578:0x021a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:579:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:581:0x02cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x02ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:583:0x0313 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:584:0x0333 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:585:0x0357 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x037c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x03b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:588:0x04cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x052f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:590:0x0679 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:591:0x0673 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:592:0x066a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x0664 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x0722 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x0715 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x0798 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:597:0x0792 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x0782 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x077c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:600:0x07da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x0859 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:602:0x0853 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x08c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x08c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x0949 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x09b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:607:0x09b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x0a2b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x0a25 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x0a61 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x0a93 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x0d98 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x0def A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x039b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:620:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:623:0x0243 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x0291 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x02b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x02d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x031e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x0366 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:648:0x040c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x03fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:650:0x03ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x0a80 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x0a74 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x0dac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:0x041a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x0a90 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:0x0480 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:0x04ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:0x04ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:680:0x05f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x05df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:0x0670 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:685:0x065c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:687:0x0656 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:693:0x071b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x070a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:0x0706 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:0x0788 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x0764 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:0x0760 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:0x0813 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:717:0x0883 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:719:0x0883 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:723:0x091a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:726:0x091a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:729:0x091a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x025b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0264  */
    /* JADX WARN: Code duplicated, block: B:80:0x026c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0270  */
    /* JADX WARN: Code duplicated, block: B:84:0x0275  */
    /* JADX WARN: Code duplicated, block: B:93:0x02af  */
    /* JADX WARN: Code duplicated, block: B:94:0x02b1  */
    final int zzc(Object obj, byte[] bArr, int i7, int i8, int i9, zzdw zzdwVar) throws IOException {
        zzgo<T> zzgoVar;
        Unsafe unsafe;
        int i10;
        int i11;
        int i12;
        int iZzq;
        int i13;
        int i14;
        int i15;
        byte[] bArr2;
        int i16;
        int iZzh;
        zzeu zzeuVar;
        zzgl zzglVar;
        int i17;
        int[] iArr;
        int i18;
        int iZzr;
        long j7;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        byte[] bArr3;
        int i28;
        zzdw zzdwVar2;
        Unsafe unsafe2;
        boolean z6;
        int iZzi;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        Unsafe unsafe3;
        int i35;
        int i36;
        int i37;
        Unsafe unsafe4;
        int i38;
        int i39;
        zzfn zzfnVarZzd;
        int size;
        int i40;
        long j8;
        zzfn zzfnVarZzd2;
        zzfn zzfnVar;
        zzdw zzdwVar3;
        int i41;
        int i42;
        int i43;
        Unsafe unsafe5;
        int i44;
        int iZzl;
        zzer zzerVar;
        int iZzi2;
        zzer zzerVar2;
        int iZzi3;
        int i45;
        int i46;
        zzfb zzfbVar;
        int iZzi4;
        zzfb zzfbVar2;
        int i47;
        int i48;
        zzga zzgaVar;
        int iZzi5;
        zzga zzgaVar2;
        int i49;
        zzdw zzdwVar4;
        int i50;
        int iZzf;
        int iZze;
        zzga zzgaVar3;
        int iZzi6;
        zzga zzgaVar4;
        int i51;
        int i52;
        zzfj zzfjVar;
        int iZzi7;
        zzfj zzfjVar2;
        int i53;
        int i54;
        zzdy zzdyVar;
        boolean z7;
        int iZzi8;
        boolean z8;
        zzdy zzdyVar2;
        int i55;
        boolean z9;
        int i56;
        int i57;
        int i58;
        int iZzi9;
        int i59;
        int i60;
        int i61;
        int iZzi10;
        int i62;
        zzdw zzdwVar5;
        int i63;
        int i64;
        int iZzi11;
        int i65;
        int iZzk;
        zzfl zzflVarZzu;
        zzhh zzhhVar;
        int i66;
        int i67;
        Iterator it;
        Object objZzn;
        int iIntValue;
        int size2;
        Object objZzn2;
        int i68;
        int i69;
        Integer num;
        int iIntValue2;
        int i70;
        zzdw zzdwVar6;
        int i71;
        zzfj zzfjVar3;
        int iZzi12;
        int iZzi13;
        zzfj zzfjVar4;
        int i72;
        zzga zzgaVar5;
        int iZzi14;
        zzga zzgaVar6;
        int i73;
        int i74;
        zzgv zzgvVarZzv;
        int iZzc;
        int i75;
        int iZzi15;
        zzgo<T> zzgoVar2;
        Object object;
        long j9;
        int i76;
        int i77;
        int i78;
        int iZzl2;
        boolean z10;
        int iZzi16;
        int i79;
        int i80;
        int i81;
        zzdw zzdwVar7;
        int i82;
        int i83;
        int i84;
        int iZza;
        int i85;
        zzfl zzflVarZzu2;
        zzgo<T> zzgoVar3 = this;
        byte[] bArr4 = bArr;
        int i86 = i8;
        int i87 = i9;
        zzdw zzdwVar8 = zzdwVar;
        zzA(obj);
        Unsafe unsafe6 = zzb;
        int i88 = 0;
        int iZzm = i7;
        int i89 = 0;
        int i90 = 0;
        int i91 = 0;
        int i92 = -1;
        int i93 = 1048575;
        while (true) {
            if (iZzm < i86) {
                int i94 = iZzm + 1;
                byte b7 = bArr4[iZzm];
                if (b7 < 0) {
                    iZzm = zzdx.zzj(b7, bArr4, i94, zzdwVar8);
                    i90 = zzdwVar8.zza;
                } else {
                    i90 = b7;
                    iZzm = i94;
                }
                int i95 = i90 >>> 3;
                if (i95 > i92) {
                    iZzq = (i95 < zzgoVar3.zze || i95 > zzgoVar3.zzf) ? -1 : zzgoVar3.zzq(i95, i89 / 3);
                } else {
                    if (i95 < zzgoVar3.zze || i95 > zzgoVar3.zzf) {
                        i11 = -1;
                        i12 = -1;
                    } else {
                        iZzq = zzgoVar3.zzq(i95, i88);
                    }
                    if (i12 == i11) {
                        i17 = i90 & 7;
                        iArr = zzgoVar3.zzc;
                        i18 = iArr[i12 + 1];
                        iZzr = zzr(i18);
                        j7 = i18 & 1048575;
                        i19 = iZzm;
                        i20 = i90;
                        if (iZzr <= 17) {
                            int i96 = iArr[i12 + 2];
                            i21 = 1 << (i96 >>> 20);
                            i22 = 1048575;
                            i23 = i96 & 1048575;
                            if (i23 != i93) {
                                if (i93 != 1048575) {
                                    unsafe6.putInt(obj, i93, i91);
                                    i22 = 1048575;
                                }
                                if (i23 == i22) {
                                    i91 = 0;
                                } else {
                                    i91 = unsafe6.getInt(obj, i23);
                                }
                                i24 = i23;
                            } else {
                                i24 = i93;
                            }
                            switch (iZzr) {
                                case 0:
                                    i28 = i9;
                                    zzdwVar2 = zzdwVar8;
                                    i16 = i12;
                                    i25 = i24;
                                    i26 = i95;
                                    i27 = i19;
                                    i13 = 0;
                                    bArr3 = bArr;
                                    unsafe2 = unsafe6;
                                    if (i17 == 1) {
                                        iZzm = i27 + 8;
                                        i91 |= i21;
                                        zzho.zzo(obj, j7, Double.longBitsToDouble(zzdx.zzo(bArr3, i27)));
                                        i86 = i8;
                                        i87 = i28;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe6 = unsafe2;
                                        i88 = i13;
                                        i90 = i20;
                                        i92 = i26;
                                        i93 = i25;
                                        bArr4 = bArr3;
                                        i89 = i16;
                                    } else {
                                        iZzm = i27;
                                        i9 = i28;
                                        bArr2 = bArr3;
                                        i14 = i91;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe = unsafe2;
                                        i90 = i20;
                                        i15 = i26;
                                        i93 = i25;
                                    }
                                    break;
                                case 1:
                                    i28 = i9;
                                    zzdwVar2 = zzdwVar8;
                                    i16 = i12;
                                    i25 = i24;
                                    i26 = i95;
                                    i27 = i19;
                                    i13 = 0;
                                    bArr3 = bArr;
                                    unsafe2 = unsafe6;
                                    if (i17 == 5) {
                                        iZzm = i27 + 4;
                                        i91 |= i21;
                                        zzho.zzp(obj, j7, Float.intBitsToFloat(zzdx.zzb(bArr3, i27)));
                                        i86 = i8;
                                        i87 = i28;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe6 = unsafe2;
                                        i88 = i13;
                                        i90 = i20;
                                        i92 = i26;
                                        i93 = i25;
                                        bArr4 = bArr3;
                                        i89 = i16;
                                    } else {
                                        iZzm = i27;
                                        i9 = i28;
                                        bArr2 = bArr3;
                                        i14 = i91;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe = unsafe2;
                                        i90 = i20;
                                        i15 = i26;
                                        i93 = i25;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    i28 = i9;
                                    zzdwVar2 = zzdwVar8;
                                    i16 = i12;
                                    i25 = i24;
                                    i26 = i95;
                                    i27 = i19;
                                    i13 = 0;
                                    bArr3 = bArr;
                                    unsafe2 = unsafe6;
                                    if (i17 == 0) {
                                        i91 |= i21;
                                        iZzm = zzdx.zzl(bArr3, i27, zzdwVar2);
                                        unsafe2.putLong(obj, j7, zzdwVar2.zzb);
                                        i86 = i8;
                                        i87 = i28;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe6 = unsafe2;
                                        i88 = i13;
                                        i90 = i20;
                                        i92 = i26;
                                        i93 = i25;
                                        bArr4 = bArr3;
                                        i89 = i16;
                                    } else {
                                        iZzm = i27;
                                        i9 = i28;
                                        bArr2 = bArr3;
                                        i14 = i91;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe = unsafe2;
                                        i90 = i20;
                                        i15 = i26;
                                        i93 = i25;
                                    }
                                    break;
                                case 4:
                                case 11:
                                    i28 = i9;
                                    zzdwVar2 = zzdwVar8;
                                    i16 = i12;
                                    i25 = i24;
                                    i26 = i95;
                                    i27 = i19;
                                    i13 = 0;
                                    bArr3 = bArr;
                                    unsafe2 = unsafe6;
                                    if (i17 == 0) {
                                        i91 |= i21;
                                        iZzm = zzdx.zzi(bArr3, i27, zzdwVar2);
                                        unsafe2.putInt(obj, j7, zzdwVar2.zza);
                                        i86 = i8;
                                        i87 = i28;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe6 = unsafe2;
                                        i88 = i13;
                                        i90 = i20;
                                        i92 = i26;
                                        i93 = i25;
                                        bArr4 = bArr3;
                                        i89 = i16;
                                    } else {
                                        iZzm = i27;
                                        i9 = i28;
                                        bArr2 = bArr3;
                                        i14 = i91;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe = unsafe2;
                                        i90 = i20;
                                        i15 = i26;
                                        i93 = i25;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    zzdwVar2 = zzdwVar8;
                                    i16 = i12;
                                    i25 = i24;
                                    i26 = i95;
                                    i27 = i19;
                                    i13 = 0;
                                    bArr3 = bArr;
                                    unsafe2 = unsafe6;
                                    if (i17 == 1) {
                                        iZzm = i27 + 8;
                                        i91 |= i21;
                                        i28 = i9;
                                        unsafe2.putLong(obj, j7, zzdx.zzo(bArr3, i27));
                                        i86 = i8;
                                        i87 = i28;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe6 = unsafe2;
                                        i88 = i13;
                                        i90 = i20;
                                        i92 = i26;
                                        i93 = i25;
                                        bArr4 = bArr3;
                                        i89 = i16;
                                    } else {
                                        i28 = i9;
                                        iZzm = i27;
                                        i9 = i28;
                                        bArr2 = bArr3;
                                        i14 = i91;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe = unsafe2;
                                        i90 = i20;
                                        i15 = i26;
                                        i93 = i25;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    zzdwVar2 = zzdwVar8;
                                    i16 = i12;
                                    i25 = i24;
                                    i26 = i95;
                                    i27 = i19;
                                    i13 = 0;
                                    bArr3 = bArr;
                                    unsafe2 = unsafe6;
                                    if (i17 == 5) {
                                        iZzm = i27 + 4;
                                        i91 |= i21;
                                        unsafe2.putInt(obj, j7, zzdx.zzb(bArr3, i27));
                                        i86 = i8;
                                        i87 = i9;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe6 = unsafe2;
                                        i88 = i13;
                                        i90 = i20;
                                        i92 = i26;
                                        i93 = i25;
                                        bArr4 = bArr3;
                                        i89 = i16;
                                    } else {
                                        i28 = i9;
                                        iZzm = i27;
                                        i9 = i28;
                                        bArr2 = bArr3;
                                        i14 = i91;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe = unsafe2;
                                        i90 = i20;
                                        i15 = i26;
                                        i93 = i25;
                                    }
                                    break;
                                case 7:
                                    zzdwVar2 = zzdwVar8;
                                    i16 = i12;
                                    i25 = i24;
                                    i26 = i95;
                                    i27 = i19;
                                    i13 = 0;
                                    bArr3 = bArr;
                                    unsafe2 = unsafe6;
                                    if (i17 == 0) {
                                        i91 |= i21;
                                        iZzm = zzdx.zzl(bArr3, i27, zzdwVar2);
                                        if (zzdwVar2.zzb != 0) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        zzho.zzm(obj, j7, z6);
                                        i86 = i8;
                                        i87 = i9;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe6 = unsafe2;
                                        i88 = i13;
                                        i90 = i20;
                                        i92 = i26;
                                        i93 = i25;
                                        bArr4 = bArr3;
                                        i89 = i16;
                                    } else {
                                        i28 = i9;
                                        iZzm = i27;
                                        i9 = i28;
                                        bArr2 = bArr3;
                                        i14 = i91;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe = unsafe2;
                                        i90 = i20;
                                        i15 = i26;
                                        i93 = i25;
                                    }
                                    break;
                                case 8:
                                    zzdwVar2 = zzdwVar8;
                                    i16 = i12;
                                    i25 = i24;
                                    i26 = i95;
                                    i27 = i19;
                                    i13 = 0;
                                    bArr3 = bArr;
                                    unsafe2 = unsafe6;
                                    if (i17 == 2) {
                                        if ((i18 & 536870912) != 0) {
                                            i91 |= i21;
                                            iZzm = zzdx.zzg(bArr3, i27, zzdwVar2);
                                        } else {
                                            iZzi = zzdx.zzi(bArr3, i27, zzdwVar2);
                                            i29 = zzdwVar2.zza;
                                            if (i29 >= 0) {
                                                throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            int i97 = i91 | i21;
                                            if (i29 == 0) {
                                                zzdwVar2.zzc = "";
                                            } else {
                                                zzdwVar2.zzc = new String(bArr3, iZzi, i29, zzfo.zza);
                                                iZzi += i29;
                                            }
                                            iZzm = iZzi;
                                            i91 = i97;
                                        }
                                        unsafe2.putObject(obj, j7, zzdwVar2.zzc);
                                        i86 = i8;
                                        i87 = i9;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe6 = unsafe2;
                                        i88 = i13;
                                        i90 = i20;
                                        i92 = i26;
                                        i93 = i25;
                                        bArr4 = bArr3;
                                        i89 = i16;
                                    } else {
                                        i28 = i9;
                                        iZzm = i27;
                                        i9 = i28;
                                        bArr2 = bArr3;
                                        i14 = i91;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe = unsafe2;
                                        i90 = i20;
                                        i15 = i26;
                                        i93 = i25;
                                    }
                                    break;
                                case 9:
                                    zzdwVar2 = zzdwVar8;
                                    i16 = i12;
                                    i25 = i24;
                                    i26 = i95;
                                    i27 = i19;
                                    i30 = i20;
                                    i13 = 0;
                                    bArr3 = bArr;
                                    unsafe2 = unsafe6;
                                    i31 = i9;
                                    if (i17 == 2) {
                                        i91 |= i21;
                                        Object objZzx = zzgoVar3.zzx(obj, i16);
                                        i86 = i8;
                                        int iZzn = zzdx.zzn(objZzx, zzgoVar3.zzv(i16), bArr, i27, i86, zzdwVar);
                                        zzgoVar3.zzF(obj, i16, objZzx);
                                        iZzm = iZzn;
                                        i87 = i31;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe6 = unsafe2;
                                        i88 = 0;
                                        i93 = i25;
                                        i90 = i30;
                                        bArr4 = bArr3;
                                        i89 = i16;
                                        i92 = i26;
                                    } else {
                                        i20 = i30;
                                        i28 = i31;
                                        iZzm = i27;
                                        i9 = i28;
                                        bArr2 = bArr3;
                                        i14 = i91;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe = unsafe2;
                                        i90 = i20;
                                        i15 = i26;
                                        i93 = i25;
                                    }
                                    break;
                                case 10:
                                    zzdwVar2 = zzdwVar8;
                                    i16 = i12;
                                    i25 = i24;
                                    i26 = i95;
                                    i27 = i19;
                                    i30 = i20;
                                    i13 = 0;
                                    bArr3 = bArr;
                                    unsafe2 = unsafe6;
                                    i31 = i9;
                                    if (i17 == 2) {
                                        i91 |= i21;
                                        int iZza2 = zzdx.zza(bArr3, i27, zzdwVar2);
                                        unsafe2.putObject(obj, j7, zzdwVar2.zzc);
                                        iZzm = iZza2;
                                        i90 = i30;
                                        i86 = i8;
                                        zzdwVar8 = zzdwVar2;
                                        i88 = i13;
                                        i92 = i26;
                                        i93 = i25;
                                        i87 = i31;
                                        unsafe6 = unsafe2;
                                        bArr4 = bArr3;
                                        i89 = i16;
                                    } else {
                                        i20 = i30;
                                        i28 = i31;
                                        iZzm = i27;
                                        i9 = i28;
                                        bArr2 = bArr3;
                                        i14 = i91;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe = unsafe2;
                                        i90 = i20;
                                        i15 = i26;
                                        i93 = i25;
                                    }
                                    break;
                                case 12:
                                    zzdwVar2 = zzdwVar8;
                                    i16 = i12;
                                    i25 = i24;
                                    i26 = i95;
                                    i27 = i19;
                                    i13 = 0;
                                    bArr3 = bArr;
                                    unsafe2 = unsafe6;
                                    i31 = i9;
                                    if (i17 == 0) {
                                        int iZzi17 = zzdx.zzi(bArr3, i27, zzdwVar2);
                                        i32 = zzdwVar2.zza;
                                        zzfl zzflVarZzu3 = zzgoVar3.zzu(i16);
                                        if ((i18 & Integer.MIN_VALUE) != 0 || zzflVarZzu3 == null || zzflVarZzu3.zza(i32)) {
                                            i33 = i20;
                                            i91 |= i21;
                                            unsafe2.putInt(obj, j7, i32);
                                        } else {
                                            i33 = i20;
                                            zzd(obj).zzj(i33, Long.valueOf(i32));
                                        }
                                        iZzm = iZzi17;
                                        i90 = i33;
                                        i86 = i8;
                                        zzdwVar8 = zzdwVar2;
                                        i88 = i13;
                                        i92 = i26;
                                        i93 = i25;
                                        i87 = i31;
                                        unsafe6 = unsafe2;
                                        bArr4 = bArr3;
                                        i89 = i16;
                                    } else {
                                        i28 = i31;
                                        iZzm = i27;
                                        i9 = i28;
                                        bArr2 = bArr3;
                                        i14 = i91;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe = unsafe2;
                                        i90 = i20;
                                        i15 = i26;
                                        i93 = i25;
                                    }
                                    break;
                                case 15:
                                    zzdwVar2 = zzdwVar8;
                                    i16 = i12;
                                    i25 = i24;
                                    i26 = i95;
                                    i27 = i19;
                                    i13 = 0;
                                    bArr3 = bArr;
                                    unsafe2 = unsafe6;
                                    i31 = i9;
                                    if (i17 == 0) {
                                        i91 |= i21;
                                        int iZzi18 = zzdx.zzi(bArr3, i27, zzdwVar2);
                                        unsafe2.putInt(obj, j7, zzel.zzb(zzdwVar2.zza));
                                        iZzm = iZzi18;
                                        i86 = i8;
                                        zzdwVar8 = zzdwVar2;
                                        i88 = 0;
                                        i90 = i20;
                                        i92 = i26;
                                        i93 = i25;
                                        i87 = i31;
                                        unsafe6 = unsafe2;
                                        bArr4 = bArr3;
                                        i89 = i16;
                                    } else {
                                        i28 = i31;
                                        iZzm = i27;
                                        i9 = i28;
                                        bArr2 = bArr3;
                                        i14 = i91;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe = unsafe2;
                                        i90 = i20;
                                        i15 = i26;
                                        i93 = i25;
                                    }
                                    break;
                                case 16:
                                    i16 = i12;
                                    i25 = i24;
                                    i26 = i95;
                                    i27 = i19;
                                    if (i17 == 0) {
                                        i91 |= i21;
                                        bArr3 = bArr;
                                        int iZzl3 = zzdx.zzl(bArr3, i27, zzdwVar8);
                                        i13 = 0;
                                        zzdwVar2 = zzdwVar8;
                                        i20 = i20;
                                        unsafe2 = unsafe6;
                                        unsafe6.putLong(obj, j7, zzel.zzc(zzdwVar8.zzb));
                                        i86 = i8;
                                        i87 = i9;
                                        iZzm = iZzl3;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe6 = unsafe2;
                                        i88 = i13;
                                        i90 = i20;
                                        i92 = i26;
                                        i93 = i25;
                                        bArr4 = bArr3;
                                        i89 = i16;
                                    } else {
                                        bArr3 = bArr;
                                        zzdwVar2 = zzdwVar8;
                                        i20 = i20;
                                        i13 = 0;
                                        unsafe2 = unsafe6;
                                        i28 = i9;
                                        iZzm = i27;
                                        i9 = i28;
                                        bArr2 = bArr3;
                                        i14 = i91;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe = unsafe2;
                                        i90 = i20;
                                        i15 = i26;
                                        i93 = i25;
                                    }
                                    break;
                                default:
                                    if (i17 == 3) {
                                        int i98 = i91 | i21;
                                        Object objZzx2 = zzgoVar3.zzx(obj, i12);
                                        int i99 = i12;
                                        iZzm = zzdx.zzm(objZzx2, zzgoVar3.zzv(i12), bArr, i19, i8, (i95 << 3) | 4, zzdwVar);
                                        zzgoVar3.zzF(obj, i99, objZzx2);
                                        i93 = i24;
                                        i87 = i9;
                                        i91 = i98;
                                        i89 = i99;
                                        i90 = i20;
                                        i92 = i95;
                                        i88 = 0;
                                        bArr4 = bArr;
                                        i86 = i8;
                                    } else {
                                        i16 = i12;
                                        i25 = i24;
                                        i26 = i95;
                                        i27 = i19;
                                        bArr3 = bArr;
                                        i28 = i9;
                                        zzdwVar2 = zzdwVar8;
                                        unsafe2 = unsafe6;
                                        i13 = 0;
                                        iZzm = i27;
                                        i9 = i28;
                                        bArr2 = bArr3;
                                        i14 = i91;
                                        zzdwVar8 = zzdwVar2;
                                        unsafe = unsafe2;
                                        i90 = i20;
                                        i15 = i26;
                                        i93 = i25;
                                    }
                                    break;
                            }
                        } else {
                            i34 = i95;
                            i13 = 0;
                            unsafe3 = unsafe6;
                            i35 = i12;
                            if (iZzr == 27) {
                                i14 = i91;
                                i36 = i93;
                                i37 = i35;
                                bArr2 = bArr;
                                if (iZzr <= 49) {
                                    j8 = i18;
                                    zzfnVarZzd2 = (zzfn) unsafe3.getObject(obj, j7);
                                    if (!zzfnVarZzd2.zzc()) {
                                        int size3 = zzfnVarZzd2.size();
                                        zzfnVarZzd2 = zzfnVarZzd2.zzd(size3 + size3);
                                        unsafe3.putObject(obj, j7, zzfnVarZzd2);
                                    }
                                    zzfnVar = zzfnVarZzd2;
                                    switch (iZzr) {
                                        case 18:
                                        case 35:
                                            zzdwVar3 = zzdwVar;
                                            this = zzgoVar3;
                                            bArr2 = bArr2;
                                            i41 = i19;
                                            i42 = i20;
                                            i43 = i9;
                                            unsafe5 = unsafe3;
                                            i44 = i8;
                                            if (i17 == 2) {
                                                int i100 = zzdx.zza;
                                                zzerVar2 = (zzer) zzfnVar;
                                                iZzi3 = zzdx.zzi(bArr2, i41, zzdwVar3);
                                                i45 = zzdwVar3.zza;
                                                i46 = iZzi3 + i45;
                                                if (i46 <= bArr2.length) {
                                                    throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzerVar2.zzg(zzerVar2.size() + (i45 / 8));
                                                while (iZzi3 < i46) {
                                                    zzerVar2.zzf(Double.longBitsToDouble(zzdx.zzo(bArr2, iZzi3)));
                                                    iZzi3 += 8;
                                                }
                                                if (iZzi3 != i46) {
                                                    throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i17 == 1) {
                                                iZzl = i41 + 8;
                                                int i101 = zzdx.zza;
                                                zzerVar = (zzer) zzfnVar;
                                                zzerVar.zzf(Double.longBitsToDouble(zzdx.zzo(bArr2, i41)));
                                                while (iZzl < i44) {
                                                    iZzi2 = zzdx.zzi(bArr2, iZzl, zzdwVar3);
                                                    if (i42 == zzdwVar3.zza) {
                                                        zzerVar.zzf(Double.longBitsToDouble(zzdx.zzo(bArr2, iZzi2)));
                                                        iZzl = iZzi2 + 8;
                                                    } else {
                                                        iZzi3 = iZzl;
                                                    }
                                                }
                                                iZzi3 = iZzl;
                                            } else {
                                                iZzi3 = i41;
                                            }
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                            break;
                                        case 19:
                                        case 36:
                                            zzdwVar3 = zzdwVar;
                                            this = zzgoVar3;
                                            bArr2 = bArr2;
                                            i41 = i19;
                                            i42 = i20;
                                            i43 = i9;
                                            unsafe5 = unsafe3;
                                            i44 = i8;
                                            if (i17 == 2) {
                                                int i102 = zzdx.zza;
                                                zzfbVar2 = (zzfb) zzfnVar;
                                                iZzi3 = zzdx.zzi(bArr2, i41, zzdwVar3);
                                                i47 = zzdwVar3.zza;
                                                i48 = iZzi3 + i47;
                                                if (i48 <= bArr2.length) {
                                                    throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzfbVar2.zzg(zzfbVar2.size() + (i47 / 4));
                                                while (iZzi3 < i48) {
                                                    zzfbVar2.zzf(Float.intBitsToFloat(zzdx.zzb(bArr2, iZzi3)));
                                                    iZzi3 += 4;
                                                }
                                                if (iZzi3 != i48) {
                                                    throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i17 == 5) {
                                                iZzl = i41 + 4;
                                                int i103 = zzdx.zza;
                                                zzfbVar = (zzfb) zzfnVar;
                                                zzfbVar.zzf(Float.intBitsToFloat(zzdx.zzb(bArr2, i41)));
                                                while (iZzl < i44) {
                                                    iZzi4 = zzdx.zzi(bArr2, iZzl, zzdwVar3);
                                                    if (i42 == zzdwVar3.zza) {
                                                        zzfbVar.zzf(Float.intBitsToFloat(zzdx.zzb(bArr2, iZzi4)));
                                                        iZzl = iZzi4 + 4;
                                                    } else {
                                                        iZzi3 = iZzl;
                                                    }
                                                }
                                                iZzi3 = iZzl;
                                            } else {
                                                iZzi3 = i41;
                                            }
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            zzdwVar3 = zzdwVar;
                                            this = zzgoVar3;
                                            bArr2 = bArr2;
                                            i41 = i19;
                                            i42 = i20;
                                            i43 = i9;
                                            unsafe5 = unsafe3;
                                            i44 = i8;
                                            if (i17 == 2) {
                                                int i104 = zzdx.zza;
                                                zzgaVar2 = (zzga) zzfnVar;
                                                iZzi3 = zzdx.zzi(bArr2, i41, zzdwVar3);
                                                i49 = zzdwVar3.zza + iZzi3;
                                                while (iZzi3 < i49) {
                                                    iZzi3 = zzdx.zzl(bArr2, iZzi3, zzdwVar3);
                                                    zzgaVar2.zzf(zzdwVar3.zzb);
                                                }
                                                if (iZzi3 != i49) {
                                                    throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i17 == 0) {
                                                int i105 = zzdx.zza;
                                                zzgaVar = (zzga) zzfnVar;
                                                iZzl = zzdx.zzl(bArr2, i41, zzdwVar3);
                                                zzgaVar.zzf(zzdwVar3.zzb);
                                                while (iZzl < i44) {
                                                    iZzi5 = zzdx.zzi(bArr2, iZzl, zzdwVar3);
                                                    if (i42 == zzdwVar3.zza) {
                                                        iZzl = zzdx.zzl(bArr2, iZzi5, zzdwVar3);
                                                        zzgaVar.zzf(zzdwVar3.zzb);
                                                    } else {
                                                        iZzi3 = iZzl;
                                                    }
                                                }
                                                iZzi3 = iZzl;
                                            } else {
                                                iZzi3 = i41;
                                            }
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            zzdwVar4 = zzdwVar;
                                            bArr2 = bArr2;
                                            i50 = i19;
                                            i42 = i20;
                                            i43 = i9;
                                            unsafe5 = unsafe3;
                                            i44 = i8;
                                            if (i17 == 2) {
                                                if (i17 == 0) {
                                                    zzdwVar3 = zzdwVar4;
                                                    i41 = i50;
                                                    this = this;
                                                    iZzl = zzdx.zzk(i42, bArr, i50, i8, zzfnVar, zzdwVar);
                                                    iZzi3 = iZzl;
                                                    zzdwVar8 = zzdwVar3;
                                                    if (iZzi3 != i41) {
                                                        i87 = i43;
                                                        i86 = i44;
                                                        i93 = i36;
                                                        unsafe6 = unsafe5;
                                                        i92 = i34;
                                                        bArr4 = bArr2;
                                                        iZzm = iZzi3;
                                                        zzgoVar3 = this;
                                                        i88 = 0;
                                                        i90 = i42;
                                                        i89 = i37;
                                                        i91 = i14;
                                                    } else {
                                                        i90 = i42;
                                                        i9 = i43;
                                                        i93 = i36;
                                                        unsafe = unsafe5;
                                                        iZzm = iZzi3;
                                                        i16 = i37;
                                                        i15 = i34;
                                                    }
                                                }
                                                zzdwVar3 = zzdwVar4;
                                                i41 = i50;
                                                iZzi3 = i41;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                                break;
                                            } else {
                                                iZzf = zzdx.zzf(bArr2, i50, zzfnVar, zzdwVar4);
                                                iZzi3 = iZzf;
                                                zzdwVar3 = zzdwVar4;
                                                i41 = i50;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            zzdwVar4 = zzdwVar;
                                            bArr2 = bArr2;
                                            i50 = i19;
                                            i42 = i20;
                                            i43 = i9;
                                            unsafe5 = unsafe3;
                                            i44 = i8;
                                            if (i17 == 2) {
                                                if (i17 == 1) {
                                                    iZze = i50 + 8;
                                                    int i106 = zzdx.zza;
                                                    zzgaVar3 = (zzga) zzfnVar;
                                                    zzgaVar3.zzf(zzdx.zzo(bArr2, i50));
                                                    while (iZze < i44) {
                                                        iZzi6 = zzdx.zzi(bArr2, iZze, zzdwVar4);
                                                        if (i42 == zzdwVar4.zza) {
                                                            this = this;
                                                            i41 = i50;
                                                            iZzi3 = iZze;
                                                            zzdwVar3 = zzdwVar4;
                                                            zzdwVar8 = zzdwVar3;
                                                            if (iZzi3 != i41) {
                                                                i87 = i43;
                                                                i86 = i44;
                                                                i93 = i36;
                                                                unsafe6 = unsafe5;
                                                                i92 = i34;
                                                                bArr4 = bArr2;
                                                                iZzm = iZzi3;
                                                                zzgoVar3 = this;
                                                                i88 = 0;
                                                                i90 = i42;
                                                                i89 = i37;
                                                                i91 = i14;
                                                            } else {
                                                                i90 = i42;
                                                                i9 = i43;
                                                                i93 = i36;
                                                                unsafe = unsafe5;
                                                                iZzm = iZzi3;
                                                                i16 = i37;
                                                                i15 = i34;
                                                            }
                                                        } else {
                                                            zzgaVar3.zzf(zzdx.zzo(bArr2, iZzi6));
                                                            iZze = iZzi6 + 8;
                                                        }
                                                        break;
                                                    }
                                                    this = this;
                                                    i41 = i50;
                                                    iZzi3 = iZze;
                                                    zzdwVar3 = zzdwVar4;
                                                    zzdwVar8 = zzdwVar3;
                                                    if (iZzi3 != i41) {
                                                        i87 = i43;
                                                        i86 = i44;
                                                        i93 = i36;
                                                        unsafe6 = unsafe5;
                                                        i92 = i34;
                                                        bArr4 = bArr2;
                                                        iZzm = iZzi3;
                                                        zzgoVar3 = this;
                                                        i88 = 0;
                                                        i90 = i42;
                                                        i89 = i37;
                                                        i91 = i14;
                                                    } else {
                                                        i90 = i42;
                                                        i9 = i43;
                                                        i93 = i36;
                                                        unsafe = unsafe5;
                                                        iZzm = iZzi3;
                                                        i16 = i37;
                                                        i15 = i34;
                                                    }
                                                }
                                                zzdwVar3 = zzdwVar4;
                                                i41 = i50;
                                                iZzi3 = i41;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                                break;
                                            } else {
                                                int i107 = zzdx.zza;
                                                zzgaVar4 = (zzga) zzfnVar;
                                                iZzi3 = zzdx.zzi(bArr2, i50, zzdwVar4);
                                                i51 = zzdwVar4.zza;
                                                i52 = iZzi3 + i51;
                                                if (i52 <= bArr2.length) {
                                                    throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzgaVar4.zzg(zzgaVar4.size() + (i51 / 8));
                                                while (iZzi3 < i52) {
                                                    zzgaVar4.zzf(zzdx.zzo(bArr2, iZzi3));
                                                    iZzi3 += 8;
                                                }
                                                if (iZzi3 != i52) {
                                                    throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzdwVar3 = zzdwVar4;
                                                i41 = i50;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            zzdwVar4 = zzdwVar;
                                            bArr2 = bArr2;
                                            i50 = i19;
                                            i42 = i20;
                                            i43 = i9;
                                            unsafe5 = unsafe3;
                                            i44 = i8;
                                            if (i17 == 2) {
                                                if (i17 == 5) {
                                                    iZze = i50 + 4;
                                                    int i108 = zzdx.zza;
                                                    zzfjVar = (zzfj) zzfnVar;
                                                    zzfjVar.zzg(zzdx.zzb(bArr2, i50));
                                                    while (iZze < i44) {
                                                        iZzi7 = zzdx.zzi(bArr2, iZze, zzdwVar4);
                                                        if (i42 == zzdwVar4.zza) {
                                                            this = this;
                                                            i41 = i50;
                                                            iZzi3 = iZze;
                                                            zzdwVar3 = zzdwVar4;
                                                            zzdwVar8 = zzdwVar3;
                                                            if (iZzi3 != i41) {
                                                                i87 = i43;
                                                                i86 = i44;
                                                                i93 = i36;
                                                                unsafe6 = unsafe5;
                                                                i92 = i34;
                                                                bArr4 = bArr2;
                                                                iZzm = iZzi3;
                                                                zzgoVar3 = this;
                                                                i88 = 0;
                                                                i90 = i42;
                                                                i89 = i37;
                                                                i91 = i14;
                                                            } else {
                                                                i90 = i42;
                                                                i9 = i43;
                                                                i93 = i36;
                                                                unsafe = unsafe5;
                                                                iZzm = iZzi3;
                                                                i16 = i37;
                                                                i15 = i34;
                                                            }
                                                        } else {
                                                            zzfjVar.zzg(zzdx.zzb(bArr2, iZzi7));
                                                            iZze = iZzi7 + 4;
                                                        }
                                                        break;
                                                    }
                                                    this = this;
                                                    i41 = i50;
                                                    iZzi3 = iZze;
                                                    zzdwVar3 = zzdwVar4;
                                                    zzdwVar8 = zzdwVar3;
                                                    if (iZzi3 != i41) {
                                                        i87 = i43;
                                                        i86 = i44;
                                                        i93 = i36;
                                                        unsafe6 = unsafe5;
                                                        i92 = i34;
                                                        bArr4 = bArr2;
                                                        iZzm = iZzi3;
                                                        zzgoVar3 = this;
                                                        i88 = 0;
                                                        i90 = i42;
                                                        i89 = i37;
                                                        i91 = i14;
                                                    } else {
                                                        i90 = i42;
                                                        i9 = i43;
                                                        i93 = i36;
                                                        unsafe = unsafe5;
                                                        iZzm = iZzi3;
                                                        i16 = i37;
                                                        i15 = i34;
                                                    }
                                                }
                                                zzdwVar3 = zzdwVar4;
                                                i41 = i50;
                                                iZzi3 = i41;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                                break;
                                            } else {
                                                int i109 = zzdx.zza;
                                                zzfjVar2 = (zzfj) zzfnVar;
                                                iZzi3 = zzdx.zzi(bArr2, i50, zzdwVar4);
                                                i53 = zzdwVar4.zza;
                                                i54 = iZzi3 + i53;
                                                if (i54 <= bArr2.length) {
                                                    throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzfjVar2.zzh(zzfjVar2.size() + (i53 / 4));
                                                while (iZzi3 < i54) {
                                                    zzfjVar2.zzg(zzdx.zzb(bArr2, iZzi3));
                                                    iZzi3 += 4;
                                                }
                                                if (iZzi3 != i54) {
                                                    throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzdwVar3 = zzdwVar4;
                                                i41 = i50;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            zzdwVar4 = zzdwVar;
                                            bArr2 = bArr2;
                                            i50 = i19;
                                            i42 = i20;
                                            i43 = i9;
                                            unsafe5 = unsafe3;
                                            i44 = i8;
                                            if (i17 == 2) {
                                                if (i17 == 0) {
                                                    int i110 = zzdx.zza;
                                                    zzdyVar = (zzdy) zzfnVar;
                                                    iZzf = zzdx.zzl(bArr2, i50, zzdwVar4);
                                                    if (zzdwVar4.zzb != 0) {
                                                        z7 = true;
                                                    } else {
                                                        z7 = false;
                                                    }
                                                    zzdyVar.zze(z7);
                                                    while (iZzf < i44) {
                                                        iZzi8 = zzdx.zzi(bArr2, iZzf, zzdwVar4);
                                                        if (i42 == zzdwVar4.zza) {
                                                            iZzi3 = iZzf;
                                                            zzdwVar3 = zzdwVar4;
                                                            i41 = i50;
                                                            zzdwVar8 = zzdwVar3;
                                                            if (iZzi3 != i41) {
                                                                i87 = i43;
                                                                i86 = i44;
                                                                i93 = i36;
                                                                unsafe6 = unsafe5;
                                                                i92 = i34;
                                                                bArr4 = bArr2;
                                                                iZzm = iZzi3;
                                                                zzgoVar3 = this;
                                                                i88 = 0;
                                                                i90 = i42;
                                                                i89 = i37;
                                                                i91 = i14;
                                                            } else {
                                                                i90 = i42;
                                                                i9 = i43;
                                                                i93 = i36;
                                                                unsafe = unsafe5;
                                                                iZzm = iZzi3;
                                                                i16 = i37;
                                                                i15 = i34;
                                                            }
                                                        } else {
                                                            iZzf = zzdx.zzl(bArr2, iZzi8, zzdwVar4);
                                                            if (zzdwVar4.zzb != 0) {
                                                                z8 = true;
                                                            } else {
                                                                z8 = false;
                                                            }
                                                            zzdyVar.zze(z8);
                                                        }
                                                        break;
                                                    }
                                                    iZzi3 = iZzf;
                                                    zzdwVar3 = zzdwVar4;
                                                    i41 = i50;
                                                    zzdwVar8 = zzdwVar3;
                                                    if (iZzi3 != i41) {
                                                        i87 = i43;
                                                        i86 = i44;
                                                        i93 = i36;
                                                        unsafe6 = unsafe5;
                                                        i92 = i34;
                                                        bArr4 = bArr2;
                                                        iZzm = iZzi3;
                                                        zzgoVar3 = this;
                                                        i88 = 0;
                                                        i90 = i42;
                                                        i89 = i37;
                                                        i91 = i14;
                                                    } else {
                                                        i90 = i42;
                                                        i9 = i43;
                                                        i93 = i36;
                                                        unsafe = unsafe5;
                                                        iZzm = iZzi3;
                                                        i16 = i37;
                                                        i15 = i34;
                                                    }
                                                }
                                                zzdwVar3 = zzdwVar4;
                                                i41 = i50;
                                                iZzi3 = i41;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                                break;
                                            } else {
                                                int i111 = zzdx.zza;
                                                zzdyVar2 = (zzdy) zzfnVar;
                                                iZzi3 = zzdx.zzi(bArr2, i50, zzdwVar4);
                                                i55 = zzdwVar4.zza + iZzi3;
                                                while (iZzi3 < i55) {
                                                    iZzi3 = zzdx.zzl(bArr2, iZzi3, zzdwVar4);
                                                    if (zzdwVar4.zzb != 0) {
                                                        z9 = true;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                    zzdyVar2.zze(z9);
                                                }
                                                if (iZzi3 != i55) {
                                                    throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzdwVar3 = zzdwVar4;
                                                i41 = i50;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            }
                                            break;
                                        case 26:
                                            zzdwVar4 = zzdwVar;
                                            bArr2 = bArr2;
                                            i50 = i19;
                                            i56 = i20;
                                            i43 = i9;
                                            unsafe5 = unsafe3;
                                            i44 = i8;
                                            if (i17 == 2) {
                                                i42 = i56;
                                                zzdwVar3 = zzdwVar4;
                                                i41 = i50;
                                                iZzi3 = i41;
                                            } else if ((j8 & 536870912) == 0) {
                                                iZzi3 = zzdx.zzi(bArr2, i50, zzdwVar4);
                                                i61 = zzdwVar4.zza;
                                                if (i61 >= 0) {
                                                    throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i61 == 0) {
                                                    zzfnVar.add("");
                                                } else {
                                                    zzfnVar.add(new String(bArr2, iZzi3, i61, zzfo.zza));
                                                    iZzi3 += i61;
                                                }
                                                while (iZzi3 < i44) {
                                                    iZzi10 = zzdx.zzi(bArr2, iZzi3, zzdwVar4);
                                                    if (i56 == zzdwVar4.zza) {
                                                        iZzi3 = zzdx.zzi(bArr2, iZzi10, zzdwVar4);
                                                        i62 = zzdwVar4.zza;
                                                        if (i62 >= 0) {
                                                            throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i62 == 0) {
                                                            zzfnVar.add("");
                                                        } else {
                                                            zzfnVar.add(new String(bArr2, iZzi3, i62, zzfo.zza));
                                                            iZzi3 += i62;
                                                        }
                                                    } else {
                                                        i42 = i56;
                                                        zzdwVar3 = zzdwVar4;
                                                        i41 = i50;
                                                    }
                                                }
                                                i42 = i56;
                                                zzdwVar3 = zzdwVar4;
                                                i41 = i50;
                                            } else {
                                                iZzi3 = zzdx.zzi(bArr2, i50, zzdwVar4);
                                                i57 = zzdwVar4.zza;
                                                if (i57 >= 0) {
                                                    throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i57 == 0) {
                                                    zzfnVar.add("");
                                                } else {
                                                    i58 = iZzi3 + i57;
                                                    if (zzhr.zzd(bArr2, iZzi3, i58)) {
                                                        throw new zzfq("Protocol message had invalid UTF-8.");
                                                    }
                                                    zzfnVar.add(new String(bArr2, iZzi3, i57, zzfo.zza));
                                                    iZzi3 = i58;
                                                }
                                                while (iZzi3 < i44) {
                                                    iZzi9 = zzdx.zzi(bArr2, iZzi3, zzdwVar4);
                                                    if (i56 == zzdwVar4.zza) {
                                                        iZzi3 = zzdx.zzi(bArr2, iZzi9, zzdwVar4);
                                                        i59 = zzdwVar4.zza;
                                                        if (i59 >= 0) {
                                                            throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i59 == 0) {
                                                            zzfnVar.add("");
                                                        } else {
                                                            i60 = iZzi3 + i59;
                                                            if (zzhr.zzd(bArr2, iZzi3, i60)) {
                                                                throw new zzfq("Protocol message had invalid UTF-8.");
                                                            }
                                                            zzfnVar.add(new String(bArr2, iZzi3, i59, zzfo.zza));
                                                            iZzi3 = i60;
                                                            i56 = i56;
                                                        }
                                                    } else {
                                                        this = this;
                                                        zzdwVar3 = zzdwVar4;
                                                        i41 = i50;
                                                        i42 = i56;
                                                    }
                                                }
                                                this = this;
                                                zzdwVar3 = zzdwVar4;
                                                i41 = i50;
                                                i42 = i56;
                                            }
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                            break;
                                        case 27:
                                            i41 = i19;
                                            unsafe5 = unsafe3;
                                            i44 = i8;
                                            if (i17 == 2) {
                                                zzdwVar4 = zzdwVar;
                                                i34 = i34;
                                                bArr2 = bArr2;
                                                iZze = zzdx.zze(zzv(i37), i20, bArr, i41, i8, zzfnVar, zzdwVar);
                                                i42 = i20;
                                                i37 = i37;
                                                i41 = i41;
                                                this = this;
                                                i43 = i9;
                                                iZzi3 = iZze;
                                                zzdwVar3 = zzdwVar4;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            } else {
                                                i34 = i34;
                                                bArr2 = bArr2;
                                                i43 = i9;
                                                zzdwVar3 = zzdwVar;
                                                i42 = i20;
                                                this = this;
                                                iZzi3 = i41;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            }
                                            break;
                                        case 28:
                                            zzdwVar5 = zzdwVar;
                                            i41 = i19;
                                            i63 = i20;
                                            unsafe5 = unsafe3;
                                            i44 = i8;
                                            if (i17 == 2) {
                                                iZzi3 = zzdx.zzi(bArr2, i41, zzdwVar5);
                                                i64 = zzdwVar5.zza;
                                                if (i64 >= 0) {
                                                    throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i64 <= bArr2.length - iZzi3) {
                                                    throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i64 == 0) {
                                                    zzfnVar.add(zzei.zzb);
                                                } else {
                                                    zzfnVar.add(zzei.zzj(bArr2, iZzi3, i64));
                                                    iZzi3 += i64;
                                                }
                                                while (iZzi3 < i44) {
                                                    iZzi11 = zzdx.zzi(bArr2, iZzi3, zzdwVar5);
                                                    if (i63 == zzdwVar5.zza) {
                                                        i34 = i34;
                                                        zzdwVar3 = zzdwVar5;
                                                        i42 = i63;
                                                        this = this;
                                                        i43 = i9;
                                                        zzdwVar8 = zzdwVar3;
                                                        if (iZzi3 != i41) {
                                                            i87 = i43;
                                                            i86 = i44;
                                                            i93 = i36;
                                                            unsafe6 = unsafe5;
                                                            i92 = i34;
                                                            bArr4 = bArr2;
                                                            iZzm = iZzi3;
                                                            zzgoVar3 = this;
                                                            i88 = 0;
                                                            i90 = i42;
                                                            i89 = i37;
                                                            i91 = i14;
                                                        } else {
                                                            i90 = i42;
                                                            i9 = i43;
                                                            i93 = i36;
                                                            unsafe = unsafe5;
                                                            iZzm = iZzi3;
                                                            i16 = i37;
                                                            i15 = i34;
                                                        }
                                                        break;
                                                    } else {
                                                        iZzi3 = zzdx.zzi(bArr2, iZzi11, zzdwVar5);
                                                        i65 = zzdwVar5.zza;
                                                        if (i65 >= 0) {
                                                            throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i65 <= bArr2.length - iZzi3) {
                                                            throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i65 == 0) {
                                                            zzfnVar.add(zzei.zzb);
                                                        } else {
                                                            zzfnVar.add(zzei.zzj(bArr2, iZzi3, i65));
                                                            iZzi3 += i65;
                                                        }
                                                    }
                                                }
                                                i34 = i34;
                                                zzdwVar3 = zzdwVar5;
                                                i42 = i63;
                                                this = this;
                                                i43 = i9;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            } else {
                                                i34 = i34;
                                                zzdwVar3 = zzdwVar5;
                                                i42 = i63;
                                                this = this;
                                                i43 = i9;
                                                iZzi3 = i41;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            zzdwVar5 = zzdwVar;
                                            i41 = i19;
                                            i63 = i20;
                                            unsafe5 = unsafe3;
                                            i44 = i8;
                                            if (i17 == 2) {
                                                if (i17 == 0) {
                                                    iZzk = zzdx.zzk(i63, bArr, i41, i8, zzfnVar, zzdwVar);
                                                }
                                                zzdwVar3 = zzdwVar5;
                                                i42 = i63;
                                                this = this;
                                                i43 = i9;
                                                iZzi3 = i41;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            } else {
                                                iZzk = zzdx.zzf(bArr2, i41, zzfnVar, zzdwVar5);
                                            }
                                            zzflVarZzu = zzgoVar3.zzu(i37);
                                            zzhhVar = zzgoVar3.zzl;
                                            int i112 = zzgx.zza;
                                            if (zzflVarZzu != null) {
                                                i66 = iZzk;
                                                i67 = i34;
                                            } else if (zzfnVar instanceof RandomAccess) {
                                                size2 = zzfnVar.size();
                                                objZzn2 = null;
                                                i68 = 0;
                                                i69 = 0;
                                                while (i68 < size2) {
                                                    int i113 = iZzk;
                                                    num = (Integer) zzfnVar.get(i68);
                                                    iIntValue2 = num.intValue();
                                                    if (zzflVarZzu.zza(iIntValue2)) {
                                                        if (i68 != i69) {
                                                            zzfnVar.set(i69, num);
                                                        }
                                                        i69++;
                                                        i70 = i34;
                                                    } else {
                                                        i70 = i34;
                                                        objZzn2 = zzgx.zzn(obj, i70, iIntValue2, objZzn2, zzhhVar);
                                                    }
                                                    i68++;
                                                    i34 = i70;
                                                    iZzk = i113;
                                                }
                                                i66 = iZzk;
                                                i67 = i34;
                                                if (i69 != size2) {
                                                    zzfnVar.subList(i69, size2).clear();
                                                }
                                            } else {
                                                i66 = iZzk;
                                                i67 = i34;
                                                it = zzfnVar.iterator();
                                                objZzn = null;
                                                while (it.hasNext()) {
                                                    iIntValue = ((Integer) it.next()).intValue();
                                                    if (!zzflVarZzu.zza(iIntValue)) {
                                                        objZzn = zzgx.zzn(obj, i67, iIntValue, objZzn, zzhhVar);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            iZzi3 = i66;
                                            i34 = i67;
                                            zzdwVar3 = zzdwVar5;
                                            i42 = i63;
                                            this = this;
                                            i43 = i9;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            zzdwVar6 = zzdwVar;
                                            i41 = i19;
                                            i71 = i20;
                                            unsafe5 = unsafe3;
                                            i44 = i8;
                                            if (i17 == 2) {
                                                if (i17 == 0) {
                                                    int i114 = zzdx.zza;
                                                    zzfjVar3 = (zzfj) zzfnVar;
                                                    iZzi12 = zzdx.zzi(bArr2, i41, zzdwVar6);
                                                    zzfjVar3.zzg(zzel.zzb(zzdwVar6.zza));
                                                    while (iZzi12 < i44) {
                                                        iZzi13 = zzdx.zzi(bArr2, iZzi12, zzdwVar6);
                                                        if (i71 == zzdwVar6.zza) {
                                                            iZzi12 = zzdx.zzi(bArr2, iZzi13, zzdwVar6);
                                                            zzfjVar3.zzg(zzel.zzb(zzdwVar6.zza));
                                                        } else {
                                                            iZzi3 = iZzi12;
                                                        }
                                                    }
                                                    iZzi3 = iZzi12;
                                                }
                                                zzdwVar3 = zzdwVar6;
                                                i42 = i71;
                                                this = zzgoVar3;
                                                i43 = i9;
                                                iZzi3 = i41;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            } else {
                                                int i115 = zzdx.zza;
                                                zzfjVar4 = (zzfj) zzfnVar;
                                                iZzi3 = zzdx.zzi(bArr2, i41, zzdwVar6);
                                                i72 = zzdwVar6.zza + iZzi3;
                                                while (iZzi3 < i72) {
                                                    iZzi3 = zzdx.zzi(bArr2, iZzi3, zzdwVar6);
                                                    zzfjVar4.zzg(zzel.zzb(zzdwVar6.zza));
                                                }
                                                if (iZzi3 != i72) {
                                                    throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            zzdwVar3 = zzdwVar6;
                                            i42 = i71;
                                            this = zzgoVar3;
                                            i43 = i9;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            zzdwVar6 = zzdwVar;
                                            i71 = i20;
                                            unsafe5 = unsafe3;
                                            i44 = i8;
                                            if (i17 == 2) {
                                                i41 = i19;
                                                if (i17 == 0) {
                                                    int i116 = zzdx.zza;
                                                    zzgaVar5 = (zzga) zzfnVar;
                                                    iZzi12 = zzdx.zzl(bArr2, i41, zzdwVar6);
                                                    zzgaVar5.zzf(zzel.zzc(zzdwVar6.zzb));
                                                    while (iZzi12 < i44) {
                                                        iZzi14 = zzdx.zzi(bArr2, iZzi12, zzdwVar6);
                                                        if (i71 == zzdwVar6.zza) {
                                                            iZzi12 = zzdx.zzl(bArr2, iZzi14, zzdwVar6);
                                                            zzgaVar5.zzf(zzel.zzc(zzdwVar6.zzb));
                                                        } else {
                                                            iZzi3 = iZzi12;
                                                        }
                                                    }
                                                    iZzi3 = iZzi12;
                                                }
                                                zzdwVar3 = zzdwVar6;
                                                i42 = i71;
                                                this = zzgoVar3;
                                                i43 = i9;
                                                iZzi3 = i41;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            } else {
                                                int i117 = zzdx.zza;
                                                zzgaVar6 = (zzga) zzfnVar;
                                                i41 = i19;
                                                iZzi3 = zzdx.zzi(bArr2, i41, zzdwVar6);
                                                i73 = zzdwVar6.zza + iZzi3;
                                                while (iZzi3 < i73) {
                                                    iZzi3 = zzdx.zzl(bArr2, iZzi3, zzdwVar6);
                                                    zzgaVar6.zzf(zzel.zzc(zzdwVar6.zzb));
                                                }
                                                if (iZzi3 != i73) {
                                                    throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            zzdwVar3 = zzdwVar6;
                                            i42 = i71;
                                            this = zzgoVar3;
                                            i43 = i9;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                            break;
                                        default:
                                            if (i17 == 3) {
                                                i74 = (i20 & (-8)) | 4;
                                                zzgvVarZzv = zzgoVar3.zzv(i37);
                                                iZzc = zzdx.zzc(zzgvVarZzv, bArr, i19, i8, i74, zzdwVar);
                                                zzfnVar.add(zzdwVar.zzc);
                                                i75 = i8;
                                                while (iZzc < i75) {
                                                    iZzi15 = zzdx.zzi(bArr2, iZzc, zzdwVar);
                                                    if (i20 == zzdwVar.zza) {
                                                        unsafe5 = unsafe3;
                                                        i44 = i75;
                                                        iZzi3 = iZzc;
                                                        zzdwVar3 = zzdwVar;
                                                        i42 = i20;
                                                        i41 = i19;
                                                        this = zzgoVar3;
                                                        i43 = i9;
                                                        zzdwVar8 = zzdwVar3;
                                                        if (iZzi3 != i41) {
                                                            i87 = i43;
                                                            i86 = i44;
                                                            i93 = i36;
                                                            unsafe6 = unsafe5;
                                                            i92 = i34;
                                                            bArr4 = bArr2;
                                                            iZzm = iZzi3;
                                                            zzgoVar3 = this;
                                                            i88 = 0;
                                                            i90 = i42;
                                                            i89 = i37;
                                                            i91 = i14;
                                                        } else {
                                                            i90 = i42;
                                                            i9 = i43;
                                                            i93 = i36;
                                                            unsafe = unsafe5;
                                                            iZzm = iZzi3;
                                                            i16 = i37;
                                                            i15 = i34;
                                                        }
                                                    } else {
                                                        iZzc = zzdx.zzc(zzgvVarZzv, bArr, iZzi15, i8, i74, zzdwVar);
                                                        zzfnVar.add(zzdwVar.zzc);
                                                        i75 = i75;
                                                        unsafe3 = unsafe3;
                                                    }
                                                    break;
                                                }
                                                unsafe5 = unsafe3;
                                                i44 = i75;
                                                iZzi3 = iZzc;
                                                zzdwVar3 = zzdwVar;
                                                i42 = i20;
                                                i41 = i19;
                                                this = zzgoVar3;
                                                i43 = i9;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            } else {
                                                unsafe5 = unsafe3;
                                                i44 = i8;
                                                zzdwVar3 = zzdwVar;
                                                i42 = i20;
                                                i41 = i19;
                                                this = zzgoVar3;
                                                i43 = i9;
                                                iZzi3 = i41;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    i38 = i20;
                                    zzgoVar2 = zzgoVar3;
                                    bArr2 = bArr2;
                                    i39 = i9;
                                    if (iZzr == 50) {
                                        j9 = iArr[i37 + 2] & 1048575;
                                        switch (iZzr) {
                                            case 51:
                                                i76 = i37;
                                                i77 = i19;
                                                i15 = i34;
                                                zzdwVar8 = zzdwVar;
                                                i9 = i39;
                                                i78 = i38;
                                                unsafe = unsafe3;
                                                if (i17 == 1) {
                                                    iZzl2 = i77 + 8;
                                                    unsafe.putObject(obj, j7, Double.valueOf(Double.longBitsToDouble(zzdx.zzo(bArr2, i77))));
                                                    unsafe.putInt(obj, j9, i15);
                                                    iZzm = iZzl2;
                                                } else {
                                                    iZzm = i77;
                                                }
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                                break;
                                            case 52:
                                                i76 = i37;
                                                i77 = i19;
                                                i15 = i34;
                                                zzdwVar8 = zzdwVar;
                                                i9 = i39;
                                                i78 = i38;
                                                unsafe = unsafe3;
                                                if (i17 == 5) {
                                                    iZzl2 = i77 + 4;
                                                    unsafe.putObject(obj, j7, Float.valueOf(Float.intBitsToFloat(zzdx.zzb(bArr2, i77))));
                                                    unsafe.putInt(obj, j9, i15);
                                                    iZzm = iZzl2;
                                                } else {
                                                    iZzm = i77;
                                                }
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                i76 = i37;
                                                i77 = i19;
                                                i15 = i34;
                                                zzdwVar8 = zzdwVar;
                                                i9 = i39;
                                                i78 = i38;
                                                unsafe = unsafe3;
                                                if (i17 == 0) {
                                                    iZzl2 = zzdx.zzl(bArr2, i77, zzdwVar8);
                                                    unsafe.putObject(obj, j7, Long.valueOf(zzdwVar8.zzb));
                                                    unsafe.putInt(obj, j9, i15);
                                                    iZzm = iZzl2;
                                                } else {
                                                    iZzm = i77;
                                                }
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                i76 = i37;
                                                i77 = i19;
                                                i15 = i34;
                                                zzdwVar8 = zzdwVar;
                                                i9 = i39;
                                                i78 = i38;
                                                unsafe = unsafe3;
                                                if (i17 == 0) {
                                                    iZzl2 = zzdx.zzi(bArr2, i77, zzdwVar8);
                                                    unsafe.putObject(obj, j7, Integer.valueOf(zzdwVar8.zza));
                                                    unsafe.putInt(obj, j9, i15);
                                                    iZzm = iZzl2;
                                                } else {
                                                    iZzm = i77;
                                                }
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                i76 = i37;
                                                i77 = i19;
                                                i15 = i34;
                                                zzdwVar8 = zzdwVar;
                                                i9 = i39;
                                                i78 = i38;
                                                unsafe = unsafe3;
                                                if (i17 == 1) {
                                                    iZzl2 = i77 + 8;
                                                    unsafe.putObject(obj, j7, Long.valueOf(zzdx.zzo(bArr2, i77)));
                                                    unsafe.putInt(obj, j9, i15);
                                                    iZzm = iZzl2;
                                                } else {
                                                    iZzm = i77;
                                                }
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                i76 = i37;
                                                i77 = i19;
                                                i15 = i34;
                                                zzdwVar8 = zzdwVar;
                                                i9 = i39;
                                                i78 = i38;
                                                unsafe = unsafe3;
                                                if (i17 == 5) {
                                                    iZzl2 = i77 + 4;
                                                    unsafe.putObject(obj, j7, Integer.valueOf(zzdx.zzb(bArr2, i77)));
                                                    unsafe.putInt(obj, j9, i15);
                                                    iZzm = iZzl2;
                                                } else {
                                                    iZzm = i77;
                                                }
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                                break;
                                            case 58:
                                                i76 = i37;
                                                i77 = i19;
                                                i15 = i34;
                                                zzdwVar8 = zzdwVar;
                                                i9 = i39;
                                                i78 = i38;
                                                unsafe = unsafe3;
                                                if (i17 == 0) {
                                                    iZzl2 = zzdx.zzl(bArr2, i77, zzdwVar8);
                                                    if (zzdwVar8.zzb != 0) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    unsafe.putObject(obj, j7, Boolean.valueOf(z10));
                                                    unsafe.putInt(obj, j9, i15);
                                                    iZzm = iZzl2;
                                                } else {
                                                    iZzm = i77;
                                                }
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                                break;
                                            case 59:
                                                i76 = i37;
                                                i77 = i19;
                                                i15 = i34;
                                                zzdwVar8 = zzdwVar;
                                                i9 = i39;
                                                i78 = i38;
                                                unsafe = unsafe3;
                                                if (i17 == 2) {
                                                    iZzi16 = zzdx.zzi(bArr2, i77, zzdwVar8);
                                                    i79 = zzdwVar8.zza;
                                                    if (i79 == 0) {
                                                        unsafe.putObject(obj, j7, "");
                                                    } else {
                                                        i80 = iZzi16 + i79;
                                                        if ((i18 & 536870912) == 0 && !zzhr.zzd(bArr2, iZzi16, i80)) {
                                                            throw new zzfq("Protocol message had invalid UTF-8.");
                                                        }
                                                        unsafe.putObject(obj, j7, new String(bArr2, iZzi16, i79, zzfo.zza));
                                                        iZzi16 = i80;
                                                    }
                                                    unsafe.putInt(obj, j9, i15);
                                                    iZzm = iZzi16;
                                                } else {
                                                    iZzm = i77;
                                                }
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                                break;
                                            case 60:
                                                i81 = i19;
                                                unsafe = unsafe3;
                                                if (i17 == 2) {
                                                    Object objZzy = zzgoVar2.zzy(obj, i34, i37);
                                                    zzgv zzgvVarZzv2 = zzgoVar2.zzv(i37);
                                                    i78 = i38;
                                                    i15 = i34;
                                                    int iZzn2 = zzdx.zzn(objZzy, zzgvVarZzv2, bArr, i81, i8, zzdwVar);
                                                    zzgoVar2.zzG(obj, i15, i37, objZzy);
                                                    iZzm = iZzn2;
                                                    i9 = i9;
                                                    zzdwVar8 = zzdwVar;
                                                    i76 = i37;
                                                    i77 = i81;
                                                    if (iZzm != i77) {
                                                        i86 = i8;
                                                        bArr4 = bArr2;
                                                        i87 = i9;
                                                        unsafe6 = unsafe;
                                                        i92 = i15;
                                                        i91 = i14;
                                                        i88 = 0;
                                                        i89 = i76;
                                                        i93 = i36;
                                                        i90 = i78;
                                                        zzgoVar3 = this;
                                                    } else {
                                                        i16 = i76;
                                                        i93 = i36;
                                                        i90 = i78;
                                                    }
                                                } else {
                                                    i78 = i38;
                                                    i15 = i34;
                                                    zzdwVar8 = zzdwVar;
                                                    i76 = i37;
                                                    i77 = i81;
                                                    iZzm = i77;
                                                    if (iZzm != i77) {
                                                        i86 = i8;
                                                        bArr4 = bArr2;
                                                        i87 = i9;
                                                        unsafe6 = unsafe;
                                                        i92 = i15;
                                                        i91 = i14;
                                                        i88 = 0;
                                                        i89 = i76;
                                                        i93 = i36;
                                                        i90 = i78;
                                                        zzgoVar3 = this;
                                                    } else {
                                                        i16 = i76;
                                                        i93 = i36;
                                                        i90 = i78;
                                                    }
                                                }
                                                break;
                                            case 61:
                                                zzdwVar7 = zzdwVar;
                                                i82 = i37;
                                                i81 = i19;
                                                i83 = i34;
                                                i84 = i38;
                                                unsafe = unsafe3;
                                                if (i17 == 2) {
                                                    iZza = zzdx.zza(bArr2, i81, zzdwVar7);
                                                    unsafe.putObject(obj, j7, zzdwVar7.zzc);
                                                    unsafe.putInt(obj, j9, i83);
                                                    iZzm = iZza;
                                                    zzdwVar8 = zzdwVar7;
                                                    i78 = i84;
                                                    i76 = i82;
                                                    i15 = i83;
                                                    i77 = i81;
                                                    if (iZzm != i77) {
                                                        i86 = i8;
                                                        bArr4 = bArr2;
                                                        i87 = i9;
                                                        unsafe6 = unsafe;
                                                        i92 = i15;
                                                        i91 = i14;
                                                        i88 = 0;
                                                        i89 = i76;
                                                        i93 = i36;
                                                        i90 = i78;
                                                        zzgoVar3 = this;
                                                    } else {
                                                        i16 = i76;
                                                        i93 = i36;
                                                        i90 = i78;
                                                    }
                                                }
                                                zzdwVar8 = zzdwVar7;
                                                i78 = i84;
                                                i76 = i82;
                                                i15 = i83;
                                                i77 = i81;
                                                iZzm = i77;
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                                break;
                                            case 63:
                                                zzdwVar7 = zzdwVar;
                                                i82 = i37;
                                                i81 = i19;
                                                i83 = i34;
                                                i84 = i38;
                                                unsafe = unsafe3;
                                                if (i17 == 0) {
                                                    iZza = zzdx.zzi(bArr2, i81, zzdwVar7);
                                                    i85 = zzdwVar7.zza;
                                                    zzflVarZzu2 = zzgoVar2.zzu(i82);
                                                    if (zzflVarZzu2 != null || zzflVarZzu2.zza(i85)) {
                                                        unsafe.putObject(obj, j7, Integer.valueOf(i85));
                                                        unsafe.putInt(obj, j9, i83);
                                                    } else {
                                                        zzd(obj).zzj(i84, Long.valueOf(i85));
                                                    }
                                                    iZzm = iZza;
                                                    zzdwVar8 = zzdwVar7;
                                                    i78 = i84;
                                                    i76 = i82;
                                                    i15 = i83;
                                                    i77 = i81;
                                                    if (iZzm != i77) {
                                                        i86 = i8;
                                                        bArr4 = bArr2;
                                                        i87 = i9;
                                                        unsafe6 = unsafe;
                                                        i92 = i15;
                                                        i91 = i14;
                                                        i88 = 0;
                                                        i89 = i76;
                                                        i93 = i36;
                                                        i90 = i78;
                                                        zzgoVar3 = this;
                                                    } else {
                                                        i16 = i76;
                                                        i93 = i36;
                                                        i90 = i78;
                                                    }
                                                }
                                                zzdwVar8 = zzdwVar7;
                                                i78 = i84;
                                                i76 = i82;
                                                i15 = i83;
                                                i77 = i81;
                                                iZzm = i77;
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                                break;
                                            case 66:
                                                zzdwVar7 = zzdwVar;
                                                i82 = i37;
                                                i81 = i19;
                                                i83 = i34;
                                                i84 = i38;
                                                unsafe = unsafe3;
                                                if (i17 == 0) {
                                                    iZza = zzdx.zzi(bArr2, i81, zzdwVar7);
                                                    unsafe.putObject(obj, j7, Integer.valueOf(zzel.zzb(zzdwVar7.zza)));
                                                    unsafe.putInt(obj, j9, i83);
                                                    iZzm = iZza;
                                                    zzdwVar8 = zzdwVar7;
                                                    i78 = i84;
                                                    i76 = i82;
                                                    i15 = i83;
                                                    i77 = i81;
                                                    if (iZzm != i77) {
                                                        i86 = i8;
                                                        bArr4 = bArr2;
                                                        i87 = i9;
                                                        unsafe6 = unsafe;
                                                        i92 = i15;
                                                        i91 = i14;
                                                        i88 = 0;
                                                        i89 = i76;
                                                        i93 = i36;
                                                        i90 = i78;
                                                        zzgoVar3 = this;
                                                    } else {
                                                        i16 = i76;
                                                        i93 = i36;
                                                        i90 = i78;
                                                    }
                                                }
                                                zzdwVar8 = zzdwVar7;
                                                i78 = i84;
                                                i76 = i82;
                                                i15 = i83;
                                                i77 = i81;
                                                iZzm = i77;
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                                break;
                                            case 67:
                                                zzdwVar7 = zzdwVar;
                                                i82 = i37;
                                                i83 = i34;
                                                i84 = i38;
                                                unsafe = unsafe3;
                                                if (i17 == 0) {
                                                    i81 = i19;
                                                    int iZzl4 = zzdx.zzl(bArr2, i81, zzdwVar7);
                                                    unsafe.putObject(obj, j7, Long.valueOf(zzel.zzc(zzdwVar7.zzb)));
                                                    unsafe.putInt(obj, j9, i83);
                                                    iZzm = iZzl4;
                                                    zzdwVar8 = zzdwVar7;
                                                    i78 = i84;
                                                    i76 = i82;
                                                    i15 = i83;
                                                    i77 = i81;
                                                    if (iZzm != i77) {
                                                        i86 = i8;
                                                        bArr4 = bArr2;
                                                        i87 = i9;
                                                        unsafe6 = unsafe;
                                                        i92 = i15;
                                                        i91 = i14;
                                                        i88 = 0;
                                                        i89 = i76;
                                                        i93 = i36;
                                                        i90 = i78;
                                                        zzgoVar3 = this;
                                                    } else {
                                                        i16 = i76;
                                                        i93 = i36;
                                                        i90 = i78;
                                                    }
                                                } else {
                                                    i9 = i9;
                                                    zzdwVar8 = zzdwVar7;
                                                    i78 = i84;
                                                    i76 = i82;
                                                    i77 = i19;
                                                    i15 = i83;
                                                    iZzm = i77;
                                                    if (iZzm != i77) {
                                                        i86 = i8;
                                                        bArr4 = bArr2;
                                                        i87 = i9;
                                                        unsafe6 = unsafe;
                                                        i92 = i15;
                                                        i91 = i14;
                                                        i88 = 0;
                                                        i89 = i76;
                                                        i93 = i36;
                                                        i90 = i78;
                                                        zzgoVar3 = this;
                                                    } else {
                                                        i16 = i76;
                                                        i93 = i36;
                                                        i90 = i78;
                                                    }
                                                }
                                                break;
                                            case 68:
                                                if (i17 == 3) {
                                                    break;
                                                } else {
                                                    Object objZzy2 = zzgoVar2.zzy(obj, i34, i37);
                                                    iZzm = zzdx.zzm(objZzy2, zzgoVar2.zzv(i37), bArr, i19, i8, (i38 & (-8)) | 4, zzdwVar);
                                                    zzgoVar2.zzG(obj, i34, i37, objZzy2);
                                                    zzdwVar8 = zzdwVar;
                                                    i15 = i34;
                                                    i76 = i37;
                                                    i77 = i19;
                                                    unsafe = unsafe3;
                                                    i78 = i38;
                                                    i9 = i39;
                                                }
                                                if (iZzm != i77) {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    break;
                                                } else {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                    break;
                                                }
                                            default:
                                                zzdwVar8 = zzdwVar;
                                                i76 = i37;
                                                i9 = i39;
                                                i77 = i19;
                                                i15 = i34;
                                                i78 = i38;
                                                unsafe = unsafe3;
                                                iZzm = i77;
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                                break;
                                        }
                                    } else {
                                        if (i17 == 2) {
                                            Object objZzw = zzgoVar2.zzw(i37);
                                            object = unsafe3.getObject(obj, j7);
                                            if (!((zzgf) object).zze()) {
                                                zzgf zzgfVarZzb = zzgf.zza().zzb();
                                                zzgg.zza(zzgfVarZzb, object);
                                                unsafe3.putObject(obj, j7, zzgfVarZzb);
                                            }
                                            throw null;
                                        }
                                        unsafe4 = unsafe3;
                                        zzdwVar8 = zzdwVar;
                                        i90 = i38;
                                        i9 = i39;
                                        i93 = i36;
                                        unsafe = unsafe4;
                                        i16 = i37;
                                        iZzm = i19;
                                        i15 = i34;
                                    }
                                }
                            } else if (i17 == 2) {
                                zzfnVarZzd = (zzfn) unsafe3.getObject(obj, j7);
                                if (!zzfnVarZzd.zzc()) {
                                    size = zzfnVarZzd.size();
                                    if (size == 0) {
                                        i40 = 10;
                                    } else {
                                        i40 = size + size;
                                    }
                                    zzfnVarZzd = zzfnVarZzd.zzd(i40);
                                    unsafe3.putObject(obj, j7, zzfnVarZzd);
                                }
                                iZzm = zzdx.zze(zzgoVar3.zzv(i35), i20, bArr, i19, i8, zzfnVarZzd, zzdwVar);
                                i86 = i8;
                                i89 = i35;
                                i87 = i9;
                                unsafe6 = unsafe3;
                                i91 = i91;
                                i93 = i93;
                                i90 = i20;
                                i92 = i34;
                                zzdwVar8 = zzdwVar;
                                bArr4 = bArr;
                                i88 = 0;
                            } else {
                                i14 = i91;
                                i36 = i93;
                                i37 = i35;
                                unsafe4 = unsafe3;
                                i38 = i20;
                                bArr2 = bArr;
                                i39 = i9;
                                zzdwVar8 = zzdwVar;
                                i90 = i38;
                                i9 = i39;
                                i93 = i36;
                                unsafe = unsafe4;
                                i16 = i37;
                                iZzm = i19;
                                i15 = i34;
                            }
                        }
                    } else {
                        i13 = i88;
                        unsafe = unsafe6;
                        i9 = i87;
                        i14 = i91;
                        i15 = i95;
                        bArr2 = bArr4;
                        i16 = i13;
                    }
                    if (i90 == i9 || i9 == 0) {
                        if (this.zzh) {
                            zzeuVar = zzdwVar8.zzd;
                            int i118 = zzeu.zzb;
                            int i119 = zzgs.zza;
                            if (zzeuVar != zzeu.zza) {
                                zzglVar = this.zzg;
                                int i120 = zzdx.zza;
                                if (zzeuVar.zzb(zzglVar, i15) == null) {
                                    throw null;
                                }
                                iZzh = zzdx.zzh(i90, bArr, iZzm, i8, zzd(obj), zzdwVar);
                            } else {
                                iZzh = zzdx.zzh(i90, bArr, iZzm, i8, zzd(obj), zzdwVar);
                            }
                        } else {
                            iZzh = zzdx.zzh(i90, bArr, iZzm, i8, zzd(obj), zzdwVar);
                        }
                        iZzm = iZzh;
                        i86 = i8;
                        zzdwVar8 = zzdwVar;
                        i87 = i9;
                        unsafe6 = unsafe;
                        i92 = i15;
                        i89 = i16;
                        i91 = i14;
                        i88 = i13;
                        bArr4 = bArr2;
                        zzgoVar3 = this;
                    } else {
                        zzgoVar = this;
                        i10 = i9;
                        i91 = i14;
                    }
                }
                i12 = iZzq;
                i11 = -1;
                if (i12 == i11) {
                    i17 = i90 & 7;
                    iArr = zzgoVar3.zzc;
                    i18 = iArr[i12 + 1];
                    iZzr = zzr(i18);
                    j7 = i18 & 1048575;
                    i19 = iZzm;
                    i20 = i90;
                    if (iZzr <= 17) {
                        int i910 = iArr[i12 + 2];
                        i21 = 1 << (i910 >>> 20);
                        i22 = 1048575;
                        i23 = i910 & 1048575;
                        if (i23 != i93) {
                            if (i93 != 1048575) {
                                unsafe6.putInt(obj, i93, i91);
                                i22 = 1048575;
                            }
                            if (i23 == i22) {
                                i91 = 0;
                            } else {
                                i91 = unsafe6.getInt(obj, i23);
                            }
                            i24 = i23;
                        } else {
                            i24 = i93;
                        }
                        switch (iZzr) {
                            case 0:
                                i28 = i9;
                                zzdwVar2 = zzdwVar8;
                                i16 = i12;
                                i25 = i24;
                                i26 = i95;
                                i27 = i19;
                                i13 = 0;
                                bArr3 = bArr;
                                unsafe2 = unsafe6;
                                if (i17 == 1) {
                                    iZzm = i27 + 8;
                                    i91 |= i21;
                                    zzho.zzo(obj, j7, Double.longBitsToDouble(zzdx.zzo(bArr3, i27)));
                                    i86 = i8;
                                    i87 = i28;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe6 = unsafe2;
                                    i88 = i13;
                                    i90 = i20;
                                    i92 = i26;
                                    i93 = i25;
                                    bArr4 = bArr3;
                                    i89 = i16;
                                } else {
                                    iZzm = i27;
                                    i9 = i28;
                                    bArr2 = bArr3;
                                    i14 = i91;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe = unsafe2;
                                    i90 = i20;
                                    i15 = i26;
                                    i93 = i25;
                                }
                                break;
                            case 1:
                                i28 = i9;
                                zzdwVar2 = zzdwVar8;
                                i16 = i12;
                                i25 = i24;
                                i26 = i95;
                                i27 = i19;
                                i13 = 0;
                                bArr3 = bArr;
                                unsafe2 = unsafe6;
                                if (i17 == 5) {
                                    iZzm = i27 + 4;
                                    i91 |= i21;
                                    zzho.zzp(obj, j7, Float.intBitsToFloat(zzdx.zzb(bArr3, i27)));
                                    i86 = i8;
                                    i87 = i28;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe6 = unsafe2;
                                    i88 = i13;
                                    i90 = i20;
                                    i92 = i26;
                                    i93 = i25;
                                    bArr4 = bArr3;
                                    i89 = i16;
                                } else {
                                    iZzm = i27;
                                    i9 = i28;
                                    bArr2 = bArr3;
                                    i14 = i91;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe = unsafe2;
                                    i90 = i20;
                                    i15 = i26;
                                    i93 = i25;
                                }
                                break;
                            case 2:
                            case 3:
                                i28 = i9;
                                zzdwVar2 = zzdwVar8;
                                i16 = i12;
                                i25 = i24;
                                i26 = i95;
                                i27 = i19;
                                i13 = 0;
                                bArr3 = bArr;
                                unsafe2 = unsafe6;
                                if (i17 == 0) {
                                    i91 |= i21;
                                    iZzm = zzdx.zzl(bArr3, i27, zzdwVar2);
                                    unsafe2.putLong(obj, j7, zzdwVar2.zzb);
                                    i86 = i8;
                                    i87 = i28;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe6 = unsafe2;
                                    i88 = i13;
                                    i90 = i20;
                                    i92 = i26;
                                    i93 = i25;
                                    bArr4 = bArr3;
                                    i89 = i16;
                                } else {
                                    iZzm = i27;
                                    i9 = i28;
                                    bArr2 = bArr3;
                                    i14 = i91;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe = unsafe2;
                                    i90 = i20;
                                    i15 = i26;
                                    i93 = i25;
                                }
                                break;
                            case 4:
                            case 11:
                                i28 = i9;
                                zzdwVar2 = zzdwVar8;
                                i16 = i12;
                                i25 = i24;
                                i26 = i95;
                                i27 = i19;
                                i13 = 0;
                                bArr3 = bArr;
                                unsafe2 = unsafe6;
                                if (i17 == 0) {
                                    i91 |= i21;
                                    iZzm = zzdx.zzi(bArr3, i27, zzdwVar2);
                                    unsafe2.putInt(obj, j7, zzdwVar2.zza);
                                    i86 = i8;
                                    i87 = i28;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe6 = unsafe2;
                                    i88 = i13;
                                    i90 = i20;
                                    i92 = i26;
                                    i93 = i25;
                                    bArr4 = bArr3;
                                    i89 = i16;
                                } else {
                                    iZzm = i27;
                                    i9 = i28;
                                    bArr2 = bArr3;
                                    i14 = i91;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe = unsafe2;
                                    i90 = i20;
                                    i15 = i26;
                                    i93 = i25;
                                }
                                break;
                            case 5:
                            case 14:
                                zzdwVar2 = zzdwVar8;
                                i16 = i12;
                                i25 = i24;
                                i26 = i95;
                                i27 = i19;
                                i13 = 0;
                                bArr3 = bArr;
                                unsafe2 = unsafe6;
                                if (i17 == 1) {
                                    iZzm = i27 + 8;
                                    i91 |= i21;
                                    i28 = i9;
                                    unsafe2.putLong(obj, j7, zzdx.zzo(bArr3, i27));
                                    i86 = i8;
                                    i87 = i28;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe6 = unsafe2;
                                    i88 = i13;
                                    i90 = i20;
                                    i92 = i26;
                                    i93 = i25;
                                    bArr4 = bArr3;
                                    i89 = i16;
                                } else {
                                    i28 = i9;
                                    iZzm = i27;
                                    i9 = i28;
                                    bArr2 = bArr3;
                                    i14 = i91;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe = unsafe2;
                                    i90 = i20;
                                    i15 = i26;
                                    i93 = i25;
                                }
                                break;
                            case 6:
                            case 13:
                                zzdwVar2 = zzdwVar8;
                                i16 = i12;
                                i25 = i24;
                                i26 = i95;
                                i27 = i19;
                                i13 = 0;
                                bArr3 = bArr;
                                unsafe2 = unsafe6;
                                if (i17 == 5) {
                                    iZzm = i27 + 4;
                                    i91 |= i21;
                                    unsafe2.putInt(obj, j7, zzdx.zzb(bArr3, i27));
                                    i86 = i8;
                                    i87 = i9;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe6 = unsafe2;
                                    i88 = i13;
                                    i90 = i20;
                                    i92 = i26;
                                    i93 = i25;
                                    bArr4 = bArr3;
                                    i89 = i16;
                                } else {
                                    i28 = i9;
                                    iZzm = i27;
                                    i9 = i28;
                                    bArr2 = bArr3;
                                    i14 = i91;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe = unsafe2;
                                    i90 = i20;
                                    i15 = i26;
                                    i93 = i25;
                                }
                                break;
                            case 7:
                                zzdwVar2 = zzdwVar8;
                                i16 = i12;
                                i25 = i24;
                                i26 = i95;
                                i27 = i19;
                                i13 = 0;
                                bArr3 = bArr;
                                unsafe2 = unsafe6;
                                if (i17 == 0) {
                                    i91 |= i21;
                                    iZzm = zzdx.zzl(bArr3, i27, zzdwVar2);
                                    if (zzdwVar2.zzb != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    zzho.zzm(obj, j7, z6);
                                    i86 = i8;
                                    i87 = i9;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe6 = unsafe2;
                                    i88 = i13;
                                    i90 = i20;
                                    i92 = i26;
                                    i93 = i25;
                                    bArr4 = bArr3;
                                    i89 = i16;
                                } else {
                                    i28 = i9;
                                    iZzm = i27;
                                    i9 = i28;
                                    bArr2 = bArr3;
                                    i14 = i91;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe = unsafe2;
                                    i90 = i20;
                                    i15 = i26;
                                    i93 = i25;
                                }
                                break;
                            case 8:
                                zzdwVar2 = zzdwVar8;
                                i16 = i12;
                                i25 = i24;
                                i26 = i95;
                                i27 = i19;
                                i13 = 0;
                                bArr3 = bArr;
                                unsafe2 = unsafe6;
                                if (i17 == 2) {
                                    if ((i18 & 536870912) != 0) {
                                        i91 |= i21;
                                        iZzm = zzdx.zzg(bArr3, i27, zzdwVar2);
                                    } else {
                                        iZzi = zzdx.zzi(bArr3, i27, zzdwVar2);
                                        i29 = zzdwVar2.zza;
                                        if (i29 >= 0) {
                                            throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        int i911 = i91 | i21;
                                        if (i29 == 0) {
                                            zzdwVar2.zzc = "";
                                        } else {
                                            zzdwVar2.zzc = new String(bArr3, iZzi, i29, zzfo.zza);
                                            iZzi += i29;
                                        }
                                        iZzm = iZzi;
                                        i91 = i911;
                                    }
                                    unsafe2.putObject(obj, j7, zzdwVar2.zzc);
                                    i86 = i8;
                                    i87 = i9;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe6 = unsafe2;
                                    i88 = i13;
                                    i90 = i20;
                                    i92 = i26;
                                    i93 = i25;
                                    bArr4 = bArr3;
                                    i89 = i16;
                                } else {
                                    i28 = i9;
                                    iZzm = i27;
                                    i9 = i28;
                                    bArr2 = bArr3;
                                    i14 = i91;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe = unsafe2;
                                    i90 = i20;
                                    i15 = i26;
                                    i93 = i25;
                                }
                                break;
                            case 9:
                                zzdwVar2 = zzdwVar8;
                                i16 = i12;
                                i25 = i24;
                                i26 = i95;
                                i27 = i19;
                                i30 = i20;
                                i13 = 0;
                                bArr3 = bArr;
                                unsafe2 = unsafe6;
                                i31 = i9;
                                if (i17 == 2) {
                                    i91 |= i21;
                                    Object objZzx3 = zzgoVar3.zzx(obj, i16);
                                    i86 = i8;
                                    int iZzn3 = zzdx.zzn(objZzx3, zzgoVar3.zzv(i16), bArr, i27, i86, zzdwVar);
                                    zzgoVar3.zzF(obj, i16, objZzx3);
                                    iZzm = iZzn3;
                                    i87 = i31;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe6 = unsafe2;
                                    i88 = 0;
                                    i93 = i25;
                                    i90 = i30;
                                    bArr4 = bArr3;
                                    i89 = i16;
                                    i92 = i26;
                                } else {
                                    i20 = i30;
                                    i28 = i31;
                                    iZzm = i27;
                                    i9 = i28;
                                    bArr2 = bArr3;
                                    i14 = i91;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe = unsafe2;
                                    i90 = i20;
                                    i15 = i26;
                                    i93 = i25;
                                }
                                break;
                            case 10:
                                zzdwVar2 = zzdwVar8;
                                i16 = i12;
                                i25 = i24;
                                i26 = i95;
                                i27 = i19;
                                i30 = i20;
                                i13 = 0;
                                bArr3 = bArr;
                                unsafe2 = unsafe6;
                                i31 = i9;
                                if (i17 == 2) {
                                    i91 |= i21;
                                    int iZza3 = zzdx.zza(bArr3, i27, zzdwVar2);
                                    unsafe2.putObject(obj, j7, zzdwVar2.zzc);
                                    iZzm = iZza3;
                                    i90 = i30;
                                    i86 = i8;
                                    zzdwVar8 = zzdwVar2;
                                    i88 = i13;
                                    i92 = i26;
                                    i93 = i25;
                                    i87 = i31;
                                    unsafe6 = unsafe2;
                                    bArr4 = bArr3;
                                    i89 = i16;
                                } else {
                                    i20 = i30;
                                    i28 = i31;
                                    iZzm = i27;
                                    i9 = i28;
                                    bArr2 = bArr3;
                                    i14 = i91;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe = unsafe2;
                                    i90 = i20;
                                    i15 = i26;
                                    i93 = i25;
                                }
                                break;
                            case 12:
                                zzdwVar2 = zzdwVar8;
                                i16 = i12;
                                i25 = i24;
                                i26 = i95;
                                i27 = i19;
                                i13 = 0;
                                bArr3 = bArr;
                                unsafe2 = unsafe6;
                                i31 = i9;
                                if (i17 == 0) {
                                    int iZzi19 = zzdx.zzi(bArr3, i27, zzdwVar2);
                                    i32 = zzdwVar2.zza;
                                    zzfl zzflVarZzu4 = zzgoVar3.zzu(i16);
                                    if ((i18 & Integer.MIN_VALUE) != 0) {
                                        i33 = i20;
                                        i91 |= i21;
                                        unsafe2.putInt(obj, j7, i32);
                                    } else {
                                        i33 = i20;
                                        i91 |= i21;
                                        unsafe2.putInt(obj, j7, i32);
                                    }
                                    iZzm = iZzi19;
                                    i90 = i33;
                                    i86 = i8;
                                    zzdwVar8 = zzdwVar2;
                                    i88 = i13;
                                    i92 = i26;
                                    i93 = i25;
                                    i87 = i31;
                                    unsafe6 = unsafe2;
                                    bArr4 = bArr3;
                                    i89 = i16;
                                } else {
                                    i28 = i31;
                                    iZzm = i27;
                                    i9 = i28;
                                    bArr2 = bArr3;
                                    i14 = i91;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe = unsafe2;
                                    i90 = i20;
                                    i15 = i26;
                                    i93 = i25;
                                }
                                break;
                            case 15:
                                zzdwVar2 = zzdwVar8;
                                i16 = i12;
                                i25 = i24;
                                i26 = i95;
                                i27 = i19;
                                i13 = 0;
                                bArr3 = bArr;
                                unsafe2 = unsafe6;
                                i31 = i9;
                                if (i17 == 0) {
                                    i91 |= i21;
                                    int iZzi110 = zzdx.zzi(bArr3, i27, zzdwVar2);
                                    unsafe2.putInt(obj, j7, zzel.zzb(zzdwVar2.zza));
                                    iZzm = iZzi110;
                                    i86 = i8;
                                    zzdwVar8 = zzdwVar2;
                                    i88 = 0;
                                    i90 = i20;
                                    i92 = i26;
                                    i93 = i25;
                                    i87 = i31;
                                    unsafe6 = unsafe2;
                                    bArr4 = bArr3;
                                    i89 = i16;
                                } else {
                                    i28 = i31;
                                    iZzm = i27;
                                    i9 = i28;
                                    bArr2 = bArr3;
                                    i14 = i91;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe = unsafe2;
                                    i90 = i20;
                                    i15 = i26;
                                    i93 = i25;
                                }
                                break;
                            case 16:
                                i16 = i12;
                                i25 = i24;
                                i26 = i95;
                                i27 = i19;
                                if (i17 == 0) {
                                    i91 |= i21;
                                    bArr3 = bArr;
                                    int iZzl5 = zzdx.zzl(bArr3, i27, zzdwVar8);
                                    i13 = 0;
                                    zzdwVar2 = zzdwVar8;
                                    i20 = i20;
                                    unsafe2 = unsafe6;
                                    unsafe6.putLong(obj, j7, zzel.zzc(zzdwVar8.zzb));
                                    i86 = i8;
                                    i87 = i9;
                                    iZzm = iZzl5;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe6 = unsafe2;
                                    i88 = i13;
                                    i90 = i20;
                                    i92 = i26;
                                    i93 = i25;
                                    bArr4 = bArr3;
                                    i89 = i16;
                                } else {
                                    bArr3 = bArr;
                                    zzdwVar2 = zzdwVar8;
                                    i20 = i20;
                                    i13 = 0;
                                    unsafe2 = unsafe6;
                                    i28 = i9;
                                    iZzm = i27;
                                    i9 = i28;
                                    bArr2 = bArr3;
                                    i14 = i91;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe = unsafe2;
                                    i90 = i20;
                                    i15 = i26;
                                    i93 = i25;
                                }
                                break;
                            default:
                                if (i17 == 3) {
                                    int i912 = i91 | i21;
                                    Object objZzx4 = zzgoVar3.zzx(obj, i12);
                                    int i913 = i12;
                                    iZzm = zzdx.zzm(objZzx4, zzgoVar3.zzv(i12), bArr, i19, i8, (i95 << 3) | 4, zzdwVar);
                                    zzgoVar3.zzF(obj, i913, objZzx4);
                                    i93 = i24;
                                    i87 = i9;
                                    i91 = i912;
                                    i89 = i913;
                                    i90 = i20;
                                    i92 = i95;
                                    i88 = 0;
                                    bArr4 = bArr;
                                    i86 = i8;
                                } else {
                                    i16 = i12;
                                    i25 = i24;
                                    i26 = i95;
                                    i27 = i19;
                                    bArr3 = bArr;
                                    i28 = i9;
                                    zzdwVar2 = zzdwVar8;
                                    unsafe2 = unsafe6;
                                    i13 = 0;
                                    iZzm = i27;
                                    i9 = i28;
                                    bArr2 = bArr3;
                                    i14 = i91;
                                    zzdwVar8 = zzdwVar2;
                                    unsafe = unsafe2;
                                    i90 = i20;
                                    i15 = i26;
                                    i93 = i25;
                                }
                                break;
                        }
                    } else {
                        i34 = i95;
                        i13 = 0;
                        unsafe3 = unsafe6;
                        i35 = i12;
                        if (iZzr == 27) {
                            i14 = i91;
                            i36 = i93;
                            i37 = i35;
                            bArr2 = bArr;
                            if (iZzr <= 49) {
                                j8 = i18;
                                zzfnVarZzd2 = (zzfn) unsafe3.getObject(obj, j7);
                                if (!zzfnVarZzd2.zzc()) {
                                    int size4 = zzfnVarZzd2.size();
                                    zzfnVarZzd2 = zzfnVarZzd2.zzd(size4 + size4);
                                    unsafe3.putObject(obj, j7, zzfnVarZzd2);
                                }
                                zzfnVar = zzfnVarZzd2;
                                switch (iZzr) {
                                    case 18:
                                    case 35:
                                        zzdwVar3 = zzdwVar;
                                        this = zzgoVar3;
                                        bArr2 = bArr2;
                                        i41 = i19;
                                        i42 = i20;
                                        i43 = i9;
                                        unsafe5 = unsafe3;
                                        i44 = i8;
                                        if (i17 == 2) {
                                            int i1010 = zzdx.zza;
                                            zzerVar2 = (zzer) zzfnVar;
                                            iZzi3 = zzdx.zzi(bArr2, i41, zzdwVar3);
                                            i45 = zzdwVar3.zza;
                                            i46 = iZzi3 + i45;
                                            if (i46 <= bArr2.length) {
                                                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzerVar2.zzg(zzerVar2.size() + (i45 / 8));
                                            while (iZzi3 < i46) {
                                                zzerVar2.zzf(Double.longBitsToDouble(zzdx.zzo(bArr2, iZzi3)));
                                                iZzi3 += 8;
                                            }
                                            if (iZzi3 != i46) {
                                                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i17 == 1) {
                                            iZzl = i41 + 8;
                                            int i1011 = zzdx.zza;
                                            zzerVar = (zzer) zzfnVar;
                                            zzerVar.zzf(Double.longBitsToDouble(zzdx.zzo(bArr2, i41)));
                                            while (iZzl < i44) {
                                                iZzi2 = zzdx.zzi(bArr2, iZzl, zzdwVar3);
                                                if (i42 == zzdwVar3.zza) {
                                                    zzerVar.zzf(Double.longBitsToDouble(zzdx.zzo(bArr2, iZzi2)));
                                                    iZzl = iZzi2 + 8;
                                                } else {
                                                    iZzi3 = iZzl;
                                                }
                                            }
                                            iZzi3 = iZzl;
                                        } else {
                                            iZzi3 = i41;
                                        }
                                        zzdwVar8 = zzdwVar3;
                                        if (iZzi3 != i41) {
                                            i87 = i43;
                                            i86 = i44;
                                            i93 = i36;
                                            unsafe6 = unsafe5;
                                            i92 = i34;
                                            bArr4 = bArr2;
                                            iZzm = iZzi3;
                                            zzgoVar3 = this;
                                            i88 = 0;
                                            i90 = i42;
                                            i89 = i37;
                                            i91 = i14;
                                        } else {
                                            i90 = i42;
                                            i9 = i43;
                                            i93 = i36;
                                            unsafe = unsafe5;
                                            iZzm = iZzi3;
                                            i16 = i37;
                                            i15 = i34;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        zzdwVar3 = zzdwVar;
                                        this = zzgoVar3;
                                        bArr2 = bArr2;
                                        i41 = i19;
                                        i42 = i20;
                                        i43 = i9;
                                        unsafe5 = unsafe3;
                                        i44 = i8;
                                        if (i17 == 2) {
                                            int i1012 = zzdx.zza;
                                            zzfbVar2 = (zzfb) zzfnVar;
                                            iZzi3 = zzdx.zzi(bArr2, i41, zzdwVar3);
                                            i47 = zzdwVar3.zza;
                                            i48 = iZzi3 + i47;
                                            if (i48 <= bArr2.length) {
                                                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzfbVar2.zzg(zzfbVar2.size() + (i47 / 4));
                                            while (iZzi3 < i48) {
                                                zzfbVar2.zzf(Float.intBitsToFloat(zzdx.zzb(bArr2, iZzi3)));
                                                iZzi3 += 4;
                                            }
                                            if (iZzi3 != i48) {
                                                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i17 == 5) {
                                            iZzl = i41 + 4;
                                            int i1013 = zzdx.zza;
                                            zzfbVar = (zzfb) zzfnVar;
                                            zzfbVar.zzf(Float.intBitsToFloat(zzdx.zzb(bArr2, i41)));
                                            while (iZzl < i44) {
                                                iZzi4 = zzdx.zzi(bArr2, iZzl, zzdwVar3);
                                                if (i42 == zzdwVar3.zza) {
                                                    zzfbVar.zzf(Float.intBitsToFloat(zzdx.zzb(bArr2, iZzi4)));
                                                    iZzl = iZzi4 + 4;
                                                } else {
                                                    iZzi3 = iZzl;
                                                }
                                            }
                                            iZzi3 = iZzl;
                                        } else {
                                            iZzi3 = i41;
                                        }
                                        zzdwVar8 = zzdwVar3;
                                        if (iZzi3 != i41) {
                                            i87 = i43;
                                            i86 = i44;
                                            i93 = i36;
                                            unsafe6 = unsafe5;
                                            i92 = i34;
                                            bArr4 = bArr2;
                                            iZzm = iZzi3;
                                            zzgoVar3 = this;
                                            i88 = 0;
                                            i90 = i42;
                                            i89 = i37;
                                            i91 = i14;
                                        } else {
                                            i90 = i42;
                                            i9 = i43;
                                            i93 = i36;
                                            unsafe = unsafe5;
                                            iZzm = iZzi3;
                                            i16 = i37;
                                            i15 = i34;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        zzdwVar3 = zzdwVar;
                                        this = zzgoVar3;
                                        bArr2 = bArr2;
                                        i41 = i19;
                                        i42 = i20;
                                        i43 = i9;
                                        unsafe5 = unsafe3;
                                        i44 = i8;
                                        if (i17 == 2) {
                                            int i1014 = zzdx.zza;
                                            zzgaVar2 = (zzga) zzfnVar;
                                            iZzi3 = zzdx.zzi(bArr2, i41, zzdwVar3);
                                            i49 = zzdwVar3.zza + iZzi3;
                                            while (iZzi3 < i49) {
                                                iZzi3 = zzdx.zzl(bArr2, iZzi3, zzdwVar3);
                                                zzgaVar2.zzf(zzdwVar3.zzb);
                                            }
                                            if (iZzi3 != i49) {
                                                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i17 == 0) {
                                            int i1015 = zzdx.zza;
                                            zzgaVar = (zzga) zzfnVar;
                                            iZzl = zzdx.zzl(bArr2, i41, zzdwVar3);
                                            zzgaVar.zzf(zzdwVar3.zzb);
                                            while (iZzl < i44) {
                                                iZzi5 = zzdx.zzi(bArr2, iZzl, zzdwVar3);
                                                if (i42 == zzdwVar3.zza) {
                                                    iZzl = zzdx.zzl(bArr2, iZzi5, zzdwVar3);
                                                    zzgaVar.zzf(zzdwVar3.zzb);
                                                } else {
                                                    iZzi3 = iZzl;
                                                }
                                            }
                                            iZzi3 = iZzl;
                                        } else {
                                            iZzi3 = i41;
                                        }
                                        zzdwVar8 = zzdwVar3;
                                        if (iZzi3 != i41) {
                                            i87 = i43;
                                            i86 = i44;
                                            i93 = i36;
                                            unsafe6 = unsafe5;
                                            i92 = i34;
                                            bArr4 = bArr2;
                                            iZzm = iZzi3;
                                            zzgoVar3 = this;
                                            i88 = 0;
                                            i90 = i42;
                                            i89 = i37;
                                            i91 = i14;
                                        } else {
                                            i90 = i42;
                                            i9 = i43;
                                            i93 = i36;
                                            unsafe = unsafe5;
                                            iZzm = iZzi3;
                                            i16 = i37;
                                            i15 = i34;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        zzdwVar4 = zzdwVar;
                                        bArr2 = bArr2;
                                        i50 = i19;
                                        i42 = i20;
                                        i43 = i9;
                                        unsafe5 = unsafe3;
                                        i44 = i8;
                                        if (i17 == 2) {
                                            if (i17 == 0) {
                                                zzdwVar3 = zzdwVar4;
                                                i41 = i50;
                                                this = this;
                                                iZzl = zzdx.zzk(i42, bArr, i50, i8, zzfnVar, zzdwVar);
                                                iZzi3 = iZzl;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            }
                                            zzdwVar3 = zzdwVar4;
                                            i41 = i50;
                                            iZzi3 = i41;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                            break;
                                        } else {
                                            iZzf = zzdx.zzf(bArr2, i50, zzfnVar, zzdwVar4);
                                            iZzi3 = iZzf;
                                            zzdwVar3 = zzdwVar4;
                                            i41 = i50;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        zzdwVar4 = zzdwVar;
                                        bArr2 = bArr2;
                                        i50 = i19;
                                        i42 = i20;
                                        i43 = i9;
                                        unsafe5 = unsafe3;
                                        i44 = i8;
                                        if (i17 == 2) {
                                            if (i17 == 1) {
                                                iZze = i50 + 8;
                                                int i1016 = zzdx.zza;
                                                zzgaVar3 = (zzga) zzfnVar;
                                                zzgaVar3.zzf(zzdx.zzo(bArr2, i50));
                                                while (iZze < i44) {
                                                    iZzi6 = zzdx.zzi(bArr2, iZze, zzdwVar4);
                                                    if (i42 == zzdwVar4.zza) {
                                                        this = this;
                                                        i41 = i50;
                                                        iZzi3 = iZze;
                                                        zzdwVar3 = zzdwVar4;
                                                        zzdwVar8 = zzdwVar3;
                                                        if (iZzi3 != i41) {
                                                            i87 = i43;
                                                            i86 = i44;
                                                            i93 = i36;
                                                            unsafe6 = unsafe5;
                                                            i92 = i34;
                                                            bArr4 = bArr2;
                                                            iZzm = iZzi3;
                                                            zzgoVar3 = this;
                                                            i88 = 0;
                                                            i90 = i42;
                                                            i89 = i37;
                                                            i91 = i14;
                                                        } else {
                                                            i90 = i42;
                                                            i9 = i43;
                                                            i93 = i36;
                                                            unsafe = unsafe5;
                                                            iZzm = iZzi3;
                                                            i16 = i37;
                                                            i15 = i34;
                                                        }
                                                    } else {
                                                        zzgaVar3.zzf(zzdx.zzo(bArr2, iZzi6));
                                                        iZze = iZzi6 + 8;
                                                    }
                                                    break;
                                                }
                                                this = this;
                                                i41 = i50;
                                                iZzi3 = iZze;
                                                zzdwVar3 = zzdwVar4;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            }
                                            zzdwVar3 = zzdwVar4;
                                            i41 = i50;
                                            iZzi3 = i41;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                            break;
                                        } else {
                                            int i1017 = zzdx.zza;
                                            zzgaVar4 = (zzga) zzfnVar;
                                            iZzi3 = zzdx.zzi(bArr2, i50, zzdwVar4);
                                            i51 = zzdwVar4.zza;
                                            i52 = iZzi3 + i51;
                                            if (i52 <= bArr2.length) {
                                                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzgaVar4.zzg(zzgaVar4.size() + (i51 / 8));
                                            while (iZzi3 < i52) {
                                                zzgaVar4.zzf(zzdx.zzo(bArr2, iZzi3));
                                                iZzi3 += 8;
                                            }
                                            if (iZzi3 != i52) {
                                                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzdwVar3 = zzdwVar4;
                                            i41 = i50;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        zzdwVar4 = zzdwVar;
                                        bArr2 = bArr2;
                                        i50 = i19;
                                        i42 = i20;
                                        i43 = i9;
                                        unsafe5 = unsafe3;
                                        i44 = i8;
                                        if (i17 == 2) {
                                            if (i17 == 5) {
                                                iZze = i50 + 4;
                                                int i1018 = zzdx.zza;
                                                zzfjVar = (zzfj) zzfnVar;
                                                zzfjVar.zzg(zzdx.zzb(bArr2, i50));
                                                while (iZze < i44) {
                                                    iZzi7 = zzdx.zzi(bArr2, iZze, zzdwVar4);
                                                    if (i42 == zzdwVar4.zza) {
                                                        this = this;
                                                        i41 = i50;
                                                        iZzi3 = iZze;
                                                        zzdwVar3 = zzdwVar4;
                                                        zzdwVar8 = zzdwVar3;
                                                        if (iZzi3 != i41) {
                                                            i87 = i43;
                                                            i86 = i44;
                                                            i93 = i36;
                                                            unsafe6 = unsafe5;
                                                            i92 = i34;
                                                            bArr4 = bArr2;
                                                            iZzm = iZzi3;
                                                            zzgoVar3 = this;
                                                            i88 = 0;
                                                            i90 = i42;
                                                            i89 = i37;
                                                            i91 = i14;
                                                        } else {
                                                            i90 = i42;
                                                            i9 = i43;
                                                            i93 = i36;
                                                            unsafe = unsafe5;
                                                            iZzm = iZzi3;
                                                            i16 = i37;
                                                            i15 = i34;
                                                        }
                                                    } else {
                                                        zzfjVar.zzg(zzdx.zzb(bArr2, iZzi7));
                                                        iZze = iZzi7 + 4;
                                                    }
                                                    break;
                                                }
                                                this = this;
                                                i41 = i50;
                                                iZzi3 = iZze;
                                                zzdwVar3 = zzdwVar4;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            }
                                            zzdwVar3 = zzdwVar4;
                                            i41 = i50;
                                            iZzi3 = i41;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                            break;
                                        } else {
                                            int i1019 = zzdx.zza;
                                            zzfjVar2 = (zzfj) zzfnVar;
                                            iZzi3 = zzdx.zzi(bArr2, i50, zzdwVar4);
                                            i53 = zzdwVar4.zza;
                                            i54 = iZzi3 + i53;
                                            if (i54 <= bArr2.length) {
                                                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzfjVar2.zzh(zzfjVar2.size() + (i53 / 4));
                                            while (iZzi3 < i54) {
                                                zzfjVar2.zzg(zzdx.zzb(bArr2, iZzi3));
                                                iZzi3 += 4;
                                            }
                                            if (iZzi3 != i54) {
                                                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzdwVar3 = zzdwVar4;
                                            i41 = i50;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        zzdwVar4 = zzdwVar;
                                        bArr2 = bArr2;
                                        i50 = i19;
                                        i42 = i20;
                                        i43 = i9;
                                        unsafe5 = unsafe3;
                                        i44 = i8;
                                        if (i17 == 2) {
                                            if (i17 == 0) {
                                                int i1110 = zzdx.zza;
                                                zzdyVar = (zzdy) zzfnVar;
                                                iZzf = zzdx.zzl(bArr2, i50, zzdwVar4);
                                                if (zzdwVar4.zzb != 0) {
                                                    z7 = true;
                                                } else {
                                                    z7 = false;
                                                }
                                                zzdyVar.zze(z7);
                                                while (iZzf < i44) {
                                                    iZzi8 = zzdx.zzi(bArr2, iZzf, zzdwVar4);
                                                    if (i42 == zzdwVar4.zza) {
                                                        iZzi3 = iZzf;
                                                        zzdwVar3 = zzdwVar4;
                                                        i41 = i50;
                                                        zzdwVar8 = zzdwVar3;
                                                        if (iZzi3 != i41) {
                                                            i87 = i43;
                                                            i86 = i44;
                                                            i93 = i36;
                                                            unsafe6 = unsafe5;
                                                            i92 = i34;
                                                            bArr4 = bArr2;
                                                            iZzm = iZzi3;
                                                            zzgoVar3 = this;
                                                            i88 = 0;
                                                            i90 = i42;
                                                            i89 = i37;
                                                            i91 = i14;
                                                        } else {
                                                            i90 = i42;
                                                            i9 = i43;
                                                            i93 = i36;
                                                            unsafe = unsafe5;
                                                            iZzm = iZzi3;
                                                            i16 = i37;
                                                            i15 = i34;
                                                        }
                                                    } else {
                                                        iZzf = zzdx.zzl(bArr2, iZzi8, zzdwVar4);
                                                        if (zzdwVar4.zzb != 0) {
                                                            z8 = true;
                                                        } else {
                                                            z8 = false;
                                                        }
                                                        zzdyVar.zze(z8);
                                                    }
                                                    break;
                                                }
                                                iZzi3 = iZzf;
                                                zzdwVar3 = zzdwVar4;
                                                i41 = i50;
                                                zzdwVar8 = zzdwVar3;
                                                if (iZzi3 != i41) {
                                                    i87 = i43;
                                                    i86 = i44;
                                                    i93 = i36;
                                                    unsafe6 = unsafe5;
                                                    i92 = i34;
                                                    bArr4 = bArr2;
                                                    iZzm = iZzi3;
                                                    zzgoVar3 = this;
                                                    i88 = 0;
                                                    i90 = i42;
                                                    i89 = i37;
                                                    i91 = i14;
                                                } else {
                                                    i90 = i42;
                                                    i9 = i43;
                                                    i93 = i36;
                                                    unsafe = unsafe5;
                                                    iZzm = iZzi3;
                                                    i16 = i37;
                                                    i15 = i34;
                                                }
                                            }
                                            zzdwVar3 = zzdwVar4;
                                            i41 = i50;
                                            iZzi3 = i41;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                            break;
                                        } else {
                                            int i1111 = zzdx.zza;
                                            zzdyVar2 = (zzdy) zzfnVar;
                                            iZzi3 = zzdx.zzi(bArr2, i50, zzdwVar4);
                                            i55 = zzdwVar4.zza + iZzi3;
                                            while (iZzi3 < i55) {
                                                iZzi3 = zzdx.zzl(bArr2, iZzi3, zzdwVar4);
                                                if (zzdwVar4.zzb != 0) {
                                                    z9 = true;
                                                } else {
                                                    z9 = false;
                                                }
                                                zzdyVar2.zze(z9);
                                            }
                                            if (iZzi3 != i55) {
                                                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzdwVar3 = zzdwVar4;
                                            i41 = i50;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                        }
                                        break;
                                    case 26:
                                        zzdwVar4 = zzdwVar;
                                        bArr2 = bArr2;
                                        i50 = i19;
                                        i56 = i20;
                                        i43 = i9;
                                        unsafe5 = unsafe3;
                                        i44 = i8;
                                        if (i17 == 2) {
                                            i42 = i56;
                                            zzdwVar3 = zzdwVar4;
                                            i41 = i50;
                                            iZzi3 = i41;
                                        } else if ((j8 & 536870912) == 0) {
                                            iZzi3 = zzdx.zzi(bArr2, i50, zzdwVar4);
                                            i61 = zzdwVar4.zza;
                                            if (i61 >= 0) {
                                                throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i61 == 0) {
                                                zzfnVar.add("");
                                            } else {
                                                zzfnVar.add(new String(bArr2, iZzi3, i61, zzfo.zza));
                                                iZzi3 += i61;
                                            }
                                            while (iZzi3 < i44) {
                                                iZzi10 = zzdx.zzi(bArr2, iZzi3, zzdwVar4);
                                                if (i56 == zzdwVar4.zza) {
                                                    iZzi3 = zzdx.zzi(bArr2, iZzi10, zzdwVar4);
                                                    i62 = zzdwVar4.zza;
                                                    if (i62 >= 0) {
                                                        throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i62 == 0) {
                                                        zzfnVar.add("");
                                                    } else {
                                                        zzfnVar.add(new String(bArr2, iZzi3, i62, zzfo.zza));
                                                        iZzi3 += i62;
                                                    }
                                                } else {
                                                    i42 = i56;
                                                    zzdwVar3 = zzdwVar4;
                                                    i41 = i50;
                                                }
                                            }
                                            i42 = i56;
                                            zzdwVar3 = zzdwVar4;
                                            i41 = i50;
                                        } else {
                                            iZzi3 = zzdx.zzi(bArr2, i50, zzdwVar4);
                                            i57 = zzdwVar4.zza;
                                            if (i57 >= 0) {
                                                throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i57 == 0) {
                                                zzfnVar.add("");
                                            } else {
                                                i58 = iZzi3 + i57;
                                                if (zzhr.zzd(bArr2, iZzi3, i58)) {
                                                    throw new zzfq("Protocol message had invalid UTF-8.");
                                                }
                                                zzfnVar.add(new String(bArr2, iZzi3, i57, zzfo.zza));
                                                iZzi3 = i58;
                                            }
                                            while (iZzi3 < i44) {
                                                iZzi9 = zzdx.zzi(bArr2, iZzi3, zzdwVar4);
                                                if (i56 == zzdwVar4.zza) {
                                                    iZzi3 = zzdx.zzi(bArr2, iZzi9, zzdwVar4);
                                                    i59 = zzdwVar4.zza;
                                                    if (i59 >= 0) {
                                                        throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i59 == 0) {
                                                        zzfnVar.add("");
                                                    } else {
                                                        i60 = iZzi3 + i59;
                                                        if (zzhr.zzd(bArr2, iZzi3, i60)) {
                                                            throw new zzfq("Protocol message had invalid UTF-8.");
                                                        }
                                                        zzfnVar.add(new String(bArr2, iZzi3, i59, zzfo.zza));
                                                        iZzi3 = i60;
                                                        i56 = i56;
                                                    }
                                                } else {
                                                    this = this;
                                                    zzdwVar3 = zzdwVar4;
                                                    i41 = i50;
                                                    i42 = i56;
                                                }
                                            }
                                            this = this;
                                            zzdwVar3 = zzdwVar4;
                                            i41 = i50;
                                            i42 = i56;
                                        }
                                        zzdwVar8 = zzdwVar3;
                                        if (iZzi3 != i41) {
                                            i87 = i43;
                                            i86 = i44;
                                            i93 = i36;
                                            unsafe6 = unsafe5;
                                            i92 = i34;
                                            bArr4 = bArr2;
                                            iZzm = iZzi3;
                                            zzgoVar3 = this;
                                            i88 = 0;
                                            i90 = i42;
                                            i89 = i37;
                                            i91 = i14;
                                        } else {
                                            i90 = i42;
                                            i9 = i43;
                                            i93 = i36;
                                            unsafe = unsafe5;
                                            iZzm = iZzi3;
                                            i16 = i37;
                                            i15 = i34;
                                        }
                                        break;
                                    case 27:
                                        i41 = i19;
                                        unsafe5 = unsafe3;
                                        i44 = i8;
                                        if (i17 == 2) {
                                            zzdwVar4 = zzdwVar;
                                            i34 = i34;
                                            bArr2 = bArr2;
                                            iZze = zzdx.zze(zzv(i37), i20, bArr, i41, i8, zzfnVar, zzdwVar);
                                            i42 = i20;
                                            i37 = i37;
                                            i41 = i41;
                                            this = this;
                                            i43 = i9;
                                            iZzi3 = iZze;
                                            zzdwVar3 = zzdwVar4;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                        } else {
                                            i34 = i34;
                                            bArr2 = bArr2;
                                            i43 = i9;
                                            zzdwVar3 = zzdwVar;
                                            i42 = i20;
                                            this = this;
                                            iZzi3 = i41;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                        }
                                        break;
                                    case 28:
                                        zzdwVar5 = zzdwVar;
                                        i41 = i19;
                                        i63 = i20;
                                        unsafe5 = unsafe3;
                                        i44 = i8;
                                        if (i17 == 2) {
                                            iZzi3 = zzdx.zzi(bArr2, i41, zzdwVar5);
                                            i64 = zzdwVar5.zza;
                                            if (i64 >= 0) {
                                                throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i64 <= bArr2.length - iZzi3) {
                                                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            if (i64 == 0) {
                                                zzfnVar.add(zzei.zzb);
                                            } else {
                                                zzfnVar.add(zzei.zzj(bArr2, iZzi3, i64));
                                                iZzi3 += i64;
                                            }
                                            while (iZzi3 < i44) {
                                                iZzi11 = zzdx.zzi(bArr2, iZzi3, zzdwVar5);
                                                if (i63 == zzdwVar5.zza) {
                                                    i34 = i34;
                                                    zzdwVar3 = zzdwVar5;
                                                    i42 = i63;
                                                    this = this;
                                                    i43 = i9;
                                                    zzdwVar8 = zzdwVar3;
                                                    if (iZzi3 != i41) {
                                                        i87 = i43;
                                                        i86 = i44;
                                                        i93 = i36;
                                                        unsafe6 = unsafe5;
                                                        i92 = i34;
                                                        bArr4 = bArr2;
                                                        iZzm = iZzi3;
                                                        zzgoVar3 = this;
                                                        i88 = 0;
                                                        i90 = i42;
                                                        i89 = i37;
                                                        i91 = i14;
                                                    } else {
                                                        i90 = i42;
                                                        i9 = i43;
                                                        i93 = i36;
                                                        unsafe = unsafe5;
                                                        iZzm = iZzi3;
                                                        i16 = i37;
                                                        i15 = i34;
                                                    }
                                                    break;
                                                } else {
                                                    iZzi3 = zzdx.zzi(bArr2, iZzi11, zzdwVar5);
                                                    i65 = zzdwVar5.zza;
                                                    if (i65 >= 0) {
                                                        throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i65 <= bArr2.length - iZzi3) {
                                                        throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i65 == 0) {
                                                        zzfnVar.add(zzei.zzb);
                                                    } else {
                                                        zzfnVar.add(zzei.zzj(bArr2, iZzi3, i65));
                                                        iZzi3 += i65;
                                                    }
                                                }
                                            }
                                            i34 = i34;
                                            zzdwVar3 = zzdwVar5;
                                            i42 = i63;
                                            this = this;
                                            i43 = i9;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                        } else {
                                            i34 = i34;
                                            zzdwVar3 = zzdwVar5;
                                            i42 = i63;
                                            this = this;
                                            i43 = i9;
                                            iZzi3 = i41;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        zzdwVar5 = zzdwVar;
                                        i41 = i19;
                                        i63 = i20;
                                        unsafe5 = unsafe3;
                                        i44 = i8;
                                        if (i17 == 2) {
                                            if (i17 == 0) {
                                                iZzk = zzdx.zzk(i63, bArr, i41, i8, zzfnVar, zzdwVar);
                                            }
                                            zzdwVar3 = zzdwVar5;
                                            i42 = i63;
                                            this = this;
                                            i43 = i9;
                                            iZzi3 = i41;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                        } else {
                                            iZzk = zzdx.zzf(bArr2, i41, zzfnVar, zzdwVar5);
                                        }
                                        zzflVarZzu = zzgoVar3.zzu(i37);
                                        zzhhVar = zzgoVar3.zzl;
                                        int i1112 = zzgx.zza;
                                        if (zzflVarZzu != null) {
                                            i66 = iZzk;
                                            i67 = i34;
                                        } else if (zzfnVar instanceof RandomAccess) {
                                            size2 = zzfnVar.size();
                                            objZzn2 = null;
                                            i68 = 0;
                                            i69 = 0;
                                            while (i68 < size2) {
                                                int i1113 = iZzk;
                                                num = (Integer) zzfnVar.get(i68);
                                                iIntValue2 = num.intValue();
                                                if (zzflVarZzu.zza(iIntValue2)) {
                                                    if (i68 != i69) {
                                                        zzfnVar.set(i69, num);
                                                    }
                                                    i69++;
                                                    i70 = i34;
                                                } else {
                                                    i70 = i34;
                                                    objZzn2 = zzgx.zzn(obj, i70, iIntValue2, objZzn2, zzhhVar);
                                                }
                                                i68++;
                                                i34 = i70;
                                                iZzk = i1113;
                                            }
                                            i66 = iZzk;
                                            i67 = i34;
                                            if (i69 != size2) {
                                                zzfnVar.subList(i69, size2).clear();
                                            }
                                        } else {
                                            i66 = iZzk;
                                            i67 = i34;
                                            it = zzfnVar.iterator();
                                            objZzn = null;
                                            while (it.hasNext()) {
                                                iIntValue = ((Integer) it.next()).intValue();
                                                if (!zzflVarZzu.zza(iIntValue)) {
                                                    objZzn = zzgx.zzn(obj, i67, iIntValue, objZzn, zzhhVar);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        iZzi3 = i66;
                                        i34 = i67;
                                        zzdwVar3 = zzdwVar5;
                                        i42 = i63;
                                        this = this;
                                        i43 = i9;
                                        zzdwVar8 = zzdwVar3;
                                        if (iZzi3 != i41) {
                                            i87 = i43;
                                            i86 = i44;
                                            i93 = i36;
                                            unsafe6 = unsafe5;
                                            i92 = i34;
                                            bArr4 = bArr2;
                                            iZzm = iZzi3;
                                            zzgoVar3 = this;
                                            i88 = 0;
                                            i90 = i42;
                                            i89 = i37;
                                            i91 = i14;
                                        } else {
                                            i90 = i42;
                                            i9 = i43;
                                            i93 = i36;
                                            unsafe = unsafe5;
                                            iZzm = iZzi3;
                                            i16 = i37;
                                            i15 = i34;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        zzdwVar6 = zzdwVar;
                                        i41 = i19;
                                        i71 = i20;
                                        unsafe5 = unsafe3;
                                        i44 = i8;
                                        if (i17 == 2) {
                                            if (i17 == 0) {
                                                int i1114 = zzdx.zza;
                                                zzfjVar3 = (zzfj) zzfnVar;
                                                iZzi12 = zzdx.zzi(bArr2, i41, zzdwVar6);
                                                zzfjVar3.zzg(zzel.zzb(zzdwVar6.zza));
                                                while (iZzi12 < i44) {
                                                    iZzi13 = zzdx.zzi(bArr2, iZzi12, zzdwVar6);
                                                    if (i71 == zzdwVar6.zza) {
                                                        iZzi12 = zzdx.zzi(bArr2, iZzi13, zzdwVar6);
                                                        zzfjVar3.zzg(zzel.zzb(zzdwVar6.zza));
                                                    } else {
                                                        iZzi3 = iZzi12;
                                                    }
                                                }
                                                iZzi3 = iZzi12;
                                            }
                                            zzdwVar3 = zzdwVar6;
                                            i42 = i71;
                                            this = zzgoVar3;
                                            i43 = i9;
                                            iZzi3 = i41;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                        } else {
                                            int i1115 = zzdx.zza;
                                            zzfjVar4 = (zzfj) zzfnVar;
                                            iZzi3 = zzdx.zzi(bArr2, i41, zzdwVar6);
                                            i72 = zzdwVar6.zza + iZzi3;
                                            while (iZzi3 < i72) {
                                                iZzi3 = zzdx.zzi(bArr2, iZzi3, zzdwVar6);
                                                zzfjVar4.zzg(zzel.zzb(zzdwVar6.zza));
                                            }
                                            if (iZzi3 != i72) {
                                                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        zzdwVar3 = zzdwVar6;
                                        i42 = i71;
                                        this = zzgoVar3;
                                        i43 = i9;
                                        zzdwVar8 = zzdwVar3;
                                        if (iZzi3 != i41) {
                                            i87 = i43;
                                            i86 = i44;
                                            i93 = i36;
                                            unsafe6 = unsafe5;
                                            i92 = i34;
                                            bArr4 = bArr2;
                                            iZzm = iZzi3;
                                            zzgoVar3 = this;
                                            i88 = 0;
                                            i90 = i42;
                                            i89 = i37;
                                            i91 = i14;
                                        } else {
                                            i90 = i42;
                                            i9 = i43;
                                            i93 = i36;
                                            unsafe = unsafe5;
                                            iZzm = iZzi3;
                                            i16 = i37;
                                            i15 = i34;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        zzdwVar6 = zzdwVar;
                                        i71 = i20;
                                        unsafe5 = unsafe3;
                                        i44 = i8;
                                        if (i17 == 2) {
                                            i41 = i19;
                                            if (i17 == 0) {
                                                int i1116 = zzdx.zza;
                                                zzgaVar5 = (zzga) zzfnVar;
                                                iZzi12 = zzdx.zzl(bArr2, i41, zzdwVar6);
                                                zzgaVar5.zzf(zzel.zzc(zzdwVar6.zzb));
                                                while (iZzi12 < i44) {
                                                    iZzi14 = zzdx.zzi(bArr2, iZzi12, zzdwVar6);
                                                    if (i71 == zzdwVar6.zza) {
                                                        iZzi12 = zzdx.zzl(bArr2, iZzi14, zzdwVar6);
                                                        zzgaVar5.zzf(zzel.zzc(zzdwVar6.zzb));
                                                    } else {
                                                        iZzi3 = iZzi12;
                                                    }
                                                }
                                                iZzi3 = iZzi12;
                                            }
                                            zzdwVar3 = zzdwVar6;
                                            i42 = i71;
                                            this = zzgoVar3;
                                            i43 = i9;
                                            iZzi3 = i41;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                        } else {
                                            int i1117 = zzdx.zza;
                                            zzgaVar6 = (zzga) zzfnVar;
                                            i41 = i19;
                                            iZzi3 = zzdx.zzi(bArr2, i41, zzdwVar6);
                                            i73 = zzdwVar6.zza + iZzi3;
                                            while (iZzi3 < i73) {
                                                iZzi3 = zzdx.zzl(bArr2, iZzi3, zzdwVar6);
                                                zzgaVar6.zzf(zzel.zzc(zzdwVar6.zzb));
                                            }
                                            if (iZzi3 != i73) {
                                                throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        zzdwVar3 = zzdwVar6;
                                        i42 = i71;
                                        this = zzgoVar3;
                                        i43 = i9;
                                        zzdwVar8 = zzdwVar3;
                                        if (iZzi3 != i41) {
                                            i87 = i43;
                                            i86 = i44;
                                            i93 = i36;
                                            unsafe6 = unsafe5;
                                            i92 = i34;
                                            bArr4 = bArr2;
                                            iZzm = iZzi3;
                                            zzgoVar3 = this;
                                            i88 = 0;
                                            i90 = i42;
                                            i89 = i37;
                                            i91 = i14;
                                        } else {
                                            i90 = i42;
                                            i9 = i43;
                                            i93 = i36;
                                            unsafe = unsafe5;
                                            iZzm = iZzi3;
                                            i16 = i37;
                                            i15 = i34;
                                        }
                                        break;
                                    default:
                                        if (i17 == 3) {
                                            i74 = (i20 & (-8)) | 4;
                                            zzgvVarZzv = zzgoVar3.zzv(i37);
                                            iZzc = zzdx.zzc(zzgvVarZzv, bArr, i19, i8, i74, zzdwVar);
                                            zzfnVar.add(zzdwVar.zzc);
                                            i75 = i8;
                                            while (iZzc < i75) {
                                                iZzi15 = zzdx.zzi(bArr2, iZzc, zzdwVar);
                                                if (i20 == zzdwVar.zza) {
                                                    unsafe5 = unsafe3;
                                                    i44 = i75;
                                                    iZzi3 = iZzc;
                                                    zzdwVar3 = zzdwVar;
                                                    i42 = i20;
                                                    i41 = i19;
                                                    this = zzgoVar3;
                                                    i43 = i9;
                                                    zzdwVar8 = zzdwVar3;
                                                    if (iZzi3 != i41) {
                                                        i87 = i43;
                                                        i86 = i44;
                                                        i93 = i36;
                                                        unsafe6 = unsafe5;
                                                        i92 = i34;
                                                        bArr4 = bArr2;
                                                        iZzm = iZzi3;
                                                        zzgoVar3 = this;
                                                        i88 = 0;
                                                        i90 = i42;
                                                        i89 = i37;
                                                        i91 = i14;
                                                    } else {
                                                        i90 = i42;
                                                        i9 = i43;
                                                        i93 = i36;
                                                        unsafe = unsafe5;
                                                        iZzm = iZzi3;
                                                        i16 = i37;
                                                        i15 = i34;
                                                    }
                                                } else {
                                                    iZzc = zzdx.zzc(zzgvVarZzv, bArr, iZzi15, i8, i74, zzdwVar);
                                                    zzfnVar.add(zzdwVar.zzc);
                                                    i75 = i75;
                                                    unsafe3 = unsafe3;
                                                }
                                                break;
                                            }
                                            unsafe5 = unsafe3;
                                            i44 = i75;
                                            iZzi3 = iZzc;
                                            zzdwVar3 = zzdwVar;
                                            i42 = i20;
                                            i41 = i19;
                                            this = zzgoVar3;
                                            i43 = i9;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                        } else {
                                            unsafe5 = unsafe3;
                                            i44 = i8;
                                            zzdwVar3 = zzdwVar;
                                            i42 = i20;
                                            i41 = i19;
                                            this = zzgoVar3;
                                            i43 = i9;
                                            iZzi3 = i41;
                                            zzdwVar8 = zzdwVar3;
                                            if (iZzi3 != i41) {
                                                i87 = i43;
                                                i86 = i44;
                                                i93 = i36;
                                                unsafe6 = unsafe5;
                                                i92 = i34;
                                                bArr4 = bArr2;
                                                iZzm = iZzi3;
                                                zzgoVar3 = this;
                                                i88 = 0;
                                                i90 = i42;
                                                i89 = i37;
                                                i91 = i14;
                                            } else {
                                                i90 = i42;
                                                i9 = i43;
                                                i93 = i36;
                                                unsafe = unsafe5;
                                                iZzm = iZzi3;
                                                i16 = i37;
                                                i15 = i34;
                                            }
                                        }
                                        break;
                                }
                            } else {
                                i38 = i20;
                                zzgoVar2 = zzgoVar3;
                                bArr2 = bArr2;
                                i39 = i9;
                                if (iZzr == 50) {
                                    j9 = iArr[i37 + 2] & 1048575;
                                    switch (iZzr) {
                                        case 51:
                                            i76 = i37;
                                            i77 = i19;
                                            i15 = i34;
                                            zzdwVar8 = zzdwVar;
                                            i9 = i39;
                                            i78 = i38;
                                            unsafe = unsafe3;
                                            if (i17 == 1) {
                                                iZzl2 = i77 + 8;
                                                unsafe.putObject(obj, j7, Double.valueOf(Double.longBitsToDouble(zzdx.zzo(bArr2, i77))));
                                                unsafe.putInt(obj, j9, i15);
                                                iZzm = iZzl2;
                                            } else {
                                                iZzm = i77;
                                            }
                                            if (iZzm != i77) {
                                                i86 = i8;
                                                bArr4 = bArr2;
                                                i87 = i9;
                                                unsafe6 = unsafe;
                                                i92 = i15;
                                                i91 = i14;
                                                i88 = 0;
                                                i89 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                                zzgoVar3 = this;
                                            } else {
                                                i16 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                            }
                                            break;
                                        case 52:
                                            i76 = i37;
                                            i77 = i19;
                                            i15 = i34;
                                            zzdwVar8 = zzdwVar;
                                            i9 = i39;
                                            i78 = i38;
                                            unsafe = unsafe3;
                                            if (i17 == 5) {
                                                iZzl2 = i77 + 4;
                                                unsafe.putObject(obj, j7, Float.valueOf(Float.intBitsToFloat(zzdx.zzb(bArr2, i77))));
                                                unsafe.putInt(obj, j9, i15);
                                                iZzm = iZzl2;
                                            } else {
                                                iZzm = i77;
                                            }
                                            if (iZzm != i77) {
                                                i86 = i8;
                                                bArr4 = bArr2;
                                                i87 = i9;
                                                unsafe6 = unsafe;
                                                i92 = i15;
                                                i91 = i14;
                                                i88 = 0;
                                                i89 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                                zzgoVar3 = this;
                                            } else {
                                                i16 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            i76 = i37;
                                            i77 = i19;
                                            i15 = i34;
                                            zzdwVar8 = zzdwVar;
                                            i9 = i39;
                                            i78 = i38;
                                            unsafe = unsafe3;
                                            if (i17 == 0) {
                                                iZzl2 = zzdx.zzl(bArr2, i77, zzdwVar8);
                                                unsafe.putObject(obj, j7, Long.valueOf(zzdwVar8.zzb));
                                                unsafe.putInt(obj, j9, i15);
                                                iZzm = iZzl2;
                                            } else {
                                                iZzm = i77;
                                            }
                                            if (iZzm != i77) {
                                                i86 = i8;
                                                bArr4 = bArr2;
                                                i87 = i9;
                                                unsafe6 = unsafe;
                                                i92 = i15;
                                                i91 = i14;
                                                i88 = 0;
                                                i89 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                                zzgoVar3 = this;
                                            } else {
                                                i16 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            i76 = i37;
                                            i77 = i19;
                                            i15 = i34;
                                            zzdwVar8 = zzdwVar;
                                            i9 = i39;
                                            i78 = i38;
                                            unsafe = unsafe3;
                                            if (i17 == 0) {
                                                iZzl2 = zzdx.zzi(bArr2, i77, zzdwVar8);
                                                unsafe.putObject(obj, j7, Integer.valueOf(zzdwVar8.zza));
                                                unsafe.putInt(obj, j9, i15);
                                                iZzm = iZzl2;
                                            } else {
                                                iZzm = i77;
                                            }
                                            if (iZzm != i77) {
                                                i86 = i8;
                                                bArr4 = bArr2;
                                                i87 = i9;
                                                unsafe6 = unsafe;
                                                i92 = i15;
                                                i91 = i14;
                                                i88 = 0;
                                                i89 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                                zzgoVar3 = this;
                                            } else {
                                                i16 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            i76 = i37;
                                            i77 = i19;
                                            i15 = i34;
                                            zzdwVar8 = zzdwVar;
                                            i9 = i39;
                                            i78 = i38;
                                            unsafe = unsafe3;
                                            if (i17 == 1) {
                                                iZzl2 = i77 + 8;
                                                unsafe.putObject(obj, j7, Long.valueOf(zzdx.zzo(bArr2, i77)));
                                                unsafe.putInt(obj, j9, i15);
                                                iZzm = iZzl2;
                                            } else {
                                                iZzm = i77;
                                            }
                                            if (iZzm != i77) {
                                                i86 = i8;
                                                bArr4 = bArr2;
                                                i87 = i9;
                                                unsafe6 = unsafe;
                                                i92 = i15;
                                                i91 = i14;
                                                i88 = 0;
                                                i89 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                                zzgoVar3 = this;
                                            } else {
                                                i16 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            i76 = i37;
                                            i77 = i19;
                                            i15 = i34;
                                            zzdwVar8 = zzdwVar;
                                            i9 = i39;
                                            i78 = i38;
                                            unsafe = unsafe3;
                                            if (i17 == 5) {
                                                iZzl2 = i77 + 4;
                                                unsafe.putObject(obj, j7, Integer.valueOf(zzdx.zzb(bArr2, i77)));
                                                unsafe.putInt(obj, j9, i15);
                                                iZzm = iZzl2;
                                            } else {
                                                iZzm = i77;
                                            }
                                            if (iZzm != i77) {
                                                i86 = i8;
                                                bArr4 = bArr2;
                                                i87 = i9;
                                                unsafe6 = unsafe;
                                                i92 = i15;
                                                i91 = i14;
                                                i88 = 0;
                                                i89 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                                zzgoVar3 = this;
                                            } else {
                                                i16 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                            }
                                            break;
                                        case 58:
                                            i76 = i37;
                                            i77 = i19;
                                            i15 = i34;
                                            zzdwVar8 = zzdwVar;
                                            i9 = i39;
                                            i78 = i38;
                                            unsafe = unsafe3;
                                            if (i17 == 0) {
                                                iZzl2 = zzdx.zzl(bArr2, i77, zzdwVar8);
                                                if (zzdwVar8.zzb != 0) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                unsafe.putObject(obj, j7, Boolean.valueOf(z10));
                                                unsafe.putInt(obj, j9, i15);
                                                iZzm = iZzl2;
                                            } else {
                                                iZzm = i77;
                                            }
                                            if (iZzm != i77) {
                                                i86 = i8;
                                                bArr4 = bArr2;
                                                i87 = i9;
                                                unsafe6 = unsafe;
                                                i92 = i15;
                                                i91 = i14;
                                                i88 = 0;
                                                i89 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                                zzgoVar3 = this;
                                            } else {
                                                i16 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                            }
                                            break;
                                        case 59:
                                            i76 = i37;
                                            i77 = i19;
                                            i15 = i34;
                                            zzdwVar8 = zzdwVar;
                                            i9 = i39;
                                            i78 = i38;
                                            unsafe = unsafe3;
                                            if (i17 == 2) {
                                                iZzi16 = zzdx.zzi(bArr2, i77, zzdwVar8);
                                                i79 = zzdwVar8.zza;
                                                if (i79 == 0) {
                                                    unsafe.putObject(obj, j7, "");
                                                } else {
                                                    i80 = iZzi16 + i79;
                                                    if ((i18 & 536870912) == 0) {
                                                    }
                                                    unsafe.putObject(obj, j7, new String(bArr2, iZzi16, i79, zzfo.zza));
                                                    iZzi16 = i80;
                                                }
                                                unsafe.putInt(obj, j9, i15);
                                                iZzm = iZzi16;
                                            } else {
                                                iZzm = i77;
                                            }
                                            if (iZzm != i77) {
                                                i86 = i8;
                                                bArr4 = bArr2;
                                                i87 = i9;
                                                unsafe6 = unsafe;
                                                i92 = i15;
                                                i91 = i14;
                                                i88 = 0;
                                                i89 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                                zzgoVar3 = this;
                                            } else {
                                                i16 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                            }
                                            break;
                                        case 60:
                                            i81 = i19;
                                            unsafe = unsafe3;
                                            if (i17 == 2) {
                                                Object objZzy3 = zzgoVar2.zzy(obj, i34, i37);
                                                zzgv zzgvVarZzv3 = zzgoVar2.zzv(i37);
                                                i78 = i38;
                                                i15 = i34;
                                                int iZzn4 = zzdx.zzn(objZzy3, zzgvVarZzv3, bArr, i81, i8, zzdwVar);
                                                zzgoVar2.zzG(obj, i15, i37, objZzy3);
                                                iZzm = iZzn4;
                                                i9 = i9;
                                                zzdwVar8 = zzdwVar;
                                                i76 = i37;
                                                i77 = i81;
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                            } else {
                                                i78 = i38;
                                                i15 = i34;
                                                zzdwVar8 = zzdwVar;
                                                i76 = i37;
                                                i77 = i81;
                                                iZzm = i77;
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                            }
                                            break;
                                        case 61:
                                            zzdwVar7 = zzdwVar;
                                            i82 = i37;
                                            i81 = i19;
                                            i83 = i34;
                                            i84 = i38;
                                            unsafe = unsafe3;
                                            if (i17 == 2) {
                                                iZza = zzdx.zza(bArr2, i81, zzdwVar7);
                                                unsafe.putObject(obj, j7, zzdwVar7.zzc);
                                                unsafe.putInt(obj, j9, i83);
                                                iZzm = iZza;
                                                zzdwVar8 = zzdwVar7;
                                                i78 = i84;
                                                i76 = i82;
                                                i15 = i83;
                                                i77 = i81;
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                            }
                                            zzdwVar8 = zzdwVar7;
                                            i78 = i84;
                                            i76 = i82;
                                            i15 = i83;
                                            i77 = i81;
                                            iZzm = i77;
                                            if (iZzm != i77) {
                                                i86 = i8;
                                                bArr4 = bArr2;
                                                i87 = i9;
                                                unsafe6 = unsafe;
                                                i92 = i15;
                                                i91 = i14;
                                                i88 = 0;
                                                i89 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                                zzgoVar3 = this;
                                            } else {
                                                i16 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                            }
                                            break;
                                        case 63:
                                            zzdwVar7 = zzdwVar;
                                            i82 = i37;
                                            i81 = i19;
                                            i83 = i34;
                                            i84 = i38;
                                            unsafe = unsafe3;
                                            if (i17 == 0) {
                                                iZza = zzdx.zzi(bArr2, i81, zzdwVar7);
                                                i85 = zzdwVar7.zza;
                                                zzflVarZzu2 = zzgoVar2.zzu(i82);
                                                if (zzflVarZzu2 != null) {
                                                    unsafe.putObject(obj, j7, Integer.valueOf(i85));
                                                    unsafe.putInt(obj, j9, i83);
                                                } else {
                                                    unsafe.putObject(obj, j7, Integer.valueOf(i85));
                                                    unsafe.putInt(obj, j9, i83);
                                                }
                                                iZzm = iZza;
                                                zzdwVar8 = zzdwVar7;
                                                i78 = i84;
                                                i76 = i82;
                                                i15 = i83;
                                                i77 = i81;
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                            }
                                            zzdwVar8 = zzdwVar7;
                                            i78 = i84;
                                            i76 = i82;
                                            i15 = i83;
                                            i77 = i81;
                                            iZzm = i77;
                                            if (iZzm != i77) {
                                                i86 = i8;
                                                bArr4 = bArr2;
                                                i87 = i9;
                                                unsafe6 = unsafe;
                                                i92 = i15;
                                                i91 = i14;
                                                i88 = 0;
                                                i89 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                                zzgoVar3 = this;
                                            } else {
                                                i16 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                            }
                                            break;
                                        case 66:
                                            zzdwVar7 = zzdwVar;
                                            i82 = i37;
                                            i81 = i19;
                                            i83 = i34;
                                            i84 = i38;
                                            unsafe = unsafe3;
                                            if (i17 == 0) {
                                                iZza = zzdx.zzi(bArr2, i81, zzdwVar7);
                                                unsafe.putObject(obj, j7, Integer.valueOf(zzel.zzb(zzdwVar7.zza)));
                                                unsafe.putInt(obj, j9, i83);
                                                iZzm = iZza;
                                                zzdwVar8 = zzdwVar7;
                                                i78 = i84;
                                                i76 = i82;
                                                i15 = i83;
                                                i77 = i81;
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                            }
                                            zzdwVar8 = zzdwVar7;
                                            i78 = i84;
                                            i76 = i82;
                                            i15 = i83;
                                            i77 = i81;
                                            iZzm = i77;
                                            if (iZzm != i77) {
                                                i86 = i8;
                                                bArr4 = bArr2;
                                                i87 = i9;
                                                unsafe6 = unsafe;
                                                i92 = i15;
                                                i91 = i14;
                                                i88 = 0;
                                                i89 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                                zzgoVar3 = this;
                                            } else {
                                                i16 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                            }
                                            break;
                                        case 67:
                                            zzdwVar7 = zzdwVar;
                                            i82 = i37;
                                            i83 = i34;
                                            i84 = i38;
                                            unsafe = unsafe3;
                                            if (i17 == 0) {
                                                i81 = i19;
                                                int iZzl6 = zzdx.zzl(bArr2, i81, zzdwVar7);
                                                unsafe.putObject(obj, j7, Long.valueOf(zzel.zzc(zzdwVar7.zzb)));
                                                unsafe.putInt(obj, j9, i83);
                                                iZzm = iZzl6;
                                                zzdwVar8 = zzdwVar7;
                                                i78 = i84;
                                                i76 = i82;
                                                i15 = i83;
                                                i77 = i81;
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                            } else {
                                                i9 = i9;
                                                zzdwVar8 = zzdwVar7;
                                                i78 = i84;
                                                i76 = i82;
                                                i77 = i19;
                                                i15 = i83;
                                                iZzm = i77;
                                                if (iZzm != i77) {
                                                    i86 = i8;
                                                    bArr4 = bArr2;
                                                    i87 = i9;
                                                    unsafe6 = unsafe;
                                                    i92 = i15;
                                                    i91 = i14;
                                                    i88 = 0;
                                                    i89 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                    zzgoVar3 = this;
                                                } else {
                                                    i16 = i76;
                                                    i93 = i36;
                                                    i90 = i78;
                                                }
                                            }
                                            break;
                                        case 68:
                                            if (i17 == 3) {
                                                break;
                                            } else {
                                                Object objZzy4 = zzgoVar2.zzy(obj, i34, i37);
                                                iZzm = zzdx.zzm(objZzy4, zzgoVar2.zzv(i37), bArr, i19, i8, (i38 & (-8)) | 4, zzdwVar);
                                                zzgoVar2.zzG(obj, i34, i37, objZzy4);
                                                zzdwVar8 = zzdwVar;
                                                i15 = i34;
                                                i76 = i37;
                                                i77 = i19;
                                                unsafe = unsafe3;
                                                i78 = i38;
                                                i9 = i39;
                                            }
                                            if (iZzm != i77) {
                                                i16 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                                break;
                                            } else {
                                                i86 = i8;
                                                bArr4 = bArr2;
                                                i87 = i9;
                                                unsafe6 = unsafe;
                                                i92 = i15;
                                                i91 = i14;
                                                i88 = 0;
                                                i89 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                                zzgoVar3 = this;
                                                break;
                                            }
                                        default:
                                            zzdwVar8 = zzdwVar;
                                            i76 = i37;
                                            i9 = i39;
                                            i77 = i19;
                                            i15 = i34;
                                            i78 = i38;
                                            unsafe = unsafe3;
                                            iZzm = i77;
                                            if (iZzm != i77) {
                                                i86 = i8;
                                                bArr4 = bArr2;
                                                i87 = i9;
                                                unsafe6 = unsafe;
                                                i92 = i15;
                                                i91 = i14;
                                                i88 = 0;
                                                i89 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                                zzgoVar3 = this;
                                            } else {
                                                i16 = i76;
                                                i93 = i36;
                                                i90 = i78;
                                            }
                                            break;
                                    }
                                } else {
                                    if (i17 == 2) {
                                        Object objZzw2 = zzgoVar2.zzw(i37);
                                        object = unsafe3.getObject(obj, j7);
                                        if (!((zzgf) object).zze()) {
                                            zzgf zzgfVarZzb2 = zzgf.zza().zzb();
                                            zzgg.zza(zzgfVarZzb2, object);
                                            unsafe3.putObject(obj, j7, zzgfVarZzb2);
                                        }
                                        throw null;
                                    }
                                    unsafe4 = unsafe3;
                                    zzdwVar8 = zzdwVar;
                                    i90 = i38;
                                    i9 = i39;
                                    i93 = i36;
                                    unsafe = unsafe4;
                                    i16 = i37;
                                    iZzm = i19;
                                    i15 = i34;
                                }
                            }
                        } else if (i17 == 2) {
                            zzfnVarZzd = (zzfn) unsafe3.getObject(obj, j7);
                            if (!zzfnVarZzd.zzc()) {
                                size = zzfnVarZzd.size();
                                if (size == 0) {
                                    i40 = 10;
                                } else {
                                    i40 = size + size;
                                }
                                zzfnVarZzd = zzfnVarZzd.zzd(i40);
                                unsafe3.putObject(obj, j7, zzfnVarZzd);
                            }
                            iZzm = zzdx.zze(zzgoVar3.zzv(i35), i20, bArr, i19, i8, zzfnVarZzd, zzdwVar);
                            i86 = i8;
                            i89 = i35;
                            i87 = i9;
                            unsafe6 = unsafe3;
                            i91 = i91;
                            i93 = i93;
                            i90 = i20;
                            i92 = i34;
                            zzdwVar8 = zzdwVar;
                            bArr4 = bArr;
                            i88 = 0;
                        } else {
                            i14 = i91;
                            i36 = i93;
                            i37 = i35;
                            unsafe4 = unsafe3;
                            i38 = i20;
                            bArr2 = bArr;
                            i39 = i9;
                            zzdwVar8 = zzdwVar;
                            i90 = i38;
                            i9 = i39;
                            i93 = i36;
                            unsafe = unsafe4;
                            i16 = i37;
                            iZzm = i19;
                            i15 = i34;
                        }
                    }
                } else {
                    i13 = i88;
                    unsafe = unsafe6;
                    i9 = i87;
                    i14 = i91;
                    i15 = i95;
                    bArr2 = bArr4;
                    i16 = i13;
                }
                if (i90 == i9) {
                }
                if (this.zzh) {
                    zzeuVar = zzdwVar8.zzd;
                    int i1118 = zzeu.zzb;
                    int i1119 = zzgs.zza;
                    if (zzeuVar != zzeu.zza) {
                        zzglVar = this.zzg;
                        int i121 = zzdx.zza;
                        if (zzeuVar.zzb(zzglVar, i15) == null) {
                            throw null;
                        }
                        iZzh = zzdx.zzh(i90, bArr, iZzm, i8, zzd(obj), zzdwVar);
                    } else {
                        iZzh = zzdx.zzh(i90, bArr, iZzm, i8, zzd(obj), zzdwVar);
                    }
                } else {
                    iZzh = zzdx.zzh(i90, bArr, iZzm, i8, zzd(obj), zzdwVar);
                }
                iZzm = iZzh;
                i86 = i8;
                zzdwVar8 = zzdwVar;
                i87 = i9;
                unsafe6 = unsafe;
                i92 = i15;
                i89 = i16;
                i91 = i14;
                i88 = i13;
                bArr4 = bArr2;
                zzgoVar3 = this;
            } else {
                zzgoVar = zzgoVar3;
                unsafe = unsafe6;
                i10 = i87;
            }
        }
        if (i93 != 1048575) {
            unsafe.putInt(obj, i93, i91);
        }
        for (int i122 = zzgoVar.zzj; i122 < zzgoVar.zzk; i122++) {
            int[] iArr2 = zzgoVar.zzi;
            int[] iArr3 = zzgoVar.zzc;
            int i123 = iArr2[i122];
            int i124 = iArr3[i123];
            Object objZzf = zzho.zzf(obj, zzgoVar.zzs(i123) & 1048575);
            if (objZzf != null && zzgoVar.zzu(i123) != null) {
                throw null;
            }
        }
        if (i10 == 0) {
            if (iZzm != i8) {
                throw new zzfq("Failed to parse the message.");
            }
        } else if (iZzm > i8 || i90 != i10) {
            throw new zzfq("Failed to parse the message.");
        }
        return iZzm;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final Object zze() {
        return ((zzfi) this.zzg).zzo();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final void zzf(Object obj) {
        if (zzL(obj)) {
            if (obj instanceof zzfi) {
                zzfi zzfiVar = (zzfi) obj;
                zzfiVar.zzx(Integer.MAX_VALUE);
                zzfiVar.zza = 0;
                zzfiVar.zzv();
            }
            int[] iArr = this.zzc;
            for (int i7 = 0; i7 < iArr.length; i7 += 3) {
                int iZzs = zzs(i7);
                int i8 = 1048575 & iZzs;
                int iZzr = zzr(iZzs);
                long j7 = i8;
                if (iZzr != 9) {
                    if (iZzr != 60 && iZzr != 68) {
                        switch (iZzr) {
                            case 17:
                                if (zzI(obj, i7)) {
                                    zzv(i7).zzf(zzb.getObject(obj, j7));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zzfn) zzho.zzf(obj, j7)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j7);
                                if (object != null) {
                                    ((zzgf) object).zzc();
                                    unsafe.putObject(obj, j7, object);
                                }
                                break;
                        }
                    } else if (zzM(obj, iArr[i7], i7)) {
                        zzv(i7).zzf(zzb.getObject(obj, j7));
                    }
                } else if (zzI(obj, i7)) {
                    zzv(i7).zzf(zzb.getObject(obj, j7));
                }
            }
            this.zzl.zzb(obj);
            if (this.zzh) {
                this.zzm.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final void zzg(Object obj, Object obj2) {
        zzA(obj);
        obj2.getClass();
        int i7 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i7 >= iArr.length) {
                zzgx.zzp(this.zzl, obj, obj2);
                if (this.zzh) {
                    zzgx.zzo(this.zzm, obj, obj2);
                    return;
                }
                return;
            }
            int iZzs = zzs(i7);
            int i8 = 1048575 & iZzs;
            int iZzr = zzr(iZzs);
            int i9 = iArr[i7];
            long j7 = i8;
            switch (iZzr) {
                case 0:
                    if (zzI(obj2, i7)) {
                        zzho.zzo(obj, j7, zzho.zza(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 1:
                    if (zzI(obj2, i7)) {
                        zzho.zzp(obj, j7, zzho.zzb(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 2:
                    if (zzI(obj2, i7)) {
                        zzho.zzr(obj, j7, zzho.zzd(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 3:
                    if (zzI(obj2, i7)) {
                        zzho.zzr(obj, j7, zzho.zzd(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 4:
                    if (zzI(obj2, i7)) {
                        zzho.zzq(obj, j7, zzho.zzc(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 5:
                    if (zzI(obj2, i7)) {
                        zzho.zzr(obj, j7, zzho.zzd(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 6:
                    if (zzI(obj2, i7)) {
                        zzho.zzq(obj, j7, zzho.zzc(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 7:
                    if (zzI(obj2, i7)) {
                        zzho.zzm(obj, j7, zzho.zzw(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 8:
                    if (zzI(obj2, i7)) {
                        zzho.zzs(obj, j7, zzho.zzf(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 9:
                    zzB(obj, obj2, i7);
                    break;
                case 10:
                    if (zzI(obj2, i7)) {
                        zzho.zzs(obj, j7, zzho.zzf(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 11:
                    if (zzI(obj2, i7)) {
                        zzho.zzq(obj, j7, zzho.zzc(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 12:
                    if (zzI(obj2, i7)) {
                        zzho.zzq(obj, j7, zzho.zzc(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 13:
                    if (zzI(obj2, i7)) {
                        zzho.zzq(obj, j7, zzho.zzc(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 14:
                    if (zzI(obj2, i7)) {
                        zzho.zzr(obj, j7, zzho.zzd(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 15:
                    if (zzI(obj2, i7)) {
                        zzho.zzq(obj, j7, zzho.zzc(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 16:
                    if (zzI(obj2, i7)) {
                        zzho.zzr(obj, j7, zzho.zzd(obj2, j7));
                        zzD(obj, i7);
                    }
                    break;
                case 17:
                    zzB(obj, obj2, i7);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzfn zzfnVarZzd = (zzfn) zzho.zzf(obj, j7);
                    zzfn zzfnVar = (zzfn) zzho.zzf(obj2, j7);
                    int size = zzfnVarZzd.size();
                    int size2 = zzfnVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzfnVarZzd.zzc()) {
                            zzfnVarZzd = zzfnVarZzd.zzd(size2 + size);
                        }
                        zzfnVarZzd.addAll(zzfnVar);
                    }
                    if (size > 0) {
                        zzfnVar = zzfnVarZzd;
                    }
                    zzho.zzs(obj, j7, zzfnVar);
                    break;
                case 50:
                    int i10 = zzgx.zza;
                    zzho.zzs(obj, j7, zzgg.zza(zzho.zzf(obj, j7), zzho.zzf(obj2, j7)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzM(obj2, i9, i7)) {
                        zzho.zzs(obj, j7, zzho.zzf(obj2, j7));
                        zzE(obj, i9, i7);
                    }
                    break;
                case 60:
                    zzC(obj, obj2, i7);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzM(obj2, i9, i7)) {
                        zzho.zzs(obj, j7, zzho.zzf(obj2, j7));
                        zzE(obj, i9, i7);
                    }
                    break;
                case 68:
                    zzC(obj, obj2, i7);
                    break;
            }
            i7 += 3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final void zzh(Object obj, byte[] bArr, int i7, int i8, zzdw zzdwVar) throws IOException {
        zzc(obj, bArr, i7, i8, 0, zzdwVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final void zzi(Object obj, zzhu zzhuVar) throws IOException {
        Map.Entry entry;
        int i7;
        int i8;
        int i9;
        int[] iArr;
        if (this.zzh) {
            zzez zzezVar = ((zzff) obj).zzb;
            if (zzezVar.zza.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) zzezVar.zzf().next();
            }
        } else {
            entry = null;
        }
        int[] iArr2 = this.zzc;
        Unsafe unsafe = zzb;
        int i10 = 1048575;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        while (i13 < iArr2.length) {
            int iZzs = zzs(i13);
            int iZzr = zzr(iZzs);
            int i14 = iArr2[i13];
            if (iZzr <= 17) {
                int i15 = iArr2[i13 + 2];
                int i16 = i15 & i10;
                if (i16 != i11) {
                    i12 = i16 == i10 ? 0 : unsafe.getInt(obj, i16);
                    i11 = i16;
                }
                i7 = i11;
                i8 = i12;
                i9 = 1 << (i15 >>> 20);
            } else {
                i7 = i11;
                i8 = i12;
                i9 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j7 = iZzs & i10;
            switch (iZzr) {
                case 0:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzf(i14, zzho.zza(obj, j7));
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 1:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzo(i14, zzho.zzb(obj, j7));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 2:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzt(i14, unsafe.getLong(obj, j7));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 3:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzK(i14, unsafe.getLong(obj, j7));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 4:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzr(i14, unsafe.getInt(obj, j7));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 5:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzm(i14, unsafe.getLong(obj, j7));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 6:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzk(i14, unsafe.getInt(obj, j7));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 7:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzb(i14, zzho.zzw(obj, j7));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 8:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzO(i14, unsafe.getObject(obj, j7), zzhuVar);
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 9:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzv(i14, unsafe.getObject(obj, j7), zzv(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 10:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzd(i14, (zzei) unsafe.getObject(obj, j7));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 11:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzI(i14, unsafe.getInt(obj, j7));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 12:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzi(i14, unsafe.getInt(obj, j7));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 13:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzx(i14, unsafe.getInt(obj, j7));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 14:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzz(i14, unsafe.getLong(obj, j7));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 15:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzB(i14, unsafe.getInt(obj, j7));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 16:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzD(i14, unsafe.getLong(obj, j7));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 17:
                    iArr = iArr2;
                    if (zzJ(obj, i13, i7, i8, i9)) {
                        zzhuVar.zzq(i14, unsafe.getObject(obj, j7), zzv(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = i7;
                    i12 = i8;
                    iArr2 = iArr;
                    i10 = 1048575;
                    break;
                case 18:
                    zzgx.zzr(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, false);
                    break;
                case 19:
                    zzgx.zzv(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, false);
                    break;
                case 20:
                    zzgx.zzx(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, false);
                    break;
                case 21:
                    zzgx.zzD(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, false);
                    break;
                case 22:
                    zzgx.zzw(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, false);
                    break;
                case 23:
                    zzgx.zzu(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, false);
                    break;
                case 24:
                    zzgx.zzt(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, false);
                    break;
                case 25:
                    zzgx.zzq(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, false);
                    break;
                case 26:
                    int i17 = iArr2[i13];
                    List list = (List) unsafe.getObject(obj, j7);
                    int i18 = zzgx.zza;
                    if (list != null && !list.isEmpty()) {
                        zzhuVar.zzH(i17, list);
                    }
                    break;
                case 27:
                    int i19 = iArr2[i13];
                    List list2 = (List) unsafe.getObject(obj, j7);
                    zzgv zzgvVarZzv = zzv(i13);
                    int i20 = zzgx.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i21 = 0; i21 < list2.size(); i21++) {
                            ((zzeq) zzhuVar).zzv(i19, list2.get(i21), zzgvVarZzv);
                        }
                    }
                    break;
                case 28:
                    int i22 = iArr2[i13];
                    List list3 = (List) unsafe.getObject(obj, j7);
                    int i23 = zzgx.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzhuVar.zze(i22, list3);
                    }
                    break;
                case 29:
                    zzgx.zzC(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, false);
                    break;
                case 30:
                    zzgx.zzs(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, false);
                    break;
                case 31:
                    zzgx.zzy(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, false);
                    break;
                case 32:
                    zzgx.zzz(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, false);
                    break;
                case 33:
                    zzgx.zzA(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, false);
                    break;
                case 34:
                    zzgx.zzB(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, false);
                    break;
                case 35:
                    zzgx.zzr(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, true);
                    break;
                case 36:
                    zzgx.zzv(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, true);
                    break;
                case 37:
                    zzgx.zzx(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, true);
                    break;
                case 38:
                    zzgx.zzD(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, true);
                    break;
                case 39:
                    zzgx.zzw(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, true);
                    break;
                case 40:
                    zzgx.zzu(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, true);
                    break;
                case 41:
                    zzgx.zzt(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, true);
                    break;
                case 42:
                    zzgx.zzq(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, true);
                    break;
                case 43:
                    zzgx.zzC(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, true);
                    break;
                case 44:
                    zzgx.zzs(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, true);
                    break;
                case 45:
                    zzgx.zzy(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, true);
                    break;
                case 46:
                    zzgx.zzz(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, true);
                    break;
                case 47:
                    zzgx.zzA(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, true);
                    break;
                case 48:
                    zzgx.zzB(iArr2[i13], (List) unsafe.getObject(obj, j7), zzhuVar, true);
                    break;
                case 49:
                    int i24 = iArr2[i13];
                    List list4 = (List) unsafe.getObject(obj, j7);
                    zzgv zzgvVarZzv2 = zzv(i13);
                    int i25 = zzgx.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i26 = 0; i26 < list4.size(); i26++) {
                            ((zzeq) zzhuVar).zzq(i24, list4.get(i26), zzgvVarZzv2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j7) != null) {
                        throw null;
                    }
                    break;
                case 51:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzf(i14, zzm(obj, j7));
                    }
                    break;
                case 52:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzo(i14, zzn(obj, j7));
                    }
                    break;
                case 53:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzt(i14, zzt(obj, j7));
                    }
                    break;
                case 54:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzK(i14, zzt(obj, j7));
                    }
                    break;
                case 55:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzr(i14, zzo(obj, j7));
                    }
                    break;
                case 56:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzm(i14, zzt(obj, j7));
                    }
                    break;
                case 57:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzk(i14, zzo(obj, j7));
                    }
                    break;
                case 58:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzb(i14, zzN(obj, j7));
                    }
                    break;
                case 59:
                    if (zzM(obj, i14, i13)) {
                        zzO(i14, unsafe.getObject(obj, j7), zzhuVar);
                    }
                    break;
                case 60:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzv(i14, unsafe.getObject(obj, j7), zzv(i13));
                    }
                    break;
                case 61:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzd(i14, (zzei) unsafe.getObject(obj, j7));
                    }
                    break;
                case 62:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzI(i14, zzo(obj, j7));
                    }
                    break;
                case 63:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzi(i14, zzo(obj, j7));
                    }
                    break;
                case 64:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzx(i14, zzo(obj, j7));
                    }
                    break;
                case 65:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzz(i14, zzt(obj, j7));
                    }
                    break;
                case 66:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzB(i14, zzo(obj, j7));
                    }
                    break;
                case 67:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzD(i14, zzt(obj, j7));
                    }
                    break;
                case 68:
                    if (zzM(obj, i14, i13)) {
                        zzhuVar.zzq(i14, unsafe.getObject(obj, j7), zzv(i13));
                    }
                    break;
            }
            iArr = iArr2;
            i13 += 3;
            i11 = i7;
            i12 = i8;
            iArr2 = iArr;
            i10 = 1048575;
        }
        if (entry != null) {
            throw null;
        }
        ((zzfi) obj).zzc.zzl(zzhuVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final boolean zzj(Object obj, Object obj2) {
        boolean zZzE;
        for (int i7 = 0; i7 < this.zzc.length; i7 += 3) {
            int iZzs = zzs(i7);
            long j7 = iZzs & 1048575;
            switch (zzr(iZzs)) {
                case 0:
                    if (!zzH(obj, obj2, i7) || Double.doubleToLongBits(zzho.zza(obj, j7)) != Double.doubleToLongBits(zzho.zza(obj2, j7))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzH(obj, obj2, i7) || Float.floatToIntBits(zzho.zzb(obj, j7)) != Float.floatToIntBits(zzho.zzb(obj2, j7))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzH(obj, obj2, i7) || zzho.zzd(obj, j7) != zzho.zzd(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzH(obj, obj2, i7) || zzho.zzd(obj, j7) != zzho.zzd(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzH(obj, obj2, i7) || zzho.zzc(obj, j7) != zzho.zzc(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzH(obj, obj2, i7) || zzho.zzd(obj, j7) != zzho.zzd(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzH(obj, obj2, i7) || zzho.zzc(obj, j7) != zzho.zzc(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzH(obj, obj2, i7) || zzho.zzw(obj, j7) != zzho.zzw(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzH(obj, obj2, i7) || !zzgx.zzE(zzho.zzf(obj, j7), zzho.zzf(obj2, j7))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzH(obj, obj2, i7) || !zzgx.zzE(zzho.zzf(obj, j7), zzho.zzf(obj2, j7))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzH(obj, obj2, i7) || !zzgx.zzE(zzho.zzf(obj, j7), zzho.zzf(obj2, j7))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzH(obj, obj2, i7) || zzho.zzc(obj, j7) != zzho.zzc(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzH(obj, obj2, i7) || zzho.zzc(obj, j7) != zzho.zzc(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzH(obj, obj2, i7) || zzho.zzc(obj, j7) != zzho.zzc(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzH(obj, obj2, i7) || zzho.zzd(obj, j7) != zzho.zzd(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzH(obj, obj2, i7) || zzho.zzc(obj, j7) != zzho.zzc(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzH(obj, obj2, i7) || zzho.zzd(obj, j7) != zzho.zzd(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzH(obj, obj2, i7) || !zzgx.zzE(zzho.zzf(obj, j7), zzho.zzf(obj2, j7))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzE = zzgx.zzE(zzho.zzf(obj, j7), zzho.zzf(obj2, j7));
                    break;
                case 50:
                    zZzE = zzgx.zzE(zzho.zzf(obj, j7), zzho.zzf(obj2, j7));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzp = zzp(i7) & 1048575;
                    if (zzho.zzc(obj, jZzp) != zzho.zzc(obj2, jZzp) || !zzgx.zzE(zzho.zzf(obj, j7), zzho.zzf(obj2, j7))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzE) {
                return false;
            }
        }
        if (!((zzfi) obj).zzc.equals(((zzfi) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzff) obj).zzb.equals(((zzff) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0099  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00be A[LOOP:1: B:45:0x00ad->B:50:0x00be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00db A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.zzgv
    public final boolean zzk(Object obj) {
        int i7;
        int i8;
        List list;
        zzgv zzgvVarZzv;
        int i9;
        int i10 = 0;
        int i11 = 0;
        int i12 = 1048575;
        while (i11 < this.zzj) {
            int[] iArr = this.zzi;
            int[] iArr2 = this.zzc;
            int i13 = iArr[i11];
            int i14 = iArr2[i13];
            int iZzs = zzs(i13);
            int i15 = iArr2[i13 + 2];
            int i16 = i15 & 1048575;
            int i17 = 1 << (i15 >>> 20);
            if (i16 != i12) {
                if (i16 != 1048575) {
                    i10 = zzb.getInt(obj, i16);
                }
                i8 = i10;
                i7 = i16;
            } else {
                i7 = i12;
                i8 = i10;
            }
            if ((268435456 & iZzs) != 0 && !zzJ(obj, i13, i7, i8, i17)) {
                return false;
            }
            int iZzr = zzr(iZzs);
            if (iZzr == 9 || iZzr == 17) {
                if (zzJ(obj, i13, i7, i8, i17) && !zzK(obj, iZzs, zzv(i13))) {
                    return false;
                }
            } else if (iZzr == 27) {
                list = (List) zzho.zzf(obj, iZzs & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgvVarZzv = zzv(i13);
                    for (i9 = 0; i9 < list.size(); i9++) {
                        if (!zzgvVarZzv.zzk(list.get(i9))) {
                            return false;
                        }
                    }
                }
            } else if (iZzr == 60 || iZzr == 68) {
                if (zzM(obj, i14, i13) && !zzK(obj, iZzs, zzv(i13))) {
                    return false;
                }
            } else if (iZzr == 49) {
                list = (List) zzho.zzf(obj, iZzs & 1048575);
                if (list.isEmpty()) {
                    zzgvVarZzv = zzv(i13);
                    while (i9 < list.size()) {
                        if (!zzgvVarZzv.zzk(list.get(i9))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzr == 50 && !((zzgf) zzho.zzf(obj, iZzs & 1048575)).isEmpty()) {
                throw null;
            }
            i11++;
            i12 = i7;
            i10 = i8;
        }
        return !this.zzh || ((zzff) obj).zzb.zzi();
    }
}
