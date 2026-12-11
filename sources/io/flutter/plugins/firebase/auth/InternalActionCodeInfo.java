package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalActionCodeInfo {
    public static final Companion Companion = new Companion(null);
    private final InternalActionCodeInfoData data;
    private final ActionCodeInfoOperation operation;

    public InternalActionCodeInfo(ActionCodeInfoOperation actionCodeInfoOperation, InternalActionCodeInfoData internalActionCodeInfoData) {
        actionCodeInfoOperation.getClass();
        internalActionCodeInfoData.getClass();
        this.operation = actionCodeInfoOperation;
        this.data = internalActionCodeInfoData;
    }

    public static /* synthetic */ InternalActionCodeInfo copy$default(InternalActionCodeInfo internalActionCodeInfo, ActionCodeInfoOperation actionCodeInfoOperation, InternalActionCodeInfoData internalActionCodeInfoData, int i, Object obj) {
        if ((i & 1) != 0) {
            actionCodeInfoOperation = internalActionCodeInfo.operation;
        }
        if ((i & 2) != 0) {
            internalActionCodeInfoData = internalActionCodeInfo.data;
        }
        return internalActionCodeInfo.copy(actionCodeInfoOperation, internalActionCodeInfoData);
    }

    public final ActionCodeInfoOperation component1() {
        return this.operation;
    }

    public final InternalActionCodeInfoData component2() {
        return this.data;
    }

    public final InternalActionCodeInfo copy(ActionCodeInfoOperation actionCodeInfoOperation, InternalActionCodeInfoData internalActionCodeInfoData) {
        actionCodeInfoOperation.getClass();
        internalActionCodeInfoData.getClass();
        return new InternalActionCodeInfo(actionCodeInfoOperation, internalActionCodeInfoData);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalActionCodeInfo.class)) {
            if (this == obj) {
                return true;
            }
            InternalActionCodeInfo internalActionCodeInfo = (InternalActionCodeInfo) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.operation, internalActionCodeInfo.operation) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.data, internalActionCodeInfo.data)) {
                return true;
            }
        }
        return false;
    }

    public final InternalActionCodeInfoData getData() {
        return this.data;
    }

    public final ActionCodeInfoOperation getOperation() {
        return this.operation;
    }

    public int hashCode() {
        int iHashCode = InternalActionCodeInfo.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.operation)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.data);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.operation, this.data);
    }

    public String toString() {
        return "InternalActionCodeInfo(operation=" + this.operation + ", data=" + this.data + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalActionCodeInfo fromList(List<? extends Object> list) {
            ActionCodeInfoOperation actionCodeInfoOperation = (ActionCodeInfoOperation) ba0.m1368g(0, list);
            Object obj = list.get(1);
            obj.getClass();
            return new InternalActionCodeInfo(actionCodeInfoOperation, (InternalActionCodeInfoData) obj);
        }

        private Companion() {
        }
    }
}
