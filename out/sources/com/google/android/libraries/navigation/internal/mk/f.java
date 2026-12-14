package com.google.android.libraries.navigation.internal.mk;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import android.widget.AutoCompleteTextView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements cx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final m f28873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ml.a f28874b;

    public f(m mVar, com.google.android.libraries.navigation.internal.ml.a aVar) {
        this.f28873a = mVar;
        this.f28874b = aVar;
    }

    static final Adapter c(Object obj) {
        return (Adapter) obj;
    }

    static final ListAdapter d(Object obj) {
        return (ListAdapter) obj;
    }

    /* JADX WARN: Code duplicated, block: B:1293:0x1028  */
    /* JADX WARN: Code duplicated, block: B:1295:0x102c  */
    /* JADX WARN: Code duplicated, block: B:1304:0x104a  */
    /* JADX WARN: Code duplicated, block: B:1306:0x1052  */
    /* JADX WARN: Code duplicated, block: B:1308:0x1060  */
    /* JADX WARN: Code duplicated, block: B:2577:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:2579:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:2581:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:2791:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:355:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:377:0x0509  */
    /* JADX WARN: Code duplicated, block: B:399:0x0548  */
    /* JADX WARN: Code restructure failed: missing block: B:1653:0x1519, code lost:
    
        if ((r7 instanceof android.graphics.Matrix) != false) goto L1656;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1744:0x1641, code lost:
    
        if ((r7 instanceof java.lang.Runnable) != false) goto L1747;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2495:0x2073, code lost:
    
        if ((r7 instanceof android.view.View.AccessibilityDelegate) != false) goto L2498;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x0347, code lost:
    
        if ((r7 instanceof java.lang.CharSequence) == false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x03c3, code lost:
    
        if ((r7 instanceof java.lang.CharSequence) == false) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x05f9, code lost:
    
        if ((r7 instanceof java.lang.CharSequence) == false) goto L463;
     */
    /* JADX WARN: Code restructure failed: missing block: B:999:0x0ca7, code lost:
    
        if ((r7 instanceof android.widget.AdapterView.OnItemClickListener) == false) goto L1004;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.libraries.navigation.internal.mk.cx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(com.google.android.libraries.navigation.internal.mk.cw r6, java.lang.Object r7, com.google.android.libraries.navigation.internal.mk.ck r8) {
        /*
            Method dump skipped, instruction units count: 8852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.mk.f.a(com.google.android.libraries.navigation.internal.mk.cw, java.lang.Object, com.google.android.libraries.navigation.internal.mk.ck):boolean");
    }

    @Override // com.google.android.libraries.navigation.internal.mk.cx
    public final boolean b(cw cwVar, ck ckVar) {
        if (!(cwVar instanceof e)) {
            return false;
        }
        View view = ckVar.f28817c;
        int iOrdinal = ((e) cwVar).ordinal();
        if (iOrdinal == 114) {
            if (view instanceof ListView) {
                ((ListView) view).setAdapter((ListAdapter) null);
                return true;
            }
            if (view instanceof GridView) {
                ((GridView) view).setAdapter((ListAdapter) null);
                return true;
            }
            if (view instanceof AutoCompleteTextView) {
                ((AutoCompleteTextView) view).setAdapter(null);
                return true;
            }
            if (view instanceof ViewPager) {
                ((ViewPager) view).setAdapter(null);
                return true;
            }
            if (!(view instanceof ViewGroup)) {
                return false;
            }
            m.d((ViewGroup) view);
            return true;
        }
        if (iOrdinal == 144) {
            if (!(view instanceof TextView)) {
                return false;
            }
            this.f28873a.aA(null, (TextView) view);
            return true;
        }
        if (iOrdinal == 246) {
            if (!(view instanceof ViewPager)) {
                return false;
            }
            com.google.android.libraries.navigation.internal.ml.b bVar = (com.google.android.libraries.navigation.internal.ml.b) ((ViewPager) view).getAdapter();
            if (bVar != null) {
                bVar.b(null);
            }
            return true;
        }
        if (iOrdinal == 249) {
            if (!(view instanceof ViewPager)) {
                return false;
            }
            this.f28873a.bD(null, (ViewPager) view);
            return true;
        }
        if (iOrdinal == 139) {
            if (!(view instanceof View)) {
                return false;
            }
            m.c(view);
            return true;
        }
        if (iOrdinal == 140) {
            return (view instanceof View) && this.f28873a.g(null, view);
        }
        if (iOrdinal == 150) {
            if (!(view instanceof View)) {
                return false;
            }
            this.f28873a.aD(null, view);
            return true;
        }
        if (iOrdinal == 151) {
            if (!(view instanceof View)) {
                return false;
            }
            this.f28873a.aE(view);
            return true;
        }
        if (iOrdinal == 153) {
            if (!(view instanceof View)) {
                return false;
            }
            this.f28873a.aF(null, view, ckVar);
            return true;
        }
        if (iOrdinal == 154) {
            if (!(view instanceof View)) {
                return false;
            }
            this.f28873a.aG(null, view, ckVar);
            return true;
        }
        if (iOrdinal == 156) {
            if (!(view instanceof RadioGroup)) {
                return false;
            }
            ((RadioGroup) view).setOnCheckedChangeListener(null);
            return true;
        }
        if (iOrdinal == 157) {
            if (!(view instanceof SwipeRefreshLayout)) {
                return false;
            }
            ((SwipeRefreshLayout) view).setOnRefreshListener(null);
            return true;
        }
        switch (iOrdinal) {
            case 160:
                if (!(view instanceof TextView)) {
                    return false;
                }
                this.f28873a.aI(null, (TextView) view, ckVar);
                return true;
            case 161:
                if (!(view instanceof TimePicker)) {
                    return false;
                }
                ((TimePicker) view).setOnTimeChangedListener(null);
                return true;
            case 162:
                if (!(view instanceof View)) {
                    return false;
                }
                this.f28873a.aK(null, view);
                return true;
            default:
                return false;
        }
    }
}
