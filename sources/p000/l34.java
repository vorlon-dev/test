package p000;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class l34 extends lm2 {

    /* JADX INFO: renamed from: f */
    public final l91 f9649f;

    public /* synthetic */ l34(l91 l91Var, String str, lo1 lo1Var, int i, si0 si0Var) {
        this(l91Var, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : lo1Var);
    }

    @Override // p000.om1
    /* JADX INFO: renamed from: g */
    public final fm2 mo7073g(JSONObject jSONObject) {
        fm2 fm2Var = (fm2) this.f9649f.invoke();
        if (jSONObject != null) {
            fm2Var.m3697q(jSONObject);
        }
        return fm2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l34(l91 l91Var, String str, lo1 lo1Var) {
        super(str, lo1Var);
        l91Var.getClass();
        this.f9649f = l91Var;
        m7278j();
    }
}
