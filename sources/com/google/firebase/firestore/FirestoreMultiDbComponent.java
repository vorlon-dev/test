package com.google.firebase.firestore;

import android.content.Context;
import com.google.firebase.C0618a;
import com.google.firebase.firestore.remote.GrpcMetadataProvider;
import com.google.firebase.firestore.util.Assert;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p000.f01;
import p000.mk0;
import p000.x11;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class FirestoreMultiDbComponent implements f01, FirebaseFirestore.InstanceRegistry {
    private final C0618a app;
    private final mk0 appCheckProvider;
    private final mk0 authProvider;
    private final Context context;
    private final Map<String, FirebaseFirestore> instances = new HashMap();
    private final GrpcMetadataProvider metadataProvider;

    public FirestoreMultiDbComponent(Context context, C0618a c0618a, mk0 mk0Var, mk0 mk0Var2, GrpcMetadataProvider grpcMetadataProvider) {
        this.context = context;
        this.app = c0618a;
        this.authProvider = mk0Var;
        this.appCheckProvider = mk0Var2;
        this.metadataProvider = grpcMetadataProvider;
        c0618a.m2200a();
        c0618a.f2650j.add(this);
    }

    public synchronized FirebaseFirestore get(String str) throws Throwable {
        FirestoreMultiDbComponent firestoreMultiDbComponent;
        try {
            try {
                FirebaseFirestore firebaseFirestoreNewInstance = this.instances.get(str);
                if (firebaseFirestoreNewInstance == null) {
                    firestoreMultiDbComponent = this;
                    firebaseFirestoreNewInstance = FirebaseFirestore.newInstance(this.context, this.app, this.authProvider, this.appCheckProvider, str, firestoreMultiDbComponent, this.metadataProvider);
                    firestoreMultiDbComponent.instances.put(str, firebaseFirestoreNewInstance);
                } else {
                    firestoreMultiDbComponent = this;
                }
                return firebaseFirestoreNewInstance;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }

    @Override // p000.f01
    public synchronized void onDeleted(String str, x11 x11Var) {
        for (Map.Entry entry : new ArrayList(this.instances.entrySet())) {
            ((FirebaseFirestore) entry.getValue()).terminate();
            Assert.hardAssert(!this.instances.containsKey(entry.getKey()), "terminate() should have removed its entry from `instances` for key: %s", entry.getKey());
        }
    }

    @Override // com.google.firebase.firestore.FirebaseFirestore.InstanceRegistry
    public synchronized void remove(String str) {
        this.instances.remove(str);
    }
}
