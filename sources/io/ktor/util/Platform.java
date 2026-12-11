package io.ktor.util;

import p000.AbstractC2606oe;
import p000.gs0;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Platform {

    /* JADX INFO: renamed from: io.ktor.util.Platform$Js */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2030Js extends Platform {
        private final JsPlatform jsPlatform;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2030Js(JsPlatform jsPlatform) {
            super(null);
            jsPlatform.getClass();
            this.jsPlatform = jsPlatform;
        }

        public static /* synthetic */ C2030Js copy$default(C2030Js c2030Js, JsPlatform jsPlatform, int i, Object obj) {
            if ((i & 1) != 0) {
                jsPlatform = c2030Js.jsPlatform;
            }
            return c2030Js.copy(jsPlatform);
        }

        public final JsPlatform component1() {
            return this.jsPlatform;
        }

        public final C2030Js copy(JsPlatform jsPlatform) {
            jsPlatform.getClass();
            return new C2030Js(jsPlatform);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C2030Js) && this.jsPlatform == ((C2030Js) obj).jsPlatform;
        }

        public final JsPlatform getJsPlatform() {
            return this.jsPlatform;
        }

        public int hashCode() {
            return this.jsPlatform.hashCode();
        }

        public String toString() {
            return "Js(jsPlatform=" + this.jsPlatform + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum JsPlatform {
        Browser,
        Node;

        private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());

        public static gs0 getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Jvm extends Platform {
        public static final Jvm INSTANCE = new Jvm();

        private Jvm() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Jvm);
        }

        public int hashCode() {
            return 1051825272;
        }

        public String toString() {
            return "Jvm";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Native extends Platform {
        public static final Native INSTANCE = new Native();

        private Native() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Native);
        }

        public int hashCode() {
            return -1059277600;
        }

        public String toString() {
            return "Native";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class WasmJs extends Platform {
        private final JsPlatform jsPlatform;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WasmJs(JsPlatform jsPlatform) {
            super(null);
            jsPlatform.getClass();
            this.jsPlatform = jsPlatform;
        }

        public static /* synthetic */ WasmJs copy$default(WasmJs wasmJs, JsPlatform jsPlatform, int i, Object obj) {
            if ((i & 1) != 0) {
                jsPlatform = wasmJs.jsPlatform;
            }
            return wasmJs.copy(jsPlatform);
        }

        public final JsPlatform component1() {
            return this.jsPlatform;
        }

        public final WasmJs copy(JsPlatform jsPlatform) {
            jsPlatform.getClass();
            return new WasmJs(jsPlatform);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof WasmJs) && this.jsPlatform == ((WasmJs) obj).jsPlatform;
        }

        public final JsPlatform getJsPlatform() {
            return this.jsPlatform;
        }

        public int hashCode() {
            return this.jsPlatform.hashCode();
        }

        public String toString() {
            return "WasmJs(jsPlatform=" + this.jsPlatform + ')';
        }
    }

    public /* synthetic */ Platform(si0 si0Var) {
        this();
    }

    private Platform() {
    }
}
