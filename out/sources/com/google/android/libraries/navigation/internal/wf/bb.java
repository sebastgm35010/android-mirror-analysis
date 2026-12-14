package com.google.android.libraries.navigation.internal.wf;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.google.android.libraries.navigation.TermsAndConditionsCheckOption;
import com.google.android.libraries.navigation.TermsAndConditionsUIParams;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class bb extends DialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ba f38292d = new ba();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f38293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f38294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TermsAndConditionsUIParams f38295c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.we.a f38296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TermsAndConditionsCheckOption f38297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AlertDialog f38298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f38299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final gh f38300i;

    public bb() {
        this.f38296e = null;
        this.f38300i = null;
        this.f38297f = null;
    }

    private final CharSequence b(Activity activity, boolean z6) {
        Context applicationContext;
        ApplicationInfo applicationInfo;
        PackageManager packageManager;
        az azVar = new az(activity, String.format("https://www.google.com/intl/%s/help/terms_maps/", com.google.android.libraries.navigation.internal.ka.b.a(Locale.getDefault())));
        az azVar2 = new az(activity, "https://myaccount.google.com/privacypolicy");
        az azVar3 = new az(activity, String.format("https://support.google.com/maps/answer/10565726?hl=%s", com.google.android.libraries.navigation.internal.ka.b.a(Locale.getDefault())));
        com.google.android.libraries.navigation.internal.hw.m mVar = new com.google.android.libraries.navigation.internal.hw.m(activity.getResources());
        CharSequence string = this.f38293a;
        if (string == null && ((applicationContext = activity.getApplicationContext()) == null || (applicationInfo = applicationContext.getApplicationInfo()) == null || (packageManager = applicationContext.getPackageManager()) == null || (string = packageManager.getApplicationLabel(applicationInfo)) == null)) {
            string = activity.getString(com.google.android.libraries.navigation.internal.iz.a.f26761b);
        }
        if (!z6) {
            com.google.android.libraries.navigation.internal.hw.k kVarE = mVar.e(com.google.android.libraries.navigation.internal.iz.a.f26765f);
            com.google.android.libraries.navigation.internal.hw.k kVarE2 = mVar.e(com.google.android.libraries.navigation.internal.iz.a.f26769j);
            kVarE2.h(azVar);
            com.google.android.libraries.navigation.internal.hw.k kVarE3 = mVar.e(com.google.android.libraries.navigation.internal.iz.a.f26768i);
            kVarE3.h(azVar2);
            kVarE.a(kVarE2, kVarE3, string, string);
            return kVarE.b();
        }
        com.google.android.libraries.navigation.internal.hw.k kVarE4 = mVar.e(com.google.android.libraries.navigation.internal.iz.a.f26764e);
        com.google.android.libraries.navigation.internal.hw.k kVarE5 = mVar.e(com.google.android.libraries.navigation.internal.iz.a.f26766g);
        kVarE5.g();
        com.google.android.libraries.navigation.internal.hw.k kVarE6 = mVar.e(com.google.android.libraries.navigation.internal.iz.a.f26760a);
        kVarE6.h(azVar3);
        com.google.android.libraries.navigation.internal.hw.k kVarE7 = mVar.e(com.google.android.libraries.navigation.internal.iz.a.f26767h);
        kVarE7.g();
        kVarE4.a(kVarE5, string, kVarE6, kVarE7);
        return kVarE4.b();
    }

    private final boolean c() {
        return this.f38296e == null && this.f38300i == null && this.f38297f == null;
    }

    final void a(boolean z6) {
        TermsAndConditionsCheckOption termsAndConditionsCheckOption = TermsAndConditionsCheckOption.ENABLED;
        if (!c()) {
            this.f38296e.d();
        }
        if (c()) {
            return;
        }
        this.f38300i.a(z6);
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        a(this.f38297f == TermsAndConditionsCheckOption.SKIPPED);
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        setRetainInstance(true);
        if (c()) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(getActivity()).setMessage(com.google.android.libraries.navigation.internal.iz.a.f26771l).setPositiveButton(com.google.android.libraries.navigation.internal.iz.a.f26770k, new DialogInterface.OnClickListener() { // from class: com.google.android.libraries.navigation.internal.wf.aw
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i7) {
                    this.f38286a.getActivity().finishAndRemoveTask();
                    System.exit(0);
                }
            }).create();
            this.f38298g = alertDialogCreate;
            alertDialogCreate.setCanceledOnTouchOutside(false);
            return this.f38298g;
        }
        View viewInflate = getActivity().getLayoutInflater().inflate(com.google.android.libraries.navigation.internal.f.f.f24266a, (ViewGroup) null, false);
        this.f38299h = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(com.google.android.libraries.navigation.internal.f.e.f24255b);
        String string = this.f38294b;
        if (string == null) {
            string = getActivity().getString(com.google.android.libraries.navigation.internal.iz.a.f26772m);
        }
        textView.setText(string);
        ((TextView) this.f38299h.findViewById(com.google.android.libraries.navigation.internal.f.e.f24254a)).setText(getActivity().getString(com.google.android.libraries.navigation.internal.iz.a.f26762c));
        AlertDialog.Builder view = new AlertDialog.Builder(getActivity()).setView(this.f38299h);
        if (this.f38297f == TermsAndConditionsCheckOption.ENABLED) {
            TextView textView2 = (TextView) this.f38299h.findViewById(com.google.android.libraries.navigation.internal.f.e.f24261h);
            textView2.setText(b(getActivity(), true));
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            TextView textView3 = (TextView) this.f38299h.findViewById(com.google.android.libraries.navigation.internal.f.e.f24260g);
            textView3.setText(b(getActivity(), false));
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
            view.setPositiveButton(com.google.android.libraries.navigation.internal.iz.a.f26763d, new DialogInterface.OnClickListener() { // from class: com.google.android.libraries.navigation.internal.wf.ax
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i7) {
                    this.f38287a.a(true);
                }
            });
        } else {
            view.setPositiveButton(com.google.android.libraries.navigation.internal.iz.a.f26763d, new DialogInterface.OnClickListener() { // from class: com.google.android.libraries.navigation.internal.wf.ay
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i7) {
                    this.f38288a.a(true);
                }
            });
        }
        AlertDialog alertDialogCreate2 = view.create();
        this.f38298g = alertDialogCreate2;
        alertDialogCreate2.setCanceledOnTouchOutside(this.f38297f == TermsAndConditionsCheckOption.SKIPPED);
        return this.f38298g;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onDestroyView() {
        if (getDialog() != null && getRetainInstance()) {
            getDialog().setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onStart() {
        super.onStart();
        TermsAndConditionsUIParams termsAndConditionsUIParams = this.f38295c;
        if (termsAndConditionsUIParams == null || c()) {
            return;
        }
        AlertDialog alertDialog = this.f38298g;
        View view = this.f38299h;
        alertDialog.getWindow().setBackgroundDrawable(new ColorDrawable(termsAndConditionsUIParams.backgroundColor));
        view.setBackgroundColor(termsAndConditionsUIParams.backgroundColor);
        TextView textView = (TextView) view.findViewById(com.google.android.libraries.navigation.internal.f.e.f24255b);
        textView.setTextColor(termsAndConditionsUIParams.titleColor);
        textView.setTypeface(termsAndConditionsUIParams.titleTypeface);
        textView.setTextSize(termsAndConditionsUIParams.titleTextSize);
        TextView textView2 = (TextView) view.findViewById(com.google.android.libraries.navigation.internal.f.e.f24254a);
        textView2.setTextColor(termsAndConditionsUIParams.mainTextColor);
        textView2.setTypeface(termsAndConditionsUIParams.mainTextTypeface);
        textView2.setTextSize(termsAndConditionsUIParams.mainTextTextSize);
        TextView textView3 = (TextView) view.findViewById(com.google.android.libraries.navigation.internal.f.e.f24260g);
        textView3.setTextColor(termsAndConditionsUIParams.mainTextColor);
        textView3.setTypeface(termsAndConditionsUIParams.mainTextTypeface);
        textView3.setTextSize(termsAndConditionsUIParams.mainTextTextSize);
        Button button = alertDialog.getButton(-1);
        button.setTextColor(termsAndConditionsUIParams.acceptButtonTextColor);
        button.setTypeface(termsAndConditionsUIParams.buttonsTypeface);
        button.setTextSize(termsAndConditionsUIParams.buttonsTextSize);
        Button button2 = alertDialog.getButton(-2);
        button2.setTextColor(termsAndConditionsUIParams.cancelButtonTextColor);
        button2.setTypeface(termsAndConditionsUIParams.buttonsTypeface);
        button2.setTextSize(termsAndConditionsUIParams.buttonsTextSize);
    }

    public bb(com.google.android.libraries.navigation.internal.we.a aVar, gh ghVar, TermsAndConditionsCheckOption termsAndConditionsCheckOption) {
        this.f38296e = aVar;
        this.f38300i = ghVar;
        this.f38297f = termsAndConditionsCheckOption;
    }
}
