package p000;

import java.util.Map;
import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class y02 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Map f19315a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y02(Map<String, ? extends Object> map) {
        super(1);
        this.f19315a = map;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.getClass();
        gk5.m4219v(jSONObject, this.f19315a);
        return Unit.INSTANCE;
    }
}
