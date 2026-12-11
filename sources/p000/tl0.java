package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tl0 extends v53 {

    /* JADX INFO: renamed from: e */
    public final ff1 f16248e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tl0(String str, String str2, String str3, String str4) {
        this();
        str.getClass();
        str2.getClass();
        str4.getClass();
        fm2.m3679E(this, "appId", str, 12);
        fm2.m3679E(this, "onesignalId", str2, 12);
        m10583G(str3);
        fm2.m3679E(this, "subscriptionId", str4, 12);
    }

    @Override // p000.v53
    /* JADX INFO: renamed from: H */
    public final void mo397H(Map map) {
        map.getClass();
        if (map.containsKey(getOnesignalId())) {
            Object obj = map.get(getOnesignalId());
            obj.getClass();
            fm2.m3679E(this, "onesignalId", (String) obj, 12);
        }
        if (map.containsKey(getSubscriptionId())) {
            Object obj2 = map.get(getSubscriptionId());
            obj2.getClass();
            fm2.m3679E(this, "subscriptionId", (String) obj2, 12);
        }
    }

    public final String getAppId() {
        String str = (String) m3693k("appId", null);
        str.getClass();
        return str;
    }

    @Override // p000.v53
    public String getApplyToRecordId() {
        return getSubscriptionId();
    }

    @Override // p000.v53
    public boolean getCanStartExecute() {
        tk1 tk1Var = tk1.f16166a;
        String onesignalId = getOnesignalId();
        tk1Var.getClass();
        return (tk1.m10067b(onesignalId) || tk1.m10067b(getSubscriptionId())) ? false : true;
    }

    @Override // p000.v53
    public String getCreateComparisonKey() {
        return getAppId() + ".User." + getOnesignalId();
    }

    @Override // p000.v53
    public ff1 getGroupComparisonType() {
        return this.f16248e;
    }

    @Override // p000.v53
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId() + ".Subscription." + getSubscriptionId();
    }

    public final String getOnesignalId() {
        String str = (String) m3693k("onesignalId", null);
        str.getClass();
        return str;
    }

    public final String getSubscriptionId() {
        String str = (String) m3693k("subscriptionId", null);
        str.getClass();
        return str;
    }

    public tl0() {
        super("delete-subscription");
        this.f16248e = ff1.NONE;
    }
}
