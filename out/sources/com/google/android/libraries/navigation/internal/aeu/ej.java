package com.google.android.libraries.navigation.internal.aeu;

import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ej {
    private ej() {
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x004c, please report this as an issue */
    public static Set a(Map map, String str) {
        com.google.android.libraries.navigation.internal.aer.ci ciVar;
        com.google.android.libraries.navigation.internal.aer.cl clVarB;
        List listF = br.f(map, str);
        if (listF == null) {
            return null;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(com.google.android.libraries.navigation.internal.aer.ci.class);
        for (Object obj : listF) {
            if (obj instanceof Double) {
                Double d7 = (Double) obj;
                int iIntValue = d7.intValue();
                com.google.android.libraries.navigation.internal.ya.ca.b(((double) iIntValue) == d7.doubleValue(), "Status code %s is not integral", obj);
                if (iIntValue >= 0) {
                    List list = com.google.android.libraries.navigation.internal.aer.cl.f18428a;
                    if (iIntValue >= list.size()) {
                        clVarB = com.google.android.libraries.navigation.internal.aer.cl.f18430c.b("Unknown code " + iIntValue);
                    } else {
                        clVarB = (com.google.android.libraries.navigation.internal.aer.cl) list.get(iIntValue);
                    }
                } else {
                    clVarB = com.google.android.libraries.navigation.internal.aer.cl.f18430c.b("Unknown code " + iIntValue);
                }
                ciVar = clVarB.f18435g;
                com.google.android.libraries.navigation.internal.ya.ca.b(ciVar.f18427r == d7.intValue(), "Status code %s is not valid", obj);
            } else {
                if (!(obj instanceof String)) {
                    throw new com.google.android.libraries.navigation.internal.ya.cb("Can not convert status code " + String.valueOf(obj) + " to Status.Code, because its type is " + String.valueOf(obj.getClass()));
                }
                try {
                    ciVar = (com.google.android.libraries.navigation.internal.aer.ci) Enum.valueOf(com.google.android.libraries.navigation.internal.aer.ci.class, (String) obj);
                } catch (IllegalArgumentException e7) {
                    throw new com.google.android.libraries.navigation.internal.ya.cb(com.google.android.libraries.navigation.internal.b.b.e(obj, "Status code ", " is not valid"), e7);
                }
            }
            enumSetNoneOf.add(ciVar);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }
}
