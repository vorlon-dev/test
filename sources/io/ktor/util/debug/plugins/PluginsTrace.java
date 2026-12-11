package io.ktor.util.debug.plugins;

import java.util.ArrayList;
import java.util.List;
import p000.AbstractC2939w;
import p000.ba0;
import p000.ea0;
import p000.h10;
import p000.nz1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PluginsTrace extends AbstractC2939w {
    public static final Key Key = new Key(null);
    private final List<PluginTraceElement> eventOrder;

    public /* synthetic */ PluginsTrace(List list, int i, si0 si0Var) {
        this((i & 1) != 0 ? new ArrayList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PluginsTrace copy$default(PluginsTrace pluginsTrace, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = pluginsTrace.eventOrder;
        }
        return pluginsTrace.copy(list);
    }

    public final List<PluginTraceElement> component1() {
        return this.eventOrder;
    }

    public final PluginsTrace copy(List<PluginTraceElement> list) {
        list.getClass();
        return new PluginsTrace(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PluginsTrace) && nz1.m7903b(this.eventOrder, ((PluginsTrace) obj).eventOrder);
    }

    public final List<PluginTraceElement> getEventOrder() {
        return this.eventOrder;
    }

    public int hashCode() {
        return this.eventOrder.hashCode();
    }

    public String toString() {
        return ba0.m1379r(new StringBuilder("PluginsTrace("), h10.m4367I0(this.eventOrder, null, null, null, null, 63), ')');
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Key implements ea0 {
        public /* synthetic */ Key(si0 si0Var) {
            this();
        }

        private Key() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PluginsTrace() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluginsTrace(List<PluginTraceElement> list) {
        super(Key);
        list.getClass();
        this.eventOrder = list;
    }
}
