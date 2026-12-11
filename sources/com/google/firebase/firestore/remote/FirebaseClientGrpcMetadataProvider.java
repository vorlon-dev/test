package com.google.firebase.firestore.remote;

import java.util.BitSet;
import p000.aj0;
import p000.al2;
import p000.ba0;
import p000.cl2;
import p000.fl2;
import p000.jg1;
import p000.jk0;
import p000.lg1;
import p000.uh3;
import p000.x11;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseClientGrpcMetadataProvider implements GrpcMetadataProvider {
    private static final cl2 GMP_APP_ID_HEADER;
    private static final cl2 HEART_BEAT_HEADER;
    private static final String HEART_BEAT_TAG = "fire-fst";
    private static final cl2 USER_AGENT_HEADER;
    private final x11 firebaseOptions;
    private final uh3 heartBeatInfoProvider;
    private final uh3 userAgentPublisherProvider;

    static {
        jg1 jg1Var = fl2.f5120d;
        BitSet bitSet = cl2.f2350d;
        HEART_BEAT_HEADER = new al2("x-firebase-client-log-type", jg1Var);
        USER_AGENT_HEADER = new al2("x-firebase-client", jg1Var);
        GMP_APP_ID_HEADER = new al2("x-firebase-gmpid", jg1Var);
    }

    public FirebaseClientGrpcMetadataProvider(uh3 uh3Var, uh3 uh3Var2, x11 x11Var) {
        this.userAgentPublisherProvider = uh3Var;
        this.heartBeatInfoProvider = uh3Var2;
        this.firebaseOptions = x11Var;
    }

    private void maybeAddGmpAppId(fl2 fl2Var) {
        x11 x11Var = this.firebaseOptions;
        if (x11Var == null) {
            return;
        }
        String str = x11Var.f18661b;
        if (str.length() != 0) {
            fl2Var.m3668f(GMP_APP_ID_HEADER, str);
        }
    }

    @Override // com.google.firebase.firestore.remote.GrpcMetadataProvider
    public void updateMetadata(fl2 fl2Var) {
        if (this.heartBeatInfoProvider.get() == null || this.userAgentPublisherProvider.get() == null) {
            return;
        }
        int iM1357C = ba0.m1357C(((aj0) ((lg1) this.heartBeatInfoProvider.get())).m387a());
        if (iM1357C != 0) {
            fl2Var.m3668f(HEART_BEAT_HEADER, Integer.toString(iM1357C));
        }
        fl2Var.m3668f(USER_AGENT_HEADER, ((jk0) this.userAgentPublisherProvider.get()).m6526a());
        maybeAddGmpAppId(fl2Var);
    }
}
