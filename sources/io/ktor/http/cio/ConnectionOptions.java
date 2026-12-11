package io.ktor.http.cio;

import io.ktor.http.cio.internals.AsciiCharTree;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p000.C2440ky;
import p000.C2996xd;
import p000.c93;
import p000.h10;
import p000.i10;
import p000.mr0;
import p000.n32;
import p000.nz1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ConnectionOptions {
    private static final ConnectionOptions Close;
    public static final Companion Companion = new Companion(null);
    private static final ConnectionOptions KeepAlive;
    private static final ConnectionOptions Upgrade;
    private static final AsciiCharTree<c93> knownTypes;
    private final boolean close;
    private final List<String> extraOptions;
    private final boolean keepAlive;
    private final boolean upgrade;

    static {
        boolean z = false;
        ConnectionOptions connectionOptions = new ConnectionOptions(true, z, false, null, 14, null);
        Close = connectionOptions;
        boolean z2 = false;
        ConnectionOptions connectionOptions2 = new ConnectionOptions(z, true, z2, null, 13, null);
        KeepAlive = connectionOptions2;
        ConnectionOptions connectionOptions3 = new ConnectionOptions(false, z2, true, null, 11, null);
        Upgrade = connectionOptions3;
        knownTypes = AsciiCharTree.Companion.build(i10.m4763p0(new c93("close", connectionOptions), new c93("keep-alive", connectionOptions2), new c93("upgrade", connectionOptions3)), new C2440ky(2), new C2996xd(7));
    }

    public /* synthetic */ ConnectionOptions(boolean z, boolean z2, boolean z3, List list, int i, si0 si0Var) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? mr0.f10746a : list);
    }

    private final String buildToString() throws IOException {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList(this.extraOptions.size() + 3);
        if (this.close) {
            arrayList.add("close");
        }
        if (this.keepAlive) {
            arrayList.add("keep-alive");
        }
        if (this.upgrade) {
            arrayList.add("Upgrade");
        }
        if (!this.extraOptions.isEmpty()) {
            arrayList.addAll(this.extraOptions);
        }
        h10.m4366H0(arrayList, sb, null, null, 126);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int knownTypes$lambda$1(c93 c93Var) {
        c93Var.getClass();
        return ((String) c93Var.f2126a).length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final char knownTypes$lambda$2(c93 c93Var, int i) {
        c93Var.getClass();
        return ((String) c93Var.f2126a).charAt(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ConnectionOptions.class != obj.getClass()) {
            return false;
        }
        ConnectionOptions connectionOptions = (ConnectionOptions) obj;
        return this.close == connectionOptions.close && this.keepAlive == connectionOptions.keepAlive && this.upgrade == connectionOptions.upgrade && nz1.m7903b(this.extraOptions, connectionOptions.extraOptions);
    }

    public final boolean getClose() {
        return this.close;
    }

    public final List<String> getExtraOptions() {
        return this.extraOptions;
    }

    public final boolean getKeepAlive() {
        return this.keepAlive;
    }

    public final boolean getUpgrade() {
        return this.upgrade;
    }

    public int hashCode() {
        return this.extraOptions.hashCode() + n32.m7626b(n32.m7626b(Boolean.hashCode(this.close) * 31, 31, this.keepAlive), 31, this.upgrade);
    }

    public String toString() {
        if (!this.extraOptions.isEmpty()) {
            return buildToString();
        }
        boolean z = this.close;
        if (z && !this.keepAlive && !this.upgrade) {
            return "close";
        }
        if (z || !this.keepAlive || this.upgrade) {
            return (!z && this.keepAlive && this.upgrade) ? "keep-alive, Upgrade" : buildToString();
        }
        return "keep-alive";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean parse$lambda$0(char c, int i) {
            return false;
        }

        private final ConnectionOptions parseSlow(CharSequence charSequence) {
            int length = charSequence.length();
            ConnectionOptions keepAlive = null;
            ArrayList arrayList = null;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                while (true) {
                    char cCharAt = charSequence.charAt(i);
                    if (cCharAt != ' ' && cCharAt != ',') {
                        i2 = i;
                        i = i2;
                        break;
                    }
                    i++;
                    if (i >= length) {
                        i = i;
                        break;
                    }
                }
                while (i < length) {
                    char cCharAt2 = charSequence.charAt(i);
                    if (cCharAt2 == ' ' || cCharAt2 == ',') {
                        break;
                    }
                    i++;
                }
                c93 c93Var = (c93) h10.m4379U0(ConnectionOptions.knownTypes.search(charSequence, i2, i, true, new C2996xd(8)));
                if (c93Var == null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(i2, i).toString());
                } else {
                    Object obj = c93Var.f2127b;
                    if (keepAlive == null) {
                        keepAlive = (ConnectionOptions) obj;
                    } else {
                        boolean z = true;
                        boolean z2 = keepAlive.getClose() || ((ConnectionOptions) obj).getClose();
                        boolean z3 = keepAlive.getKeepAlive() || ((ConnectionOptions) obj).getKeepAlive();
                        if (!keepAlive.getUpgrade() && !((ConnectionOptions) obj).getUpgrade()) {
                            z = false;
                        }
                        keepAlive = new ConnectionOptions(z2, z3, z, mr0.f10746a);
                    }
                }
            }
            if (keepAlive == null) {
                keepAlive = getKeepAlive();
            }
            return arrayList == null ? keepAlive : new ConnectionOptions(keepAlive.getClose(), keepAlive.getKeepAlive(), keepAlive.getUpgrade(), arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean parseSlow$lambda$1(char c, int i) {
            return false;
        }

        public final ConnectionOptions getClose() {
            return ConnectionOptions.Close;
        }

        public final ConnectionOptions getKeepAlive() {
            return ConnectionOptions.KeepAlive;
        }

        public final ConnectionOptions getUpgrade() {
            return ConnectionOptions.Upgrade;
        }

        public final ConnectionOptions parse(CharSequence charSequence) {
            if (charSequence == null) {
                return null;
            }
            List listSearch$default = AsciiCharTree.search$default(ConnectionOptions.knownTypes, charSequence, 0, 0, true, new C2996xd(9), 6, null);
            return listSearch$default.size() == 1 ? (ConnectionOptions) ((c93) listSearch$default.get(0)).f2127b : parseSlow(charSequence);
        }

        private Companion() {
        }
    }

    public ConnectionOptions(boolean z, boolean z2, boolean z3, List<String> list) {
        list.getClass();
        this.close = z;
        this.keepAlive = z2;
        this.upgrade = z3;
        this.extraOptions = list;
    }

    public ConnectionOptions() {
        this(false, false, false, null, 15, null);
    }
}
