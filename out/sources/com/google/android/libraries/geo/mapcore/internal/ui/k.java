package com.google.android.libraries.geo.mapcore.internal.ui;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.google.android.libraries.navigation.internal.afc.ha;
import com.google.android.libraries.navigation.internal.afc.hc;
import com.mapbox.search.result.SearchAddress;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f4333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f4334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StringBuilder f4335c = new StringBuilder();

    public k(Resources resources) {
        this.f4333a = resources;
    }

    public final String a(Set set) {
        if (set.isEmpty()) {
            return "";
        }
        StringBuilder sb = this.f4335c;
        if (sb.length() > 0) {
            sb.delete(0, sb.length());
        }
        ha haVar = new ha((hc) set);
        boolean z6 = true;
        while (haVar.hasNext()) {
            if (!z6) {
                this.f4335c.append(SearchAddress.SEPARATOR);
            }
            this.f4335c.append((String) haVar.next());
            z6 = false;
        }
        return this.f4335c.toString();
    }

    public final void b(final TextView textView, final String str, final int i7, final int i8) {
        textView.post(new Runnable() { // from class: com.google.android.libraries.geo.mapcore.internal.ui.j
            @Override // java.lang.Runnable
            public final void run() {
                k kVar = this.f4328a;
                Resources resources = kVar.f4333a;
                int i9 = i8;
                int color = resources.getColor(i7);
                int color2 = resources.getColor(i9);
                float f7 = kVar.f4333a.getDisplayMetrics().density;
                TextView textView2 = textView;
                textView2.setTextColor(color);
                l lVar = new l(color2, f7, textView2.getPaint());
                String str2 = str;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                spannableStringBuilder.setSpan(lVar, 0, str2.length(), 33);
                textView2.setText(spannableStringBuilder);
            }
        });
    }
}
