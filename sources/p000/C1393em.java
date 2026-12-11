package p000;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: renamed from: em */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1393em {

    /* JADX INFO: renamed from: a */
    public final String f4464a;

    /* JADX INFO: renamed from: b */
    public final byte[] f4465b;

    /* JADX INFO: renamed from: c */
    public final wf3 f4466c;

    public C1393em(String str, byte[] bArr, wf3 wf3Var) {
        this.f4464a = str;
        this.f4465b = bArr;
        this.f4466c = wf3Var;
    }

    /* JADX INFO: renamed from: a */
    public static lx4 m3422a() {
        lx4 lx4Var = new lx4(4);
        lx4Var.f10257d = wf3.f18290a;
        return lx4Var;
    }

    /* JADX INFO: renamed from: b */
    public final C1393em m3423b(wf3 wf3Var) {
        lx4 lx4VarM3422a = m3422a();
        lx4VarM3422a.m7335N(this.f4464a);
        if (wf3Var == null) {
            C0522cg.m1954n("Null priority");
            return null;
        }
        lx4VarM3422a.f10257d = wf3Var;
        lx4VarM3422a.f10256c = this.f4465b;
        return lx4VarM3422a.m7341q();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1393em) {
            C1393em c1393em = (C1393em) obj;
            if (this.f4464a.equals(c1393em.f4464a) && Arrays.equals(this.f4465b, c1393em.f4465b) && this.f4466c.equals(c1393em.f4466c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4466c.hashCode() ^ ((((this.f4464a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f4465b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.f4465b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.f4464a);
        sb.append(", ");
        sb.append(this.f4466c);
        sb.append(", ");
        return vc4.m10665r(sb, strEncodeToString, ")");
    }
}
