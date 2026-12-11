package p000;

import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class p93 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ bm3 f13261a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ bm3 f13262b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ bm3 f13263c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ bm3 f13264d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ bm3 f13265e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p93(bm3 bm3Var, bm3 bm3Var2, bm3 bm3Var3, bm3 bm3Var4, bm3 bm3Var5) {
        super(1);
        this.f13261a = bm3Var;
        this.f13262b = bm3Var2;
        this.f13263c = bm3Var3;
        this.f13264d = bm3Var4;
        this.f13265e = bm3Var5;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.getClass();
        this.f13261a.f1638a = gk5.m4221y("enabled", jSONObject);
        gk5.m4211j(jSONObject, "notification_attribution", new n93(this.f13262b, this.f13263c));
        gk5.m4211j(jSONObject, "in_app_message_attribution", new o93(this.f13264d, this.f13265e));
        return Unit.INSTANCE;
    }
}
