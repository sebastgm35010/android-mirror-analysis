package com.google.android.libraries.places.internal;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzawx {
    static final long zza;
    static final boolean zzb;
    private static final Unsafe zzc;
    private static final Class zzd;
    private static final boolean zze;
    private static final zzaww zzf;
    private static final boolean zzg;
    private static final boolean zzh;

    /* JADX WARN: Code duplicated, block: B:11:0x003e  */
    static {
        boolean z6;
        boolean z7;
        zzaww zzawwVar;
        Unsafe unsafeZzg = zzg();
        zzc = unsafeZzg;
        int i7 = zzarx.zza;
        zzd = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean zZzv = zzv(cls);
        zze = zZzv;
        boolean zZzv2 = zzv(Integer.TYPE);
        zzaww zzawuVar = null;
        if (unsafeZzg != null) {
            if (zZzv) {
                zzawuVar = new zzawv(unsafeZzg);
            } else if (zZzv2) {
                zzawuVar = new zzawu(unsafeZzg);
            }
        }
        zzf = zzawuVar;
        if (zzawuVar == null) {
            z6 = false;
        } else {
            try {
                Class<?> cls2 = zzawuVar.zza.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls);
                if (zzB() == null) {
                    z6 = false;
                } else {
                    z6 = true;
                }
            } catch (Throwable th) {
                zzh(th);
            }
        }
        zzg = z6;
        zzaww zzawwVar2 = zzf;
        if (zzawwVar2 == null) {
            z7 = false;
        } else {
            try {
                Class<?> cls3 = zzawwVar2.zza.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("arrayBaseOffset", Class.class);
                cls3.getMethod("arrayIndexScale", Class.class);
                Class<?> cls4 = Long.TYPE;
                cls3.getMethod("getInt", Object.class, cls4);
                cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
                cls3.getMethod("getLong", Object.class, cls4);
                cls3.getMethod("putLong", Object.class, cls4, cls4);
                cls3.getMethod("getObject", Object.class, cls4);
                cls3.getMethod("putObject", Object.class, cls4, Object.class);
                z7 = true;
            } catch (Throwable th2) {
                zzh(th2);
                z7 = false;
            }
        }
        zzh = z7;
        zza = zzz(byte[].class);
        zzz(boolean[].class);
        zzA(boolean[].class);
        zzz(int[].class);
        zzA(int[].class);
        zzz(long[].class);
        zzA(long[].class);
        zzz(float[].class);
        zzA(float[].class);
        zzz(double[].class);
        zzA(double[].class);
        zzz(Object[].class);
        zzA(Object[].class);
        Field fieldZzB = zzB();
        if (fieldZzB != null && (zzawwVar = zzf) != null) {
            zzawwVar.zza.objectFieldOffset(fieldZzB);
        }
        zzb = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zzawx() {
    }

    private static int zzA(Class cls) {
        if (zzh) {
            return zzf.zza.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field zzB() {
        int i7 = zzarx.zza;
        Field fieldZzC = zzC(Buffer.class, "effectiveDirectAddress");
        if (fieldZzC != null) {
            return fieldZzC;
        }
        Field fieldZzC2 = zzC(Buffer.class, "address");
        if (fieldZzC2 == null || fieldZzC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZzC2;
    }

    private static Field zzC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzD(Object obj, long j7, byte b7) {
        zzaww zzawwVar = zzf;
        long j8 = (-4) & j7;
        int i7 = zzawwVar.zza.getInt(obj, j8);
        int i8 = ((~((int) j7)) & 3) << 3;
        zzawwVar.zza.putInt(obj, j8, ((255 & b7) << i8) | (i7 & (~(255 << i8))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzE(Object obj, long j7, byte b7) {
        zzaww zzawwVar = zzf;
        long j8 = (-4) & j7;
        int i7 = (((int) j7) & 3) << 3;
        zzawwVar.zza.putInt(obj, j8, ((255 & b7) << i7) | (zzawwVar.zza.getInt(obj, j8) & (~(255 << i7))));
    }

    static double zza(Object obj, long j7) {
        return zzf.zza(obj, j7);
    }

    static float zzb(Object obj, long j7) {
        return zzf.zzb(obj, j7);
    }

    static int zzc(Object obj, long j7) {
        return zzf.zza.getInt(obj, j7);
    }

    static long zzd(Object obj, long j7) {
        return zzf.zza.getLong(obj, j7);
    }

    static Object zze(Class cls) {
        try {
            return zzc.allocateInstance(cls);
        } catch (InstantiationException e7) {
            throw new IllegalStateException(e7);
        }
    }

    static Object zzf(Object obj, long j7) {
        return zzf.zza.getObject(obj, j7);
    }

    static Unsafe zzg() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzawt());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void zzh(Throwable th) {
        Logger.getLogger(zzawx.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void zzm(Object obj, long j7, boolean z6) {
        zzf.zzc(obj, j7, z6);
    }

    static void zzn(byte[] bArr, long j7, byte b7) {
        zzf.zzd(bArr, zza + j7, b7);
    }

    static void zzo(Object obj, long j7, double d7) {
        zzf.zze(obj, j7, d7);
    }

    static void zzp(Object obj, long j7, float f7) {
        zzf.zzf(obj, j7, f7);
    }

    static void zzq(Object obj, long j7, int i7) {
        zzf.zza.putInt(obj, j7, i7);
    }

    static void zzr(Object obj, long j7, long j8) {
        zzf.zza.putLong(obj, j7, j8);
    }

    static void zzs(Object obj, long j7, Object obj2) {
        zzf.zza.putObject(obj, j7, obj2);
    }

    static /* bridge */ /* synthetic */ boolean zzt(Object obj, long j7) {
        return ((byte) ((zzf.zza.getInt(obj, (-4) & j7) >>> ((int) (((~j7) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean zzu(Object obj, long j7) {
        return ((byte) ((zzf.zza.getInt(obj, (-4) & j7) >>> ((int) ((j7 & 3) << 3))) & 255)) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean zzv(Class cls) {
        int i7 = zzarx.zza;
        try {
            Class cls2 = zzd;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static boolean zzw(Object obj, long j7) {
        return zzf.zzg(obj, j7);
    }

    static boolean zzx() {
        return zzh;
    }

    static boolean zzy() {
        return zzg;
    }

    private static int zzz(Class cls) {
        if (zzh) {
            return zzf.zza.arrayBaseOffset(cls);
        }
        return -1;
    }
}
