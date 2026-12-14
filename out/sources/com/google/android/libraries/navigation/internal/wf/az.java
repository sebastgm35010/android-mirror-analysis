package com.google.android.libraries.navigation.internal.wf;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
final class az extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f38289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f38290b;

    public az(Activity activity, String str) {
        this.f38289a = activity;
        this.f38290b = str;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.f38289a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.f38290b)));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(this.f38289a.getResources().getColor(com.google.android.libraries.navigation.internal.f.b.f24205g));
    }
}
