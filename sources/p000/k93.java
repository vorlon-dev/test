package p000;

import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class k93 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ bm3 f9034a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k93(bm3 bm3Var) {
        super(1);
        this.f9034a = bm3Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.getClass();
        String strM4190D = gk5.m4190D("api_key", jSONObject);
        this.f9034a.f1638a = new xv0(gk5.m4190D("project_id", jSONObject), gk5.m4190D("app_id", jSONObject), strM4190D);
        return Unit.INSTANCE;
    }
}
