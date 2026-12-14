package com.caverock.androidsvg;

/* JADX INFO: loaded from: classes3.dex */
class NumberParser {
    private int pos;
    private static final float[] positivePowersOf10 = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f, 1.0E11f, 1.0E12f, 1.0E13f, 1.0E14f, 1.0E15f, 1.0E16f, 1.0E17f, 1.0E18f, 1.0E19f, 1.0E20f, 1.0E21f, 1.0E22f, 1.0E23f, 1.0E24f, 1.0E25f, 1.0E26f, 1.0E27f, 1.0E28f, 1.0E29f, 1.0E30f, 1.0E31f, 1.0E32f, 1.0E33f, 1.0E34f, 1.0E35f, 1.0E36f, 1.0E37f, 1.0E38f};
    private static final float[] negativePowersOf10 = {1.0f, 0.1f, 0.01f, 0.001f, 1.0E-4f, 1.0E-5f, 1.0E-6f, 1.0E-7f, 1.0E-8f, 1.0E-9f, 1.0E-10f, 1.0E-11f, 1.0E-12f, 1.0E-13f, 1.0E-14f, 1.0E-15f, 1.0E-16f, 1.0E-17f, 1.0E-18f, 1.0E-19f, 1.0E-20f, 1.0E-21f, 1.0E-22f, 1.0E-23f, 1.0E-24f, 1.0E-25f, 1.0E-26f, 1.0E-27f, 1.0E-28f, 1.0E-29f, 1.0E-30f, 1.0E-31f, 1.0E-32f, 1.0E-33f, 1.0E-34f, 1.0E-35f, 1.0E-36f, 1.0E-37f, 1.0E-38f};

    NumberParser() {
    }

    int getEndPos() {
        return this.pos;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x008a A[EDGE_INSN: B:108:0x008a->B:42:0x008a BREAK  A[LOOP:0: B:13:0x0032->B:41:0x0080], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0100 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x003f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0045 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:85:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0107  */
    /* JADX WARN: Code duplicated, block: B:88:0x0109  */
    float parseNumber(String str, int i7, int i8) {
        boolean z6;
        int i9;
        int i10;
        int i11;
        boolean z7;
        int i12;
        int i13;
        int i14;
        int i15;
        float f7;
        char cCharAt;
        int i16;
        char cCharAt2;
        boolean z8;
        boolean z9;
        int i17;
        int i18;
        int i19;
        char cCharAt3;
        char cCharAt4;
        this.pos = i7;
        if (i7 >= i8) {
            return Float.NaN;
        }
        char cCharAt5 = str.charAt(i7);
        if (cCharAt5 != '+') {
            if (cCharAt5 != '-') {
                z6 = false;
            } else {
                z6 = true;
            }
            int i20 = this.pos;
            long j7 = 0;
            i9 = 0;
            i10 = 0;
            i11 = 0;
            z7 = false;
            i12 = 0;
            while (true) {
                i13 = this.pos;
                if (i13 >= i8) {
                    break;
                }
                cCharAt4 = str.charAt(i13);
                if (cCharAt4 != '0') {
                    if (i9 == 0) {
                        i11++;
                    } else {
                        i10++;
                    }
                } else if (cCharAt4 < '1' && cCharAt4 <= '9') {
                    int i21 = i9 + i10;
                    while (i10 > 0) {
                        if (j7 > 922337203685477580L) {
                            return Float.NaN;
                        }
                        j7 *= 10;
                        i10--;
                    }
                    if (j7 > 922337203685477580L) {
                        return Float.NaN;
                    }
                    j7 = (j7 * 10) + ((long) (cCharAt4 - '0'));
                    i9 = i21 + 1;
                    if (j7 < 0) {
                        return Float.NaN;
                    }
                } else {
                    if (cCharAt4 != '.' || z7) {
                        break;
                    }
                    i12 = this.pos - i20;
                    z7 = true;
                }
                this.pos++;
            }
            if (!z7 && this.pos == i12 + 1) {
                return Float.NaN;
            }
            if (i9 == 0) {
                if (i11 == 0) {
                    return Float.NaN;
                }
                i9 = 1;
            }
            if (z7) {
                i10 = (i12 - i11) - i9;
            }
            i14 = this.pos;
            if (i14 < i8 && ((cCharAt = str.charAt(i14)) == 'E' || cCharAt == 'e')) {
                i16 = this.pos + 1;
                this.pos = i16;
                if (i16 == i8) {
                    return Float.NaN;
                }
                cCharAt2 = str.charAt(i16);
                if (cCharAt2 != '+') {
                    if (cCharAt2 != '-') {
                        switch (cCharAt2) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                z8 = false;
                                z9 = false;
                                break;
                            default:
                                this.pos--;
                                z9 = true;
                                z8 = false;
                                break;
                        }
                    } else {
                        z8 = true;
                    }
                    if (!z9) {
                        i17 = this.pos;
                        i18 = 0;
                        while (true) {
                            i19 = this.pos;
                            if (i19 >= i8 && (cCharAt3 = str.charAt(i19)) >= '0' && cCharAt3 <= '9') {
                                if (i18 > 922337203685477580L) {
                                    return Float.NaN;
                                }
                                i18 = (i18 * 10) + (cCharAt3 - '0');
                                this.pos++;
                            }
                        }
                        if (this.pos == i17) {
                            return Float.NaN;
                        }
                        if (z8) {
                            i10 -= i18;
                        } else {
                            i10 += i18;
                        }
                    }
                } else {
                    z8 = false;
                }
                this.pos++;
                z9 = false;
                if (!z9) {
                    i17 = this.pos;
                    i18 = 0;
                    while (true) {
                        i19 = this.pos;
                        if (i19 >= i8) {
                        }
                        i18 = (i18 * 10) + (cCharAt3 - '0');
                        this.pos++;
                    }
                    if (this.pos == i17) {
                        return Float.NaN;
                    }
                    if (z8) {
                        i10 -= i18;
                    } else {
                        i10 += i18;
                    }
                }
            }
            i15 = i9 + i10;
            if (i15 <= 39 || i15 < -44) {
                return Float.NaN;
            }
            long j8 = j7;
            float f8 = j8;
            if (j8 != 0) {
                if (i10 > 0) {
                    f7 = positivePowersOf10[i10];
                } else if (i10 < 0) {
                    if (i10 < -38) {
                        f8 = (float) (((double) f8) * 1.0E-20d);
                        i10 += 20;
                    }
                    f7 = negativePowersOf10[-i10];
                }
                f8 *= f7;
            }
            return z6 ? -f8 : f8;
        }
        z6 = false;
        this.pos++;
        int i22 = this.pos;
        long j9 = 0;
        i9 = 0;
        i10 = 0;
        i11 = 0;
        z7 = false;
        i12 = 0;
        while (true) {
            i13 = this.pos;
            if (i13 >= i8) {
                break;
                break;
            }
            cCharAt4 = str.charAt(i13);
            if (cCharAt4 != '0') {
                if (cCharAt4 < '1') {
                }
                if (cCharAt4 != '.') {
                    break;
                }
                break;
                break;
            }
            if (i9 == 0) {
                i11++;
            } else {
                i10++;
            }
            this.pos++;
        }
        if (!z7) {
        }
        if (i9 == 0) {
            if (i11 == 0) {
                return Float.NaN;
            }
            i9 = 1;
        }
        if (z7) {
            i10 = (i12 - i11) - i9;
        }
        i14 = this.pos;
        if (i14 < i8) {
            i16 = this.pos + 1;
            this.pos = i16;
            if (i16 == i8) {
                return Float.NaN;
            }
            cCharAt2 = str.charAt(i16);
            if (cCharAt2 != '+') {
                if (cCharAt2 != '-') {
                    switch (cCharAt2) {
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                        case '8':
                        case '9':
                            z8 = false;
                            z9 = false;
                            break;
                        default:
                            this.pos--;
                            z9 = true;
                            z8 = false;
                            break;
                    }
                } else {
                    z8 = true;
                }
                if (!z9) {
                    i17 = this.pos;
                    i18 = 0;
                    while (true) {
                        i19 = this.pos;
                        if (i19 >= i8) {
                        }
                        i18 = (i18 * 10) + (cCharAt3 - '0');
                        this.pos++;
                    }
                    if (this.pos == i17) {
                        return Float.NaN;
                    }
                    if (z8) {
                        i10 -= i18;
                    } else {
                        i10 += i18;
                    }
                }
            } else {
                z8 = false;
            }
            this.pos++;
            z9 = false;
            if (!z9) {
                i17 = this.pos;
                i18 = 0;
                while (true) {
                    i19 = this.pos;
                    if (i19 >= i8) {
                    }
                    i18 = (i18 * 10) + (cCharAt3 - '0');
                    this.pos++;
                }
                if (this.pos == i17) {
                    return Float.NaN;
                }
                if (z8) {
                    i10 -= i18;
                } else {
                    i10 += i18;
                }
            }
        }
        i15 = i9 + i10;
        if (i15 <= 39) {
        }
        return Float.NaN;
    }
}
