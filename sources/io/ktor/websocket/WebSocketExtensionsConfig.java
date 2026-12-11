package io.ktor.websocket;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import p000.C0522cg;
import p000.is0;
import p000.j10;
import p000.l91;
import p000.lp4;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebSocketExtensionsConfig {
    private final List<l91> installers = new ArrayList();
    private final Boolean[] rcv;

    public WebSocketExtensionsConfig() {
        Boolean bool = Boolean.FALSE;
        this.rcv = new Boolean[]{bool, bool, bool};
    }

    private final void checkConflicts(WebSocketExtensionFactory<?, ?> webSocketExtensionFactory) {
        boolean z = true;
        if ((!webSocketExtensionFactory.getRsv1() || !this.rcv[1].booleanValue()) && ((!webSocketExtensionFactory.getRsv2() || !this.rcv[2].booleanValue()) && (!webSocketExtensionFactory.getRsv3() || !this.rcv[3].booleanValue()))) {
            z = false;
        }
        if (z) {
            C0522cg.m1953m("Failed to install extension. Please check configured extensions for conflicts.");
        }
    }

    public static /* synthetic */ void install$default(WebSocketExtensionsConfig webSocketExtensionsConfig, WebSocketExtensionFactory webSocketExtensionFactory, n91 n91Var, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new lp4(4);
        }
        webSocketExtensionsConfig.install(webSocketExtensionFactory, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit install$lambda$0(Object obj) {
        obj.getClass();
        return Unit.INSTANCE;
    }

    public final List<WebSocketExtension<?>> build() {
        List<l91> list = this.installers;
        ArrayList arrayList = new ArrayList(j10.m6215t0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((WebSocketExtension) ((l91) it.next()).invoke());
        }
        return arrayList;
    }

    public final <ConfigType> void install(WebSocketExtensionFactory<ConfigType, ?> webSocketExtensionFactory, n91 n91Var) {
        webSocketExtensionFactory.getClass();
        n91Var.getClass();
        checkConflicts(webSocketExtensionFactory);
        this.installers.add(new is0(13, webSocketExtensionFactory, n91Var));
    }
}
