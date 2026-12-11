package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.events.EventDefinition;
import kotlin.Unit;
import p000.C2381jt;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MonitoringEvent<Param, Event extends EventDefinition<Param>> implements ClientHook<n91> {
    private final Event event;

    public MonitoringEvent(Event event) {
        event.getClass();
        this.event = event;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit install$lambda$0(n91 n91Var, Object obj) {
        obj.getClass();
        n91Var.invoke(obj);
        return Unit.INSTANCE;
    }

    @Override // io.ktor.client.plugins.api.ClientHook
    public void install(HttpClient httpClient, n91 n91Var) {
        httpClient.getClass();
        n91Var.getClass();
        httpClient.getMonitor().subscribe(this.event, new C2381jt(7, n91Var));
    }
}
