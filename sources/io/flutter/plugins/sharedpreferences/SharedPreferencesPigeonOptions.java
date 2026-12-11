package io.flutter.plugins.sharedpreferences;

import java.util.List;
import p000.i10;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SharedPreferencesPigeonOptions {
    public static final Companion Companion = new Companion(null);
    private final String fileName;
    private final boolean useDataStore;

    public /* synthetic */ SharedPreferencesPigeonOptions(String str, boolean z, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : str, z);
    }

    public static /* synthetic */ SharedPreferencesPigeonOptions copy$default(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sharedPreferencesPigeonOptions.fileName;
        }
        if ((i & 2) != 0) {
            z = sharedPreferencesPigeonOptions.useDataStore;
        }
        return sharedPreferencesPigeonOptions.copy(str, z);
    }

    public final String component1() {
        return this.fileName;
    }

    public final boolean component2() {
        return this.useDataStore;
    }

    public final SharedPreferencesPigeonOptions copy(String str, boolean z) {
        return new SharedPreferencesPigeonOptions(str, z);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(SharedPreferencesPigeonOptions.class)) {
            if (this == obj) {
                return true;
            }
            SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions = (SharedPreferencesPigeonOptions) obj;
            MessagesAsyncPigeonUtils messagesAsyncPigeonUtils = MessagesAsyncPigeonUtils.INSTANCE;
            if (messagesAsyncPigeonUtils.deepEquals(this.fileName, sharedPreferencesPigeonOptions.fileName) && messagesAsyncPigeonUtils.deepEquals(Boolean.valueOf(this.useDataStore), Boolean.valueOf(sharedPreferencesPigeonOptions.useDataStore))) {
                return true;
            }
        }
        return false;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final boolean getUseDataStore() {
        return this.useDataStore;
    }

    public int hashCode() {
        int iHashCode = SharedPreferencesPigeonOptions.class.hashCode() * 31;
        MessagesAsyncPigeonUtils messagesAsyncPigeonUtils = MessagesAsyncPigeonUtils.INSTANCE;
        return ((iHashCode + messagesAsyncPigeonUtils.deepHash(this.fileName)) * 31) + messagesAsyncPigeonUtils.deepHash(Boolean.valueOf(this.useDataStore));
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.fileName, Boolean.valueOf(this.useDataStore));
    }

    public String toString() {
        return "SharedPreferencesPigeonOptions(fileName=" + this.fileName + ", useDataStore=" + this.useDataStore + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final SharedPreferencesPigeonOptions fromList(List<? extends Object> list) {
            list.getClass();
            String str = (String) list.get(0);
            Object obj = list.get(1);
            obj.getClass();
            return new SharedPreferencesPigeonOptions(str, ((Boolean) obj).booleanValue());
        }

        private Companion() {
        }
    }

    public SharedPreferencesPigeonOptions(String str, boolean z) {
        this.fileName = str;
        this.useDataStore = z;
    }
}
