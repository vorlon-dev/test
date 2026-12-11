package p000;

import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zm5 implements mb5, gn3 {

    /* JADX INFO: renamed from: A */
    public static final zm5 f20626A;

    /* JADX INFO: renamed from: B */
    public static final zm5 f20627B;

    /* JADX INFO: renamed from: C */
    public static final zm5 f20628C;

    /* JADX INFO: renamed from: D */
    public static final zm5 f20629D;

    /* JADX INFO: renamed from: E */
    public static final zm5 f20630E;

    /* JADX INFO: renamed from: F */
    public static final zm5 f20631F;

    /* JADX INFO: renamed from: G */
    public static final zm5 f20632G;

    /* JADX INFO: renamed from: H */
    public static final zm5 f20633H;

    /* JADX INFO: renamed from: c */
    public static final zm5 f20634c;

    /* JADX INFO: renamed from: d */
    public static final zm5 f20635d;

    /* JADX INFO: renamed from: e */
    public static final zm5 f20636e;

    /* JADX INFO: renamed from: f */
    public static final zm5 f20637f;

    /* JADX INFO: renamed from: v */
    public static final zm5 f20638v;

    /* JADX INFO: renamed from: w */
    public static final zm5 f20639w;

    /* JADX INFO: renamed from: x */
    public static final zm5 f20640x;

    /* JADX INFO: renamed from: y */
    public static final zm5 f20641y;

    /* JADX INFO: renamed from: z */
    public static final zm5 f20642z;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20643a;

    /* JADX INFO: renamed from: b */
    public String f20644b;

    static {
        int i = 0;
        f20634c = new zm5("UNKNOWN_KEYMATERIAL", i);
        f20635d = new zm5("SYMMETRIC", i);
        f20636e = new zm5("ASYMMETRIC_PRIVATE", i);
        f20637f = new zm5("ASYMMETRIC_PUBLIC", i);
        f20638v = new zm5("REMOTE", i);
        int i2 = 1;
        f20639w = new zm5("TINK", i2);
        f20640x = new zm5("CRUNCHY", i2);
        f20641y = new zm5("NO_PREFIX", i2);
        int i3 = 2;
        f20642z = new zm5("ASSUME_AES_GCM", i3);
        f20626A = new zm5("ASSUME_XCHACHA20POLY1305", i3);
        f20627B = new zm5("ASSUME_CHACHA20POLY1305", i3);
        f20628C = new zm5("ASSUME_AES_CTR_HMAC", i3);
        f20629D = new zm5("ASSUME_AES_EAX", i3);
        f20630E = new zm5("ASSUME_AES_GCM_SIV", i3);
        int i4 = 3;
        f20631F = new zm5("TINK", i4);
        f20632G = new zm5("CRUNCHY", i4);
        f20633H = new zm5("NO_PREFIX", i4);
    }

    public /* synthetic */ zm5(String str, int i) {
        this.f20643a = i;
        this.f20644b = str;
    }

    @Override // p000.gn3
    public void accept(Object obj, Object obj2) {
        int i = tw5.f16537l;
        kw5 kw5Var = new kw5((TaskCompletionSource) obj2);
        fx5 fx5Var = (fx5) ((gx5) obj).m11717m();
        String str = this.f20644b;
        Parcel parcelM7045S = fx5Var.m7045S();
        zk5.m12013c(parcelM7045S, kw5Var);
        parcelM7045S.writeString(str);
        fx5Var.m7046T(parcelM7045S, 5);
    }

    public String toString() {
        switch (this.f20643a) {
            case 0:
                return this.f20644b;
            case 1:
                return this.f20644b;
            case 2:
                return this.f20644b;
            case 3:
                return this.f20644b;
            default:
                return super.toString();
        }
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public String mo12156zza() throws JSONException {
        switch (this.f20643a) {
            case 6:
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Constants.ID_TOKEN, this.f20644b);
                return jSONObject.toString();
            default:
                JSONObject jSONObject2 = new JSONObject();
                String str = this.f20644b;
                if (!TextUtils.isEmpty(str)) {
                    jSONObject2.put("tenantId", str);
                }
                if (!TextUtils.isEmpty("CLIENT_TYPE_ANDROID")) {
                    jSONObject2.put("clientType", "CLIENT_TYPE_ANDROID");
                }
                if (!TextUtils.isEmpty("RECAPTCHA_ENTERPRISE")) {
                    jSONObject2.put("recaptchaVersion", "RECAPTCHA_ENTERPRISE");
                }
                return jSONObject2.toString();
        }
    }

    public /* synthetic */ zm5(int i) {
        this.f20643a = i;
    }
}
