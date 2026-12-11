package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vz3 extends v53 {

    /* JADX INFO: renamed from: e */
    public final ff1 f17998e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public vz3(String str, String str2, String str3, String str4, String str5) {
        this();
        str.getClass();
        str2.getClass();
        str4.getClass();
        str5.getClass();
        fm2.m3679E(this, "appId", str, 12);
        fm2.m3679E(this, "onesignalId", str2, 12);
        m10583G(str3);
        fm2.m3679E(this, Constants.KEY, str4, 12);
        fm2.m3679E(this, "value", str5, 12);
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
    }

    public final String getAppId() {
        String str = (String) m3693k("appId", null);
        str.getClass();
        return str;
    }

    @Override // p000.v53
    public String getApplyToRecordId() {
        return getOnesignalId();
    }

    @Override // p000.v53
    public boolean getCanStartExecute() {
        tk1 tk1Var = tk1.f16166a;
        String onesignalId = getOnesignalId();
        tk1Var.getClass();
        return !tk1.m10067b(onesignalId);
    }

    @Override // p000.v53
    public String getCreateComparisonKey() {
        return "";
    }

    @Override // p000.v53
    public ff1 getGroupComparisonType() {
        return this.f17998e;
    }

    public final String getKey() {
        String str = (String) m3693k(Constants.KEY, null);
        str.getClass();
        return str;
    }

    @Override // p000.v53
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId();
    }

    public final String getOnesignalId() {
        String str = (String) m3693k("onesignalId", null);
        str.getClass();
        return str;
    }

    public final String getValue() {
        String str = (String) m3693k("value", null);
        str.getClass();
        return str;
    }

    public vz3() {
        super("set-tag");
        this.f17998e = ff1.ALTER;
    }
}
