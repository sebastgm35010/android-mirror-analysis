package com.google.android.libraries.navigation.internal.yi;

import com.google.android.libraries.navigation.internal.ye.t;
import com.google.android.libraries.navigation.internal.yg.ae;
import com.google.android.libraries.navigation.internal.yg.ai;
import com.google.android.libraries.navigation.internal.yg.aj;
import com.google.android.libraries.navigation.internal.yg.l;
import com.google.android.libraries.navigation.internal.yg.n;
import java.util.Arrays;
import java.util.ResourceBundle;
import java.util.concurrent.TimeUnit;
import java.util.logging.LogRecord;

/* JADX INFO: loaded from: classes4.dex */
public class c extends LogRecord {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object[] f40423b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ae f40424a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.yg.f f40425c;

    static {
        new b();
        f40423b = new Object[0];
    }

    protected c(com.google.android.libraries.navigation.internal.yg.f fVar, n nVar) {
        super(fVar.m(), null);
        this.f40425c = fVar;
        this.f40424a = ae.g(nVar, fVar.i());
        t tVarF = fVar.f();
        setSourceClassName(tVarF.b());
        setSourceMethodName(tVarF.d());
        setLoggerName(fVar.l());
        setMillis(TimeUnit.NANOSECONDS.toMillis(fVar.e()));
        super.setParameters(f40423b);
    }

    public static void a(com.google.android.libraries.navigation.internal.yg.f fVar, StringBuilder sb) {
        sb.append("  original message: ");
        if (fVar.j() == null) {
            sb.append(l.b(fVar.k()));
        } else {
            sb.append(fVar.j().f40329b);
            sb.append("\n  original arguments:");
            for (Object obj : fVar.D()) {
                sb.append("\n    ");
                sb.append(l.b(obj));
            }
        }
        n nVarI = fVar.i();
        if (nVarI.b() > 0) {
            sb.append("\n  metadata:");
            for (int i7 = 0; i7 < nVarI.b(); i7++) {
                sb.append("\n    ");
                sb.append(nVarI.c(i7).f40244a);
                sb.append(": ");
                sb.append(l.b(nVarI.e(i7)));
            }
        }
        sb.append("\n  level: ");
        sb.append(l.b(fVar.m()));
        sb.append("\n  timestamp (nanos): ");
        sb.append(fVar.e());
        sb.append("\n  class: ");
        sb.append(fVar.f().b());
        sb.append("\n  method: ");
        sb.append(fVar.f().d());
        sb.append("\n  line number: ");
        sb.append(fVar.f().a());
    }

    @Override // java.util.logging.LogRecord
    public final String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            com.google.android.libraries.navigation.internal.yg.f fVar = this.f40425c;
            ae aeVar = this.f40424a;
            ai aiVar = (ai) aj.f40326a;
            if (aj.b(fVar, aeVar, aiVar.f40325b)) {
                StringBuilder sb = new StringBuilder();
                com.google.android.libraries.navigation.internal.yg.a.e(fVar, sb);
                aj.c(aeVar, aiVar.f40324a, sb);
                message = sb.toString();
            } else {
                message = aj.a(fVar);
            }
            super.setMessage(message);
        }
        return message;
    }

    @Override // java.util.logging.LogRecord
    public final void setMessage(String str) {
        if (str == null) {
            str = "";
        }
        super.setMessage(str);
    }

    @Override // java.util.logging.LogRecord
    public final void setParameters(Object[] objArr) {
        getMessage();
        if (objArr == null) {
            objArr = f40423b;
        }
        super.setParameters(objArr);
    }

    @Override // java.util.logging.LogRecord
    public final void setResourceBundle(ResourceBundle resourceBundle) {
    }

    @Override // java.util.logging.LogRecord
    public final void setResourceBundleName(String str) {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" {\n  message: ");
        sb.append(getMessage());
        sb.append("\n  arguments: ");
        sb.append(getParameters() != null ? Arrays.asList(getParameters()) : "<none>");
        sb.append('\n');
        a(this.f40425c, sb);
        sb.append("\n}");
        return sb.toString();
    }
}
