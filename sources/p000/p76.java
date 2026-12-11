package p000;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p76 {

    /* JADX INFO: renamed from: a */
    public final Uri f13212a;

    /* JADX INFO: renamed from: b */
    public final p16 f13213b;

    /* JADX INFO: renamed from: c */
    public final of3 f13214c;

    /* JADX INFO: renamed from: d */
    public final ir1 f13215d;

    public p76(Uri uri, p16 p16Var, of3 of3Var, ir1 ir1Var) {
        this.f13212a = uri;
        this.f13213b = p16Var;
        this.f13214c = of3Var;
        this.f13215d = ir1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p76)) {
            return false;
        }
        p76 p76Var = (p76) obj;
        return this.f13212a.equals(p76Var.f13212a) && this.f13213b.equals(p76Var.f13213b) && this.f13214c.equals(p76Var.f13214c) && this.f13215d.equals(p76Var.f13215d);
    }

    public final int hashCode() {
        return ((((((this.f13215d.hashCode() ^ ((((((this.f13212a.hashCode() ^ 1000003) * 1000003) ^ this.f13213b.hashCode()) * 1000003) ^ this.f13214c.hashCode()) * 1000003)) * 1000003) ^ jc4.f8338w.hashCode()) * 1000003) ^ 1231) * 1000003) ^ 1237;
    }

    public final String toString() {
        String string = this.f13212a.toString();
        int length = string.length();
        String string2 = this.f13213b.toString();
        int length2 = string2.length();
        jc4 jc4Var = jc4.f8338w;
        String strValueOf = String.valueOf(this.f13214c);
        String strValueOf2 = String.valueOf(this.f13215d);
        String string3 = jc4Var.toString();
        int length3 = strValueOf.length();
        int length4 = strValueOf2.length();
        StringBuilder sb = new StringBuilder(length + 34 + length2 + 10 + length3 + 13 + length4 + 16 + string3.length() + 32 + String.valueOf(true).length() + 22);
        ba0.m1356B(sb, "ProtoDataStoreConfig{uri=", string, ", schema=", string2);
        ba0.m1356B(sb, ", handler=", strValueOf, ", migrations=", strValueOf2);
        return n32.m7636l(sb, ", variantConfig=", string3, ", useGeneratedExtensionRegistry=true, enableTracing=false}");
    }
}
