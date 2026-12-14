package com.google.android.libraries.navigation.internal.mk;

import android.animation.LayoutTransition;
import android.animation.StateListAnimator;
import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.AbsSeekBar;
import android.widget.AutoCompleteTextView;
import android.widget.CalendarView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.NumberPicker;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.ToggleButton;
import android.widget.VideoView;
import android.widget.ViewAnimator;
import androidx.annotation.ColorInt;
import androidx.annotation.IdRes;
import androidx.annotation.StyleRes;
import androidx.core.os.BuildCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.easyconn.carman.wws.R;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bq f28889a = new bq();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bq f28890b = new bq();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final bq f28891c = new bq();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final bq f28892d = new bq();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final bq f28893e = new bq();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ax f28894f;

    public m(ax axVar) {
        this.f28894f = axVar;
    }

    public static int a(Object obj, View view) {
        if (obj instanceof dd) {
            return a(((dd) obj).a(ck.k(view)), view);
        }
        if (obj instanceof by) {
            return a(((by) obj).a(ck.k(view), view.getContext()), view);
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof com.google.android.libraries.navigation.internal.mu.ap) {
            return ((com.google.android.libraries.navigation.internal.mu.ap) obj).d(view.getContext());
        }
        if (obj == null) {
            return 0;
        }
        throw new com.google.android.libraries.navigation.internal.ya.cb("Can't handle padding object: ".concat(obj.toString()));
    }

    @ColorInt
    public static void aY(Object obj, View view) {
        if (obj instanceof com.google.android.libraries.navigation.internal.mu.x) {
            ((com.google.android.libraries.navigation.internal.mu.x) obj).b(view.getContext());
        } else if (obj instanceof Number) {
            ((Number) obj).intValue();
        } else if (obj != null) {
            throw new IllegalArgumentException("Unable to resolve color: ".concat(obj.toString()));
        }
    }

    public static ColorStateList b(Object obj, View view) {
        if (obj instanceof com.google.android.libraries.navigation.internal.mu.x) {
            return ((com.google.android.libraries.navigation.internal.mu.x) obj).c(view.getContext());
        }
        if (obj instanceof Number) {
            return ColorStateList.valueOf(((Number) obj).intValue());
        }
        if (obj == null) {
            return ColorStateList.valueOf(0);
        }
        throw new IllegalArgumentException("Unable to resolve color state list: ".concat(obj.toString()));
    }

    private final int bF(Object obj, View view) {
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof cc)) {
            throw new IllegalArgumentException("The value argument passed to getNextFocusId() was not ofexpected type Integer or Token.");
        }
        this.f28894f.d();
        return be.a((View) view.getParent(), (cc) obj).getId();
    }

    private final ListAdapter bG(Object obj) {
        if (obj instanceof com.google.android.libraries.navigation.internal.ml.c) {
            return (com.google.android.libraries.navigation.internal.ml.c) obj;
        }
        if (obj instanceof ListAdapter) {
            return (ListAdapter) obj;
        }
        if (!(obj instanceof bs)) {
            return null;
        }
        com.google.android.libraries.navigation.internal.ml.i iVar = new com.google.android.libraries.navigation.internal.ml.i(this.f28894f.l());
        Iterator it = ((bs) obj).f28800b.iterator();
        while (it.hasNext()) {
            iVar.f28926a.f((bu) it.next());
            iVar.notifyDataSetChanged();
        }
        return iVar;
    }

    private static final boolean bH(ListAdapter listAdapter, ListAdapter listAdapter2) {
        if (!(listAdapter instanceof com.google.android.libraries.navigation.internal.ml.i) || !(listAdapter2 instanceof com.google.android.libraries.navigation.internal.ml.i)) {
            return false;
        }
        int viewTypeCount = listAdapter.getViewTypeCount();
        int count = listAdapter2.getCount();
        for (int i7 = 0; i7 < count; i7++) {
            if (listAdapter2.getItemViewType(i7) >= viewTypeCount) {
                return false;
            }
        }
        return true;
    }

    private static final void bI(Drawable drawable, TextView textView, int i7) {
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        compoundDrawables[i7] = drawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), compoundDrawables[i7].getIntrinsicHeight());
        }
        textView.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
    }

    private static final void bJ(Drawable drawable, TextView textView, int i7) {
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        compoundDrawablesRelative[i7] = drawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), compoundDrawablesRelative[i7].getIntrinsicHeight());
        }
        textView.setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
    }

    public static void c(View view) {
        View.OnAttachStateChangeListener onAttachStateChangeListener = (View.OnAttachStateChangeListener) view.getTag(R.drawable.abc_item_background_holo_light);
        if (onAttachStateChangeListener != null) {
            if (onAttachStateChangeListener instanceof j) {
                ((j) onAttachStateChangeListener).a();
            }
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            view.setTag(R.drawable.abc_item_background_holo_light, null);
        }
    }

    public static void d(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                return;
            }
            View childAt = viewGroup.getChildAt(childCount);
            viewGroup.removeViewAt(childCount);
            cq cqVarA = cp.a(childAt);
            if (cqVarA != null) {
                cqVarA.d();
            }
        }
    }

    public final void A(Drawable drawable, View view) {
        int paddingLeft = view.getPaddingLeft();
        int paddingTop = view.getPaddingTop();
        int paddingRight = view.getPaddingRight();
        int paddingBottom = view.getPaddingBottom();
        view.setBackground(drawable);
        view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public final void B(ColorFilter colorFilter, ImageView imageView) {
        if (colorFilter == null) {
            imageView.clearColorFilter();
        } else {
            imageView.setColorFilter(colorFilter);
        }
    }

    public final void C(cc ccVar, ViewAnimator viewAnimator, ck ckVar) {
        ckVar.f28821g.l();
        int childCount = viewAnimator.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            ck ckVarJ = ck.j(viewAnimator.getChildAt(i7));
            if (ckVarJ != null && ckVarJ.f28819e == ccVar) {
                viewAnimator.setDisplayedChild(i7);
                return;
            }
        }
        throw new com.google.android.libraries.navigation.internal.ya.cb("Unable to find view to switch to");
    }

    public final void D(List list, NumberPicker numberPicker) {
        numberPicker.setDisplayedValues((String[]) list.toArray(new String[list.size()]));
    }

    public final void E(Drawable drawable, TextView textView) {
        bJ(drawable, textView, 3);
    }

    public final void F(Drawable drawable, TextView textView) {
        bJ(drawable, textView, 2);
    }

    public final void G(Drawable drawable, TextView textView) {
        bI(drawable, textView, 0);
    }

    public final void H(Drawable drawable, TextView textView) {
        bI(drawable, textView, 2);
    }

    public final void I(Drawable drawable, TextView textView) {
        bJ(drawable, textView, 0);
    }

    public final void J(Drawable drawable, TextView textView) {
        bJ(drawable, textView, 1);
    }

    public final void K(boolean z6, View view) {
        ViewParent parent = view.getParent();
        if (!(parent instanceof ViewGroup)) {
            view.setDuplicateParentStateEnabled(z6);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        int iIndexOfChild = viewGroup.indexOfChild(view);
        viewGroup.removeViewAt(iIndexOfChild);
        view.setDuplicateParentStateEnabled(z6);
        viewGroup.addView(view, iIndexOfChild);
    }

    public final void L(com.google.android.libraries.navigation.internal.mu.ap apVar, View view) {
        try {
            view.setElevation(apVar.a(view.getContext()));
        } catch (NoSuchMethodError unused) {
        }
    }

    public final void M(Number number, View view) {
        try {
            view.setElevation(number.floatValue());
        } catch (NoSuchMethodError unused) {
        }
    }

    public final void N(Boolean bool, View view) {
        view.setFitsSystemWindows(bool == null ? false : bool.booleanValue());
    }

    public final void O(String str, TextView textView) {
        textView.setFontFeatureSettings(str);
    }

    public final void P(Drawable drawable, FrameLayout frameLayout) {
        frameLayout.setForeground(drawable);
    }

    public final void Q(FragmentPagerAdapter fragmentPagerAdapter, ViewPager viewPager) {
        if (Objects.equals(fragmentPagerAdapter, viewPager.getAdapter())) {
            return;
        }
        viewPager.setAdapter(fragmentPagerAdapter);
    }

    public final void R(Runnable runnable, View view) {
        if (BuildCompat.isAtLeastU()) {
            try {
                view.setHandwritingDelegatorCallback(runnable);
            } catch (LinkageError unused) {
            }
        }
    }

    public final void S(Integer num, View view) {
        ViewParent parent = view.getParent();
        int iIntValue = num == null ? -1 : num.intValue();
        if (iIntValue == view.getId()) {
            return;
        }
        if (!(parent instanceof com.google.android.libraries.navigation.internal.mp.x)) {
            view.setId(iIntValue);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        int iIndexOfChild = viewGroup.indexOfChild(view);
        viewGroup.removeViewAt(iIndexOfChild);
        view.setId(iIntValue);
        viewGroup.addView(view, iIndexOfChild);
    }

    public final void T(Matrix matrix, ImageView imageView) {
        imageView.setImageMatrix(matrix);
    }

    public final void U(ColorStateList colorStateList, ImageView imageView) {
        ImageViewCompat.setImageTintList(imageView, colorStateList);
    }

    public final void V(ColorFilter colorFilter, ProgressBar progressBar) {
        progressBar.getIndeterminateDrawable().setColorFilter(colorFilter);
    }

    public final void W(ab abVar, DatePicker datePicker) {
        datePicker.init(abVar.d().intValue(), abVar.c().intValue(), abVar.b().intValue(), abVar.a());
    }

    public final void X(boolean z6, View view) {
        if (BuildCompat.isAtLeastU()) {
            try {
                view.setIsHandwritingDelegate(z6);
            } catch (LinkageError unused) {
            }
        }
    }

    public final void Y(int i7, View view) {
        view.setLayerType(i7, null);
    }

    public final void Z(float f7, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new GridLayout.LayoutParams();
        }
        if (layoutParams instanceof GridLayout.LayoutParams) {
            ((GridLayout.LayoutParams) layoutParams).columnSpec = GridLayout.spec(Integer.MIN_VALUE, f7);
            view.setLayoutParams(layoutParams);
        }
    }

    public final void aA(TextView.OnEditorActionListener onEditorActionListener, TextView textView) {
        textView.setOnEditorActionListener(onEditorActionListener);
    }

    public final void aB(View.OnFocusChangeListener onFocusChangeListener, View view) {
        view.setOnFocusChangeListener(onFocusChangeListener);
    }

    public final void aC(View.OnGenericMotionListener onGenericMotionListener, View view) {
        view.setOnGenericMotionListener(onGenericMotionListener);
    }

    public final void aD(View.OnLayoutChangeListener onLayoutChangeListener, View view) {
        View.OnLayoutChangeListener onLayoutChangeListener2 = (View.OnLayoutChangeListener) view.getTag(R.drawable.abc_list_divider_material);
        if (onLayoutChangeListener2 != null) {
            view.removeOnLayoutChangeListener(onLayoutChangeListener2);
        }
        view.setTag(R.drawable.abc_list_divider_material, onLayoutChangeListener);
        if (onLayoutChangeListener != null) {
            view.addOnLayoutChangeListener(onLayoutChangeListener);
        }
    }

    public final void aE(View view) {
        cn.a(view).c(f28889a, null);
    }

    public final void aF(c cVar, View view, ck ckVar) {
        bq bqVar = f28891c;
        k kVar = (k) ckVar.l(bqVar);
        if (kVar != null) {
            kVar.a();
        }
        if (cVar != null) {
            ckVar.o(bqVar, new k(cVar, ckVar));
            view.invalidate();
        }
    }

    public final void aG(d dVar, View view, ck ckVar) {
        bq bqVar = f28892d;
        l lVar = (l) ckVar.l(bqVar);
        if (lVar != null) {
            lVar.f28886b.removeOnAttachStateChangeListener(lVar);
            lVar.onViewDetachedFromWindow(null);
            lVar.f28885a.o(bqVar, null);
        }
        if (dVar != null) {
            ckVar.o(bqVar, new l(dVar, ckVar));
            view.invalidate();
        }
    }

    public final void aH(SwipeRefreshLayout.OnRefreshListener onRefreshListener, SwipeRefreshLayout swipeRefreshLayout) {
        swipeRefreshLayout.setOnRefreshListener(onRefreshListener);
    }

    public final void aI(TextWatcher textWatcher, TextView textView, ck ckVar) {
        i iVar = (i) textView.getTag(R.drawable.app_list_tab_color);
        if (iVar == null) {
            iVar = new i(ckVar);
            textView.addTextChangedListener(iVar);
            textView.setTag(R.drawable.app_list_tab_color, iVar);
            textView.addOnAttachStateChangeListener(iVar);
        }
        iVar.f28878b = textView.isAttachedToWindow();
        iVar.f28877a = textWatcher;
    }

    public final void aJ(TimePicker.OnTimeChangedListener onTimeChangedListener, TimePicker timePicker) {
        timePicker.setOnTimeChangedListener(onTimeChangedListener);
    }

    public final void aK(View.OnTouchListener onTouchListener, View view) {
        cz czVar = (cz) view.getTag(R.drawable.avd_hide_password);
        if (czVar == null) {
            czVar = new cz();
            view.setOnTouchListener(czVar);
            view.setTag(R.drawable.avd_hide_password, czVar);
        }
        bq bqVar = f28890b;
        if (onTouchListener == null) {
            czVar.f28842a.remove(bqVar);
        } else {
            czVar.f28842a.put(bqVar, onTouchListener);
        }
    }

    public final void aL(@ColorInt Integer num, View view) {
        if (Build.VERSION.SDK_INT >= 28) {
            view.setOutlineAmbientShadowColor(num == null ? 0 : num.intValue());
        }
    }

    public final void aM(@ColorInt Integer num, View view) {
        if (Build.VERSION.SDK_INT >= 28) {
            view.setOutlineSpotShadowColor(num == null ? 0 : num.intValue());
        }
    }

    public final void aN(Object[] objArr, View view) {
        view.setPadding(a(objArr[0], view), a(objArr[1], view), a(objArr[2], view), a(objArr[3], view));
    }

    public final void aO(Object obj, View view) {
        if (view.isPaddingRelative()) {
            ViewCompat.setPaddingRelative(view, ViewCompat.getPaddingStart(view), view.getPaddingTop(), ViewCompat.getPaddingEnd(view), a(obj, view));
        } else {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), a(obj, view));
        }
    }

    public final void aP(Object obj, View view) {
        ViewCompat.setPaddingRelative(view, ViewCompat.getPaddingStart(view), view.getPaddingTop(), a(obj, view), view.getPaddingBottom());
    }

    public final void aQ(Object obj, View view) {
        view.setPadding(a(obj, view), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
    }

    public final void aR(Object obj, View view) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), a(obj, view), view.getPaddingBottom());
    }

    public final void aS(Object obj, View view) {
        ViewCompat.setPaddingRelative(view, a(obj, view), view.getPaddingTop(), ViewCompat.getPaddingEnd(view), view.getPaddingBottom());
    }

    public final void aT(Object obj, View view) {
        if (view.isPaddingRelative()) {
            ViewCompat.setPaddingRelative(view, ViewCompat.getPaddingStart(view), a(obj, view), ViewCompat.getPaddingEnd(view), view.getPaddingBottom());
        } else {
            view.setPadding(view.getPaddingLeft(), a(obj, view), view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final void aU(Boolean bool, VideoView videoView) {
        if (bool.booleanValue()) {
            videoView.start();
        } else {
            videoView.pause();
        }
    }

    public final void aV(com.google.android.libraries.navigation.internal.mu.ap apVar, SwipeRefreshLayout swipeRefreshLayout) {
        if (apVar != null) {
            int progressViewEndOffset = swipeRefreshLayout.getProgressViewEndOffset() - swipeRefreshLayout.getProgressViewStartOffset();
            int iE = apVar.e(swipeRefreshLayout.getContext());
            swipeRefreshLayout.setProgressViewOffset(false, iE, progressViewEndOffset + iE);
        }
    }

    public final void aW(ca caVar, View view) {
        int id;
        this.f28894f.d();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams != null) {
            List listA = caVar.a();
            int size = listA.size();
            for (int i7 = 0; i7 < size; i7++) {
                bz bzVar = (bz) listA.get(i7);
                if (bzVar == null) {
                    id = 0;
                } else {
                    cc ccVarB = bzVar.b();
                    if (ccVarB != null) {
                        View viewA = be.a((View) view.getParent(), ccVarB);
                        com.google.android.libraries.navigation.internal.ya.ar.q(viewA);
                        id = viewA.getId();
                    } else {
                        id = -1;
                    }
                }
                layoutParams.addRule(i7, id);
            }
            view.setLayoutParams(layoutParams);
        }
    }

    public final void aX(Boolean bool, View view) {
        if (bool == null || !bool.booleanValue()) {
            view.setSystemUiVisibility(view.getSystemUiVisibility() & (-5));
        } else {
            view.setSystemUiVisibility(view.getSystemUiVisibility() | 4);
        }
    }

    public final void aZ(boolean z6, View view) {
        ViewCompat.setScreenReaderFocusable(view, z6);
    }

    public final void aa(int i7, View view) {
        try {
            view.setLayoutDirection(i7);
        } catch (NoSuchMethodError unused) {
        }
    }

    public final void ab(int i7, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).gravity = i7;
            view.setLayoutParams(layoutParams);
        } else if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = i7;
            view.setLayoutParams(layoutParams);
        } else if (layoutParams instanceof DrawerLayout.LayoutParams) {
            ((DrawerLayout.LayoutParams) layoutParams).gravity = i7;
            view.setLayoutParams(layoutParams);
        }
    }

    public final void ac(int i7, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.height = i7;
        view.setLayoutParams(layoutParams);
    }

    public final void ad(int i7, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.setMargins(i7, i7, i7, i7);
        view.setLayoutParams(marginLayoutParams);
    }

    public final void ae(int i7, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.bottomMargin = i7;
        view.setLayoutParams(marginLayoutParams);
    }

    public final void af(int i7, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.setMarginEnd(i7);
        view.setLayoutParams(marginLayoutParams);
    }

    public final void ag(int i7, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.leftMargin = i7;
        view.setLayoutParams(marginLayoutParams);
    }

    public final void ah(int i7, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.rightMargin = i7;
        view.setLayoutParams(marginLayoutParams);
    }

    public final void ai(int i7, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.setMarginStart(i7);
        view.setLayoutParams(marginLayoutParams);
    }

    public final void aj(int i7, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.topMargin = i7;
        view.setLayoutParams(marginLayoutParams);
    }

    public final void ak(float f7, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new GridLayout.LayoutParams();
        }
        if (layoutParams instanceof GridLayout.LayoutParams) {
            ((GridLayout.LayoutParams) layoutParams).rowSpec = GridLayout.spec(Integer.MIN_VALUE, f7);
            view.setLayoutParams(layoutParams);
        }
    }

    public final void al(float f7, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(0, 0);
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).weight = f7;
            view.setLayoutParams(layoutParams);
        }
    }

    public final void am(int i7, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.width = i7;
        view.setLayoutParams(layoutParams);
    }

    public final void an(float f7, TextView textView) {
        textView.setLetterSpacing(f7);
    }

    public final void ao(float f7, TextView textView) {
        textView.setTag(R.drawable.abc_seekbar_thumb_material, Float.valueOf(f7));
        textView.setLineSpacing(f7, textView.getLineSpacingMultiplier());
    }

    public final void ap(Number number, TextView textView) {
        textView.setTag(R.drawable.abc_seekbar_tick_mark_material, number);
        textView.setLineSpacing(textView.getLineSpacingExtra(), number.floatValue());
    }

    public final void aq(int i7, TextView textView) {
        textView.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i7)});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ar(int i7, View view) {
        view.setMinimumHeight(i7);
        if (view instanceof TextView) {
            ((TextView) view).setMinHeight(i7);
        }
        if (view instanceof com.google.android.libraries.navigation.internal.mp.p) {
            ((com.google.android.libraries.navigation.internal.mp.p) view).a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void as(int i7, View view) {
        if (view instanceof TextView) {
            ((TextView) view).setMinWidth(i7);
        }
        if (view instanceof com.google.android.libraries.navigation.internal.mp.p) {
            ((com.google.android.libraries.navigation.internal.mp.p) view).b();
        }
        view.setMinimumWidth(i7);
    }

    public final void at(Object obj, View view) {
        view.setNextFocusDownId(bF(obj, view));
    }

    public final void au(Object obj, View view) {
        view.setNextFocusForwardId(bF(obj, view));
    }

    public final void av(Object obj, View view) {
        view.setNextFocusLeftId(bF(obj, view));
    }

    public final void aw(Object obj, View view) {
        view.setNextFocusRightId(bF(obj, view));
    }

    public final void ax(Object obj, View view) {
        view.setNextFocusUpId(bF(obj, view));
    }

    public final void ay(View.OnAttachStateChangeListener onAttachStateChangeListener, View view) {
        if (onAttachStateChangeListener == null) {
            c(view);
            return;
        }
        View.OnAttachStateChangeListener onAttachStateChangeListener2 = (View.OnAttachStateChangeListener) view.getTag(R.drawable.abc_item_background_holo_light);
        if (onAttachStateChangeListener2 != null) {
            if ((onAttachStateChangeListener2 instanceof j) && onAttachStateChangeListener2 != onAttachStateChangeListener) {
                ((j) onAttachStateChangeListener2).a();
            }
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener2);
        }
        view.setTag(R.drawable.abc_item_background_holo_light, onAttachStateChangeListener);
        view.addOnAttachStateChangeListener(onAttachStateChangeListener);
        if (view.getWindowToken() == null || onAttachStateChangeListener2 == onAttachStateChangeListener) {
            return;
        }
        onAttachStateChangeListener.onViewAttachedToWindow(view);
    }

    public final void az(CalendarView.OnDateChangeListener onDateChangeListener, CalendarView calendarView) {
        calendarView.setOnDateChangeListener(onDateChangeListener);
    }

    public final void bA(PagerAdapter pagerAdapter, ViewPager viewPager) {
        if (Objects.equals(pagerAdapter, viewPager.getAdapter())) {
            return;
        }
        viewPager.setAdapter(pagerAdapter);
    }

    public final void bB(bt btVar, ViewPager viewPager) {
        viewPager.setAdapter(new com.google.android.libraries.navigation.internal.ml.k(this.f28894f.l(), btVar));
    }

    public final void bC(List list, ViewPager viewPager) {
        com.google.android.libraries.navigation.internal.ml.b bVar = (com.google.android.libraries.navigation.internal.ml.b) viewPager.getAdapter();
        if (bVar != null) {
            bVar.b(list);
        }
    }

    public final void bD(ViewPager.PageTransformer pageTransformer, ViewPager viewPager) {
        viewPager.setPageTransformer(false, pageTransformer);
    }

    public final void bE(String str, WebView webView) {
        webView.loadData(str, fi.iki.elonen.a.MIME_HTML, null);
    }

    public final void ba(boolean z6, View view) {
        view.setHorizontalScrollBarEnabled(z6);
        view.setVerticalScrollBarEnabled(z6);
    }

    public final void bb(Integer num, VideoView videoView) {
        if (num != null) {
            videoView.seekTo(num.intValue());
        }
    }

    public final void bc(@ColorInt int i7, TextView textView) {
        textView.setShadowLayer(textView.getShadowRadius(), textView.getShadowDx(), textView.getShadowDy(), i7);
    }

    public final void bd(float f7, TextView textView) {
        textView.setShadowLayer(textView.getShadowRadius(), f7, textView.getShadowDy(), textView.getShadowColor());
    }

    public final void be(float f7, TextView textView) {
        textView.setShadowLayer(textView.getShadowRadius(), textView.getShadowDy(), f7, textView.getShadowColor());
    }

    public final void bf(float f7, TextView textView) {
        textView.setShadowLayer(f7, textView.getShadowDy(), textView.getShadowDx(), textView.getShadowColor());
    }

    public final void bg(Integer[] numArr, TableLayout tableLayout) {
        for (Integer num : numArr) {
            tableLayout.setColumnShrinkable(num.intValue(), true);
        }
    }

    public final void bh(Integer[] numArr, TableLayout tableLayout) {
        for (Integer num : numArr) {
            tableLayout.setColumnStretchable(num.intValue(), true);
        }
    }

    public final void bi(CharSequence charSequence, TextView textView) {
        CharSequence text = textView.getText();
        if (charSequence == null && text == null) {
            return;
        }
        if ((charSequence instanceof String) && (text instanceof String) && charSequence.equals(text)) {
            return;
        }
        if ((textView instanceof EditText) && TextUtils.equals(text, charSequence)) {
            return;
        }
        textView.setText(charSequence);
    }

    public final void bj(ac acVar, TextView textView) {
        boolean z6;
        if (acVar == null) {
            return;
        }
        boolean z7 = textView instanceof EditText;
        if (z7 && TextUtils.equals(textView.getText(), acVar.a())) {
            z6 = false;
        } else {
            textView.setText(acVar.a());
            z6 = true;
        }
        if (z7) {
            if (!(!z6 && acVar.c().intValue() == textView.getSelectionStart() && acVar.b().intValue() == textView.getSelectionEnd()) && acVar.c().intValue() >= 0 && acVar.b().intValue() >= 0) {
                try {
                    ((EditText) textView).setSelection(acVar.c().intValue(), acVar.b().intValue());
                } catch (IndexOutOfBoundsException e7) {
                    acVar.c();
                    acVar.b();
                    acVar.a();
                    e7.getMessage();
                }
            }
        }
    }

    public final void bk(CharSequence charSequence, TextView textView) {
        bi(charSequence, textView);
        int i7 = 8;
        if (charSequence != null && charSequence.length() != 0) {
            i7 = 0;
        }
        textView.setVisibility(i7);
    }

    public final void bl(@StyleRes int i7, TextView textView) {
        textView.setTextAppearance(textView.getContext(), i7);
    }

    public final void bm(b bVar, TextView textView) {
        TypedValue typedValue = new TypedValue();
        textView.getContext().getTheme().resolveAttribute(bVar.f28758a, typedValue, true);
        textView.setTextAppearance(textView.getContext(), typedValue.data);
    }

    public final void bn(int i7, View view) {
        view.setTextDirection(i7);
    }

    public final void bo(CharSequence charSequence, TextView textView) {
        if ((textView instanceof EditText) && TextUtils.equals(textView.getText(), charSequence)) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        textView.setTextKeepState(charSequence);
    }

    public final void bp(CharSequence charSequence, ToggleButton toggleButton) {
        toggleButton.setTextOff(charSequence);
        toggleButton.setChecked(toggleButton.isChecked());
    }

    public final void bq(CharSequence charSequence, ToggleButton toggleButton) {
        toggleButton.setTextOn(charSequence);
        toggleButton.setChecked(toggleButton.isChecked());
    }

    public final void br(float f7, TextView textView) {
        textView.setTextSize(0, f7);
    }

    public final void bs(int i7, TextView textView) {
        textView.setTypeface(Typeface.create(textView.getTypeface(), i7), i7);
    }

    public final void bt(com.google.android.libraries.navigation.internal.mu.bh bhVar, TextView textView) {
        textView.setTypeface(bhVar.a(textView.getContext()));
    }

    public final void bu(Drawable drawable, AbsSeekBar absSeekBar) {
        absSeekBar.setThumb(drawable);
    }

    public final void bv(@ColorInt Integer num, ImageView imageView) {
        if (num != null) {
            imageView.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_ATOP);
        } else {
            imageView.clearColorFilter();
        }
    }

    public final void bw(@ColorInt Integer num, ImageView imageView) {
        if (num != null) {
            imageView.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
        } else {
            imageView.clearColorFilter();
        }
    }

    public final void bx(String str, View view) {
        ViewCompat.setTransitionName(view, str);
    }

    public final void by(com.google.android.libraries.navigation.internal.mu.ap apVar, View view) {
        view.setTranslationX(apVar.a(view.getContext()));
    }

    public final void bz(Number number, View view) {
        view.setTranslationX(number.floatValue());
    }

    public final boolean e(boolean z6, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof RelativeLayout.LayoutParams)) {
            return false;
        }
        ((RelativeLayout.LayoutParams) layoutParams).alignWithParent = z6;
        return true;
    }

    public final boolean f(Object obj, View view) {
        ListAdapter listAdapterBG;
        if (view instanceof AbsListView) {
            ListAdapter listAdapterBG2 = bG(obj);
            if (listAdapterBG2 == null) {
                return false;
            }
            AbsListView absListView = (AbsListView) view;
            ListAdapter listAdapter = (ListAdapter) absListView.getAdapter();
            if (bH(listAdapter, listAdapterBG2)) {
                ((com.google.android.libraries.navigation.internal.ml.i) listAdapter).a((com.google.android.libraries.navigation.internal.ml.i) listAdapterBG2);
            } else {
                absListView.setAdapter(listAdapterBG2);
            }
            if (listAdapterBG2 instanceof AbsListView.RecyclerListener) {
                absListView.setRecyclerListener((AbsListView.RecyclerListener) listAdapterBG2);
            }
            return true;
        }
        if (view instanceof AutoCompleteTextView) {
            ListAdapter listAdapterBG3 = bG(obj);
            if (listAdapterBG3 == null) {
                return false;
            }
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) view;
            ListAdapter adapter = autoCompleteTextView.getAdapter();
            if (bH(adapter, listAdapterBG3)) {
                ((com.google.android.libraries.navigation.internal.ml.i) adapter).a((com.google.android.libraries.navigation.internal.ml.i) listAdapterBG3);
            } else {
                autoCompleteTextView.setAdapter((com.google.android.libraries.navigation.internal.ml.c) listAdapterBG3);
            }
            return true;
        }
        if (!(view instanceof ViewPager)) {
            if (!(view instanceof ViewGroup) || (listAdapterBG = bG(obj)) == null) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            d(viewGroup);
            for (int i7 = 0; i7 < listAdapterBG.getCount(); i7++) {
                viewGroup.addView(listAdapterBG.getView(i7, null, viewGroup));
            }
            return true;
        }
        if (obj instanceof bs) {
            com.google.android.libraries.navigation.internal.ml.j jVar = new com.google.android.libraries.navigation.internal.ml.j(this.f28894f.l());
            Iterator it = ((bs) obj).f28800b.iterator();
            while (it.hasNext()) {
                jVar.f28928a.f((bu) it.next());
                jVar.notifyDataSetChanged();
            }
            ((ViewPager) view).setAdapter(jVar);
            return true;
        }
        return false;
    }

    public final boolean g(Object obj, View view) {
        Boolean bool;
        cn cnVarA = cn.a(view);
        bq bqVar = f28889a;
        if (obj == null) {
            cnVarA.b(bqVar, null);
            bool = Boolean.TRUE;
        } else if (obj instanceof View.OnClickListener) {
            cnVarA.b(bqVar, new cl(view, obj));
            bool = Boolean.TRUE;
        } else if (obj instanceof cs.b) {
            cnVarA.b(bqVar, new cm(view, obj));
            bool = Boolean.TRUE;
        } else {
            bool = Boolean.FALSE;
        }
        return bool.booleanValue();
    }

    public final boolean h(Object obj, View view) {
        try {
            if (obj == null) {
                view.setStateListAnimator(null);
                return true;
            }
            if (!(obj instanceof StateListAnimator)) {
                return false;
            }
            view.setStateListAnimator((StateListAnimator) obj);
            return true;
        } catch (NoSuchMethodError unused) {
            return true;
        }
    }

    public final boolean i(int i7, View view) {
        try {
            view.setTextAlignment(i7);
            return true;
        } catch (NoSuchMethodError unused) {
            if (!(view instanceof TextView)) {
                return false;
            }
            int i8 = 8388611;
            if (i7 != 2) {
                if (i7 == 3) {
                    i8 = 8388613;
                } else if (i7 == 4) {
                    i8 = 1;
                } else if (i7 != 5) {
                    if (i7 != 6) {
                        return false;
                    }
                    i8 = 8388613;
                }
            }
            ((TextView) view).setGravity(i8);
            return true;
        }
    }

    public final boolean j(Object obj, Switch r6) {
        if (obj == null) {
            r6.setThumbResource(0);
            return true;
        }
        if (!(obj instanceof Integer)) {
            return false;
        }
        r6.setThumbResource(((Integer) obj).intValue());
        return true;
    }

    public final boolean k(Object obj, View view) {
        if (obj instanceof com.google.android.libraries.navigation.internal.mu.ap) {
            view.setTranslationY(((com.google.android.libraries.navigation.internal.mu.ap) obj).a(view.getContext()));
            return true;
        }
        if (!(obj instanceof Number)) {
            return false;
        }
        view.setTranslationY(((Number) obj).floatValue());
        return true;
    }

    public final boolean l(Object obj, View view) {
        try {
            if (obj instanceof com.google.android.libraries.navigation.internal.mu.ap) {
                view.setTranslationZ(((com.google.android.libraries.navigation.internal.mu.ap) obj).a(view.getContext()));
                return true;
            }
            if (!(obj instanceof Number)) {
                return false;
            }
            view.setTranslationZ(((Number) obj).floatValue());
            return true;
        } catch (NoSuchMethodError unused) {
            return true;
        }
    }

    public final void m(View.AccessibilityDelegate accessibilityDelegate, View view) {
        try {
            view.setAccessibilityDelegate(accessibilityDelegate);
        } catch (NoSuchMethodError unused) {
        }
    }

    public final void n(AccessibilityDelegateCompat accessibilityDelegateCompat, View view) {
        ViewCompat.setAccessibilityDelegate(view, accessibilityDelegateCompat);
    }

    public final void o(boolean z6, View view) {
        ViewCompat.setAccessibilityHeading(view, z6);
    }

    public final void p(int i7, View view) {
        ViewCompat.setAccessibilityLiveRegion(view, i7);
    }

    public final void q(CharSequence charSequence, View view) {
        ViewCompat.setAccessibilityPaneTitle(view, charSequence);
    }

    public final void r(cc ccVar, View view) {
        this.f28894f.d();
        view.setAccessibilityTraversalAfter(be.a(view.getRootView(), ccVar).getId());
    }

    public final void s(@IdRes Integer num, View view) {
        view.setAccessibilityTraversalAfter(num.intValue());
    }

    public final void t(cc ccVar, View view) {
        this.f28894f.d();
        view.setAccessibilityTraversalBefore(be.a(view.getRootView(), ccVar).getId());
    }

    public final void u(@IdRes Integer num, View view) {
        view.setAccessibilityTraversalBefore(num.intValue());
    }

    public final void v(Number number, View view) {
        view.setAlpha(number == null ? 1.0f : number.floatValue());
    }

    public final void w(final ag agVar, View view) {
        if (agVar == null) {
            view.animate().cancel();
        } else {
            aF(new c() { // from class: com.google.android.libraries.navigation.internal.mk.g
                @Override // com.google.android.libraries.navigation.internal.mk.c
                public final void a(View view2, boolean z6) {
                    ck ckVarJ = ck.j(view2);
                    cs csVar = ckVarJ != null ? ckVarJ.f28824j : null;
                    ag agVar2 = agVar;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                    if (agVar2.f28724g != null) {
                        viewPropertyAnimatorAnimate.withEndAction(new ae(agVar2, view2, csVar));
                    }
                    Float f7 = agVar2.f28718a;
                    if (f7 != null) {
                        viewPropertyAnimatorAnimate.alpha(f7.floatValue());
                    }
                    Float f8 = agVar2.f28722e;
                    if (f8 != null) {
                        viewPropertyAnimatorAnimate.scaleX(f8.floatValue());
                    }
                    Float f9 = agVar2.f28723f;
                    if (f9 != null) {
                        viewPropertyAnimatorAnimate.scaleY(f9.floatValue());
                    }
                    TimeInterpolator timeInterpolator = agVar2.f28719b;
                    if (timeInterpolator != null) {
                        viewPropertyAnimatorAnimate.setInterpolator(timeInterpolator);
                    }
                    dd ddVar = agVar2.f28720c;
                    if (ddVar == null || csVar == null) {
                        viewPropertyAnimatorAnimate.setDuration(300L);
                    } else {
                        viewPropertyAnimatorAnimate.setDuration(((Integer) ddVar.a(csVar)).intValue());
                    }
                    dd ddVar2 = agVar2.f28721d;
                    if (ddVar2 != null && csVar != null) {
                        viewPropertyAnimatorAnimate.setStartDelay(((Long) ddVar2.a(csVar)).longValue());
                    }
                    viewPropertyAnimatorAnimate.start();
                }
            }, view, ck.j(view));
        }
        view.invalidate();
    }

    public final void x(boolean z6, ViewGroup viewGroup) {
        viewGroup.setLayoutTransition(z6 ? new LayoutTransition() : null);
    }

    public final void y(boolean z6, View view, ck ckVar) {
        bq bqVar = f28893e;
        View.OnAttachStateChangeListener onAttachStateChangeListener = (View.OnAttachStateChangeListener) ckVar.l(bqVar);
        if (onAttachStateChangeListener == null && z6) {
            h hVar = new h();
            view.addOnAttachStateChangeListener(hVar);
            ckVar.o(bqVar, hVar);
        } else {
            if (onAttachStateChangeListener == null || z6) {
                return;
            }
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            ckVar.o(bqVar, null);
        }
    }

    public final void z(@ColorInt Integer num, View view) {
        if (num == null) {
            view.setBackgroundResource(0);
        } else {
            view.setBackgroundColor(num.intValue());
        }
    }
}
