package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hb1 implements pk2 {

    /* JADX INFO: renamed from: b */
    public static final hb1 f6478b = new hb1(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6479a;

    public /* synthetic */ hb1(int i) {
        this.f6479a = i;
    }

    @Override // p000.pk2
    public final boolean isSupported(Class cls) {
        switch (this.f6479a) {
            case 0:
                return kb1.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // p000.pk2
    public final tk3 messageInfoFor(Class cls) {
        switch (this.f6479a) {
            case 0:
                if (!kb1.class.isAssignableFrom(cls)) {
                    C0522cg.m1952l("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (tk3) kb1.m6707d(cls.asSubclass(kb1.class)).mo3380c(3);
                } catch (Exception e) {
                    xh2.m11308n("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
