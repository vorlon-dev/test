package p000;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import io.flutter.plugins.firebase.auth.Constants;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l11 implements m11 {

    /* JADX INFO: renamed from: m */
    public static final Object f9590m = new Object();

    /* JADX INFO: renamed from: a */
    public final C0618a f9591a;

    /* JADX INFO: renamed from: b */
    public final j11 f9592b;

    /* JADX INFO: renamed from: c */
    public final bm0 f9593c;

    /* JADX INFO: renamed from: d */
    public final fq4 f9594d;

    /* JADX INFO: renamed from: e */
    public final x52 f9595e;

    /* JADX INFO: renamed from: f */
    public final ok3 f9596f;

    /* JADX INFO: renamed from: g */
    public final Object f9597g;

    /* JADX INFO: renamed from: h */
    public final ExecutorService f9598h;

    /* JADX INFO: renamed from: i */
    public final uw3 f9599i;

    /* JADX INFO: renamed from: j */
    public String f9600j;

    /* JADX INFO: renamed from: k */
    public final HashSet f9601k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f9602l;

    static {
        new AtomicInteger(1);
    }

    public l11(C0618a c0618a, uh3 uh3Var, ExecutorService executorService, uw3 uw3Var) {
        c0618a.m2200a();
        j11 j11Var = new j11(c0618a.f2641a, uh3Var);
        bm0 bm0Var = new bm0(c0618a);
        if (jc4.f8340y == null) {
            jc4.f8340y = new jc4(29);
        }
        jc4 jc4Var = jc4.f8340y;
        if (fq4.f5333c == null) {
            fq4.f5333c = new fq4(jc4Var);
        }
        fq4 fq4Var = fq4.f5333c;
        x52 x52Var = new x52(new g50(c0618a, 2));
        ok3 ok3Var = new ok3();
        this.f9597g = new Object();
        this.f9601k = new HashSet();
        this.f9602l = new ArrayList();
        this.f9591a = c0618a;
        this.f9592b = j11Var;
        this.f9593c = bm0Var;
        this.f9594d = fq4Var;
        this.f9595e = x52Var;
        this.f9596f = ok3Var;
        this.f9598h = executorService;
        this.f9599i = uw3Var;
    }

    /* JADX INFO: renamed from: d */
    public static l11 m7025d(C0618a c0618a) {
        lh0.m7222e("Null is not a valid value of FirebaseApp.", c0618a != null);
        return (l11) c0618a.m2202c(m11.class);
    }

    /* JADX INFO: renamed from: a */
    public final void m7026a() {
        C2838tl c2838tlM1564t;
        int i;
        synchronized (f9590m) {
            try {
                C0618a c0618a = this.f9591a;
                c0618a.m2200a();
                kx4 kx4VarM6977i = kx4.m6977i(c0618a.f2641a);
                try {
                    c2838tlM1564t = this.f9593c.m1564t();
                    int i2 = c2838tlM1564t.f16242b;
                    i = 2;
                    boolean z = true;
                    if (i2 != 2 && i2 != 1) {
                        z = false;
                    }
                    if (z) {
                        String strM7031g = m7031g(c2838tlM1564t);
                        bm0 bm0Var = this.f9593c;
                        C2797sl c2797slM10070a = c2838tlM1564t.m10070a();
                        c2797slM10070a.f15513a = strM7031g;
                        c2797slM10070a.f15514b = 3;
                        c2838tlM1564t = c2797slM10070a.m9858a();
                        bm0Var.m1561q(c2838tlM1564t);
                    }
                    if (kx4VarM6977i != null) {
                        kx4VarM6977i.m7000u();
                    }
                } catch (Throwable th) {
                    if (kx4VarM6977i != null) {
                        kx4VarM6977i.m7000u();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m7034j(c2838tlM1564t);
        this.f9599i.execute(new k11(this, i));
    }

    /* JADX INFO: renamed from: b */
    public final C2838tl m7027b(C2838tl c2838tl) throws n11 {
        int i;
        C1320dm c1320dm;
        C1320dm c1320dmM6220f;
        j11 j11Var = this.f9592b;
        C0618a c0618a = this.f9591a;
        c0618a.m2200a();
        String str = c0618a.f2643c.f18660a;
        String str2 = c2838tl.f16241a;
        C0618a c0618a2 = this.f9591a;
        c0618a2.m2200a();
        String str3 = c0618a2.f2643c.f18667h;
        String str4 = c2838tl.f16244d;
        C0496bw c0496bw = j11Var.f8107c;
        if (!c0496bw.m1662a()) {
            throw new n11("Firebase Installations Service is unavailable. Please try again later.", 2);
        }
        URL urlM6216a = j11.m6216a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        int i2 = 0;
        while (true) {
            if (i2 > 1) {
                throw new n11("Firebase Installations Service is unavailable. Please try again later.", 2);
            }
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionM6224c = j11Var.m6224c(urlM6216a, str);
            try {
                try {
                    httpURLConnectionM6224c.setRequestMethod(HlsMediaPlaylist.Interstitial.CUE_TRIGGER_POST);
                    httpURLConnectionM6224c.addRequestProperty(RtspHeaders.AUTHORIZATION, "FIS_v2 " + str4);
                    httpURLConnectionM6224c.setDoOutput(true);
                    j11.m6222h(httpURLConnectionM6224c);
                    int responseCode = httpURLConnectionM6224c.getResponseCode();
                    c0496bw.m1663b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        c1320dmM6220f = j11.m6220f(httpURLConnectionM6224c);
                        httpURLConnectionM6224c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    j11.m6217b(httpURLConnectionM6224c, null, str, str3);
                    i = i2;
                    try {
                        if (responseCode == 401 || responseCode == 404) {
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            c1320dm = new C1320dm(null, 0L, 3);
                        } else {
                            if (responseCode == 429) {
                                throw new n11("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", 3);
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                if (((byte) (0 | 1)) != 1) {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                                c1320dm = new C1320dm(null, 0L, 2);
                            }
                            httpURLConnectionM6224c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            i2 = i + 1;
                        }
                        httpURLConnectionM6224c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        c1320dmM6220f = c1320dm;
                        break;
                    } catch (IOException | AssertionError unused) {
                    }
                } catch (Throwable th) {
                    httpURLConnectionM6224c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused2) {
                i = i2;
            }
        }
        int iM1357C = ba0.m1357C(c1320dmM6220f.f3801c);
        if (iM1357C == 0) {
            String str5 = c1320dmM6220f.f3799a;
            long j = c1320dmM6220f.f3800b;
            this.f9594d.f5334a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            C2797sl c2797slM10070a = c2838tl.m10070a();
            c2797slM10070a.f15515c = str5;
            c2797slM10070a.f15517e = j;
            byte b = (byte) (c2797slM10070a.f15520h | 1);
            c2797slM10070a.f15518f = jCurrentTimeMillis;
            c2797slM10070a.f15520h = (byte) (b | 2);
            return c2797slM10070a.m9858a();
        }
        if (iM1357C == 1) {
            C2797sl c2797slM10070a2 = c2838tl.m10070a();
            c2797slM10070a2.f15519g = "BAD CONFIG";
            c2797slM10070a2.f15514b = 5;
            return c2797slM10070a2.m9858a();
        }
        if (iM1357C != 2) {
            throw new n11("Firebase Installations Service is unavailable. Please try again later.", 2);
        }
        synchronized (this) {
            this.f9600j = null;
        }
        C2797sl c2797slM10070a3 = c2838tl.m10070a();
        c2797slM10070a3.f15514b = 2;
        return c2797slM10070a3.m9858a();
    }

    /* JADX INFO: renamed from: c */
    public final Task m7028c() {
        String str;
        m7030f();
        synchronized (this) {
            str = this.f9600j;
        }
        if (str != null) {
            return Tasks.forResult(str);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        qb1 qb1Var = new qb1(taskCompletionSource);
        synchronized (this.f9597g) {
            this.f9602l.add(qb1Var);
        }
        Task task = taskCompletionSource.getTask();
        this.f9598h.execute(new k11(this, 0));
        return task;
    }

    /* JADX INFO: renamed from: e */
    public final Task m7029e() {
        m7030f();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ob1 ob1Var = new ob1(this.f9594d, taskCompletionSource);
        synchronized (this.f9597g) {
            this.f9602l.add(ob1Var);
        }
        Task task = taskCompletionSource.getTask();
        this.f9598h.execute(new k11(this, 1));
        return task;
    }

    /* JADX INFO: renamed from: f */
    public final void m7030f() {
        C0618a c0618a = this.f9591a;
        c0618a.m2200a();
        lh0.m7226i(c0618a.f2643c.f18661b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c0618a.m2200a();
        lh0.m7226i(c0618a.f2643c.f18667h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c0618a.m2200a();
        lh0.m7226i(c0618a.f2643c.f18660a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c0618a.m2200a();
        String str = c0618a.f2643c.f18661b;
        Pattern pattern = fq4.f5332b;
        lh0.m7222e("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(ServerSentEventKt.COLON));
        c0618a.m2200a();
        lh0.m7222e("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", fq4.f5332b.matcher(c0618a.f2643c.f18660a).matches());
    }

    /* JADX INFO: renamed from: g */
    public final String m7031g(C2838tl c2838tl) {
        PublicKey publicKeyGeneratePublic;
        C0618a c0618a = this.f9591a;
        boolean zEquals = c0618a.getName().equals("CHIME_ANDROID_SDK");
        ok3 ok3Var = this.f9596f;
        if ((!zEquals && !"[DEFAULT]".equals(c0618a.getName())) || c2838tl.f16242b != 1) {
            ok3Var.getClass();
            return ok3.m8161a();
        }
        c12 c12Var = ((sq1) this.f9595e.get()).f15637a;
        String strEncodeToString = null;
        String str = (String) c12Var.m1768b(sq1.f15635d, null);
        if (str != null) {
            strEncodeToString = str;
        } else {
            String str2 = (String) c12Var.m1768b(sq1.f15634c, null);
            if (str2 != null) {
                try {
                    publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 8)));
                } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
                    Log.w("ContentValues", "Invalid key stored " + e);
                    publicKeyGeneratePublic = null;
                }
                if (publicKeyGeneratePublic != null) {
                    try {
                        byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKeyGeneratePublic.getEncoded());
                        bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
                        strEncodeToString = Base64.encodeToString(bArrDigest, 0, 8, 11);
                    } catch (NoSuchAlgorithmException unused) {
                        Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(strEncodeToString)) {
            return strEncodeToString;
        }
        ok3Var.getClass();
        return ok3.m8161a();
    }

    /* JADX INFO: renamed from: h */
    public final C2838tl m7032h(C2838tl c2838tl) throws n11 {
        C2370jl c2370jlM6219e;
        String str = c2838tl.f16241a;
        String string = null;
        if (str != null && str.length() == 11) {
            sq1 sq1Var = (sq1) this.f9595e.get();
            sq1Var.getClass();
            for (String str2 : sq1.f15636e) {
                String str3 = (String) sq1Var.f15637a.m1768b(new xe3(n32.m7634j("|T|", sq1Var.f15638b, "|", str2)), null);
                if (str3 != null && !str3.isEmpty()) {
                    if (!str3.startsWith("{")) {
                        string = str3;
                        break;
                    }
                    try {
                        string = new JSONObject(str3).getString(Constants.TOKEN);
                        break;
                    } catch (JSONException unused) {
                        break;
                    }
                }
            }
        }
        C0618a c0618a = this.f9591a;
        c0618a.m2200a();
        String str4 = c0618a.f2643c.f18660a;
        c0618a.m2200a();
        String str5 = c0618a.f2643c.f18667h;
        c0618a.m2200a();
        String str6 = c0618a.f2643c.f18661b;
        j11 j11Var = this.f9592b;
        C0496bw c0496bw = j11Var.f8107c;
        if (!c0496bw.m1662a()) {
            throw new n11("Firebase Installations Service is unavailable. Please try again later.", 2);
        }
        URL urlM6216a = j11.m6216a("projects/" + str5 + "/installations");
        int i = 0;
        while (true) {
            if (i > 1) {
                throw new n11("Firebase Installations Service is unavailable. Please try again later.", 2);
            }
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionM6224c = j11Var.m6224c(urlM6216a, str4);
            try {
                try {
                    httpURLConnectionM6224c.setRequestMethod(HlsMediaPlaylist.Interstitial.CUE_TRIGGER_POST);
                    httpURLConnectionM6224c.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionM6224c.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    j11.m6221g(httpURLConnectionM6224c, str, str6);
                    int responseCode = httpURLConnectionM6224c.getResponseCode();
                    c0496bw.m1663b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        c2370jlM6219e = j11.m6219e(httpURLConnectionM6224c);
                        httpURLConnectionM6224c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    j11.m6217b(httpURLConnectionM6224c, str6, str4, str5);
                    if (responseCode == 429) {
                        throw new n11("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", 3);
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        C2370jl c2370jl = new C2370jl(null, null, null, null, 2);
                        httpURLConnectionM6224c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        c2370jlM6219e = c2370jl;
                        break;
                    }
                    httpURLConnectionM6224c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i++;
                } catch (Throwable th) {
                    httpURLConnectionM6224c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused2) {
            }
        }
        int iM1357C = ba0.m1357C(c2370jlM6219e.f8545e);
        if (iM1357C != 0) {
            if (iM1357C != 1) {
                throw new n11("Firebase Installations Service is unavailable. Please try again later.", 2);
            }
            C2797sl c2797slM10070a = c2838tl.m10070a();
            c2797slM10070a.f15519g = "BAD CONFIG";
            c2797slM10070a.f15514b = 5;
            return c2797slM10070a.m9858a();
        }
        String str7 = c2370jlM6219e.f8542b;
        String str8 = c2370jlM6219e.f8543c;
        this.f9594d.f5334a.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        C1320dm c1320dm = c2370jlM6219e.f8544d;
        String str9 = c1320dm.f3799a;
        long j = c1320dm.f3800b;
        C2797sl c2797slM10070a2 = c2838tl.m10070a();
        c2797slM10070a2.f15513a = str7;
        c2797slM10070a2.f15514b = 4;
        c2797slM10070a2.f15515c = str9;
        c2797slM10070a2.f15516d = str8;
        c2797slM10070a2.f15517e = j;
        byte b = (byte) (c2797slM10070a2.f15520h | 1);
        c2797slM10070a2.f15518f = jCurrentTimeMillis;
        c2797slM10070a2.f15520h = (byte) (b | 2);
        return c2797slM10070a2.m9858a();
    }

    /* JADX INFO: renamed from: i */
    public final void m7033i(Exception exc) {
        synchronized (this.f9597g) {
            try {
                Iterator it = this.f9602l.iterator();
                while (it.hasNext()) {
                    if (((g64) it.next()).mo4057a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m7034j(C2838tl c2838tl) {
        synchronized (this.f9597g) {
            try {
                Iterator it = this.f9602l.iterator();
                while (it.hasNext()) {
                    if (((g64) it.next()).mo4058b(c2838tl)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
