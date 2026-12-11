package io.flutter.plugins.firebase.auth;

import p000.AbstractC2606oe;
import p000.gs0;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public enum ActionCodeInfoOperation {
    UNKNOWN(0),
    PASSWORD_RESET(1),
    VERIFY_EMAIL(2),
    RECOVER_EMAIL(3),
    EMAIL_SIGN_IN(4),
    VERIFY_AND_CHANGE_EMAIL(5),
    REVERT_SECOND_FACTOR_ADDITION(6);

    private final int raw;
    private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());
    public static final Companion Companion = new Companion(null);

    ActionCodeInfoOperation(int i) {
        this.raw = i;
    }

    public static gs0 getEntries() {
        return $ENTRIES;
    }

    public final int getRaw() {
        return this.raw;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final ActionCodeInfoOperation ofRaw(int i) {
            for (ActionCodeInfoOperation actionCodeInfoOperation : ActionCodeInfoOperation.values()) {
                if (actionCodeInfoOperation.getRaw() == i) {
                    return actionCodeInfoOperation;
                }
            }
            return null;
        }

        private Companion() {
        }
    }
}
