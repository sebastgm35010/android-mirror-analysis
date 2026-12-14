package com.google.android.libraries.navigation.internal.hw;

import android.text.SpannableStringBuilder;
import androidx.tracing.Trace;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m.a f26096a;

    public k(m mVar, CharSequence charSequence) {
        super(charSequence);
        this.f26096a = new m.a();
    }

    private final CharSequence j(String str, Object obj) {
        if (!(obj instanceof l)) {
            return (str.equals("%s") && (obj instanceof CharSequence)) ? (CharSequence) obj : String.format(str, obj);
        }
        l lVar = (l) obj;
        this.f26100e = Math.max(lVar.f26100e + 1, this.f26100e);
        return super.c(str);
    }

    public final void a(Object... objArr) {
        int i7;
        String strConcat;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("Styler.DeferredText#args");
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f26097b.toString());
            if (spannableStringBuilder.toString().contains("{0}")) {
                for (int i8 = 0; i8 < objArr.length; i8++) {
                    String strJ = com.google.android.libraries.navigation.internal.b.b.j(i8, "{", "}");
                    int iIndexOf = spannableStringBuilder.toString().indexOf(strJ);
                    if (iIndexOf < 0) {
                        throw new MissingFormatArgumentException(strJ);
                    }
                    CharSequence charSequenceJ = j("%s", objArr[i8]);
                    spannableStringBuilder.replace(iIndexOf, strJ.length() + iIndexOf, charSequenceJ);
                    spannableStringBuilder.setSpan(new j(), iIndexOf, charSequenceJ.length() + iIndexOf, 0);
                }
            } else {
                Matcher matcher = m.f26101a.matcher(spannableStringBuilder.toString());
                int length = 0;
                int i9 = 0;
                while (matcher.find()) {
                    String strGroup = matcher.group();
                    if (strGroup.equals("%%")) {
                        spannableStringBuilder.replace(matcher.start() + length, matcher.end() + length, (CharSequence) "%");
                        length--;
                    } else {
                        String strGroup2 = matcher.group(1);
                        if (strGroup2 != null) {
                            i7 = Integer.parseInt(strGroup2.substring(0, strGroup2.length() - 1)) - 1;
                            strConcat = "%".concat(String.valueOf(strGroup.substring(strGroup2.length() + 1)));
                        } else {
                            i7 = i9;
                            strConcat = strGroup;
                        }
                        if (i7 >= objArr.length) {
                            throw new MissingFormatArgumentException(strGroup);
                        }
                        CharSequence charSequenceJ2 = j(strConcat, objArr[i7]);
                        spannableStringBuilder.replace(matcher.start() + length, matcher.end() + length, charSequenceJ2);
                        spannableStringBuilder.setSpan(new j(), matcher.start() + length, matcher.start() + length + charSequenceJ2.length(), 0);
                        length += charSequenceJ2.length() - strGroup.length();
                        i9++;
                    }
                }
            }
            if (!this.f26096a.f26103a.isEmpty()) {
                j[] jVarArr = (j[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), j.class);
                int length2 = jVarArr.length;
                int[] iArr = new int[length2];
                int[] iArr2 = new int[length2];
                for (int i10 = 0; i10 < jVarArr.length; i10++) {
                    iArr[i10] = spannableStringBuilder.getSpanStart(jVarArr[i10]);
                    iArr2[i10] = spannableStringBuilder.getSpanEnd(jVarArr[i10]);
                }
                Arrays.sort(iArr);
                Arrays.sort(iArr2);
                int i11 = 0;
                for (int i12 = 0; i12 < length2; i12++) {
                    int i13 = iArr[i12];
                    if (i13 > i11) {
                        this.f26096a.a(spannableStringBuilder, this.f26100e, i11, i13);
                    }
                    i11 = iArr2[i12];
                }
                if (i11 < spannableStringBuilder.length()) {
                    this.f26096a.a(spannableStringBuilder, this.f26100e, i11, spannableStringBuilder.length());
                }
            }
            for (j jVar : (j[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), j.class)) {
                spannableStringBuilder.removeSpan(jVar);
            }
            this.f26097b = spannableStringBuilder;
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
