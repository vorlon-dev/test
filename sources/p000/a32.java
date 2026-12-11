package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class a32 implements Iterator, h42 {

    /* JADX INFO: renamed from: a */
    public final f22 f55a;

    /* JADX INFO: renamed from: b */
    public final il3 f56b;

    /* JADX INFO: renamed from: c */
    public final r42 f57c;

    /* JADX INFO: renamed from: d */
    public boolean f58d;

    /* JADX INFO: renamed from: e */
    public boolean f59e;

    public a32(f22 f22Var, il3 il3Var, r42 r42Var) {
        f22Var.getClass();
        this.f55a = f22Var;
        this.f56b = il3Var;
        this.f57c = r42Var;
        this.f58d = true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f59e) {
            return false;
        }
        il3 il3Var = this.f56b;
        if (il3Var.m11445v() == 9) {
            this.f59e = true;
            il3Var.m11436g((byte) 9);
            if (il3Var.m11445v() == 10) {
                return false;
            }
            if (il3Var.m11445v() != 8) {
                il3Var.m11442o();
                return false;
            }
            AbstractC3023y0.m11430q(il3Var, "There is a start of the new array after the one parsed to sequence. ARRAY_WRAPPED mode doesn't merge consecutive arrays.\nIf you need to parse a stream of arrays, please use WHITESPACE_SEPARATED mode instead.", 0, null, 6);
            throw null;
        }
        if (il3Var.m11445v() != 10 || this.f59e) {
            return true;
        }
        String strM9960D = t93.m9960D((byte) 9);
        int i = il3Var.f19302a;
        int i2 = i - 1;
        C2741rd c2741rd = il3Var.f7295h;
        AbstractC3023y0.m11430q(il3Var, vc4.m10664q("Expected ", strM9960D, ", but had '", (i == c2741rd.f14697b || i2 < 0) ? "EOF" : String.valueOf(c2741rd.f14696a[i2]), "' instead"), i2, null, 4);
        throw null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        boolean z = this.f58d;
        il3 il3Var = this.f56b;
        if (z) {
            this.f58d = false;
        } else {
            il3Var.mo1856h(',');
        }
        r42 r42Var = this.f57c;
        return new x64(this.f55a, ey4.OBJ, il3Var, r42Var.getDescriptor(), null).mo3031s(r42Var);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
