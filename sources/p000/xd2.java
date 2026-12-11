package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xd2 extends v53 {

    /* JADX INFO: renamed from: e */
    public final ff1 f18912e;

    /* JADX INFO: renamed from: f */
    public final boolean f18913f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xd2(String str, String str2, String str3, String str4) {
        this();
        str.getClass();
        str2.getClass();
        str4.getClass();
        fm2.m3679E(this, "appId", str, 12);
        fm2.m3679E(this, "onesignalId", str2, 12);
        m10583G(str3);
        fm2.m3679E(this, "subscriptionId", str4, 12);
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
        return this.f18913f;
    }

    @Override // p000.v53
    public String getCreateComparisonKey() {
        return getAppId() + ".Subscription." + getSubscriptionId() + ".Login";
    }

    @Override // p000.v53
    public ff1 getGroupComparisonType() {
        return this.f18912e;
    }

    @Override // p000.v53
    public String getModifyComparisonKey() {
        return getAppId() + ".Subscription." + getSubscriptionId() + ".Login";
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

    public xd2() {
        super("login-user-from-subscription");
        this.f18912e = ff1.NONE;
        this.f18913f = true;
    }
}
