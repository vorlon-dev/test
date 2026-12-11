package p000;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a75 extends AbstractC1344e5 {

    /* JADX INFO: renamed from: b */
    public final Level f141b;

    /* JADX INFO: renamed from: c */
    public final Set f142c;

    /* JADX INFO: renamed from: d */
    public final by3 f143d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a75(String str) {
        super(str);
        Level level = Level.ALL;
        Set set = c75.f2086f;
        this.f141b = level;
        this.f142c = c75.f2086f;
        this.f143d = c75.f2087g;
    }

    @Override // p000.AbstractC1344e5
    /* JADX INFO: renamed from: b */
    public final boolean mo210b(Level level) {
        return true;
    }

    @Override // p000.AbstractC1344e5
    /* JADX INFO: renamed from: c */
    public final void mo211c(yd6 yd6Var) {
        String strMo9828a = (String) yd6Var.m11593c().mo4042F(ag6.f303a);
        if (strMo9828a == null) {
            strMo9828a = this.f4074a;
        }
        if (strMo9828a == null) {
            we6 we6Var = yd6Var.f19621d;
            if (we6Var == null) {
                C0522cg.m1953m("cannot request log site information prior to postProcess()");
                return;
            }
            strMo9828a = we6Var.mo9828a();
            int iIndexOf = strMo9828a.indexOf(36, strMo9828a.lastIndexOf(46));
            if (iIndexOf >= 0) {
                strMo9828a = strMo9828a.substring(0, iIndexOf);
            }
        }
        c75.m1861e(yd6Var, oq4.m8584X(strMo9828a), this.f141b, this.f142c, this.f143d);
    }
}
