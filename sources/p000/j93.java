package p000;

import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class j93 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ bm3 f8284a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ r93 f8285b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j93(bm3 bm3Var, r93 r93Var) {
        super(1);
        this.f8284a = bm3Var;
        this.f8285b = r93Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.getClass();
        this.f8285b.getClass();
        bm3 bm3Var = new bm3();
        bm3 bm3Var2 = new bm3();
        bm3 bm3Var3 = new bm3();
        bm3 bm3Var4 = new bm3();
        bm3 bm3Var5 = new bm3();
        bm3 bm3Var6 = new bm3();
        bm3 bm3Var7 = new bm3();
        gk5.m4211j(jSONObject, "direct", new m93(bm3Var5));
        gk5.m4211j(jSONObject, "indirect", new p93(bm3Var6, bm3Var, bm3Var2, bm3Var3, bm3Var4));
        gk5.m4211j(jSONObject, "unattributed", new q93(bm3Var7));
        this.f8284a.f1638a = new pw1((Integer) bm3Var.f1638a, (Integer) bm3Var2.f1638a, (Integer) bm3Var3.f1638a, (Integer) bm3Var4.f1638a, (Boolean) bm3Var5.f1638a, (Boolean) bm3Var6.f1638a, (Boolean) bm3Var7.f1638a);
        return Unit.INSTANCE;
    }
}
