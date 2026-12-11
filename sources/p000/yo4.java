package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yo4 extends v53 {

    /* JADX INFO: renamed from: e */
    public final ff1 f19895e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yo4(String str, String str2, String str3, String str4, p94 p94Var, boolean z, String str5, o94 o94Var) {
        this();
        str.getClass();
        str2.getClass();
        str4.getClass();
        p94Var.getClass();
        str5.getClass();
        o94Var.getClass();
        fm2.m3679E(this, "appId", str, 12);
        fm2.m3679E(this, "onesignalId", str2, 12);
        m10583G(str3);
        fm2.m3679E(this, "subscriptionId", str4, 12);
        m3700z("type", p94Var.toString(), "NORMAL", false);
        fm2.m3685v(this, "enabled", z, 12);
        fm2.m3679E(this, "address", str5, 12);
        m3700z("status", o94Var.toString(), "NORMAL", false);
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

    public final String getAddress() {
        String str = (String) m3693k("address", null);
        str.getClass();
        return str;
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

    public final boolean getEnabled() {
        return m3690f("enabled", null);
    }

    @Override // p000.v53
    public ff1 getGroupComparisonType() {
        return this.f19895e;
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

    public final o94 getStatus() {
        Enum r1 = null;
        Object objM3693k = m3693k("status", null);
        if (objM3693k != null) {
            if (objM3693k instanceof o94) {
                r1 = (Enum) objM3693k;
            } else if (objM3693k instanceof String) {
                for (Enum r4 : o94.values()) {
                    if (nz1.m7903b(r4.name(), objM3693k)) {
                        r1 = r4;
                        break;
                    }
                }
            } else {
                r1 = (o94) objM3693k;
            }
        }
        o94 o94Var = (o94) r1;
        return o94Var == null ? o94.SUBSCRIBED : o94Var;
    }

    public final String getSubscriptionId() {
        String str = (String) m3693k("subscriptionId", null);
        str.getClass();
        return str;
    }

    public final p94 getType() {
        Enum r6;
        Object objM3693k = m3693k("type", null);
        if (objM3693k == null) {
            r6 = null;
            break;
        }
        if (objM3693k instanceof p94) {
            r6 = (Enum) objM3693k;
        } else if (objM3693k instanceof String) {
            Enum[] enumArrValues = p94.values();
            int length = enumArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    r6 = null;
                    break;
                }
                Enum r4 = enumArrValues[i];
                if (nz1.m7903b(r4.name(), objM3693k)) {
                    r6 = r4;
                    break;
                }
                i++;
            }
        } else {
            r6 = (p94) objM3693k;
        }
        if (r6 != null) {
            return (p94) r6;
        }
        C0522cg.m1954n("null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionType");
        return null;
    }

    public yo4() {
        super("update-subscription");
        this.f19895e = ff1.ALTER;
    }
}
