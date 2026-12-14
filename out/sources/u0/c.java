package u0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f60313b = Logger.getLogger(c.class.getName());

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d f60314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List f60315b = new ArrayList();

        a(d dVar) {
            this.f60314a = dVar;
        }

        public void a() {
            this.f60314a = null;
            this.f60315b = new ArrayList();
        }

        public d b(byte[] bArr) {
            this.f60315b.add(bArr);
            int size = this.f60315b.size();
            d dVar = this.f60314a;
            if (size != dVar.f60322e) {
                return null;
            }
            List list = this.f60315b;
            d dVarD = u0.a.d(dVar, (byte[][]) list.toArray(new byte[list.size()][]));
            a();
            return dVarD;
        }
    }

    /* JADX INFO: renamed from: u0.c$c, reason: collision with other inner class name */
    public static final class C0366c implements e.b {
        private void b(d dVar, e.b.a aVar) {
            u0.a.C0365a c0365aC = u0.a.c(dVar);
            String strC = c(c0365aC.f60311a);
            ArrayList arrayList = new ArrayList(Arrays.asList(c0365aC.f60312b));
            arrayList.add(0, strC);
            aVar.call(arrayList.toArray());
        }

        private String c(d dVar) {
            StringBuilder sb = new StringBuilder("" + dVar.f60318a);
            int i7 = dVar.f60318a;
            if (5 == i7 || 6 == i7) {
                sb.append(dVar.f60322e);
                sb.append("-");
            }
            String str = dVar.f60320c;
            if (str != null && str.length() != 0 && !"/".equals(dVar.f60320c)) {
                sb.append(dVar.f60320c);
                sb.append(",");
            }
            int i8 = dVar.f60319b;
            if (i8 >= 0) {
                sb.append(i8);
            }
            Object obj = dVar.f60321d;
            if (obj != null) {
                sb.append(obj);
            }
            if (c.f60313b.isLoggable(Level.FINE)) {
                c.f60313b.fine(String.format("encoded %s as %s", dVar, sb));
            }
            return sb.toString();
        }

        @Override // u0.e.b
        public void a(d dVar, e.b.a aVar) {
            int i7 = dVar.f60318a;
            if ((i7 == 2 || i7 == 3) && s0.a.b(dVar.f60321d)) {
                dVar.f60318a = dVar.f60318a == 2 ? 5 : 6;
            }
            if (c.f60313b.isLoggable(Level.FINE)) {
                c.f60313b.fine(String.format("encoding packet %s", dVar));
            }
            int i8 = dVar.f60318a;
            if (5 == i8 || 6 == i8) {
                b(dVar, aVar);
            } else {
                aVar.call(new String[]{c(dVar)});
            }
        }
    }

    public static final class b implements e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a f60316a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e.a.InterfaceC0367a f60317b;

        private static d b(String str) {
            int i7;
            int length = str.length();
            int i8 = 0;
            d dVar = new d(Character.getNumericValue(str.charAt(0)));
            int i9 = dVar.f60318a;
            if (i9 < 0 || i9 > e.f60323a.length - 1) {
                throw new u0.b("unknown packet type " + dVar.f60318a);
            }
            if (5 == i9 || 6 == i9) {
                if (!str.contains("-") || length <= 1) {
                    throw new u0.b("illegal attachments");
                }
                StringBuilder sb = new StringBuilder();
                while (true) {
                    i8++;
                    if (str.charAt(i8) == '-') {
                        break;
                    }
                    sb.append(str.charAt(i8));
                }
                dVar.f60322e = Integer.parseInt(sb.toString());
            }
            int i10 = i8 + 1;
            if (length <= i10 || '/' != str.charAt(i10)) {
                dVar.f60320c = "/";
            } else {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    i7 = i8 + 1;
                    char cCharAt = str.charAt(i7);
                    if (',' == cCharAt) {
                        break;
                    }
                    sb2.append(cCharAt);
                    if (i8 + 2 == length) {
                        break;
                    }
                    i8 = i7;
                }
                dVar.f60320c = sb2.toString();
                i8 = i7;
            }
            int i11 = i8 + 1;
            if (length > i11 && Character.getNumericValue(str.charAt(i11)) > -1) {
                StringBuilder sb3 = new StringBuilder();
                while (true) {
                    int i12 = i8 + 1;
                    char cCharAt2 = str.charAt(i12);
                    if (Character.getNumericValue(cCharAt2) < 0) {
                        break;
                    }
                    sb3.append(cCharAt2);
                    if (i8 + 2 == length) {
                        i8 = i12;
                        break;
                    }
                    i8 = i12;
                }
                try {
                    dVar.f60319b = Integer.parseInt(sb3.toString());
                } catch (NumberFormatException unused) {
                    throw new u0.b("invalid payload");
                }
            }
            int i13 = i8 + 1;
            if (length > i13) {
                try {
                    str.charAt(i13);
                    Object objNextValue = new JSONTokener(str.substring(i13)).nextValue();
                    dVar.f60321d = objNextValue;
                    if (!c(dVar.f60318a, objNextValue)) {
                        throw new u0.b("invalid payload");
                    }
                } catch (JSONException e7) {
                    c.f60313b.log(Level.WARNING, "An error occured while retrieving data from JSONTokener", (Throwable) e7);
                    throw new u0.b("invalid payload");
                }
            }
            if (c.f60313b.isLoggable(Level.FINE)) {
                c.f60313b.fine(String.format("decoded %s as %s", str, dVar));
            }
            return dVar;
        }

        private static boolean c(int i7, Object obj) {
            switch (i7) {
                case 0:
                case 4:
                    return obj instanceof JSONObject;
                case 1:
                    return obj == null;
                case 2:
                case 5:
                    if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        if (jSONArray.length() > 0 && !jSONArray.isNull(0)) {
                            return true;
                        }
                    }
                    return false;
                case 3:
                case 6:
                    return obj instanceof JSONArray;
                default:
                    return false;
            }
        }

        @Override // u0.e.a
        public void a(e.a.InterfaceC0367a interfaceC0367a) {
            this.f60317b = interfaceC0367a;
        }

        @Override // u0.e.a
        public void add(String str) {
            e.a.InterfaceC0367a interfaceC0367a;
            d dVarB = b(str);
            int i7 = dVarB.f60318a;
            if (5 != i7 && 6 != i7) {
                e.a.InterfaceC0367a interfaceC0367a2 = this.f60317b;
                if (interfaceC0367a2 != null) {
                    interfaceC0367a2.a(dVarB);
                    return;
                }
                return;
            }
            a aVar = new a(dVarB);
            this.f60316a = aVar;
            if (aVar.f60314a.f60322e != 0 || (interfaceC0367a = this.f60317b) == null) {
                return;
            }
            interfaceC0367a.a(dVarB);
        }

        @Override // u0.e.a
        public void destroy() {
            a aVar = this.f60316a;
            if (aVar != null) {
                aVar.a();
            }
            this.f60317b = null;
        }

        @Override // u0.e.a
        public void add(byte[] bArr) {
            a aVar = this.f60316a;
            if (aVar != null) {
                d dVarB = aVar.b(bArr);
                if (dVarB != null) {
                    this.f60316a = null;
                    e.a.InterfaceC0367a interfaceC0367a = this.f60317b;
                    if (interfaceC0367a != null) {
                        interfaceC0367a.a(dVarB);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new RuntimeException("got binary data when not reconstructing a packet");
        }
    }
}
