package p000;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tn0 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public cs0 f16292a = cs0.base;

    /* JADX INFO: renamed from: b */
    public Charset f16293b = vg0.f17665a;

    /* JADX INFO: renamed from: c */
    public final boolean f16294c = true;

    /* JADX INFO: renamed from: d */
    public final int f16295d = 1;

    /* JADX INFO: renamed from: e */
    public final int f16296e = 30;

    /* JADX INFO: renamed from: f */
    public final int f16297f = 1;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final tn0 clone() {
        try {
            tn0 tn0Var = (tn0) super.clone();
            String strName = this.f16293b.name();
            tn0Var.getClass();
            tn0Var.f16293b = Charset.forName(strName);
            tn0Var.f16292a = cs0.valueOf(this.f16292a.name());
            return tn0Var;
        } catch (CloneNotSupportedException e) {
            qg1.m9205m(e);
            return null;
        }
    }
}
