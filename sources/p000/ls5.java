package p000;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.measurement.internal.C0538b;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ls5 extends i36 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f10161d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ls5(C0538b c0538b, int i) {
        super(c0538b);
        this.f10161d = i;
    }

    @Override // p000.i36
    /* JADX INFO: renamed from: R */
    public final void mo2853R() {
        int i = this.f10161d;
    }

    /* JADX INFO: renamed from: S */
    public boolean m7301S() {
        m4804P();
        ConnectivityManager connectivityManager = (ConnectivityManager) ((gu5) this.f19021a).f6165a.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: V */
    public void m7302V(String str, k36 k36Var, eu5 eu5Var, gs5 gs5Var) {
        String str2;
        String str3 = k36Var.f8934a;
        gu5 gu5Var = (gu5) this.f19021a;
        mo1242N();
        m4804P();
        try {
            URL url = new URI(str3).toURL();
            this.f17438b.m2101k0();
            byte[] bArrM8008a = eu5Var.m8008a();
            au5 au5Var = gu5Var.f6171v;
            gu5.m4323m(au5Var);
            Map map = k36Var.f8935b;
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            str2 = str;
            try {
                au5Var.m1252a0(new js5(this, str2, url, bArrM8008a, map, gs5Var));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3248f.m12037c(cs5.m2778W(str2), str3, "Failed to parse URL. Not uploading MeasurementBatch. appId");
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            str2 = str;
        }
    }

    /* JADX INFO: renamed from: T */
    private final void m7299T() {
    }

    /* JADX INFO: renamed from: U */
    private final void m7300U() {
    }
}
