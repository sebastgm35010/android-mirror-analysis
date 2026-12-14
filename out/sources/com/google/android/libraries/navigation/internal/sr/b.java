package com.google.android.libraries.navigation.internal.sr;

/* JADX INFO: loaded from: classes4.dex */
class b extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f36070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f36071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f36072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f36073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f36074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f36075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f36076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence f36077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f36078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f36079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CharSequence f36080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CharSequence f36081l;

    public b(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, CharSequence charSequence6, CharSequence charSequence7, CharSequence charSequence8, CharSequence charSequence9, CharSequence charSequence10, CharSequence charSequence11, CharSequence charSequence12) {
        this.f36070a = charSequence;
        this.f36071b = charSequence2;
        this.f36072c = charSequence3;
        this.f36073d = charSequence4;
        this.f36074e = charSequence5;
        this.f36075f = charSequence6;
        this.f36076g = charSequence7;
        this.f36077h = charSequence8;
        this.f36078i = charSequence9;
        if (charSequence10 == null) {
            throw new NullPointerException("Null distanceToNextStepText");
        }
        this.f36079j = charSequence10;
        this.f36080k = charSequence11;
        this.f36081l = charSequence12;
    }

    @Override // com.google.android.libraries.navigation.internal.sr.p
    public String toString() {
        return "NavigationSummary{destinationName=" + ((String) this.f36070a) + ", normalContentText=" + this.f36071b.toString() + ", distanceText=" + this.f36072c.toString() + ", durationText=" + this.f36073d.toString() + ", durationAndDistanceText=" + this.f36074e.toString() + ", durationAndDistanceTextWithDestination=" + this.f36075f.toString() + ", etaShortText=" + this.f36076g.toString() + ", etaMediumText=" + this.f36077h.toString() + ", currentStepText=" + this.f36078i.toString() + ", distanceToNextStepText=" + String.valueOf(this.f36079j) + ", abbreviatedText=" + this.f36080k.toString() + ", roadNameText=" + this.f36081l.toString() + "}";
    }
}
