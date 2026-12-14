package com.google.android.libraries.navigation.internal.hp;

import java.io.DataInput;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class t {
    public static int a(DataInput dataInput) throws IOException {
        int unsignedByte = dataInput.readUnsignedByte();
        if (unsignedByte < 128) {
            return unsignedByte;
        }
        int unsignedByte2 = dataInput.readUnsignedByte();
        int i7 = (unsignedByte & 127) | ((unsignedByte2 & 127) << 7);
        if (unsignedByte2 < 128) {
            return i7;
        }
        int unsignedByte3 = dataInput.readUnsignedByte();
        int i8 = i7 | ((unsignedByte3 & 127) << 14);
        if (unsignedByte3 < 128) {
            return i8;
        }
        int unsignedByte4 = dataInput.readUnsignedByte();
        int i9 = i8 | ((unsignedByte4 & 127) << 21);
        if (unsignedByte4 < 128) {
            return i9;
        }
        int unsignedByte5 = dataInput.readUnsignedByte();
        int i10 = i9 | ((unsignedByte5 & 127) << 28);
        if (unsignedByte5 >= 128) {
            while (unsignedByte5 >= 128) {
                unsignedByte5 = dataInput.readUnsignedByte();
            }
        }
        return i10;
    }
}
