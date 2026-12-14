package com.google.android.libraries.places.internal;

import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public final class zzazq {
    static final zzmh zza = zzmh.zzb(',');
    private static final zzazq zzb = new zzazq(zzaza.zza, false, new zzazq(new zzayz(), true, new zzazq()));
    private final Map zzc;
    private final byte[] zzd;

    private zzazq() {
        this.zzc = new LinkedHashMap(0);
        this.zzd = new byte[0];
    }

    public static zzazq zzb() {
        return zzb;
    }

    @Nullable
    public final zzazo zza(String str) {
        zzazp zzazpVar = (zzazp) this.zzc.get(str);
        if (zzazpVar != null) {
            return zzazpVar.zza;
        }
        return null;
    }

    final byte[] zzc() {
        return this.zzd;
    }

    private zzazq(zzazo zzazoVar, boolean z6, zzazq zzazqVar) {
        String strZzb = zzazoVar.zzb();
        zzmt.zzf(!strZzb.contains(","), "Comma is currently not allowed in message encoding");
        int size = zzazqVar.zzc.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(zzazqVar.zzc.containsKey(zzazoVar.zzb()) ? size : size + 1);
        for (zzazp zzazpVar : zzazqVar.zzc.values()) {
            String strZzb2 = zzazpVar.zza.zzb();
            if (!strZzb2.equals(strZzb)) {
                linkedHashMap.put(strZzb2, new zzazp(zzazpVar.zza, zzazpVar.zzb));
            }
        }
        linkedHashMap.put(strZzb, new zzazp(zzazoVar, z6));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.zzc = mapUnmodifiableMap;
        zzmh zzmhVar = zza;
        HashSet hashSet = new HashSet(mapUnmodifiableMap.size());
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            if (((zzazp) entry.getValue()).zzb) {
                hashSet.add((String) entry.getKey());
            }
        }
        this.zzd = zzmhVar.zzf(Collections.unmodifiableSet(hashSet)).getBytes(Charset.forName(C.ASCII_NAME));
    }
}
