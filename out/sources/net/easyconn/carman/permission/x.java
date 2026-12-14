package net.easyconn.carman.permission;

import android.content.Context;
import android.content.DialogInterface;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f56466a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static y f56467b;

    public static final class a {

        /* JADX INFO: renamed from: net.easyconn.carman.permission.x$a$a, reason: collision with other inner class name */
        public static final class C0297a extends i2.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ u3.h f56468a;

            C0297a(u3.h hVar) {
                this.f56468a = hVar;
            }

            @Override // i2.h
            public void onCancelClick() {
                this.f56468a.a();
            }

            @Override // i2.h
            public void onEnterClick() {
                this.f56468a.b();
            }
        }

        public static final class b extends i2.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ u3.h f56469a;

            b(u3.h hVar) {
                this.f56469a = hVar;
            }

            @Override // i2.h
            public void onCancelClick() {
                this.f56469a.a();
            }

            @Override // i2.h
            public void onEnterClick() {
                this.f56469a.b();
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(DialogInterface dialogInterface) {
            x.f56466a.g(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void j(u3.h listener, DialogInterface dialogInterface) {
            Intrinsics.j(listener, "$listener");
            listener.a();
            L.d("PermissionRequestActivity", "showBringToFont OnCancel");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void l(u3.h listener, DialogInterface dialogInterface) {
            Intrinsics.j(listener, "$listener");
            listener.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(DialogInterface dialogInterface) {
            x.f56466a.g(null);
        }

        public final void e() {
            y yVarF = f();
            if (yVarF == null || !yVarF.isShowing()) {
                return;
            }
            yVarF.dismiss();
        }

        public final y f() {
            return x.f56467b;
        }

        public final void g(y yVar) {
            x.f56467b = yVar;
        }

        public final void h(Context context, e permission, final u3.h listener) {
            Intrinsics.j(context, "context");
            Intrinsics.j(permission, "permission");
            Intrinsics.j(listener, "listener");
            g(new y(context));
            y yVarF = f();
            if (yVarF != null) {
                yVarF.i(null);
                StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
                Locale locale = Locale.getDefault();
                String string = context.getString(net.easyconn.carman.common.R.string.please_open_item);
                Intrinsics.i(string, "getString(...)");
                String str = String.format(locale, string, Arrays.copyOf(new Object[]{permission.o()}, 1));
                Intrinsics.i(str, "format(locale, format, *args)");
                yVarF.e(str);
                yVarF.setCanceledOnTouchOutside(false);
                yVarF.h(context.getString(net.easyconn.carman.common.R.string.tosetting));
                yVarF.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: net.easyconn.carman.permission.v
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        x.a.i(dialogInterface);
                    }
                });
                yVarF.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: net.easyconn.carman.permission.w
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        x.a.j(listener, dialogInterface);
                    }
                });
                yVarF.d(new C0297a(listener));
                yVarF.show();
            }
        }

        public final void k(Context mContext, e eVar, final u3.h listener) {
            Intrinsics.j(mContext, "mContext");
            Intrinsics.j(listener, "listener");
            g(new y(mContext));
            y yVarF = f();
            if (yVarF != null) {
                yVarF.i(null);
                StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
                Locale locale = Locale.getDefault();
                String string = mContext.getString(net.easyconn.carman.common.R.string.please_open_item);
                Intrinsics.i(string, "getString(...)");
                Object[] objArr = new Object[1];
                objArr[0] = eVar != null ? eVar.o() : null;
                String str = String.format(locale, string, Arrays.copyOf(objArr, 1));
                Intrinsics.i(str, "format(locale, format, *args)");
                yVarF.e(str);
                yVarF.h(mContext.getString(net.easyconn.carman.common.R.string.tosetting));
                yVarF.setCanceledOnTouchOutside(false);
                yVarF.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: net.easyconn.carman.permission.t
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        x.a.l(listener, dialogInterface);
                    }
                });
                yVarF.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: net.easyconn.carman.permission.u
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        x.a.m(dialogInterface);
                    }
                });
                yVarF.d(new b(listener));
                yVarF.show();
            }
        }

        private a() {
        }
    }
}
