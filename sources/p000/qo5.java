package p000;

import android.text.TextUtils;
import io.flutter.plugins.firebase.auth.Constants;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qo5 implements ar0, mb5 {

    /* JADX INFO: renamed from: A */
    public static final qo5 f14282A;

    /* JADX INFO: renamed from: B */
    public static final qo5 f14283B;

    /* JADX INFO: renamed from: C */
    public static final qo5 f14284C;

    /* JADX INFO: renamed from: D */
    public static final qo5 f14285D;

    /* JADX INFO: renamed from: E */
    public static final qo5 f14286E;

    /* JADX INFO: renamed from: F */
    public static final qo5 f14287F;

    /* JADX INFO: renamed from: G */
    public static final qo5 f14288G;

    /* JADX INFO: renamed from: H */
    public static final qo5 f14289H;

    /* JADX INFO: renamed from: c */
    public static final qo5 f14290c;

    /* JADX INFO: renamed from: d */
    public static final qo5 f14291d;

    /* JADX INFO: renamed from: e */
    public static final qo5 f14292e;

    /* JADX INFO: renamed from: f */
    public static final qo5 f14293f;

    /* JADX INFO: renamed from: v */
    public static final qo5 f14294v;

    /* JADX INFO: renamed from: w */
    public static final qo5 f14295w;

    /* JADX INFO: renamed from: x */
    public static final qo5 f14296x;

    /* JADX INFO: renamed from: y */
    public static final qo5 f14297y;

    /* JADX INFO: renamed from: z */
    public static final qo5 f14298z;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14299a;

    /* JADX INFO: renamed from: b */
    public final String f14300b;

    static {
        int i = 0;
        boolean z = false;
        f14290c = new qo5("SHA1", i, z);
        f14291d = new qo5("SHA224", i, z);
        f14292e = new qo5("SHA256", i, z);
        f14293f = new qo5("SHA384", i, z);
        f14294v = new qo5("SHA512", i, z);
        int i2 = 1;
        f14295w = new qo5("TINK", i2, z);
        f14296x = new qo5("CRUNCHY", i2, z);
        f14297y = new qo5("NO_PREFIX", i2, z);
        int i3 = 2;
        f14298z = new qo5("TINK", i3, z);
        f14282A = new qo5("NO_PREFIX", i3, z);
        int i4 = 3;
        f14283B = new qo5("TINK", i4, z);
        f14284C = new qo5("CRUNCHY", i4, z);
        f14285D = new qo5("NO_PREFIX", i4, z);
        int i5 = 4;
        f14286E = new qo5("TINK", i5, z);
        f14287F = new qo5("CRUNCHY", i5, z);
        f14288G = new qo5("LEGACY", i5, z);
        f14289H = new qo5("NO_PREFIX", i5, z);
    }

    public qo5(String str, int i) {
        this.f14299a = i;
        switch (i) {
            case 8:
                lh0.m7225h(str);
                this.f14300b = str;
                break;
            default:
                lh0.m7225h(str);
                this.f14300b = str;
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public byte[] m9310a(int i, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        zg6 zg6Var = wg6.f18311c.f18315a;
        String str = this.f14300b;
        Mac mac = (Mac) zg6Var.zza(str);
        if (i > mac.getMacLength() * 255) {
            nl5.m7797e("size too large");
            return null;
        }
        byte[] bArr3 = new byte[i];
        mac.init(new SecretKeySpec(bArr, str));
        byte[] bArrDoFinal = new byte[0];
        int i2 = 1;
        int length = 0;
        while (true) {
            mac.update(bArrDoFinal);
            mac.update(bArr2);
            mac.update((byte) i2);
            bArrDoFinal = mac.doFinal();
            if (bArrDoFinal.length + length >= i) {
                System.arraycopy(bArrDoFinal, 0, bArr3, length, i - length);
                return bArr3;
            }
            System.arraycopy(bArrDoFinal, 0, bArr3, length, bArrDoFinal.length);
            length += bArrDoFinal.length;
            i2++;
        }
    }

    /* JADX INFO: renamed from: b */
    public byte[] m9311b(byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        zg6 zg6Var = wg6.f18311c.f18315a;
        String str = this.f14300b;
        Mac mac = (Mac) zg6Var.zza(str);
        if (bArr2 == null || bArr2.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
        } else {
            mac.init(new SecretKeySpec(bArr2, str));
        }
        return mac.doFinal(bArr);
    }

    @Override // p000.ar0
    /* JADX INFO: renamed from: h */
    public boolean mo1209h(CharSequence charSequence, int i, int i2, um4 um4Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.f14300b)) {
            return true;
        }
        um4Var.f17085c = (um4Var.f17085c & 3) | 4;
        return false;
    }

    public String toString() {
        int i = this.f14299a;
        String str = this.f14300b;
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                return str;
            default:
                return super.toString();
        }
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public String mo12156zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.ID_TOKEN, this.f14300b);
        return jSONObject.toString();
    }

    public /* synthetic */ qo5(String str, int i, boolean z) {
        this.f14299a = i;
        this.f14300b = str;
    }

    @Override // p000.ar0
    public Object getResult() {
        return this;
    }
}
