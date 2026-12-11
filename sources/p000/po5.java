package p000;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class po5 implements cc5, mb5 {

    /* JADX INFO: renamed from: A */
    public static final po5 f13566A;

    /* JADX INFO: renamed from: B */
    public static final po5 f13567B;

    /* JADX INFO: renamed from: C */
    public static final Object f13568C = new Object();

    /* JADX INFO: renamed from: D */
    public static volatile zm3 f13569D;

    /* JADX INFO: renamed from: c */
    public static final po5 f13570c;

    /* JADX INFO: renamed from: d */
    public static final po5 f13571d;

    /* JADX INFO: renamed from: e */
    public static final po5 f13572e;

    /* JADX INFO: renamed from: f */
    public static final po5 f13573f;

    /* JADX INFO: renamed from: v */
    public static final po5 f13574v;

    /* JADX INFO: renamed from: w */
    public static final po5 f13575w;

    /* JADX INFO: renamed from: x */
    public static final po5 f13576x;

    /* JADX INFO: renamed from: y */
    public static final po5 f13577y;

    /* JADX INFO: renamed from: z */
    public static final po5 f13578z;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13579a;

    /* JADX INFO: renamed from: b */
    public final String f13580b;

    static {
        int i = 0;
        f13570c = new po5("TINK", i);
        f13571d = new po5("CRUNCHY", i);
        f13572e = new po5("NO_PREFIX", i);
        int i2 = 1;
        f13573f = new po5("TINK", i2);
        f13574v = new po5("CRUNCHY", i2);
        f13575w = new po5("NO_PREFIX", i2);
        int i3 = 2;
        f13576x = new po5("TINK", i3);
        f13577y = new po5("NO_PREFIX", i3);
        int i4 = 3;
        f13578z = new po5("TINK", i4);
        f13566A = new po5("CRUNCHY", i4);
        f13567B = new po5("NO_PREFIX", i4);
    }

    public po5(Context context, l46 l46Var) {
        this.f13579a = 4;
        this.f13580b = l46Var.m7092u() ? wx5.m11137b(context, l46Var.m7091t()) : l46Var.m7091t();
    }

    @Override // p000.cc5
    /* JADX INFO: renamed from: c */
    public void mo1920c(za3 za3Var) {
        za3Var.onCodeSent(this.f13580b, new ya3());
    }

    public String toString() {
        int i = this.f13579a;
        String str = this.f13580b;
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
                return str;
            case 4:
            default:
                return super.toString();
            case 5:
                return ba0.m1379r(new StringBuilder("<"), str, '>');
        }
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public String mo12156zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("grantType", "refresh_token");
        jSONObject.put("refreshToken", this.f13580b);
        return jSONObject.toString();
    }

    public /* synthetic */ po5(String str, int i) {
        this.f13579a = i;
        this.f13580b = str;
    }

    public po5(m75 m75Var, String str) {
        this.f13579a = 6;
        this.f13580b = str;
    }

    public po5(String str) {
        this.f13579a = 7;
        lh0.m7225h(str);
        this.f13580b = str;
    }
}
