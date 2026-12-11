package p000;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class km4 implements e42 {
    public static final jm4 Companion = new jm4();

    /* JADX INFO: renamed from: a */
    public final C1337dz f9347a;

    /* JADX INFO: renamed from: b */
    public final w52 f9348b = tx3.m10190r(i62.f6985a, new C2465le(this, 7));

    /* JADX INFO: renamed from: c */
    public final String f9349c = "PluginConfigT";

    /* JADX INFO: renamed from: d */
    public final x42 f9350d = x42.f18708a;

    /* JADX INFO: renamed from: e */
    public volatile List f9351e;

    public km4(C1337dz c1337dz) {
        this.f9347a = c1337dz;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof km4)) {
            return false;
        }
        km4 km4Var = (km4) obj;
        return nz1.m7903b(this.f9349c, km4Var.f9349c) && this.f9347a.equals(km4Var.f9347a);
    }

    public final int hashCode() {
        return this.f9349c.hashCode() + (this.f9347a.hashCode() * 31);
    }

    public final String toString() {
        Companion.getClass();
        StringBuilder sb = new StringBuilder();
        int iOrdinal = this.f9350d.ordinal();
        if (iOrdinal == 0) {
            Unit unit = Unit.INSTANCE;
        } else if (iOrdinal == 1) {
            sb.append("in ");
        } else {
            if (iOrdinal != 2) {
                C0522cg.m1945e();
                return null;
            }
            sb.append("out ");
        }
        sb.append(this.f9349c);
        return sb.toString();
    }
}
