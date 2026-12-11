package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class us2 {

    /* JADX INFO: renamed from: a */
    public static final ts2 f17161a;

    /* JADX INFO: renamed from: b */
    public static final ts2 f17162b;

    static {
        nh3 nh3Var = nh3.f11159c;
        ts2 ts2Var = null;
        try {
            ts2Var = (ts2) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f17161a = ts2Var;
        f17162b = new ts2();
    }
}
