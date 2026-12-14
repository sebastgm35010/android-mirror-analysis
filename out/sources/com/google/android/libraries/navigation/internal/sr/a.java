package com.google.android.libraries.navigation.internal.sr;

/* JADX INFO: loaded from: classes4.dex */
final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f36058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CharSequence f36059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CharSequence f36060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f36061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f36062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f36063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f36064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CharSequence f36065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f36066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f36067j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f36068k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CharSequence f36069l;

    @Override // com.google.android.libraries.navigation.internal.sr.o
    public final p a() {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        CharSequence charSequence5;
        CharSequence charSequence6;
        CharSequence charSequence7;
        CharSequence charSequence8;
        CharSequence charSequence9;
        CharSequence charSequence10;
        CharSequence charSequence11;
        CharSequence charSequence12 = this.f36059b;
        if (charSequence12 != null && (charSequence = this.f36060c) != null && (charSequence2 = this.f36061d) != null && (charSequence3 = this.f36062e) != null && (charSequence4 = this.f36063f) != null && (charSequence5 = this.f36064g) != null && (charSequence6 = this.f36065h) != null && (charSequence7 = this.f36066i) != null && (charSequence8 = this.f36058a) != null && (charSequence9 = this.f36067j) != null && (charSequence10 = this.f36068k) != null && (charSequence11 = this.f36069l) != null) {
            return new c(charSequence12, charSequence, charSequence2, charSequence3, charSequence4, charSequence5, charSequence6, charSequence7, charSequence8, charSequence9, charSequence10, charSequence11);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f36059b == null) {
            sb.append(" destinationName");
        }
        if (this.f36060c == null) {
            sb.append(" normalContentText");
        }
        if (this.f36061d == null) {
            sb.append(" distanceText");
        }
        if (this.f36062e == null) {
            sb.append(" durationText");
        }
        if (this.f36063f == null) {
            sb.append(" durationAndDistanceText");
        }
        if (this.f36064g == null) {
            sb.append(" durationAndDistanceTextWithDestination");
        }
        if (this.f36065h == null) {
            sb.append(" etaShortText");
        }
        if (this.f36066i == null) {
            sb.append(" etaMediumText");
        }
        if (this.f36058a == null) {
            sb.append(" currentStepText");
        }
        if (this.f36067j == null) {
            sb.append(" distanceToNextStepText");
        }
        if (this.f36068k == null) {
            sb.append(" abbreviatedText");
        }
        if (this.f36069l == null) {
            sb.append(" roadNameText");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.sr.o
    public final void b(CharSequence charSequence) {
        if (charSequence == null) {
            throw new NullPointerException("Null abbreviatedText");
        }
        this.f36068k = charSequence;
    }

    @Override // com.google.android.libraries.navigation.internal.sr.o
    public final void c(CharSequence charSequence) {
        if (charSequence == null) {
            throw new NullPointerException("Null destinationName");
        }
        this.f36059b = charSequence;
    }

    @Override // com.google.android.libraries.navigation.internal.sr.o
    public final void d(CharSequence charSequence) {
        if (charSequence == null) {
            throw new NullPointerException("Null distanceText");
        }
        this.f36061d = charSequence;
    }

    @Override // com.google.android.libraries.navigation.internal.sr.o
    public final void e(CharSequence charSequence) {
        if (charSequence == null) {
            throw new NullPointerException("Null distanceToNextStepText");
        }
        this.f36067j = charSequence;
    }

    @Override // com.google.android.libraries.navigation.internal.sr.o
    public final void f(CharSequence charSequence) {
        if (charSequence == null) {
            throw new NullPointerException("Null durationAndDistanceText");
        }
        this.f36063f = charSequence;
    }

    @Override // com.google.android.libraries.navigation.internal.sr.o
    public final void g(CharSequence charSequence) {
        if (charSequence == null) {
            throw new NullPointerException("Null durationAndDistanceTextWithDestination");
        }
        this.f36064g = charSequence;
    }

    @Override // com.google.android.libraries.navigation.internal.sr.o
    public final void h(CharSequence charSequence) {
        if (charSequence == null) {
            throw new NullPointerException("Null durationText");
        }
        this.f36062e = charSequence;
    }

    @Override // com.google.android.libraries.navigation.internal.sr.o
    public final void i(CharSequence charSequence) {
        if (charSequence == null) {
            throw new NullPointerException("Null etaMediumText");
        }
        this.f36066i = charSequence;
    }

    @Override // com.google.android.libraries.navigation.internal.sr.o
    public final void j(CharSequence charSequence) {
        if (charSequence == null) {
            throw new NullPointerException("Null etaShortText");
        }
        this.f36065h = charSequence;
    }

    @Override // com.google.android.libraries.navigation.internal.sr.o
    public final void k(CharSequence charSequence) {
        if (charSequence == null) {
            throw new NullPointerException("Null normalContentText");
        }
        this.f36060c = charSequence;
    }

    @Override // com.google.android.libraries.navigation.internal.sr.o
    public final void l(CharSequence charSequence) {
        if (charSequence == null) {
            throw new NullPointerException("Null roadNameText");
        }
        this.f36069l = charSequence;
    }
}
