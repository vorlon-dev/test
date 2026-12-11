package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class d94 extends mm2 {
    public static final C1306a Companion = new C1306a(null);

    /* JADX INFO: renamed from: c */
    public final mq1 f3531c;

    /* JADX INFO: renamed from: d */
    public final g60 f3532d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d94(c94 c94Var, co1 co1Var, mq1 mq1Var, g60 g60Var) {
        super(c94Var, co1Var);
        c94Var.getClass();
        co1Var.getClass();
        mq1Var.getClass();
        g60Var.getClass();
        this.f3531c = mq1Var;
        this.f3532d = g60Var;
    }

    @Override // p000.mm2
    /* JADX INFO: renamed from: L */
    public final tl0 mo2929L(fm2 fm2Var) {
        b94 b94Var = (b94) fm2Var;
        b94Var.getClass();
        String appId = ((e60) this.f3532d.m10556a()).getAppId();
        mq1 mq1Var = this.f3531c;
        return new tl0(appId, ((lq1) mq1Var.m10556a()).getOnesignalId(), ((lq1) mq1Var.m10556a()).getExternalId(), b94Var.getId());
    }

    @Override // p000.mm2
    /* JADX INFO: renamed from: Q */
    public final v53 mo2930Q(fm2 fm2Var, String str, String str2, Object obj) {
        b94 b94Var = (b94) fm2Var;
        Companion.getClass();
        c93 c93VarM2932a = C1306a.m2932a(b94Var);
        String appId = ((e60) this.f3532d.m10556a()).getAppId();
        mq1 mq1Var = this.f3531c;
        return new yo4(appId, ((lq1) mq1Var.m10556a()).getOnesignalId(), ((lq1) mq1Var.m10556a()).getExternalId(), b94Var.getId(), b94Var.getType(), ((Boolean) c93VarM2932a.f2126a).booleanValue(), b94Var.getAddress(), (o94) c93VarM2932a.f2127b);
    }

    @Override // p000.mm2
    /* JADX INFO: renamed from: z */
    public final ld0 mo2931z(fm2 fm2Var) {
        b94 b94Var = (b94) fm2Var;
        b94Var.getClass();
        Companion.getClass();
        c93 c93VarM2932a = C1306a.m2932a(b94Var);
        String appId = ((e60) this.f3532d.m10556a()).getAppId();
        mq1 mq1Var = this.f3531c;
        return new ld0(appId, ((lq1) mq1Var.m10556a()).getOnesignalId(), ((lq1) mq1Var.m10556a()).getExternalId(), b94Var.getId(), b94Var.getType(), ((Boolean) c93VarM2932a.f2126a).booleanValue(), b94Var.getAddress(), (o94) c93VarM2932a.f2127b);
    }

    /* JADX INFO: renamed from: d94$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1306a {
        public /* synthetic */ C1306a(si0 si0Var) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0043  */
        /* JADX WARN: Code duplicated, block: B:18:0x0049  */
        /* JADX WARN: Code duplicated, block: B:20:0x004d  */
        /* JADX INFO: renamed from: a */
        public static c93 m2932a(b94 b94Var) {
            o94 status;
            b94Var.getClass();
            if (b94Var.isDisabledInternally()) {
                return new c93(Boolean.FALSE, o94.UNSUBSCRIBE);
            }
            o94.C2597a c2597a = o94.Companion;
            Integer numValueOf = Integer.valueOf(b94Var.getRemoteDisabledReason());
            c2597a.getClass();
            o94 o94VarM8015b = o94.C2597a.m8015b(numValueOf);
            boolean z = false;
            if (o94VarM8015b == null) {
                if (b94Var.getOptedIn()) {
                    o94 status2 = b94Var.getStatus();
                    o94 o94Var = o94.SUBSCRIBED;
                    if (status2 != o94Var || b94Var.getAddress().length() <= 0) {
                        if (b94Var.getOptedIn()) {
                            status = b94Var.getStatus();
                        } else {
                            status = o94.UNSUBSCRIBE;
                        }
                        o94VarM8015b = status;
                    } else {
                        z = true;
                        o94VarM8015b = o94Var;
                    }
                } else {
                    if (b94Var.getOptedIn()) {
                        status = o94.UNSUBSCRIBE;
                    } else {
                        status = b94Var.getStatus();
                    }
                    o94VarM8015b = status;
                }
            }
            return new c93(Boolean.valueOf(z), o94VarM8015b);
        }

        private C1306a() {
        }
    }
}
