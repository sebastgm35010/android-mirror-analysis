package com.google.android.libraries.places.internal;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzob extends zznt implements Set {

    @CheckForNull
    private transient zznx zza;

    zzob() {
    }

    static int zzh(int i7) {
        int iMax = Math.max(i7, 2);
        if (iMax >= 751619276) {
            zzmt.zzf(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    public static zzob zzj(Collection collection) {
        if ((collection instanceof zzob) && !(collection instanceof SortedSet)) {
            zzob zzobVar = (zzob) collection;
            if (!zzobVar.zzf()) {
                return zzobVar;
            }
        }
        Object[] array = collection.toArray();
        return zzr(array.length, array);
    }

    public static zzob zzk() {
        return zzos.zza;
    }

    public static zzob zzl(Object obj) {
        return new zzou(obj);
    }

    public static zzob zzm(Object obj, Object obj2) {
        return zzr(2, obj, obj2);
    }

    public static zzob zzn(Object obj, Object obj2, Object obj3, Object obj4) {
        return zzr(4, "http", "https", "mailto", "ftp");
    }

    public static zzob zzo(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return zzr(5, MimeTypes.BASE_TYPE_AUDIO, "img", "input", "source", "video");
    }

    @SafeVarargs
    public static zzob zzp(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        int length = objArr.length;
        int i7 = length + 6;
        Object[] objArr2 = new Object[i7];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, length);
        return zzr(i7, objArr2);
    }

    private static zzob zzr(int i7, Object... objArr) {
        if (i7 == 0) {
            return zzos.zza;
        }
        if (i7 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new zzou(obj);
        }
        int iZzh = zzh(i7);
        Object[] objArr2 = new Object[iZzh];
        int i8 = iZzh - 1;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            Object obj2 = objArr[i11];
            zzoi.zza(obj2, i11);
            int iHashCode = obj2.hashCode();
            int iZza = zznq.zza(iHashCode);
            while (true) {
                int i12 = iZza & i8;
                Object obj3 = objArr2[i12];
                if (obj3 == null) {
                    objArr[i10] = obj2;
                    objArr2[i12] = obj2;
                    i9 += iHashCode;
                    i10++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iZza++;
            }
        }
        Arrays.fill(objArr, i10, i7, (Object) null);
        if (i10 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new zzou(obj4);
        }
        if (zzh(i10) < iZzh / 2) {
            return zzr(i10, objArr);
        }
        int length = objArr.length;
        if (i10 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i10);
        }
        return new zzos(objArr, i9, objArr2, i8, i10);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzob) && zzq() && ((zzob) obj).zzq() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzot.zza(this);
    }

    @Override // com.google.android.libraries.places.internal.zznt
    public zznx zzd() {
        zznx zznxVar = this.zza;
        if (zznxVar != null) {
            return zznxVar;
        }
        zznx zznxVarZzi = zzi();
        this.zza = zznxVarZzi;
        return zznxVarZzi;
    }

    @Override // com.google.android.libraries.places.internal.zznt, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: zze */
    public abstract zzox iterator();

    zznx zzi() {
        Object[] array = toArray();
        int i7 = zznx.zzd;
        return zznx.zzi(array, array.length);
    }

    boolean zzq() {
        return false;
    }
}
