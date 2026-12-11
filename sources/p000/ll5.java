package p000;

import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ll5 implements cc5, pb5, gn3 {

    /* JADX INFO: renamed from: A */
    public static final ll5 f10049A;

    /* JADX INFO: renamed from: B */
    public static final ll5 f10050B;

    /* JADX INFO: renamed from: C */
    public static final ll5 f10051C;

    /* JADX INFO: renamed from: D */
    public static final ll5 f10052D;

    /* JADX INFO: renamed from: E */
    public static final ll5 f10053E;

    /* JADX INFO: renamed from: F */
    public static final ll5 f10054F;

    /* JADX INFO: renamed from: c */
    public static final ll5 f10055c;

    /* JADX INFO: renamed from: d */
    public static final ll5 f10056d;

    /* JADX INFO: renamed from: e */
    public static final ll5 f10057e;

    /* JADX INFO: renamed from: f */
    public static final ll5 f10058f;

    /* JADX INFO: renamed from: v */
    public static final ll5 f10059v;

    /* JADX INFO: renamed from: w */
    public static final ll5 f10060w;

    /* JADX INFO: renamed from: x */
    public static final ll5 f10061x;

    /* JADX INFO: renamed from: y */
    public static final ll5 f10062y;

    /* JADX INFO: renamed from: z */
    public static final ll5 f10063z;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10064a;

    /* JADX INFO: renamed from: b */
    public String f10065b;

    static {
        int i = 0;
        f10055c = new ll5("ENABLED", i);
        f10056d = new ll5("DISABLED", i);
        f10057e = new ll5("DESTROYED", i);
        int i2 = 1;
        f10058f = new ll5("TINK", i2);
        f10059v = new ll5("CRUNCHY", i2);
        f10060w = new ll5("NO_PREFIX", i2);
        int i3 = 2;
        f10061x = new ll5("TINK", i3);
        f10062y = new ll5("NO_PREFIX", i3);
        int i4 = 3;
        f10063z = new ll5("TINK", i4);
        f10049A = new ll5("CRUNCHY", i4);
        f10050B = new ll5("NO_PREFIX", i4);
        int i5 = 4;
        f10051C = new ll5("TINK", i5);
        f10052D = new ll5("CRUNCHY", i5);
        f10053E = new ll5("LEGACY", i5);
        f10054F = new ll5("NO_PREFIX", i5);
    }

    public ll5(m75 m75Var, String str) {
        this.f10064a = 6;
        this.f10065b = str;
    }

    /* JADX INFO: renamed from: a */
    public static void m7270a(lx4 lx4Var, j04 j04Var) {
        String str = j04Var.f8089a;
        if (str != null) {
            lx4Var.m7327E("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        lx4Var.m7327E("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        lx4Var.m7327E("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        lx4Var.m7327E(RtspHeaders.ACCEPT, "application/json");
        lx4Var.m7327E("X-CRASHLYTICS-DEVICE-MODEL", j04Var.f8090b);
        String str2 = j04Var.f8091c;
        if (str2 != null) {
            lx4Var.m7327E("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = j04Var.f8092d;
        if (str3 != null) {
            lx4Var.m7327E("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = j04Var.f8093e.m3839c().f7287a;
        if (str4 != null) {
            lx4Var.m7327E("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static HashMap m7271b(j04 j04Var) {
        HashMap map = new HashMap();
        map.put("build_version", j04Var.f8096h);
        map.put("display_version", j04Var.f8095g);
        map.put("source", Integer.toString(j04Var.f8097i));
        String str = j04Var.f8094f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    @Override // p000.gn3
    public void accept(Object obj, Object obj2) {
        int i = tw5.f16537l;
        kw5 kw5Var = new kw5((TaskCompletionSource) obj2);
        fx5 fx5Var = (fx5) ((gx5) obj).m11717m();
        String str = this.f10065b;
        Parcel parcelM7045S = fx5Var.m7045S();
        zk5.m12013c(parcelM7045S, kw5Var);
        parcelM7045S.writeString(str);
        parcelM7045S.writeString("");
        parcelM7045S.writeString(null);
        fx5Var.m7046T(parcelM7045S, 11);
    }

    @Override // p000.cc5
    /* JADX INFO: renamed from: c */
    public void mo1920c(za3 za3Var) {
        za3Var.onCodeAutoRetrievalTimeOut(this.f10065b);
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m7272d(lj1 lj1Var) {
        String str = this.f10065b;
        int i = lj1Var.f9982c;
        sn5 sn5Var = sn5.f15607d;
        sn5Var.m9890q("Settings response code was: " + i);
        if (i == 200 || i == 201 || i == 202 || i == 203) {
            String str2 = lj1Var.f9981b;
            try {
                return new JSONObject(str2);
            } catch (Exception e) {
                sn5Var.m9891r("Failed to parse settings JSON from ".concat(str), e);
                sn5Var.m9891r("Settings response " + str2, null);
                return null;
            }
        }
        String str3 = "Settings request failed; (status: " + i + ") from " + str;
        if (sn5Var.m9888c(6)) {
            Log.e("FirebaseCrashlytics", str3, null);
        }
        return null;
    }

    public String toString() {
        switch (this.f10064a) {
            case 0:
                return this.f10065b;
            case 1:
                return this.f10065b;
            case 2:
                return this.f10065b;
            case 3:
                return this.f10065b;
            case 4:
                return this.f10065b;
            default:
                return super.toString();
        }
    }

    @Override // p000.pb5
    public pb5 zza(String str) {
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(str).getString("error"));
            jSONObject.getInt("code");
            this.f10065b = jSONObject.getString("message");
            return this;
        } catch (NullPointerException | JSONException e) {
            Log.e("ll5", "Failed to parse error for string [" + str + "] with exception: " + e.getMessage());
            throw new z85(n32.m7633i("Failed to parse error for string [", str, "]"), e);
        }
    }

    public /* synthetic */ ll5(String str, int i) {
        this.f10064a = i;
        this.f10065b = str;
    }

    public /* synthetic */ ll5() {
        this.f10064a = 7;
    }

    public ll5(String str, jc4 jc4Var) {
        this.f10064a = 5;
        this.f10065b = str;
    }
}
