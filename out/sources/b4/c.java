package b4;

import android.content.Context;
import android.database.Cursor;
import android.os.AsyncTask;
import android.provider.ContactsContract;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import c4.e;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.umeng.analytics.pro.bc;
import e4.g;
import e4.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.phone.model.CustomContact;
import net.easyconn.carman.phone.model.PinyinBaseUnit;
import net.easyconn.carman.phone.model.PinyinUnit;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f1737h = "c";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static c f1738i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f1739a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f1741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f1742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeakReference f1743e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private StringBuffer f1745g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f1740b = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1744f = false;

    private static class a extends AsyncTask {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List doInBackground(Object... objArr) {
            c cVarF = c.f();
            cVarF.f1744f = true;
            return (cVarF.f1739a == null || cVarF.f1739a.size() <= 0) ? cVarF.j(x.a()) : cVarF.f1739a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(List list) {
            super.onPostExecute(list);
            c.f().f1744f = false;
            c.f().k(list);
            L.d(c.f1737h, "loadContacts finish");
        }

        /* synthetic */ a(b bVar) {
            this();
        }
    }

    private c() {
        this.f1745g = null;
        this.f1745g = new StringBuffer();
    }

    public static synchronized c f() {
        try {
            if (f1738i == null) {
                f1738i = new c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1738i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(List list) {
        if (list == null || list.size() < 1) {
            e eVar = this.f1741c;
            if (eVar != null) {
                eVar.u();
            }
            e eVar2 = this.f1742d;
            if (eVar2 != null) {
                eVar2.u();
                return;
            }
            return;
        }
        e eVar3 = this.f1741c;
        if (eVar3 != null) {
            eVar3.C(list);
        }
        e eVar4 = this.f1742d;
        if (eVar4 != null) {
            eVar4.C(list);
        }
    }

    private String m(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        if ((str.charAt(0) >= 'a' && str.charAt(0) <= 'z') || (str.charAt(0) >= 'A' && str.charAt(0) <= 'Z')) {
            return str;
        }
        return String.valueOf('#') + str;
    }

    public void d() {
        List list = this.f1739a;
        if (list != null) {
            list.clear();
        }
    }

    public List e() {
        return this.f1739a;
    }

    public List g() {
        return this.f1740b;
    }

    public boolean h() {
        return this.f1744f;
    }

    public void i(Context context) {
        WeakReference weakReference = this.f1743e;
        if (weakReference == null || weakReference.get() == null || ((a) this.f1743e.get()).getStatus() != AsyncTask.Status.RUNNING) {
            L.d(f1737h, "loadContacts");
            WeakReference weakReference2 = new WeakReference(new a(null));
            this.f1743e = weakReference2;
            ((a) weakReference2.get()).execute(new Object[0]);
        }
    }

    public List j(Context context) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<CustomContact> arrayList = new ArrayList();
        String[] strArr = {bc.f46038s, "data1", "starred", "photo_uri"};
        Cursor cursorQuery = null;
        try {
            try {
                if (ContextCompat.checkSelfPermission(context, "android.permission.READ_CONTACTS") != 0) {
                    return arrayList;
                }
                cursorQuery = context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, strArr, null, null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    int columnIndex = cursorQuery.getColumnIndex(bc.f46038s);
                    int columnIndex2 = cursorQuery.getColumnIndex("data1");
                    int columnIndex3 = cursorQuery.getColumnIndex("starred");
                    int columnIndex4 = cursorQuery.getColumnIndex("photo_uri");
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(columnIndex);
                        String strJ = g.j(cursorQuery.getString(columnIndex2));
                        if (!TextUtils.isEmpty(strJ)) {
                            String string2 = cursorQuery.getString(columnIndex3);
                            CustomContact customContact = new CustomContact();
                            customContact.u(string);
                            customContact.v(strJ);
                            customContact.E(string2);
                            customContact.A(new StringBuffer());
                            String string3 = cursorQuery.getString(columnIndex4);
                            if (!TextUtils.isEmpty(string3)) {
                                customContact.t(string3);
                            }
                            h.b(customContact.getName(), customContact.m());
                            customContact.x(m(h.c(customContact.m())));
                            if (!arrayList.contains(customContact)) {
                                arrayList.add(customContact);
                            }
                        }
                    }
                    Collections.sort(arrayList, CustomContact.f56697s0);
                    Collections.sort(arrayList, CustomContact.f56699u0);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (arrayList.size() > 0) {
                    if (this.f1739a == null) {
                        this.f1739a = new ArrayList();
                    }
                    this.f1739a.addAll(arrayList);
                }
                if (!SpUtil.getBoolean(context, "CC_ADD", false)) {
                    for (CustomContact customContact2 : arrayList) {
                        if ("1".equals(customContact2.s())) {
                            a4.a.c(context).h(customContact2, false);
                        }
                        SpUtil.put(context, "CC_ADD", Boolean.TRUE);
                    }
                }
                L.i(f1737h, "contact-------" + (System.currentTimeMillis() - jCurrentTimeMillis));
                return arrayList;
            } catch (Exception e7) {
                L.e(f1737h, e7);
                if (cursorQuery != null) {
                }
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public void l(String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List list = this.f1739a;
        if (list == null || list.size() == 0) {
            return;
        }
        if (str == null) {
            List list2 = this.f1740b;
            if (list2 != null) {
                list2.clear();
            } else {
                this.f1740b = new ArrayList();
            }
            for (int i7 = 0; i7 < this.f1739a.size(); i7++) {
                CustomContact customContact = (CustomContact) this.f1739a.get(i7);
                customContact.D(CustomContact.g.SearchByNull);
                customContact.g();
                customContact.C(-1);
                customContact.B(0);
                this.f1740b.add(customContact);
            }
            StringBuffer stringBuffer = this.f1745g;
            stringBuffer.delete(0, stringBuffer.length());
            return;
        }
        if (this.f1745g.length() > 0) {
            if (str.contains(this.f1745g.toString())) {
                return;
            }
            StringBuffer stringBuffer2 = this.f1745g;
            stringBuffer2.delete(0, stringBuffer2.length());
        }
        List list3 = this.f1740b;
        if (list3 != null) {
            list3.clear();
        } else {
            this.f1740b = new ArrayList();
        }
        int size = this.f1739a.size();
        for (int i8 = 0; i8 < size; i8++) {
            CustomContact customContact2 = (CustomContact) this.f1739a.get(i8);
            List listM = customContact2.m();
            String name = ((CustomContact) this.f1739a.get(i8)).getName();
            StringBuffer stringBuffer3 = new StringBuffer();
            if (d4.b.a(listM, name, str, stringBuffer3)) {
                customContact2.D(CustomContact.g.SearchByName);
                customContact2.z(stringBuffer3.toString());
                customContact2.C(customContact2.getName().indexOf(customContact2.p().toString()));
                customContact2.B(customContact2.p().length());
                arrayList.add(customContact2);
                stringBuffer3.delete(0, stringBuffer3.length());
            } else if (customContact2.l().contains(str)) {
                customContact2.D(CustomContact.g.SearchByPhoneNumber);
                customContact2.z(str);
                customContact2.C(customContact2.l().indexOf(str));
                customContact2.B(str.length());
                arrayList2.add(customContact2);
            } else if (name != null && name.length() != 0 && h.f(name)) {
                String[] strArrSplit = ((PinyinBaseUnit) ((PinyinUnit) listM.get(0)).f().get(0)).f().split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                if (strArrSplit.length >= str.length()) {
                    String[] strArrSplit2 = name.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    String strSubstring = str;
                    int i9 = 0;
                    boolean z6 = false;
                    while (true) {
                        if (i9 >= strArrSplit.length) {
                            if (!z6) {
                                break;
                            }
                            customContact2.D(CustomContact.g.SearchByName);
                            customContact2.z(stringBuffer3.toString());
                            customContact2.C(name.indexOf(stringBuffer3.toString().charAt(0)));
                            customContact2.B(stringBuffer3.toString().length());
                            arrayList.add(customContact2);
                            stringBuffer3.delete(0, stringBuffer3.length());
                            break;
                        }
                        try {
                            if (strSubstring.length() <= 0 || !strSubstring.startsWith(String.valueOf(strArrSplit[i9].charAt(0)))) {
                                break;
                            }
                            stringBuffer3.append(strArrSplit2[i9].charAt(0));
                            z6 = true;
                            strSubstring = strSubstring.substring(1);
                            i9++;
                        } catch (Exception e7) {
                            L.e(f1737h, e7);
                        }
                    }
                }
            }
        }
        this.f1740b.clear();
        if (str != null) {
            Collections.sort(arrayList, CustomContact.f56700v0);
        }
        this.f1740b.addAll(arrayList);
        if (str != null) {
            Collections.sort(arrayList2, CustomContact.f56701w0);
        }
        this.f1740b.addAll(arrayList2);
        if (this.f1740b.size() > 0 || this.f1745g.length() > 0) {
            return;
        }
        this.f1745g.append(str);
    }

    public void n(e eVar) {
        this.f1741c = eVar;
    }

    public void o(e eVar) {
        this.f1742d = eVar;
    }
}
