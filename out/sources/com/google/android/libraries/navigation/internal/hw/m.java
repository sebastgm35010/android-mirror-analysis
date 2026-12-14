package com.google.android.libraries.navigation.internal.hw;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f26101a = Pattern.compile("%(\\d+\\$)?([-#+ 0,(\\<]*)?(\\d+)?(\\.\\d+)?([tT])?([a-zA-Z%])");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f26102b;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f26103a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList f26104b = new ArrayList();

        public final void a(SpannableStringBuilder spannableStringBuilder, int i7, int i8, int i9) {
            ArrayList arrayList = this.f26103a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap((CharacterStyle) arrayList.get(i10)), i8, i9, (i7 << 16) | 33);
            }
        }

        public final void b(a aVar) {
            this.f26103a.addAll(aVar.f26103a);
            this.f26104b.addAll(aVar.f26104b);
        }

        public final void c() {
            this.f26103a.add(new StyleSpan(1));
        }

        public final void d(int i7) {
            this.f26103a.add(new ForegroundColorSpan(i7));
        }

        public final void e(float f7) {
            this.f26103a.add(new RelativeSizeSpan(f7));
        }
    }

    public m(Resources resources) {
        this.f26102b = resources;
    }

    public static final Spannable g(com.google.android.libraries.navigation.internal.nj.a aVar, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(aVar, 0, str.length(), 33);
        return spannableStringBuilder;
    }

    public final Spannable a(Drawable drawable, float f7) {
        return c(drawable, f7, " ");
    }

    public final Spannable b(Drawable drawable, float f7, float f8) {
        return d(drawable, 0.0f, 0.0f, " ");
    }

    public final Spannable c(Drawable drawable, float f7, String str) {
        return g(new com.google.android.libraries.navigation.internal.nj.a(drawable, f7), str);
    }

    public final Spannable d(Drawable drawable, float f7, float f8, String str) {
        return g(new com.google.android.libraries.navigation.internal.nj.a(drawable, f7, f8), str);
    }

    public final k e(int i7) {
        return new k(this, this.f26102b.getString(i7));
    }

    public final k f(int i7, int i8) {
        return new k(this, this.f26102b.getQuantityString(i7, i8));
    }
}
