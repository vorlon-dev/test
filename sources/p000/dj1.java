package p000;

import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLCredentialContract;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dj1 extends SocketAddress {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f3733e = 0;

    /* JADX INFO: renamed from: a */
    public final SocketAddress f3734a;

    /* JADX INFO: renamed from: b */
    public final InetSocketAddress f3735b;

    /* JADX INFO: renamed from: c */
    public final String f3736c;

    /* JADX INFO: renamed from: d */
    public final String f3737d;

    public dj1(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) {
        jd1.m6448t(inetSocketAddress, "proxyAddress");
        jd1.m6448t(inetSocketAddress2, "targetAddress");
        jd1.m6453y(inetSocketAddress, "The proxy address %s is not resolved", !inetSocketAddress.isUnresolved());
        this.f3734a = inetSocketAddress;
        this.f3735b = inetSocketAddress2;
        this.f3736c = str;
        this.f3737d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dj1)) {
            return false;
        }
        dj1 dj1Var = (dj1) obj;
        return tx3.m10184l(this.f3734a, dj1Var.f3734a) && tx3.m10184l(this.f3735b, dj1Var.f3735b) && tx3.m10184l(this.f3736c, dj1Var.f3736c) && tx3.m10184l(this.f3737d, dj1Var.f3737d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3734a, this.f3735b, this.f3736c, this.f3737d});
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f3734a, "proxyAddr");
        u11VarM9565A.m10230b(this.f3735b, "targetAddr");
        u11VarM9565A.m10230b(this.f3736c, URLCredentialContract.FeedEntry.COLUMN_NAME_USERNAME);
        u11VarM9565A.m10231c("hasPassword", this.f3737d != null);
        return u11VarM9565A.toString();
    }
}
