package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bf4 extends au3 implements Runnable {

    /* JADX INFO: renamed from: e */
    public final long f1499e;

    public bf4(long j, z80 z80Var) {
        super(z80Var.getContext(), z80Var);
        this.f1499e = j;
    }

    @Override // p000.c22
    /* JADX INFO: renamed from: B */
    public final String mo1444B() {
        return super.mo1444B() + "(timeMillis=" + this.f1499e + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        fa0 fa0Var = this.f17379c;
        t93.m9979n(fa0Var);
        la0 la0Var = (la0) fa0Var.get(la0.f9752b);
        String str = la0Var != null ? la0Var.f9753a : null;
        String strM7631g = n32.m7631g(this.f1499e, "Timed out waiting for ", " ms");
        if (str != null) {
            StringBuilder sbM7642r = n32.m7642r("Coroutine \"", str, "\" ");
            if (strM7631g.length() > 0) {
                strM7631g = Character.toLowerCase(strM7631g.charAt(0)) + strM7631g.substring(1);
            }
            sbM7642r.append(strM7631g);
            strM7631g = sbM7642r.toString();
        }
        m1784h(new af4(strM7631g, this));
    }
}
