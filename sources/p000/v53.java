package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class v53 extends fm2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v53(String str) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        str.getClass();
        fm2.m3679E(this, "name", str, 12);
    }

    /* JADX INFO: renamed from: G */
    public final void m10583G(String str) {
        fm2.m3678D(this, "externalId", str, null, 12);
    }

    /* JADX INFO: renamed from: H */
    public void mo397H(Map map) {
        map.getClass();
    }

    public abstract String getApplyToRecordId();

    public abstract boolean getCanStartExecute();

    public abstract String getCreateComparisonKey();

    public final String getExternalId() {
        return (String) m3693k("externalId", null);
    }

    public abstract ff1 getGroupComparisonType();

    public abstract String getModifyComparisonKey();

    public final String getName() {
        String str = (String) m3693k("name", null);
        str.getClass();
        return str;
    }

    public boolean getRequiresJwt() {
        return true;
    }

    public String toString() {
        String string = m3689F().toString();
        string.getClass();
        return string;
    }
}
