package org.joda.time.format;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap f59607a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReferenceArray f59608b = new AtomicReferenceArray(25);

    private static b a(String str) {
        b bVar;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Invalid pattern specification");
        }
        ConcurrentHashMap concurrentHashMap = f59607a;
        b bVar2 = (b) concurrentHashMap.get(str);
        if (bVar2 != null) {
            return bVar2;
        }
        c cVar = new c();
        d(cVar, str);
        b bVarB0 = cVar.b0();
        return (concurrentHashMap.size() >= 500 || (bVar = (b) concurrentHashMap.putIfAbsent(str, bVarB0)) == null) ? bVarB0 : bVar;
    }

    public static b b(String str) {
        return a(str);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013 A[RETURN] */
    private static boolean c(String str) {
        int length = str.length();
        if (length > 0) {
            switch (str.charAt(0)) {
                case 'C':
                case 'D':
                case 'F':
                case 'H':
                case 'K':
                case 'S':
                case 'W':
                case 'Y':
                case 'c':
                case 'd':
                case 'e':
                case 'h':
                case 'k':
                case 'm':
                case 's':
                case 'w':
                case 'x':
                case 'y':
                    return true;
                case 'M':
                    if (length <= 2) {
                        return true;
                    }
                    break;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0112  */
    /* JADX WARN: Code duplicated, block: B:70:0x0121  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x012b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0131  */
    /* JADX WARN: Code duplicated, block: B:78:0x0135  */
    /* JADX WARN: Code duplicated, block: B:79:0x0139  */
    /* JADX WARN: Switch 'out' block B:57:0x00cd for B:37:0x005d already processed. Defaulting to fallback option. */
    private static void d(c cVar, String str) {
        int i7;
        boolean z6;
        int length = str.length();
        int[] iArr = new int[1];
        int i8 = 0;
        while (i8 < length) {
            iArr[0] = i8;
            String strE = e(str, iArr);
            int i9 = iArr[0];
            int length2 = strE.length();
            if (length2 == 0) {
                return;
            }
            char cCharAt = strE.charAt(0);
            if (cCharAt == '\'') {
                String strSubstring = strE.substring(1);
                if (strSubstring.length() == 1) {
                    cVar.x(strSubstring.charAt(0));
                } else {
                    cVar.y(new String(strSubstring));
                }
            } else if (cCharAt == 'K') {
                cVar.w(length2);
            } else if (cCharAt != 'M') {
                if (cCharAt == 'S') {
                    cVar.t(length2, length2);
                } else if (cCharAt == 'a') {
                    cVar.u();
                } else if (cCharAt == 'h') {
                    cVar.h(length2);
                } else if (cCharAt == 'k') {
                    cVar.g(length2);
                } else if (cCharAt == 'm') {
                    cVar.z(length2);
                } else if (cCharAt == 's') {
                    cVar.E(length2);
                } else if (cCharAt == 'G') {
                    cVar.o();
                } else if (cCharAt == 'H') {
                    cVar.v(length2);
                } else if (cCharAt == 'Y') {
                    if (length2 != 2) {
                        if (i9 + 1 < length) {
                            iArr[0] = iArr[0] + 1;
                            z6 = !c(e(str, iArr));
                            iArr[0] = iArr[0] - 1;
                        } else {
                            z6 = true;
                        }
                        if (cCharAt == 'x') {
                            cVar.O(new org.joda.time.b().g() - 30, z6);
                        } else {
                            cVar.N(new org.joda.time.b().f() - 30, z6);
                        }
                    } else {
                        i7 = 9;
                        if (i9 + 1 < length) {
                            iArr[0] = iArr[0] + 1;
                            i7 = c(e(str, iArr)) ? length2 : 9;
                            iArr[0] = iArr[0] - 1;
                        }
                        if (cCharAt != 'Y') {
                            cVar.T(length2, i7);
                        } else if (cCharAt != 'x') {
                            cVar.R(length2, i7);
                        } else if (cCharAt != 'y') {
                            cVar.S(length2, i7);
                        }
                    }
                } else if (cCharAt != 'Z') {
                    if (cCharAt == 'd') {
                        cVar.i(length2);
                    } else if (cCharAt != 'e') {
                        switch (cCharAt) {
                            case 'C':
                                cVar.f(length2, length2);
                                continue;
                            case 'D':
                                cVar.m(length2);
                                continue;
                            case 'E':
                                if (length2 < 4) {
                                    cVar.k();
                                } else {
                                    cVar.l();
                                    continue;
                                }
                                break;
                            default:
                                switch (cCharAt) {
                                    case 'w':
                                        cVar.Q(length2);
                                        break;
                                    case 'x':
                                    case 'y':
                                        if (length2 != 2) {
                                            i7 = 9;
                                            if (i9 + 1 < length) {
                                                iArr[0] = iArr[0] + 1;
                                                if (c(e(str, iArr))) {
                                                }
                                                iArr[0] = iArr[0] - 1;
                                            }
                                            if (cCharAt != 'Y') {
                                                cVar.T(length2, i7);
                                            } else if (cCharAt != 'x') {
                                                cVar.R(length2, i7);
                                            } else if (cCharAt != 'y') {
                                                cVar.S(length2, i7);
                                            }
                                        } else {
                                            if (i9 + 1 < length) {
                                                iArr[0] = iArr[0] + 1;
                                                z6 = !c(e(str, iArr));
                                                iArr[0] = iArr[0] - 1;
                                            } else {
                                                z6 = true;
                                            }
                                            if (cCharAt == 'x') {
                                                cVar.N(new org.joda.time.b().f() - 30, z6);
                                            } else {
                                                cVar.O(new org.joda.time.b().g() - 30, z6);
                                            }
                                        }
                                        break;
                                    case 'z':
                                        if (length2 < 4) {
                                            cVar.M(null);
                                        } else {
                                            cVar.J();
                                            continue;
                                        }
                                        break;
                                    default:
                                        throw new IllegalArgumentException("Illegal pattern component: " + strE);
                                }
                                break;
                        }
                    } else {
                        cVar.j(length2);
                    }
                } else if (length2 == 1) {
                    cVar.K(null, "Z", false, 2, 2);
                } else if (length2 == 2) {
                    cVar.K(null, "Z", true, 2, 2);
                } else {
                    cVar.I();
                }
            } else if (length2 < 3) {
                cVar.A(length2);
            } else if (length2 >= 4) {
                cVar.C();
            } else {
                cVar.B();
            }
            i8 = i9 + 1;
        }
    }

    private static String e(String str, int[] iArr) {
        StringBuilder sb = new StringBuilder();
        int i7 = iArr[0];
        int length = str.length();
        char cCharAt = str.charAt(i7);
        if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
            sb.append('\'');
            boolean z6 = false;
            while (i7 < length) {
                char cCharAt2 = str.charAt(i7);
                if (cCharAt2 != '\'') {
                    if (!z6 && ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || (cCharAt2 >= 'a' && cCharAt2 <= 'z'))) {
                        i7--;
                        break;
                    }
                    sb.append(cCharAt2);
                } else {
                    int i8 = i7 + 1;
                    if (i8 >= length || str.charAt(i8) != '\'') {
                        z6 = !z6;
                    } else {
                        sb.append(cCharAt2);
                        i7 = i8;
                    }
                }
                i7++;
            }
        } else {
            sb.append(cCharAt);
            while (true) {
                int i9 = i7 + 1;
                if (i9 >= length || str.charAt(i9) != cCharAt) {
                    break;
                }
                sb.append(cCharAt);
                i7 = i9;
            }
        }
        iArr[0] = i7;
        return sb.toString();
    }
}
