package o3;

import com.mapbox.search.result.SearchAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
abstract class e {
    static q3.b a(byte[] bArr, boolean z6) {
        boolean z7 = false;
        if (z6) {
            if (bArr.length > 0 && bArr[0] == 1) {
                z7 = true;
            }
            q3.b bVar = new q3.b(z7, z7, z7, z7);
            t3.h.a("parseAppMessageConfig(): " + bVar);
            return bVar;
        }
        if (bArr.length < 4) {
            return null;
        }
        int i7 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getInt();
        q3.b bVar2 = new q3.b((i7 & 1) == 1, (i7 & 4) == 4, (i7 & 2) == 2, true);
        t3.h.a("parseAppMessageConfig(): " + bVar2);
        return bVar2;
    }

    public static boolean b(byte[] bArr) {
        t3.h.a("parseCallConfig() " + t3.f.d(",", bArr));
        return bArr.length != 1 || bArr[0] == 0;
    }

    public static q3.f c(byte[] bArr) {
        q3.c cVar = new q3.c(89);
        if (bArr.length >= 74) {
            byte[] bArr2 = new byte[32];
            byte[] bArr3 = new byte[4];
            byte[] bArr4 = new byte[16];
            byte[] bArr5 = new byte[24];
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.rewind();
            byteBufferWrap.get(bArr3, 0, 4);
            cVar.n(t3.f.b(bArr3));
            byteBufferWrap.get(bArr2, 0, 32);
            Charset charset = StandardCharsets.UTF_8;
            cVar.f(new String(bArr2, charset).trim());
            byteBufferWrap.get(bArr2, 0, 32);
            cVar.e(new String(bArr2, charset).trim());
            byteBufferWrap.get(bArr3, 0, 4);
            cVar.p(t3.f.b(bArr3));
            cVar.j(byteBufferWrap.get());
            cVar.q(byteBufferWrap.get());
            if (bArr.length >= 142) {
                byteBufferWrap.get(bArr3, 0, 4);
                cVar.o(new String(bArr3, charset).trim());
                byteBufferWrap.get(bArr4, 0, 16);
                cVar.k(new String(bArr4, charset).trim());
                byteBufferWrap.get(bArr5, 0, 24);
                cVar.m(new String(bArr5, charset).trim());
                byteBufferWrap.get(bArr5, 0, 24);
                cVar.l(new String(bArr5, charset).trim());
            }
        } else {
            t3.h.b("parseHandShakeOuter error ! data = " + Arrays.toString(bArr));
        }
        return cVar;
    }

    public static q3.f d(byte[] bArr) {
        q3.d dVar = new q3.d(48);
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr, StandardCharsets.UTF_8));
            dVar.f(jSONObject.optString("uuid"));
            dVar.i(jSONObject.optInt("supportFunction"));
            dVar.e(jSONObject.optString("pwd"));
            dVar.h(jSONObject.optInt("blesdk"));
        } catch (JSONException e7) {
            t3.h.b("e = " + e7);
        }
        return dVar;
    }

    public static q3.f e(byte[] bArr) {
        q3.e eVar = new q3.e(88);
        if (bArr.length >= 100) {
            byte[] bArr2 = new byte[32];
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.rewind();
            byteBufferWrap.get(bArr2, 0, 32);
            Charset charset = StandardCharsets.UTF_8;
            eVar.j(new String(bArr2, charset).trim());
            byteBufferWrap.get(bArr2, 0, 32);
            eVar.f(new String(bArr2, charset).trim());
            byteBufferWrap.get(bArr2, 0, 32);
            eVar.e(new String(bArr2, charset).trim());
            byteBufferWrap.get(bArr2, 0, 4);
            eVar.i(t3.f.b(bArr2));
            if (bArr.length >= 166) {
                byteBufferWrap.get(bArr2, 0, 16);
                byteBufferWrap.get(bArr2, 0, 24);
                byteBufferWrap.get(bArr2, 0, 24);
                byteBufferWrap.get(bArr2, 0, 2);
                eVar.d(t3.f.b(bArr2));
                t3.h.a("setMtu() " + t3.f.g(bArr2[0]) + SearchAddress.SEPARATOR + t3.f.g(bArr2[1]));
            }
            t3.h.a("parseHandShakeOuter() " + eVar);
        } else {
            t3.h.b("parseHandShakeOuter error ! data = " + Arrays.toString(bArr));
        }
        return eVar;
    }

    public static Map f(byte[] bArr) {
        t3.h.a("parseNaviHud  data = " + Arrays.toString(bArr));
        HashMap map = new HashMap();
        if (bArr.length < 3) {
            if (bArr.length == 1) {
                map.put("hudOpened", Integer.valueOf(t3.f.b(new byte[]{bArr[0], 0, 0, 0})));
                map.put("maxNaviIcon", 53);
            } else {
                map.put("hudOpened", 1);
                map.put("maxNaviIcon", -1);
            }
            map.put("function", 0);
            return map;
        }
        byte[] bArr2 = {bArr[0], 0, 0, 0};
        byte[] bArr3 = {bArr[1], bArr[2], 0, 0};
        map.put("hudOpened", Integer.valueOf(t3.f.b(bArr2)));
        map.put("maxNaviIcon", Integer.valueOf(t3.f.b(bArr3)));
        if (bArr.length > 4) {
            map.put("function", Integer.valueOf(t3.f.b(new byte[]{bArr[3], bArr[4], 0, 0})));
        } else {
            map.put("function", 0);
        }
        return map;
    }
}
