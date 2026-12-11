package p000;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vj4 extends v53 {

    /* JADX INFO: renamed from: e */
    public final ff1 f17728e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public vj4(String str, String str2, String str3, long j, String str4, String str5) {
        this();
        str.getClass();
        str2.getClass();
        str4.getClass();
        fm2.m3679E(this, "appId", str, 12);
        fm2.m3679E(this, "onesignalId", str2, 12);
        m10583G(str3);
        fm2.m3688y(this, "timeStamp", j);
        fm2.m3683t(this, Constants.EVENT_NAME, str4, 12);
        fm2.m3678D(this, "eventProperties", str5, null, 12);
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
        return getAppId() + ".User." + getOnesignalId() + ".CustomEvent." + getEventName();
    }

    public final String getEventName() {
        String str = (String) m3693k(Constants.EVENT_NAME, null);
        str.getClass();
        return str;
    }

    public final String getEventProperties() {
        return (String) m3693k("eventProperties", null);
    }

    @Override // p000.v53
    public ff1 getGroupComparisonType() {
        return this.f17728e;
    }

    @Override // p000.v53
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId() + ".CustomEvent." + getEventName();
    }

    public final String getOnesignalId() {
        String str = (String) m3693k("onesignalId", null);
        str.getClass();
        return str;
    }

    public final long getTimeStamp() {
        Long lM3695o = m3695o("timeStamp", null);
        lM3695o.getClass();
        return lM3695o.longValue();
    }

    public vj4() {
        super("custom-event");
        this.f17728e = ff1.NONE;
    }
}
