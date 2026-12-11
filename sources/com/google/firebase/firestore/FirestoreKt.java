package com.google.firebase.firestore;

import com.google.firebase.C0618a;
import com.google.firebase.firestore.util.Executors;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.C1455fv;
import p000.EnumC2805ss;
import p000.ba1;
import p000.im4;
import p000.jr0;
import p000.kh0;
import p000.n91;
import p000.nz1;
import p000.pa4;
import p000.pg3;
import p000.u30;
import p000.vz0;
import p000.vz1;
import p000.x21;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class FirestoreKt {

    /* JADX INFO: renamed from: com.google.firebase.firestore.FirestoreKt$snapshots$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.google.firebase.firestore.FirestoreKt$snapshots$1", m6770f = "Firestore.kt", m6771l = {242}, m6772m = "invokeSuspend")
    public static final class C06271 extends pa4 implements ba1 {
        final /* synthetic */ MetadataChanges $metadataChanges;
        final /* synthetic */ DocumentReference $this_snapshots;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06271(DocumentReference documentReference, MetadataChanges metadataChanges, Continuation<? super C06271> continuation) {
            super(2, continuation);
            this.$this_snapshots = documentReference;
            this.$metadataChanges = metadataChanges;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(pg3 pg3Var, DocumentSnapshot documentSnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            if (firebaseFirestoreException != null) {
                u30.m10284j(pg3Var, AbstractC3062yw.m11772a("Error getting DocumentReference snapshot", firebaseFirestoreException));
            } else if (documentSnapshot != null) {
                u30.m10261V(pg3Var, documentSnapshot);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C06271 c06271 = new C06271(this.$this_snapshots, this.$metadataChanges, continuation);
            c06271.L$0 = obj;
            return c06271;
        }

        @Override // p000.ba1
        public final Object invoke(pg3 pg3Var, Continuation<? super Unit> continuation) {
            return ((C06271) create(pg3Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                pg3 pg3Var = (pg3) this.L$0;
                int i2 = 0;
                ListenerRegistration listenerRegistrationAddSnapshotListener = this.$this_snapshots.addSnapshotListener(Executors.BACKGROUND_EXECUTOR, this.$metadataChanges, new C0641b(pg3Var, i2));
                listenerRegistrationAddSnapshotListener.getClass();
                C0642c c0642c = new C0642c(listenerRegistrationAddSnapshotListener, i2);
                this.label = 1;
                if (im4.m4987f(pg3Var, c0642c, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.firestore.FirestoreKt$snapshots$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.google.firebase.firestore.FirestoreKt$snapshots$2", m6770f = "Firestore.kt", m6771l = {266}, m6772m = "invokeSuspend")
    public static final class C06282 extends pa4 implements ba1 {
        final /* synthetic */ MetadataChanges $metadataChanges;
        final /* synthetic */ Query $this_snapshots;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06282(Query query, MetadataChanges metadataChanges, Continuation<? super C06282> continuation) {
            super(2, continuation);
            this.$this_snapshots = query;
            this.$metadataChanges = metadataChanges;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(pg3 pg3Var, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            if (firebaseFirestoreException != null) {
                u30.m10284j(pg3Var, AbstractC3062yw.m11772a("Error getting Query snapshot", firebaseFirestoreException));
            } else if (querySnapshot != null) {
                u30.m10261V(pg3Var, querySnapshot);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C06282 c06282 = new C06282(this.$this_snapshots, this.$metadataChanges, continuation);
            c06282.L$0 = obj;
            return c06282;
        }

        @Override // p000.ba1
        public final Object invoke(pg3 pg3Var, Continuation<? super Unit> continuation) {
            return ((C06282) create(pg3Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                pg3 pg3Var = (pg3) this.L$0;
                ListenerRegistration listenerRegistrationAddSnapshotListener = this.$this_snapshots.addSnapshotListener(Executors.BACKGROUND_EXECUTOR, this.$metadataChanges, new C0641b(pg3Var, i2));
                listenerRegistrationAddSnapshotListener.getClass();
                C0642c c0642c = new C0642c(listenerRegistrationAddSnapshotListener, i2);
                this.label = 1;
                if (im4.m4987f(pg3Var, c0642c, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static final <T> x21 dataObjects(Query query, MetadataChanges metadataChanges) {
        query.getClass();
        metadataChanges.getClass();
        snapshots(query, metadataChanges);
        nz1.m7895K();
        throw null;
    }

    public static x21 dataObjects$default(Query query, MetadataChanges metadataChanges, int i, Object obj) {
        if ((i & 1) != 0) {
            metadataChanges = MetadataChanges.EXCLUDE;
        }
        query.getClass();
        metadataChanges.getClass();
        snapshots(query, metadataChanges);
        nz1.m7895K();
        throw null;
    }

    public static final FirebaseFirestore firestore(vz0 vz0Var, C0618a c0618a, String str) {
        vz0Var.getClass();
        c0618a.getClass();
        str.getClass();
        FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance(c0618a, str);
        firebaseFirestore.getClass();
        return firebaseFirestore;
    }

    public static final FirebaseFirestoreSettings firestoreSettings(n91 n91Var) {
        n91Var.getClass();
        FirebaseFirestoreSettings.Builder builder = new FirebaseFirestoreSettings.Builder();
        n91Var.invoke(builder);
        FirebaseFirestoreSettings firebaseFirestoreSettingsBuild = builder.build();
        firebaseFirestoreSettingsBuild.getClass();
        return firebaseFirestoreSettingsBuild;
    }

    public static final <T> T getField(DocumentSnapshot documentSnapshot, FieldPath fieldPath, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        documentSnapshot.getClass();
        fieldPath.getClass();
        serverTimestampBehavior.getClass();
        nz1.m7895K();
        throw null;
    }

    public static final FirebaseFirestore getFirestore(vz0 vz0Var) {
        vz0Var.getClass();
        FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance();
        firebaseFirestore.getClass();
        return firebaseFirestore;
    }

    public static final MemoryCacheSettings memoryCacheSettings(n91 n91Var) {
        n91Var.getClass();
        MemoryCacheSettings.Builder builderNewBuilder = MemoryCacheSettings.newBuilder();
        builderNewBuilder.getClass();
        n91Var.invoke(builderNewBuilder);
        MemoryCacheSettings memoryCacheSettingsBuild = builderNewBuilder.build();
        memoryCacheSettingsBuild.getClass();
        return memoryCacheSettingsBuild;
    }

    public static final MemoryEagerGcSettings memoryEagerGcSettings(n91 n91Var) {
        n91Var.getClass();
        MemoryEagerGcSettings.Builder builderNewBuilder = MemoryEagerGcSettings.newBuilder();
        builderNewBuilder.getClass();
        n91Var.invoke(builderNewBuilder);
        MemoryEagerGcSettings memoryEagerGcSettingsBuild = builderNewBuilder.build();
        memoryEagerGcSettingsBuild.getClass();
        return memoryEagerGcSettingsBuild;
    }

    public static final MemoryLruGcSettings memoryLruGcSettings(n91 n91Var) {
        n91Var.getClass();
        MemoryLruGcSettings.Builder builderNewBuilder = MemoryLruGcSettings.newBuilder();
        builderNewBuilder.getClass();
        n91Var.invoke(builderNewBuilder);
        MemoryLruGcSettings memoryLruGcSettingsBuild = builderNewBuilder.build();
        memoryLruGcSettingsBuild.getClass();
        return memoryLruGcSettingsBuild;
    }

    public static final PersistentCacheSettings persistentCacheSettings(n91 n91Var) {
        n91Var.getClass();
        PersistentCacheSettings.Builder builderNewBuilder = PersistentCacheSettings.newBuilder();
        builderNewBuilder.getClass();
        n91Var.invoke(builderNewBuilder);
        PersistentCacheSettings persistentCacheSettingsBuild = builderNewBuilder.build();
        persistentCacheSettingsBuild.getClass();
        return persistentCacheSettingsBuild;
    }

    public static final x21 snapshots(DocumentReference documentReference, MetadataChanges metadataChanges) {
        documentReference.getClass();
        metadataChanges.getClass();
        return new C1455fv(new C06271(documentReference, metadataChanges, null), jr0.f8629a, -2, EnumC2805ss.f15665a);
    }

    public static /* synthetic */ x21 snapshots$default(DocumentReference documentReference, MetadataChanges metadataChanges, int i, Object obj) {
        if ((i & 1) != 0) {
            metadataChanges = MetadataChanges.EXCLUDE;
        }
        return snapshots(documentReference, metadataChanges);
    }

    public static final <T> T toObject(DocumentSnapshot documentSnapshot, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        documentSnapshot.getClass();
        serverTimestampBehavior.getClass();
        nz1.m7895K();
        throw null;
    }

    public static final <T> List<T> toObjects(QuerySnapshot querySnapshot, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        querySnapshot.getClass();
        serverTimestampBehavior.getClass();
        nz1.m7895K();
        throw null;
    }

    public static /* synthetic */ x21 snapshots$default(Query query, MetadataChanges metadataChanges, int i, Object obj) {
        if ((i & 1) != 0) {
            metadataChanges = MetadataChanges.EXCLUDE;
        }
        return snapshots(query, metadataChanges);
    }

    public static final <T> T toObject(DocumentSnapshot documentSnapshot) {
        documentSnapshot.getClass();
        nz1.m7895K();
        throw null;
    }

    public static final <T> List<T> toObjects(QuerySnapshot querySnapshot) {
        querySnapshot.getClass();
        nz1.m7895K();
        throw null;
    }

    public static final <T> T toObject(QueryDocumentSnapshot queryDocumentSnapshot) {
        queryDocumentSnapshot.getClass();
        nz1.m7895K();
        throw null;
    }

    public static final <T> T toObject(QueryDocumentSnapshot queryDocumentSnapshot, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        queryDocumentSnapshot.getClass();
        serverTimestampBehavior.getClass();
        nz1.m7895K();
        throw null;
    }

    public static final <T> x21 dataObjects(DocumentReference documentReference, MetadataChanges metadataChanges) {
        documentReference.getClass();
        metadataChanges.getClass();
        snapshots(documentReference, metadataChanges);
        nz1.m7895K();
        throw null;
    }

    public static final <T> T getField(DocumentSnapshot documentSnapshot, FieldPath fieldPath) {
        documentSnapshot.getClass();
        fieldPath.getClass();
        nz1.m7895K();
        throw null;
    }

    public static final <T> T getField(DocumentSnapshot documentSnapshot, String str) {
        documentSnapshot.getClass();
        str.getClass();
        nz1.m7895K();
        throw null;
    }

    public static final <T> T getField(DocumentSnapshot documentSnapshot, String str, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        documentSnapshot.getClass();
        str.getClass();
        serverTimestampBehavior.getClass();
        nz1.m7895K();
        throw null;
    }

    public static final FirebaseFirestore firestore(vz0 vz0Var, C0618a c0618a) {
        vz0Var.getClass();
        c0618a.getClass();
        FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance(c0618a);
        firebaseFirestore.getClass();
        return firebaseFirestore;
    }

    public static final FirebaseFirestore firestore(vz0 vz0Var, String str) {
        vz0Var.getClass();
        str.getClass();
        FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance(str);
        firebaseFirestore.getClass();
        return firebaseFirestore;
    }

    public static x21 dataObjects$default(DocumentReference documentReference, MetadataChanges metadataChanges, int i, Object obj) {
        if ((i & 1) != 0) {
            metadataChanges = MetadataChanges.EXCLUDE;
        }
        documentReference.getClass();
        metadataChanges.getClass();
        snapshots(documentReference, metadataChanges);
        nz1.m7895K();
        throw null;
    }

    public static final x21 snapshots(Query query, MetadataChanges metadataChanges) {
        query.getClass();
        metadataChanges.getClass();
        return new C1455fv(new C06282(query, metadataChanges, null), jr0.f8629a, -2, EnumC2805ss.f15665a);
    }
}
