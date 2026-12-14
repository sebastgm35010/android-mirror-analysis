package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes4.dex */
public final class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f6211a = ViewCompat.generateViewId();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f6212b = ViewCompat.generateViewId();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6213c = ViewCompat.generateViewId();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6214d = ViewCompat.generateViewId();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f6215e = ViewCompat.generateViewId();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RelativeLayout f6216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ih f6217g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ff f6218h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public de f6219i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ep f6220j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public av f6221k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final be f6222l;

    public aa(be beVar, ep epVar) {
        int i7;
        RelativeLayout relativeLayout = new RelativeLayout(beVar.i());
        this.f6216f = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f6222l = beVar;
        this.f6220j = epVar;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (com.google.android.libraries.navigation.internal.aad.e.f6098h) {
            b(layoutParams);
            layoutParams.addRule(15);
        } else {
            a(layoutParams);
            layoutParams.addRule(10);
        }
        int i8 = com.google.android.gms.maps.ak.f3335d;
        d(layoutParams, 0, beVar.e(i8), beVar.e(i8), 0);
        ImageView imageView = new ImageView(beVar.i());
        imageView.setImageDrawable(beVar.l(com.google.android.libraries.navigation.internal.aad.e.f6098h ? com.google.android.gms.maps.al.f3346e : com.google.android.gms.maps.al.f3345d));
        imageView.setVisibility(8);
        imageView.setContentDescription(beVar.n(com.google.android.gms.maps.am.f3370f));
        imageView.setTag("GoogleMapMyLocationButton");
        imageView.getViewTreeObserver().addOnGlobalLayoutListener(new fe(imageView));
        ff ffVar = new ff(imageView);
        this.f6218h = ffVar;
        ImageView imageView2 = ffVar.f6684a;
        int i9 = f6212b;
        c(imageView2, i9, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
        a(layoutParams2);
        int i10 = f6211a;
        layoutParams2.addRule(2, i10);
        layoutParams2.addRule(3, i9);
        d(layoutParams2, 0, beVar.e(i8), beVar.e(i8), beVar.e(i8));
        dm dmVar = new dm(beVar);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(beVar.e(com.google.android.gms.maps.ak.f3336e), -2);
        layoutParams3.addRule(15);
        dmVar.setLayoutParams(layoutParams3);
        dmVar.setBackgroundDrawable(beVar.l(com.google.android.gms.maps.al.f3356o));
        dmVar.setCacheColorHint(0);
        dmVar.setChoiceMode(1);
        dmVar.setDivider(new ColorDrawable(0));
        dmVar.setVerticalScrollBarEnabled(false);
        dmVar.setScrollingCacheEnabled(true);
        dmVar.setSmoothScrollbarEnabled(true);
        dmVar.setVisibility(8);
        RelativeLayout relativeLayout2 = new RelativeLayout(beVar.f6308a);
        relativeLayout2.addView(dmVar);
        relativeLayout2.setVisibility(8);
        de deVar = new de(dmVar, relativeLayout2);
        deVar.f6499a.setOnItemClickListener(new dd(deVar));
        this.f6219i = deVar;
        c(deVar.f6500b, f6213c, layoutParams2);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        if (com.google.android.libraries.navigation.internal.aad.e.f6098h) {
            layoutParams4.addRule(14);
            layoutParams4.addRule(10);
        } else {
            a(layoutParams4);
            layoutParams4.addRule(12);
        }
        int iE = beVar.e(i8);
        int i11 = com.google.android.gms.maps.ak.f3337f;
        d(layoutParams4, 0, 0, iE, beVar.e(i11));
        Context contextI = beVar.i();
        int i12 = com.google.android.gms.maps.al.f3351j;
        int i13 = com.google.android.gms.maps.al.f3349h;
        if (com.google.android.libraries.navigation.internal.aad.e.f6098h) {
            i12 = com.google.android.gms.maps.al.f3352k;
            i13 = com.google.android.gms.maps.al.f3350i;
            i7 = 1;
        } else {
            i7 = 0;
        }
        LinearLayout linearLayout = new LinearLayout(contextI);
        linearLayout.setOrientation(i7 ^ 1);
        ImageView imageView3 = new ImageView(contextI);
        imageView3.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        imageView3.setImageDrawable(beVar.l(i12));
        imageView3.setContentDescription(beVar.n(com.google.android.gms.maps.am.f3374j));
        imageView3.setTag("GoogleMapZoomInButton");
        ImageView imageView4 = new ImageView(contextI);
        imageView4.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        imageView4.setImageDrawable(beVar.l(i13));
        imageView4.setContentDescription(beVar.n(com.google.android.gms.maps.am.f3375k));
        imageView4.setTag("GoogleMapZoomOutButton");
        if (i7 != 0) {
            linearLayout.addView(imageView4);
            linearLayout.addView(imageView3);
        } else {
            linearLayout.addView(imageView3);
            linearLayout.addView(imageView4);
        }
        ih ihVar = new ih(linearLayout, imageView3, imageView4);
        imageView3.setOnClickListener(ihVar);
        imageView4.setOnClickListener(ihVar);
        this.f6217g = ihVar;
        c(ihVar.f6988c, i10, layoutParams4);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(16, i10);
        layoutParams5.alignWithParent = true;
        layoutParams5.addRule(12);
        d(layoutParams5, 0, 0, beVar.e(i8), beVar.e(i11));
        c(epVar.f6602a, f6214d, layoutParams5);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        if (com.google.android.libraries.navigation.internal.aad.e.f6098h) {
            a(layoutParams6);
            layoutParams6.addRule(15);
        } else {
            b(layoutParams6);
            layoutParams6.addRule(10);
        }
        d(layoutParams6, beVar.e(i8), beVar.e(i8), 0, 0);
        av avVar = new av(beVar);
        this.f6221k = avVar;
        avVar.setTag("GoogleMapCompass");
        this.f6221k.setContentDescription(beVar.n(com.google.android.gms.maps.am.f3366b));
        c(this.f6221k, f6215e, layoutParams6);
    }

    private static void a(RelativeLayout.LayoutParams layoutParams) {
        layoutParams.addRule(21);
    }

    private static void b(RelativeLayout.LayoutParams layoutParams) {
        layoutParams.addRule(20);
    }

    private final void c(View view, int i7, RelativeLayout.LayoutParams layoutParams) {
        view.setVisibility(8);
        view.setId(i7);
        this.f6216f.addView(view, layoutParams);
    }

    private static void d(RelativeLayout.LayoutParams layoutParams, int i7, int i8, int i9, int i10) {
        layoutParams.setMargins(i7, i8, i9, i10);
        layoutParams.setMarginStart(i7);
        layoutParams.setMarginEnd(i9);
    }
}
