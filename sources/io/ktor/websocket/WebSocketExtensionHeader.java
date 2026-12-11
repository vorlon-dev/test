package io.ktor.websocket;

import java.util.List;
import p000.C2561ne;
import p000.c93;
import p000.h10;
import p000.lp4;
import p000.o74;
import p000.qw3;
import p000.tw3;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebSocketExtensionHeader {
    private final String name;
    private final List<String> parameters;

    public WebSocketExtensionHeader(String str, List<String> list) {
        str.getClass();
        list.getClass();
        this.name = str;
        this.parameters = list;
    }

    private final String parametersToString() {
        return this.parameters.isEmpty() ? "" : "; ".concat(h10.m4367I0(this.parameters, ";", null, null, null, 62));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c93 parseParameters$lambda$0(String str) {
        str.getClass();
        int iM7983d1 = o74.m7983d1(str, '=', 0, 6);
        if (iM7983d1 < 0) {
            return new c93(str, "");
        }
        String strM8005z1 = o74.m8005z1(str, w95.m10964z(0, iM7983d1));
        int i = iM7983d1 + 1;
        return new c93(strM8005z1, i < str.length() ? str.substring(i) : "");
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getParameters() {
        return this.parameters;
    }

    public final qw3 parseParameters() {
        List<String> list = this.parameters;
        list.getClass();
        return tw3.m10161T(new C2561ne(list, 1), new lp4(3));
    }

    public String toString() {
        return this.name + ' ' + parametersToString();
    }
}
