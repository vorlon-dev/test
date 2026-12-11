package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lq1 extends ch2 {
    /* JADX WARN: Multi-variable type inference failed */
    public lq1() {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // p000.ch2, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof String) {
            return super.containsValue((String) obj);
        }
        return false;
    }

    public final String getExternalId() {
        return (String) m3693k("external_id", null);
    }

    public final String getOnesignalId() {
        String str = (String) m3693k("onesignal_id", null);
        str.getClass();
        return str;
    }
}
