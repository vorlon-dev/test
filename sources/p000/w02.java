package p000;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class w02 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public static final w02 f18003a = new w02();

    public w02() {
        super(1);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        ii3 ii3Var = (ii3) obj;
        ii3Var.getClass();
        return new JSONObject().put("sku", ii3Var.f7237a).put("iso", ii3Var.f7238b).put("amount", ii3Var.f7239c.toString());
    }
}
