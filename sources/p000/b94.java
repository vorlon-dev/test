package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class b94 extends fm2 {

    /* JADX INFO: renamed from: e */
    public volatile boolean f1390e;

    /* JADX INFO: renamed from: b94$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0464a extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C0464a f1391a = new C0464a();

        public C0464a() {
            super(0);
        }

        @Override // p000.l91
        public final /* bridge */ /* synthetic */ Object invoke() {
            return "";
        }
    }

    /* JADX INFO: renamed from: b94$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0465b extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C0465b f1392a = new C0465b();

        public C0465b() {
            super(0);
        }

        @Override // p000.l91
        public final /* bridge */ /* synthetic */ Object invoke() {
            return "";
        }
    }

    /* JADX INFO: renamed from: b94$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0466c extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C0466c f1393a = new C0466c();

        public C0466c() {
            super(0);
        }

        @Override // p000.l91
        public final /* bridge */ /* synthetic */ Object invoke() {
            return "";
        }
    }

    /* JADX INFO: renamed from: b94$d */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0467d extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C0467d f1394a = new C0467d();

        public C0467d() {
            super(0);
        }

        @Override // p000.l91
        public final /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: b94$e */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0468e extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C0468e f1395a = new C0468e();

        public C0468e() {
            super(0);
        }

        @Override // p000.l91
        public final /* bridge */ /* synthetic */ Object invoke() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: b94$f */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0469f extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C0469f f1396a = new C0469f();

        public C0469f() {
            super(0);
        }

        @Override // p000.l91
        public final /* bridge */ /* synthetic */ Object invoke() {
            return "";
        }
    }

    public b94() {
        super(null, null, 3, null);
    }

    /* JADX INFO: renamed from: G */
    public final void m1348G(boolean z) {
        fm2.m3685v(this, "optedIn", z, 12);
    }

    /* JADX INFO: renamed from: H */
    public final void m1349H(String str) {
        str.getClass();
        fm2.m3679E(this, "sdk", str, 12);
    }

    /* JADX INFO: renamed from: I */
    public final void m1350I(o94 o94Var) {
        o94Var.getClass();
        m3700z("status", o94Var.toString(), "NORMAL", false);
    }

    /* JADX INFO: renamed from: J */
    public final void m1351J(p94 p94Var) {
        p94Var.getClass();
        m3700z("type", p94Var.toString(), "NORMAL", false);
    }

    public final String getAddress() {
        String str = (String) m3693k("address", null);
        str.getClass();
        return str;
    }

    public final String getAppVersion() {
        return m3696p("appVersion", C0464a.f1391a);
    }

    public final String getCarrier() {
        return m3696p("carrier", C0465b.f1392a);
    }

    public final String getDeviceOS() {
        return m3696p("deviceOS", C0466c.f1393a);
    }

    public final boolean getOptedIn() {
        return m3690f("optedIn", null);
    }

    public final boolean getRemoteDisableClearedByUser() {
        return this.f1390e;
    }

    public final int getRemoteDisabledReason() {
        return m3691i("remoteDisabledReason", C0468e.f1395a);
    }

    public final String getSdk() {
        return m3696p("sdk", C0469f.f1396a);
    }

    public final o94 getStatus() {
        Enum r3 = null;
        if (!this.f5136c.containsKey("status")) {
            o94 o94Var = o94.SUBSCRIBED;
            m3700z("status", o94Var != null ? o94Var.toString() : null, "NORMAL", false);
        }
        Object objM3693k = m3693k("status", null);
        if (objM3693k != null) {
            if (objM3693k instanceof o94) {
                r3 = (Enum) objM3693k;
            } else if (objM3693k instanceof String) {
                for (Enum r4 : o94.values()) {
                    if (nz1.m7903b(r4.name(), objM3693k)) {
                        r3 = r4;
                        break;
                    }
                }
            } else {
                r3 = (o94) objM3693k;
            }
        }
        o94 o94Var2 = (o94) r3;
        return o94Var2 == null ? o94.SUBSCRIBED : o94Var2;
    }

    public final p94 getType() {
        Enum r6;
        Object objM3693k = m3693k("type", null);
        if (objM3693k == null) {
            r6 = null;
            break;
        }
        if (objM3693k instanceof p94) {
            r6 = (Enum) objM3693k;
        } else if (objM3693k instanceof String) {
            Enum[] enumArrValues = p94.values();
            int length = enumArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    r6 = null;
                    break;
                }
                Enum r4 = enumArrValues[i];
                if (nz1.m7903b(r4.name(), objM3693k)) {
                    r6 = r4;
                    break;
                }
                i++;
            }
        } else {
            r6 = (p94) objM3693k;
        }
        if (r6 != null) {
            return (p94) r6;
        }
        C0522cg.m1954n("null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionType");
        return null;
    }

    public final boolean isDisabledInternally() {
        return m3690f("isDisabledInternally", C0467d.f1394a);
    }
}
