package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.ba0;
import p000.jd1;
import p000.n32;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalMultiFactorSession {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: id */
    private final String f7368id;

    public InternalMultiFactorSession(String str) {
        str.getClass();
        this.f7368id = str;
    }

    public static /* synthetic */ InternalMultiFactorSession copy$default(InternalMultiFactorSession internalMultiFactorSession, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalMultiFactorSession.f7368id;
        }
        return internalMultiFactorSession.copy(str);
    }

    public final String component1() {
        return this.f7368id;
    }

    public final InternalMultiFactorSession copy(String str) {
        str.getClass();
        return new InternalMultiFactorSession(str);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(InternalMultiFactorSession.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.deepEquals(this.f7368id, ((InternalMultiFactorSession) obj).f7368id);
    }

    public final String getId() {
        return this.f7368id;
    }

    public int hashCode() {
        return (InternalMultiFactorSession.class.hashCode() * 31) + GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.deepHash(this.f7368id);
    }

    public final List<Object> toList() {
        return jd1.m6413S(this.f7368id);
    }

    public String toString() {
        return n32.m7633i("InternalMultiFactorSession(id=", this.f7368id, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalMultiFactorSession fromList(List<? extends Object> list) {
            return new InternalMultiFactorSession((String) ba0.m1368g(0, list));
        }

        private Companion() {
        }
    }
}
