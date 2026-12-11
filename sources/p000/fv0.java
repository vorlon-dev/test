package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fv0 {

    /* JADX INFO: renamed from: a */
    public static final ev0 f5417a = new ev0();

    /* JADX INFO: renamed from: b */
    public static final ev0 f5418b;

    static {
        nh3 nh3Var = nh3.f11159c;
        ev0 ev0Var = null;
        try {
            ev0Var = (ev0) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f5418b = ev0Var;
    }
}
