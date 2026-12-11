package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bh2 {

    /* JADX INFO: renamed from: a */
    public static final ah2 f1542a;

    /* JADX INFO: renamed from: b */
    public static final ah2 f1543b;

    static {
        nh3 nh3Var = nh3.f11159c;
        ah2 ah2Var = null;
        try {
            ah2Var = (ah2) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f1542a = ah2Var;
        f1543b = new ah2();
    }
}
