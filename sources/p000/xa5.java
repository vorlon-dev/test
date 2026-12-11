package p000;

import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.sse.ServerSentEventKt;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xa5 extends AsyncTask {

    /* JADX INFO: renamed from: g */
    public static final zc2 f18851g = new zc2("FirebaseAuth", "GetAuthDomainTask");

    /* JADX INFO: renamed from: a */
    public final String f18852a;

    /* JADX INFO: renamed from: b */
    public final String f18853b;

    /* JADX INFO: renamed from: c */
    public final WeakReference f18854c;

    /* JADX INFO: renamed from: d */
    public final Uri.Builder f18855d;

    /* JADX INFO: renamed from: e */
    public final String f18856e;

    /* JADX INFO: renamed from: f */
    public final C0618a f18857f;

    public xa5(String str, String str2, Intent intent, C0618a c0618a, ab5 ab5Var) {
        lh0.m7225h(str);
        this.f18852a = str;
        this.f18857f = c0618a;
        lh0.m7225h(str2);
        lh0.m7228k(intent);
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        lh0.m7225h(stringExtra);
        Uri.Builder builderBuildUpon = Uri.parse(ab5Var.zza(stringExtra)).buildUpon();
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendPath("getProjectConfig").appendQueryParameter(Constants.KEY, stringExtra).appendQueryParameter("androidPackageName", str);
        lh0.m7228k(str2);
        builderAppendQueryParameter.appendQueryParameter("sha1Cert", str2);
        this.f18853b = builderBuildUpon.build().toString();
        this.f18854c = new WeakReference(ab5Var);
        this.f18855d = ab5Var.mo313b(intent, str, str2);
        this.f18856e = intent.getStringExtra("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN");
    }

    /* JADX INFO: renamed from: a */
    public static String m11225a(HttpURLConnection httpURLConnection) {
        try {
            if (httpURLConnection.getResponseCode() < 400) {
                return null;
            }
            InputStream errorStream = httpURLConnection.getErrorStream();
            return errorStream == null ? "WEB_INTERNAL_ERROR:Could not retrieve the authDomain for this project but did not receive an error response from the network request. Please try again." : pd6.m8848U(new String(m11227d(errorStream)));
        } catch (IOException e) {
            f18851g.m11954f("Error parsing error message from response body in getErrorMessageFromBody. ".concat(String.valueOf(e)), new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m11226c(String str) {
        try {
            String host = new URI("https://" + str).getHost();
            return host != null && (host.endsWith("firebaseapp.com") || host.endsWith("web.app"));
        } catch (URISyntaxException e) {
            f18851g.m11951c(n32.m7634j("Error parsing URL for auth domain check: ", str, ". ", e.getMessage()), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m11227d(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[128];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } finally {
            byteArrayOutputStream.close();
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onPostExecute(cb5 cb5Var) {
        String str;
        String str2;
        Uri.Builder builder;
        ab5 ab5Var = (ab5) this.f18854c.get();
        if (cb5Var != null) {
            str = cb5Var.f2161a;
            str2 = cb5Var.f2162b;
        } else {
            str = null;
            str2 = null;
        }
        if (ab5Var == null) {
            f18851g.m11951c("An error has occurred: the handler reference has returned null.", new Object[0]);
        } else if (TextUtils.isEmpty(str) || (builder = this.f18855d) == null) {
            ab5Var.mo312a(g36.m4036w(str2));
        } else {
            builder.authority(str);
            ab5Var.mo315d(builder.build(), this.f18852a, FirebaseAuth.getInstance(this.f18857f).f2676v);
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        String str = this.f18856e;
        zc2 zc2Var = f18851g;
        try {
            URL url = new URL(this.f18853b);
            ab5 ab5Var = (ab5) this.f18854c.get();
            HttpURLConnection httpURLConnectionMo314c = ab5Var.mo314c(url);
            httpURLConnectionMo314c.addRequestProperty(RtspHeaders.CONTENT_TYPE, "application/json; charset=UTF-8");
            httpURLConnectionMo314c.setConnectTimeout(10000);
            httpURLConnectionMo314c.setReadTimeout(ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS);
            new w92(ab5Var.zza(), this.f18857f, xc2.m11248l().m11254m()).m10905j(httpURLConnectionMo314c);
            int responseCode = httpURLConnectionMo314c.getResponseCode();
            if (responseCode != 200) {
                String strM11225a = m11225a(httpURLConnectionMo314c);
                zc2Var.m11951c("Error getting project config. Failed with " + strM11225a + ServerSentEventKt.SPACE + responseCode, new Object[0]);
                cb5 cb5Var = new cb5();
                cb5Var.f2162b = strM11225a;
                return cb5Var;
            }
            f55 f55Var = new f55(4);
            f55Var.zza(new String(m11227d(httpURLConnectionMo314c.getInputStream())));
            boolean zIsEmpty = TextUtils.isEmpty(str);
            ArrayList<String> arrayList = (ArrayList) f55Var.f4841b;
            if (!zIsEmpty) {
                if (arrayList.contains(str)) {
                    cb5 cb5Var2 = new cb5();
                    cb5Var2.f2161a = str;
                    return cb5Var2;
                }
                cb5 cb5Var3 = new cb5();
                cb5Var3.f2162b = "UNAUTHORIZED_DOMAIN";
                return cb5Var3;
            }
            for (String str2 : arrayList) {
                if (m11226c(str2)) {
                    cb5 cb5Var4 = new cb5();
                    cb5Var4.f2161a = str2;
                    return cb5Var4;
                }
            }
            return null;
        } catch (IOException e) {
            zc2Var.m11951c(n32.m7632h("IOException occurred: ", e.getMessage()), new Object[0]);
            return null;
        } catch (NullPointerException e2) {
            zc2Var.m11951c(n32.m7632h("Null pointer encountered: ", e2.getMessage()), new Object[0]);
            return null;
        } catch (z85 e3) {
            zc2Var.m11951c(n32.m7632h("ConversionException encountered: ", e3.getMessage()), new Object[0]);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onCancelled(Object obj) {
        onPostExecute(null);
    }
}
