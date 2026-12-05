package com.chad.library.adapter4;

import android.animation.Animator;
import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.animation.AlphaInAnimation;
import com.chad.library.adapter4.animation.ItemAnimator;
import com.chad.library.adapter4.animation.ScaleInAnimation;
import com.chad.library.adapter4.animation.SlideInBottomAnimation;
import com.chad.library.adapter4.animation.SlideInLeftAnimation;
import com.chad.library.adapter4.animation.SlideInRightAnimation;
import com.chad.library.adapter4.util.AdapterUtilsKt;
import com.chad.library.adapter4.viewholder.StateLayoutVH;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseQuickAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010!\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u001e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u001b\b&\u0018\u0000 È\u0001*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\b\u0012\u0004\u0012\u00020\u00030\u0005:\u000eÉ\u0001Ê\u0001Ë\u0001Ì\u0001Í\u0001Î\u0001È\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H$¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u00012\u0006\u0010\u0016\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00018\u0000H$¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u00012\u0006\u0010\u0016\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00018\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00122\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014¢\u0006\u0004\b\u001f\u0010 J\r\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010!J\u0015\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010\"J\u001d\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010#J\u001d\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010$J+\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010%¢\u0006\u0004\b\u0018\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0017¢\u0006\u0004\b*\u0010\rJ\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0017¢\u0006\u0004\b+\u0010\rJ\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,H\u0017¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,H\u0017¢\u0006\u0004\b0\u0010/J\u001f\u00102\u001a\u00020\u000b2\u0006\u00101\u001a\u00028\u00012\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b2\u0010$J\u001f\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\u0012H\u0014¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u0002072\u0006\u00104\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\u0012H\u0014¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u00020\u000b2\u0006\u00104\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\u0012H\u0014¢\u0006\u0004\b:\u00106J\u001f\u0010;\u001a\u0002072\u0006\u00104\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\u0012H\u0014¢\u0006\u0004\b;\u00109J\u0017\u0010=\u001a\u0002072\u0006\u0010<\u001a\u00020\u0012H\u0016¢\u0006\u0004\b=\u0010>J\u0019\u0010?\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00028\u0000¢\u0006\u0004\bA\u0010BJ\u001f\u0010D\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010C\u001a\u00020\u0012¢\u0006\u0004\bD\u0010EJ!\u0010F\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010C\u001a\u00020\u0012H\u0007¢\u0006\u0004\bF\u0010EJ\u001d\u0010G\u001a\u0002072\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\bG\u0010HJ\u001f\u0010K\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020I2\u0006\u0010\n\u001a\u00020\u0003H\u0014¢\u0006\u0004\bK\u0010LJ\u0015\u0010O\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020M¢\u0006\u0004\bO\u0010PJ\u001f\u0010Q\u001a\u00020\u000b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006H\u0016¢\u0006\u0004\bQ\u0010\tJ\"\u0010S\u001a\u00020\u000b2\b\b\u0001\u0010\u0016\u001a\u00020\u00122\u0006\u0010R\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\bS\u0010TJ!\u0010U\u001a\u00020\u000b2\b\b\u0001\u0010\u0016\u001a\u00020\u00122\u0006\u0010R\u001a\u00028\u0000H\u0016¢\u0006\u0004\bU\u0010TJ\u0017\u0010U\u001a\u00020\u000b2\u0006\u0010R\u001a\u00028\u0000H\u0016¢\u0006\u0004\bU\u0010VJ'\u0010Y\u001a\u00020\u000b2\b\b\u0001\u0010\u0016\u001a\u00020\u00122\f\u0010X\u001a\b\u0012\u0004\u0012\u00028\u00000WH\u0016¢\u0006\u0004\bY\u0010ZJ\u001d\u0010Y\u001a\u00020\u000b2\f\u0010X\u001a\b\u0012\u0004\u0012\u00028\u00000WH\u0016¢\u0006\u0004\bY\u0010[J\u0019\u0010\\\u001a\u00020\u000b2\b\b\u0001\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\u000b2\u0006\u0010R\u001a\u00028\u0000H\u0016¢\u0006\u0004\b^\u0010VJ\u0017\u0010a\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\ba\u0010bJ\u001f\u0010e\u001a\u00020\u000b2\u0006\u0010c\u001a\u00020\u00122\u0006\u0010d\u001a\u00020\u0012H\u0016¢\u0006\u0004\be\u0010fJ\u001f\u0010g\u001a\u00020\u000b2\u0006\u0010c\u001a\u00020\u00122\u0006\u0010d\u001a\u00020\u0012H\u0016¢\u0006\u0004\bg\u0010fJ)\u0010j\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0010i\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010h¢\u0006\u0004\bj\u0010kJ\u0015\u0010l\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010h¢\u0006\u0004\bl\u0010mJ)\u0010o\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0010i\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010n¢\u0006\u0004\bo\u0010pJ\u0015\u0010q\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010n¢\u0006\u0004\bq\u0010rJ1\u0010u\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0001\u0010s\u001a\u00020\u00122\f\u0010i\u001a\b\u0012\u0004\u0012\u00028\u00000t¢\u0006\u0004\bu\u0010vJ#\u0010w\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0001\u0010s\u001a\u00020\u0012¢\u0006\u0004\bw\u0010xJ1\u0010z\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0001\u0010s\u001a\u00020\u00122\f\u0010i\u001a\b\u0012\u0004\u0012\u00028\u00000y¢\u0006\u0004\bz\u0010{J#\u0010|\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0001\u0010s\u001a\u00020\u0012¢\u0006\u0004\b|\u0010xJ!\u0010~\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010i\u001a\u00020}¢\u0006\u0004\b~\u0010\u007fJ\u0018\u0010\u0080\u0001\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020}¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0010\u0010\u0082\u0001\u001a\u00020\u000b¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001R-\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0005\b\u0088\u0001\u0010\tR\u0018\u0010\u008a\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\f\u0010\u0089\u0001R!\u0010\u008d\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R!\u0010\u0090\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R(\u0010\u0094\u0001\u001a\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000t\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R(\u0010\u0096\u0001\u001a\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000y\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0093\u0001R!\u0010\u0098\u0001\u001a\n\u0012\u0004\u0012\u00020}\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0085\u0001R\u001b\u0010\u009b\u0001\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R2\u0010\u009f\u0001\u001a\u0002072\u0007\u0010\u009c\u0001\u001a\u0002078\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R6\u0010©\u0001\u001a\u0004\u0018\u0001032\t\u0010\u009c\u0001\u001a\u0004\u0018\u0001038\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R)\u0010«\u0001\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bª\u0001\u0010\u009e\u0001\u001a\u0006\b«\u0001\u0010 \u0001\"\u0006\b¬\u0001\u0010¢\u0001R)\u0010°\u0001\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010\u009e\u0001\u001a\u0006\b®\u0001\u0010 \u0001\"\u0006\b¯\u0001\u0010¢\u0001R)\u0010²\u0001\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b±\u0001\u0010\u009e\u0001\u001a\u0006\b²\u0001\u0010 \u0001\"\u0006\b³\u0001\u0010¢\u0001R6\u0010¹\u0001\u001a\u0005\u0018\u00010´\u00012\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010´\u00018\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0005\b4\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0005\bO\u0010¸\u0001R2\u0010º\u0001\u001a\u0002072\u0007\u0010\u009c\u0001\u001a\u0002078F@FX\u0087\u000e¢\u0006\u0018\u0012\u0006\b¼\u0001\u0010\u0083\u0001\u001a\u0006\bº\u0001\u0010 \u0001\"\u0006\b»\u0001\u0010¢\u0001R6\u0010À\u0001\u001a\u0004\u0018\u0001032\t\u0010\u009c\u0001\u001a\u0004\u0018\u0001038F@FX\u0087\u000e¢\u0006\u0018\u0012\u0006\b¿\u0001\u0010\u0083\u0001\u001a\u0006\b½\u0001\u0010¦\u0001\"\u0006\b¾\u0001\u0010¨\u0001R\u001d\u0010Á\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000%8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0087\u0001R\u0013\u0010-\u001a\u00020,8F¢\u0006\b\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u0013\u0010\u000f\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\bÄ\u0001\u0010Å\u0001R\u0019\u0010Æ\u0001\u001a\u000207*\u00020\u00038Æ\u0002¢\u0006\b\u001a\u0006\bÆ\u0001\u0010Ç\u0001¨\u0006Ï\u0001"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter;", "", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "", "items", "<init>", "(Ljava/util/List;)V", "holder", "", "j", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "position", "item", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/lang/Object;)V", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/lang/Object;Ljava/util/List;)V", "getItemCount", "(Ljava/util/List;)I", "list", "getItemViewType", "(ILjava/util/List;)I", "()I", "(I)I", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "", "getItemId", "(I)J", "onViewAttachedToWindow", "onViewDetachedFromWindow", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "viewHolder", "bindViewClickListener", "Landroid/view/View;", "v", "onItemClick", "(Landroid/view/View;I)V", "", "onItemLongClick", "(Landroid/view/View;I)Z", "onItemChildClick", "onItemChildLongClick", "itemType", "isFullSpanItem", "(I)Z", "getItem", "(I)Ljava/lang/Object;", "itemIndexOfFirst", "(Ljava/lang/Object;)I", "layoutResId", "setStateViewLayout", "(Landroid/content/Context;I)V", "setEmptyViewLayout", "displayEmptyView", "(Ljava/util/List;)Z", "Landroid/animation/Animator;", "anim", "startItemAnimator", "(Landroid/animation/Animator;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "Lcom/chad/library/adapter4/BaseQuickAdapter$AnimationType;", "animationType", "setItemAnimation", "(Lcom/chad/library/adapter4/BaseQuickAdapter$AnimationType;)V", "submitList", "data", "set", "(ILjava/lang/Object;)V", "add", "(Ljava/lang/Object;)V", "", "collection", "addAll", "(ILjava/util/Collection;)V", "(Ljava/util/Collection;)V", "removeAt", "(I)V", "remove", "Lkotlin/ranges/IntRange;", "range", "removeAtRange", "(Lkotlin/ranges/IntRange;)V", "fromPosition", "toPosition", "swap", "(II)V", "move", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemClickListener;", "listener", "setOnItemClickListener", "(Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemClickListener;)Lcom/chad/library/adapter4/BaseQuickAdapter;", "getOnItemClickListener", "()Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemClickListener;", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemLongClickListener;", "setOnItemLongClickListener", "(Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemLongClickListener;)Lcom/chad/library/adapter4/BaseQuickAdapter;", "getOnItemLongClickListener", "()Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemLongClickListener;", "id", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemChildClickListener;", "addOnItemChildClickListener", "(ILcom/chad/library/adapter4/BaseQuickAdapter$OnItemChildClickListener;)Lcom/chad/library/adapter4/BaseQuickAdapter;", "removeOnItemChildClickListener", "(I)Lcom/chad/library/adapter4/BaseQuickAdapter;", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemChildLongClickListener;", "addOnItemChildLongClickListener", "(ILcom/chad/library/adapter4/BaseQuickAdapter$OnItemChildLongClickListener;)Lcom/chad/library/adapter4/BaseQuickAdapter;", "removeOnItemChildLongClickListener", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnViewAttachStateChangeListener;", "addOnViewAttachStateChangeListener", "(Lcom/chad/library/adapter4/BaseQuickAdapter$OnViewAttachStateChangeListener;)Lcom/chad/library/adapter4/BaseQuickAdapter;", "removeOnViewAttachStateChangeListener", "(Lcom/chad/library/adapter4/BaseQuickAdapter$OnViewAttachStateChangeListener;)V", "clearOnViewAttachStateChangeListener", "()V", "i", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "I", "mLastPosition", "k", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemClickListener;", "mOnItemClickListener", "l", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemLongClickListener;", "mOnItemLongClickListener", "Landroid/util/SparseArray;", "m", "Landroid/util/SparseArray;", "mOnItemChildClickArray", "n", "mOnItemChildLongClickArray", "o", "mOnViewAttachStateChangeListeners", "p", "Landroidx/recyclerview/widget/RecyclerView;", "_recyclerView", SDKConstants.PARAM_VALUE, "q", "Z", "isStateViewEnable", "()Z", "setStateViewEnable", "(Z)V", "r", "Landroid/view/View;", "getStateView", "()Landroid/view/View;", "setStateView", "(Landroid/view/View;)V", "stateView", "s", "isUseStateViewSize", "setUseStateViewSize", "t", "getAnimationEnable", "setAnimationEnable", "animationEnable", "u", "isAnimationFirstOnly", "setAnimationFirstOnly", "Lcom/chad/library/adapter4/animation/ItemAnimator;", "Lcom/chad/library/adapter4/animation/ItemAnimator;", "getItemAnimation", "()Lcom/chad/library/adapter4/animation/ItemAnimator;", "(Lcom/chad/library/adapter4/animation/ItemAnimator;)V", "itemAnimation", "isEmptyViewEnable", "setEmptyViewEnable", "isEmptyViewEnable$annotations", "getEmptyView", "setEmptyView", "getEmptyView$annotations", "emptyView", "mutableItems", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "getContext", "()Landroid/content/Context;", "isEmptyViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "Companion", "AnimationType", "OnViewAttachStateChangeListener", "OnItemClickListener", "OnItemLongClickListener", "OnItemChildClickListener", "OnItemChildLongClickListener", "com.github.CymChad.brvah"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseQuickAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseQuickAdapter.kt\ncom/chad/library/adapter4/BaseQuickAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,838:1\n1869#2,2:839\n1869#2,2:841\n360#2,7:843\n1#3:850\n*S KotlinDebug\n*F\n+ 1 BaseQuickAdapter.kt\ncom/chad/library/adapter4/BaseQuickAdapter\n*L\n297#1:839,2\n304#1:841,2\n438#1:843,7\n*E\n"})
public abstract class BaseQuickAdapter<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int EMPTY_PAYLOAD = 0;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public List<? extends T> items;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int mLastPosition;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public OnItemClickListener<T> mOnItemClickListener;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public OnItemLongClickListener<T> mOnItemLongClickListener;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public SparseArray<OnItemChildClickListener<T>> mOnItemChildClickArray;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public SparseArray<OnItemChildLongClickListener<T>> mOnItemChildLongClickArray;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public List<OnViewAttachStateChangeListener> mOnViewAttachStateChangeListeners;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public RecyclerView _recyclerView;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public boolean isStateViewEnable;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public View stateView;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public boolean isUseStateViewSize;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public boolean animationEnable;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public boolean isAnimationFirstOnly;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public ItemAnimator itemAnimation;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f225w = R.id.BaseQuickAdapter_empty_view;

    /* JADX INFO: compiled from: BaseQuickAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter$AnimationType;", "", "<init>", "(Ljava/lang/String;I)V", "AlphaIn", "ScaleIn", "SlideInBottom", "SlideInLeft", "SlideInRight", "com.github.CymChad.brvah"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum AnimationType {
        AlphaIn,
        ScaleIn,
        SlideInBottom,
        SlideInLeft,
        SlideInRight;

        public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

        @NotNull
        public static EnumEntries<AnimationType> getEntries() {
            return b;
        }
    }

    /* JADX INFO: compiled from: BaseQuickAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter$Companion;", "", "<init>", "()V", "EMPTY_VIEW", "", "getEMPTY_VIEW", "()I", "EMPTY_PAYLOAD", "com.github.CymChad.brvah"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getEMPTY_VIEW() {
            return BaseQuickAdapter.f225w;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: BaseQuickAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bæ\u0080\u0001\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u00020\u0002J*\u0010\u0003\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00028\u0002\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemChildClickListener;", "T", "", "onItemClick", "", "adapter", "Lcom/chad/library/adapter4/BaseQuickAdapter;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "position", "", "com.github.CymChad.brvah"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnItemChildClickListener<T> {
        void onItemClick(@NotNull BaseQuickAdapter<T, ?> adapter, @NotNull View view, int position);
    }

    /* JADX INFO: compiled from: BaseQuickAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bæ\u0080\u0001\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u00020\u0002J*\u0010\u0003\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00028\u0002\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemChildLongClickListener;", "T", "", "onItemLongClick", "", "adapter", "Lcom/chad/library/adapter4/BaseQuickAdapter;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "position", "", "com.github.CymChad.brvah"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnItemChildLongClickListener<T> {
        boolean onItemLongClick(@NotNull BaseQuickAdapter<T, ?> adapter, @NotNull View view, int position);
    }

    /* JADX INFO: compiled from: BaseQuickAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bæ\u0080\u0001\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u00020\u0002J*\u0010\u0003\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00028\u0002\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemClickListener;", "T", "", "onClick", "", "adapter", "Lcom/chad/library/adapter4/BaseQuickAdapter;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "position", "", "com.github.CymChad.brvah"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnItemClickListener<T> {
        void onClick(@NotNull BaseQuickAdapter<T, ?> adapter, @NotNull View view, int position);
    }

    /* JADX INFO: compiled from: BaseQuickAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bæ\u0080\u0001\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u00020\u0002J*\u0010\u0003\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00028\u0002\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemLongClickListener;", "T", "", "onLongClick", "", "adapter", "Lcom/chad/library/adapter4/BaseQuickAdapter;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "position", "", "com.github.CymChad.brvah"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnItemLongClickListener<T> {
        boolean onLongClick(@NotNull BaseQuickAdapter<T, ?> adapter, @NotNull View view, int position);
    }

    /* JADX INFO: compiled from: BaseQuickAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter$OnViewAttachStateChangeListener;", "", "onViewAttachedToWindow", "", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onViewDetachedFromWindow", "com.github.CymChad.brvah"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnViewAttachStateChangeListener {
        void onViewAttachedToWindow(@NotNull RecyclerView.ViewHolder holder);

        void onViewDetachedFromWindow(@NotNull RecyclerView.ViewHolder holder);
    }

    /* JADX INFO: compiled from: BaseQuickAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimationType.values().length];
            try {
                iArr[AnimationType.AlphaIn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationType.ScaleIn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnimationType.SlideInBottom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AnimationType.SlideInLeft.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AnimationType.SlideInRight.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseQuickAdapter() {
        List list = null;
        this(list, 1, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean displayEmptyView$default(BaseQuickAdapter baseQuickAdapter, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayEmptyView");
        }
        if ((i & 1) != 0) {
            list = baseQuickAdapter.getItems();
        }
        return baseQuickAdapter.displayEmptyView(list);
    }

    public static final void e(RecyclerView.ViewHolder viewHolder, BaseQuickAdapter baseQuickAdapter, View view) {
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return;
        }
        Intrinsics.checkNotNull(view);
        baseQuickAdapter.onItemChildClick(view, bindingAdapterPosition);
    }

    public static final boolean f(RecyclerView.ViewHolder viewHolder, BaseQuickAdapter baseQuickAdapter, View view) {
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return false;
        }
        Intrinsics.checkNotNull(view);
        return baseQuickAdapter.onItemChildLongClick(view, bindingAdapterPosition);
    }

    public static final void g(RecyclerView.ViewHolder viewHolder, BaseQuickAdapter baseQuickAdapter, View view) {
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return;
        }
        Intrinsics.checkNotNull(view);
        baseQuickAdapter.onItemClick(view, bindingAdapterPosition);
    }

    public static final boolean h(RecyclerView.ViewHolder viewHolder, BaseQuickAdapter baseQuickAdapter, View view) {
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return false;
        }
        Intrinsics.checkNotNull(view);
        return baseQuickAdapter.onItemLongClick(view, bindingAdapterPosition);
    }

    private final List<T> i() {
        List<T> items = getItems();
        if (items instanceof ArrayList) {
            List<T> items2 = getItems();
            Intrinsics.checkNotNull(items2, "null cannot be cast to non-null type java.util.ArrayList<T of com.chad.library.adapter4.BaseQuickAdapter>");
            return (ArrayList) items2;
        }
        if (TypeIntrinsics.isMutableList(items)) {
            List<T> items3 = getItems();
            Intrinsics.checkNotNull(items3, "null cannot be cast to non-null type kotlin.collections.MutableList<T of com.chad.library.adapter4.BaseQuickAdapter>");
            return TypeIntrinsics.asMutableList(items3);
        }
        List<T> mutableList = CollectionsKt.toMutableList(getItems());
        setItems(mutableList);
        return mutableList;
    }

    private final void j(RecyclerView.ViewHolder holder) {
        if (this.animationEnable) {
            if (!this.isAnimationFirstOnly || holder.getLayoutPosition() > this.mLastPosition) {
                ItemAnimator alphaInAnimation = this.itemAnimation;
                if (alphaInAnimation == null) {
                    alphaInAnimation = new AlphaInAnimation(0L, 0.0f, 3, null);
                }
                View view = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                startItemAnimator(alphaInAnimation.animator(view), holder);
                this.mLastPosition = holder.getLayoutPosition();
            }
        }
    }

    public void add(@IntRange(from = 0) int position, @NotNull T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (position <= getItems().size() && position >= 0) {
            if (displayEmptyView$default(this, null, 1, null)) {
                notifyItemRemoved(0);
            }
            i().add(position, data);
            notifyItemInserted(position);
            return;
        }
        throw new IndexOutOfBoundsException("position: " + position + ". size:" + getItems().size());
    }

    public void addAll(@IntRange(from = 0) int position, @NotNull Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        if (collection.isEmpty()) {
            return;
        }
        if (position <= getItems().size() && position >= 0) {
            if (displayEmptyView$default(this, null, 1, null)) {
                notifyItemRemoved(0);
            }
            if (i().addAll(position, collection)) {
                notifyItemRangeInserted(position, collection.size());
                return;
            }
            return;
        }
        throw new IndexOutOfBoundsException("position: " + position + ". size:" + getItems().size());
    }

    @NotNull
    public final BaseQuickAdapter<T, VH> addOnItemChildClickListener(@IdRes int id, @NotNull OnItemChildClickListener<T> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SparseArray<OnItemChildClickListener<T>> sparseArray = this.mOnItemChildClickArray;
        if (sparseArray == null) {
            sparseArray = new SparseArray<>(2);
        }
        sparseArray.put(id, listener);
        this.mOnItemChildClickArray = sparseArray;
        return this;
    }

    @NotNull
    public final BaseQuickAdapter<T, VH> addOnItemChildLongClickListener(@IdRes int id, @NotNull OnItemChildLongClickListener<T> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SparseArray<OnItemChildLongClickListener<T>> sparseArray = this.mOnItemChildLongClickArray;
        if (sparseArray == null) {
            sparseArray = new SparseArray<>(2);
        }
        sparseArray.put(id, listener);
        this.mOnItemChildLongClickArray = sparseArray;
        return this;
    }

    @NotNull
    public final BaseQuickAdapter<T, VH> addOnViewAttachStateChangeListener(@NotNull OnViewAttachStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<OnViewAttachStateChangeListener> arrayList = this.mOnViewAttachStateChangeListeners;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (!arrayList.contains(listener)) {
            arrayList.add(listener);
        }
        this.mOnViewAttachStateChangeListeners = arrayList;
        return this;
    }

    public void bindViewClickListener(@NotNull final VH viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (this.mOnItemClickListener != null) {
            ((RecyclerView.ViewHolder) viewHolder).itemView.setOnClickListener(new View.OnClickListener() { // from class: p.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseQuickAdapter.g(viewHolder, this, view);
                }
            });
        }
        if (this.mOnItemLongClickListener != null) {
            ((RecyclerView.ViewHolder) viewHolder).itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: p.c
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return BaseQuickAdapter.h(viewHolder, this, view);
                }
            });
        }
        SparseArray<OnItemChildClickListener<T>> sparseArray = this.mOnItemChildClickArray;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                View viewFindViewById = ((RecyclerView.ViewHolder) viewHolder).itemView.findViewById(sparseArray.keyAt(i));
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: p.d
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            BaseQuickAdapter.e(viewHolder, this, view);
                        }
                    });
                }
            }
        }
        SparseArray<OnItemChildLongClickListener<T>> sparseArray2 = this.mOnItemChildLongClickArray;
        if (sparseArray2 != null) {
            int size2 = sparseArray2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                View viewFindViewById2 = ((RecyclerView.ViewHolder) viewHolder).itemView.findViewById(sparseArray2.keyAt(i2));
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: p.e
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            return BaseQuickAdapter.f(viewHolder, this, view);
                        }
                    });
                }
            }
        }
    }

    public final void clearOnViewAttachStateChangeListener() {
        List<OnViewAttachStateChangeListener> list = this.mOnViewAttachStateChangeListeners;
        if (list != null) {
            list.clear();
        }
    }

    public final boolean displayEmptyView(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.stateView == null || !this.isStateViewEnable) {
            return false;
        }
        return list.isEmpty();
    }

    public final boolean getAnimationEnable() {
        return this.animationEnable;
    }

    @NotNull
    public final Context getContext() {
        Context context = getRecyclerView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Nullable
    /* JADX INFO: renamed from: getEmptyView, reason: from getter */
    public final View getStateView() {
        return this.stateView;
    }

    @Nullable
    public final T getItem(@IntRange(from = 0) int position) {
        return (T) CollectionsKt.getOrNull(getItems(), position);
    }

    @Nullable
    public final ItemAnimator getItemAnimation() {
        return this.itemAnimation;
    }

    public int getItemCount(@NotNull List<? extends T> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return items.size();
    }

    public long getItemId(int position) {
        return position;
    }

    public int getItemViewType(int position, @NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return 0;
    }

    @NotNull
    public List<T> getItems() {
        return this.items;
    }

    @Nullable
    public final OnItemClickListener<T> getOnItemClickListener() {
        return this.mOnItemClickListener;
    }

    @Nullable
    public final OnItemLongClickListener<T> getOnItemLongClickListener() {
        return this.mOnItemLongClickListener;
    }

    @NotNull
    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this._recyclerView;
        if (recyclerView == null) {
            throw new IllegalStateException("Please get it after onAttachedToRecyclerView()");
        }
        Intrinsics.checkNotNull(recyclerView);
        return recyclerView;
    }

    @Nullable
    public final View getStateView() {
        return this.stateView;
    }

    /* JADX INFO: renamed from: isAnimationFirstOnly, reason: from getter */
    public final boolean getIsAnimationFirstOnly() {
        return this.isAnimationFirstOnly;
    }

    /* JADX INFO: renamed from: isEmptyViewEnable, reason: from getter */
    public final boolean getIsStateViewEnable() {
        return this.isStateViewEnable;
    }

    public final boolean isEmptyViewHolder(@NotNull RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "<this>");
        return viewHolder instanceof StateLayoutVH;
    }

    public boolean isFullSpanItem(int itemType) {
        return itemType == f225w;
    }

    public final boolean isStateViewEnable() {
        return this.isStateViewEnable;
    }

    /* JADX INFO: renamed from: isUseStateViewSize, reason: from getter */
    public final boolean getIsUseStateViewSize() {
        return this.isUseStateViewSize;
    }

    public final int itemIndexOfFirst(@NotNull T item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Iterator<T> it = getItems().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(item, it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public void move(int fromPosition, int toPosition) {
        if (fromPosition < 0 || fromPosition >= getItems().size() || toPosition < 0 || toPosition >= getItems().size()) {
            return;
        }
        i().add(toPosition, i().remove(fromPosition));
        notifyItemMoved(fromPosition, toPosition);
    }

    @CallSuper
    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this._recyclerView = recyclerView;
    }

    public abstract void onBindViewHolder(@NotNull VH holder, int position, @Nullable T item);

    public void onBindViewHolder(@NotNull VH holder, int position, @Nullable T item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        onBindViewHolder(holder, position, item);
    }

    @NotNull
    public abstract VH onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType);

    @NotNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == f225w) {
            return new StateLayoutVH(parent, this.stateView, this.isUseStateViewSize, null, 8, null);
        }
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = onCreateViewHolder(context, parent, viewType);
        bindViewClickListener(viewHolderOnCreateViewHolder, viewType);
        return viewHolderOnCreateViewHolder;
    }

    @CallSuper
    public void onDetachedFromRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this._recyclerView = null;
    }

    public void onItemChildClick(@NotNull View v2, int position) {
        OnItemChildClickListener<T> onItemChildClickListener;
        Intrinsics.checkNotNullParameter(v2, "v");
        SparseArray<OnItemChildClickListener<T>> sparseArray = this.mOnItemChildClickArray;
        if (sparseArray == null || (onItemChildClickListener = sparseArray.get(v2.getId())) == null) {
            return;
        }
        onItemChildClickListener.onItemClick(this, v2, position);
    }

    public boolean onItemChildLongClick(@NotNull View v2, int position) {
        OnItemChildLongClickListener<T> onItemChildLongClickListener;
        Intrinsics.checkNotNullParameter(v2, "v");
        SparseArray<OnItemChildLongClickListener<T>> sparseArray = this.mOnItemChildLongClickArray;
        if (sparseArray == null || (onItemChildLongClickListener = sparseArray.get(v2.getId())) == null) {
            return false;
        }
        return onItemChildLongClickListener.onItemLongClick(this, v2, position);
    }

    public void onItemClick(@NotNull View v2, int position) {
        Intrinsics.checkNotNullParameter(v2, "v");
        OnItemClickListener<T> onItemClickListener = this.mOnItemClickListener;
        if (onItemClickListener != null) {
            onItemClickListener.onClick(this, v2, position);
        }
    }

    public boolean onItemLongClick(@NotNull View v2, int position) {
        Intrinsics.checkNotNullParameter(v2, "v");
        OnItemLongClickListener<T> onItemLongClickListener = this.mOnItemLongClickListener;
        if (onItemLongClickListener != null) {
            return onItemLongClickListener.onLongClick(this, v2, position);
        }
        return false;
    }

    @CallSuper
    public void onViewAttachedToWindow(@NotNull RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof StateLayoutVH) || isFullSpanItem(getItemViewType(holder.getBindingAdapterPosition()))) {
            AdapterUtilsKt.asStaggeredGridFullSpan(holder);
        } else {
            j(holder);
        }
        List<OnViewAttachStateChangeListener> list = this.mOnViewAttachStateChangeListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((OnViewAttachStateChangeListener) it.next()).onViewAttachedToWindow(holder);
            }
        }
    }

    @CallSuper
    public void onViewDetachedFromWindow(@NotNull RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<OnViewAttachStateChangeListener> list = this.mOnViewAttachStateChangeListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((OnViewAttachStateChangeListener) it.next()).onViewDetachedFromWindow(holder);
            }
        }
    }

    public void remove(@NotNull T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int iIndexOf = getItems().indexOf(data);
        if (iIndexOf == -1) {
            return;
        }
        removeAt(iIndexOf);
    }

    public void removeAt(@IntRange(from = 0) int position) {
        if (position < getItems().size()) {
            i().remove(position);
            notifyItemRemoved(position);
            if (displayEmptyView$default(this, null, 1, null)) {
                notifyItemInserted(0);
                return;
            }
            return;
        }
        throw new IndexOutOfBoundsException("position: " + position + ". size:" + getItems().size());
    }

    public void removeAtRange(@NotNull kotlin.ranges.IntRange range) {
        Intrinsics.checkNotNullParameter(range, "range");
        if (range.isEmpty()) {
            return;
        }
        if (range.getFirst() >= getItems().size()) {
            throw new IndexOutOfBoundsException("Range first position: " + range.getFirst() + " - last position: " + range.getLast() + ". size:" + getItems().size());
        }
        int size = range.getLast() >= getItems().size() ? getItems().size() - 1 : range.getLast();
        int first = range.getFirst();
        if (first <= size) {
            int i = size;
            while (true) {
                i().remove(i);
                if (i == first) {
                    break;
                } else {
                    i--;
                }
            }
        }
        notifyItemRangeRemoved(range.getFirst(), (size - range.getFirst()) + 1);
        if (displayEmptyView$default(this, null, 1, null)) {
            notifyItemInserted(0);
        }
    }

    @NotNull
    public final BaseQuickAdapter<T, VH> removeOnItemChildClickListener(@IdRes int id) {
        SparseArray<OnItemChildClickListener<T>> sparseArray = this.mOnItemChildClickArray;
        if (sparseArray != null) {
            sparseArray.remove(id);
        }
        return this;
    }

    @NotNull
    public final BaseQuickAdapter<T, VH> removeOnItemChildLongClickListener(@IdRes int id) {
        SparseArray<OnItemChildLongClickListener<T>> sparseArray = this.mOnItemChildLongClickArray;
        if (sparseArray != null) {
            sparseArray.remove(id);
        }
        return this;
    }

    public final void removeOnViewAttachStateChangeListener(@NotNull OnViewAttachStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<OnViewAttachStateChangeListener> list = this.mOnViewAttachStateChangeListeners;
        if (list != null) {
            list.remove(listener);
        }
    }

    public void set(@IntRange(from = 0) int position, @NotNull T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (position < getItems().size()) {
            i().set(position, data);
            notifyItemChanged(position);
            return;
        }
        throw new IndexOutOfBoundsException("position: " + position + ". size:" + getItems().size());
    }

    public final void setAnimationEnable(boolean z2) {
        this.animationEnable = z2;
    }

    public final void setAnimationFirstOnly(boolean z2) {
        this.isAnimationFirstOnly = z2;
    }

    public final void setEmptyView(@Nullable View view) {
        setStateView(view);
    }

    public final void setEmptyViewEnable(boolean z2) {
        setStateViewEnable(z2);
    }

    @Deprecated(message = "使用 setStateViewLayout()", replaceWith = @ReplaceWith(expression = "setStateViewLayout(context, layoutResId)", imports = {}))
    public final void setEmptyViewLayout(@NotNull Context context, @LayoutRes int layoutResId) {
        Intrinsics.checkNotNullParameter(context, "context");
        setStateViewLayout(context, layoutResId);
    }

    public final void setItemAnimation(@Nullable ItemAnimator itemAnimator) {
        this.animationEnable = true;
        this.itemAnimation = itemAnimator;
    }

    public void setItems(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    @NotNull
    public final BaseQuickAdapter<T, VH> setOnItemClickListener(@Nullable OnItemClickListener<T> listener) {
        this.mOnItemClickListener = listener;
        return this;
    }

    @NotNull
    public final BaseQuickAdapter<T, VH> setOnItemLongClickListener(@Nullable OnItemLongClickListener<T> listener) {
        this.mOnItemLongClickListener = listener;
        return this;
    }

    public final void setStateView(@Nullable View view) {
        boolean zDisplayEmptyView$default = displayEmptyView$default(this, null, 1, null);
        this.stateView = view;
        boolean zDisplayEmptyView$default2 = displayEmptyView$default(this, null, 1, null);
        if (zDisplayEmptyView$default && !zDisplayEmptyView$default2) {
            notifyItemRemoved(0);
            return;
        }
        if (zDisplayEmptyView$default2 && !zDisplayEmptyView$default) {
            notifyItemInserted(0);
        } else if (zDisplayEmptyView$default && zDisplayEmptyView$default2) {
            notifyItemChanged(0, 0);
        }
    }

    public final void setStateViewEnable(boolean z2) {
        boolean zDisplayEmptyView$default = displayEmptyView$default(this, null, 1, null);
        this.isStateViewEnable = z2;
        boolean zDisplayEmptyView$default2 = displayEmptyView$default(this, null, 1, null);
        if (zDisplayEmptyView$default && !zDisplayEmptyView$default2) {
            notifyItemRemoved(0);
            return;
        }
        if (zDisplayEmptyView$default2 && !zDisplayEmptyView$default) {
            notifyItemInserted(0);
        } else if (zDisplayEmptyView$default && zDisplayEmptyView$default2) {
            notifyItemChanged(0, 0);
        }
    }

    public final void setStateViewLayout(@NotNull Context context, @LayoutRes int layoutResId) {
        Intrinsics.checkNotNullParameter(context, "context");
        setStateView(LayoutInflater.from(context).inflate(layoutResId, (ViewGroup) new FrameLayout(context), false));
    }

    public final void setUseStateViewSize(boolean z2) {
        this.isUseStateViewSize = z2;
    }

    public void startItemAnimator(@NotNull Animator anim, @NotNull RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Intrinsics.checkNotNullParameter(holder, "holder");
        anim.start();
    }

    public void submitList(@Nullable List<? extends T> list) {
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        this.mLastPosition = -1;
        boolean zDisplayEmptyView$default = displayEmptyView$default(this, null, 1, null);
        boolean zDisplayEmptyView = displayEmptyView(list);
        if (zDisplayEmptyView$default && !zDisplayEmptyView) {
            setItems(list);
            notifyItemRemoved(0);
            notifyItemRangeInserted(0, list.size());
        } else if (zDisplayEmptyView && !zDisplayEmptyView$default) {
            notifyItemRangeRemoved(0, getItems().size());
            setItems(list);
            notifyItemInserted(0);
        } else if (zDisplayEmptyView$default && zDisplayEmptyView) {
            setItems(list);
            notifyItemChanged(0, 0);
        } else {
            setItems(list);
            notifyDataSetChanged();
        }
    }

    public void swap(int fromPosition, int toPosition) {
        if (fromPosition < 0 || fromPosition >= getItems().size() || toPosition < 0 || toPosition >= getItems().size()) {
            return;
        }
        Collections.swap(getItems(), fromPosition, toPosition);
        notifyItemChanged(fromPosition);
        notifyItemChanged(toPosition);
    }

    public /* synthetic */ BaseQuickAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final int getItemCount() {
        if (displayEmptyView$default(this, null, 1, null)) {
            return 1;
        }
        return getItemCount(getItems());
    }

    public final int getItemViewType(int position) {
        return displayEmptyView$default(this, null, 1, null) ? f225w : getItemViewType(position, getItems());
    }

    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof StateLayoutVH) {
            ((StateLayoutVH) holder).changeStateView(this.stateView, this.isUseStateViewSize);
        } else {
            onBindViewHolder(holder, position, getItem(position));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setItemAnimation(@NotNull AnimationType animationType) throws NoWhenBranchMatchedException {
        ItemAnimator alphaInAnimation;
        Intrinsics.checkNotNullParameter(animationType, "animationType");
        int i = WhenMappings.$EnumSwitchMapping$0[animationType.ordinal()];
        if (i == 1) {
            alphaInAnimation = new AlphaInAnimation(0L, 0.0f, 3, null);
        } else if (i == 2) {
            alphaInAnimation = new ScaleInAnimation(0L, 0.0f, 3, null);
        } else if (i == 3) {
            alphaInAnimation = new SlideInBottomAnimation(0L, 1, null);
        } else if (i == 4) {
            alphaInAnimation = new SlideInLeftAnimation(0L, 1, null);
        } else if (i == 5) {
            alphaInAnimation = new SlideInRightAnimation(0L, 1, null);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        setItemAnimation(alphaInAnimation);
    }

    public BaseQuickAdapter(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        this.items = list;
        this.mLastPosition = -1;
        this.isAnimationFirstOnly = true;
    }

    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, position);
        } else if (holder instanceof StateLayoutVH) {
            ((StateLayoutVH) holder).changeStateView(this.stateView, this.isUseStateViewSize);
        } else {
            onBindViewHolder(holder, position, getItem(position), payloads);
        }
    }

    public void add(@NotNull T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (displayEmptyView$default(this, null, 1, null)) {
            notifyItemRemoved(0);
        }
        if (i().add(data)) {
            notifyItemInserted(getItems().size() - 1);
        }
    }

    public void addAll(@NotNull Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        if (collection.isEmpty()) {
            return;
        }
        if (displayEmptyView$default(this, null, 1, null)) {
            notifyItemRemoved(0);
        }
        int size = getItems().size();
        if (i().addAll(collection)) {
            notifyItemRangeInserted(size, collection.size());
        }
    }

    @Deprecated(message = "使用 stateView", replaceWith = @ReplaceWith(expression = "stateView", imports = {}))
    public static /* synthetic */ void getEmptyView$annotations() {
    }

    @Deprecated(message = "使用 isStateViewEnable", replaceWith = @ReplaceWith(expression = "isStateViewEnable", imports = {}))
    public static /* synthetic */ void isEmptyViewEnable$annotations() {
    }
}
