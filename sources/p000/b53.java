package p000;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class b53 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ec2 f1332a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ a53 f1333b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b53(ec2 ec2Var, a53 a53Var, Continuation<? super b53> continuation) {
        super(2, continuation);
        this.f1332a = ec2Var;
        this.f1333b = a53Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new b53(this.f1332a, this.f1333b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((b53) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        String str;
        a53 a53Var = this.f1333b;
        ec2 ec2Var = this.f1332a;
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        HttpURLConnection httpURLConnection = null;
        try {
            String str2 = ec2Var.f4247a;
            String str3 = ec2Var.f4247a;
            String str4 = ec2Var.f4249c;
            byte[] bArr = ec2Var.f4250d;
            URLConnection uRLConnectionOpenConnection = new URL(str2).openConnection();
            uRLConnectionOpenConnection.getClass();
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection2.setRequestMethod(HlsMediaPlaylist.Interstitial.CUE_TRIGGER_POST);
            httpURLConnection2.setConnectTimeout(10000);
            httpURLConnection2.setReadTimeout(10000);
            httpURLConnection2.setDoOutput(true);
            httpURLConnection2.setRequestProperty(RtspHeaders.CONTENT_TYPE, str4);
            for (Map.Entry entry : ec2Var.f4248b.entrySet()) {
                httpURLConnection2.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            try {
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                try {
                    outputStream.write(bArr);
                    Unit unit = Unit.INSTANCE;
                    outputStream.close();
                    int responseCode = httpURLConnection2.getResponseCode();
                    boolean z = 200 <= responseCode && responseCode < 300;
                    if (!z) {
                        InputStream errorStream = httpURLConnection2.getErrorStream();
                        if (errorStream != null) {
                            try {
                                str = new String(w95.m10957s(errorStream), C2542my.f10865b);
                                errorStream.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC3062yw.m11776e(errorStream, th);
                                    throw th2;
                                }
                            }
                        } else {
                            str = null;
                        }
                        if (((Boolean) a53Var.f93b.invoke()).booleanValue()) {
                            lm1 lm1Var = a53Var.f92a;
                            StringBuilder sb = new StringBuilder();
                            sb.append("OneSignalLogHttpSender: POST ");
                            sb.append(str3);
                            sb.append(" -> ");
                            sb.append(responseCode);
                            sb.append(" (ct=");
                            sb.append(str4);
                            sb.append(", ");
                            sb.append(bArr.length);
                            sb.append("B) body=");
                            sb.append(str != null ? o74.m7972E1(500, str) : null);
                            String string = sb.toString();
                            ((C2991x8) lm1Var).getClass();
                            qd2.m9189d(string);
                        }
                    } else if (((Boolean) a53Var.f93b.invoke()).booleanValue()) {
                        lm1 lm1Var2 = a53Var.f92a;
                        String str5 = "OneSignalLogHttpSender: POST " + str3 + " -> " + responseCode + " OK (" + bArr.length + "B)";
                        ((C2991x8) lm1Var2).getClass();
                        qd2 qd2Var = qd2.f14085a;
                        qd2.m9188c(gc2.DEBUG, str5, null);
                    }
                    fc2 fc2Var = new fc2(z, responseCode, null, 4, null);
                    httpURLConnection2.disconnect();
                    return fc2Var;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC3062yw.m11776e(outputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = httpURLConnection2;
                try {
                    if (((Boolean) a53Var.f93b.invoke()).booleanValue()) {
                        lm1 lm1Var3 = a53Var.f92a;
                        String str6 = "OneSignalLogHttpSender: POST " + ec2Var.f4247a + " failed: " + fm3.m3701a(th.getClass()).m3239f() + ": " + th.getMessage();
                        ((C2991x8) lm1Var3).getClass();
                        qd2.m9189d(str6);
                    }
                    return new fc2(false, -1, th.getMessage());
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
