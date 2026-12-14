package com.google.android.exoplayer2.text.ssa;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes3.dex */
final class SsaDialogueFormat {
    public final int endTimeIndex;
    public final int length;
    public final int startTimeIndex;
    public final int styleIndex;
    public final int textIndex;

    private SsaDialogueFormat(int i7, int i8, int i9, int i10, int i11) {
        this.startTimeIndex = i7;
        this.endTimeIndex = i8;
        this.styleIndex = i9;
        this.textIndex = i10;
        this.length = i11;
    }

    @Nullable
    public static SsaDialogueFormat fromFormatLine(String str) {
        Assertions.checkArgument(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i7 = -1;
        int i8 = -1;
        int i9 = -1;
        int i10 = -1;
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            String lowerCase = Ascii.toLowerCase(strArrSplit[i11].trim());
            lowerCase.hashCode();
            switch (lowerCase) {
                case "end":
                    i8 = i11;
                    break;
                case "text":
                    i10 = i11;
                    break;
                case "start":
                    i7 = i11;
                    break;
                case "style":
                    i9 = i11;
                    break;
            }
        }
        if (i7 == -1 || i8 == -1 || i10 == -1) {
            return null;
        }
        return new SsaDialogueFormat(i7, i8, i9, i10, strArrSplit.length);
    }
}
