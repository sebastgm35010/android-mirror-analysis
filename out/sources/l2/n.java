package l2;

import android.content.Context;
import android.text.InputFilter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class n implements l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f53290g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f53291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CharSequence f53292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f53293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f53296f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public n(Context context, CharSequence text) {
        Intrinsics.j(context, "context");
        Intrinsics.j(text, "text");
        this.f53291a = context;
        this.f53292b = text;
        this.f53293c = "InputVM2Object";
        L.d("InputVM2Object", "init");
        this.f53294d = this.f53292b.length();
        this.f53295e = this.f53292b.length();
        this.f53296f = 1;
    }

    @Override // l2.l
    public boolean a() {
        return true;
    }

    @Override // l2.l
    public void b(CharSequence text) {
        Intrinsics.j(text, "text");
        this.f53292b = text;
    }

    @Override // l2.l
    public int c() {
        L.d(this.f53293c, "getSelectionStart: mSelectionEnd=" + this.f53295e);
        return this.f53295e;
    }

    @Override // l2.l
    public int d() {
        L.d(this.f53293c, "getSelectionStart: mSelectionStart=" + this.f53294d);
        return this.f53294d;
    }

    @Override // l2.l
    public void e(int i7) {
        L.d(this.f53293c, "setSelection: index=" + i7);
        this.f53294d = i7;
        this.f53295e = i7;
    }

    @Override // l2.l
    public boolean g() {
        return true;
    }

    @Override // l2.l
    public Context getContext() {
        return this.f53291a;
    }

    @Override // l2.l
    public InputFilter[] getFilters() {
        return new InputFilter[0];
    }

    @Override // l2.l
    public CharSequence getHint() {
        return "";
    }

    @Override // l2.l
    public int getId() {
        return 98765;
    }

    @Override // l2.l
    public int getInputType() {
        L.d(this.f53293c, "getInputType: mInputType=" + this.f53296f);
        return this.f53296f;
    }

    @Override // l2.l
    public CharSequence getText() {
        return this.f53292b;
    }

    public final int i() {
        return this.f53295e;
    }

    public final int j() {
        return this.f53294d;
    }

    @Override // l2.l
    public void setSelection(int i7, int i8) {
        L.d(this.f53293c, "setSelection: start=" + i7 + " ,end=" + i8);
        this.f53294d = i7;
        this.f53295e = i8;
    }

    @Override // l2.l
    public void requestFocus() {
    }

    @Override // l2.l
    public void f(boolean z6) {
    }

    @Override // l2.l
    public void h(boolean z6) {
    }
}
