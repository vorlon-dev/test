package p000;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y95 implements qb5 {

    /* JADX INFO: renamed from: a */
    public final aa5 f19493a;

    static {
        o95 o95Var = o95.f11676a;
        int i = q85.f13994a;
    }

    public y95(aa5 aa5Var) {
        this.f19493a = aa5Var;
    }

    /* JADX INFO: renamed from: a */
    public final aa5 m11541a(InputStream inputStream, o95 o95Var) throws pa5 {
        y85 y85VarM11534h = y85.m11534h(inputStream, 4096);
        int i = aa5.zzd;
        aa5 aa5VarM280i = this.f19493a.m280i();
        try {
            yb5 yb5VarM10008a = tb5.f16027c.m10008a(aa5VarM280i.getClass());
            a10 a10Var = (a10) y85VarM11534h.f19481c;
            if (a10Var == null) {
                a10Var = new a10(y85VarM11534h);
            }
            yb5VarM10008a.mo7162d(aa5VarM280i, a10Var, o95Var);
            yb5VarM10008a.mo7166h(aa5VarM280i);
            y85VarM11534h.mo10884r(0);
            if (aa5.m274q(aa5VarM280i, true)) {
                return aa5VarM280i;
            }
            throw new dc5().m3039a();
        } catch (dc5 e) {
            throw e.m3039a();
        } catch (pa5 e2) {
            if (e2.f13290a) {
                throw new pa5(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof pa5) {
                throw ((pa5) e3.getCause());
            }
            throw new pa5(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof pa5) {
                throw ((pa5) e4.getCause());
            }
            throw e4;
        }
    }
}
