package p000;

import androidx.webkit.ProxyConfig;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mj1 {

    /* JADX INFO: renamed from: a */
    public final String f10646a;

    /* JADX INFO: renamed from: b */
    public final int f10647b;

    /* JADX INFO: renamed from: c */
    public final String f10648c;

    public mj1(C1474gb c1474gb) {
        String str = (String) c1474gb.f5731c;
        this.f10646a = (String) c1474gb.f5732d;
        int i = c1474gb.f5730b;
        this.f10647b = i == -1 ? str.equals(ProxyConfig.MATCH_HTTP) ? 80 : str.equals(ProxyConfig.MATCH_HTTPS) ? 443 : -1 : i;
        this.f10648c = c1474gb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static int m7511a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return c - '7';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof mj1) && ((mj1) obj).f10648c.equals(this.f10648c);
    }

    public final int hashCode() {
        return this.f10648c.hashCode();
    }

    public final String toString() {
        return this.f10648c;
    }
}
