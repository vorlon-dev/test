package com.google.firebase.firestore.remote;

import p000.fl2;
import p000.j64;

/* JADX INFO: renamed from: com.google.firebase.firestore.remote.c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0818c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2871a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2872b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2873c;

    public /* synthetic */ RunnableC0818c(int i, Object obj, Object obj2) {
        this.f2871a = i;
        this.f2872b = obj;
        this.f2873c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2871a;
        Object obj = this.f2873c;
        Object obj2 = this.f2872b;
        switch (i) {
            case 0:
                ((AbstractStream.StreamObserver) obj2).lambda$onHeaders$0((fl2) obj);
                break;
            case 1:
                ((AbstractStream.StreamObserver) obj2).lambda$onClose$3((j64) obj);
                break;
            case 2:
                ((AndroidConnectivityMonitor) obj2).lambda$configureNetworkMonitoring$0((AndroidConnectivityMonitor.DefaultNetworkCallback) obj);
                break;
            default:
                ((AndroidConnectivityMonitor) obj2).lambda$configureNetworkMonitoring$1((AndroidConnectivityMonitor.NetworkReceiver) obj);
                break;
        }
    }
}
