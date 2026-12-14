package a6;

import com.google.common.primitives.UnsignedBytes;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okio.f;
import okio.i;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f1399a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(byte[] bArr, int i7) {
        byte b7;
        int i8;
        int length = bArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < length) {
            byte b8 = bArr[i9];
            if (b8 >= 0) {
                int i12 = i11 + 1;
                if (i11 == i7) {
                    return i10;
                }
                if ((b8 != 10 && b8 != 13 && ((b8 >= 0 && 31 >= b8) || (127 <= b8 && 159 >= b8))) || b8 == 65533) {
                    return -1;
                }
                i10 += b8 < 65536 ? 1 : 2;
                i9++;
                while (true) {
                    i11 = i12;
                    if (i9 >= length || (b7 = bArr[i9]) < 0) {
                        break;
                    }
                    i9++;
                    i12 = i11 + 1;
                    if (i11 == i7) {
                        return i10;
                    }
                    if ((b7 != 10 && b7 != 13 && ((b7 >= 0 && 31 >= b7) || (127 <= b7 && 159 >= b7))) || b7 == 65533) {
                        return -1;
                    }
                    i10 += b7 < 65536 ? 1 : 2;
                }
            } else if ((b8 >> 5) == -2) {
                int i13 = i9 + 1;
                if (length <= i13) {
                    if (i11 == i7) {
                        return i10;
                    }
                    return -1;
                }
                byte b9 = bArr[i13];
                if ((b9 & 192) != 128) {
                    if (i11 == i7) {
                        return i10;
                    }
                    return -1;
                }
                int i14 = (b8 << 6) ^ (b9 ^ UnsignedBytes.MAX_POWER_OF_TWO);
                if (i14 < 128) {
                    if (i11 == i7) {
                        return i10;
                    }
                    return -1;
                }
                int i15 = i11 + 1;
                if (i11 == i7) {
                    return i10;
                }
                if ((i14 != 10 && i14 != 13 && ((i14 >= 0 && 31 >= i14) || (127 <= i14 && 159 >= i14))) || i14 == 65533) {
                    return -1;
                }
                i10 += i14 < 65536 ? 1 : 2;
                Unit unit = Unit.f48771a;
                i9 += 2;
                i11 = i15;
            } else {
                if ((b8 >> 4) == -2) {
                    int i16 = i9 + 2;
                    if (length <= i16) {
                        if (i11 == i7) {
                            return i10;
                        }
                        return -1;
                    }
                    byte b10 = bArr[i9 + 1];
                    if ((b10 & 192) != 128) {
                        if (i11 == i7) {
                            return i10;
                        }
                        return -1;
                    }
                    byte b11 = bArr[i16];
                    if ((b11 & 192) != 128) {
                        if (i11 == i7) {
                            return i10;
                        }
                        return -1;
                    }
                    int i17 = (b8 << 12) ^ ((b11 ^ UnsignedBytes.MAX_POWER_OF_TWO) ^ (b10 << 6));
                    if (i17 < 2048) {
                        if (i11 == i7) {
                            return i10;
                        }
                        return -1;
                    }
                    if (55296 <= i17 && 57343 >= i17) {
                        if (i11 == i7) {
                            return i10;
                        }
                        return -1;
                    }
                    i8 = i11 + 1;
                    if (i11 == i7) {
                        return i10;
                    }
                    if ((i17 != 10 && i17 != 13 && ((i17 >= 0 && 31 >= i17) || (127 <= i17 && 159 >= i17))) || i17 == 65533) {
                        return -1;
                    }
                    i10 += i17 < 65536 ? 1 : 2;
                    Unit unit2 = Unit.f48771a;
                    i9 += 3;
                } else {
                    if ((b8 >> 3) != -2) {
                        if (i11 == i7) {
                            return i10;
                        }
                        return -1;
                    }
                    int i18 = i9 + 3;
                    if (length <= i18) {
                        if (i11 == i7) {
                            return i10;
                        }
                        return -1;
                    }
                    byte b12 = bArr[i9 + 1];
                    if ((b12 & 192) != 128) {
                        if (i11 == i7) {
                            return i10;
                        }
                        return -1;
                    }
                    byte b13 = bArr[i9 + 2];
                    if ((b13 & 192) != 128) {
                        if (i11 == i7) {
                            return i10;
                        }
                        return -1;
                    }
                    byte b14 = bArr[i18];
                    if ((b14 & 192) != 128) {
                        if (i11 == i7) {
                            return i10;
                        }
                        return -1;
                    }
                    int i19 = (b8 << 18) ^ (((b14 ^ UnsignedBytes.MAX_POWER_OF_TWO) ^ (b13 << 6)) ^ (b12 << 12));
                    if (i19 > 1114111) {
                        if (i11 == i7) {
                            return i10;
                        }
                        return -1;
                    }
                    if (55296 <= i19 && 57343 >= i19) {
                        if (i11 == i7) {
                            return i10;
                        }
                        return -1;
                    }
                    if (i19 < 65536) {
                        if (i11 == i7) {
                            return i10;
                        }
                        return -1;
                    }
                    i8 = i11 + 1;
                    if (i11 == i7) {
                        return i10;
                    }
                    if ((i19 != 10 && i19 != 13 && ((i19 >= 0 && 31 >= i19) || (127 <= i19 && 159 >= i19))) || i19 == 65533) {
                        return -1;
                    }
                    i10 += i19 < 65536 ? 1 : 2;
                    Unit unit3 = Unit.f48771a;
                    i9 += 4;
                }
                i11 = i8;
            }
        }
        return i10;
    }

    public static final void d(i commonWrite, f buffer, int i7, int i8) {
        Intrinsics.j(commonWrite, "$this$commonWrite");
        Intrinsics.j(buffer, "buffer");
        buffer.write(commonWrite.s(), i7, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(char c7) {
        if ('0' <= c7 && '9' >= c7) {
            return c7 - '0';
        }
        if ('a' <= c7 && 'f' >= c7) {
            return c7 - 'W';
        }
        if ('A' <= c7 && 'F' >= c7) {
            return c7 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c7);
    }

    public static final char[] f() {
        return f1399a;
    }
}
