package p000;

import kotlin.Unit;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class a83 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ JSONArray f150a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f151b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a83(JSONArray jSONArray, String str) {
        super(1);
        this.f150a = jSONArray;
        this.f151b = str;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        bh0 bh0Var = (bh0) obj;
        bh0Var.getClass();
        if (bh0Var.f1537a.getCount() == 0) {
            this.f150a.put(this.f151b);
        }
        return Unit.INSTANCE;
    }
}
