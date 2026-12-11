package p000;

import android.os.SystemClock;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import kotlin.AbstractC2425a;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vi1 implements il1 {
    public static final C2920a Companion = new C2920a(null);

    /* JADX INFO: renamed from: a */
    public final jl1 f17711a;

    /* JADX INFO: renamed from: b */
    public final lo1 f17712b;

    /* JADX INFO: renamed from: c */
    public final g60 f17713c;

    /* JADX INFO: renamed from: d */
    public final mp1 f17714d;

    /* JADX INFO: renamed from: e */
    public final xl1 f17715e;

    /* JADX INFO: renamed from: f */
    public final fl1 f17716f;

    /* JADX INFO: renamed from: g */
    public volatile long f17717g;

    public vi1(jl1 jl1Var, lo1 lo1Var, g60 g60Var, mp1 mp1Var, xl1 xl1Var, fl1 fl1Var) {
        jl1Var.getClass();
        lo1Var.getClass();
        g60Var.getClass();
        mp1Var.getClass();
        xl1Var.getClass();
        fl1Var.getClass();
        this.f17711a = jl1Var;
        this.f17712b = lo1Var;
        this.f17713c = g60Var;
        this.f17714d = mp1Var;
        this.f17715e = xl1Var;
        this.f17716f = fl1Var;
    }

    /* JADX INFO: renamed from: a */
    public static final void m10685a(vi1 vi1Var, String str, URL url, JSONObject jSONObject, Map map) throws IOException {
        String strM11857g;
        vi1Var.getClass();
        String strM4367I0 = h10.m4367I0(map.entrySet(), null, null, null, null, 63);
        if (str == null) {
            str = "GET";
        }
        if (jSONObject != null) {
            z02.f20195a.getClass();
            strM11857g = z02.m11857g(jSONObject);
        } else {
            strM11857g = null;
        }
        StringBuilder sb = new StringBuilder("HttpClient: Request Sent = ");
        sb.append(str);
        sb.append(' ');
        sb.append(url);
        sb.append(" - Body: ");
        String strM7636l = n32.m7636l(sb, strM11857g, " - Headers: ", strM4367I0);
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, strM7636l, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX INFO: renamed from: b */
    public static final Object m10686b(vi1 vi1Var, String str, String str2, JSONObject jSONObject, int i, u63 u63Var, z80 z80Var) {
        yi1 yi1Var;
        bm3 bm3Var;
        vi1Var.getClass();
        if (z80Var instanceof yi1) {
            yi1Var = (yi1) z80Var;
            int i2 = yi1Var.f19703d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yi1Var.f19703d = i2 - Integer.MIN_VALUE;
            } else {
                yi1Var = new yi1(vi1Var, z80Var);
            }
        } else {
            yi1Var = new yi1(vi1Var, z80Var);
        }
        Object obj = yi1Var.f19701b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = yi1Var.f19703d;
        if (i3 == 0) {
            AbstractC2425a.m6890b(obj);
            bm3 bm3Var2 = new bm3();
            n54 n54VarM11260b = xd4.m11260b(new zi1(vi1Var, str, i, jSONObject, str2, u63Var, bm3Var2, null));
            yi1Var.f19700a = bm3Var2;
            yi1Var.f19703d = 1;
            if (n54VarM11260b.join(yi1Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            bm3Var = bm3Var2;
        } else {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bm3Var = yi1Var.f19700a;
            AbstractC2425a.m6890b(obj);
        }
        Object obj2 = bm3Var.f1638a;
        obj2.getClass();
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    /* JADX INFO: renamed from: c */
    public static final Integer m10687c(vi1 vi1Var, HttpURLConnection httpURLConnection) {
        int httpRetryAfterParseFailFallback;
        g60 g60Var = vi1Var.f17713c;
        String headerField = httpURLConnection.getHeaderField("Retry-After");
        Double d = null;
        if (headerField == null) {
            if (httpURLConnection.getResponseCode() == 429) {
                return Integer.valueOf(((e60) g60Var.m10556a()).getHttpRetryAfterParseFailFallback());
            }
            return null;
        }
        String strConcat = "HttpClient: Response Retry-After: ".concat(headerField);
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, strConcat, null);
        double maxRetryAfter = ((e60) g60Var.m10556a()).getMaxRetryAfter() / 1000;
        Double dM10333G0 = u74.m10333G0(o74.m7974G1(headerField).toString());
        if (dM10333G0 != null) {
            double dDoubleValue = dM10333G0.doubleValue();
            if (!Double.isInfinite(dDoubleValue) && !Double.isNaN(dDoubleValue) && dDoubleValue >= 0.0d) {
                d = dM10333G0;
            }
            if (d != null) {
                httpRetryAfterParseFailFallback = (int) Math.ceil(Math.min(d.doubleValue(), maxRetryAfter));
            } else {
                httpRetryAfterParseFailFallback = ((e60) g60Var.m10556a()).getHttpRetryAfterParseFailFallback();
            }
        } else {
            httpRetryAfterParseFailFallback = ((e60) g60Var.m10556a()).getHttpRetryAfterParseFailFallback();
        }
        return Integer.valueOf(httpRetryAfterParseFailFallback);
    }

    /* JADX INFO: renamed from: d */
    public final Object m10688d(String str, u63 u63Var, z80 z80Var) {
        return m10689e(str, null, null, ((e60) this.f17713c.m10556a()).getHttpGetTimeout(), u63Var, z80Var);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x010d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: e */
    public final Object m10689e(String str, String str2, JSONObject jSONObject, int i, u63 u63Var, z80 z80Var) {
        wi1 wi1Var;
        JSONObject jSONObject2;
        int i2;
        u63 u63Var2;
        vi1 vi1Var;
        vi1 vi1Var2;
        String str3;
        af4 af4Var;
        String str4;
        Object objM9063C;
        String str5 = str;
        String str6 = str2;
        if (z80Var instanceof wi1) {
            wi1Var = (wi1) z80Var;
            int i3 = wi1Var.f18371x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wi1Var.f18371x = i3 - Integer.MIN_VALUE;
            } else {
                wi1Var = new wi1(this, z80Var);
            }
        } else {
            wi1Var = new wi1(this, z80Var);
        }
        Object obj = wi1Var.f18369v;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i4 = wi1Var.f18371x;
        try {
            try {
                if (i4 != 0) {
                    if (i4 == 1) {
                        int i5 = wi1Var.f18368f;
                        u63 u63Var3 = wi1Var.f18367e;
                        JSONObject jSONObject3 = wi1Var.f18366d;
                        String str7 = wi1Var.f18365c;
                        String str8 = wi1Var.f18364b;
                        vi1Var2 = (vi1) wi1Var.f18363a;
                        AbstractC2425a.m6890b(obj);
                        i2 = i5;
                        jSONObject2 = jSONObject3;
                        str6 = str7;
                        u63Var2 = u63Var3;
                        str5 = str8;
                    } else {
                        if (i4 != 2) {
                            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        str4 = (String) wi1Var.f18363a;
                        try {
                            AbstractC2425a.m6890b(obj);
                            return obj;
                        } catch (af4 e) {
                            af4Var = e;
                        }
                    }
                    String strM7632h = n32.m7632h("HttpClient: Request timed out: ", str4);
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.INFO, strM7632h, af4Var);
                    return new kj1(0, null, af4Var, null, null, 24, null);
                }
                AbstractC2425a.m6890b(obj);
                if (str6 != null) {
                    Boolean consentRequired = ((e60) this.f17713c.m10556a()).getConsentRequired();
                    Boolean bool = Boolean.TRUE;
                    if (nz1.m7903b(consentRequired, bool) && !nz1.m7903b(((e60) this.f17713c.m10556a()).getConsentGiven(), bool)) {
                        qd2.m9189d(str6 + " `" + str5 + "` was called before the user provided privacy consent. Your application is set to require the user's privacy consent before the OneSignal SDK can be initialized. Please ensure the user has provided consent before calling this method. You can check the latest OneSignal consent status by calling OneSignal.privacyConsent");
                        return new kj1(0, null, null, null, null, 24, null);
                    }
                }
                long jElapsedRealtime = this.f17717g - SystemClock.elapsedRealtime();
                if (jElapsedRealtime > 0) {
                    wi1Var.f18363a = this;
                    wi1Var.f18364b = str5;
                    wi1Var.f18365c = str6;
                    jSONObject2 = jSONObject;
                    wi1Var.f18366d = jSONObject2;
                    u63Var2 = u63Var;
                    wi1Var.f18367e = u63Var2;
                    i2 = i;
                    wi1Var.f18368f = i2;
                    wi1Var.f18371x = 1;
                    if (t93.m9976k(jElapsedRealtime, wi1Var) != coroutine_suspended) {
                        vi1Var2 = this;
                    }
                } else {
                    jSONObject2 = jSONObject;
                    i2 = i;
                    u63Var2 = u63Var;
                    vi1Var = this;
                    str3 = str5;
                    String str9 = str6;
                    JSONObject jSONObject4 = jSONObject2;
                    u63 u63Var4 = u63Var2;
                    vi1Var.getClass();
                    xi1 xi1Var = new xi1(vi1Var, str3, str9, jSONObject4, i2, u63Var4, null);
                    wi1Var.f18363a = str3;
                    wi1Var.f18364b = null;
                    wi1Var.f18365c = null;
                    wi1Var.f18366d = null;
                    wi1Var.f18367e = null;
                    wi1Var.f18371x = 2;
                    objM9063C = q65.m9063C(i2 + 5000, xi1Var, wi1Var);
                    if (objM9063C != coroutine_suspended) {
                        return objM9063C;
                    }
                }
                return coroutine_suspended;
                vi1Var.getClass();
                xi1 xi1Var2 = new xi1(vi1Var, str3, str9, jSONObject4, i2, u63Var4, null);
                wi1Var.f18363a = str3;
                wi1Var.f18364b = null;
                wi1Var.f18365c = null;
                wi1Var.f18366d = null;
                wi1Var.f18367e = null;
                wi1Var.f18371x = 2;
                objM9063C = q65.m9063C(i2 + 5000, xi1Var2, wi1Var);
                if (objM9063C != coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objM9063C;
            } catch (af4 e2) {
                af4Var = e2;
                str4 = str3;
            }
            vi1Var = vi1Var2;
            str3 = str5;
            String str10 = str6;
            JSONObject jSONObject5 = jSONObject2;
            u63 u63Var5 = u63Var2;
        } catch (Throwable th) {
            return new kj1(0, null, th, null, null, 24, null);
        }
    }

    /* JADX INFO: renamed from: f */
    public final Object m10690f(String str, JSONObject jSONObject, u63 u63Var, z80 z80Var) {
        return m10689e(str, "PATCH", jSONObject, ((e60) this.f17713c.m10556a()).getHttpTimeout(), u63Var, z80Var);
    }

    /* JADX INFO: renamed from: g */
    public final Object m10691g(String str, JSONObject jSONObject, u63 u63Var, z80 z80Var) {
        return m10689e(str, HlsMediaPlaylist.Interstitial.CUE_TRIGGER_POST, jSONObject, ((e60) this.f17713c.m10556a()).getHttpTimeout(), u63Var, z80Var);
    }

    /* JADX INFO: renamed from: vi1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2920a {
        public /* synthetic */ C2920a(si0 si0Var) {
            this();
        }

        private C2920a() {
        }
    }
}
