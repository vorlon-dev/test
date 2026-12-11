package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class a42 {

    /* JADX INFO: renamed from: a */
    public final lo1 f71a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f72b;

    /* JADX INFO: renamed from: c */
    public boolean f73c;

    /* JADX INFO: renamed from: d */
    public final qt0 f74d;

    /* JADX INFO: renamed from: e */
    public final qt0 f75e;

    public a42(lo1 lo1Var) {
        lo1Var.getClass();
        this.f71a = lo1Var;
        this.f72b = new LinkedHashMap();
        this.f74d = new qt0();
        this.f75e = new qt0();
    }

    /* JADX INFO: renamed from: a */
    public final void m158a() {
        if (this.f73c) {
            return;
        }
        String strM6409N = jd1.m6409N("PREFS_OS_JWT_TOKENS", this.f71a);
        if (strM6409N != null) {
            try {
                JSONObject jSONObject = new JSONObject(strM6409N);
                Iterator<String> itKeys = jSONObject.keys();
                itKeys.getClass();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    LinkedHashMap linkedHashMap = this.f72b;
                    next.getClass();
                    String string = jSONObject.getString(next);
                    string.getClass();
                    linkedHashMap.put(next, string);
                }
            } catch (JSONException e) {
                qd2.m9189d("JwtTokenStore: failed to parse persisted tokens, starting fresh: " + e.getMessage());
            }
        }
        this.f73c = true;
    }

    /* JADX INFO: renamed from: b */
    public final String m159b(String str) {
        String str2;
        synchronized (this.f72b) {
            m158a();
            str2 = (String) this.f72b.get(str);
        }
        return str2;
    }

    /* JADX INFO: renamed from: c */
    public final void m160c(String str, String str2) {
        boolean zM7903b;
        if (str2 == null) {
            return;
        }
        synchronized (this.f72b) {
            m158a();
            zM7903b = nz1.m7903b(this.f72b.get(str), str2);
            this.f72b.put(str, str2);
            if (!zM7903b) {
                ((jf3) this.f71a).m6472c("OneSignal", "PREFS_OS_JWT_TOKENS", new JSONObject(jh2.m6514T(this.f72b)).toString());
            }
            Unit unit = Unit.INSTANCE;
        }
        if (zM7903b) {
            return;
        }
        this.f74d.m9398a(new z32(str));
    }
}
