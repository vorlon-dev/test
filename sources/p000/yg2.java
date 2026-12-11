package p000;

import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yg2 implements r42 {

    /* JADX INFO: renamed from: a */
    public final r42 f19659a;

    /* JADX INFO: renamed from: b */
    public final r42 f19660b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f19661c;

    /* JADX INFO: renamed from: d */
    public final yw3 f19662d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yg2(r42 r42Var, r42 r42Var2, int i) {
        this(r42Var, r42Var2, (byte) 0);
        this.f19661c = i;
        r42Var.getClass();
        r42Var2.getClass();
        switch (i) {
            case 1:
                this(r42Var, r42Var2, (byte) 0);
                ww3[] ww3VarArr = new ww3[0];
                if (o74.m7986g1("kotlin.Pair")) {
                    C0522cg.m1952l("Blank serial names are prohibited");
                    throw null;
                }
                C1408ez c1408ez = new C1408ez("kotlin.Pair");
                C1408ez.m3484a(c1408ez, "first", r42Var.getDescriptor());
                C1408ez.m3484a(c1408ez, "second", r42Var2.getDescriptor());
                Unit unit = Unit.INSTANCE;
                this.f19662d = new yw3("kotlin.Pair", d84.f3509o, c1408ez.f4683c.size(), AbstractC2606oe.m8077c0(ww3VarArr), c1408ez);
                return;
            default:
                this.f19662d = t93.m9969d("kotlin.collections.Map.Entry", d84.f3511q, new ww3[0], new C2845ts(11, r42Var, r42Var2));
                return;
        }
    }

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        Object xg2Var;
        Object obj = AbstractC3062yw.f20064n;
        ww3 descriptor = getDescriptor();
        p50 p50VarMo3016c = nh0Var.mo3016c(descriptor);
        Object objMo3035x = obj;
        Object objMo3035x2 = objMo3035x;
        while (true) {
            int iMo6241v = p50VarMo3016c.mo6241v(getDescriptor());
            if (iMo6241v == -1) {
                if (objMo3035x == obj) {
                    throw new fx3("Element 'key' is missing");
                }
                if (objMo3035x2 == obj) {
                    throw new fx3("Element 'value' is missing");
                }
                switch (this.f19661c) {
                    case 0:
                        xg2Var = new xg2(objMo3035x, objMo3035x2);
                        break;
                    default:
                        xg2Var = new c93(objMo3035x, objMo3035x2);
                        break;
                }
                p50VarMo3016c.mo3015b(descriptor);
                return xg2Var;
            }
            if (iMo6241v == 0) {
                objMo3035x = p50VarMo3016c.mo3035x(getDescriptor(), 0, this.f19659a, null);
            } else {
                if (iMo6241v != 1) {
                    throw new fx3(n32.m7629e(iMo6241v, "Invalid index: "));
                }
                objMo3035x2 = p50VarMo3016c.mo3035x(getDescriptor(), 1, this.f19660b, null);
            }
        }
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        switch (this.f19661c) {
            case 0:
                break;
        }
        return this.f19662d;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        Object key;
        Object value;
        q50 q50VarMo10107c = tr0Var.mo10107c(getDescriptor());
        ww3 descriptor = getDescriptor();
        r42 r42Var = this.f19659a;
        int i = this.f19661c;
        switch (i) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                key = entry.getKey();
                break;
            default:
                c93 c93Var = (c93) obj;
                c93Var.getClass();
                key = c93Var.f2126a;
                break;
        }
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(descriptor, 0, r42Var, key);
        ww3 descriptor2 = getDescriptor();
        r42 r42Var2 = this.f19660b;
        switch (i) {
            case 0:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                value = entry2.getValue();
                break;
            default:
                c93 c93Var2 = (c93) obj;
                c93Var2.getClass();
                value = c93Var2.f2127b;
                break;
        }
        y64Var.m11501y(descriptor2, 1, r42Var2, value);
        y64Var.mo9036b(getDescriptor());
    }

    public yg2(r42 r42Var, r42 r42Var2, byte b) {
        this.f19659a = r42Var;
        this.f19660b = r42Var2;
    }
}
