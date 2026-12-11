package p000;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u54 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ l91 f16784a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ gp1 f16785b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u54(l91 l91Var, gp1 gp1Var) {
        super(0);
        this.f16784a = l91Var;
        this.f16785b = gp1Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        Set setM7475b;
        LinkedHashSet linkedHashSetM10280h = u30.m10280h((Collection) this.f16784a.invoke());
        try {
            setM7475b = ((mf3) this.f16785b).m7475b();
        } catch (Throwable th) {
            if (th instanceof CancellationException) {
                throw th;
            }
            setM7475b = null;
        }
        if (nz1.m7903b(setM7475b, linkedHashSetM10280h)) {
            return Boolean.FALSE;
        }
        mf3 mf3Var = (mf3) this.f16785b;
        mf3Var.getClass();
        boolean zCommit = mf3Var.m7474a().edit().putStringSet("enabled", linkedHashSetM10280h).commit();
        mf3.f10545b = !zCommit;
        if (zCommit) {
            return Boolean.TRUE;
        }
        C0522cg.m1953m("startup flags commit failed");
        return null;
    }
}
