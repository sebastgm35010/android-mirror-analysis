package j$.desugar.sun.nio.fs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static /* synthetic */ String a(Iterable iterable) {
        StringBuilder sb = new StringBuilder();
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append((CharSequence) "/");
            }
        }
        return sb.toString();
    }

    public static /* synthetic */ List b(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static /* synthetic */ Set c(Object[] objArr) {
        HashSet hashSet = new HashSet(objArr.length);
        for (Object obj : objArr) {
            Objects.requireNonNull(obj);
            if (!hashSet.add(obj)) {
                throw new IllegalArgumentException("duplicate element: " + obj);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static char d(String str, int i7) {
        if (i7 < str.length()) {
            return str.charAt(i7);
        }
        return (char) 0;
    }

    static String e(String str) {
        int i7;
        String str2;
        StringBuilder sb = new StringBuilder("^");
        int i8 = 0;
        while (true) {
            boolean z6 = false;
            while (true) {
                if (i8 >= str.length()) {
                    if (z6) {
                        throw new PatternSyntaxException("Missing '}", str, i8 - 1);
                    }
                    sb.append('$');
                    return sb.toString();
                }
                i7 = i8 + 1;
                char cCharAt = str.charAt(i8);
                if (cCharAt != '*') {
                    if (cCharAt != ',') {
                        char c7 = '/';
                        if (cCharAt == '/') {
                            sb.append(cCharAt);
                        } else if (cCharAt == '?') {
                            str2 = "[^/]";
                            sb.append(str2);
                        } else if (cCharAt != '{') {
                            if (cCharAt != '}') {
                                if (cCharAt == '[') {
                                    sb.append("[[^/]&&[");
                                    if (d(str, i7) == '^') {
                                        sb.append("\\^");
                                        i8 += 2;
                                    } else {
                                        if (d(str, i7) == '!') {
                                            sb.append('^');
                                            i7 = i8 + 2;
                                        }
                                        if (d(str, i7) == '-') {
                                            sb.append('-');
                                            i8 = i7 + 1;
                                        } else {
                                            i8 = i7;
                                        }
                                    }
                                    boolean z7 = false;
                                    char c8 = 0;
                                    while (i8 < str.length()) {
                                        int i9 = i8 + 1;
                                        char cCharAt2 = str.charAt(i8);
                                        if (cCharAt2 == ']') {
                                            i8 = i9;
                                            cCharAt = cCharAt2;
                                            break;
                                        }
                                        if (cCharAt2 == c7) {
                                            throw new PatternSyntaxException("Explicit 'name separator' in class", str, i8);
                                        }
                                        if (cCharAt2 == '\\' || cCharAt2 == '[' || (cCharAt2 == '&' && d(str, i9) == '&')) {
                                            sb.append('\\');
                                        }
                                        sb.append(cCharAt2);
                                        if (cCharAt2 != '-') {
                                            z7 = true;
                                            i8 = i9;
                                            cCharAt = cCharAt2;
                                            c8 = cCharAt;
                                        } else {
                                            if (!z7) {
                                                throw new PatternSyntaxException("Invalid range", str, i8);
                                            }
                                            int i10 = i8 + 2;
                                            cCharAt = d(str, i9);
                                            if (cCharAt == 0 || cCharAt == ']') {
                                                i8 = i10;
                                                break;
                                            }
                                            if (cCharAt < c8) {
                                                throw new PatternSyntaxException("Invalid range", str, i8 - 1);
                                            }
                                            sb.append(cCharAt);
                                            i8 = i10;
                                            z7 = false;
                                        }
                                        c7 = '/';
                                    }
                                    if (cCharAt != ']') {
                                        throw new PatternSyntaxException("Missing ']", str, i8 - 1);
                                    }
                                    sb.append("]]");
                                } else if (cCharAt != '\\') {
                                    if (".^$+{[]|()".indexOf(cCharAt) != -1) {
                                        sb.append('\\');
                                    }
                                    sb.append(cCharAt);
                                } else {
                                    if (i7 == str.length()) {
                                        throw new PatternSyntaxException("No character to escape", str, i8);
                                    }
                                    i8 += 2;
                                    char cCharAt3 = str.charAt(i7);
                                    if ("\\*?[{".indexOf(cCharAt3) != -1 || ".^$+{[]|()".indexOf(cCharAt3) != -1) {
                                        sb.append('\\');
                                    }
                                    sb.append(cCharAt3);
                                }
                            } else {
                                if (z6) {
                                    break;
                                }
                                sb.append('}');
                            }
                        } else {
                            if (z6) {
                                throw new PatternSyntaxException("Cannot nest groups", str, i8);
                            }
                            sb.append("(?:(?:");
                            i8 = i7;
                            z6 = true;
                        }
                        i8 = i7;
                    } else {
                        if (z6) {
                            str2 = ")|(?:";
                            sb.append(str2);
                        } else {
                            sb.append(',');
                        }
                        i8 = i7;
                    }
                } else if (d(str, i7) == '*') {
                    sb.append(".*");
                    i8 += 2;
                } else {
                    str2 = "[^/]*";
                    sb.append(str2);
                    i8 = i7;
                }
            }
            sb.append("))");
            i8 = i7;
        }
    }
}
