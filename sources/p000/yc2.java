package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface yc2 {
    /* JADX INFO: renamed from: a */
    boolean mo4272a();

    /* JADX INFO: renamed from: b */
    boolean mo4273b();

    /* JADX INFO: renamed from: c */
    boolean mo4274c();

    /* JADX INFO: renamed from: d */
    boolean mo4275d();

    /* JADX INFO: renamed from: e */
    void mo4276e(String str, Throwable th);

    /* JADX INFO: renamed from: f */
    boolean mo4277f();

    /* JADX INFO: renamed from: g */
    void mo4278g(String str);

    /* JADX INFO: renamed from: h */
    void mo4279h(String str);

    /* JADX INFO: renamed from: i */
    default boolean mo9172i(int i) {
        char c;
        String str;
        if (i == 1) {
            c = '(';
        } else if (i == 2) {
            c = 30;
        } else if (i == 3) {
            c = 20;
        } else if (i == 4) {
            c = '\n';
        } else {
            if (i != 5) {
                throw null;
            }
            c = 0;
        }
        if (c == 0) {
            return mo4275d();
        }
        if (c == '\n') {
            return mo4273b();
        }
        if (c == 20) {
            return mo4274c();
        }
        if (c == 30) {
            return mo4272a();
        }
        if (c == '(') {
            return mo4277f();
        }
        if (i == 1) {
            str = "ERROR";
        } else if (i == 2) {
            str = "WARN";
        } else if (i == 3) {
            str = "INFO";
        } else if (i != 4) {
            str = i != 5 ? "null" : "TRACE";
        } else {
            str = "DEBUG";
        }
        qg1.m9208p(str, "] not recognized.", "Level [");
        return false;
    }
}
