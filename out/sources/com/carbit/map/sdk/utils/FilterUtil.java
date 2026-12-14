package com.carbit.map.sdk.utils;

import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002¨\u0006\u0010"}, d2 = {"Lcom/carbit/map/sdk/utils/FilterUtil;", "", "()V", "getFilter", "", "Landroid/text/InputFilter;", "length", "", "(I)[Landroid/text/InputFilter;", "getInputFilterProhibitEmoji", "getInputFilterProhibitSP", "getIsEmoji", "", "codePoint", "", "getIsSp", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FilterUtil {

    @NotNull
    public static final FilterUtil INSTANCE = new FilterUtil();

    private FilterUtil() {
    }

    public static /* synthetic */ InputFilter[] getFilter$default(FilterUtil filterUtil, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = 40;
        }
        return filterUtil.getFilter(i7);
    }

    private final InputFilter getInputFilterProhibitEmoji() {
        return new InputFilter() { // from class: com.carbit.map.sdk.utils.b
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i7, int i8, Spanned spanned, int i9, int i10) {
                return FilterUtil.m1754getInputFilterProhibitEmoji$lambda0(charSequence, i7, i8, spanned, i9, i10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getInputFilterProhibitEmoji$lambda-0, reason: not valid java name */
    public static final CharSequence m1754getInputFilterProhibitEmoji$lambda0(CharSequence charSequence, int i7, int i8, Spanned spanned, int i9, int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        if (i7 < i8) {
            int i11 = i7;
            while (true) {
                int i12 = i11 + 1;
                Character chValueOf = charSequence == null ? null : Character.valueOf(charSequence.charAt(i11));
                if (chValueOf != null && !INSTANCE.getIsEmoji(chValueOf.charValue())) {
                    stringBuffer.append(chValueOf.charValue());
                }
                if (i12 >= i8) {
                    break;
                }
                i11 = i12;
            }
        }
        if (!(charSequence instanceof Spanned)) {
            return stringBuffer;
        }
        SpannableString spannableString = new SpannableString(stringBuffer);
        TextUtils.copySpansFrom((Spanned) charSequence, i7, i8, null, spannableString, 0);
        return spannableString;
    }

    private final InputFilter getInputFilterProhibitSP() {
        return new InputFilter() { // from class: com.carbit.map.sdk.utils.a
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i7, int i8, Spanned spanned, int i9, int i10) {
                return FilterUtil.m1755getInputFilterProhibitSP$lambda1(charSequence, i7, i8, spanned, i9, i10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getInputFilterProhibitSP$lambda-1, reason: not valid java name */
    public static final CharSequence m1755getInputFilterProhibitSP$lambda1(CharSequence charSequence, int i7, int i8, Spanned spanned, int i9, int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        if (i7 < i8) {
            int i11 = i7;
            while (true) {
                int i12 = i11 + 1;
                Character chValueOf = charSequence == null ? null : Character.valueOf(charSequence.charAt(i11));
                if (chValueOf != null && !INSTANCE.getIsSp(chValueOf.charValue())) {
                    stringBuffer.append(chValueOf.charValue());
                }
                if (i12 >= i8) {
                    break;
                }
                i11 = i12;
            }
        }
        if (!(charSequence instanceof Spanned)) {
            return stringBuffer;
        }
        SpannableString spannableString = new SpannableString(stringBuffer);
        TextUtils.copySpansFrom((Spanned) charSequence, i7, i8, null, spannableString, 0);
        return spannableString;
    }

    private final boolean getIsEmoji(char codePoint) {
        L.e("terra", Intrinsics.s("codePoint.code =  ", Integer.valueOf(codePoint)));
        return codePoint == 9785 || codePoint == 9760 || codePoint == 9749 || codePoint == 10083 || codePoint == 9731 || codePoint == 10024 || codePoint == 9992 || codePoint == 9973 || codePoint == 9972 || codePoint == 9981 || codePoint == 9888 || codePoint == 9924 || codePoint == 65039 || !(codePoint == 0 || codePoint == '\t' || codePoint == '\n' || codePoint == '\r' || ((' ' <= codePoint && codePoint <= 55295) || ((57344 <= codePoint && codePoint <= 65533) || (0 <= codePoint && codePoint <= 65535))));
    }

    private final boolean getIsSp(char codePoint) {
        return Character.getType(codePoint) > 10;
    }

    @NotNull
    public final InputFilter[] getFilter(int length) {
        return new InputFilter[]{new InputFilter.LengthFilter(length), getInputFilterProhibitEmoji()};
    }
}
