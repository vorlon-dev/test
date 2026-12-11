package io.ktor.network.selector;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p000.C0522cg;
import p000.InterfaceC2810sv;
import p000.ba1;
import p000.c42;
import p000.n91;
import p000.si0;
import p000.zq2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InterestSuspensionsMap {
    public static final Companion Companion = new Companion(null);
    private static final AtomicReferenceFieldUpdater<InterestSuspensionsMap, InterfaceC2810sv>[] updaters;
    private volatile InterfaceC2810sv acceptHandlerReference;
    private volatile InterfaceC2810sv connectHandlerReference;
    private volatile InterfaceC2810sv readHandlerReference;
    private volatile InterfaceC2810sv writeHandlerReference;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SelectInterest.values().length];
            try {
                iArr[SelectInterest.READ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelectInterest.WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelectInterest.ACCEPT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SelectInterest.CONNECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        c42 c42Var;
        SelectInterest[] allInterests = SelectInterest.Companion.getAllInterests();
        ArrayList arrayList = new ArrayList(allInterests.length);
        for (SelectInterest selectInterest : allInterests) {
            int i = WhenMappings.$EnumSwitchMapping$0[selectInterest.ordinal()];
            if (i == 1) {
                c42Var = new zq2() { // from class: io.ktor.network.selector.InterestSuspensionsMap$Companion$updaters$1$property$1
                    @Override // p000.zq2, p000.p42
                    public Object get(Object obj) {
                        return ((InterestSuspensionsMap) obj).readHandlerReference;
                    }

                    public void set(Object obj, Object obj2) {
                        ((InterestSuspensionsMap) obj).readHandlerReference = (InterfaceC2810sv) obj2;
                    }
                };
            } else if (i == 2) {
                c42Var = new zq2() { // from class: io.ktor.network.selector.InterestSuspensionsMap$Companion$updaters$1$property$2
                    @Override // p000.zq2, p000.p42
                    public Object get(Object obj) {
                        return ((InterestSuspensionsMap) obj).writeHandlerReference;
                    }

                    public void set(Object obj, Object obj2) {
                        ((InterestSuspensionsMap) obj).writeHandlerReference = (InterfaceC2810sv) obj2;
                    }
                };
            } else if (i == 3) {
                c42Var = new zq2() { // from class: io.ktor.network.selector.InterestSuspensionsMap$Companion$updaters$1$property$3
                    @Override // p000.zq2, p000.p42
                    public Object get(Object obj) {
                        return ((InterestSuspensionsMap) obj).acceptHandlerReference;
                    }

                    public void set(Object obj, Object obj2) {
                        ((InterestSuspensionsMap) obj).acceptHandlerReference = (InterfaceC2810sv) obj2;
                    }
                };
            } else {
                if (i != 4) {
                    C0522cg.m1945e();
                    return;
                }
                c42Var = new zq2() { // from class: io.ktor.network.selector.InterestSuspensionsMap$Companion$updaters$1$property$4
                    @Override // p000.zq2, p000.p42
                    public Object get(Object obj) {
                        return ((InterestSuspensionsMap) obj).connectHandlerReference;
                    }

                    public void set(Object obj, Object obj2) {
                        ((InterestSuspensionsMap) obj).connectHandlerReference = (InterfaceC2810sv) obj2;
                    }
                };
            }
            arrayList.add(AtomicReferenceFieldUpdater.newUpdater(InterestSuspensionsMap.class, InterfaceC2810sv.class, c42Var.getName()));
        }
        updaters = (AtomicReferenceFieldUpdater[]) arrayList.toArray(new AtomicReferenceFieldUpdater[0]);
    }

    public final void addSuspension(SelectInterest selectInterest, InterfaceC2810sv interfaceC2810sv) {
        selectInterest.getClass();
        interfaceC2810sv.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterUpdater = Companion.updater(selectInterest);
        while (!atomicReferenceFieldUpdaterUpdater.compareAndSet(this, null, interfaceC2810sv)) {
            if (atomicReferenceFieldUpdaterUpdater.get(this) != null) {
                throw new IllegalStateException(("Handler for " + selectInterest.name() + " is already registered").toString());
            }
        }
    }

    public final void invokeForEachPresent(int i, n91 n91Var) {
        InterfaceC2810sv interfaceC2810svRemoveSuspension;
        n91Var.getClass();
        int[] flags = SelectInterest.Companion.getFlags();
        int length = flags.length;
        for (int i2 = 0; i2 < length; i2++) {
            if ((flags[i2] & i) != 0 && (interfaceC2810svRemoveSuspension = removeSuspension(i2)) != null) {
                n91Var.invoke(interfaceC2810svRemoveSuspension);
            }
        }
    }

    public final InterfaceC2810sv removeSuspension(SelectInterest selectInterest) {
        selectInterest.getClass();
        return (InterfaceC2810sv) Companion.updater(selectInterest).getAndSet(this, null);
    }

    public String toString() {
        return "R " + this.readHandlerReference + " W " + this.writeHandlerReference + " C " + this.connectHandlerReference + " A " + this.acceptHandlerReference;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final AtomicReferenceFieldUpdater<InterestSuspensionsMap, InterfaceC2810sv> updater(SelectInterest selectInterest) {
            return InterestSuspensionsMap.updaters[selectInterest.ordinal()];
        }

        private Companion() {
        }

        private static /* synthetic */ void getUpdaters$annotations() {
        }
    }

    public final InterfaceC2810sv removeSuspension(int i) {
        return updaters[i].getAndSet(this, null);
    }

    public final void invokeForEachPresent(ba1 ba1Var) {
        ba1Var.getClass();
        for (SelectInterest selectInterest : SelectInterest.Companion.getAllInterests()) {
            InterfaceC2810sv interfaceC2810svRemoveSuspension = removeSuspension(selectInterest);
            if (interfaceC2810svRemoveSuspension != null) {
                ba1Var.invoke(interfaceC2810svRemoveSuspension, selectInterest);
            }
        }
    }
}
