package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wl0 implements qw3 {

    /* JADX INFO: renamed from: a */
    public final CharSequence f18435a;

    /* JADX INFO: renamed from: b */
    public final int f18436b;

    /* JADX INFO: renamed from: c */
    public final ba1 f18437c;

    public wl0(CharSequence charSequence, int i, ba1 ba1Var) {
        charSequence.getClass();
        this.f18435a = charSequence;
        this.f18436b = i;
        this.f18437c = ba1Var;
    }

    @Override // p000.qw3
    public final Iterator iterator() {
        return new vl0(this);
    }
}
