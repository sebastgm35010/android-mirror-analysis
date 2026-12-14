package l2;

import android.content.Context;
import android.text.InputFilter;
import android.widget.EditText;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f53289a;

    public m(TextView view) {
        Intrinsics.j(view, "view");
        this.f53289a = view;
    }

    @Override // l2.l
    public boolean a() {
        return this.f53289a instanceof EditText;
    }

    @Override // l2.l
    public void b(CharSequence text) {
        Intrinsics.j(text, "text");
        this.f53289a.setText(text);
    }

    @Override // l2.l
    public int c() {
        return this.f53289a.getSelectionEnd();
    }

    @Override // l2.l
    public int d() {
        return this.f53289a.getSelectionStart();
    }

    @Override // l2.l
    public void e(int i7) {
        if (a()) {
            TextView textView = this.f53289a;
            Intrinsics.h(textView, "null cannot be cast to non-null type android.widget.EditText");
            ((EditText) textView).setSelection(i7);
        }
    }

    @Override // l2.l
    public void f(boolean z6) {
        this.f53289a.setCursorVisible(z6);
    }

    @Override // l2.l
    public boolean g() {
        return this.f53289a.isAttachedToWindow();
    }

    @Override // l2.l
    public Context getContext() {
        Context context = this.f53289a.getContext();
        Intrinsics.i(context, "getContext(...)");
        return context;
    }

    @Override // l2.l
    public InputFilter[] getFilters() {
        InputFilter[] filters = this.f53289a.getFilters();
        Intrinsics.i(filters, "getFilters(...)");
        return filters;
    }

    @Override // l2.l
    public CharSequence getHint() {
        return this.f53289a.getHint();
    }

    @Override // l2.l
    public int getId() {
        return this.f53289a.getId();
    }

    @Override // l2.l
    public int getInputType() {
        return this.f53289a.getInputType();
    }

    @Override // l2.l
    public CharSequence getText() {
        CharSequence text = this.f53289a.getText();
        Intrinsics.i(text, "getText(...)");
        return text;
    }

    @Override // l2.l
    public void h(boolean z6) {
        this.f53289a.setFocusableInTouchMode(z6);
    }

    @Override // l2.l
    public void requestFocus() {
        this.f53289a.requestFocus();
    }

    @Override // l2.l
    public void setSelection(int i7, int i8) {
        if (a()) {
            TextView textView = this.f53289a;
            Intrinsics.h(textView, "null cannot be cast to non-null type android.widget.EditText");
            ((EditText) textView).setSelection(i7, i8);
        }
    }
}
