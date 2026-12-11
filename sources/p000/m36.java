package p000;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.C0538b;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m36 extends v26 {
    /* JADX INFO: renamed from: R */
    public static final boolean m7377R(String str) {
        String str2 = (String) tq5.f16437t.m9898a(null);
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        for (String str3 : str2.split(",")) {
            if (str.equalsIgnoreCase(str3.trim())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0094, code lost:
    
        if (java.lang.Math.abs(r7.hashCode() % 100) < r9.m8636I().m3186t()) goto L28;
     */
    /* JADX INFO: renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.k36 m7378P(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.m36.m7378P(java.lang.String):k36");
    }

    /* JADX INFO: renamed from: Q */
    public final String m7379Q(String str) {
        pt5 pt5Var = this.f17438b.f2483a;
        C0538b.m2059U(pt5Var);
        String strM8997b0 = pt5Var.m8997b0(str);
        if (TextUtils.isEmpty(strM8997b0)) {
            return (String) tq5.f16433r.m9898a(null);
        }
        Uri uri = Uri.parse((String) tq5.f16433r.m9898a(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String authority = uri.getAuthority();
        StringBuilder sb = new StringBuilder(String.valueOf(strM8997b0).length() + 1 + String.valueOf(authority).length());
        sb.append(strM8997b0);
        sb.append(".");
        sb.append(authority);
        builderBuildUpon.authority(sb.toString());
        return builderBuildUpon.build().toString();
    }
}
