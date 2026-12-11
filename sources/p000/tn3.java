package p000;

import android.net.Uri;
import androidx.webkit.ProxyConfig;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tn3 {
    public static final rn3 Companion = new rn3();

    /* JADX INFO: renamed from: a */
    public final C3086zc f16299a;

    /* JADX INFO: renamed from: b */
    public final fa0 f16300b;

    public tn3(C3086zc c3086zc, fa0 fa0Var) {
        c3086zc.getClass();
        fa0Var.getClass();
        this.f16299a = c3086zc;
        this.f16300b = fa0Var;
    }

    /* JADX INFO: renamed from: a */
    public static final URL m10076a(tn3 tn3Var) {
        tn3Var.getClass();
        Uri.Builder builderAppendPath = new Uri.Builder().scheme(ProxyConfig.MATCH_HTTPS).authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        C3086zc c3086zc = tn3Var.f16299a;
        Uri.Builder builderAppendPath2 = builderAppendPath.appendPath(c3086zc.f20424a).appendPath("settings");
        C2512m8 c2512m8 = c3086zc.f20425b;
        return new URL(builderAppendPath2.appendQueryParameter("build_version", c2512m8.f10404c).appendQueryParameter("display_version", c2512m8.f10403b).build().toString());
    }
}
