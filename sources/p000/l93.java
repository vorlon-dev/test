package p000;

import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class l93 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ bm3 f9743a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l93(bm3 bm3Var) {
        super(1);
        this.f9743a = bm3Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.getClass();
        gc2.C1476a c1476a = gc2.Companion;
        String strM4190D = gk5.m4190D("log_level", jSONObject);
        c1476a.getClass();
        this.f9743a.f1638a = new mn3(gc2.C1476a.m4140a(strM4190D), false, 2, null);
        return Unit.INSTANCE;
    }
}
