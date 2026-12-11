package p000;

import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class m93 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ bm3 f10421a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m93(bm3 bm3Var) {
        super(1);
        this.f10421a = bm3Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.getClass();
        this.f10421a.f1638a = gk5.m4221y("enabled", jSONObject);
        return Unit.INSTANCE;
    }
}
