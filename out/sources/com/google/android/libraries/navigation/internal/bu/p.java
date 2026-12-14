package com.google.android.libraries.navigation.internal.bu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.StyleSpan;
import androidx.core.content.ContextCompat;
import androidx.core.text.BidiFormatter;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.aco.ae;
import com.google.android.libraries.navigation.internal.aco.ah;
import com.google.android.libraries.navigation.internal.aco.aj;
import com.google.android.libraries.navigation.internal.aco.gk;
import com.google.android.libraries.navigation.internal.aco.gl;
import com.google.android.libraries.navigation.internal.hm.x;
import com.google.android.libraries.navigation.internal.ya.ao;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.gv;
import com.google.android.libraries.navigation.internal.yc.gx;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21264a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bu.p");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f21265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bq.d f21266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bq.a f21267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f21268e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final BidiFormatter f21271h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f21273j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.l.a f21274k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f21269f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f21270g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f21272i = aq.b(null);

    public p(o oVar) {
        this.f21265b = oVar.f21257a;
        this.f21266c = oVar.f21258b;
        this.f21274k = oVar.f21263g;
        this.f21267d = oVar.f21259c;
        this.f21268e = oVar.f21261e;
        this.f21271h = oVar.f21260d;
        this.f21273j = oVar.f21262f;
    }

    private final Drawable b(ah ahVar) {
        if (this.f21266c == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f21264a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('^')).p("Component icon was found in renderable component but DirectionsIconManager was not specified.");
            return null;
        }
        if (this.f21274k == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f21264a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(']')).p("Component icon was found in renderable component but DarkModeIndicator was not specified.");
            return null;
        }
        int iA = ae.a(ahVar.f13351c);
        if (iA == 0) {
            iA = ae.f13336a;
        }
        if (iA == ae.f13338c && (ahVar.f13350b & 2) != 0) {
            return this.f21266c.g(ahVar.f13352d, this.f21267d, false, null);
        }
        if (this.f21266c == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f21264a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('_')).p("iconManager is null");
            return null;
        }
        String str = ((d) l.a(ahVar)).f21242a;
        if (str == null) {
            return null;
        }
        return this.f21266c.a(str, x.f26013c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final CharSequence c(er erVar) {
        nk it = erVar.iterator();
        ArrayList arrayList = new ArrayList();
        CharSequence charSequenceD = d((gl) it.next(), true, !it.hasNext(), null);
        arrayList.add(charSequenceD);
        String strValueOf = String.valueOf(charSequenceD.toString());
        Resources resources = this.f21265b.getResources();
        String strConcat = "\u200b".concat(strValueOf);
        while (it.hasNext()) {
            CharSequence charSequenceD2 = d((gl) it.next(), false, !it.hasNext(), null);
            arrayList.add(charSequenceD2);
            strConcat = resources.getString(it.hasNext() ? com.google.android.libraries.navigation.internal.ca.g.E : com.google.android.libraries.navigation.internal.ca.g.D, strConcat, charSequenceD2);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strConcat);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            CharSequence charSequence = (CharSequence) arrayList.get(i7);
            String string = charSequence.toString();
            int iIndexOf = strConcat.indexOf(string, 0);
            while (iIndexOf >= 0) {
                final Integer numValueOf = Integer.valueOf(iIndexOf);
                Optional optionalFindFirst = arrayList2.stream().filter(new Predicate() { // from class: com.google.android.libraries.navigation.internal.bu.m
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return ((Integer) ((ao) obj).f39444a).equals(numValueOf);
                    }
                }).findFirst();
                if (!optionalFindFirst.isPresent()) {
                    break;
                }
                iIndexOf = strConcat.indexOf(string, ((Integer) ((ao) optionalFindFirst.get()).f39445b).intValue());
            }
            if (iIndexOf >= 0) {
                int length = string.length() + iIndexOf;
                spannableStringBuilder.replace(iIndexOf, length, charSequence);
                arrayList2.add(new ao(Integer.valueOf(iIndexOf), Integer.valueOf(length)));
            }
        }
        Collections.sort(arrayList2, Comparator.comparing(new Function() { // from class: com.google.android.libraries.navigation.internal.bu.n
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (Integer) ((ao) obj).f39444a;
            }
        }));
        for (int i8 = 1; i8 < arrayList2.size(); i8++) {
            spannableStringBuilder.setSpan(new a(), ((Integer) ((ao) arrayList2.get(i8 - 1)).f39445b).intValue(), ((Integer) ((ao) arrayList2.get(i8)).f39444a).intValue(), 0);
        }
        return spannableStringBuilder;
    }

    private final CharSequence d(gl glVar, boolean z6, boolean z7, Integer num) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("\u200b");
        aj ajVar = glVar.f13981d;
        int i7 = (ajVar == null ? aj.f13356a : ajVar).f13358b & 1;
        if (i7 != 0) {
            if (ajVar == null) {
                ajVar = aj.f13356a;
            }
            spannableStringBuilder.append((CharSequence) ajVar.f13359c);
            spannableStringBuilder.append((char) 8203);
        }
        v vVar = new v(glVar, z6, z7, this.f21265b.getResources(), this.f21266c, 0);
        if (i7 != 0) {
            vVar.f21279a = null;
        }
        aj ajVar2 = glVar.f13981d;
        if (ajVar2 == null) {
            ajVar2 = aj.f13356a;
        }
        if (ajVar2.f13360d) {
            spannableStringBuilder.setSpan(new StyleSpan(1), 0, spannableStringBuilder.length(), 0);
        }
        spannableStringBuilder.setSpan(vVar, 0, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    private static boolean e(gl glVar) {
        int iA = gk.a(glVar.f13980c);
        if (iA == 0) {
            iA = gk.f13951a;
        }
        if (iA != gk.f13957g) {
            return false;
        }
        if ((glVar.f13979b & 4) == 0) {
            return true;
        }
        ah ahVar = glVar.f13982e;
        if (((ahVar == null ? ah.f13348a : ahVar).f13350b & 2) != 0) {
            return false;
        }
        if (ahVar == null) {
            ahVar = ah.f13348a;
        }
        return ahVar.f13353e.size() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:108:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:112:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:141:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    /* JADX WARN: Code duplicated, block: B:66:0x0106  */
    /* JADX WARN: Code duplicated, block: B:68:0x010a A[PHI: r6
  0x010a: PHI (r6v10 java.lang.CharSequence) = (r6v62 java.lang.CharSequence), (r6v63 java.lang.CharSequence), (r6v64 java.lang.CharSequence) binds: [B:119:0x01fa, B:96:0x018c, B:67:0x0108] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x010d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0113  */
    /* JADX WARN: Code duplicated, block: B:73:0x0117  */
    /* JADX WARN: Code duplicated, block: B:76:0x011f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0122  */
    /* JADX WARN: Code duplicated, block: B:79:0x0133  */
    /* JADX WARN: Code duplicated, block: B:81:0x013b  */
    /* JADX WARN: Code duplicated, block: B:83:0x013f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0143  */
    /* JADX WARN: Code duplicated, block: B:88:0x014d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0159  */
    /* JADX WARN: Code duplicated, block: B:92:0x0161  */
    /* JADX WARN: Code duplicated, block: B:93:0x0186  */
    /* JADX WARN: Code duplicated, block: B:95:0x018a  */
    public final CharSequence a(Collection collection) {
        int iA;
        int iA2;
        int i7;
        Drawable drawable;
        CharSequence charSequenceB;
        CharSequence charSequence;
        int i8;
        aj ajVar;
        String str;
        String str2;
        String strUnicodeWrap;
        int i9;
        com.google.android.libraries.navigation.internal.hw.l lVar;
        ah ahVar;
        Drawable drawableB;
        String str3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        gv gvVarI = gx.i(collection.iterator());
        while (true) {
            boolean z6 = false;
            while (gvVarI.hasNext()) {
                gl glVar = (gl) gvVarI.a();
                if (e(glVar)) {
                    em emVar = new em();
                    emVar.h((gl) gvVarI.next());
                    while (gvVarI.hasNext()) {
                        gl glVar2 = (gl) gvVarI.a();
                        int iA3 = gk.a(glVar2.f13980c);
                        if (iA3 == 0) {
                            iA3 = gk.f13951a;
                        }
                        if (iA3 != gk.f13962l && !e(glVar2)) {
                            break;
                        }
                        glVar = (gl) gvVarI.next();
                        if (e(glVar)) {
                            aj ajVar2 = glVar.f13981d;
                            if (ajVar2 == null) {
                                ajVar2 = aj.f13356a;
                            }
                            if ((ajVar2.f13358b & 1) != 0) {
                                emVar.h(glVar);
                            }
                        }
                    }
                    charSequenceB = c(emVar.g());
                } else {
                    gl glVar3 = (gl) gvVarI.next();
                    if (e(glVar3)) {
                        aj ajVar3 = glVar3.f13981d;
                        if (ajVar3 == null) {
                            ajVar3 = aj.f13356a;
                        }
                        if ((ajVar3.f13358b & 1) != 0) {
                            charSequenceB = c(er.q(glVar3));
                        } else {
                            iA = gk.a(glVar3.f13980c);
                            if (iA == 0) {
                                iA = gk.f13951a;
                            }
                            if (iA == gk.f13969s) {
                                iA2 = gk.a(glVar3.f13980c);
                                if (iA2 == 0) {
                                    iA2 = gk.f13951a;
                                }
                                i7 = iA2 - 1;
                                if (iA2 == 0) {
                                    throw null;
                                }
                                if (i7 == 9) {
                                    drawable = ContextCompat.getDrawable(this.f21265b, com.google.android.libraries.navigation.internal.f.d.f24253w);
                                    if (drawable != null) {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        spannableStringBuilder2.append(' ');
                                        spannableStringBuilder2.append((CharSequence) new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).d(drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), this.f21265b.getString(com.google.android.libraries.navigation.internal.ca.g.F)));
                                        spannableStringBuilder2.append(' ');
                                        charSequence = spannableStringBuilder2;
                                        charSequenceB = charSequence;
                                    } else {
                                        charSequenceB = null;
                                    }
                                } else if (i7 == 10) {
                                    charSequenceB = null;
                                } else if (i7 != 20) {
                                    if (i7 != 22) {
                                        i8 = glVar3.f13979b;
                                        if ((i8 & 4) != 0) {
                                            ahVar = glVar3.f13982e;
                                            if (ahVar == null) {
                                                ahVar = ah.f13348a;
                                            }
                                            drawableB = b(ahVar);
                                            if (drawableB == null) {
                                                charSequenceB = null;
                                            } else {
                                                charSequenceB = new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).d(drawableB, 0.0f, 0.0f, (ahVar.f13350b & 4) != 0 ? ahVar.f13354f : " ");
                                            }
                                        } else if ((i8 & 2) == 0) {
                                            charSequenceB = null;
                                        } else {
                                            ajVar = glVar3.f13981d;
                                            if (ajVar == null) {
                                                ajVar = aj.f13356a;
                                            }
                                            str = ajVar.f13359c;
                                            if (!str.isEmpty()) {
                                                strUnicodeWrap = this.f21271h.unicodeWrap(str);
                                                i9 = ajVar.f13358b;
                                                if ((i9 & 4) != 0) {
                                                    if (com.google.android.libraries.navigation.internal.hp.c.b(ajVar.f13361e)) {
                                                        Pattern pattern = com.google.android.libraries.navigation.internal.hw.m.f26101a;
                                                        this.f21265b.getResources();
                                                        lVar = new com.google.android.libraries.navigation.internal.hw.l(com.google.android.libraries.navigation.internal.b.b.g(strUnicodeWrap, " ", " "));
                                                        int color = Color.parseColor(ajVar.f13361e);
                                                        com.google.android.libraries.navigation.internal.hw.m.a aVar = lVar.f26098c;
                                                        aVar.f26103a.add(new BackgroundColorSpan(color));
                                                        lVar.f26098c = aVar;
                                                    }
                                                    if ((ajVar.f13358b & 8) != 0) {
                                                        lVar.i(Color.parseColor(ajVar.f13362f));
                                                    }
                                                    if (ajVar.f13360d) {
                                                        lVar.g();
                                                    }
                                                    charSequenceB = lVar.b();
                                                } else if ((i9 & 8) == 0) {
                                                    charSequence = strUnicodeWrap;
                                                    if (!ajVar.f13360d) {
                                                        charSequenceB = charSequence;
                                                    }
                                                }
                                                Pattern pattern2 = com.google.android.libraries.navigation.internal.hw.m.f26101a;
                                                this.f21265b.getResources();
                                                lVar = new com.google.android.libraries.navigation.internal.hw.l(strUnicodeWrap);
                                                if ((ajVar.f13358b & 8) != 0) {
                                                    lVar.i(Color.parseColor(ajVar.f13362f));
                                                }
                                                if (ajVar.f13360d) {
                                                    lVar.g();
                                                }
                                                charSequenceB = lVar.b();
                                            } else if ((ajVar.f13358b & 4) != 0) {
                                                str2 = ajVar.f13361e;
                                                if (com.google.android.libraries.navigation.internal.hp.c.b(str2)) {
                                                    charSequenceB = new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).b(new ColorDrawable(Color.parseColor(str2)), 0.0f, 0.0f);
                                                } else {
                                                    charSequenceB = null;
                                                }
                                            } else {
                                                charSequenceB = null;
                                            }
                                        }
                                    } else {
                                        str3 = this.f21268e;
                                        charSequence = str3;
                                        if (str3 != null) {
                                            charSequenceB = charSequence;
                                        } else {
                                            i8 = glVar3.f13979b;
                                            if ((i8 & 4) != 0) {
                                                ahVar = glVar3.f13982e;
                                                if (ahVar == null) {
                                                    ahVar = ah.f13348a;
                                                }
                                                drawableB = b(ahVar);
                                                if (drawableB == null) {
                                                    charSequenceB = null;
                                                } else {
                                                    charSequenceB = new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).d(drawableB, 0.0f, 0.0f, (ahVar.f13350b & 4) != 0 ? ahVar.f13354f : " ");
                                                }
                                            } else if ((i8 & 2) == 0) {
                                                charSequenceB = null;
                                            } else {
                                                ajVar = glVar3.f13981d;
                                                if (ajVar == null) {
                                                    ajVar = aj.f13356a;
                                                }
                                                str = ajVar.f13359c;
                                                if (!str.isEmpty()) {
                                                    strUnicodeWrap = this.f21271h.unicodeWrap(str);
                                                    i9 = ajVar.f13358b;
                                                    if ((i9 & 4) != 0) {
                                                        if (com.google.android.libraries.navigation.internal.hp.c.b(ajVar.f13361e)) {
                                                            Pattern pattern3 = com.google.android.libraries.navigation.internal.hw.m.f26101a;
                                                            this.f21265b.getResources();
                                                            lVar = new com.google.android.libraries.navigation.internal.hw.l(com.google.android.libraries.navigation.internal.b.b.g(strUnicodeWrap, " ", " "));
                                                            int color2 = Color.parseColor(ajVar.f13361e);
                                                            com.google.android.libraries.navigation.internal.hw.m.a aVar2 = lVar.f26098c;
                                                            aVar2.f26103a.add(new BackgroundColorSpan(color2));
                                                            lVar.f26098c = aVar2;
                                                        }
                                                        if ((ajVar.f13358b & 8) != 0) {
                                                            lVar.i(Color.parseColor(ajVar.f13362f));
                                                        }
                                                        if (ajVar.f13360d) {
                                                            lVar.g();
                                                        }
                                                        charSequenceB = lVar.b();
                                                    } else if ((i9 & 8) == 0) {
                                                        charSequence = strUnicodeWrap;
                                                        if (!ajVar.f13360d) {
                                                            charSequenceB = charSequence;
                                                        }
                                                    }
                                                    Pattern pattern4 = com.google.android.libraries.navigation.internal.hw.m.f26101a;
                                                    this.f21265b.getResources();
                                                    lVar = new com.google.android.libraries.navigation.internal.hw.l(strUnicodeWrap);
                                                    if ((ajVar.f13358b & 8) != 0) {
                                                        lVar.i(Color.parseColor(ajVar.f13362f));
                                                    }
                                                    if (ajVar.f13360d) {
                                                        lVar.g();
                                                    }
                                                    charSequenceB = lVar.b();
                                                } else if ((ajVar.f13358b & 4) != 0) {
                                                    str2 = ajVar.f13361e;
                                                    if (com.google.android.libraries.navigation.internal.hp.c.b(str2)) {
                                                        charSequenceB = new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).b(new ColorDrawable(Color.parseColor(str2)), 0.0f, 0.0f);
                                                    } else {
                                                        charSequenceB = null;
                                                    }
                                                } else {
                                                    charSequenceB = null;
                                                }
                                            }
                                        }
                                    }
                                } else if (true != this.f21273j) {
                                    charSequenceB = "  •  ";
                                } else {
                                    charSequenceB = "\n";
                                }
                            } else {
                                iA2 = gk.a(glVar3.f13980c);
                                if (iA2 == 0) {
                                    iA2 = gk.f13951a;
                                }
                                i7 = iA2 - 1;
                                if (iA2 == 0) {
                                    throw null;
                                }
                                if (i7 == 9) {
                                    drawable = ContextCompat.getDrawable(this.f21265b, com.google.android.libraries.navigation.internal.f.d.f24253w);
                                    if (drawable != null) {
                                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                        spannableStringBuilder3.append(' ');
                                        spannableStringBuilder3.append((CharSequence) new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).d(drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), this.f21265b.getString(com.google.android.libraries.navigation.internal.ca.g.F)));
                                        spannableStringBuilder3.append(' ');
                                        charSequence = spannableStringBuilder3;
                                        charSequenceB = charSequence;
                                    } else {
                                        charSequenceB = null;
                                    }
                                } else if (i7 == 10) {
                                    charSequenceB = null;
                                } else if (i7 != 20) {
                                    if (i7 != 22) {
                                        i8 = glVar3.f13979b;
                                        if ((i8 & 4) != 0) {
                                            ahVar = glVar3.f13982e;
                                            if (ahVar == null) {
                                                ahVar = ah.f13348a;
                                            }
                                            drawableB = b(ahVar);
                                            if (drawableB == null) {
                                                charSequenceB = null;
                                            } else {
                                                charSequenceB = new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).d(drawableB, 0.0f, 0.0f, (ahVar.f13350b & 4) != 0 ? ahVar.f13354f : " ");
                                            }
                                        } else if ((i8 & 2) == 0) {
                                            charSequenceB = null;
                                        } else {
                                            ajVar = glVar3.f13981d;
                                            if (ajVar == null) {
                                                ajVar = aj.f13356a;
                                            }
                                            str = ajVar.f13359c;
                                            if (!str.isEmpty()) {
                                                strUnicodeWrap = this.f21271h.unicodeWrap(str);
                                                i9 = ajVar.f13358b;
                                                if ((i9 & 4) != 0) {
                                                    if (com.google.android.libraries.navigation.internal.hp.c.b(ajVar.f13361e)) {
                                                        Pattern pattern5 = com.google.android.libraries.navigation.internal.hw.m.f26101a;
                                                        this.f21265b.getResources();
                                                        lVar = new com.google.android.libraries.navigation.internal.hw.l(com.google.android.libraries.navigation.internal.b.b.g(strUnicodeWrap, " ", " "));
                                                        int color3 = Color.parseColor(ajVar.f13361e);
                                                        com.google.android.libraries.navigation.internal.hw.m.a aVar3 = lVar.f26098c;
                                                        aVar3.f26103a.add(new BackgroundColorSpan(color3));
                                                        lVar.f26098c = aVar3;
                                                    }
                                                    if ((ajVar.f13358b & 8) != 0) {
                                                        lVar.i(Color.parseColor(ajVar.f13362f));
                                                    }
                                                    if (ajVar.f13360d) {
                                                        lVar.g();
                                                    }
                                                    charSequenceB = lVar.b();
                                                } else if ((i9 & 8) == 0) {
                                                    charSequence = strUnicodeWrap;
                                                    if (!ajVar.f13360d) {
                                                        charSequenceB = charSequence;
                                                    }
                                                }
                                                Pattern pattern6 = com.google.android.libraries.navigation.internal.hw.m.f26101a;
                                                this.f21265b.getResources();
                                                lVar = new com.google.android.libraries.navigation.internal.hw.l(strUnicodeWrap);
                                                if ((ajVar.f13358b & 8) != 0) {
                                                    lVar.i(Color.parseColor(ajVar.f13362f));
                                                }
                                                if (ajVar.f13360d) {
                                                    lVar.g();
                                                }
                                                charSequenceB = lVar.b();
                                            } else if ((ajVar.f13358b & 4) != 0) {
                                                str2 = ajVar.f13361e;
                                                if (com.google.android.libraries.navigation.internal.hp.c.b(str2)) {
                                                    charSequenceB = new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).b(new ColorDrawable(Color.parseColor(str2)), 0.0f, 0.0f);
                                                } else {
                                                    charSequenceB = null;
                                                }
                                            } else {
                                                charSequenceB = null;
                                            }
                                        }
                                    } else {
                                        str3 = this.f21268e;
                                        charSequence = str3;
                                        if (str3 != null) {
                                            charSequenceB = charSequence;
                                        } else {
                                            i8 = glVar3.f13979b;
                                            if ((i8 & 4) != 0) {
                                                ahVar = glVar3.f13982e;
                                                if (ahVar == null) {
                                                    ahVar = ah.f13348a;
                                                }
                                                drawableB = b(ahVar);
                                                if (drawableB == null) {
                                                    charSequenceB = null;
                                                } else {
                                                    charSequenceB = new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).d(drawableB, 0.0f, 0.0f, (ahVar.f13350b & 4) != 0 ? ahVar.f13354f : " ");
                                                }
                                            } else if ((i8 & 2) == 0) {
                                                charSequenceB = null;
                                            } else {
                                                ajVar = glVar3.f13981d;
                                                if (ajVar == null) {
                                                    ajVar = aj.f13356a;
                                                }
                                                str = ajVar.f13359c;
                                                if (!str.isEmpty()) {
                                                    strUnicodeWrap = this.f21271h.unicodeWrap(str);
                                                    i9 = ajVar.f13358b;
                                                    if ((i9 & 4) != 0) {
                                                        if (com.google.android.libraries.navigation.internal.hp.c.b(ajVar.f13361e)) {
                                                            Pattern pattern7 = com.google.android.libraries.navigation.internal.hw.m.f26101a;
                                                            this.f21265b.getResources();
                                                            lVar = new com.google.android.libraries.navigation.internal.hw.l(com.google.android.libraries.navigation.internal.b.b.g(strUnicodeWrap, " ", " "));
                                                            int color4 = Color.parseColor(ajVar.f13361e);
                                                            com.google.android.libraries.navigation.internal.hw.m.a aVar4 = lVar.f26098c;
                                                            aVar4.f26103a.add(new BackgroundColorSpan(color4));
                                                            lVar.f26098c = aVar4;
                                                        }
                                                        if ((ajVar.f13358b & 8) != 0) {
                                                            lVar.i(Color.parseColor(ajVar.f13362f));
                                                        }
                                                        if (ajVar.f13360d) {
                                                            lVar.g();
                                                        }
                                                        charSequenceB = lVar.b();
                                                    } else if ((i9 & 8) == 0) {
                                                        charSequence = strUnicodeWrap;
                                                        if (!ajVar.f13360d) {
                                                            charSequenceB = charSequence;
                                                        }
                                                    }
                                                    Pattern pattern8 = com.google.android.libraries.navigation.internal.hw.m.f26101a;
                                                    this.f21265b.getResources();
                                                    lVar = new com.google.android.libraries.navigation.internal.hw.l(strUnicodeWrap);
                                                    if ((ajVar.f13358b & 8) != 0) {
                                                        lVar.i(Color.parseColor(ajVar.f13362f));
                                                    }
                                                    if (ajVar.f13360d) {
                                                        lVar.g();
                                                    }
                                                    charSequenceB = lVar.b();
                                                } else if ((ajVar.f13358b & 4) != 0) {
                                                    str2 = ajVar.f13361e;
                                                    if (com.google.android.libraries.navigation.internal.hp.c.b(str2)) {
                                                        charSequenceB = new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).b(new ColorDrawable(Color.parseColor(str2)), 0.0f, 0.0f);
                                                    } else {
                                                        charSequenceB = null;
                                                    }
                                                } else {
                                                    charSequenceB = null;
                                                }
                                            }
                                        }
                                    }
                                } else if (true != this.f21273j) {
                                    charSequenceB = "  •  ";
                                } else {
                                    charSequenceB = "\n";
                                }
                            }
                        }
                    } else {
                        iA = gk.a(glVar3.f13980c);
                        if (iA == 0) {
                            iA = gk.f13951a;
                        }
                        if (iA == gk.f13969s || (glVar3.f13979b & 4) == 0) {
                            iA2 = gk.a(glVar3.f13980c);
                            if (iA2 == 0) {
                                iA2 = gk.f13951a;
                            }
                            i7 = iA2 - 1;
                            if (iA2 == 0) {
                                throw null;
                            }
                            if (i7 == 9) {
                                drawable = ContextCompat.getDrawable(this.f21265b, com.google.android.libraries.navigation.internal.f.d.f24253w);
                                if (drawable != null) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                                    spannableStringBuilder4.append(' ');
                                    spannableStringBuilder4.append((CharSequence) new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).d(drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), this.f21265b.getString(com.google.android.libraries.navigation.internal.ca.g.F)));
                                    spannableStringBuilder4.append(' ');
                                    charSequence = spannableStringBuilder4;
                                    charSequenceB = charSequence;
                                } else {
                                    charSequenceB = null;
                                }
                            } else if (i7 == 10) {
                                charSequenceB = null;
                            } else if (i7 != 20) {
                                if (i7 != 22) {
                                    i8 = glVar3.f13979b;
                                    if ((i8 & 4) != 0) {
                                        ahVar = glVar3.f13982e;
                                        if (ahVar == null) {
                                            ahVar = ah.f13348a;
                                        }
                                        drawableB = b(ahVar);
                                        if (drawableB == null) {
                                            charSequenceB = null;
                                        } else {
                                            charSequenceB = new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).d(drawableB, 0.0f, 0.0f, (ahVar.f13350b & 4) != 0 ? ahVar.f13354f : " ");
                                        }
                                    } else if ((i8 & 2) == 0) {
                                        charSequenceB = null;
                                    } else {
                                        ajVar = glVar3.f13981d;
                                        if (ajVar == null) {
                                            ajVar = aj.f13356a;
                                        }
                                        str = ajVar.f13359c;
                                        if (!str.isEmpty()) {
                                            strUnicodeWrap = this.f21271h.unicodeWrap(str);
                                            i9 = ajVar.f13358b;
                                            if ((i9 & 4) != 0) {
                                                if (com.google.android.libraries.navigation.internal.hp.c.b(ajVar.f13361e)) {
                                                    Pattern pattern9 = com.google.android.libraries.navigation.internal.hw.m.f26101a;
                                                    this.f21265b.getResources();
                                                    lVar = new com.google.android.libraries.navigation.internal.hw.l(com.google.android.libraries.navigation.internal.b.b.g(strUnicodeWrap, " ", " "));
                                                    int color5 = Color.parseColor(ajVar.f13361e);
                                                    com.google.android.libraries.navigation.internal.hw.m.a aVar5 = lVar.f26098c;
                                                    aVar5.f26103a.add(new BackgroundColorSpan(color5));
                                                    lVar.f26098c = aVar5;
                                                }
                                                if ((ajVar.f13358b & 8) != 0 && com.google.android.libraries.navigation.internal.hp.c.b(ajVar.f13362f)) {
                                                    lVar.i(Color.parseColor(ajVar.f13362f));
                                                }
                                                if (ajVar.f13360d) {
                                                    lVar.g();
                                                }
                                                charSequenceB = lVar.b();
                                            } else if ((i9 & 8) == 0) {
                                                charSequence = strUnicodeWrap;
                                                if (!ajVar.f13360d) {
                                                    charSequenceB = charSequence;
                                                }
                                            }
                                            Pattern pattern10 = com.google.android.libraries.navigation.internal.hw.m.f26101a;
                                            this.f21265b.getResources();
                                            lVar = new com.google.android.libraries.navigation.internal.hw.l(strUnicodeWrap);
                                            if ((ajVar.f13358b & 8) != 0) {
                                                lVar.i(Color.parseColor(ajVar.f13362f));
                                            }
                                            if (ajVar.f13360d) {
                                                lVar.g();
                                            }
                                            charSequenceB = lVar.b();
                                        } else if ((ajVar.f13358b & 4) != 0) {
                                            str2 = ajVar.f13361e;
                                            if (com.google.android.libraries.navigation.internal.hp.c.b(str2)) {
                                                charSequenceB = new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).b(new ColorDrawable(Color.parseColor(str2)), 0.0f, 0.0f);
                                            } else {
                                                charSequenceB = null;
                                            }
                                        } else {
                                            charSequenceB = null;
                                        }
                                    }
                                } else {
                                    str3 = this.f21268e;
                                    charSequence = str3;
                                    if (str3 != null) {
                                        charSequenceB = charSequence;
                                    } else {
                                        i8 = glVar3.f13979b;
                                        if ((i8 & 4) != 0) {
                                            ahVar = glVar3.f13982e;
                                            if (ahVar == null) {
                                                ahVar = ah.f13348a;
                                            }
                                            drawableB = b(ahVar);
                                            if (drawableB == null) {
                                                charSequenceB = null;
                                            } else {
                                                charSequenceB = new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).d(drawableB, 0.0f, 0.0f, (ahVar.f13350b & 4) != 0 ? ahVar.f13354f : " ");
                                            }
                                        } else if ((i8 & 2) == 0) {
                                            charSequenceB = null;
                                        } else {
                                            ajVar = glVar3.f13981d;
                                            if (ajVar == null) {
                                                ajVar = aj.f13356a;
                                            }
                                            str = ajVar.f13359c;
                                            if (!str.isEmpty()) {
                                                strUnicodeWrap = this.f21271h.unicodeWrap(str);
                                                i9 = ajVar.f13358b;
                                                if ((i9 & 4) != 0) {
                                                    if (com.google.android.libraries.navigation.internal.hp.c.b(ajVar.f13361e)) {
                                                        Pattern pattern11 = com.google.android.libraries.navigation.internal.hw.m.f26101a;
                                                        this.f21265b.getResources();
                                                        lVar = new com.google.android.libraries.navigation.internal.hw.l(com.google.android.libraries.navigation.internal.b.b.g(strUnicodeWrap, " ", " "));
                                                        int color6 = Color.parseColor(ajVar.f13361e);
                                                        com.google.android.libraries.navigation.internal.hw.m.a aVar6 = lVar.f26098c;
                                                        aVar6.f26103a.add(new BackgroundColorSpan(color6));
                                                        lVar.f26098c = aVar6;
                                                    }
                                                    if ((ajVar.f13358b & 8) != 0) {
                                                        lVar.i(Color.parseColor(ajVar.f13362f));
                                                    }
                                                    if (ajVar.f13360d) {
                                                        lVar.g();
                                                    }
                                                    charSequenceB = lVar.b();
                                                } else if ((i9 & 8) == 0) {
                                                    charSequence = strUnicodeWrap;
                                                    if (!ajVar.f13360d) {
                                                        charSequenceB = charSequence;
                                                    }
                                                }
                                                Pattern pattern12 = com.google.android.libraries.navigation.internal.hw.m.f26101a;
                                                this.f21265b.getResources();
                                                lVar = new com.google.android.libraries.navigation.internal.hw.l(strUnicodeWrap);
                                                if ((ajVar.f13358b & 8) != 0) {
                                                    lVar.i(Color.parseColor(ajVar.f13362f));
                                                }
                                                if (ajVar.f13360d) {
                                                    lVar.g();
                                                }
                                                charSequenceB = lVar.b();
                                            } else if ((ajVar.f13358b & 4) != 0) {
                                                str2 = ajVar.f13361e;
                                                if (com.google.android.libraries.navigation.internal.hp.c.b(str2)) {
                                                    charSequenceB = new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).b(new ColorDrawable(Color.parseColor(str2)), 0.0f, 0.0f);
                                                } else {
                                                    charSequenceB = null;
                                                }
                                            } else {
                                                charSequenceB = null;
                                            }
                                        }
                                    }
                                }
                            } else if (true != this.f21273j) {
                                charSequenceB = "  •  ";
                            } else {
                                charSequenceB = "\n";
                            }
                        } else {
                            ah ahVar2 = glVar3.f13982e;
                            if (ahVar2 == null) {
                                ahVar2 = ah.f13348a;
                            }
                            Drawable drawableB2 = b(ahVar2);
                            if (drawableB2 == null) {
                                charSequenceB = "";
                            } else {
                                CharSequence[] charSequenceArr = new CharSequence[3];
                                charSequenceArr[0] = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
                                charSequenceArr[1] = new com.google.android.libraries.navigation.internal.hw.m(this.f21265b.getResources()).d(drawableB2, 0.0f, 0.0f, (ahVar2.f13350b & 4) != 0 ? ahVar2.f13354f : " ");
                                charSequenceArr[2] = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
                                charSequenceB = TextUtils.concat(charSequenceArr);
                            }
                        }
                    }
                }
                if (charSequenceB != null) {
                    int iA4 = gk.a(glVar.f13980c);
                    if (iA4 == 0) {
                        iA4 = gk.f13951a;
                    }
                    boolean z7 = iA4 == gk.f13954d;
                    if (!z6 && spannableStringBuilder.length() > 0 && !z7) {
                        spannableStringBuilder.append((CharSequence) this.f21272i);
                    }
                    spannableStringBuilder.append(charSequenceB);
                    if (glVar.f13983f || z7) {
                        z6 = true;
                    }
                }
            }
            return spannableStringBuilder;
        }
    }
}
