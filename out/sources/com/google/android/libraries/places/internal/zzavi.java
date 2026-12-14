package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzavi<T> implements zzavt<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzawx.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzavf zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzaut zzm;
    private final zzawn zzn;
    private final zzatg zzo;
    private final zzavl zzp;
    private final zzava zzq;

    private zzavi(int[] iArr, Object[] objArr, int i7, int i8, zzavf zzavfVar, int i9, boolean z6, int[] iArr2, int i10, int i11, zzavl zzavlVar, zzaut zzautVar, zzawn zzawnVar, zzatg zzatgVar, zzava zzavaVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i7;
        this.zzf = i8;
        this.zzi = zzavfVar instanceof zzatu;
        boolean z7 = false;
        if (zzatgVar != null && zzatgVar.zzi(zzavfVar)) {
            z7 = true;
        }
        this.zzh = z7;
        this.zzj = iArr2;
        this.zzk = i10;
        this.zzl = i11;
        this.zzp = zzavlVar;
        this.zzm = zzautVar;
        this.zzn = zzawnVar;
        this.zzo = zzatgVar;
        this.zzg = zzavfVar;
        this.zzq = zzavaVar;
    }

    private final void zzA(Object obj, Object obj2, int i7) {
        int i8 = this.zzc[i7];
        if (zzM(obj2, i8, i7)) {
            int iZzp = zzp(i7) & 1048575;
            Unsafe unsafe = zzb;
            long j7 = iZzp;
            Object object = unsafe.getObject(obj2, j7);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i7] + " is present but null: " + obj2.toString());
            }
            zzavt zzavtVarZzs = zzs(i7);
            if (!zzM(obj, i8, i7)) {
                if (zzL(object)) {
                    Object objZzc = zzavtVarZzs.zzc();
                    zzavtVarZzs.zze(objZzc, object);
                    unsafe.putObject(obj, j7, objZzc);
                } else {
                    unsafe.putObject(obj, j7, object);
                }
                zzD(obj, i8, i7);
                return;
            }
            Object object2 = unsafe.getObject(obj, j7);
            if (!zzL(object2)) {
                Object objZzc2 = zzavtVarZzs.zzc();
                zzavtVarZzs.zze(objZzc2, object2);
                unsafe.putObject(obj, j7, objZzc2);
                object2 = objZzc2;
            }
            zzavtVarZzs.zze(object2, object);
        }
    }

    private final void zzB(Object obj, int i7, zzavs zzavsVar) throws IOException {
        long j7 = i7 & 1048575;
        if (zzH(i7)) {
            zzawx.zzs(obj, j7, zzavsVar.zzs());
        } else if (this.zzi) {
            zzawx.zzs(obj, j7, zzavsVar.zzr());
        } else {
            zzawx.zzs(obj, j7, zzavsVar.zzp());
        }
    }

    private final void zzC(Object obj, int i7) {
        int iZzn = zzn(i7);
        long j7 = 1048575 & iZzn;
        if (j7 == 1048575) {
            return;
        }
        zzawx.zzq(obj, j7, (1 << (iZzn >>> 20)) | zzawx.zzc(obj, j7));
    }

    private final void zzD(Object obj, int i7, int i8) {
        zzawx.zzq(obj, zzn(i8) & 1048575, i7);
    }

    private final void zzE(Object obj, int i7, Object obj2) {
        zzb.putObject(obj, zzp(i7) & 1048575, obj2);
        zzC(obj, i7);
    }

    private final void zzF(Object obj, int i7, int i8, Object obj2) {
        zzb.putObject(obj, zzp(i8) & 1048575, obj2);
        zzD(obj, i7, i8);
    }

    private final boolean zzG(Object obj, Object obj2, int i7) {
        return zzI(obj, i7) == zzI(obj2, i7);
    }

    private static boolean zzH(int i7) {
        return (i7 & 536870912) != 0;
    }

    private final boolean zzI(Object obj, int i7) {
        int iZzn = zzn(i7);
        long j7 = iZzn & 1048575;
        if (j7 != 1048575) {
            return (zzawx.zzc(obj, j7) & (1 << (iZzn >>> 20))) != 0;
        }
        int iZzp = zzp(i7);
        long j8 = iZzp & 1048575;
        switch (zzo(iZzp)) {
            case 0:
                return Double.doubleToRawLongBits(zzawx.zza(obj, j8)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzawx.zzb(obj, j8)) != 0;
            case 2:
                return zzawx.zzd(obj, j8) != 0;
            case 3:
                return zzawx.zzd(obj, j8) != 0;
            case 4:
                return zzawx.zzc(obj, j8) != 0;
            case 5:
                return zzawx.zzd(obj, j8) != 0;
            case 6:
                return zzawx.zzc(obj, j8) != 0;
            case 7:
                return zzawx.zzw(obj, j8);
            case 8:
                Object objZzf = zzawx.zzf(obj, j8);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzask) {
                    return !zzask.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzawx.zzf(obj, j8) != null;
            case 10:
                return !zzask.zzb.equals(zzawx.zzf(obj, j8));
            case 11:
                return zzawx.zzc(obj, j8) != 0;
            case 12:
                return zzawx.zzc(obj, j8) != 0;
            case 13:
                return zzawx.zzc(obj, j8) != 0;
            case 14:
                return zzawx.zzd(obj, j8) != 0;
            case 15:
                return zzawx.zzc(obj, j8) != 0;
            case 16:
                return zzawx.zzd(obj, j8) != 0;
            case 17:
                return zzawx.zzf(obj, j8) != null;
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

    private static boolean zzK(Object obj, int i7, zzavt zzavtVar) {
        return zzavtVar.zzh(zzawx.zzf(obj, i7 & 1048575));
    }

    private static boolean zzL(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzatu) {
            return ((zzatu) obj).zzaH();
        }
        return true;
    }

    private final boolean zzM(Object obj, int i7, int i8) {
        return zzawx.zzc(obj, (long) (zzn(i8) & 1048575)) == i7;
    }

    private static boolean zzN(Object obj, long j7) {
        return ((Boolean) zzawx.zzf(obj, j7)).booleanValue();
    }

    private static final void zzO(int i7, Object obj, zzasy zzasyVar) throws IOException {
        if (obj instanceof String) {
            zzasyVar.zzG(i7, (String) obj);
        } else {
            zzasyVar.zzd(i7, (zzask) obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0266  */
    /* JADX WARN: Code duplicated, block: B:127:0x026b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0281  */
    /* JADX WARN: Code duplicated, block: B:131:0x0284  */
    static zzavi zzi(Class cls, zzavc zzavcVar, zzavl zzavlVar, zzaut zzautVar, zzawn zzawnVar, zzatg zzatgVar, zzava zzavaVar) {
        int i7;
        int iCharAt;
        int iCharAt2;
        int i8;
        int[] iArr;
        int i9;
        int i10;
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
        int iObjectFieldOffset;
        int i23;
        int i24;
        int i25;
        int iObjectFieldOffset2;
        Field fieldZzx;
        char cCharAt9;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Object obj;
        Field fieldZzx2;
        int i31;
        Object obj2;
        Field fieldZzx3;
        int i32;
        char cCharAt10;
        int i33;
        char cCharAt11;
        int i34;
        char cCharAt12;
        int i35;
        char cCharAt13;
        if (!(zzavcVar instanceof zzavr)) {
            throw null;
        }
        zzavr zzavrVar = (zzavr) zzavcVar;
        String strZzd = zzavrVar.zzd();
        int length = strZzd.length();
        char c7 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i36 = 1;
            while (true) {
                i7 = i36 + 1;
                if (strZzd.charAt(i36) < 55296) {
                    break;
                }
                i36 = i7;
            }
        } else {
            i7 = 1;
        }
        int i37 = i7 + 1;
        int iCharAt3 = strZzd.charAt(i7);
        if (iCharAt3 >= 55296) {
            int i38 = iCharAt3 & 8191;
            int i39 = 13;
            while (true) {
                i35 = i37 + 1;
                cCharAt13 = strZzd.charAt(i37);
                if (cCharAt13 < 55296) {
                    break;
                }
                i38 |= (cCharAt13 & 8191) << i39;
                i39 += 13;
                i37 = i35;
            }
            iCharAt3 = i38 | (cCharAt13 << i39);
            i37 = i35;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i9 = 0;
            i12 = 0;
            i8 = 0;
            i10 = 0;
            iArr = zza;
            i11 = 0;
        } else {
            int i40 = i37 + 1;
            int iCharAt4 = strZzd.charAt(i37);
            if (iCharAt4 >= 55296) {
                int i41 = iCharAt4 & 8191;
                int i42 = 13;
                while (true) {
                    i20 = i40 + 1;
                    cCharAt8 = strZzd.charAt(i40);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt8 & 8191) << i42;
                    i42 += 13;
                    i40 = i20;
                }
                iCharAt4 = i41 | (cCharAt8 << i42);
                i40 = i20;
            }
            int i43 = i40 + 1;
            int iCharAt5 = strZzd.charAt(i40);
            if (iCharAt5 >= 55296) {
                int i44 = iCharAt5 & 8191;
                int i45 = 13;
                while (true) {
                    i19 = i43 + 1;
                    cCharAt7 = strZzd.charAt(i43);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt7 & 8191) << i45;
                    i45 += 13;
                    i43 = i19;
                }
                iCharAt5 = i44 | (cCharAt7 << i45);
                i43 = i19;
            }
            int i46 = i43 + 1;
            int iCharAt6 = strZzd.charAt(i43);
            if (iCharAt6 >= 55296) {
                int i47 = iCharAt6 & 8191;
                int i48 = 13;
                while (true) {
                    i18 = i46 + 1;
                    cCharAt6 = strZzd.charAt(i46);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt6 & 8191) << i48;
                    i48 += 13;
                    i46 = i18;
                }
                iCharAt6 = i47 | (cCharAt6 << i48);
                i46 = i18;
            }
            int i49 = i46 + 1;
            int iCharAt7 = strZzd.charAt(i46);
            if (iCharAt7 >= 55296) {
                int i50 = iCharAt7 & 8191;
                int i51 = 13;
                while (true) {
                    i17 = i49 + 1;
                    cCharAt5 = strZzd.charAt(i49);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt5 & 8191) << i51;
                    i51 += 13;
                    i49 = i17;
                }
                iCharAt7 = i50 | (cCharAt5 << i51);
                i49 = i17;
            }
            int i52 = i49 + 1;
            iCharAt = strZzd.charAt(i49);
            if (iCharAt >= 55296) {
                int i53 = iCharAt & 8191;
                int i54 = 13;
                while (true) {
                    i16 = i52 + 1;
                    cCharAt4 = strZzd.charAt(i52);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt4 & 8191) << i54;
                    i54 += 13;
                    i52 = i16;
                }
                iCharAt = i53 | (cCharAt4 << i54);
                i52 = i16;
            }
            int i55 = i52 + 1;
            iCharAt2 = strZzd.charAt(i52);
            if (iCharAt2 >= 55296) {
                int i56 = iCharAt2 & 8191;
                int i57 = 13;
                while (true) {
                    i15 = i55 + 1;
                    cCharAt3 = strZzd.charAt(i55);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt3 & 8191) << i57;
                    i57 += 13;
                    i55 = i15;
                }
                iCharAt2 = i56 | (cCharAt3 << i57);
                i55 = i15;
            }
            int i58 = i55 + 1;
            int iCharAt8 = strZzd.charAt(i55);
            if (iCharAt8 >= 55296) {
                int i59 = iCharAt8 & 8191;
                int i60 = 13;
                while (true) {
                    i14 = i58 + 1;
                    cCharAt2 = strZzd.charAt(i58);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt2 & 8191) << i60;
                    i60 += 13;
                    i58 = i14;
                }
                iCharAt8 = i59 | (cCharAt2 << i60);
                i58 = i14;
            }
            int i61 = i58 + 1;
            int iCharAt9 = strZzd.charAt(i58);
            if (iCharAt9 >= 55296) {
                int i62 = iCharAt9 & 8191;
                int i63 = 13;
                while (true) {
                    i13 = i61 + 1;
                    cCharAt = strZzd.charAt(i61);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i62 |= (cCharAt & 8191) << i63;
                    i63 += 13;
                    i61 = i13;
                }
                iCharAt9 = i62 | (cCharAt << i63);
                i61 = i13;
            }
            i8 = iCharAt4 + iCharAt4 + iCharAt5;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i9 = iCharAt6;
            i10 = iCharAt9;
            i11 = iCharAt4;
            i12 = iCharAt7;
            i37 = i61;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzavrVar.zze();
        Class<?> cls2 = zzavrVar.zza().getClass();
        int i64 = i10 + iCharAt2;
        int i65 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i65];
        int i66 = 0;
        int i67 = 0;
        int i68 = i10;
        int i69 = i64;
        while (i37 < length) {
            int i70 = i37 + 1;
            int iCharAt10 = strZzd.charAt(i37);
            if (iCharAt10 >= c7) {
                int i71 = iCharAt10 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i34 = i72 + 1;
                    cCharAt12 = strZzd.charAt(i72);
                    if (cCharAt12 < c7) {
                        break;
                    }
                    i71 |= (cCharAt12 & 8191) << i73;
                    i73 += 13;
                    i72 = i34;
                }
                iCharAt10 = i71 | (cCharAt12 << i73);
                i21 = i34;
            } else {
                i21 = i70;
            }
            int i74 = i21 + 1;
            int iCharAt11 = strZzd.charAt(i21);
            if (iCharAt11 >= c7) {
                int i75 = iCharAt11 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i33 = i76 + 1;
                    cCharAt11 = strZzd.charAt(i76);
                    if (cCharAt11 < c7) {
                        break;
                    }
                    i75 |= (cCharAt11 & 8191) << i77;
                    i77 += 13;
                    i76 = i33;
                }
                iCharAt11 = i75 | (cCharAt11 << i77);
                i22 = i33;
            } else {
                i22 = i74;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i78 = iCharAt11 & 255;
            int i79 = iCharAt11 & 2048;
            int i80 = length;
            if (i78 >= 51) {
                int i81 = i22 + 1;
                int iCharAt12 = strZzd.charAt(i22);
                char c8 = 55296;
                if (iCharAt12 >= 55296) {
                    int i82 = 13;
                    int i83 = iCharAt12 & 8191;
                    int i84 = i81;
                    while (true) {
                        i32 = i84 + 1;
                        cCharAt10 = strZzd.charAt(i84);
                        if (cCharAt10 < c8) {
                            break;
                        }
                        i83 |= (cCharAt10 & 8191) << i82;
                        i82 += 13;
                        i84 = i32;
                        c8 = 55296;
                    }
                    iCharAt12 = i83 | (cCharAt10 << i82);
                    i28 = i32;
                } else {
                    i28 = i81;
                }
                int i85 = i28;
                int i86 = i78 - 51;
                if (i86 == 9 || i86 == 17) {
                    i29 = i8 + 1;
                    int i87 = i67 / 3;
                    objArr[i87 + i87 + 1] = objArrZze[i8];
                } else {
                    if (i86 == 12) {
                        if (zzavrVar.zzc() == 1 || i79 != 0) {
                            i29 = i8 + 1;
                            int i88 = i67 / 3;
                            objArr[i88 + i88 + 1] = objArrZze[i8];
                        } else {
                            i79 = 0;
                        }
                    }
                    i30 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i30];
                    if (obj instanceof Field) {
                        fieldZzx2 = (Field) obj;
                    } else {
                        fieldZzx2 = zzx(cls2, (String) obj);
                        objArrZze[i30] = fieldZzx2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzx2);
                    i31 = i30 + 1;
                    obj2 = objArrZze[i31];
                    if (obj2 instanceof Field) {
                        fieldZzx3 = (Field) obj2;
                    } else {
                        fieldZzx3 = zzx(cls2, (String) obj2);
                        objArrZze[i31] = fieldZzx3;
                    }
                    zzavrVar = zzavrVar;
                    strZzd = strZzd;
                    i25 = i8;
                    i23 = i85;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzx3);
                    i24 = 0;
                }
                i8 = i29;
                i30 = iCharAt12 + iCharAt12;
                obj = objArrZze[i30];
                if (obj instanceof Field) {
                    fieldZzx2 = (Field) obj;
                } else {
                    fieldZzx2 = zzx(cls2, (String) obj);
                    objArrZze[i30] = fieldZzx2;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzx2);
                i31 = i30 + 1;
                obj2 = objArrZze[i31];
                if (obj2 instanceof Field) {
                    fieldZzx3 = (Field) obj2;
                } else {
                    fieldZzx3 = zzx(cls2, (String) obj2);
                    objArrZze[i31] = fieldZzx3;
                }
                zzavrVar = zzavrVar;
                strZzd = strZzd;
                i25 = i8;
                i23 = i85;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzx3);
                i24 = 0;
            } else {
                int i89 = i8 + 1;
                Field fieldZzx4 = zzx(cls2, (String) objArrZze[i8]);
                if (i78 == 9 || i78 == 17) {
                    zzavrVar = zzavrVar;
                    int i90 = i67 / 3;
                    objArr[i90 + i90 + 1] = fieldZzx4.getType();
                } else {
                    if (i78 == 27) {
                        i26 = 1;
                        i27 = i8 + 2;
                    } else if (i78 == 49) {
                        i27 = i8 + 2;
                        i26 = 1;
                    } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                        zzavrVar = zzavrVar;
                        if (zzavrVar.zzc() == 1 || i79 != 0) {
                            i27 = i8 + 2;
                            int i91 = i67 / 3;
                            objArr[i91 + i91 + 1] = objArrZze[i89];
                            i89 = i27;
                        } else {
                            i79 = 0;
                        }
                    } else {
                        if (i78 == 50) {
                            int i92 = i8 + 2;
                            int i93 = i68 + 1;
                            iArr[i68] = i67;
                            int i94 = i67 / 3;
                            int i95 = i94 + i94;
                            objArr[i95] = objArrZze[i89];
                            if (i79 != 0) {
                                i89 = i8 + 3;
                                objArr[i95 + 1] = objArrZze[i92];
                                i68 = i93;
                            } else {
                                i89 = i92;
                                i68 = i93;
                                i79 = 0;
                            }
                        }
                        zzavrVar = zzavrVar;
                    }
                    int i96 = i67 / 3;
                    objArr[i96 + i96 + i26] = objArrZze[i89];
                    i89 = i27;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzx4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 0 || i78 > 17) {
                    i23 = i22;
                    i24 = 0;
                } else {
                    int i97 = i22 + 1;
                    int iCharAt13 = strZzd.charAt(i22);
                    if (iCharAt13 >= 55296) {
                        int i98 = iCharAt13 & 8191;
                        int i99 = 13;
                        while (true) {
                            i23 = i97 + 1;
                            cCharAt9 = strZzd.charAt(i97);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i98 |= (cCharAt9 & 8191) << i99;
                            i99 += 13;
                            i97 = i23;
                        }
                        iCharAt13 = i98 | (cCharAt9 << i99);
                    } else {
                        i23 = i97;
                    }
                    int i100 = i11 + i11 + (iCharAt13 / 32);
                    Object obj3 = objArrZze[i100];
                    if (obj3 instanceof Field) {
                        fieldZzx = (Field) obj3;
                    } else {
                        fieldZzx = zzx(cls2, (String) obj3);
                        objArrZze[i100] = fieldZzx;
                    }
                    i24 = iCharAt13 % 32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzx);
                }
                if (i78 >= 18 && i78 <= 49) {
                    iArr[i69] = iObjectFieldOffset3;
                    i69++;
                }
                i25 = i89;
                iObjectFieldOffset2 = iObjectFieldOffset3;
            }
            int i101 = i67 + 1;
            iArr2[i67] = iCharAt10;
            int i102 = i67 + 2;
            iArr2[i101] = iObjectFieldOffset2 | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i79 != 0 ? Integer.MIN_VALUE : 0) | (i78 << 20);
            i67 += 3;
            iArr2[i102] = (i24 << 20) | iObjectFieldOffset;
            i8 = i25;
            i37 = i23;
            length = i80;
            zzavrVar = zzavrVar;
            strZzd = strZzd;
            i12 = i12;
            i9 = i9;
            c7 = 55296;
        }
        zzavr zzavrVar2 = zzavrVar;
        return new zzavi(iArr2, objArr, i9, i12, zzavrVar2.zza(), zzavrVar2.zzc(), false, iArr, i10, i64, zzavlVar, zzautVar, zzawnVar, zzatgVar, zzavaVar);
    }

    private static double zzk(Object obj, long j7) {
        return ((Double) zzawx.zzf(obj, j7)).doubleValue();
    }

    private static float zzl(Object obj, long j7) {
        return ((Float) zzawx.zzf(obj, j7)).floatValue();
    }

    private static int zzm(Object obj, long j7) {
        return ((Integer) zzawx.zzf(obj, j7)).intValue();
    }

    private final int zzn(int i7) {
        return this.zzc[i7 + 2];
    }

    private static int zzo(int i7) {
        return (i7 >>> 20) & 255;
    }

    private final int zzp(int i7) {
        return this.zzc[i7 + 1];
    }

    private static long zzq(Object obj, long j7) {
        return ((Long) zzawx.zzf(obj, j7)).longValue();
    }

    private final zzaty zzr(int i7) {
        int i8 = i7 / 3;
        return (zzaty) this.zzd[i8 + i8 + 1];
    }

    private final zzavt zzs(int i7) {
        Object[] objArr = this.zzd;
        int i8 = i7 / 3;
        int i9 = i8 + i8;
        zzavt zzavtVar = (zzavt) objArr[i9];
        if (zzavtVar != null) {
            return zzavtVar;
        }
        zzavt zzavtVarZzb = zzavp.zza().zzb((Class) objArr[i9 + 1]);
        this.zzd[i9] = zzavtVarZzb;
        return zzavtVarZzb;
    }

    private final Object zzt(Object obj, int i7, Object obj2, zzawn zzawnVar, Object obj3) {
        int i8 = this.zzc[i7];
        Object objZzf = zzawx.zzf(obj, zzp(i7) & 1048575);
        if (objZzf == null || zzr(i7) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzu(int i7) {
        int i8 = i7 / 3;
        return this.zzd[i8 + i8];
    }

    private final Object zzv(Object obj, int i7) {
        zzavt zzavtVarZzs = zzs(i7);
        int iZzp = zzp(i7) & 1048575;
        if (!zzI(obj, i7)) {
            return zzavtVarZzs.zzc();
        }
        Object object = zzb.getObject(obj, iZzp);
        if (zzL(object)) {
            return object;
        }
        Object objZzc = zzavtVarZzs.zzc();
        if (object != null) {
            zzavtVarZzs.zze(objZzc, object);
        }
        return objZzc;
    }

    private final Object zzw(Object obj, int i7, int i8) {
        zzavt zzavtVarZzs = zzs(i8);
        if (!zzM(obj, i7, i8)) {
            return zzavtVarZzs.zzc();
        }
        Object object = zzb.getObject(obj, zzp(i8) & 1048575);
        if (zzL(object)) {
            return object;
        }
        Object objZzc = zzavtVarZzs.zzc();
        if (object != null) {
            zzavtVarZzs.zze(objZzc, object);
        }
        return objZzc;
    }

    private static Field zzx(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void zzy(Object obj) {
        if (!zzL(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzz(Object obj, Object obj2, int i7) {
        if (zzI(obj2, i7)) {
            int iZzp = zzp(i7) & 1048575;
            Unsafe unsafe = zzb;
            long j7 = iZzp;
            Object object = unsafe.getObject(obj2, j7);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i7] + " is present but null: " + obj2.toString());
            }
            zzavt zzavtVarZzs = zzs(i7);
            if (!zzI(obj, i7)) {
                if (zzL(object)) {
                    Object objZzc = zzavtVarZzs.zzc();
                    zzavtVarZzs.zze(objZzc, object);
                    unsafe.putObject(obj, j7, objZzc);
                } else {
                    unsafe.putObject(obj, j7, object);
                }
                zzC(obj, i7);
                return;
            }
            Object object2 = unsafe.getObject(obj, j7);
            if (!zzL(object2)) {
                Object objZzc2 = zzavtVarZzs.zzc();
                zzavtVarZzs.zze(objZzc2, object2);
                unsafe.putObject(obj, j7, objZzc2);
                object2 = objZzc2;
            }
            zzavtVarZzs.zze(object2, object);
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x038e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0484  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v112, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v113, types: [com.google.android.libraries.places.internal.zzaun] */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v117, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v134 */
    /* JADX WARN: Type inference failed for: r0v182, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v253, types: [int] */
    /* JADX WARN: Type inference failed for: r0v262 */
    /* JADX WARN: Type inference failed for: r0v263 */
    /* JADX WARN: Type inference failed for: r0v264 */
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
    /* JADX WARN: Type inference failed for: r1v123, types: [int] */
    /* JADX WARN: Type inference failed for: r1v126, types: [int] */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v168 */
    /* JADX WARN: Type inference failed for: r1v169 */
    /* JADX WARN: Type inference failed for: r1v170 */
    /* JADX WARN: Type inference failed for: r1v171 */
    /* JADX WARN: Type inference failed for: r1v172 */
    /* JADX WARN: Type inference failed for: r1v173 */
    /* JADX WARN: Type inference failed for: r1v174 */
    /* JADX WARN: Type inference failed for: r1v175 */
    /* JADX WARN: Type inference failed for: r1v83, types: [int] */
    /* JADX WARN: Type inference failed for: r1v85 */
    /* JADX WARN: Type inference failed for: r2v30, types: [int] */
    /* JADX WARN: Type inference failed for: r2v35, types: [int] */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v40, types: [int] */
    /* JADX WARN: Type inference failed for: r2v44, types: [int] */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53, types: [int] */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [int] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26, types: [int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v35, types: [int] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v42, types: [int] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31, types: [int] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v38, types: [int] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.libraries.places.internal.zzavt
    public final int zza(Object obj) {
        int i7;
        ?? r16;
        ?? r6;
        int iZzB;
        int iZzB2;
        int iZzB3;
        int iZzC;
        int iZzB4;
        int iZzB5;
        int iZzd;
        int iZzB6;
        ?? Zzg;
        int size;
        int iZzB7;
        int iZzA;
        int iZzA2;
        ?? ZzB;
        int iZzz;
        ?? ZzB2;
        ?? Zzh;
        int iZze;
        int iZzB8;
        int iZzB9;
        ?? r7;
        Unsafe unsafe = zzb;
        boolean z6 = false;
        int i8 = 1048575;
        ?? r8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (i9 < this.zzc.length) {
            int iZzp = zzp(i9);
            int iZzo = zzo(iZzp);
            int[] iArr = this.zzc;
            int i12 = iArr[i9];
            int i13 = iArr[i9 + 2];
            int i14 = i13 & i8;
            ?? r9 = r8;
            if (iZzo <= 17) {
                if (i14 != i11) {
                    i11 = i14;
                    r9 = i14 == i8 ? z6 : unsafe.getInt(obj, i14);
                }
                i7 = i11;
                r16 = r9;
                r6 = 1 << (i13 >>> 20);
            } else {
                i7 = i11;
                r16 = r8;
                r6 = z6;
            }
            int i15 = iZzp & i8;
            if (iZzo >= zzatl.zzJ.zza()) {
                zzatl.zzW.zza();
            }
            long j7 = i15;
            switch (iZzo) {
                case 0:
                    if (zzJ(obj, i9, i7, r16 == true ? 1 : 0, r6)) {
                        iZzB = zzasx.zzB(i12 << 3);
                        Zzh = iZzB + 8;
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
                        iZzB2 = zzasx.zzB(i12 << 3);
                        Zzh = iZzB2 + 4;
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
                        iZzB3 = zzasx.zzB(i12 << 3);
                        iZzC = zzasx.zzC(j8);
                        Zzh = iZzB3 + iZzC;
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
                        iZzB3 = zzasx.zzB(i12 << 3);
                        iZzC = zzasx.zzC(j9);
                        Zzh = iZzB3 + iZzC;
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
                        iZzB3 = zzasx.zzB(i12 << 3);
                        iZzC = zzasx.zzC(j10);
                        Zzh = iZzB3 + iZzC;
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
                        iZzB = zzasx.zzB(i12 << 3);
                        Zzh = iZzB + 8;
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
                        iZzB2 = zzasx.zzB(i12 << 3);
                        Zzh = iZzB2 + 4;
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
                        iZzB4 = zzasx.zzB(i12 << 3);
                        Zzh = iZzB4 + 1;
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
                        int i16 = i12 << 3;
                        Object object = unsafe.getObject(obj, j7);
                        if (object instanceof zzask) {
                            iZzB5 = zzasx.zzB(i16);
                            iZzd = ((zzask) object).zzd();
                            iZzB6 = zzasx.zzB(iZzd);
                            Zzh = iZzB5 + iZzB6 + iZzd;
                            i10 += Zzh;
                        } else {
                            iZzB3 = zzasx.zzB(i16);
                            iZzC = zzasx.zzA((String) object);
                            Zzh = iZzB3 + iZzC;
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
                        Zzh = zzavv.zzh(i12, unsafe.getObject(obj, j7), zzs(i9));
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
                        zzask zzaskVar = (zzask) unsafe.getObject(obj, j7);
                        iZzB5 = zzasx.zzB(i12 << 3);
                        iZzd = zzaskVar.zzd();
                        iZzB6 = zzasx.zzB(iZzd);
                        Zzh = iZzB5 + iZzB6 + iZzd;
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
                        int i17 = unsafe.getInt(obj, j7);
                        iZzB3 = zzasx.zzB(i12 << 3);
                        iZzC = zzasx.zzB(i17);
                        Zzh = iZzB3 + iZzC;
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
                        iZzB3 = zzasx.zzB(i12 << 3);
                        iZzC = zzasx.zzC(j11);
                        Zzh = iZzB3 + iZzC;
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
                        iZzB2 = zzasx.zzB(i12 << 3);
                        Zzh = iZzB2 + 4;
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
                        iZzB = zzasx.zzB(i12 << 3);
                        Zzh = iZzB + 8;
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
                        int i18 = unsafe.getInt(obj, j7);
                        iZzB3 = zzasx.zzB(i12 << 3);
                        iZzC = zzasx.zzB((i18 >> 31) ^ (i18 + i18));
                        Zzh = iZzB3 + iZzC;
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
                        iZzB3 = zzasx.zzB(i12 << 3);
                        iZzC = zzasx.zzC((j12 >> 63) ^ (j12 + j12));
                        Zzh = iZzB3 + iZzC;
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
                        Zzh = zzasx.zzy(i12, (zzavf) unsafe.getObject(obj, j7), zzs(i9));
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 18:
                    Zzh = zzavv.zzd(i12, (List) unsafe.getObject(obj, j7), z6);
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 19:
                    Zzh = zzavv.zzb(i12, (List) unsafe.getObject(obj, j7), z6);
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j7);
                    int i19 = zzavv.zza;
                    if (list.size() == 0) {
                        Zzg = z6;
                    } else {
                        Zzg = zzavv.zzg(list) + (list.size() * zzasx.zzB(i12 << 3));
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
                    int i20 = zzavv.zza;
                    size = list2.size();
                    if (size == 0) {
                        Zzh = z6;
                    } else {
                        iZzB3 = zzavv.zzl(list2);
                        iZzB7 = zzasx.zzB(i12 << 3);
                        iZzC = size * iZzB7;
                        Zzh = iZzB3 + iZzC;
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
                    int i21 = zzavv.zza;
                    size = list3.size();
                    if (size == 0) {
                        Zzh = z6;
                    } else {
                        iZzB3 = zzavv.zzf(list3);
                        iZzB7 = zzasx.zzB(i12 << 3);
                        iZzC = size * iZzB7;
                        Zzh = iZzB3 + iZzC;
                    }
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 23:
                    Zzh = zzavv.zzd(i12, (List) unsafe.getObject(obj, j7), z6);
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 24:
                    Zzh = zzavv.zzb(i12, (List) unsafe.getObject(obj, j7), z6);
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j7);
                    int i22 = zzavv.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        Zzh = z6;
                    } else {
                        Zzh = size2 * (zzasx.zzB(i12 << 3) + 1);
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
                    int i23 = zzavv.zza;
                    int size3 = r10.size();
                    if (size3 == 0) {
                        Zzg = z6;
                    } else {
                        int iZzB10 = zzasx.zzB(i12 << 3) * size3;
                        if (r10 instanceof zzaun) {
                            ?? r11 = (zzaun) r10;
                            Zzg = iZzB10;
                            for (?? r12 = z6; r12 < size3; r12++) {
                                Object objZzf = r11.zzf(r12);
                                if (objZzf instanceof zzask) {
                                    int iZzd2 = ((zzask) objZzf).zzd();
                                    iZzA2 = Zzg + zzasx.zzB(iZzd2) + iZzd2;
                                } else {
                                    iZzA2 = Zzg + zzasx.zzA((String) objZzf);
                                }
                                Zzg = iZzA2;
                            }
                        } else {
                            Zzg = iZzB10;
                            for (?? r13 = z6; r13 < size3; r13++) {
                                Object obj2 = r10.get(r13);
                                if (obj2 instanceof zzask) {
                                    int iZzd3 = ((zzask) obj2).zzd();
                                    iZzA = Zzg + zzasx.zzB(iZzd3) + iZzd3;
                                } else {
                                    iZzA = Zzg + zzasx.zzA((String) obj2);
                                }
                                Zzg = iZzA;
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
                    ?? r14 = (List) unsafe.getObject(obj, j7);
                    zzavt zzavtVarZzs = zzs(i9);
                    int i24 = zzavv.zza;
                    int size4 = r14.size();
                    if (size4 == 0) {
                        ZzB = z6;
                    } else {
                        ZzB = zzasx.zzB(i12 << 3) * size4;
                        for (?? r15 = z6; r15 < size4; r15++) {
                            Object obj3 = r14.get(r15);
                            if (obj3 instanceof zzaul) {
                                int iZza = ((zzaul) obj3).zza();
                                iZzz = (ZzB == true ? 1 : 0) + zzasx.zzB(iZza) + iZza;
                            } else {
                                iZzz = (ZzB == true ? 1 : 0) + zzasx.zzz((zzavf) obj3, zzavtVarZzs);
                            }
                            ZzB = iZzz;
                        }
                    }
                    i10 += ZzB;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 28:
                    ?? r17 = (List) unsafe.getObject(obj, j7);
                    int i25 = zzavv.zza;
                    int size5 = r17.size();
                    if (size5 == 0) {
                        ZzB2 = z6;
                    } else {
                        ZzB2 = size5 * zzasx.zzB(i12 << 3);
                        for (?? r18 = z6; r18 < r17.size(); r18++) {
                            int iZzd4 = ((zzask) r17.get(r18)).zzd();
                            ZzB2 += zzasx.zzB(iZzd4) + iZzd4;
                        }
                    }
                    i10 += ZzB2;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j7);
                    int i26 = zzavv.zza;
                    size = list5.size();
                    if (size == 0) {
                        Zzh = z6;
                    } else {
                        iZzB3 = zzavv.zzk(list5);
                        iZzB7 = zzasx.zzB(i12 << 3);
                        iZzC = size * iZzB7;
                        Zzh = iZzB3 + iZzC;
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
                    int i27 = zzavv.zza;
                    size = list6.size();
                    if (size == 0) {
                        Zzh = z6;
                    } else {
                        iZzB3 = zzavv.zza(list6);
                        iZzB7 = zzasx.zzB(i12 << 3);
                        iZzC = size * iZzB7;
                        Zzh = iZzB3 + iZzC;
                    }
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 31:
                    Zzh = zzavv.zzb(i12, (List) unsafe.getObject(obj, j7), z6);
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 32:
                    Zzh = zzavv.zzd(i12, (List) unsafe.getObject(obj, j7), z6);
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j7);
                    int i28 = zzavv.zza;
                    size = list7.size();
                    if (size == 0) {
                        Zzh = z6;
                    } else {
                        iZzB3 = zzavv.zzi(list7);
                        iZzB7 = zzasx.zzB(i12 << 3);
                        iZzC = size * iZzB7;
                        Zzh = iZzB3 + iZzC;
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
                    int i29 = zzavv.zza;
                    size = list8.size();
                    if (size == 0) {
                        Zzh = z6;
                    } else {
                        iZzB3 = zzavv.zzj(list8);
                        iZzB7 = zzasx.zzB(i12 << 3);
                        iZzC = size * iZzB7;
                        Zzh = iZzB3 + iZzC;
                    }
                    i10 += Zzh;
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 35:
                    iZze = zzavv.zze((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzB8 = zzasx.zzB(i12 << 3);
                        iZzB9 = zzasx.zzB(iZze);
                        ZzB2 = iZzB8 + iZzB9 + iZze;
                        i10 += ZzB2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 36:
                    iZze = zzavv.zzc((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzB8 = zzasx.zzB(i12 << 3);
                        iZzB9 = zzasx.zzB(iZze);
                        ZzB2 = iZzB8 + iZzB9 + iZze;
                        i10 += ZzB2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 37:
                    iZze = zzavv.zzg((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzB8 = zzasx.zzB(i12 << 3);
                        iZzB9 = zzasx.zzB(iZze);
                        ZzB2 = iZzB8 + iZzB9 + iZze;
                        i10 += ZzB2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 38:
                    iZze = zzavv.zzl((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzB8 = zzasx.zzB(i12 << 3);
                        iZzB9 = zzasx.zzB(iZze);
                        ZzB2 = iZzB8 + iZzB9 + iZze;
                        i10 += ZzB2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 39:
                    iZze = zzavv.zzf((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzB8 = zzasx.zzB(i12 << 3);
                        iZzB9 = zzasx.zzB(iZze);
                        ZzB2 = iZzB8 + iZzB9 + iZze;
                        i10 += ZzB2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 40:
                    iZze = zzavv.zze((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzB8 = zzasx.zzB(i12 << 3);
                        iZzB9 = zzasx.zzB(iZze);
                        ZzB2 = iZzB8 + iZzB9 + iZze;
                        i10 += ZzB2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 41:
                    iZze = zzavv.zzc((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzB8 = zzasx.zzB(i12 << 3);
                        iZzB9 = zzasx.zzB(iZze);
                        ZzB2 = iZzB8 + iZzB9 + iZze;
                        i10 += ZzB2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j7);
                    int i30 = zzavv.zza;
                    iZze = list9.size();
                    if (iZze > 0) {
                        iZzB8 = zzasx.zzB(i12 << 3);
                        iZzB9 = zzasx.zzB(iZze);
                        ZzB2 = iZzB8 + iZzB9 + iZze;
                        i10 += ZzB2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 43:
                    iZze = zzavv.zzk((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzB8 = zzasx.zzB(i12 << 3);
                        iZzB9 = zzasx.zzB(iZze);
                        ZzB2 = iZzB8 + iZzB9 + iZze;
                        i10 += ZzB2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 44:
                    iZze = zzavv.zza((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzB8 = zzasx.zzB(i12 << 3);
                        iZzB9 = zzasx.zzB(iZze);
                        ZzB2 = iZzB8 + iZzB9 + iZze;
                        i10 += ZzB2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 45:
                    iZze = zzavv.zzc((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzB8 = zzasx.zzB(i12 << 3);
                        iZzB9 = zzasx.zzB(iZze);
                        ZzB2 = iZzB8 + iZzB9 + iZze;
                        i10 += ZzB2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 46:
                    iZze = zzavv.zze((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzB8 = zzasx.zzB(i12 << 3);
                        iZzB9 = zzasx.zzB(iZze);
                        ZzB2 = iZzB8 + iZzB9 + iZze;
                        i10 += ZzB2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 47:
                    iZze = zzavv.zzi((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzB8 = zzasx.zzB(i12 << 3);
                        iZzB9 = zzasx.zzB(iZze);
                        ZzB2 = iZzB8 + iZzB9 + iZze;
                        i10 += ZzB2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 48:
                    iZze = zzavv.zzj((List) unsafe.getObject(obj, j7));
                    if (iZze > 0) {
                        iZzB8 = zzasx.zzB(i12 << 3);
                        iZzB9 = zzasx.zzB(iZze);
                        ZzB2 = iZzB8 + iZzB9 + iZze;
                        i10 += ZzB2;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 49:
                    ?? r19 = (List) unsafe.getObject(obj, j7);
                    zzavt zzavtVarZzs2 = zzs(i9);
                    int i31 = zzavv.zza;
                    int size6 = r19.size();
                    if (size6 == 0) {
                        r7 = z6;
                    } else {
                        boolean z7 = z6;
                        r7 = z7;
                        ?? r20 = z7;
                        while (r20 < size6) {
                            int iZzy = zzasx.zzy(i12, (zzavf) r19.get(r20), zzavtVarZzs2);
                            r20++;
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
                    zzauz zzauzVar = (zzauz) unsafe.getObject(obj, j7);
                    if (zzauzVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzauzVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                case 51:
                    if (zzM(obj, i12, i9)) {
                        iZzB = zzasx.zzB(i12 << 3);
                        Zzh = iZzB + 8;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 52:
                    if (zzM(obj, i12, i9)) {
                        iZzB2 = zzasx.zzB(i12 << 3);
                        Zzh = iZzB2 + 4;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 53:
                    if (zzM(obj, i12, i9)) {
                        long jZzq = zzq(obj, j7);
                        iZzB3 = zzasx.zzB(i12 << 3);
                        iZzC = zzasx.zzC(jZzq);
                        Zzh = iZzB3 + iZzC;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 54:
                    if (zzM(obj, i12, i9)) {
                        long jZzq2 = zzq(obj, j7);
                        iZzB3 = zzasx.zzB(i12 << 3);
                        iZzC = zzasx.zzC(jZzq2);
                        Zzh = iZzB3 + iZzC;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 55:
                    if (zzM(obj, i12, i9)) {
                        long jZzm = zzm(obj, j7);
                        iZzB3 = zzasx.zzB(i12 << 3);
                        iZzC = zzasx.zzC(jZzm);
                        Zzh = iZzB3 + iZzC;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 56:
                    if (zzM(obj, i12, i9)) {
                        iZzB = zzasx.zzB(i12 << 3);
                        Zzh = iZzB + 8;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 57:
                    if (zzM(obj, i12, i9)) {
                        iZzB2 = zzasx.zzB(i12 << 3);
                        Zzh = iZzB2 + 4;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 58:
                    if (zzM(obj, i12, i9)) {
                        iZzB4 = zzasx.zzB(i12 << 3);
                        Zzh = iZzB4 + 1;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 59:
                    if (zzM(obj, i12, i9)) {
                        int i32 = i12 << 3;
                        Object object2 = unsafe.getObject(obj, j7);
                        if (object2 instanceof zzask) {
                            iZzB5 = zzasx.zzB(i32);
                            iZzd = ((zzask) object2).zzd();
                            iZzB6 = zzasx.zzB(iZzd);
                            Zzh = iZzB5 + iZzB6 + iZzd;
                            i10 += Zzh;
                        } else {
                            iZzB3 = zzasx.zzB(i32);
                            iZzC = zzasx.zzA((String) object2);
                            Zzh = iZzB3 + iZzC;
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
                    if (zzM(obj, i12, i9)) {
                        Zzh = zzavv.zzh(i12, unsafe.getObject(obj, j7), zzs(i9));
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 61:
                    if (zzM(obj, i12, i9)) {
                        zzask zzaskVar2 = (zzask) unsafe.getObject(obj, j7);
                        iZzB5 = zzasx.zzB(i12 << 3);
                        iZzd = zzaskVar2.zzd();
                        iZzB6 = zzasx.zzB(iZzd);
                        Zzh = iZzB5 + iZzB6 + iZzd;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 62:
                    if (zzM(obj, i12, i9)) {
                        int iZzm = zzm(obj, j7);
                        iZzB3 = zzasx.zzB(i12 << 3);
                        iZzC = zzasx.zzB(iZzm);
                        Zzh = iZzB3 + iZzC;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 63:
                    if (zzM(obj, i12, i9)) {
                        long jZzm2 = zzm(obj, j7);
                        iZzB3 = zzasx.zzB(i12 << 3);
                        iZzC = zzasx.zzC(jZzm2);
                        Zzh = iZzB3 + iZzC;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 64:
                    if (zzM(obj, i12, i9)) {
                        iZzB2 = zzasx.zzB(i12 << 3);
                        Zzh = iZzB2 + 4;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 65:
                    if (zzM(obj, i12, i9)) {
                        iZzB = zzasx.zzB(i12 << 3);
                        Zzh = iZzB + 8;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 66:
                    if (zzM(obj, i12, i9)) {
                        int iZzm2 = zzm(obj, j7);
                        iZzB3 = zzasx.zzB(i12 << 3);
                        iZzC = zzasx.zzB((iZzm2 >> 31) ^ (iZzm2 + iZzm2));
                        Zzh = iZzB3 + iZzC;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 67:
                    if (zzM(obj, i12, i9)) {
                        long jZzq3 = zzq(obj, j7);
                        iZzB3 = zzasx.zzB(i12 << 3);
                        iZzC = zzasx.zzC((jZzq3 >> 63) ^ (jZzq3 + jZzq3));
                        Zzh = iZzB3 + iZzC;
                        i10 += Zzh;
                    }
                    i9 += 3;
                    i11 = i7;
                    r8 = r16;
                    z6 = false;
                    i8 = 1048575;
                    break;
                case 68:
                    if (zzM(obj, i12, i9)) {
                        Zzh = zzasx.zzy(i12, (zzavf) unsafe.getObject(obj, j7), zzs(i9));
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
        zzawn zzawnVar = this.zzn;
        int iZza2 = i10 + zzawnVar.zza(zzawnVar.zzd(obj));
        if (!this.zzh) {
            return iZza2;
        }
        zzatk zzatkVarZzb = this.zzo.zzb(obj);
        int iZzb = 0;
        for (int i33 = 0; i33 < zzatkVarZzb.zza.zzb(); i33++) {
            Map.Entry entryZzg = zzatkVarZzb.zza.zzg(i33);
            iZzb += zzatk.zzb((zzatj) entryZzg.getKey(), entryZzg.getValue());
        }
        for (Map.Entry entry2 : zzatkVarZzb.zza.zzc()) {
            iZzb += zzatk.zzb((zzatj) entry2.getKey(), entry2.getValue());
        }
        return iZza2 + iZzb;
    }

    @Override // com.google.android.libraries.places.internal.zzavt
    public final int zzb(Object obj) {
        int i7;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i8;
        int i9 = 0;
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int iZzp = zzp(i10);
            int[] iArr = this.zzc;
            int i11 = 1048575 & iZzp;
            int iZzo = zzo(iZzp);
            int i12 = iArr[i10];
            long j7 = i11;
            int iHashCode = 37;
            switch (iZzo) {
                case 0:
                    i7 = i9 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzawx.zza(obj, j7));
                    byte[] bArr = zzaud.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 1:
                    i7 = i9 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzawx.zzb(obj, j7));
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 2:
                    i7 = i9 * 53;
                    jDoubleToLongBits = zzawx.zzd(obj, j7);
                    byte[] bArr2 = zzaud.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 3:
                    i7 = i9 * 53;
                    jDoubleToLongBits = zzawx.zzd(obj, j7);
                    byte[] bArr3 = zzaud.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 4:
                    i7 = i9 * 53;
                    iFloatToIntBits = zzawx.zzc(obj, j7);
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 5:
                    i7 = i9 * 53;
                    jDoubleToLongBits = zzawx.zzd(obj, j7);
                    byte[] bArr4 = zzaud.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 6:
                    i7 = i9 * 53;
                    iFloatToIntBits = zzawx.zzc(obj, j7);
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 7:
                    i7 = i9 * 53;
                    iFloatToIntBits = zzaud.zza(zzawx.zzw(obj, j7));
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 8:
                    i7 = i9 * 53;
                    iFloatToIntBits = ((String) zzawx.zzf(obj, j7)).hashCode();
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 9:
                    i8 = i9 * 53;
                    Object objZzf = zzawx.zzf(obj, j7);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i9 = i8 + iHashCode;
                    break;
                case 10:
                    i7 = i9 * 53;
                    iFloatToIntBits = zzawx.zzf(obj, j7).hashCode();
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 11:
                    i7 = i9 * 53;
                    iFloatToIntBits = zzawx.zzc(obj, j7);
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 12:
                    i7 = i9 * 53;
                    iFloatToIntBits = zzawx.zzc(obj, j7);
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 13:
                    i7 = i9 * 53;
                    iFloatToIntBits = zzawx.zzc(obj, j7);
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 14:
                    i7 = i9 * 53;
                    jDoubleToLongBits = zzawx.zzd(obj, j7);
                    byte[] bArr5 = zzaud.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 15:
                    i7 = i9 * 53;
                    iFloatToIntBits = zzawx.zzc(obj, j7);
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 16:
                    i7 = i9 * 53;
                    jDoubleToLongBits = zzawx.zzd(obj, j7);
                    byte[] bArr6 = zzaud.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 17:
                    i8 = i9 * 53;
                    Object objZzf2 = zzawx.zzf(obj, j7);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i9 = i8 + iHashCode;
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
                    i7 = i9 * 53;
                    iFloatToIntBits = zzawx.zzf(obj, j7).hashCode();
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 50:
                    i7 = i9 * 53;
                    iFloatToIntBits = zzawx.zzf(obj, j7).hashCode();
                    i9 = i7 + iFloatToIntBits;
                    break;
                case 51:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzk(obj, j7));
                        byte[] bArr7 = zzaud.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzl(obj, j7));
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        jDoubleToLongBits = zzq(obj, j7);
                        byte[] bArr8 = zzaud.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        jDoubleToLongBits = zzq(obj, j7);
                        byte[] bArr9 = zzaud.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        iFloatToIntBits = zzm(obj, j7);
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        jDoubleToLongBits = zzq(obj, j7);
                        byte[] bArr10 = zzaud.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        iFloatToIntBits = zzm(obj, j7);
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        iFloatToIntBits = zzaud.zza(zzN(obj, j7));
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        iFloatToIntBits = ((String) zzawx.zzf(obj, j7)).hashCode();
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        iFloatToIntBits = zzawx.zzf(obj, j7).hashCode();
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        iFloatToIntBits = zzawx.zzf(obj, j7).hashCode();
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        iFloatToIntBits = zzm(obj, j7);
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        iFloatToIntBits = zzm(obj, j7);
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        iFloatToIntBits = zzm(obj, j7);
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        jDoubleToLongBits = zzq(obj, j7);
                        byte[] bArr11 = zzaud.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        iFloatToIntBits = zzm(obj, j7);
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        jDoubleToLongBits = zzq(obj, j7);
                        byte[] bArr12 = zzaud.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (zzM(obj, i12, i10)) {
                        i7 = i9 * 53;
                        iFloatToIntBits = zzawx.zzf(obj, j7).hashCode();
                        i9 = i7 + iFloatToIntBits;
                    }
                    break;
            }
        }
        int iHashCode2 = (i9 * 53) + this.zzn.zzd(obj).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzo.zzb(obj).zza.hashCode() : iHashCode2;
    }

    @Override // com.google.android.libraries.places.internal.zzavt
    public final Object zzc() {
        return ((zzatu) this.zzg).zzat();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080 A[SYNTHETIC] */
    @Override // com.google.android.libraries.places.internal.zzavt
    public final void zzd(Object obj) {
        if (zzL(obj)) {
            if (obj instanceof zzatu) {
                zzatu zzatuVar = (zzatu) obj;
                zzatuVar.zzaF(Integer.MAX_VALUE);
                zzatuVar.zza = 0;
                zzatuVar.zzaD();
            }
            int[] iArr = this.zzc;
            for (int i7 = 0; i7 < iArr.length; i7 += 3) {
                int iZzp = zzp(i7);
                int i8 = 1048575 & iZzp;
                int iZzo = zzo(iZzp);
                long j7 = i8;
                if (iZzo != 9) {
                    if (iZzo != 60 && iZzo != 68) {
                        switch (iZzo) {
                            case 17:
                                if (zzI(obj, i7)) {
                                    zzs(i7).zzd(zzb.getObject(obj, j7));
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
                                this.zzm.zzb(obj, j7);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j7);
                                if (object != null) {
                                    ((zzauz) object).zzc();
                                    unsafe.putObject(obj, j7, object);
                                }
                                break;
                        }
                    } else if (zzM(obj, this.zzc[i7], i7)) {
                        zzs(i7).zzd(zzb.getObject(obj, j7));
                    }
                } else if (zzI(obj, i7)) {
                    zzs(i7).zzd(zzb.getObject(obj, j7));
                }
            }
            this.zzn.zzm(obj);
            if (this.zzh) {
                this.zzo.zzf(obj);
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzavt
    public final void zze(Object obj, Object obj2) {
        zzy(obj);
        obj2.getClass();
        for (int i7 = 0; i7 < this.zzc.length; i7 += 3) {
            int iZzp = zzp(i7);
            int i8 = 1048575 & iZzp;
            int[] iArr = this.zzc;
            int iZzo = zzo(iZzp);
            int i9 = iArr[i7];
            long j7 = i8;
            switch (iZzo) {
                case 0:
                    if (zzI(obj2, i7)) {
                        zzawx.zzo(obj, j7, zzawx.zza(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 1:
                    if (zzI(obj2, i7)) {
                        zzawx.zzp(obj, j7, zzawx.zzb(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 2:
                    if (zzI(obj2, i7)) {
                        zzawx.zzr(obj, j7, zzawx.zzd(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 3:
                    if (zzI(obj2, i7)) {
                        zzawx.zzr(obj, j7, zzawx.zzd(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 4:
                    if (zzI(obj2, i7)) {
                        zzawx.zzq(obj, j7, zzawx.zzc(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 5:
                    if (zzI(obj2, i7)) {
                        zzawx.zzr(obj, j7, zzawx.zzd(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 6:
                    if (zzI(obj2, i7)) {
                        zzawx.zzq(obj, j7, zzawx.zzc(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 7:
                    if (zzI(obj2, i7)) {
                        zzawx.zzm(obj, j7, zzawx.zzw(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 8:
                    if (zzI(obj2, i7)) {
                        zzawx.zzs(obj, j7, zzawx.zzf(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 9:
                    zzz(obj, obj2, i7);
                    break;
                case 10:
                    if (zzI(obj2, i7)) {
                        zzawx.zzs(obj, j7, zzawx.zzf(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 11:
                    if (zzI(obj2, i7)) {
                        zzawx.zzq(obj, j7, zzawx.zzc(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 12:
                    if (zzI(obj2, i7)) {
                        zzawx.zzq(obj, j7, zzawx.zzc(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 13:
                    if (zzI(obj2, i7)) {
                        zzawx.zzq(obj, j7, zzawx.zzc(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 14:
                    if (zzI(obj2, i7)) {
                        zzawx.zzr(obj, j7, zzawx.zzd(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 15:
                    if (zzI(obj2, i7)) {
                        zzawx.zzq(obj, j7, zzawx.zzc(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 16:
                    if (zzI(obj2, i7)) {
                        zzawx.zzr(obj, j7, zzawx.zzd(obj2, j7));
                        zzC(obj, i7);
                    }
                    break;
                case 17:
                    zzz(obj, obj2, i7);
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
                    this.zzm.zzc(obj, obj2, j7);
                    break;
                case 50:
                    int i10 = zzavv.zza;
                    zzawx.zzs(obj, j7, zzava.zza(zzawx.zzf(obj, j7), zzawx.zzf(obj2, j7)));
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
                        zzawx.zzs(obj, j7, zzawx.zzf(obj2, j7));
                        zzD(obj, i9, i7);
                    }
                    break;
                case 60:
                    zzA(obj, obj2, i7);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzM(obj2, i9, i7)) {
                        zzawx.zzs(obj, j7, zzawx.zzf(obj2, j7));
                        zzD(obj, i9, i7);
                    }
                    break;
                case 68:
                    zzA(obj, obj2, i7);
                    break;
            }
        }
        zzavv.zzr(this.zzn, obj, obj2);
        if (this.zzh) {
            zzavv.zzq(this.zzo, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:181:0x0619 A[Catch: all -> 0x0643, TryCatch #1 {all -> 0x0643, blocks: (B:117:0x02fc, B:179:0x0614, B:181:0x0619, B:182:0x061e, B:122:0x0309, B:124:0x031a, B:125:0x0329, B:126:0x0338, B:127:0x0347, B:128:0x0356, B:129:0x0365, B:130:0x0374, B:131:0x0383, B:132:0x0392, B:133:0x03a2, B:134:0x03b2, B:135:0x03c2, B:136:0x03d2, B:137:0x03ee, B:138:0x03fe, B:139:0x040e, B:142:0x0425, B:144:0x042b, B:145:0x043b, B:146:0x044b, B:147:0x045b, B:148:0x046b, B:149:0x047b, B:150:0x048b, B:151:0x049b, B:152:0x04ab, B:153:0x04bb, B:154:0x04cb, B:155:0x04e0, B:156:0x04f1, B:157:0x0502, B:158:0x0513, B:159:0x0524, B:161:0x0531, B:164:0x0538, B:165:0x0542, B:166:0x054c, B:167:0x055d, B:168:0x056e, B:169:0x0583, B:170:0x058e, B:171:0x059f, B:172:0x05b0, B:173:0x05c0, B:174:0x05d0, B:175:0x05e0, B:176:0x05f0, B:177:0x0600), top: B:203:0x02fc }] */
    /* JADX WARN: Code duplicated, block: B:187:0x062b A[LOOP:3: B:185:0x0627->B:187:0x062b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:189:0x063f  */
    /* JADX WARN: Code duplicated, block: B:196:0x064c A[LOOP:2: B:194:0x0648->B:196:0x064c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:198:0x0660  */
    /* JADX WARN: Code duplicated, block: B:296:0x0624 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.libraries.places.internal.zzavt
    public final void zzf(Object obj, zzavs zzavsVar, zzatf zzatfVar) throws Throwable {
        Object obj2;
        int i7;
        int i8;
        zzawn zzawnVar;
        Object obj3;
        zzatf zzatfVar2;
        int i9;
        zzatf zzatfVar3;
        zzatf zzatfVar4;
        Object obj4 = obj;
        zzatf zzatfVar5 = zzatfVar;
        zzatfVar.getClass();
        zzy(obj);
        zzawn zzawnVar2 = this.zzn;
        zzatg zzatgVar = this.zzo;
        Object objZzt = null;
        zzatk zzatkVar = null;
        while (true) {
            try {
                int iZzc = zzavsVar.zzc();
                if (iZzc < this.zze || iZzc > this.zzf) {
                    i8 = -1;
                } else {
                    int length = (this.zzc.length / 3) - 1;
                    int i10 = 0;
                    while (true) {
                        if (i10 > length) {
                            i8 = -1;
                        } else {
                            int i11 = (length + i10) >>> 1;
                            int i12 = i11 * 3;
                            int i13 = this.zzc[i12];
                            if (iZzc == i13) {
                                i8 = i12;
                            } else if (iZzc < i13) {
                                length = i11 - 1;
                            } else {
                                i10 = i11 + 1;
                            }
                        }
                    }
                }
                if (i8 >= 0) {
                    zzawnVar2 = zzawnVar2;
                    obj2 = obj4;
                    try {
                        int iZzp = zzp(i8);
                        try {
                            switch (zzo(iZzp)) {
                                case 0:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzawx.zzo(obj2, iZzp & 1048575, zzavsVar.zza());
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 1:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzawx.zzp(obj2, iZzp & 1048575, zzavsVar.zzb());
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 2:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzawx.zzr(obj2, iZzp & 1048575, zzavsVar.zzl());
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 3:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzawx.zzr(obj2, iZzp & 1048575, zzavsVar.zzo());
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 4:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzawx.zzq(obj2, iZzp & 1048575, zzavsVar.zzg());
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 5:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzawx.zzr(obj2, iZzp & 1048575, zzavsVar.zzk());
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 6:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzawx.zzq(obj2, iZzp & 1048575, zzavsVar.zzf());
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 7:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzawx.zzm(obj2, iZzp & 1048575, zzavsVar.zzN());
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 8:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzB(obj2, iZzp, zzavsVar);
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 9:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzavf zzavfVar = (zzavf) zzv(obj2, i8);
                                    zzavsVar.zzu(zzavfVar, zzs(i8), zzatfVar2);
                                    zzE(obj2, i8, zzavfVar);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 10:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzawx.zzs(obj2, iZzp & 1048575, zzavsVar.zzp());
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 11:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzawx.zzq(obj2, iZzp & 1048575, zzavsVar.zzj());
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 12:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    int iZze = zzavsVar.zze();
                                    zzaty zzatyVarZzr = zzr(i8);
                                    if (zzatyVarZzr == null || zzatyVarZzr.zza(iZze)) {
                                        zzawx.zzq(obj2, iZzp & 1048575, iZze);
                                        zzC(obj2, i8);
                                        zzatfVar5 = zzatfVar2;
                                        objZzt = objZzt;
                                        zzatgVar = zzatgVar;
                                    } else {
                                        zzatfVar5 = zzatfVar2;
                                        zzawnVar2 = zzawnVar2;
                                        zzatgVar = zzatgVar;
                                        objZzt = zzavv.zzp(obj2, iZzc, iZze, objZzt, zzawnVar2);
                                    }
                                    obj4 = obj2;
                                    break;
                                case 13:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzawx.zzq(obj2, iZzp & 1048575, zzavsVar.zzh());
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 14:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzawx.zzr(obj2, iZzp & 1048575, zzavsVar.zzm());
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 15:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzawx.zzq(obj2, iZzp & 1048575, zzavsVar.zzi());
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 16:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzawx.zzr(obj2, iZzp & 1048575, zzavsVar.zzn());
                                    zzC(obj2, i8);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 17:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzavf zzavfVar2 = (zzavf) zzv(obj2, i8);
                                    zzavsVar.zzt(zzavfVar2, zzs(i8), zzatfVar2);
                                    zzE(obj2, i8, zzavfVar2);
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 18:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzavsVar.zzx(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 19:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzavsVar.zzB(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 20:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzavsVar.zzE(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 21:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzavsVar.zzM(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 22:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzavsVar.zzD(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 23:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzavsVar.zzA(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 24:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzavsVar.zzz(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 25:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzavsVar.zzv(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 26:
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    try {
                                        if (zzH(iZzp)) {
                                            ((zzasr) zzavsVar).zzK(this.zzm.zza(obj2, iZzp & 1048575), true);
                                        } else {
                                            ((zzasr) zzavsVar).zzK(this.zzm.zza(obj2, iZzp & 1048575), false);
                                        }
                                    } catch (zzaue unused) {
                                        zzawnVar2.zzq(zzavsVar);
                                        if (objZzt == null) {
                                            objZzt = zzawnVar2.zzc(obj2);
                                        }
                                        if (!zzawnVar2.zzp(objZzt, zzavsVar)) {
                                            objZzt = objZzt;
                                            for (i9 = this.zzk; i9 < this.zzl; i9++) {
                                                objZzt = zzt(obj, this.zzj[i9], objZzt, zzawnVar2, obj);
                                            }
                                            if (objZzt != null) {
                                                zzawnVar2.zzn(obj2, objZzt);
                                            }
                                        }
                                    }
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 27:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzF(this.zzm.zza(obj2, iZzp & 1048575), zzs(i8), zzatfVar3);
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 28:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzw(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 29:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzL(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 30:
                                    zzatgVar = zzatgVar;
                                    zzatfVar4 = zzatfVar5;
                                    List listZza = this.zzm.zza(obj2, iZzp & 1048575);
                                    zzavsVar.zzy(listZza);
                                    objZzt = zzavv.zzo(obj, iZzc, listZza, zzr(i8), objZzt, zzawnVar2);
                                    zzatfVar5 = zzatfVar4;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 31:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzG(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 32:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzH(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 33:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzI(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 34:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzJ(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 35:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzx(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 36:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzB(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 37:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzE(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 38:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzM(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 39:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzD(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 40:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzA(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 41:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzz(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 42:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzv(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 43:
                                    zzatfVar3 = zzatfVar5;
                                    zzavsVar.zzL(this.zzm.zza(obj2, iZzp & 1048575));
                                    zzatfVar2 = zzatfVar3;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 44:
                                    List listZza2 = this.zzm.zza(obj2, iZzp & 1048575);
                                    zzavsVar.zzy(listZza2);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar4 = zzatfVar5;
                                    try {
                                        try {
                                            objZzt = zzavv.zzo(obj, iZzc, listZza2, zzr(i8), objZzt, zzawnVar2);
                                            zzatfVar5 = zzatfVar4;
                                        } catch (Throwable th) {
                                            th = th;
                                        }
                                    } catch (zzaue unused2) {
                                        zzatfVar2 = zzatfVar4;
                                        zzawnVar2.zzq(zzavsVar);
                                        if (objZzt == null) {
                                            objZzt = zzawnVar2.zzc(obj2);
                                        }
                                        if (!zzawnVar2.zzp(objZzt, zzavsVar)) {
                                            objZzt = objZzt;
                                            while (i9 < this.zzl) {
                                                objZzt = zzt(obj, this.zzj[i9], objZzt, zzawnVar2, obj);
                                            }
                                            if (objZzt != null) {
                                                zzawnVar2.zzn(obj2, objZzt);
                                            }
                                        }
                                        zzatfVar5 = zzatfVar2;
                                        objZzt = objZzt;
                                    }
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 45:
                                    zzavsVar.zzG(this.zzm.zza(obj2, iZzp & 1048575));
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 46:
                                    zzavsVar.zzH(this.zzm.zza(obj2, iZzp & 1048575));
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 47:
                                    zzavsVar.zzI(this.zzm.zza(obj2, iZzp & 1048575));
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 48:
                                    zzavsVar.zzJ(this.zzm.zza(obj2, iZzp & 1048575));
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 49:
                                    zzavsVar.zzC(this.zzm.zza(obj2, iZzp & 1048575), zzs(i8), zzatfVar5);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 50:
                                    Object objZzu = zzu(i8);
                                    long jZzp = zzp(i8) & 1048575;
                                    Object objZzf = zzawx.zzf(obj2, jZzp);
                                    if (objZzf == null) {
                                        objZzf = zzauz.zza().zzb();
                                        zzawx.zzs(obj2, jZzp, objZzf);
                                    } else if (!((zzauz) objZzf).zze()) {
                                        Object objZzb = zzauz.zza().zzb();
                                        zzava.zza(objZzb, objZzf);
                                        zzawx.zzs(obj2, jZzp, objZzb);
                                        objZzf = objZzb;
                                    }
                                    throw null;
                                case 51:
                                    zzawx.zzs(obj2, iZzp & 1048575, Double.valueOf(zzavsVar.zza()));
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 52:
                                    zzawx.zzs(obj2, iZzp & 1048575, Float.valueOf(zzavsVar.zzb()));
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 53:
                                    zzawx.zzs(obj2, iZzp & 1048575, Long.valueOf(zzavsVar.zzl()));
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 54:
                                    zzawx.zzs(obj2, iZzp & 1048575, Long.valueOf(zzavsVar.zzo()));
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 55:
                                    zzawx.zzs(obj2, iZzp & 1048575, Integer.valueOf(zzavsVar.zzg()));
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 56:
                                    zzawx.zzs(obj2, iZzp & 1048575, Long.valueOf(zzavsVar.zzk()));
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 57:
                                    zzawx.zzs(obj2, iZzp & 1048575, Integer.valueOf(zzavsVar.zzf()));
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 58:
                                    zzawx.zzs(obj2, iZzp & 1048575, Boolean.valueOf(zzavsVar.zzN()));
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 59:
                                    zzB(obj2, iZzp, zzavsVar);
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 60:
                                    zzavf zzavfVar3 = (zzavf) zzw(obj2, iZzc, i8);
                                    zzavsVar.zzu(zzavfVar3, zzs(i8), zzatfVar5);
                                    zzF(obj2, iZzc, i8, zzavfVar3);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 61:
                                    zzawx.zzs(obj2, iZzp & 1048575, zzavsVar.zzp());
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 62:
                                    zzawx.zzs(obj2, iZzp & 1048575, Integer.valueOf(zzavsVar.zzj()));
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 63:
                                    int iZze2 = zzavsVar.zze();
                                    zzaty zzatyVarZzr2 = zzr(i8);
                                    if (zzatyVarZzr2 != null && !zzatyVarZzr2.zza(iZze2)) {
                                        objZzt = zzavv.zzp(obj2, iZzc, iZze2, objZzt, zzawnVar2);
                                        obj4 = obj2;
                                        zzawnVar2 = zzawnVar2;
                                    }
                                    zzawx.zzs(obj2, iZzp & 1048575, Integer.valueOf(iZze2));
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 64:
                                    zzawx.zzs(obj2, iZzp & 1048575, Integer.valueOf(zzavsVar.zzh()));
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 65:
                                    zzawx.zzs(obj2, iZzp & 1048575, Long.valueOf(zzavsVar.zzm()));
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 66:
                                    zzawx.zzs(obj2, iZzp & 1048575, Integer.valueOf(zzavsVar.zzi()));
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 67:
                                    zzawx.zzs(obj2, iZzp & 1048575, Long.valueOf(zzavsVar.zzn()));
                                    zzD(obj2, iZzc, i8);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                case 68:
                                    zzavf zzavfVar4 = (zzavf) zzw(obj2, iZzc, i8);
                                    zzavsVar.zzt(zzavfVar4, zzs(i8), zzatfVar5);
                                    zzF(obj2, iZzc, i8, zzavfVar4);
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    zzatfVar2 = zzatfVar5;
                                    zzatfVar5 = zzatfVar2;
                                    objZzt = objZzt;
                                    zzatgVar = zzatgVar;
                                    obj4 = obj2;
                                    break;
                                default:
                                    if (objZzt == null) {
                                        objZzt = zzawnVar2.zzc(obj2);
                                    }
                                    try {
                                        if (!zzawnVar2.zzp(objZzt, zzavsVar)) {
                                            for (int i14 = this.zzk; i14 < this.zzl; i14++) {
                                                objZzt = zzt(obj, this.zzj[i14], objZzt, zzawnVar2, obj);
                                            }
                                        }
                                        obj4 = obj2;
                                        zzawnVar2 = zzawnVar2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    break;
                            }
                        } catch (zzaue unused3) {
                            objZzt = objZzt;
                            zzatgVar = zzatgVar;
                            zzatfVar2 = zzatfVar5;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        objZzt = objZzt;
                    }
                } else if (iZzc == Integer.MAX_VALUE) {
                    for (int i15 = this.zzk; i15 < this.zzl; i15++) {
                        objZzt = zzt(obj, this.zzj[i15], objZzt, zzawnVar2, obj);
                    }
                    zzawnVar2 = zzawnVar2;
                    obj2 = obj4;
                } else {
                    try {
                        Object objZzd = !this.zzh ? null : zzatgVar.zzd(zzatfVar5, this.zzg, iZzc);
                        if (objZzd != null) {
                            zzatk zzatkVarZzc = zzatkVar == null ? zzatgVar.zzc(obj4) : zzatkVar;
                            zzawnVar = zzawnVar2;
                            obj3 = obj4;
                            try {
                                objZzt = zzatgVar.zze(obj, zzavsVar, objZzd, zzatfVar, zzatkVarZzc, objZzt, zzawnVar);
                                zzatkVar = zzatkVarZzc;
                            } catch (Throwable th4) {
                                th = th4;
                                obj2 = obj3;
                                zzawnVar2 = zzawnVar;
                                objZzt = objZzt;
                                objZzt = objZzt;
                                for (i7 = this.zzk; i7 < this.zzl; i7++) {
                                    objZzt = zzt(obj, this.zzj[i7], objZzt, zzawnVar2, obj);
                                }
                                if (objZzt != null) {
                                    zzawnVar2.zzn(obj2, objZzt);
                                }
                                throw th;
                            }
                        } else {
                            zzawnVar = zzawnVar2;
                            obj3 = obj4;
                            zzawnVar.zzq(zzavsVar);
                            if (objZzt == null) {
                                objZzt = zzawnVar.zzc(obj3);
                            }
                            try {
                                if (!zzawnVar.zzp(objZzt, zzavsVar)) {
                                    int i16 = this.zzk;
                                    while (i16 < this.zzl) {
                                        zzawn zzawnVar3 = zzawnVar;
                                        objZzt = zzt(obj, this.zzj[i16], objZzt, zzawnVar3, obj);
                                        i16++;
                                        obj3 = obj3;
                                        zzawnVar = zzawnVar3;
                                    }
                                    obj2 = obj3;
                                    zzawnVar2 = zzawnVar;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                obj2 = obj3;
                                zzawnVar2 = zzawnVar;
                            }
                        }
                        obj4 = obj3;
                        zzawnVar2 = zzawnVar;
                    } catch (Throwable th6) {
                        th = th6;
                        zzawnVar2 = zzawnVar2;
                        obj2 = obj4;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                objZzt = objZzt;
                zzawnVar2 = zzawnVar2;
                obj2 = obj4;
            }
            objZzt = objZzt;
            while (i7 < this.zzl) {
                objZzt = zzt(obj, this.zzj[i7], objZzt, zzawnVar2, obj);
            }
            if (objZzt != null) {
                zzawnVar2.zzn(obj2, objZzt);
            }
            throw th;
        }
        if (objZzt != null) {
            zzawnVar2.zzn(obj2, objZzt);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzavt
    public final boolean zzg(Object obj, Object obj2) {
        boolean zZzt;
        for (int i7 = 0; i7 < this.zzc.length; i7 += 3) {
            int iZzp = zzp(i7);
            long j7 = iZzp & 1048575;
            switch (zzo(iZzp)) {
                case 0:
                    if (!zzG(obj, obj2, i7) || Double.doubleToLongBits(zzawx.zza(obj, j7)) != Double.doubleToLongBits(zzawx.zza(obj2, j7))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzG(obj, obj2, i7) || Float.floatToIntBits(zzawx.zzb(obj, j7)) != Float.floatToIntBits(zzawx.zzb(obj2, j7))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzG(obj, obj2, i7) || zzawx.zzd(obj, j7) != zzawx.zzd(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzG(obj, obj2, i7) || zzawx.zzd(obj, j7) != zzawx.zzd(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzG(obj, obj2, i7) || zzawx.zzc(obj, j7) != zzawx.zzc(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzG(obj, obj2, i7) || zzawx.zzd(obj, j7) != zzawx.zzd(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzG(obj, obj2, i7) || zzawx.zzc(obj, j7) != zzawx.zzc(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzG(obj, obj2, i7) || zzawx.zzw(obj, j7) != zzawx.zzw(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzG(obj, obj2, i7) || !zzavv.zzt(zzawx.zzf(obj, j7), zzawx.zzf(obj2, j7))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzG(obj, obj2, i7) || !zzavv.zzt(zzawx.zzf(obj, j7), zzawx.zzf(obj2, j7))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzG(obj, obj2, i7) || !zzavv.zzt(zzawx.zzf(obj, j7), zzawx.zzf(obj2, j7))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzG(obj, obj2, i7) || zzawx.zzc(obj, j7) != zzawx.zzc(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzG(obj, obj2, i7) || zzawx.zzc(obj, j7) != zzawx.zzc(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzG(obj, obj2, i7) || zzawx.zzc(obj, j7) != zzawx.zzc(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzG(obj, obj2, i7) || zzawx.zzd(obj, j7) != zzawx.zzd(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzG(obj, obj2, i7) || zzawx.zzc(obj, j7) != zzawx.zzc(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzG(obj, obj2, i7) || zzawx.zzd(obj, j7) != zzawx.zzd(obj2, j7)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzG(obj, obj2, i7) || !zzavv.zzt(zzawx.zzf(obj, j7), zzawx.zzf(obj2, j7))) {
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
                    zZzt = zzavv.zzt(zzawx.zzf(obj, j7), zzawx.zzf(obj2, j7));
                    break;
                case 50:
                    zZzt = zzavv.zzt(zzawx.zzf(obj, j7), zzawx.zzf(obj2, j7));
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
                    long jZzn = zzn(i7) & 1048575;
                    if (zzawx.zzc(obj, jZzn) != zzawx.zzc(obj2, jZzn) || !zzavv.zzt(zzawx.zzf(obj, j7), zzawx.zzf(obj2, j7))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzt) {
                return false;
            }
        }
        if (!this.zzn.zzd(obj).equals(this.zzn.zzd(obj2))) {
            return false;
        }
        if (this.zzh) {
            return this.zzo.zzb(obj).equals(this.zzo.zzb(obj2));
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c0 A[LOOP:1: B:45:0x00af->B:50:0x00c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd A[SYNTHETIC] */
    @Override // com.google.android.libraries.places.internal.zzavt
    public final boolean zzh(Object obj) {
        int i7;
        int i8;
        List list;
        zzavt zzavtVarZzs;
        int i9;
        int i10 = 0;
        int i11 = 0;
        int i12 = 1048575;
        while (i11 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i13 = iArr[i11];
            int i14 = iArr2[i13];
            int iZzp = zzp(i13);
            int i15 = this.zzc[i13 + 2];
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
            if ((268435456 & iZzp) != 0 && !zzJ(obj, i13, i7, i8, i17)) {
                return false;
            }
            int iZzo = zzo(iZzp);
            if (iZzo == 9 || iZzo == 17) {
                if (zzJ(obj, i13, i7, i8, i17) && !zzK(obj, iZzp, zzs(i13))) {
                    return false;
                }
            } else if (iZzo == 27) {
                list = (List) zzawx.zzf(obj, iZzp & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzavtVarZzs = zzs(i13);
                    for (i9 = 0; i9 < list.size(); i9++) {
                        if (!zzavtVarZzs.zzh(list.get(i9))) {
                            return false;
                        }
                    }
                }
            } else if (iZzo == 60 || iZzo == 68) {
                if (zzM(obj, i14, i13) && !zzK(obj, iZzp, zzs(i13))) {
                    return false;
                }
            } else if (iZzo == 49) {
                list = (List) zzawx.zzf(obj, iZzp & 1048575);
                if (list.isEmpty()) {
                    zzavtVarZzs = zzs(i13);
                    while (i9 < list.size()) {
                        if (!zzavtVarZzs.zzh(list.get(i9))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzo == 50 && !((zzauz) zzawx.zzf(obj, iZzp & 1048575)).isEmpty()) {
                throw null;
            }
            i11++;
            i12 = i7;
            i10 = i8;
        }
        return !this.zzh || this.zzo.zzb(obj).zzj();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.google.android.libraries.places.internal.zzavt
    public final void zzj(Object obj, zzasy zzasyVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i7;
        Map.Entry entry2;
        int i8;
        boolean z6;
        boolean z7;
        if (this.zzh) {
            zzatk zzatkVarZzb = this.zzo.zzb(obj);
            if (zzatkVarZzb.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzf = zzatkVarZzb.zzf();
                entry = (Map.Entry) itZzf.next();
                it = itZzf;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = this.zzc;
        Unsafe unsafe = zzb;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        while (i11 < iArr.length) {
            int iZzp = zzp(i11);
            int[] iArr2 = this.zzc;
            int iZzo = zzo(iZzp);
            int i12 = iArr2[i11];
            if (iZzo <= 17) {
                int i13 = iArr2[i11 + 2];
                int i14 = i13 & 1048575;
                if (i14 != i9) {
                    i10 = i14 == 1048575 ? 0 : unsafe.getInt(obj, i14);
                    i9 = i14;
                } else {
                    entry = entry;
                }
                i8 = 1 << (i13 >>> 20);
                i7 = i10;
                entry2 = entry;
            } else {
                i7 = i10;
                entry2 = entry;
                i8 = 0;
            }
            int i15 = i9;
            while (entry2 != null && this.zzo.zza(entry2) <= i12) {
                this.zzo.zzj(zzasyVar, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j7 = iZzp & 1048575;
            switch (iZzo) {
                case 0:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzf(i12, zzawx.zza(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 1:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzo(i12, zzawx.zzb(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 2:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzt(i12, unsafe.getLong(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 3:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzK(i12, unsafe.getLong(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 4:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzr(i12, unsafe.getInt(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 5:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzm(i12, unsafe.getLong(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 6:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzk(i12, unsafe.getInt(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 7:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzb(i12, zzawx.zzw(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 8:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzO(i12, unsafe.getObject(obj, j7), zzasyVar);
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 9:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzv(i12, unsafe.getObject(obj, j7), zzs(i11));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 10:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzd(i12, (zzask) unsafe.getObject(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 11:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzI(i12, unsafe.getInt(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 12:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzi(i12, unsafe.getInt(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 13:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzx(i12, unsafe.getInt(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 14:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzz(i12, unsafe.getLong(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 15:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzB(i12, unsafe.getInt(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 16:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzD(i12, unsafe.getLong(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 17:
                    it = it;
                    iArr = iArr;
                    if (zzJ(obj, i11, i15, i7, i8)) {
                        zzasyVar.zzq(i12, unsafe.getObject(obj, j7), zzs(i11));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 18:
                    z6 = false;
                    zzavv.zzv(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, false);
                    it = it;
                    iArr = iArr;
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 19:
                    z6 = false;
                    zzavv.zzz(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, false);
                    it = it;
                    iArr = iArr;
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 20:
                    z6 = false;
                    zzavv.zzB(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, false);
                    it = it;
                    iArr = iArr;
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 21:
                    z6 = false;
                    zzavv.zzH(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, false);
                    it = it;
                    iArr = iArr;
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 22:
                    z6 = false;
                    zzavv.zzA(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, false);
                    it = it;
                    iArr = iArr;
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 23:
                    z6 = false;
                    zzavv.zzy(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, false);
                    it = it;
                    iArr = iArr;
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 24:
                    z6 = false;
                    zzavv.zzx(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, false);
                    it = it;
                    iArr = iArr;
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 25:
                    z6 = false;
                    zzavv.zzu(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, false);
                    it = it;
                    iArr = iArr;
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 26:
                    int i16 = this.zzc[i11];
                    List list = (List) unsafe.getObject(obj, j7);
                    int i17 = zzavv.zza;
                    if (list != null && !list.isEmpty()) {
                        zzasyVar.zzH(i16, list);
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 27:
                    int i18 = this.zzc[i11];
                    List list2 = (List) unsafe.getObject(obj, j7);
                    zzavt zzavtVarZzs = zzs(i11);
                    int i19 = zzavv.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i20 = 0; i20 < list2.size(); i20++) {
                            zzasyVar.zzv(i18, list2.get(i20), zzavtVarZzs);
                        }
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 28:
                    int i21 = this.zzc[i11];
                    List list3 = (List) unsafe.getObject(obj, j7);
                    int i22 = zzavv.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzasyVar.zze(i21, list3);
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 29:
                    z7 = false;
                    zzavv.zzG(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, false);
                    it = it;
                    iArr = iArr;
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 30:
                    z7 = false;
                    zzavv.zzw(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, false);
                    it = it;
                    iArr = iArr;
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 31:
                    z7 = false;
                    zzavv.zzC(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, false);
                    it = it;
                    iArr = iArr;
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 32:
                    z7 = false;
                    zzavv.zzD(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, false);
                    it = it;
                    iArr = iArr;
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 33:
                    z7 = false;
                    zzavv.zzE(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, false);
                    it = it;
                    iArr = iArr;
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 34:
                    z7 = false;
                    zzavv.zzF(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, false);
                    it = it;
                    iArr = iArr;
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 35:
                    zzavv.zzv(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, true);
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 36:
                    zzavv.zzz(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, true);
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 37:
                    zzavv.zzB(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, true);
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 38:
                    zzavv.zzH(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, true);
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 39:
                    zzavv.zzA(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, true);
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 40:
                    zzavv.zzy(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, true);
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 41:
                    zzavv.zzx(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, true);
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 42:
                    zzavv.zzu(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, true);
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 43:
                    zzavv.zzG(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, true);
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 44:
                    zzavv.zzw(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, true);
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 45:
                    zzavv.zzC(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, true);
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 46:
                    zzavv.zzD(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, true);
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 47:
                    zzavv.zzE(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, true);
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 48:
                    zzavv.zzF(this.zzc[i11], (List) unsafe.getObject(obj, j7), zzasyVar, true);
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 49:
                    int i23 = this.zzc[i11];
                    List list4 = (List) unsafe.getObject(obj, j7);
                    zzavt zzavtVarZzs2 = zzs(i11);
                    int i24 = zzavv.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i25 = 0; i25 < list4.size(); i25++) {
                            zzasyVar.zzq(i23, list4.get(i25), zzavtVarZzs2);
                        }
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j7) != null) {
                        throw null;
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 51:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzf(i12, zzk(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 52:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzo(i12, zzl(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 53:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzt(i12, zzq(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 54:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzK(i12, zzq(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 55:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzr(i12, zzm(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 56:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzm(i12, zzq(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 57:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzk(i12, zzm(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 58:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzb(i12, zzN(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 59:
                    if (zzM(obj, i12, i11)) {
                        zzO(i12, unsafe.getObject(obj, j7), zzasyVar);
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 60:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzv(i12, unsafe.getObject(obj, j7), zzs(i11));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 61:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzd(i12, (zzask) unsafe.getObject(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 62:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzI(i12, zzm(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 63:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzi(i12, zzm(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 64:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzx(i12, zzm(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 65:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzz(i12, zzq(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 66:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzB(i12, zzm(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 67:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzD(i12, zzq(obj, j7));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                case 68:
                    if (zzM(obj, i12, i11)) {
                        zzasyVar.zzq(i12, unsafe.getObject(obj, j7), zzs(i11));
                    }
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
                default:
                    i11 += 3;
                    i9 = i15;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i10 = i7;
                    break;
            }
        }
        Iterator it2 = it;
        while (entry != null) {
            this.zzo.zzj(zzasyVar, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        zzawn zzawnVar = this.zzn;
        zzawnVar.zzs(zzawnVar.zzd(obj), zzasyVar);
    }
}
