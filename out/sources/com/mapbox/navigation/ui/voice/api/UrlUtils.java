package com.mapbox.navigation.ui.voice.api;

import com.mapbox.maps.MapboxMap;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0019\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b$\u0010%J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000bJ]\u0010\u0016\u001a\u00020\u0015*\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJc\u0010\u001d\u001a\u00020\u0006*\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\"¨\u0006&"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/UrlUtils;", "", "", "", "parseHexDigit", "(C)I", "", "pos", MapboxMap.QFE_LIMIT, "", "isPercentEncoded", "(Ljava/lang/String;II)Z", "Lokio/f;", "input", "encodeSet", "alreadyEncoded", "strict", "plusIsSpace", "unicodeAllowed", "Ljava/nio/charset/Charset;", "charset", "", "writeCanonicalized", "(Lokio/f;Ljava/lang/String;IILjava/lang/String;ZZZZLjava/nio/charset/Charset;)V", "pathSegment", "encodePathSegment", "(Ljava/lang/String;)Ljava/lang/String;", "canonicalize$libnavui_voice_release", "(Ljava/lang/String;IILjava/lang/String;ZZZZLjava/nio/charset/Charset;)Ljava/lang/String;", "canonicalize", "", "HEX_DIGITS", "[C", "PATH_SEGMENT_ENCODE_SET", "Ljava/lang/String;", "FORM_ENCODE_SET", "<init>", "()V", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1})
public final class UrlUtils {

    @NotNull
    private static final String FORM_ENCODE_SET = " !\"#$&'()+,/:;<=>?@[\\]^`{|}~";

    @NotNull
    private static final String PATH_SEGMENT_ENCODE_SET = " \"<>^`{}|/\\?#";

    @NotNull
    public static final UrlUtils INSTANCE = new UrlUtils();

    @NotNull
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private UrlUtils() {
    }

    public static /* synthetic */ String canonicalize$libnavui_voice_release$default(UrlUtils urlUtils, String str, int i7, int i8, String str2, boolean z6, boolean z7, boolean z8, boolean z9, Charset charset, int i9, Object obj) {
        return urlUtils.canonicalize$libnavui_voice_release(str, (i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? str.length() : i8, str2, (i9 & 8) != 0 ? false : z6, (i9 & 16) != 0 ? false : z7, (i9 & 32) != 0 ? false : z8, (i9 & 64) != 0 ? false : z9, (i9 & 128) != 0 ? null : charset);
    }

    private final boolean isPercentEncoded(String str, int i7, int i8) {
        int i9 = i7 + 2;
        return i9 < i8 && str.charAt(i7) == '%' && parseHexDigit(str.charAt(i7 + 1)) != -1 && parseHexDigit(str.charAt(i9)) != -1;
    }

    private final int parseHexDigit(char c7) {
        if ('0' <= c7 && c7 <= '9') {
            return c7 - '0';
        }
        if ('a' <= c7 && c7 <= 'f') {
            return c7 - 'W';
        }
        if ('A' > c7 || c7 > 'F') {
            return -1;
        }
        return c7 - '7';
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0056  */
    /* JADX WARN: Code duplicated, block: B:45:0x006f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0076  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098 A[LOOP:1: B:55:0x0092->B:57:0x0098, LOOP_END] */
    private final void writeCanonicalized(okio.f fVar, String str, int i7, int i8, String str2, boolean z6, boolean z7, boolean z8, boolean z9, Charset charset) throws EOFException {
        int iCharCount = i7;
        okio.f fVar2 = null;
        while (iCharCount < i8) {
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!z6 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 32 && str2 == FORM_ENCODE_SET) {
                    fVar.V("+");
                } else if (iCodePointAt == 43 && z8) {
                    fVar.V(z6 ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z9) || StringsKt__StringsKt.M(str2, (char) iCodePointAt, false, 2, null))) {
                    if (fVar2 == null) {
                        fVar2 = new okio.f();
                    }
                    if (charset != null || Intrinsics.e(charset, StandardCharsets.UTF_8)) {
                        fVar2.z0(iCodePointAt);
                    } else {
                        fVar2.u0(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                    }
                    while (!fVar2.a0()) {
                        byte b7 = fVar2.readByte();
                        fVar.writeByte(37);
                        char[] cArr = HEX_DIGITS;
                        fVar.writeByte(cArr[((b7 & 255) >> 4) & 15]);
                        fVar.writeByte(cArr[b7 & 15]);
                    }
                } else {
                    if (iCodePointAt == 37) {
                        if (z6) {
                            if (z7) {
                                if (!isPercentEncoded(str, iCharCount, i8)) {
                                }
                            }
                        }
                        if (fVar2 == null) {
                            fVar2 = new okio.f();
                        }
                        if (charset != null) {
                            fVar2.z0(iCodePointAt);
                        } else {
                            fVar2.z0(iCodePointAt);
                        }
                        while (!fVar2.a0()) {
                            byte b8 = fVar2.readByte();
                            fVar.writeByte(37);
                            char[] cArr2 = HEX_DIGITS;
                            fVar.writeByte(cArr2[((b8 & 255) >> 4) & 15]);
                            fVar.writeByte(cArr2[b8 & 15]);
                        }
                    }
                    fVar.z0(iCodePointAt);
                }
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    @NotNull
    public final String canonicalize$libnavui_voice_release(@NotNull String str, int i7, int i8, @NotNull String encodeSet, boolean z6, boolean z7, boolean z8, boolean z9, @Nullable Charset charset) throws EOFException {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(encodeSet, "encodeSet");
        int iCharCount = i7;
        while (true) {
            if (iCharCount >= i8) {
                String strSubstring = str.substring(i7, i8);
                Intrinsics.i(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return strSubstring;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z9) || StringsKt__StringsKt.M(encodeSet, (char) iCodePointAt, false, 2, null))) {
                break;
            }
            if (iCodePointAt == 37) {
                if (!z6) {
                    break;
                }
                if (z7) {
                    if (isPercentEncoded(str, iCharCount, i8)) {
                    }
                }
                if (iCodePointAt == 43) {
                }
                iCharCount += Character.charCount(iCodePointAt);
            } else if (iCodePointAt == 43 || !z8) {
                iCharCount += Character.charCount(iCodePointAt);
            }
            okio.f fVar = new okio.f();
            fVar.H(str, i7, iCharCount);
            writeCanonicalized(fVar, str, iCharCount, i8, encodeSet, z6, z7, z8, z9, charset);
            return fVar.G();
        }
        okio.f fVar2 = new okio.f();
        fVar2.H(str, i7, iCharCount);
        writeCanonicalized(fVar2, str, iCharCount, i8, encodeSet, z6, z7, z8, z9, charset);
        return fVar2.G();
    }

    @NotNull
    public final String encodePathSegment(@NotNull String pathSegment) {
        Intrinsics.j(pathSegment, "pathSegment");
        return canonicalize$libnavui_voice_release$default(this, pathSegment, 0, 0, " \"<>^`{}|/\\?#", false, false, false, false, null, 251, null);
    }
}
