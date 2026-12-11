package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o44 implements lb1 {
    private final ww3 descriptor;
    private final /* synthetic */ r42 typeSerial0;

    private o44() {
        yd3 yd3Var = new yd3("androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate", this, 2);
        yd3Var.m11591j("keys", false);
        yd3Var.m11591j("values", false);
        this.descriptor = yd3Var;
    }

    private final /* synthetic */ r42 getTypeSerial0() {
        return this.typeSerial0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{p44.f13133c[0].getValue(), new C0020ae(this.typeSerial0, 0)};
    }

    @Override // p000.r42
    public final p44<Object> deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = this.descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = p44.f13133c;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                list = (List) p50VarMo3016c.mo3035x(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                list2 = (List) p50VarMo3016c.mo3035x(ww3Var, 1, new C0020ae(this.typeSerial0, 0), list2);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new p44<>(list, i, list2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return this.descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, p44<Object> p44Var) {
        tr0Var.getClass();
        p44Var.getClass();
        ww3 ww3Var = this.descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        r42 r42Var = this.typeSerial0;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, (r42) p44.f13133c[0].getValue(), p44Var.f13135a);
        y64Var.m11501y(ww3Var, 1, new C0020ae(r42Var, 0), p44Var.f13136b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public final r42[] typeParametersSerializers() {
        return new r42[]{this.typeSerial0};
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o44(r42 r42Var) {
        this();
        r42Var.getClass();
        this.typeSerial0 = r42Var;
    }
}
