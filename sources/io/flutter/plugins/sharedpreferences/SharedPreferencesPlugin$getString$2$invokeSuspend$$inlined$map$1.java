package io.flutter.plugins.sharedpreferences;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.kh0;
import p000.vz1;
import p000.x21;
import p000.xe3;
import p000.xq2;
import p000.y21;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SharedPreferencesPlugin$getString$2$invokeSuspend$$inlined$map$1 implements x21 {
    final /* synthetic */ xe3 $preferencesKey$inlined;
    final /* synthetic */ x21 $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$2$invokeSuspend$$inlined$map$1$1 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$2$invokeSuspend$$inlined$map$1", m6770f = "SharedPreferencesPlugin.kt", m6771l = {109}, m6772m = "collect", m6773v = 2)
    public static final class C17681 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C17681(Continuation continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesPlugin$getString$2$invokeSuspend$$inlined$map$1.this.collect(null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$2$invokeSuspend$$inlined$map$1$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C17692<T> implements y21 {
        final /* synthetic */ xe3 $preferencesKey$inlined;
        final /* synthetic */ y21 $this_unsafeFlow;

        /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
        @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$2$invokeSuspend$$inlined$map$1$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {50}, m6772m = "emit", m6773v = 2)
        public static final class AnonymousClass1 extends z80 {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // p000.AbstractC2620on
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return C17692.this.emit(null, this);
            }
        }

        public C17692(y21 y21Var, xe3 xe3Var) {
            this.$this_unsafeFlow = y21Var;
            this.$preferencesKey$inlined = xe3Var;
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
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i2 = anonymousClass1.label;
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj2);
                y21 y21Var = this.$this_unsafeFlow;
                String str = (String) ((xq2) obj).m11369c(this.$preferencesKey$inlined);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 1;
                if (y21Var.emit(str, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj2);
            }
            return Unit.INSTANCE;
        }
    }

    public SharedPreferencesPlugin$getString$2$invokeSuspend$$inlined$map$1(x21 x21Var, xe3 xe3Var) {
        this.$this_unsafeTransform$inlined = x21Var;
        this.$preferencesKey$inlined = xe3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.x21
    public Object collect(y21 y21Var, Continuation continuation) {
        C17681 c17681;
        if (continuation instanceof C17681) {
            c17681 = (C17681) continuation;
            int i = c17681.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17681.label = i - Integer.MIN_VALUE;
            } else {
                c17681 = new C17681(continuation);
            }
        } else {
            c17681 = new C17681(continuation);
        }
        Object obj = c17681.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17681.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            x21 x21Var = this.$this_unsafeTransform$inlined;
            C17692 c17692 = new C17692(y21Var, this.$preferencesKey$inlined);
            c17681.L$0 = null;
            c17681.L$1 = null;
            c17681.L$2 = null;
            c17681.label = 1;
            if (x21Var.collect(c17692, c17681) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Unit.INSTANCE;
    }
}
