package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zy3 extends fm2 {

    /* JADX INFO: renamed from: zy3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3116a extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C3116a f20846a = new C3116a();

        public C3116a() {
            super(0);
        }

        @Override // p000.l91
        public final /* bridge */ /* synthetic */ Object invoke() {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: zy3$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3117b extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C3117b f20847a = new C3117b();

        public C3117b() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: zy3$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3118c extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C3118c f20848a = new C3118c();

        public C3118c() {
            super(0);
        }

        @Override // p000.l91
        public final /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: zy3$d */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3119d extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C3119d f20849a = new C3119d();

        public C3119d() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public zy3() {
        super(null, null, 3, null);
    }

    public final long getActiveDuration() {
        return m3692j("activeDuration", C3116a.f20846a);
    }

    public final long getFocusTime() {
        return m3692j("focusTime", C3117b.f20847a);
    }

    public final String getSessionId() {
        String str = (String) m3693k("sessionId", null);
        str.getClass();
        return str;
    }

    public final long getStartTime() {
        return m3692j("startTime", C3119d.f20849a);
    }

    public final boolean isValid() {
        return m3690f("isValid", C3118c.f20848a);
    }
}
