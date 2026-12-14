package com.google.android.libraries.places.internal;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmt {
    public static int zza(int i7, int i8, String str) {
        String strZzb;
        if (i7 >= 0 && i7 < i8) {
            return i7;
        }
        if (i7 < 0) {
            strZzb = zznb.zzb("%s (%s) must not be negative", "index", Integer.valueOf(i7));
        } else {
            if (i8 < 0) {
                throw new IllegalArgumentException("negative size: " + i8);
            }
            strZzb = zznb.zzb("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i7), Integer.valueOf(i8));
        }
        throw new IndexOutOfBoundsException(strZzb);
    }

    public static int zzb(int i7, int i8, String str) {
        if (i7 < 0 || i7 > i8) {
            throw new IndexOutOfBoundsException(zzt(i7, i8, "index"));
        }
        return i7;
    }

    public static Object zzc(@CheckForNull Object obj, @CheckForNull Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException((String) obj2);
    }

    public static Object zzd(@CheckForNull Object obj, String str, @CheckForNull Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(zznb.zzb(str, obj2));
    }

    public static void zze(boolean z6) {
        if (!z6) {
            throw new IllegalArgumentException();
        }
    }

    public static void zzf(boolean z6, @CheckForNull Object obj) {
        if (!z6) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void zzg(boolean z6, String str, char c7) {
        if (!z6) {
            throw new IllegalArgumentException(zznb.zzb(str, Character.valueOf(c7)));
        }
    }

    public static void zzh(boolean z6, String str, int i7) {
        if (!z6) {
            throw new IllegalArgumentException(zznb.zzb(str, Integer.valueOf(i7)));
        }
    }

    public static void zzi(boolean z6, String str, long j7) {
        if (!z6) {
            throw new IllegalArgumentException(zznb.zzb(str, Long.valueOf(j7)));
        }
    }

    public static void zzj(boolean z6, String str, @CheckForNull Object obj) {
        if (!z6) {
            throw new IllegalArgumentException(zznb.zzb(str, obj));
        }
    }

    public static void zzk(boolean z6, String str, int i7, @CheckForNull Object obj) {
        if (!z6) {
            throw new IllegalArgumentException(zznb.zzb(str, 4800, obj));
        }
    }

    public static void zzl(boolean z6, @CheckForNull String str, @CheckForNull Object obj, @CheckForNull Object obj2) {
        if (!z6) {
            throw new IllegalArgumentException(zznb.zzb(str, obj, obj2));
        }
    }

    public static void zzm(boolean z6, String str, @CheckForNull Object obj, @CheckForNull Object obj2, @CheckForNull Object obj3) {
        if (!z6) {
            throw new IllegalArgumentException(zznb.zzb(str, obj, obj2, obj3));
        }
    }

    public static void zzn(int i7, int i8, int i9) {
        String strZzt;
        if (i7 < 0 || i8 < i7 || i8 > i9) {
            if (i7 < 0 || i7 > i9) {
                strZzt = zzt(i7, i9, "start index");
            } else {
                strZzt = (i8 < 0 || i8 > i9) ? zzt(i8, i9, "end index") : zznb.zzb("end index (%s) must not be less than start index (%s)", Integer.valueOf(i8), Integer.valueOf(i7));
            }
            throw new IndexOutOfBoundsException(strZzt);
        }
    }

    public static void zzo(boolean z6) {
        if (!z6) {
            throw new IllegalStateException();
        }
    }

    public static void zzp(boolean z6, @CheckForNull Object obj) {
        if (!z6) {
            throw new IllegalStateException((String) obj);
        }
    }

    public static void zzq(boolean z6, String str, int i7) {
        if (!z6) {
            throw new IllegalStateException(zznb.zzb(str, Integer.valueOf(i7)));
        }
    }

    public static void zzr(boolean z6, String str, @CheckForNull Object obj) {
        if (!z6) {
            throw new IllegalStateException(zznb.zzb(str, obj));
        }
    }

    public static void zzs(boolean z6, String str, @CheckForNull Object obj, @CheckForNull Object obj2, @CheckForNull Object obj3) {
        if (!z6) {
            throw new IllegalStateException(zznb.zzb(str, obj, obj2, obj3));
        }
    }

    private static String zzt(int i7, int i8, String str) {
        if (i7 < 0) {
            return zznb.zzb("%s (%s) must not be negative", str, Integer.valueOf(i7));
        }
        if (i8 >= 0) {
            return zznb.zzb("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i7), Integer.valueOf(i8));
        }
        throw new IllegalArgumentException("negative size: " + i8);
    }
}
