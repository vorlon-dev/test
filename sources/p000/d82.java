package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d82 {

    /* JADX INFO: renamed from: a */
    public static final c82 f3505a;

    /* JADX INFO: renamed from: b */
    public static final c82 f3506b;

    static {
        nh3 nh3Var = nh3.f11159c;
        c82 c82Var = null;
        try {
            c82Var = (c82) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f3505a = c82Var;
        f3506b = new c82();
    }
}
