package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ha0 extends AbstractC2939w implements da0 {

    /* JADX INFO: renamed from: a */
    public static final ga0 f6466a = new ga0(jg1.f8423b, new C2440ky(13));

    public ha0() {
        super(jg1.f8423b);
    }

    /* JADX INFO: renamed from: L */
    public ha0 mo1983L(int i, String str) {
        i15.m4777h(i);
        return new s72(this, i, str);
    }

    @Override // p000.AbstractC2939w, p000.fa0
    public final da0 get(ea0 ea0Var) {
        da0 da0Var;
        ea0Var.getClass();
        if (ea0Var instanceof ga0) {
            ga0 ga0Var = (ga0) ea0Var;
            ea0 key = getKey();
            key.getClass();
            if ((key == ga0Var || ga0Var.f5716b == key) && (da0Var = (da0) ga0Var.f5715a.invoke(this)) != null) {
                return da0Var;
            }
        } else if (jg1.f8423b == ea0Var) {
            return this;
        }
        return null;
    }

    @Override // p000.AbstractC2939w, p000.fa0
    public final fa0 minusKey(ea0 ea0Var) {
        ea0Var.getClass();
        if (ea0Var instanceof ga0) {
            ga0 ga0Var = (ga0) ea0Var;
            ea0 key = getKey();
            key.getClass();
            if ((key != ga0Var && ga0Var.f5716b != key) || ((da0) ga0Var.f5715a.invoke(this)) == null) {
                return this;
            }
        } else if (jg1.f8423b != ea0Var) {
            return this;
        }
        return jr0.f8629a;
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo1396o(fa0 fa0Var, Runnable runnable);

    /* JADX INFO: renamed from: p */
    public void mo1984p(fa0 fa0Var, Runnable runnable) {
        oq4.m8573M(this, fa0Var, runnable);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + lh0.m7241z(this);
    }

    /* JADX INFO: renamed from: z */
    public boolean mo4456z(fa0 fa0Var) {
        return !(this instanceof co4);
    }
}
