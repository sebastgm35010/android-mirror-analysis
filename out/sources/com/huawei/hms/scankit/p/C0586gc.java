package com.huawei.hms.scankit.p;

import com.github.mjdev.libaums.fs.fat32.FatDirectoryEntry;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.api.client.http.HttpStatusCodes;
import org.apache.ftpserver.ftplet.FtpReply;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.gc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0586gc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f44381a = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[][] f44382b = {new int[]{228, 48, 15, 111, 62}, new int[]{23, 68, 144, 134, PsExtractor.VIDEO_STREAM_MASK, 92, 254}, new int[]{28, 24, 185, 166, 223, 248, 116, 255, 110, 61}, new int[]{175, 138, 205, 12, 194, 168, 39, 245, 60, 97, 120}, new int[]{41, 153, 158, 91, 61, 42, 142, FtpReply.REPLY_213_FILE_STATUS, 97, 178, 100, 242}, new int[]{156, 97, PsExtractor.AUDIO_STREAM, 252, 95, 9, 157, 119, 138, 45, 18, 186, 83, 185}, new int[]{83, 195, 100, 39, TsExtractor.TS_PACKET_SIZE, 75, 66, 61, 241, FtpReply.REPLY_213_FILE_STATUS, 109, 129, 94, 254, 225, 48, 90, TsExtractor.TS_PACKET_SIZE}, new int[]{15, 195, 244, 9, 233, 71, 168, 2, TsExtractor.TS_PACKET_SIZE, 160, 153, 145, 253, 79, 108, 82, 27, 174, 186, TsExtractor.TS_STREAM_TYPE_AC4}, new int[]{52, 190, 88, 205, 109, 39, 176, 21, 155, 197, 251, 223, 155, 21, 5, TsExtractor.TS_STREAM_TYPE_AC4, 254, 124, 12, 181, 184, 96, 50, 193}, new int[]{FtpReply.REPLY_211_SYSTEM_STATUS_REPLY, 231, 43, 97, 71, 96, 103, 174, 37, 151, 170, 53, 75, 34, 249, 121, 17, 138, 110, FtpReply.REPLY_213_FILE_STATUS, 141, 136, 120, 151, 233, 168, 93, 255}, new int[]{245, 127, 242, 218, 130, 250, 162, 181, 102, 120, 84, 179, FtpReply.REPLY_220_SERVICE_READY, 251, 80, 182, FatDirectoryEntry.ENTRY_DELETED, 18, 2, 4, 68, 33, 101, 137, 95, 119, 115, 44, 175, 184, 59, 25, 225, 98, 81, 112}, new int[]{77, 193, 137, 31, 19, 38, 22, 153, 247, 105, 122, 2, 245, 133, 242, 8, 175, 95, 100, 9, 167, 105, FtpReply.REPLY_214_HELP_MESSAGE, 111, 57, 121, 21, 1, 253, 57, 54, 101, 248, 202, 69, 50, 150, 177, FtpReply.REPLY_226_CLOSING_DATA_CONNECTION, 5, 9, 5}, new int[]{245, 132, TsExtractor.TS_STREAM_TYPE_AC4, 223, 96, 32, 117, 22, 238, 133, 238, 231, 205, TsExtractor.TS_PACKET_SIZE, 237, 87, 191, 106, 16, 147, 118, 23, 37, 90, 170, 205, 131, 88, 120, 100, 66, 138, 186, PsExtractor.VIDEO_STREAM_MASK, 82, 44, 176, 87, 187, 147, 160, 175, 69, FtpReply.REPLY_213_FILE_STATUS, 92, 253, 225, 19}, new int[]{175, 9, 223, 238, 12, 17, FtpReply.REPLY_220_SERVICE_READY, 208, 100, 29, 175, 170, FtpReply.REPLY_230_USER_LOGGED_IN, PsExtractor.AUDIO_STREAM, FtpReply.REPLY_215_NAME_SYSTEM_TYPE, 235, 150, 159, 36, 223, 38, 200, 132, 54, 228, 146, 218, 234, 117, com.umeng.ccg.c.f46663n, 29, 232, 144, 238, 22, 150, 201, 117, 62, 207, 164, 13, 137, 245, 127, 67, 247, 28, 155, 43, com.umeng.ccg.c.f46663n, 107, 233, 53, 143, 46}, new int[]{242, 93, 169, 50, 144, 210, 39, 118, 202, TsExtractor.TS_PACKET_SIZE, 201, PsExtractor.PRIVATE_STREAM_1, 143, 108, 196, 37, 185, 112, 134, FtpReply.REPLY_230_USER_LOGGED_IN, 245, 63, 197, 190, 250, 106, 185, FtpReply.REPLY_221_CLOSING_CONTROL_CONNECTION, 175, 64, 114, 71, 161, 44, 147, 6, 27, 218, 51, 63, 87, 10, 40, 130, TsExtractor.TS_PACKET_SIZE, 17, 163, 31, 176, 170, 4, 107, 232, 7, 94, 166, 224, 124, 86, 47, 11, HttpStatusCodes.STATUS_CODE_NO_CONTENT}, new int[]{FtpReply.REPLY_220_SERVICE_READY, 228, 173, 89, 251, 149, 159, 56, 89, 33, 147, 244, 154, 36, 73, 127, FtpReply.REPLY_213_FILE_STATUS, 136, 248, 180, 234, 197, 158, 177, 68, 122, 93, FtpReply.REPLY_213_FILE_STATUS, 15, 160, FtpReply.REPLY_227_ENTERING_PASSIVE_MODE, 236, 66, 139, 153, 185, 202, 167, 179, 25, FtpReply.REPLY_220_SERVICE_READY, 232, 96, 210, 231, 136, 223, 239, 181, 241, 59, 52, TsExtractor.TS_STREAM_TYPE_AC4, 25, 49, 232, FtpReply.REPLY_211_SYSTEM_STATUS_REPLY, PsExtractor.PRIVATE_STREAM_1, 64, 54, 108, 153, 132, 63, 96, 103, 82, 186}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f44383c = new int[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f44384d = new int[255];

    static {
        int i7 = 1;
        for (int i8 = 0; i8 < 255; i8++) {
            int[] iArr = f44384d;
            if (com.huawei.hms.scankit.util.b.a(iArr, i8)) {
                iArr[i8] = i7;
            }
            int[] iArr2 = f44383c;
            if (com.huawei.hms.scankit.util.b.a(iArr2, i7)) {
                iArr2[i7] = i8;
            }
            i7 *= 2;
            if (i7 >= 256) {
                i7 ^= 301;
            }
        }
    }

    public static String a(String str, C0594ic c0594ic) {
        if (str.length() != c0594ic.a()) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        StringBuilder sb = new StringBuilder(c0594ic.a() + c0594ic.b());
        sb.append(str);
        int iC = c0594ic.c();
        if (iC == 1) {
            sb.append(a(str, c0594ic.b()));
        } else {
            sb.setLength(sb.capacity());
            int[] iArr = new int[iC];
            int[] iArr2 = new int[iC];
            int[] iArr3 = new int[iC];
            int i7 = 0;
            while (i7 < iC) {
                int i8 = i7 + 1;
                iArr[i7] = c0594ic.a(i8);
                iArr2[i7] = c0594ic.b(i8);
                iArr3[i7] = 0;
                if (i7 > 0) {
                    iArr3[i7] = iArr3[i7 - 1] + iArr[i7];
                }
                i7 = i8;
            }
            for (int i9 = 0; i9 < iC; i9++) {
                StringBuilder sb2 = new StringBuilder(iArr[i9]);
                for (int i10 = i9; i10 < c0594ic.a(); i10 += iC) {
                    sb2.append(str.charAt(i10));
                }
                String strA = a(sb2.toString(), iArr2[i9]);
                int i11 = i9;
                int i12 = 0;
                while (i11 < iArr2[i9] * iC) {
                    sb.setCharAt(c0594ic.a() + i11, strA.charAt(i12));
                    i11 += iC;
                    i12++;
                }
            }
        }
        return sb.toString();
    }

    private static String a(CharSequence charSequence, int i7) {
        return a(charSequence, 0, charSequence.length(), i7);
    }

    private static String a(CharSequence charSequence, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12 = 0;
        while (true) {
            int[] iArr = f44381a;
            if (i12 >= iArr.length) {
                i12 = -1;
                break;
            }
            if (iArr[i12] == i9) {
                break;
            }
            i12++;
        }
        if (i12 >= 0) {
            int[] iArr2 = f44382b[i12];
            char[] cArr = new char[i9];
            for (int i13 = 0; i13 < i9; i13++) {
                cArr[i13] = 0;
            }
            for (int i14 = i7; i14 < i7 + i8; i14++) {
                int i15 = i9 - 1;
                int iCharAt = cArr[i15] ^ charSequence.charAt(i14);
                while (i15 > 0) {
                    if (iCharAt != 0 && (i11 = iArr2[i15]) != 0) {
                        char c7 = cArr[i15 - 1];
                        int[] iArr3 = f44384d;
                        int[] iArr4 = f44383c;
                        cArr[i15] = (char) (iArr3[(iArr4[iCharAt] + iArr4[i11]) % 255] ^ c7);
                    } else {
                        cArr[i15] = cArr[i15 - 1];
                    }
                    i15--;
                }
                if (iCharAt != 0 && (i10 = iArr2[0]) != 0) {
                    int[] iArr5 = f44384d;
                    int[] iArr6 = f44383c;
                    cArr[0] = (char) iArr5[(iArr6[iCharAt] + iArr6[i10]) % 255];
                } else {
                    cArr[0] = 0;
                }
            }
            char[] cArr2 = new char[i9];
            for (int i16 = 0; i16 < i9; i16++) {
                cArr2[i16] = cArr[(i9 - i16) - 1];
            }
            return String.valueOf(cArr2);
        }
        throw new IllegalArgumentException("Illegal number of error correction codewords specified: " + i9);
    }
}
