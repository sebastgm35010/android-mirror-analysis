package m0;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class e extends n0.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Logger f53434l = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected static Map f53435m = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f53436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f53437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f53439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private m0.c f53440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map f53441g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Queue f53443i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map f53442h = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Queue f53444j = new LinkedList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Queue f53445k = new LinkedList();

    static class a extends HashMap {
        a() {
            put("connect", 1);
            put("connect_error", 1);
            put("disconnect", 1);
            put("disconnecting", 1);
            put("newListener", 1);
            put("removeListener", 1);
        }
    }

    class b extends LinkedList {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m0.c f53446b;

        class a implements n0.a.InterfaceC0268a {
            a() {
            }

            @Override // n0.a.InterfaceC0268a
            public void call(Object... objArr) {
                e.this.K();
            }
        }

        /* JADX INFO: renamed from: m0.e$b$b, reason: collision with other inner class name */
        class C0262b implements n0.a.InterfaceC0268a {
            C0262b() {
            }

            @Override // n0.a.InterfaceC0268a
            public void call(Object... objArr) {
                e.this.L((u0.d) objArr[0]);
            }
        }

        class c implements n0.a.InterfaceC0268a {
            c() {
            }

            @Override // n0.a.InterfaceC0268a
            public void call(Object... objArr) {
                if (e.this.f53437c) {
                    return;
                }
                e.super.a("connect_error", objArr[0]);
            }
        }

        class d implements n0.a.InterfaceC0268a {
            d() {
            }

            @Override // n0.a.InterfaceC0268a
            public void call(Object... objArr) {
                e.this.G(objArr.length > 0 ? (String) objArr[0] : null);
            }
        }

        b(m0.c cVar) {
            this.f53446b = cVar;
            add(m0.d.a(cVar, TtmlNode.TEXT_EMPHASIS_MARK_OPEN, new a()));
            add(m0.d.a(cVar, "packet", new C0262b()));
            add(m0.d.a(cVar, "error", new c()));
            add(m0.d.a(cVar, "close", new d()));
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f53437c || e.this.f53440f.E()) {
                return;
            }
            e.this.O();
            e.this.f53440f.L();
            if (m0.c.l.OPEN == e.this.f53440f.f53376b) {
                e.this.K();
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object[] f53453b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ String f53454f0;

        d(Object[] objArr, String str) {
            this.f53453b = objArr;
            this.f53454f0 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            m0.a aVar;
            Object[] objArr = this.f53453b;
            int length = objArr.length - 1;
            if (objArr.length <= 0 || !(objArr[length] instanceof m0.a)) {
                aVar = null;
            } else {
                objArr = new Object[length];
                for (int i7 = 0; i7 < length; i7++) {
                    objArr[i7] = this.f53453b[i7];
                }
                aVar = (m0.a) this.f53453b[length];
            }
            e.this.C(this.f53454f0, objArr, aVar);
        }
    }

    /* JADX INFO: renamed from: m0.e$e, reason: collision with other inner class name */
    class RunnableC0263e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f53456b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Object[] f53457f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ m0.a f53458g0;

        RunnableC0263e(String str, Object[] objArr, m0.a aVar) {
            this.f53456b = str;
            this.f53457f0 = objArr;
            this.f53458g0 = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(this.f53456b);
            Object[] objArr = this.f53457f0;
            if (objArr != null) {
                for (Object obj : objArr) {
                    jSONArray.put(obj);
                }
            }
            u0.d dVar = new u0.d(2, jSONArray);
            if (this.f53458g0 != null) {
                e.f53434l.fine(String.format("emitting packet with ack id %d", Integer.valueOf(e.this.f53438d)));
                e.this.f53442h.put(Integer.valueOf(e.this.f53438d), this.f53458g0);
                dVar.f60319b = e.t(e.this);
            }
            if (e.this.f53437c) {
                e.this.N(dVar);
            } else {
                e.this.f53445k.add(dVar);
            }
        }
    }

    class f implements m0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean[] f53460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f53461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f53462c;

        class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object[] f53464b;

            a(Object[] objArr) {
                this.f53464b = objArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean[] zArr = f.this.f53460a;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (e.f53434l.isLoggable(Level.FINE)) {
                    Logger logger = e.f53434l;
                    Object[] objArr = this.f53464b;
                    if (objArr.length == 0) {
                        objArr = null;
                    }
                    logger.fine(String.format("sending ack %s", objArr));
                }
                JSONArray jSONArray = new JSONArray();
                for (Object obj : this.f53464b) {
                    jSONArray.put(obj);
                }
                u0.d dVar = new u0.d(3, jSONArray);
                f fVar = f.this;
                dVar.f60319b = fVar.f53461b;
                fVar.f53462c.N(dVar);
            }
        }

        f(boolean[] zArr, int i7, e eVar) {
            this.f53460a = zArr;
            this.f53461b = i7;
            this.f53462c = eVar;
        }

        @Override // m0.a
        public void call(Object... objArr) {
            v0.a.i(new a(objArr));
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f53437c) {
                if (e.f53434l.isLoggable(Level.FINE)) {
                    e.f53434l.fine(String.format("performing disconnect (%s)", e.this.f53439e));
                }
                e.this.N(new u0.d(1));
            }
            e.this.A();
            if (e.this.f53437c) {
                e.this.G("io client disconnect");
            }
        }
    }

    public e(m0.c cVar, String str, m0.c.k kVar) {
        this.f53440f = cVar;
        this.f53439e = str;
        if (kVar != null) {
            this.f53441g = kVar.f53430z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        Queue queue = this.f53443i;
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                ((m0.d.b) it.next()).destroy();
            }
            this.f53443i = null;
        }
        this.f53440f.D();
    }

    private void D() {
        while (true) {
            List list = (List) this.f53444j.poll();
            if (list == null) {
                break;
            } else {
                super.a((String) list.get(0), list.toArray());
            }
        }
        this.f53444j.clear();
        while (true) {
            u0.d dVar = (u0.d) this.f53445k.poll();
            if (dVar == null) {
                this.f53445k.clear();
                return;
            }
            N(dVar);
        }
    }

    private void F(u0.d dVar) {
        m0.a aVar = (m0.a) this.f53442h.remove(Integer.valueOf(dVar.f60319b));
        if (aVar != null) {
            Logger logger = f53434l;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(String.format("calling ack %s with %s", Integer.valueOf(dVar.f60319b), dVar.f60321d));
            }
            aVar.call(P((JSONArray) dVar.f60321d));
            return;
        }
        Logger logger2 = f53434l;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(String.format("bad ack %s", Integer.valueOf(dVar.f60319b)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(String str) {
        Logger logger = f53434l;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("close (%s)", str));
        }
        this.f53437c = false;
        this.f53436b = null;
        super.a("disconnect", str);
    }

    private void H(String str) {
        this.f53437c = true;
        this.f53436b = str;
        D();
        super.a("connect", new Object[0]);
    }

    private void I() {
        Logger logger = f53434l;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("server disconnect (%s)", this.f53439e));
        }
        A();
        G("io server disconnect");
    }

    private void J(u0.d dVar) {
        ArrayList arrayList = new ArrayList(Arrays.asList(P((JSONArray) dVar.f60321d)));
        Logger logger = f53434l;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("emitting event %s", arrayList));
        }
        if (dVar.f60319b >= 0) {
            logger.fine("attaching ack callback to event");
            arrayList.add(w(dVar.f60319b));
        }
        if (!this.f53437c) {
            this.f53444j.add(arrayList);
        } else {
            if (arrayList.isEmpty()) {
                return;
            }
            super.a(arrayList.remove(0).toString(), arrayList.toArray());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        f53434l.fine("transport is open - connecting");
        if (this.f53441g != null) {
            N(new u0.d(0, new JSONObject(this.f53441g)));
        } else {
            N(new u0.d(0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(u0.d dVar) {
        if (this.f53439e.equals(dVar.f60320c)) {
            switch (dVar.f60318a) {
                case 0:
                    Object obj = dVar.f60321d;
                    if ((obj instanceof JSONObject) && ((JSONObject) obj).has("sid")) {
                        try {
                            H(((JSONObject) dVar.f60321d).getString("sid"));
                        } catch (JSONException unused) {
                            return;
                        }
                    } else {
                        super.a("connect_error", new m0.f("It seems you are trying to reach a Socket.IO server in v2.x with a v3.x client, which is not possible"));
                    }
                    break;
                case 1:
                    I();
                    break;
                case 2:
                    J(dVar);
                    break;
                case 3:
                    F(dVar);
                    break;
                case 4:
                    super.a("connect_error", dVar.f60321d);
                    break;
                case 5:
                    J(dVar);
                    break;
                case 6:
                    F(dVar);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(u0.d dVar) {
        dVar.f60320c = this.f53439e;
        this.f53440f.N(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        if (this.f53443i != null) {
            return;
        }
        this.f53443i = new b(this.f53440f);
    }

    private static Object[] P(JSONArray jSONArray) {
        Object obj;
        int length = jSONArray.length();
        Object[] objArr = new Object[length];
        for (int i7 = 0; i7 < length; i7++) {
            Object obj2 = null;
            try {
                obj = jSONArray.get(i7);
            } catch (JSONException e7) {
                f53434l.log(Level.WARNING, "An error occured while retrieving data from JSONArray", (Throwable) e7);
                obj = null;
            }
            if (!JSONObject.NULL.equals(obj)) {
                obj2 = obj;
            }
            objArr[i7] = obj2;
        }
        return objArr;
    }

    static /* synthetic */ int t(e eVar) {
        int i7 = eVar.f53438d;
        eVar.f53438d = i7 + 1;
        return i7;
    }

    private m0.a w(int i7) {
        return new f(new boolean[]{false}, i7, this);
    }

    public e B() {
        return x();
    }

    public n0.a C(String str, Object[] objArr, m0.a aVar) {
        v0.a.i(new RunnableC0263e(str, objArr, aVar));
        return this;
    }

    public boolean E() {
        return this.f53443i != null;
    }

    public e M() {
        v0.a.i(new c());
        return this;
    }

    @Override // n0.a
    public n0.a a(String str, Object... objArr) {
        if (!f53435m.containsKey(str)) {
            v0.a.i(new d(objArr, str));
            return this;
        }
        throw new RuntimeException("'" + str + "' is a reserved event name");
    }

    public e x() {
        v0.a.i(new g());
        return this;
    }

    public e y() {
        return M();
    }

    public boolean z() {
        return this.f53437c;
    }
}
