package com.carbit.carboxcore.fake.service;

import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.carbit.carbox.CBCore.a0.ILil;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.p.L11I;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.lL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mapbox.search.result.SearchAddress;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import reflect.com.android.internal.view.IInputMethodManager$Stub;

/* JADX INFO: loaded from: classes.dex */
public class IInputMethodManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public static boolean f1248OO8 = false;
    public static final ResultReceiverWrapper Oo = new ResultReceiverWrapper();

    /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
    public static boolean f1249O80Oo0O = false;

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public static boolean f1250oo0OOO8 = false;

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public static View f125100oOOo;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public static InputConnection f1252;

    @ProxyMethod("hideSoftInput")
    public static class HideSoftInput extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) throws RemoteException {
            IInputMethodManagerProxy.m1303Oo8ooOo();
            return super.mo604O8oO888(obj);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("IInputMethodManagerProxy", this, obj, method, objArr);
            int iM1312Ooo = IInputMethodManagerProxy.m1312Ooo(method);
            if (iM1312Ooo >= 0) {
                IInputMethodManagerProxy.Oo.m1318O8oO888(objArr[iM1312Ooo]);
                objArr[iM1312Ooo] = IInputMethodManagerProxy.Oo.f1253O8oO888;
            }
            return method.invoke(obj, objArr);
        }
    }

    public static class ResultReceiverWrapper {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final ResultReceiver f1253O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        @Nullable
        public ResultReceiver f1254Ooo;

        private ResultReceiverWrapper() {
            this.f1253O8oO888 = new ResultReceiver(null) { // from class: com.carbit.carboxcore.fake.service.IInputMethodManagerProxy.ResultReceiverWrapper.1
                @Override // android.os.ResultReceiver
                public void onReceiveResult(int i7, Bundle bundle) {
                    LlLLL.m693O8oO888("IInputMethodManagerProxy", "onReceiveResult: " + ResultReceiverWrapper.this.m1316O8oO888(i7) + SearchAddress.SEPARATOR + bundle);
                    lL.m740O8oO888(i7, bundle);
                    ResultReceiverWrapper.this.m1317O8oO888(i7, bundle);
                }
            };
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public void m1317O8oO888(int i7, Bundle bundle) {
            if (this.f1254Ooo != null) {
                try {
                    Method method = ResultReceiver.class.getMethod("onReceiveResult", Integer.TYPE, Bundle.class);
                    method.setAccessible(true);
                    method.invoke(this.f1254Ooo, Integer.valueOf(i7), bundle);
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
                this.f1254Ooo = null;
            }
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public String m1316O8oO888(int i7) {
            if (i7 == 0) {
                return "RESULT_UNCHANGED_SHOWN";
            }
            if (i7 == 1) {
                return "RESULT_UNCHANGED_HIDDEN";
            }
            if (i7 == 2) {
                return "RESULT_SHOWN";
            }
            if (i7 == 3) {
                return "RESULT_HIDDEN";
            }
            return "UNKNOWN(" + i7 + ")";
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public void m1318O8oO888(@Nullable Object obj) {
            if (obj instanceof ResultReceiver) {
                this.f1254Ooo = (ResultReceiver) obj;
            }
        }
    }

    @ProxyMethod("showSoftInput")
    public static class ShowSoftInput extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Object mo604O8oO888(Object obj) throws RemoteException {
            IInputMethodManagerProxy.m1307o08o();
            return super.mo604O8oO888(obj);
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("IInputMethodManagerProxy", this, obj, method, objArr);
            int iM1312Ooo = IInputMethodManagerProxy.m1312Ooo(method);
            if (iM1312Ooo >= 0) {
                IInputMethodManagerProxy.Oo.m1318O8oO888(objArr[iM1312Ooo]);
                objArr[iM1312Ooo] = IInputMethodManagerProxy.Oo.f1253O8oO888;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("startInputOrWindowGainedFocus")
    public static class StartInputOrWindowGainedFocus extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            StringBuilder sb;
            ILil.m82O8oO888("IInputMethodManagerProxy", this, obj, method, objArr);
            try {
                ClassLoader classLoader = obj.getClass().getClassLoader();
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 33) {
                    Object obj2 = objArr[7];
                    Class clsF = top.canyie.pine.xposed.c.f(i7 == 33 ? "com.android.internal.inputmethod.RemoteInputConnectionImpl" : "android.view.inputmethod.RemoteInputConnectionImpl", classLoader);
                    if (obj2 != null && obj2.getClass().equals(clsF)) {
                        Object objA = top.canyie.pine.xposed.c.a(obj2, "getServedView", new Object[0]);
                        Object objA2 = top.canyie.pine.xposed.c.a(obj2, "getInputConnection", new Object[0]);
                        if (objA2 instanceof InputConnection) {
                            View unused = IInputMethodManagerProxy.f125100oOOo = (View) objA;
                            InputConnection unused2 = IInputMethodManagerProxy.f1252 = (InputConnection) objA2;
                            sb = new StringBuilder();
                            sb.append("StartInputOrWindowGainedFocus: mFocusedView=");
                            sb.append(IInputMethodManagerProxy.f125100oOOo);
                            sb.append(" ,mInputConnection=");
                            sb.append(IInputMethodManagerProxy.f1252);
                            LlLLL.m693O8oO888("IInputMethodManagerProxy", sb.toString());
                        }
                    }
                } else {
                    Object obj3 = objArr[7];
                    if (i7 == 31 || i7 == 32) {
                        Class clsF2 = top.canyie.pine.xposed.c.f("com.android.internal.view.IInputConnectionWrapper", classLoader);
                        if (obj3 != null && obj3.getClass().equals(clsF2)) {
                            Object objA3 = top.canyie.pine.xposed.c.a(obj3, "getServedView", new Object[0]);
                            Object objA4 = top.canyie.pine.xposed.c.a(obj3, "getInputConnection", new Object[0]);
                            if ((objA3 instanceof View) && (objA4 instanceof InputConnection)) {
                                View unused3 = IInputMethodManagerProxy.f125100oOOo = (View) objA3;
                                InputConnection unused4 = IInputMethodManagerProxy.f1252 = (InputConnection) objA4;
                                sb = new StringBuilder();
                                sb.append("StartInputOrWindowGainedFocus: mFocusedView=");
                                sb.append(IInputMethodManagerProxy.f125100oOOo);
                                sb.append(" ,mInputConnection=");
                                sb.append(IInputMethodManagerProxy.f1252);
                                LlLLL.m693O8oO888("IInputMethodManagerProxy", sb.toString());
                            }
                        }
                    } else if (i7 == 30) {
                        Class clsF3 = top.canyie.pine.xposed.c.f("android.view.inputmethod.InputMethodManager$ControlledInputConnectionWrapper", classLoader);
                        if (obj3 != null && obj3.getClass().equals(clsF3)) {
                            Method method2 = clsF3.getMethod("getInputConnection", new Class[0]);
                            method2.setAccessible(true);
                            Object objInvoke = method2.invoke(obj3, new Object[0]);
                            if (objInvoke instanceof InputConnection) {
                                InputConnection unused5 = IInputMethodManagerProxy.f1252 = (InputConnection) objInvoke;
                                View unused6 = IInputMethodManagerProxy.f125100oOOo = (View) ((WeakReference) top.canyie.pine.xposed.c.h(clsF3, "mServedView").get(obj3)).get();
                                sb = new StringBuilder();
                                sb.append("StartInputOrWindowGainedFocus: mFocusedView=");
                                sb.append(IInputMethodManagerProxy.f125100oOOo);
                                sb.append(" ,mInputConnection=");
                                sb.append(IInputMethodManagerProxy.f1252);
                                LlLLL.m693O8oO888("IInputMethodManagerProxy", sb.toString());
                            }
                        }
                    } else if (i7 <= 29) {
                        Class clsF4 = top.canyie.pine.xposed.c.f("android.view.inputmethod.InputMethodManager$ControlledInputConnectionWrapper", classLoader);
                        if (obj3 != null && obj3.getClass().equals(clsF4)) {
                            Method method3 = clsF4.getMethod("getInputConnection", new Class[0]);
                            method3.setAccessible(true);
                            Object objInvoke2 = method3.invoke(obj3, new Object[0]);
                            if (objInvoke2 instanceof InputConnection) {
                                InputConnection unused7 = IInputMethodManagerProxy.f1252 = (InputConnection) objInvoke2;
                                sb = new StringBuilder();
                                sb.append("StartInputOrWindowGainedFocus: mInputConnection=");
                                sb.append(IInputMethodManagerProxy.f1252);
                                LlLLL.m693O8oO888("IInputMethodManagerProxy", sb.toString());
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                LlLLL.m698Ooo("IInputMethodManagerProxy", "StartInputOrWindowGainedFocus: ", th);
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("startInputOrWindowGainedFocusAsync")
    public static class StartInputOrWindowGainedFocusAsync extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ILil.m82O8oO888("IInputMethodManagerProxy", this, obj, method, objArr);
            try {
                Object obj2 = objArr[7];
                Class clsF = top.canyie.pine.xposed.c.f("android.view.inputmethod.RemoteInputConnectionImpl", obj.getClass().getClassLoader());
                if (obj2 != null && obj2.getClass().equals(clsF)) {
                    Object objA = top.canyie.pine.xposed.c.a(obj2, "getServedView", new Object[0]);
                    Object objA2 = top.canyie.pine.xposed.c.a(obj2, "getInputConnection", new Object[0]);
                    if (objA2 instanceof InputConnection) {
                        View unused = IInputMethodManagerProxy.f125100oOOo = (View) objA;
                        InputConnection unused2 = IInputMethodManagerProxy.f1252 = (InputConnection) objA2;
                        LlLLL.m693O8oO888("IInputMethodManagerProxy", "StartInputOrWindowGainedFocusAsync: mFocusedView=" + IInputMethodManagerProxy.f125100oOOo + " ,mInputConnection=" + IInputMethodManagerProxy.f1252);
                    }
                }
            } catch (Throwable th) {
                LlLLL.m698Ooo("IInputMethodManagerProxy", "StartInputOrWindowGainedFocusAsync: ", th);
            }
            return method.invoke(obj, objArr);
        }
    }

    public IInputMethodManagerProxy() {
        super(iILLL1.f528O8.m131O8oO888("input_method"));
    }

    public static View Oo() {
        return f125100oOOo;
    }

    /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
    public static void m1303Oo8ooOo() throws RemoteException {
        LlLLL.m693O8oO888("IInputMethodManagerProxy", "hideSoftInput: ");
        m1313Ooo(false);
        o8o0();
        L11I.m457oo0OOO8().m512O8("", -1, 0);
    }

    /* JADX INFO: renamed from: O〇〇〇o, reason: contains not printable characters */
    public static void m1304Oo() {
        LlLLL.m693O8oO888("IInputMethodManagerProxy", "hideSoftInputFromOut: ");
        m1313Ooo(false);
        o8o0();
    }

    /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
    public static InputConnection m1305o0o8() {
        return f1252;
    }

    public static void o8o0() {
        LlLLL.m693O8oO888("IInputMethodManagerProxy", "resetIMEReadyClose: ");
        f1249O80Oo0O = false;
    }

    /* JADX INFO: renamed from: o〇0〇8o〇, reason: contains not printable characters */
    public static void m1307o08o() throws RemoteException {
        int length;
        StringBuilder sb;
        LlLLL.m693O8oO888("IInputMethodManagerProxy", "showSoftInput: ");
        m1313Ooo(true);
        View view = f125100oOOo;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            CharSequence text = textView.getText();
            int selectionStart = textView.getSelectionStart();
            int selectionEnd = textView.getSelectionEnd();
            LlLLL.m693O8oO888("IInputMethodManagerProxy", "showSoftInput: mFocusedView text=" + ((Object) text) + ", selectionStart=" + selectionStart + ", selectionEnd=" + selectionEnd);
            if ((selectionStart == 0 && selectionEnd == 0 && !TextUtils.isEmpty(text)) || selectionStart > text.length() || selectionEnd > text.length()) {
                selectionStart = text.length();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("showSoftInput: mFocusedView change selectionStart=");
                sb2.append(selectionStart);
                sb2.append(" ,selectionEnd=");
                sb2.append(selectionStart);
                LlLLL.m693O8oO888("IInputMethodManagerProxy", sb2.toString());
                selectionEnd = selectionStart;
            }
            if (TextUtils.equals(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, text) && selectionStart == selectionEnd && selectionStart == 1) {
                LlLLL.m693O8oO888("IInputMethodManagerProxy", "showSoftInput: mFocusedView return! wrong text");
                return;
            } else {
                L11I.m457oo0OOO8().m512O8(text.toString(), selectionStart, selectionEnd);
                return;
            }
        }
        if (view == null) {
            try {
                if (f1252 != null) {
                    ExtractedTextRequest extractedTextRequest = new ExtractedTextRequest();
                    extractedTextRequest.token = 0;
                    extractedTextRequest.hintMaxChars = 100;
                    extractedTextRequest.hintMaxLines = 1;
                    extractedTextRequest.flags = 0;
                    ExtractedText extractedText = f1252.getExtractedText(extractedTextRequest, 0);
                    if (extractedText != null) {
                        CharSequence charSequence = extractedText.text;
                        int i7 = extractedText.selectionStart;
                        int i8 = extractedText.selectionEnd;
                        LlLLL.m693O8oO888("IInputMethodManagerProxy", "showSoftInput: mInputConnection text=" + ((Object) charSequence) + " ,selectionStart=" + i7 + " ,selectionEnd=" + i8);
                        if (i7 != 0 || i8 != 0 || TextUtils.isEmpty(charSequence)) {
                            if (i7 > charSequence.length() || i8 > charSequence.length()) {
                                length = charSequence.length();
                                sb = new StringBuilder();
                                sb.append("showSoftInput: mInputConnection change selectionStart=");
                                sb.append(length);
                                sb.append(" ,selectionEnd=");
                                sb.append(length);
                            }
                            if (!TextUtils.equals(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, charSequence) && i7 == i8 && i7 == 1) {
                                LlLLL.m693O8oO888("IInputMethodManagerProxy", "showSoftInput: mInputConnection return! wrong text");
                                return;
                            } else {
                                L11I.m457oo0OOO8().m512O8(charSequence.toString(), i7, i8);
                                return;
                            }
                        }
                        length = charSequence.length();
                        sb = new StringBuilder();
                        sb.append("showSoftInput: mInputConnection change selectionStart=");
                        sb.append(length);
                        sb.append(" ,selectionEnd=");
                        sb.append(length);
                        String string = sb.toString();
                        i7 = length;
                        LlLLL.m693O8oO888("IInputMethodManagerProxy", string);
                        i8 = i7;
                        if (!TextUtils.equals(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, charSequence)) {
                        }
                        L11I.m457oo0OOO8().m512O8(charSequence.toString(), i7, i8);
                        return;
                    }
                }
            } catch (Throwable th) {
                LlLLL.m698Ooo("IInputMethodManagerProxy", "showSoftInput: mInputConnection getExtractedText error", th);
            }
        }
        L11I.m457oo0OOO8().m512O8("", -3, 0);
    }

    /* JADX INFO: renamed from: 〇8〇0, reason: contains not printable characters */
    public static boolean m130980() {
        return f1248OO8;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static void m1310O8(boolean z6) {
        LlLLL.m693O8oO888("IInputMethodManagerProxy", "setSendKeyBack: " + z6);
        f1250oo0OOO8 = z6;
    }

    /* JADX INFO: renamed from: 〇O8O00oo〇, reason: contains not printable characters */
    public static boolean m1311O8O00oo() {
        return f1250oo0OOO8;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static int m1312Ooo(Method method) {
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        for (int i7 = 0; i7 < genericParameterTypes.length; i7++) {
            if (genericParameterTypes[i7] == ResultReceiver.class) {
                return i7;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 〇oO00O, reason: contains not printable characters */
    public static boolean m1314oO00O() {
        return f1249O80Oo0O;
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IInputMethodManager$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("input_method"));
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static void m1313Ooo(boolean z6) {
        LlLLL.m693O8oO888("IInputMethodManagerProxy", "setIMEShowing: " + z6);
        f1248OO8 = z6;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m1300O8oO888(CharSequence charSequence) {
        LlLLL.m693O8oO888("IInputMethodManagerProxy", "InputMethodManager.commitText: " + ((Object) charSequence) + " ,mInputConnection=" + f1252);
        InputConnection inputConnection = f1252;
        if (inputConnection != null) {
            inputConnection.commitText(charSequence, 1);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m1299O8oO888(int i7, int i8) {
        LlLLL.m693O8oO888("IInputMethodManagerProxy", "InputMethodManager.deleteSurroundingText: beforeLength=" + i7 + " ,afterLength=" + i8 + " ,mInputConnection=" + f1252);
        InputConnection inputConnection = f1252;
        if (inputConnection != null) {
            inputConnection.deleteSurroundingText(i7, i8);
        }
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("input_method");
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m1298O8oO888(int i7) {
        if (f1252 != null) {
            LlLLL.m693O8oO888("IInputMethodManagerProxy", "InputMethodManager.sendKeyEvent: " + i7);
            if (i7 != 66) {
                f1252.sendKeyEvent(new KeyEvent(0, i7));
                f1252.sendKeyEvent(new KeyEvent(1, i7));
            } else {
                f1249O80Oo0O = true;
                LlLLL.m693O8oO888("IInputMethodManagerProxy", "InputMethodManager.performEditorAction: EditorInfo.IME_ACTION_SEARCH");
                f1252.performEditorAction(3);
            }
        }
    }
}
