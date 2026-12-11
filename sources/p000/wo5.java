package p000;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wo5 implements Callable {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ wo5 f18487b = new wo5(0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ wo5 f18488c = new wo5(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18489a;

    public /* synthetic */ wo5(int i) {
        this.f18489a = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f18489a) {
            case 0:
                k06 k06Var = new k06("internal.platform", 4);
                k06Var.f15407b.put("getVersion", new k06("getVersion", 3));
                return k06Var;
            default:
                return null;
        }
    }
}
