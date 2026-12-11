package p000;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g55 implements Runnable {

    /* JADX INFO: renamed from: c */
    public static final zc2 f5646c = new zc2("RevokeAccessOperation", new String[0]);

    /* JADX INFO: renamed from: a */
    public final String f5647a;

    /* JADX INFO: renamed from: b */
    public final l64 f5648b;

    public g55(String str) {
        lh0.m7225h(str);
        this.f5647a = str;
        this.f5648b = new l64(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        zc2 zc2Var = f5646c;
        Status status = Status.f2421v;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f5647a).openConnection();
            httpURLConnection.setRequestProperty(RtspHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f2419e;
            } else {
                zc2Var.m11951c("Unable to revoke access!", new Object[0]);
            }
            zc2Var.m11949a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e) {
            zc2Var.m11951c("IOException when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]);
        } catch (Exception e2) {
            zc2Var.m11951c("Exception when revoking access: ".concat(String.valueOf(e2.toString())), new Object[0]);
        }
        this.f5648b.m2039f(status);
    }
}
