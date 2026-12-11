package p000;

import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class n93 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ bm3 f11037a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ bm3 f11038b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n93(bm3 bm3Var, bm3 bm3Var2) {
        super(1);
        this.f11037a = bm3Var;
        this.f11038b = bm3Var2;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.getClass();
        this.f11037a.f1638a = gk5.m4187A("minutes_since_displayed", jSONObject);
        this.f11038b.f1638a = gk5.m4187A("limit", jSONObject);
        return Unit.INSTANCE;
    }
}
