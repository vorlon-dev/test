package com.google.firebase.firestore;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.kh0;
import p000.nz1;
import p000.vz1;
import p000.x21;
import p000.y21;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class FirestoreKt$dataObjects$$inlined$map$1 implements x21 {
    final /* synthetic */ x21 $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.google.firebase.firestore.FirestoreKt$dataObjects$$inlined$map$1$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C06242<T> implements y21 {
        final /* synthetic */ y21 $this_unsafeFlow;

        /* JADX INFO: renamed from: com.google.firebase.firestore.FirestoreKt$dataObjects$$inlined$map$1$2$1, reason: invalid class name */
        @kh0(m6769c = "com.google.firebase.firestore.FirestoreKt$dataObjects$$inlined$map$1$2", m6770f = "Firestore.kt", m6771l = {50}, m6772m = "emit")
        public static final class AnonymousClass1 extends z80 {
            Object L$0;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // p000.AbstractC2620on
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return C06242.this.emit(null, this);
            }
        }

        public C06242(y21 y21Var) {
            this.$this_unsafeFlow = y21Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p000.y21
        public final Object emit(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1;
            if (continuation instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) continuation;
                int i = anonymousClass1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label = i - Integer.MIN_VALUE;
                } else {
                    anonymousClass1 = new AnonymousClass1(continuation);
                }
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
            Object obj2 = anonymousClass1.result;
            vz1.getCOROUTINE_SUSPENDED();
            int i2 = anonymousClass1.label;
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj2);
                nz1.m7895K();
                throw null;
            }
            if (i2 == 1) {
                AbstractC2425a.m6890b(obj2);
                return Unit.INSTANCE;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }

        public final Object emit$$forInline(Object obj, Continuation continuation) {
            new AnonymousClass1(continuation);
            nz1.m7895K();
            throw null;
        }
    }

    public FirestoreKt$dataObjects$$inlined$map$1(x21 x21Var) {
        this.$this_unsafeTransform$inlined = x21Var;
    }

    @Override // p000.x21
    public Object collect(y21 y21Var, Continuation continuation) {
        nz1.m7895K();
        throw null;
    }

    public Object collect$$forInline(y21 y21Var, Continuation continuation) {
        new z80(continuation) { // from class: com.google.firebase.firestore.FirestoreKt$dataObjects$$inlined$map$1.1
            int label;
            /* synthetic */ Object result;

            @Override // p000.AbstractC2620on
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return FirestoreKt$dataObjects$$inlined$map$1.this.collect(null, this);
            }
        };
        nz1.m7895K();
        throw null;
    }
}
