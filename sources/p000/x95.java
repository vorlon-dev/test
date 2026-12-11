package p000;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x95 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public final aa5 f18810a;

    /* JADX INFO: renamed from: b */
    public aa5 f18811b;

    public x95(aa5 aa5Var) {
        this.f18810a = aa5Var;
        if (aa5Var.m278g()) {
            C0522cg.m1952l("Default instance must be immutable.");
            throw null;
        }
        this.f18811b = aa5Var.m280i();
    }

    /* JADX INFO: renamed from: a */
    public static void m11219a(int i, List list) {
        int size = list.size() - i;
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 26);
        sb.append("Element at index ");
        sb.append(size);
        sb.append(" is null.");
        String string = sb.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11220c() {
        if (this.f18811b.m278g()) {
            return;
        }
        aa5 aa5VarM280i = this.f18810a.m280i();
        tb5.f16027c.m10008a(aa5VarM280i.getClass()).mo7164f(aa5VarM280i, this.f18811b);
        this.f18811b = aa5VarM280i;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final x95 clone() {
        x95 x95Var = (x95) this.f18810a.mo285s(5);
        boolean zM278g = this.f18811b.m278g();
        aa5 aa5Var = this.f18811b;
        if (zM278g) {
            aa5Var.getClass();
            tb5.f16027c.m10008a(aa5Var.getClass()).mo7166h(aa5Var);
            aa5Var.m279h();
            aa5Var = this.f18811b;
        }
        x95Var.f18811b = aa5Var;
        return x95Var;
    }

    /* JADX INFO: renamed from: e */
    public final aa5 m11222e() {
        boolean zM278g = this.f18811b.m278g();
        aa5 aa5Var = this.f18811b;
        if (zM278g) {
            aa5Var.getClass();
            tb5.f16027c.m10008a(aa5Var.getClass()).mo7166h(aa5Var);
            aa5Var.m279h();
            aa5Var = this.f18811b;
        }
        aa5Var.getClass();
        if (aa5.m274q(aa5Var, true)) {
            return aa5Var;
        }
        throw new dc5();
    }

    /* JADX INFO: renamed from: f */
    public final void m11223f(aa5 aa5Var) {
        aa5 aa5Var2 = this.f18810a;
        if (aa5Var2.equals(aa5Var)) {
            return;
        }
        if (!this.f18811b.m278g()) {
            aa5 aa5VarM280i = aa5Var2.m280i();
            tb5.f16027c.m10008a(aa5VarM280i.getClass()).mo7164f(aa5VarM280i, this.f18811b);
            this.f18811b = aa5VarM280i;
        }
        aa5 aa5Var3 = this.f18811b;
        tb5.f16027c.m10008a(aa5Var3.getClass()).mo7164f(aa5Var3, aa5Var);
    }

    /* JADX INFO: renamed from: g */
    public final void m11224g(byte[] bArr, int i, o95 o95Var) throws pa5 {
        if (!this.f18811b.m278g()) {
            aa5 aa5VarM280i = this.f18810a.m280i();
            tb5.f16027c.m10008a(aa5VarM280i.getClass()).mo7164f(aa5VarM280i, this.f18811b);
            this.f18811b = aa5VarM280i;
        }
        try {
            tb5.f16027c.m10008a(this.f18811b.getClass()).mo7165g(this.f18811b, bArr, 0, i, new r85(o95Var));
        } catch (pa5 e) {
            throw e;
        } catch (IOException e2) {
            xh2.m11308n("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }
}
