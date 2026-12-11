package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class p60 {

    /* JADX INFO: renamed from: e */
    public static final p60 f13175e;

    /* JADX INFO: renamed from: a */
    public final boolean f13176a;

    /* JADX INFO: renamed from: b */
    public final String[] f13177b;

    /* JADX INFO: renamed from: c */
    public final String[] f13178c;

    /* JADX INFO: renamed from: d */
    public final boolean f13179d;

    static {
        EnumC2852ty[] enumC2852tyArr = {EnumC2852ty.TLS_AES_128_GCM_SHA256, EnumC2852ty.TLS_AES_256_GCM_SHA384, EnumC2852ty.TLS_CHACHA20_POLY1305_SHA256, EnumC2852ty.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, EnumC2852ty.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, EnumC2852ty.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, EnumC2852ty.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, EnumC2852ty.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, EnumC2852ty.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, EnumC2852ty.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, EnumC2852ty.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, EnumC2852ty.TLS_RSA_WITH_AES_128_GCM_SHA256, EnumC2852ty.TLS_RSA_WITH_AES_256_GCM_SHA384, EnumC2852ty.TLS_RSA_WITH_AES_128_CBC_SHA, EnumC2852ty.TLS_RSA_WITH_AES_256_CBC_SHA, EnumC2852ty.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        o60 o60Var = new o60();
        o60Var.f11632a = true;
        o60Var.m7964a(enumC2852tyArr);
        mf4 mf4Var = mf4.TLS_1_3;
        mf4 mf4Var2 = mf4.TLS_1_2;
        o60Var.m7965b(mf4Var, mf4Var2);
        o60Var.f11633b = true;
        p60 p60Var = new p60(o60Var);
        f13175e = p60Var;
        mf4[] mf4VarArr = {mf4Var, mf4Var2, mf4.TLS_1_1, mf4.TLS_1_0};
        boolean z = p60Var.f13176a;
        if (!z) {
            C0522cg.m1953m("no TLS versions for cleartext connections");
            return;
        }
        if (mf4VarArr.length == 0) {
            C0522cg.m1952l("At least one TlsVersion is required");
            return;
        }
        String[] strArr = new String[mf4VarArr.length];
        for (int i = 0; i < mf4VarArr.length; i++) {
            strArr[i] = mf4VarArr[i].f10553a;
        }
        if (z) {
            return;
        }
        C0522cg.m1953m("no TLS extensions for cleartext connections");
    }

    public p60(o60 o60Var) {
        this.f13176a = o60Var.f11632a;
        this.f13177b = (String[]) o60Var.f11634c;
        this.f13178c = (String[]) o60Var.f11635d;
        this.f13179d = o60Var.f11633b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p60)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        p60 p60Var = (p60) obj;
        boolean z = p60Var.f13176a;
        boolean z2 = this.f13176a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.f13177b, p60Var.f13177b) && Arrays.equals(this.f13178c, p60Var.f13178c) && this.f13179d == p60Var.f13179d;
        }
        return true;
    }

    public final int hashCode() {
        if (this.f13176a) {
            return ((((527 + Arrays.hashCode(this.f13177b)) * 31) + Arrays.hashCode(this.f13178c)) * 31) + (!this.f13179d ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        List listUnmodifiableList;
        mf4 mf4Var;
        if (!this.f13176a) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.f13177b;
        if (strArr == null) {
            listUnmodifiableList = null;
        } else {
            EnumC2852ty[] enumC2852tyArr = new EnumC2852ty[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                String str = strArr[i];
                enumC2852tyArr[i] = str.startsWith("SSL_") ? EnumC2852ty.valueOf("TLS_".concat(str.substring(4))) : EnumC2852ty.valueOf(str);
            }
            String[] strArr2 = eq4.f4536a;
            listUnmodifiableList = Collections.unmodifiableList(Arrays.asList((Object[]) enumC2852tyArr.clone()));
        }
        StringBuilder sbM7642r = n32.m7642r("ConnectionSpec(cipherSuites=", listUnmodifiableList == null ? "[use default]" : listUnmodifiableList.toString(), ", tlsVersions=");
        String[] strArr3 = this.f13178c;
        mf4[] mf4VarArr = new mf4[strArr3.length];
        for (int i2 = 0; i2 < strArr3.length; i2++) {
            String str2 = strArr3[i2];
            if ("TLSv1.3".equals(str2)) {
                mf4Var = mf4.TLS_1_3;
            } else if ("TLSv1.2".equals(str2)) {
                mf4Var = mf4.TLS_1_2;
            } else if ("TLSv1.1".equals(str2)) {
                mf4Var = mf4.TLS_1_1;
            } else if ("TLSv1".equals(str2)) {
                mf4Var = mf4.TLS_1_0;
            } else {
                if (!"SSLv3".equals(str2)) {
                    C0522cg.m1952l(n32.m7632h("Unexpected TLS version: ", str2));
                    return null;
                }
                mf4Var = mf4.SSL_3_0;
            }
            mf4VarArr[i2] = mf4Var;
        }
        String[] strArr4 = eq4.f4536a;
        sbM7642r.append(Collections.unmodifiableList(Arrays.asList((Object[]) mf4VarArr.clone())));
        sbM7642r.append(", supportsTlsExtensions=");
        sbM7642r.append(this.f13179d);
        sbM7642r.append(")");
        return sbM7642r.toString();
    }
}
