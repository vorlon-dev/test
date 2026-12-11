package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: u */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2855u implements r42 {
    /* JADX INFO: renamed from: a */
    public abstract Object mo334a();

    /* JADX INFO: renamed from: b */
    public abstract int mo335b(Object obj);

    /* JADX INFO: renamed from: c */
    public abstract Iterator mo336c(Object obj);

    /* JADX INFO: renamed from: d */
    public abstract int mo337d(Object obj);

    @Override // p000.r42
    public Object deserialize(nh0 nh0Var) {
        return m10215e(nh0Var);
    }

    /* JADX INFO: renamed from: e */
    public final Object m10215e(nh0 nh0Var) {
        Object objMo334a = mo334a();
        int iMo335b = mo335b(objMo334a);
        p50 p50VarMo3016c = nh0Var.mo3016c(getDescriptor());
        while (true) {
            int iMo6241v = p50VarMo3016c.mo6241v(getDescriptor());
            if (iMo6241v == -1) {
                p50VarMo3016c.mo3015b(getDescriptor());
                return mo339h(objMo334a);
            }
            mo1452f(p50VarMo3016c, iMo6241v + iMo335b, objMo334a);
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo1452f(p50 p50Var, int i, Object obj);

    /* JADX INFO: renamed from: g */
    public abstract Object mo338g(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract Object mo339h(Object obj);
}
