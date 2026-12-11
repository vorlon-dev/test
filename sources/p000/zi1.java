package p000;

import android.net.TrafficStats;
import android.os.Build;
import android.os.SystemClock;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zi1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ bm3 f20550A;

    /* JADX INFO: renamed from: a */
    public int f20551a;

    /* JADX INFO: renamed from: b */
    public HttpURLConnection f20552b;

    /* JADX INFO: renamed from: c */
    public HttpURLConnection f20553c;

    /* JADX INFO: renamed from: d */
    public String f20554d;

    /* JADX INFO: renamed from: e */
    public int f20555e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ vi1 f20556f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ String f20557v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ int f20558w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ JSONObject f20559x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ String f20560y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ u63 f20561z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi1(vi1 vi1Var, String str, int i, JSONObject jSONObject, String str2, u63 u63Var, bm3 bm3Var, Continuation<? super zi1> continuation) {
        super(1, continuation);
        this.f20556f = vi1Var;
        this.f20557v = str;
        this.f20558w = i;
        this.f20559x = jSONObject;
        this.f20560y = str2;
        this.f20561z = u63Var;
        this.f20550A = bm3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new zi1(this.f20556f, this.f20557v, this.f20558w, this.f20559x, this.f20560y, this.f20561z, this.f20550A, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((zi1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0420 A[Catch: all -> 0x0440, TryCatch #0 {all -> 0x0440, blocks: (B:142:0x041c, B:144:0x0420, B:147:0x0425, B:151:0x0456, B:150:0x0442), top: B:160:0x041c }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0442 A[Catch: all -> 0x0440, TryCatch #0 {all -> 0x0440, blocks: (B:142:0x041c, B:144:0x0420, B:147:0x0425, B:151:0x0456, B:150:0x0442), top: B:160:0x041c }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0468 A[DONT_GENERATE] */
    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        int i;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnectionM3418a;
        Object obj2;
        String str;
        int i2;
        HttpURLConnection httpURLConnection2;
        Integer numM10606T0;
        String headerField;
        String str2;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = this.f20555e;
        if (i3 == 0) {
            AbstractC2425a.m6890b(obj);
            if (Build.VERSION.SDK_INT >= 26) {
                TrafficStats.setThreadStatsTag(10000);
            }
            try {
                httpURLConnectionM3418a = ((ej1) this.f20556f.f17711a).m3418a(this.f20557v);
                try {
                    httpURLConnectionM3418a.setUseCaches(false);
                    httpURLConnectionM3418a.setConnectTimeout(this.f20558w);
                    httpURLConnectionM3418a.setReadTimeout(this.f20558w);
                    httpURLConnectionM3418a.setRequestProperty("SDK-Version", cj1.f2299a);
                    if (p53.f13168a != null && p53.f13169b != null) {
                        httpURLConnectionM3418a.setRequestProperty("SDK-Wrapper", "onesignal/" + p53.f13168a + '/' + p53.f13169b);
                    }
                    httpURLConnectionM3418a.setRequestProperty(RtspHeaders.ACCEPT, "application/vnd.onesignal.v1+json");
                    String pushSubscriptionId = ((e60) this.f20556f.f17713c.m10556a()).getPushSubscriptionId();
                    if (pushSubscriptionId != null && pushSubscriptionId.length() > 0) {
                        httpURLConnectionM3418a.setRequestProperty("OneSignal-Subscription-Id", pushSubscriptionId);
                    }
                    xl1 xl1Var = this.f20556f.f17715e;
                    this.f20552b = httpURLConnectionM3418a;
                    this.f20553c = httpURLConnectionM3418a;
                    this.f20554d = "OneSignal-Install-Id";
                    this.f20551a = -1;
                    this.f20555e = 1;
                    Object value = ((lx1) xl1Var).f10240b.getValue();
                    value.getClass();
                    obj2 = (UUID) value;
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = "OneSignal-Install-Id";
                    i2 = -1;
                    httpURLConnection2 = httpURLConnectionM3418a;
                } catch (Throwable th2) {
                    th = th2;
                    i = -1;
                    httpURLConnection = httpURLConnectionM3418a;
                    th = th;
                    if (th instanceof ConnectException) {
                        String strConcat = "HttpClient: Could not send last request, device is offline. Throwable: ".concat(th.getClass().getName());
                        qd2 qd2Var = qd2.f14085a;
                        qd2.m9188c(gc2.INFO, strConcat, null);
                    } else {
                        String strConcat2 = "HttpClient: Could not send last request, device is offline. Throwable: ".concat(th.getClass().getName());
                        qd2 qd2Var2 = qd2.f14085a;
                        qd2.m9188c(gc2.INFO, strConcat2, null);
                    }
                    this.f20550A.f1638a = new kj1(i, null, th, null, null, 24, null);
                    return Unit.INSTANCE;
                }
            } catch (Throwable th3) {
                th = th3;
                i = -1;
                httpURLConnection = null;
                if (th instanceof ConnectException) {
                    String strConcat3 = "HttpClient: Could not send last request, device is offline. Throwable: ".concat(th.getClass().getName());
                    qd2 qd2Var3 = qd2.f14085a;
                    qd2.m9188c(gc2.INFO, strConcat3, null);
                } else {
                    String strConcat4 = "HttpClient: Could not send last request, device is offline. Throwable: ".concat(th.getClass().getName());
                    qd2 qd2Var4 = qd2.f14085a;
                    qd2.m9188c(gc2.INFO, strConcat4, null);
                }
                this.f20550A.f1638a = new kj1(i, null, th, null, null, 24, null);
            }
        } else {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.f20551a;
            str = this.f20554d;
            httpURLConnection2 = this.f20553c;
            httpURLConnectionM3418a = this.f20552b;
            try {
                AbstractC2425a.m6890b(obj);
                obj2 = obj;
            } catch (Throwable th4) {
                th = th4;
                i = i2;
                httpURLConnection = httpURLConnectionM3418a;
                th = th;
                try {
                    if (th instanceof ConnectException) {
                        String strConcat5 = "HttpClient: Could not send last request, device is offline. Throwable: ".concat(th.getClass().getName());
                        qd2 qd2Var5 = qd2.f14085a;
                        qd2.m9188c(gc2.INFO, strConcat5, null);
                    } else {
                        String strConcat6 = "HttpClient: Could not send last request, device is offline. Throwable: ".concat(th.getClass().getName());
                        qd2 qd2Var6 = qd2.f14085a;
                        qd2.m9188c(gc2.INFO, strConcat6, null);
                    }
                    this.f20550A.f1638a = new kj1(i, null, th, null, null, 24, null);
                    return Unit.INSTANCE;
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        }
        httpURLConnection2.setRequestProperty(str, ((UUID) obj2).toString());
        String strM12093a = ((zx0) this.f20556f.f17716f).m12093a();
        if (strM12093a.length() > 0) {
            try {
                httpURLConnectionM3418a.setRequestProperty("OneSignal-Fid-Env", strM12093a);
            } catch (IllegalArgumentException unused) {
            }
        }
        if (this.f20559x != null) {
            httpURLConnectionM3418a.setDoInput(true);
        }
        if (this.f20560y != null) {
            httpURLConnectionM3418a.setRequestProperty(RtspHeaders.CONTENT_TYPE, "application/json; charset=UTF-8");
            httpURLConnectionM3418a.setRequestMethod(this.f20560y);
            httpURLConnectionM3418a.setDoOutput(true);
        }
        u63 u63Var = this.f20561z;
        if ((u63Var != null ? u63Var.f16790a : null) != null) {
            String strM6409N = jd1.m6409N("PREFS_OS_ETAG_PREFIX_" + this.f20561z.f16790a, this.f20556f.f17712b);
            if (strM6409N != null) {
                httpURLConnectionM3418a.setRequestProperty("If-None-Match", strM6409N);
                String strConcat7 = "HttpClient: Adding header if-none-match: ".concat(strM6409N);
                qd2 qd2Var7 = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, strConcat7, null);
            }
        }
        u63 u63Var2 = this.f20561z;
        if ((u63Var2 != null ? u63Var2.f16791b : null) != null) {
            httpURLConnectionM3418a.setRequestProperty("OneSignal-RYW-Token", u63Var2.f16791b.toString());
        }
        u63 u63Var3 = this.f20561z;
        if ((u63Var3 != null ? u63Var3.f16792c : null) != null) {
            httpURLConnectionM3418a.setRequestProperty("Onesignal-Retry-Count", u63Var3.f16792c.toString());
        }
        u63 u63Var4 = this.f20561z;
        if ((u63Var4 != null ? u63Var4.f16793d : null) != null) {
            httpURLConnectionM3418a.setRequestProperty("OneSignal-Session-Duration", u63Var4.f16793d.toString());
        }
        u63 u63Var5 = this.f20561z;
        if ((u63Var5 != null ? u63Var5.f16794e : null) != null) {
            httpURLConnectionM3418a.setRequestProperty(RtspHeaders.AUTHORIZATION, "Bearer " + this.f20561z.f16794e);
        }
        vi1 vi1Var = this.f20556f;
        String requestMethod = httpURLConnectionM3418a.getRequestMethod();
        URL url = httpURLConnectionM3418a.getURL();
        url.getClass();
        JSONObject jSONObject = this.f20559x;
        Map<String, List<String>> requestProperties = httpURLConnectionM3418a.getRequestProperties();
        requestProperties.getClass();
        vi1.m10685a(vi1Var, requestMethod, url, jSONObject, requestProperties);
        JSONObject jSONObject2 = this.f20559x;
        if (jSONObject2 != null) {
            z02.f20195a.getClass();
            String strM11857g = z02.m11857g(jSONObject2);
            Charset charsetForName = Charset.forName("UTF-8");
            charsetForName.getClass();
            byte[] bytes = strM11857g.getBytes(charsetForName);
            bytes.getClass();
            httpURLConnectionM3418a.setFixedLengthStreamingMode(bytes.length);
            httpURLConnectionM3418a.getOutputStream().write(bytes);
        }
        int responseCode = httpURLConnectionM3418a.getResponseCode();
        try {
            Integer numM10687c = vi1.m10687c(this.f20556f, httpURLConnectionM3418a);
            this.f20556f.getClass();
            String headerField2 = httpURLConnectionM3418a.getHeaderField("OneSignal-Retry-Limit");
            if (headerField2 != null) {
                qd2.m9188c(gc2.DEBUG, "HttpClient: Response OneSignal-Retry-Limit: ".concat(headerField2), null);
                numM10606T0 = v74.m10606T0(headerField2);
            } else {
                numM10606T0 = null;
            }
            long jMin = Math.min(TimeUnit.SECONDS.toMillis(numM10687c != null ? numM10687c.intValue() : 0), ((e60) this.f20556f.f17713c.m10556a()).getMaxRetryAfter());
            mp1 mp1Var = this.f20556f.f17714d;
            long jElapsedRealtime = SystemClock.elapsedRealtime() + jMin;
            if (jElapsedRealtime > this.f20556f.f17717g) {
                this.f20556f.f17717g = jElapsedRealtime;
            }
            String str3 = "GET";
            if (responseCode != 304) {
                switch (responseCode) {
                    case 200:
                    case 201:
                    case 202:
                        Scanner scanner = new Scanner(httpURLConnectionM3418a.getInputStream(), "UTF-8");
                        String next = scanner.useDelimiter("\\A").hasNext() ? scanner.next() : "";
                        scanner.close();
                        StringBuilder sb = new StringBuilder("HttpClient: Got Response = ");
                        String str4 = this.f20560y;
                        if (str4 == null) {
                            str4 = "GET";
                        }
                        sb.append(str4);
                        sb.append(' ');
                        sb.append(httpURLConnectionM3418a.getURL());
                        sb.append(" - STATUS: ");
                        sb.append(responseCode);
                        sb.append(" - Body: ");
                        sb.append(next);
                        String string = sb.toString();
                        gc2 gc2Var = gc2.DEBUG;
                        qd2.m9188c(gc2Var, string, null);
                        u63 u63Var6 = this.f20561z;
                        if ((u63Var6 != null ? u63Var6.f16790a : null) != null && (headerField = httpURLConnectionM3418a.getHeaderField("etag")) != null) {
                            qd2.m9188c(gc2Var, "HttpClient: Got Response = Response has etag of " + headerField + " so caching the response.", null);
                            ((jf3) this.f20556f.f17712b).m6472c("OneSignal", "PREFS_OS_ETAG_PREFIX_" + this.f20561z.f16790a, headerField);
                            ((jf3) this.f20556f.f17712b).m6472c("OneSignal", "PREFS_OS_HTTP_CACHE_PREFIX_" + this.f20561z.f16790a, next);
                        }
                        this.f20550A.f1638a = new kj1(responseCode, next, null, numM10687c, numM10606T0, 4, null);
                        break;
                    default:
                        StringBuilder sb2 = new StringBuilder("HttpClient: Got Response = ");
                        String str5 = this.f20560y;
                        if (str5 != null) {
                            str3 = str5;
                        }
                        sb2.append(str3);
                        sb2.append(' ');
                        sb2.append(httpURLConnectionM3418a.getURL());
                        sb2.append(" - FAILED STATUS: ");
                        sb2.append(responseCode);
                        qd2.m9188c(gc2.DEBUG, sb2.toString(), null);
                        InputStream errorStream = httpURLConnectionM3418a.getErrorStream();
                        if (errorStream == null) {
                            errorStream = httpURLConnectionM3418a.getInputStream();
                        }
                        if (errorStream != null) {
                            Scanner scanner2 = new Scanner(errorStream, "UTF-8");
                            String next2 = scanner2.useDelimiter("\\A").hasNext() ? scanner2.next() : "";
                            scanner2.close();
                            qd2.m9189d("HttpClient: Got Response = " + this.f20560y + " - STATUS: " + responseCode + " - Body: " + next2);
                            str2 = next2;
                        } else {
                            qd2.m9189d("HttpClient: Got Response = " + this.f20560y + " - STATUS: " + responseCode + " - No response body!");
                            str2 = null;
                        }
                        this.f20550A.f1638a = new kj1(responseCode, str2, null, numM10687c, numM10606T0, 4, null);
                        break;
                }
            } else {
                lo1 lo1Var = this.f20556f.f17712b;
                StringBuilder sb3 = new StringBuilder("PREFS_OS_HTTP_CACHE_PREFIX_");
                u63 u63Var7 = this.f20561z;
                sb3.append(u63Var7 != null ? u63Var7.f16790a : null);
                String strM6409N2 = jd1.m6409N(sb3.toString(), lo1Var);
                StringBuilder sb4 = new StringBuilder("HttpClient: Got Response = ");
                String str6 = this.f20560y;
                sb4.append(str6 == null ? "GET" : str6);
                sb4.append(' ');
                sb4.append(httpURLConnectionM3418a.getURL());
                sb4.append(" - Using Cached response due to 304: ");
                sb4.append(strM6409N2);
                qd2.m9188c(gc2.DEBUG, sb4.toString(), null);
                this.f20550A.f1638a = new kj1(responseCode, strM6409N2, null, numM10687c, numM10606T0, 4, null);
            }
            httpURLConnectionM3418a.disconnect();
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = httpURLConnectionM3418a;
            i = responseCode;
            th = th;
            if ((th instanceof ConnectException) || (th instanceof UnknownHostException)) {
                String strConcat8 = "HttpClient: Could not send last request, device is offline. Throwable: ".concat(th.getClass().getName());
                qd2 qd2Var8 = qd2.f14085a;
                qd2.m9188c(gc2.INFO, strConcat8, null);
            } else {
                String str7 = "HttpClient: " + this.f20560y + " Error thrown from network stack. ";
                qd2 qd2Var9 = qd2.f14085a;
                qd2.m9188c(gc2.WARN, str7, th);
            }
            this.f20550A.f1638a = new kj1(i, null, th, null, null, 24, null);
        }
        return Unit.INSTANCE;
    }
}
