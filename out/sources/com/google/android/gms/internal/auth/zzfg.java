package com.google.android.gms.internal.auth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzfg extends zzfk {
    private static final Class zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* synthetic */ zzfg(zzff zzffVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.auth.zzfk
    final void zza(Object obj, long j7) {
        Object objUnmodifiableList;
        List list = (List) zzhi.zzf(obj, j7);
        if (list instanceof zzfe) {
            objUnmodifiableList = ((zzfe) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzgd) && (list instanceof zzey)) {
                zzey zzeyVar = (zzey) list;
                if (zzeyVar.zzc()) {
                    zzeyVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzhi.zzp(obj, j7, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.auth.zzfk
    final void zzb(Object obj, Object obj2, long j7) {
        List list;
        List list2;
        List listZzd;
        List list3 = (List) zzhi.zzf(obj2, j7);
        int size = list3.size();
        List list4 = (List) zzhi.zzf(obj, j7);
        if (list4.isEmpty()) {
            if (list4 instanceof zzfe) {
                listZzd = new zzfd(size);
            } else {
                listZzd = ((list4 instanceof zzgd) && (list4 instanceof zzey)) ? ((zzey) list4).zzd(size) : new ArrayList(size);
            }
            zzhi.zzp(obj, j7, listZzd);
            list2 = listZzd;
        } else {
            if (zza.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                zzhi.zzp(obj, j7, arrayList);
                list = arrayList;
            } else if (list4 instanceof zzhd) {
                zzfd zzfdVar = new zzfd(list4.size() + size);
                zzfdVar.addAll(zzfdVar.size(), (zzhd) list4);
                zzhi.zzp(obj, j7, zzfdVar);
                list = zzfdVar;
            } else {
                boolean z6 = list4 instanceof zzgd;
                list2 = list4;
                if (z6) {
                    boolean z7 = list4 instanceof zzey;
                    list2 = list4;
                    if (z7) {
                        zzey zzeyVar = (zzey) list4;
                        list2 = list4;
                        if (!zzeyVar.zzc()) {
                            zzey zzeyVarZzd = zzeyVar.zzd(list4.size() + size);
                            zzhi.zzp(obj, j7, zzeyVarZzd);
                            list2 = zzeyVarZzd;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        zzhi.zzp(obj, j7, list3);
    }

    private zzfg() {
        super(null);
    }
}
