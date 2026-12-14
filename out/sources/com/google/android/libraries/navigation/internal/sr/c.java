package com.google.android.libraries.navigation.internal.sr;

/* JADX INFO: loaded from: classes4.dex */
final class c extends b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile transient String f36082m;

    public c(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, CharSequence charSequence6, CharSequence charSequence7, CharSequence charSequence8, CharSequence charSequence9, CharSequence charSequence10, CharSequence charSequence11, CharSequence charSequence12) {
        super(charSequence, charSequence2, charSequence3, charSequence4, charSequence5, charSequence6, charSequence7, charSequence8, charSequence9, charSequence10, charSequence11, charSequence12);
    }

    @Override // com.google.android.libraries.navigation.internal.sr.b, com.google.android.libraries.navigation.internal.sr.p
    public final String toString() {
        if (this.f36082m == null) {
            synchronized (this) {
                try {
                    if (this.f36082m == null) {
                        CharSequence charSequence = this.f36070a;
                        this.f36082m = "NavigationSummary{destinationName=" + ((String) charSequence) + ", normalContentText=" + this.f36071b.toString() + ", distanceText=" + this.f36072c.toString() + ", durationText=" + this.f36073d.toString() + ", durationAndDistanceText=" + this.f36074e.toString() + ", durationAndDistanceTextWithDestination=" + this.f36075f.toString() + ", etaShortText=" + this.f36076g.toString() + ", etaMediumText=" + this.f36077h.toString() + ", currentStepText=" + this.f36078i.toString() + ", distanceToNextStepText=" + String.valueOf(this.f36079j) + ", abbreviatedText=" + this.f36080k.toString() + ", roadNameText=" + this.f36081l.toString() + "}";
                        if (this.f36082m == null) {
                            throw new NullPointerException("toString() cannot return null");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f36082m;
    }
}
