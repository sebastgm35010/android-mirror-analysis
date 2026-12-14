package com.google.android.libraries.navigation.internal.ug;

import android.content.Context;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cy;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a implements com.google.android.libraries.navigation.internal.uh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected List f37429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f37430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CharSequence f37431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f37432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f37433e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private cs f37434f;

    public a(Context context, CharSequence charSequence, int i7, List<? extends com.google.android.libraries.navigation.internal.uh.b> list) {
        this.f37430b = context;
        this.f37431c = charSequence;
        this.f37432d = i7;
        this.f37429a = list;
    }

    @Override // com.google.android.libraries.navigation.internal.uh.a
    public int a() {
        return this.f37432d;
    }

    @Override // com.google.android.libraries.navigation.internal.uh.a
    public cs.a b() {
        this.f37433e = !this.f37433e;
        g();
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.uh.a
    public Boolean c() {
        return Boolean.valueOf(this.f37433e);
    }

    @Override // com.google.android.libraries.navigation.internal.uh.a
    public CharSequence d() {
        return this.f37430b.getString(com.google.android.libraries.navigation.internal.ca.g.f21512a, this.f37431c);
    }

    @Override // com.google.android.libraries.navigation.internal.uh.a
    public CharSequence e() {
        return this.f37430b.getString(com.google.android.libraries.navigation.internal.ca.g.f21532u, this.f37431c);
    }

    @Override // com.google.android.libraries.navigation.internal.uh.a
    public List<? extends com.google.android.libraries.navigation.internal.uh.b> f() {
        return this.f37429a;
    }

    protected final void g() {
        cs csVar = this.f37434f;
        if (csVar != null) {
            cy.a(csVar);
        }
    }

    public void h(cs csVar) {
        this.f37434f = csVar;
    }

    @Override // com.google.android.libraries.navigation.internal.uh.a
    public void i(CharSequence charSequence, List<? extends com.google.android.libraries.navigation.internal.uh.b> list) {
        this.f37431c = charSequence;
        this.f37429a = list;
        g();
    }
}
