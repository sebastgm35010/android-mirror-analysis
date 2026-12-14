package com.carbit.carboxcore.core.system.pm;

import android.content.Intent;
import android.net.Uri;
import android.util.ArrayMap;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.core.system.pm.BPackage.IntentInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.carbit.carboxcore.core.system.pm.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public abstract class lLi1LL<F extends BPackage.IntentInfo, R> {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final ArrayMap<String, F[]> f1145O8oO888 = new ArrayMap<>();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final ArrayMap<String, F[]> f1147Ooo = new ArrayMap<>();

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final ArrayMap<String, F[]> f1146O8 = new ArrayMap<>();

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final ArrayMap<String, F[]> f1148o0o0 = new ArrayMap<>();

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final ArrayMap<String, F[]> f1149oO = new ArrayMap<>();
    public final ArrayMap<String, F[]> Oo0 = new ArrayMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public R mo1046O8oO888(F f7, int i7, int i8) {
        return f7;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public abstract boolean mo1050O8oO888(String str, F f7);

    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public abstract F[] mo1052O8oO888(int i7);

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m1181O8(F f7) {
        m1184o0o0(f7);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final int m1182Ooo(F f7) {
        String strIntern;
        Iterator<String> itTypesIterator = f7.f1054O8oO888.typesIterator();
        if (itTypesIterator == null) {
            return 0;
        }
        int i7 = 0;
        while (itTypesIterator.hasNext()) {
            String next = itTypesIterator.next();
            i7++;
            int iIndexOf = next.indexOf(47);
            if (iIndexOf > 0) {
                strIntern = next.substring(0, iIndexOf).intern();
            } else {
                strIntern = next;
                next = next + "/*";
            }
            m1178O8oO888((ArrayMap) this.f1145O8oO888, next, (BPackage.IntentInfo) f7);
            m1178O8oO888((ArrayMap) (iIndexOf > 0 ? this.f1147Ooo : this.f1146O8), strIntern, (BPackage.IntentInfo) f7);
        }
        return i7;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public void m1184o0o0(F f7) {
        int iM1183Ooo = m1183Ooo(f7, f7.f1054O8oO888.schemesIterator(), this.f1148o0o0, "      Scheme: ");
        int iM1185oO = m1185oO(f7);
        if (iM1183Ooo == 0 && iM1185oO == 0) {
            m1183Ooo(f7, f7.f1054O8oO888.actionsIterator(), this.f1149oO, "      Action: ");
        }
        if (iM1185oO != 0) {
            m1183Ooo(f7, f7.f1054O8oO888.actionsIterator(), this.Oo0, "      TypedAction: ");
        }
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final int m1185oO(F f7) {
        String strIntern;
        Iterator<String> itTypesIterator = f7.f1054O8oO888.typesIterator();
        if (itTypesIterator == null) {
            return 0;
        }
        int i7 = 0;
        while (itTypesIterator.hasNext()) {
            String next = itTypesIterator.next();
            i7++;
            int iIndexOf = next.indexOf(47);
            if (iIndexOf > 0) {
                strIntern = next.substring(0, iIndexOf).intern();
            } else {
                strIntern = next;
                next = next + "/*";
            }
            m1179O8oO888((ArrayMap) this.f1145O8oO888, next, (Object) f7);
            m1179O8oO888((ArrayMap) (iIndexOf > 0 ? this.f1147Ooo : this.f1146O8), strIntern, (Object) f7);
        }
        return i7;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo1048O8oO888(F f7, List<R> list) {
        return true;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final int m1183Ooo(F f7, Iterator<String> it, ArrayMap<String, F[]> arrayMap, String str) {
        int i7 = 0;
        if (it == null) {
            return 0;
        }
        while (it.hasNext()) {
            i7++;
            m1179O8oO888((ArrayMap) arrayMap, it.next(), (Object) f7);
        }
        return i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m1178O8oO888(ArrayMap<String, F[]> arrayMap, String str, F f7) {
        BPackage.IntentInfo[] intentInfoArr = (BPackage.IntentInfo[]) arrayMap.get(str);
        if (intentInfoArr == null) {
            BPackage.IntentInfo[] intentInfoArrMo1052O8oO888 = mo1052O8oO888(2);
            arrayMap.put(str, intentInfoArrMo1052O8oO888);
            intentInfoArrMo1052O8oO888[0] = f7;
            return;
        }
        int length = intentInfoArr.length;
        int i7 = length;
        while (i7 > 0 && intentInfoArr[i7 - 1] == null) {
            i7--;
        }
        if (i7 < length) {
            intentInfoArr[i7] = f7;
            return;
        }
        BPackage.IntentInfo[] intentInfoArrMo1052O8oO889 = mo1052O8oO888((length * 3) / 2);
        System.arraycopy(intentInfoArr, 0, intentInfoArrMo1052O8oO889, 0, length);
        intentInfoArrMo1052O8oO889[length] = f7;
        arrayMap.put(str, intentInfoArrMo1052O8oO889);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m1180O8oO888(F f7) {
        int iM1174O8oO888 = m1174O8oO888(f7, f7.f1054O8oO888.schemesIterator(), this.f1148o0o0, "      Scheme: ");
        int iM1182Ooo = m1182Ooo(f7);
        if (iM1174O8oO888 == 0 && iM1182Ooo == 0) {
            m1174O8oO888(f7, f7.f1054O8oO888.actionsIterator(), this.f1149oO, "      Action: ");
        }
        if (iM1182Ooo != 0) {
            m1174O8oO888(f7, f7.f1054O8oO888.actionsIterator(), this.Oo0, "      TypedAction: ");
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m1177O8oO888(Intent intent, com.carbit.carbox.CBCore.k.IL1Iii<String> iL1Iii, boolean z6, boolean z7, String str, String str2, F[] fArr, List<R> list, int i7) {
        String str3;
        F f7;
        String str4;
        Uri uri;
        String str5;
        String str6;
        F[] fArr2 = fArr;
        String action = intent.getAction();
        Uri data = intent.getData();
        String str7 = intent.getPackage();
        int length = fArr2 != null ? fArr2.length : 0;
        int i8 = 0;
        boolean z8 = false;
        while (i8 < length && (f7 = fArr2[i8]) != null) {
            if (z6) {
                LlLLL.m700oO("IntentResolver", "Matching against filter " + f7);
            }
            if (str7 != null && !mo1050O8oO888(str7, f7)) {
                if (z6) {
                    str6 = "  Filter is not from package " + str7 + "; skipping";
                    LlLLL.m700oO("IntentResolver", str6);
                }
                str4 = action;
                uri = data;
            } else if (mo1048O8oO888(f7, list)) {
                str4 = action;
                uri = data;
                int iMatch = f7.f1054O8oO888.match(action, str, str2, data, iL1Iii, "IntentResolver");
                if (iMatch >= 0) {
                    if (z6) {
                        LlLLL.m700oO("IntentResolver", "  Filter matched!  match=0x" + Integer.toHexString(iMatch) + " hasDefault=" + f7.f1054O8oO888.hasCategory("android.intent.category.DEFAULT"));
                    }
                    if (!z7 || f7.f1054O8oO888.hasCategory("android.intent.category.DEFAULT")) {
                        R rMo1046O8oO888 = mo1046O8oO888(f7, iMatch, i7);
                        if (z6) {
                            LlLLL.m700oO("IntentResolver", "    Created result: " + rMo1046O8oO888);
                        }
                        if (rMo1046O8oO888 != null) {
                            list.add(rMo1046O8oO888);
                        }
                    } else {
                        z8 = true;
                    }
                } else if (z6) {
                    if (iMatch == -4) {
                        str5 = "category";
                    } else if (iMatch == -3) {
                        str5 = "action";
                    } else if (iMatch != -2) {
                        str5 = iMatch != -1 ? "unknown reason" : "type";
                    } else {
                        str5 = "data";
                    }
                    LlLLL.m700oO("IntentResolver", "  Filter did not match: " + str5);
                }
            } else {
                if (z6) {
                    str6 = "  Filter's target already added";
                    LlLLL.m700oO("IntentResolver", str6);
                }
                str4 = action;
                uri = data;
            }
            i8++;
            fArr2 = fArr;
            action = str4;
            data = uri;
        }
        if (z6 && z8) {
            if (list.size() == 0) {
                str3 = "resolveIntent failed: found match, but none with CATEGORY_DEFAULT";
            } else if (list.size() <= 1) {
                return;
            } else {
                str3 = "resolveIntent: multiple matches, only some with CATEGORY_DEFAULT";
            }
            LlLLL.m700oO("IntentResolver", str3);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.k.IL1Iii<String> m1173O8oO888(Intent intent) {
        Set<String> categories = intent.getCategories();
        if (categories == null) {
            return null;
        }
        return new com.carbit.carbox.CBCore.k.IL1Iii<>((String[]) categories.toArray(new String[0]));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x012b  */
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public List<R> m1175O8oO888(Intent intent, String str, boolean z6, int i7) {
        F[] fArr;
        F[] fArr2;
        F[] fArr3;
        F[] fArr4;
        int iIndexOf;
        String scheme = intent.getScheme();
        ArrayList arrayList = new ArrayList();
        boolean z7 = (intent.getFlags() & 8) != 0;
        if (z7) {
            LlLLL.m700oO("IntentResolver", "Resolving type=" + str + " scheme=" + scheme + " defaultOnly=" + z6 + " userId=" + i7 + " of " + intent);
        }
        if (str == null || (iIndexOf = str.indexOf(47)) <= 0) {
            fArr = null;
            fArr2 = null;
            fArr3 = null;
        } else {
            String strSubstring = str.substring(0, iIndexOf);
            if (strSubstring.equals("*")) {
                if (intent.getAction() != null) {
                    fArr = this.Oo0.get(intent.getAction());
                    if (z7) {
                        LlLLL.m700oO("IntentResolver", "Typed Action list: " + Arrays.toString(fArr));
                    }
                } else {
                    fArr = null;
                }
                fArr2 = null;
                fArr3 = null;
            } else {
                fArr = (str.length() == iIndexOf + 2 && str.charAt(iIndexOf + 1) == '*') ? this.f1147Ooo.get(strSubstring) : this.f1145O8oO888.get(str);
                if (z7) {
                    LlLLL.m700oO("IntentResolver", "First type cut: " + Arrays.toString(fArr));
                }
                F[] fArr5 = this.f1146O8.get(strSubstring);
                if (z7) {
                    LlLLL.m700oO("IntentResolver", "Second type cut: " + Arrays.toString(fArr5));
                }
                F[] fArr6 = this.f1146O8.get("*");
                if (z7) {
                    LlLLL.m700oO("IntentResolver", "Third type cut: " + Arrays.toString(fArr6));
                }
                fArr2 = fArr5;
                fArr3 = fArr6;
            }
        }
        if (scheme != null) {
            F[] fArr7 = this.f1148o0o0.get(scheme);
            if (z7) {
                LlLLL.m700oO("IntentResolver", "Scheme list: " + Arrays.toString(fArr7));
            }
            fArr4 = fArr7;
        } else {
            fArr4 = null;
        }
        if (str == null && scheme == null && intent.getAction() != null) {
            fArr = this.f1149oO.get(intent.getAction());
            if (z7) {
                LlLLL.m700oO("IntentResolver", "Action list: " + Arrays.toString(fArr));
            }
        }
        BPackage.IntentInfo[] intentInfoArr = fArr;
        com.carbit.carbox.CBCore.k.IL1Iii<String> iL1IiiM1173O8oO888 = m1173O8oO888(intent);
        if (intentInfoArr != null) {
            m1177O8oO888(intent, iL1IiiM1173O8oO888, z7, z6, str, scheme, intentInfoArr, arrayList, i7);
        }
        if (fArr2 != null) {
            m1177O8oO888(intent, iL1IiiM1173O8oO888, z7, z6, str, scheme, fArr2, arrayList, i7);
        }
        if (fArr3 != null) {
            m1177O8oO888(intent, iL1IiiM1173O8oO888, z7, z6, str, scheme, fArr3, arrayList, i7);
        }
        if (fArr4 != null) {
            m1177O8oO888(intent, iL1IiiM1173O8oO888, z7, z6, str, scheme, fArr4, arrayList, i7);
        }
        if (z7) {
            LlLLL.m700oO(r9, "Final result list:");
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                LlLLL.m700oO("IntentResolver", "  " + arrayList.get(i8));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public List<R> m1176O8oO888(Intent intent, String str, boolean z6, ArrayList<F[]> arrayList, int i7) {
        ArrayList arrayList2 = new ArrayList();
        boolean z7 = (intent.getFlags() & 8) != 0;
        com.carbit.carbox.CBCore.k.IL1Iii<String> iL1IiiM1173O8oO888 = m1173O8oO888(intent);
        String scheme = intent.getScheme();
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            m1177O8oO888(intent, iL1IiiM1173O8oO888, z7, z6, str, scheme, arrayList.get(i8), arrayList2, i7);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m1174O8oO888(F f7, Iterator<String> it, ArrayMap<String, F[]> arrayMap, String str) {
        int i7 = 0;
        if (it == null) {
            return 0;
        }
        while (it.hasNext()) {
            i7++;
            m1178O8oO888((ArrayMap) arrayMap, it.next(), (BPackage.IntentInfo) f7);
        }
        return i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m1179O8oO888(ArrayMap<String, F[]> arrayMap, String str, Object obj) {
        BPackage.IntentInfo[] intentInfoArr = (BPackage.IntentInfo[]) arrayMap.get(str);
        if (intentInfoArr != null) {
            int length = intentInfoArr.length - 1;
            while (length >= 0 && intentInfoArr[length] == null) {
                length--;
            }
            int i7 = length;
            while (length >= 0) {
                if (intentInfoArr[length] == obj) {
                    int i8 = i7 - length;
                    if (i8 > 0) {
                        System.arraycopy(intentInfoArr, length + 1, intentInfoArr, length, i8);
                    }
                    intentInfoArr[i7] = null;
                    i7--;
                }
                length--;
            }
            if (i7 < 0) {
                arrayMap.remove(str);
            } else if (i7 < intentInfoArr.length / 2) {
                BPackage.IntentInfo[] intentInfoArrMo1052O8oO888 = mo1052O8oO888(i7 + 2);
                System.arraycopy(intentInfoArr, 0, intentInfoArrMo1052O8oO888, 0, i7 + 1);
                arrayMap.put(str, intentInfoArrMo1052O8oO888);
            }
        }
    }
}
