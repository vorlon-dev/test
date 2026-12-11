package io.flutter.plugins.firebase.auth;

import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugin.common.EventChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.C2833tg;
import p000.g01;
import p000.m21;
import p000.xx5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AuthStateChannelStreamHandler implements EventChannel.StreamHandler {
    private g01 authStateListener;
    private final FirebaseAuth firebaseAuth;

    public AuthStateChannelStreamHandler(FirebaseAuth firebaseAuth) {
        firebaseAuth.getClass();
        this.firebaseAuth = firebaseAuth;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onListen$lambda$0(AtomicBoolean atomicBoolean, Map map, EventChannel.EventSink eventSink, FirebaseAuth firebaseAuth) {
        firebaseAuth.getClass();
        if (atomicBoolean.get()) {
            atomicBoolean.set(false);
            return;
        }
        m21 m21VarM2218d = firebaseAuth.m2218d();
        if (m21VarM2218d == null) {
            map.put(Constants.USER, null);
        } else {
            PigeonParser pigeonParser = PigeonParser.INSTANCE;
            InternalUserDetails firebaseUser = pigeonParser.parseFirebaseUser(m21VarM2218d);
            firebaseUser.getClass();
            map.put(Constants.USER, pigeonParser.manuallyToList(firebaseUser));
        }
        eventSink.success(map);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        g01 g01Var = this.authStateListener;
        if (g01Var != null) {
            this.firebaseAuth.f2657c.remove(g01Var);
            this.authStateListener = null;
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        eventSink.getClass();
        HashMap map = new HashMap();
        map.put(Constants.APP_NAME, this.firebaseAuth.f2655a.getName());
        C2833tg c2833tg = new C2833tg(new AtomicBoolean(true), map, eventSink);
        this.authStateListener = c2833tg;
        FirebaseAuth firebaseAuth = this.firebaseAuth;
        firebaseAuth.f2657c.add(c2833tg);
        firebaseAuth.f2680z.execute(new xx5(firebaseAuth, c2833tg));
    }
}
