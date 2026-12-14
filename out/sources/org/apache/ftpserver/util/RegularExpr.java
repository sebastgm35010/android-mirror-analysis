package org.apache.ftpserver.util;

/* JADX INFO: loaded from: classes8.dex */
public class RegularExpr {
    private char[] pattern;

    public RegularExpr(String str) {
        this.pattern = str.toCharArray();
    }

    public boolean isMatch(String str) {
        char[] cArr = this.pattern;
        if (cArr.length == 1 && cArr[0] == '*') {
            return true;
        }
        return isMatch(str.toCharArray(), 0, 0);
    }

    private boolean isMatch(char[] cArr, int i7, int i8) {
        while (true) {
            char[] cArr2 = this.pattern;
            boolean z6 = false;
            if (i8 >= cArr2.length) {
                return i7 == cArr.length;
            }
            int i9 = i8 + 1;
            char c7 = cArr2[i8];
            if (c7 != '*') {
                if (c7 != '?') {
                    if (c7 != '[') {
                        if (i7 >= cArr.length) {
                            return false;
                        }
                        int i10 = i7 + 1;
                        if (cArr[i7] != c7) {
                            return false;
                        }
                        i7 = i10;
                    } else {
                        if (i7 >= cArr.length) {
                            return false;
                        }
                        int i11 = i7 + 1;
                        char c8 = cArr[i7];
                        z6 = true;
                        boolean z7 = false;
                        boolean z8 = false;
                        char c9 = 0;
                        while (true) {
                            char[] cArr3 = this.pattern;
                            if (i9 >= cArr3.length) {
                                return false;
                            }
                            int i12 = i9 + 1;
                            char c10 = cArr3[i9];
                            if (c10 == ']') {
                                boolean z9 = z6 ? true : z7;
                                if (z8) {
                                    if (z9) {
                                        return false;
                                    }
                                } else if (!z9) {
                                    return false;
                                }
                                i7 = i11;
                                i8 = i12;
                                break;
                            }
                            if (!z7) {
                                if (c10 == '^' && z6) {
                                    z8 = true;
                                } else {
                                    if (c10 != '-') {
                                        z7 = c10 == c8;
                                        i9 = i12;
                                    } else {
                                        if (i12 >= cArr3.length) {
                                            return false;
                                        }
                                        i9 += 2;
                                        c10 = cArr3[i12];
                                        z7 = c8 >= c9 && c8 <= c10;
                                    }
                                    c9 = c10;
                                }
                            }
                            i9 = i12;
                        }
                    }
                } else {
                    if (i7 >= cArr.length) {
                        return false;
                    }
                    i7++;
                }
                i8 = i9;
            } else {
                if (i9 >= cArr2.length) {
                    return true;
                }
                while (true) {
                    int i13 = i7 + 1;
                    if (isMatch(cArr, i7, i9)) {
                        return true;
                    }
                    if (i13 >= cArr.length) {
                        return false;
                    }
                    i7 = i13;
                }
            }
        }
    }
}
