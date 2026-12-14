package b4;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.os.AsyncTask;
import android.provider.CallLog;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.content.PermissionChecker;
import androidx.exifinterface.media.ExifInterface;
import c4.d;
import com.blankj.utilcode.constant.CacheConstants;
import e4.g;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import net.easyconn.carman.common.R;
import net.easyconn.carman.phone.model.CallLogUnit;
import net.easyconn.carman.phone.model.CustomContact;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f1722h = "a";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static a f1723i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f1724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CallLogUnit f1725b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f1727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f1728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f1729f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1726c = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1730g = false;

    /* JADX INFO: renamed from: b4.a$a, reason: collision with other inner class name */
    class RunnableC0018a implements Runnable {
        RunnableC0018a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f1725b == null || a.this.f1727d == null) {
                return;
            }
            a.this.f1730g = true;
            a.this.f1727d.j(a.this.f1725b);
        }
    }

    class b extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f1732a;

        public b(Context context) {
            this.f1732a = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            try {
                Thread.currentThread().setName("AllCallLogTask");
                a.this.j(this.f1732a);
                return null;
            } catch (Exception e7) {
                L.e(a.f1722h, e7);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r6) {
            super.onPostExecute(r6);
            if (a.this.f1724a == null || a.this.f1724a.size() == 0) {
                if (a.this.f1727d != null) {
                    a.this.f1727d.F();
                }
                if (a.this.f1728e != null) {
                    a.this.f1728e.F();
                }
            } else {
                if (a.this.f1728e != null) {
                    a.this.f1728e.x(a.this.f1724a);
                }
                if (a.this.f1727d != null && !a.this.f1730g) {
                    a.this.f1727d.j((CallLogUnit) a.this.f1724a.get(0));
                }
            }
            a.this.f1729f = null;
        }
    }

    public static class c implements Comparable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f1734b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        String f1735f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        String f1736g0;

        @Override // java.lang.Comparable
        public int compareTo(@NonNull c cVar) {
            String str;
            if (cVar == null || (str = cVar.f1734b) == null) {
                return -1;
            }
            String str2 = this.f1734b;
            if (str2 == null) {
                return 1;
            }
            return str.compareTo(str2);
        }

        public String getName() {
            return this.f1736g0;
        }

        public String getNumber() {
            return this.f1734b;
        }

        public String getTime() {
            return this.f1735f0;
        }

        public void setName(String str) {
            this.f1736g0 = str;
        }

        public void setNumber(String str) {
            this.f1734b = str;
        }

        public void setTime(String str) {
            this.f1735f0 = str;
        }

        public String toString() {
            return "CallLogItem{number='" + this.f1734b + "', time='" + this.f1735f0 + "', name='" + this.f1736g0 + "'}";
        }
    }

    private a() {
    }

    private String i(Context context, String str) {
        return p(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Context context) {
        k(context, 7);
    }

    private synchronized void k(Context context, int i7) {
        try {
            List list = this.f1724a;
            if (list == null) {
                this.f1724a = new ArrayList();
            } else {
                list.clear();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            long timeInMillis = calendar.getTimeInMillis() - (((long) ((((calendar.get(11) * CacheConstants.HOUR) + (calendar.get(12) * 60)) + calendar.get(13)) * 1000)) + (((long) (86400 * i7)) * 1000));
            if (PermissionChecker.checkSelfPermission(context, "android.permission.READ_CALL_LOG") != 0) {
                return;
            }
            Cursor cursorQuery = context.getContentResolver().query(CallLog.Calls.CONTENT_URI, new String[]{"number", "date", "name", "type"}, i7 == -1 ? null : "date>" + timeInMillis, null, "date DESC");
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() != 0) {
                        ArrayList arrayList = new ArrayList();
                        for (int i8 = 0; i8 < cursorQuery.getCount(); i8++) {
                            cursorQuery.moveToPosition(i8);
                            if (this.f1724a.size() == 20) {
                                break;
                            }
                            String strJ = g.j(cursorQuery.getString(cursorQuery.getColumnIndex("number")));
                            if (!TextUtils.isEmpty(strJ) && !arrayList.contains(strJ)) {
                                arrayList.add(strJ);
                                String string = cursorQuery.getString(cursorQuery.getColumnIndex("name"));
                                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("date"));
                                String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("type"));
                                if ("1".equals(string3) || "2".equals(string3) || ExifInterface.GPS_MEASUREMENT_3D.equals(string3) || "5".equals(string3) || "10".equals(string3)) {
                                    m(context, i8, strJ, string2, string, string3);
                                }
                                if (this.f1724a.size() > 0 && !this.f1726c) {
                                    this.f1725b = (CallLogUnit) this.f1724a.get(0);
                                    this.f1726c = true;
                                    o(context);
                                }
                            }
                        }
                        cursorQuery.close();
                        L.i(f1722h, "First:time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                        return;
                    }
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                throw th;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public static a l() {
        if (f1723i == null) {
            f1723i = new a();
        }
        return f1723i;
    }

    private void m(Context context, int i7, String str, String str2, String str3, String str4) {
        List listE;
        CallLogUnit callLogUnit = new CallLogUnit();
        if (!TextUtils.isEmpty(str3)) {
            callLogUnit.j(str3);
        } else if (!b4.c.f().h() && (listE = b4.c.f().e()) != null) {
            Iterator it = listE.iterator();
            while (true) {
                if (!it.hasNext()) {
                    callLogUnit.j(str);
                    break;
                }
                CustomContact customContact = (CustomContact) it.next();
                if (!TextUtils.isEmpty(str) && str.equals(customContact.l())) {
                    callLogUnit.j(customContact.getName());
                    break;
                }
            }
        } else {
            callLogUnit.j(str);
            break;
        }
        callLogUnit.m(str4);
        callLogUnit.k(str);
        callLogUnit.l(i(context, str2));
        if (callLogUnit.getName() == null || "".equals(callLogUnit.getName()) || "-1".equals(callLogUnit.g()) || "".equals(callLogUnit.g())) {
            callLogUnit.j(context.getString(R.string.unknown_number));
        }
        this.f1724a.add(callLogUnit);
    }

    private void o(Context context) {
        try {
            Activity activity = (Activity) context;
            if (activity != null) {
                activity.runOnUiThread(new RunnableC0018a());
            }
        } catch (Exception e7) {
            L.e(f1722h, e7);
        }
    }

    private String p(Context context, String str) {
        String string;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("HH:mm");
        long j7 = Long.parseLong(str);
        try {
            Calendar calendar = Calendar.getInstance();
            long j8 = ((calendar.get(11) * CacheConstants.HOUR) + (calendar.get(12) * 60) + calendar.get(13)) * 1000;
            long timeInMillis = calendar.getTimeInMillis() - j7;
            if (timeInMillis < j8) {
                string = simpleDateFormat2.format(new Date(j7));
            } else if (timeInMillis < 86400000 + j8) {
                string = context.getResources().getString(R.string.yesterday);
            } else {
                string = timeInMillis < j8 + 172800000 ? context.getResources().getString(R.string.before_yesterday) : simpleDateFormat.format(new Date(j7));
            }
            return string;
        } catch (Exception unused) {
            return simpleDateFormat.format(new Date(j7));
        }
    }

    public void n(Context context) {
        String str = f1722h;
        L.i(str, "loadCallLog=" + System.currentTimeMillis());
        b bVar = this.f1729f;
        if (bVar != null && bVar.getStatus() == AsyncTask.Status.RUNNING) {
            L.i(str, "isRunning=" + System.currentTimeMillis());
            return;
        }
        L.i(str, "start=" + System.currentTimeMillis());
        b bVar2 = new b(context);
        this.f1729f = bVar2;
        bVar2.executeOnExecutor(Executors.newCachedThreadPool(), new Void[0]);
    }

    public void q(d dVar) {
        this.f1728e = dVar;
    }
}
