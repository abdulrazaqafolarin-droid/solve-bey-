package com.mathsolvenow.panda.data.model.entity;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.blankj.utilcode.util.GsonUtils;
import com.google.gson.reflect.TypeToken;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.data.model.bean.AnswerJsonObject;
import com.mathsolvenow.panda.data.model.bean.QuestionStatusFieldMapper;
import com.mathsolvenow.panda.data.model.bean.QuestionSteps;
import com.mathsolvenow.panda.data.model.bean.Questions;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.detail.v9.render.route.RenderProtocol;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolvedProblem.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0003\b\u0099\u0001\b\u0087\b\u0018\u00002\u00020\u0001B§\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u0003\u0012\b\b\u0002\u0010)\u001a\u00020\u0003¢\u0006\u0004\b*\u0010+J\u000e\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bJ\n\u0010\u0080\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u00105J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u0086\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010DJ\u0011\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010IJ\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010IJ\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010DJ\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u0093\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010IJ\f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010IJ\u0011\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010IJ\u0011\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010DJ\f\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010DJ\n\u0010\u009d\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009e\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009f\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010 \u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¡\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¢\u0001\u001a\u00020\u0003HÆ\u0003J²\u0003\u0010£\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u0003HÆ\u0001¢\u0006\u0003\u0010¤\u0001J\u0015\u0010¥\u0001\u001a\u00020\u00102\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010§\u0001\u001a\u00020\u000eHÖ\u0001J\n\u0010¨\u0001\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010-\"\u0004\b1\u0010/R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u00108\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010-\"\u0004\b:\u0010/R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010-\"\u0004\b<\u0010/R&\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010-\"\u0004\bB\u0010/R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010L\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR \u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010-\"\u0004\bN\u0010/R \u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010-\"\u0004\bP\u0010/R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010-\"\u0004\bR\u0010/R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010L\u001a\u0004\b\u0014\u0010I\"\u0004\bS\u0010KR \u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010-\"\u0004\bU\u0010/R \u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010-\"\u0004\bW\u0010/R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bX\u0010D\"\u0004\bY\u0010FR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010-\"\u0004\b[\u0010/R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010-\"\u0004\b]\u0010/R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010>\"\u0004\b_\u0010@R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010-\"\u0004\ba\u0010/R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010L\u001a\u0004\b\u001c\u0010I\"\u0004\bb\u0010KR \u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010-\"\u0004\bd\u0010/R\"\u0010\u001e\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010L\u001a\u0004\b\u001e\u0010I\"\u0004\be\u0010KR\"\u0010\u001f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010L\u001a\u0004\b\u001f\u0010I\"\u0004\bf\u0010KR\"\u0010 \u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bg\u0010D\"\u0004\bh\u0010FR \u0010!\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010-\"\u0004\bj\u0010/R \u0010\"\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010-\"\u0004\bl\u0010/R\"\u0010#\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bm\u0010D\"\u0004\bn\u0010FR\u001e\u0010$\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010-\"\u0004\bp\u0010/R\u001e\u0010%\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010-\"\u0004\br\u0010/R\u001e\u0010&\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010-\"\u0004\bt\u0010/R\u001e\u0010'\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010-\"\u0004\bv\u0010/R\u001e\u0010(\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010-\"\u0004\bx\u0010/R\u001e\u0010)\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010-\"\u0004\bz\u0010/R4\u0010|\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\u000e\u0010{\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b}\u0010>\"\u0004\b~\u0010@¨\u0006©\u0001"}, d2 = {"Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "subject", "imagePath", "timestamp", "", "solvelyTime", "requestId", "answer_temp", "", "questionText", "status", "", "unread", "", "questionTag", "graphDesc", "feedback", "isStream", "pictureKey", "streamContent", V9EventType.ContentSection.QUESTION_TYPE, "questionCategory", "realSubject", "subType", "language", "isImageSolve", "apiVersion", "isGraph", "isCodeGraph", "autoRotateDegrees", "multiPhotoImageUrls", "multiPhotoLocalPaths", "multiPhotoCount", "questionRenderProtocol", "htmlVideoStatus", "htmlVideoUrl", "htmlVideoCoverUrl", "htmlImageStatus", "htmlImages", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getQuestionId", "()Ljava/lang/String;", "setQuestionId", "(Ljava/lang/String;)V", "getSubject", "setSubject", "getImagePath", "setImagePath", "getTimestamp", "()Ljava/lang/Long;", "setTimestamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getSolvelyTime", "setSolvelyTime", "getRequestId", "setRequestId", "getAnswer_temp", "()Ljava/util/List;", "setAnswer_temp", "(Ljava/util/List;)V", "getQuestionText", "setQuestionText", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getUnread", "()Ljava/lang/Boolean;", "setUnread", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getQuestionTag", "setQuestionTag", "getGraphDesc", "setGraphDesc", "getFeedback", "setFeedback", "setStream", "getPictureKey", "setPictureKey", "getStreamContent", "setStreamContent", "getQuestionType", "setQuestionType", "getQuestionCategory", "setQuestionCategory", "getRealSubject", "setRealSubject", "getSubType", "setSubType", "getLanguage", "setLanguage", "setImageSolve", "getApiVersion", "setApiVersion", "setGraph", "setCodeGraph", "getAutoRotateDegrees", "setAutoRotateDegrees", "getMultiPhotoImageUrls", "setMultiPhotoImageUrls", "getMultiPhotoLocalPaths", "setMultiPhotoLocalPaths", "getMultiPhotoCount", "setMultiPhotoCount", "getQuestionRenderProtocol", "setQuestionRenderProtocol", "getHtmlVideoStatus", "setHtmlVideoStatus", "getHtmlVideoUrl", "setHtmlVideoUrl", "getHtmlVideoCoverUrl", "setHtmlVideoCoverUrl", "getHtmlImageStatus", "setHtmlImageStatus", "getHtmlImages", "setHtmlImages", "value", "answer", "getAnswer", "setAnswer", "getMultiPictureKeyList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "equals", "other", "hashCode", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Entity
@SourceDebugExtension({"SMAP\nSolvedProblem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolvedProblem.kt\ncom/mathsolvenow/panda/data/model/entity/SolvedProblem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1563#2:241\n1634#2,3:242\n1563#2:245\n1634#2,3:246\n774#2:249\n865#2,2:250\n1#3:252\n*S KotlinDebug\n*F\n+ 1 SolvedProblem.kt\ncom/mathsolvenow/panda/data/model/entity/SolvedProblem\n*L\n164#1:241\n164#1:242,3\n177#1:245\n177#1:246,3\n190#1:249\n190#1:250,2\n*E\n"})
public final /* data */ class SolvedProblem {

    @ColumnInfo(name = "answer")
    @Nullable
    private List<String> answer_temp;

    @ColumnInfo(name = "api_version")
    @Nullable
    private String apiVersion;

    @ColumnInfo(name = "auto_rotate_degrees")
    @Nullable
    private Integer autoRotateDegrees;

    @Nullable
    private String feedback;

    @ColumnInfo(name = "graph_desc")
    @Nullable
    private String graphDesc;

    @ColumnInfo(name = "html_image_status")
    @NotNull
    private String htmlImageStatus;

    @ColumnInfo(name = "html_images")
    @NotNull
    private String htmlImages;

    @ColumnInfo(name = "html_video_cover_url")
    @NotNull
    private String htmlVideoCoverUrl;

    @ColumnInfo(name = "html_video_status")
    @NotNull
    private String htmlVideoStatus;

    @ColumnInfo(name = "html_video_url")
    @NotNull
    private String htmlVideoUrl;

    @ColumnInfo(name = "image_path")
    @Nullable
    private String imagePath;

    @ColumnInfo(name = "is_code_graph")
    @Nullable
    private Boolean isCodeGraph;

    @ColumnInfo(name = "is_graph")
    @Nullable
    private Boolean isGraph;

    @Nullable
    private Boolean isImageSolve;

    @Nullable
    private Boolean isStream;

    @Nullable
    private String language;

    @ColumnInfo(name = "multi_photo_count")
    @Nullable
    private Integer multiPhotoCount;

    @ColumnInfo(name = "multi_photo_image_urls")
    @Nullable
    private String multiPhotoImageUrls;

    @ColumnInfo(name = "multi_photo_local_paths")
    @Nullable
    private String multiPhotoLocalPaths;

    @ColumnInfo(name = "picture_key")
    @Nullable
    private String pictureKey;

    @Nullable
    private String questionCategory;

    @PrimaryKey
    @ColumnInfo(name = "question_id")
    @NotNull
    private String questionId;

    @ColumnInfo(name = "question_render_protocol")
    @NotNull
    private String questionRenderProtocol;

    @ColumnInfo(name = "question_tag")
    @Nullable
    private String questionTag;

    @ColumnInfo(name = "question_text")
    @Nullable
    private String questionText;

    @Nullable
    private Integer questionType;

    @Nullable
    private String realSubject;

    @ColumnInfo(name = "request_id")
    @Nullable
    private String requestId;

    @Nullable
    private String solvelyTime;

    @Nullable
    private Integer status;

    @ColumnInfo(name = "stream_content")
    @Nullable
    private String streamContent;

    @Nullable
    private List<String> subType;

    @Nullable
    private String subject;

    @Nullable
    private Long timestamp;

    @Nullable
    private Boolean unread;

    public SolvedProblem(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable Long l, @Nullable String str4, @Nullable String str5, @Nullable List<String> list, @Nullable String str6, @Nullable Integer num, @Nullable Boolean bool, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Boolean bool2, @Nullable String str10, @Nullable String str11, @Nullable Integer num2, @Nullable String str12, @Nullable String str13, @Nullable List<String> list2, @Nullable String str14, @Nullable Boolean bool3, @Nullable String str15, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Integer num3, @Nullable String str16, @Nullable String str17, @Nullable Integer num4, @NotNull String str18, @NotNull String str19, @NotNull String str20, @NotNull String str21, @NotNull String str22, @NotNull String str23) {
        Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str18, "questionRenderProtocol");
        Intrinsics.checkNotNullParameter(str19, "htmlVideoStatus");
        Intrinsics.checkNotNullParameter(str20, "htmlVideoUrl");
        Intrinsics.checkNotNullParameter(str21, "htmlVideoCoverUrl");
        Intrinsics.checkNotNullParameter(str22, "htmlImageStatus");
        Intrinsics.checkNotNullParameter(str23, "htmlImages");
        this.questionId = str;
        this.subject = str2;
        this.imagePath = str3;
        this.timestamp = l;
        this.solvelyTime = str4;
        this.requestId = str5;
        this.answer_temp = list;
        this.questionText = str6;
        this.status = num;
        this.unread = bool;
        this.questionTag = str7;
        this.graphDesc = str8;
        this.feedback = str9;
        this.isStream = bool2;
        this.pictureKey = str10;
        this.streamContent = str11;
        this.questionType = num2;
        this.questionCategory = str12;
        this.realSubject = str13;
        this.subType = list2;
        this.language = str14;
        this.isImageSolve = bool3;
        this.apiVersion = str15;
        this.isGraph = bool4;
        this.isCodeGraph = bool5;
        this.autoRotateDegrees = num3;
        this.multiPhotoImageUrls = str16;
        this.multiPhotoLocalPaths = str17;
        this.multiPhotoCount = num4;
        this.questionRenderProtocol = str18;
        this.htmlVideoStatus = str19;
        this.htmlVideoUrl = str20;
        this.htmlVideoCoverUrl = str21;
        this.htmlImageStatus = str22;
        this.htmlImages = str23;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getUnread() {
        return this.unread;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getQuestionTag() {
        return this.questionTag;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getGraphDesc() {
        return this.graphDesc;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getFeedback() {
        return this.feedback;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getIsStream() {
        return this.isStream;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPictureKey() {
        return this.pictureKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getStreamContent() {
        return this.streamContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getQuestionType() {
        return this.questionType;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getQuestionCategory() {
        return this.questionCategory;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getRealSubject() {
        return this.realSubject;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    @Nullable
    public final List<String> component20() {
        return this.subType;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Boolean getIsImageSolve() {
        return this.isImageSolve;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getApiVersion() {
        return this.apiVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Boolean getIsGraph() {
        return this.isGraph;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Boolean getIsCodeGraph() {
        return this.isCodeGraph;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Integer getAutoRotateDegrees() {
        return this.autoRotateDegrees;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getMultiPhotoImageUrls() {
        return this.multiPhotoImageUrls;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getMultiPhotoLocalPaths() {
        return this.multiPhotoLocalPaths;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Integer getMultiPhotoCount() {
        return this.multiPhotoCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImagePath() {
        return this.imagePath;
    }

    @NotNull
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getQuestionRenderProtocol() {
        return this.questionRenderProtocol;
    }

    @NotNull
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getHtmlVideoStatus() {
        return this.htmlVideoStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getHtmlVideoUrl() {
        return this.htmlVideoUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getHtmlVideoCoverUrl() {
        return this.htmlVideoCoverUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getHtmlImageStatus() {
        return this.htmlImageStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getHtmlImages() {
        return this.htmlImages;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSolvelyTime() {
        return this.solvelyTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    @Nullable
    public final List<String> component7() {
        return this.answer_temp;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getQuestionText() {
        return this.questionText;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    @NotNull
    public final SolvedProblem copy(@NotNull String questionId, @Nullable String subject, @Nullable String imagePath, @Nullable Long timestamp, @Nullable String solvelyTime, @Nullable String requestId, @Nullable List<String> answer_temp, @Nullable String questionText, @Nullable Integer status, @Nullable Boolean unread, @Nullable String questionTag, @Nullable String graphDesc, @Nullable String feedback, @Nullable Boolean isStream, @Nullable String pictureKey, @Nullable String streamContent, @Nullable Integer questionType, @Nullable String questionCategory, @Nullable String realSubject, @Nullable List<String> subType, @Nullable String language, @Nullable Boolean isImageSolve, @Nullable String apiVersion, @Nullable Boolean isGraph, @Nullable Boolean isCodeGraph, @Nullable Integer autoRotateDegrees, @Nullable String multiPhotoImageUrls, @Nullable String multiPhotoLocalPaths, @Nullable Integer multiPhotoCount, @NotNull String questionRenderProtocol, @NotNull String htmlVideoStatus, @NotNull String htmlVideoUrl, @NotNull String htmlVideoCoverUrl, @NotNull String htmlImageStatus, @NotNull String htmlImages) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(questionRenderProtocol, "questionRenderProtocol");
        Intrinsics.checkNotNullParameter(htmlVideoStatus, "htmlVideoStatus");
        Intrinsics.checkNotNullParameter(htmlVideoUrl, "htmlVideoUrl");
        Intrinsics.checkNotNullParameter(htmlVideoCoverUrl, "htmlVideoCoverUrl");
        Intrinsics.checkNotNullParameter(htmlImageStatus, "htmlImageStatus");
        Intrinsics.checkNotNullParameter(htmlImages, "htmlImages");
        return new SolvedProblem(questionId, subject, imagePath, timestamp, solvelyTime, requestId, answer_temp, questionText, status, unread, questionTag, graphDesc, feedback, isStream, pictureKey, streamContent, questionType, questionCategory, realSubject, subType, language, isImageSolve, apiVersion, isGraph, isCodeGraph, autoRotateDegrees, multiPhotoImageUrls, multiPhotoLocalPaths, multiPhotoCount, questionRenderProtocol, htmlVideoStatus, htmlVideoUrl, htmlVideoCoverUrl, htmlImageStatus, htmlImages);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SolvedProblem)) {
            return false;
        }
        SolvedProblem solvedProblem = (SolvedProblem) other;
        return Intrinsics.areEqual(this.questionId, solvedProblem.questionId) && Intrinsics.areEqual(this.subject, solvedProblem.subject) && Intrinsics.areEqual(this.imagePath, solvedProblem.imagePath) && Intrinsics.areEqual(this.timestamp, solvedProblem.timestamp) && Intrinsics.areEqual(this.solvelyTime, solvedProblem.solvelyTime) && Intrinsics.areEqual(this.requestId, solvedProblem.requestId) && Intrinsics.areEqual(this.answer_temp, solvedProblem.answer_temp) && Intrinsics.areEqual(this.questionText, solvedProblem.questionText) && Intrinsics.areEqual(this.status, solvedProblem.status) && Intrinsics.areEqual(this.unread, solvedProblem.unread) && Intrinsics.areEqual(this.questionTag, solvedProblem.questionTag) && Intrinsics.areEqual(this.graphDesc, solvedProblem.graphDesc) && Intrinsics.areEqual(this.feedback, solvedProblem.feedback) && Intrinsics.areEqual(this.isStream, solvedProblem.isStream) && Intrinsics.areEqual(this.pictureKey, solvedProblem.pictureKey) && Intrinsics.areEqual(this.streamContent, solvedProblem.streamContent) && Intrinsics.areEqual(this.questionType, solvedProblem.questionType) && Intrinsics.areEqual(this.questionCategory, solvedProblem.questionCategory) && Intrinsics.areEqual(this.realSubject, solvedProblem.realSubject) && Intrinsics.areEqual(this.subType, solvedProblem.subType) && Intrinsics.areEqual(this.language, solvedProblem.language) && Intrinsics.areEqual(this.isImageSolve, solvedProblem.isImageSolve) && Intrinsics.areEqual(this.apiVersion, solvedProblem.apiVersion) && Intrinsics.areEqual(this.isGraph, solvedProblem.isGraph) && Intrinsics.areEqual(this.isCodeGraph, solvedProblem.isCodeGraph) && Intrinsics.areEqual(this.autoRotateDegrees, solvedProblem.autoRotateDegrees) && Intrinsics.areEqual(this.multiPhotoImageUrls, solvedProblem.multiPhotoImageUrls) && Intrinsics.areEqual(this.multiPhotoLocalPaths, solvedProblem.multiPhotoLocalPaths) && Intrinsics.areEqual(this.multiPhotoCount, solvedProblem.multiPhotoCount) && Intrinsics.areEqual(this.questionRenderProtocol, solvedProblem.questionRenderProtocol) && Intrinsics.areEqual(this.htmlVideoStatus, solvedProblem.htmlVideoStatus) && Intrinsics.areEqual(this.htmlVideoUrl, solvedProblem.htmlVideoUrl) && Intrinsics.areEqual(this.htmlVideoCoverUrl, solvedProblem.htmlVideoCoverUrl) && Intrinsics.areEqual(this.htmlImageStatus, solvedProblem.htmlImageStatus) && Intrinsics.areEqual(this.htmlImages, solvedProblem.htmlImages);
    }

    @Nullable
    public final List<String> getAnswer() {
        ArrayList arrayList;
        List<String> arrayList2 = null;
        if (!Intrinsics.areEqual(this.isStream, Boolean.TRUE) || TextUtils.isEmpty(this.streamContent)) {
            List<String> list = this.answer_temp;
            if (list != null) {
                List<String> list2 = list;
                arrayList2 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(StringsKt.replace$default((String) it.next(), "\\", "\\\\", false, 4, (Object) null));
                }
            }
            return arrayList2;
        }
        try {
            AnswerJsonObject answerJsonObject = (AnswerJsonObject) GsonUtils.fromJson(this.streamContent, AnswerJsonObject.class);
            List<Questions> questions = answerJsonObject.getQuestions();
            Questions questions2 = questions != null ? (Questions) CollectionsKt.firstOrNull(questions) : null;
            if (questions2 == null) {
                return CollectionsKt.emptyList();
            }
            List<QuestionSteps> questionSteps = questions2.getQuestionSteps();
            if (questionSteps != null) {
                List<QuestionSteps> list3 = questionSteps;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((QuestionSteps) it2.next()).getQuestionStepBody());
                }
            } else {
                arrayList = null;
            }
            arrayList2 = arrayList != null ? CollectionsKt.toMutableList(arrayList) : null;
            String finalAnswer = answerJsonObject.getFinalAnswer();
            if (finalAnswer != null && arrayList2 != null) {
                arrayList2.add(finalAnswer);
            }
            return arrayList2;
        } catch (Exception e) {
            e.printStackTrace();
            LogUtils.INSTANCE.debugInfo("流式", "从数据库转换流式数据异常：" + e);
            return CollectionsKt.emptyList();
        }
    }

    @Nullable
    public final List<String> getAnswer_temp() {
        return this.answer_temp;
    }

    @Nullable
    public final String getApiVersion() {
        return this.apiVersion;
    }

    @Nullable
    public final Integer getAutoRotateDegrees() {
        return this.autoRotateDegrees;
    }

    @Nullable
    public final String getFeedback() {
        return this.feedback;
    }

    @Nullable
    public final String getGraphDesc() {
        return this.graphDesc;
    }

    @NotNull
    public final String getHtmlImageStatus() {
        return this.htmlImageStatus;
    }

    @NotNull
    public final String getHtmlImages() {
        return this.htmlImages;
    }

    @NotNull
    public final String getHtmlVideoCoverUrl() {
        return this.htmlVideoCoverUrl;
    }

    @NotNull
    public final String getHtmlVideoStatus() {
        return this.htmlVideoStatus;
    }

    @NotNull
    public final String getHtmlVideoUrl() {
        return this.htmlVideoUrl;
    }

    @Nullable
    public final String getImagePath() {
        return this.imagePath;
    }

    @Nullable
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    public final Integer getMultiPhotoCount() {
        return this.multiPhotoCount;
    }

    @Nullable
    public final String getMultiPhotoImageUrls() {
        return this.multiPhotoImageUrls;
    }

    @Nullable
    public final String getMultiPhotoLocalPaths() {
        return this.multiPhotoLocalPaths;
    }

    @Nullable
    public final List<String> getMultiPictureKeyList() {
        String str = this.multiPhotoImageUrls;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            List list = (List) GsonUtils.fromJson(str, new TypeToken<List<? extends String>>() { // from class: com.mathsolvenow.panda.data.model.entity.SolvedProblem.getMultiPictureKeyList.1
            }.getType());
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final String getPictureKey() {
        return this.pictureKey;
    }

    @Nullable
    public final String getQuestionCategory() {
        return this.questionCategory;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    public final String getQuestionRenderProtocol() {
        return this.questionRenderProtocol;
    }

    @Nullable
    public final String getQuestionTag() {
        return this.questionTag;
    }

    @Nullable
    public final String getQuestionText() {
        return this.questionText;
    }

    @Nullable
    public final Integer getQuestionType() {
        return this.questionType;
    }

    @Nullable
    public final String getRealSubject() {
        return this.realSubject;
    }

    @Nullable
    public final String getRequestId() {
        return this.requestId;
    }

    @Nullable
    public final String getSolvelyTime() {
        return this.solvelyTime;
    }

    @Nullable
    public final Integer getStatus() {
        return this.status;
    }

    @Nullable
    public final String getStreamContent() {
        return this.streamContent;
    }

    @Nullable
    public final List<String> getSubType() {
        return this.subType;
    }

    @Nullable
    public final String getSubject() {
        return this.subject;
    }

    @Nullable
    public final Long getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    public final Boolean getUnread() {
        return this.unread;
    }

    public int hashCode() {
        int iHashCode = this.questionId.hashCode() * 31;
        String str = this.subject;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imagePath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.timestamp;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.solvelyTime;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.requestId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.answer_temp;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.questionText;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.status;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.unread;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.questionTag;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.graphDesc;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.feedback;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool2 = this.isStream;
        int iHashCode14 = (iHashCode13 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str9 = this.pictureKey;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.streamContent;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num2 = this.questionType;
        int iHashCode17 = (iHashCode16 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str11 = this.questionCategory;
        int iHashCode18 = (iHashCode17 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.realSubject;
        int iHashCode19 = (iHashCode18 + (str12 == null ? 0 : str12.hashCode())) * 31;
        List<String> list2 = this.subType;
        int iHashCode20 = (iHashCode19 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str13 = this.language;
        int iHashCode21 = (iHashCode20 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Boolean bool3 = this.isImageSolve;
        int iHashCode22 = (iHashCode21 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str14 = this.apiVersion;
        int iHashCode23 = (iHashCode22 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Boolean bool4 = this.isGraph;
        int iHashCode24 = (iHashCode23 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isCodeGraph;
        int iHashCode25 = (iHashCode24 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Integer num3 = this.autoRotateDegrees;
        int iHashCode26 = (iHashCode25 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str15 = this.multiPhotoImageUrls;
        int iHashCode27 = (iHashCode26 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.multiPhotoLocalPaths;
        int iHashCode28 = (iHashCode27 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Integer num4 = this.multiPhotoCount;
        return ((((((((((((iHashCode28 + (num4 != null ? num4.hashCode() : 0)) * 31) + this.questionRenderProtocol.hashCode()) * 31) + this.htmlVideoStatus.hashCode()) * 31) + this.htmlVideoUrl.hashCode()) * 31) + this.htmlVideoCoverUrl.hashCode()) * 31) + this.htmlImageStatus.hashCode()) * 31) + this.htmlImages.hashCode();
    }

    @Nullable
    public final Boolean isCodeGraph() {
        return this.isCodeGraph;
    }

    @Nullable
    public final Boolean isGraph() {
        return this.isGraph;
    }

    @Nullable
    public final Boolean isImageSolve() {
        return this.isImageSolve;
    }

    @Nullable
    public final Boolean isStream() {
        return this.isStream;
    }

    public final void setAnswer(@Nullable List<String> list) {
        this.answer_temp = list;
    }

    public final void setAnswer_temp(@Nullable List<String> list) {
        this.answer_temp = list;
    }

    public final void setApiVersion(@Nullable String str) {
        this.apiVersion = str;
    }

    public final void setAutoRotateDegrees(@Nullable Integer num) {
        this.autoRotateDegrees = num;
    }

    public final void setCodeGraph(@Nullable Boolean bool) {
        this.isCodeGraph = bool;
    }

    public final void setFeedback(@Nullable String str) {
        this.feedback = str;
    }

    public final void setGraph(@Nullable Boolean bool) {
        this.isGraph = bool;
    }

    public final void setGraphDesc(@Nullable String str) {
        this.graphDesc = str;
    }

    public final void setHtmlImageStatus(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.htmlImageStatus = str;
    }

    public final void setHtmlImages(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.htmlImages = str;
    }

    public final void setHtmlVideoCoverUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.htmlVideoCoverUrl = str;
    }

    public final void setHtmlVideoStatus(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.htmlVideoStatus = str;
    }

    public final void setHtmlVideoUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.htmlVideoUrl = str;
    }

    public final void setImagePath(@Nullable String str) {
        this.imagePath = str;
    }

    public final void setImageSolve(@Nullable Boolean bool) {
        this.isImageSolve = bool;
    }

    public final void setLanguage(@Nullable String str) {
        this.language = str;
    }

    public final void setMultiPhotoCount(@Nullable Integer num) {
        this.multiPhotoCount = num;
    }

    public final void setMultiPhotoImageUrls(@Nullable String str) {
        this.multiPhotoImageUrls = str;
    }

    public final void setMultiPhotoLocalPaths(@Nullable String str) {
        this.multiPhotoLocalPaths = str;
    }

    public final void setPictureKey(@Nullable String str) {
        this.pictureKey = str;
    }

    public final void setQuestionCategory(@Nullable String str) {
        this.questionCategory = str;
    }

    public final void setQuestionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionId = str;
    }

    public final void setQuestionRenderProtocol(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionRenderProtocol = str;
    }

    public final void setQuestionTag(@Nullable String str) {
        this.questionTag = str;
    }

    public final void setQuestionText(@Nullable String str) {
        this.questionText = str;
    }

    public final void setQuestionType(@Nullable Integer num) {
        this.questionType = num;
    }

    public final void setRealSubject(@Nullable String str) {
        this.realSubject = str;
    }

    public final void setRequestId(@Nullable String str) {
        this.requestId = str;
    }

    public final void setSolvelyTime(@Nullable String str) {
        this.solvelyTime = str;
    }

    public final void setStatus(@Nullable Integer num) {
        this.status = num;
    }

    public final void setStream(@Nullable Boolean bool) {
        this.isStream = bool;
    }

    public final void setStreamContent(@Nullable String str) {
        this.streamContent = str;
    }

    public final void setSubType(@Nullable List<String> list) {
        this.subType = list;
    }

    public final void setSubject(@Nullable String str) {
        this.subject = str;
    }

    public final void setTimestamp(@Nullable Long l) {
        this.timestamp = l;
    }

    public final void setUnread(@Nullable Boolean bool) {
        this.unread = bool;
    }

    @NotNull
    public String toString() {
        return "SolvedProblem(questionId=" + this.questionId + ", subject=" + this.subject + ", imagePath=" + this.imagePath + ", timestamp=" + this.timestamp + ", solvelyTime=" + this.solvelyTime + ", requestId=" + this.requestId + ", answer_temp=" + this.answer_temp + ", questionText=" + this.questionText + ", status=" + this.status + ", unread=" + this.unread + ", questionTag=" + this.questionTag + ", graphDesc=" + this.graphDesc + ", feedback=" + this.feedback + ", isStream=" + this.isStream + ", pictureKey=" + this.pictureKey + ", streamContent=" + this.streamContent + ", questionType=" + this.questionType + ", questionCategory=" + this.questionCategory + ", realSubject=" + this.realSubject + ", subType=" + this.subType + ", language=" + this.language + ", isImageSolve=" + this.isImageSolve + ", apiVersion=" + this.apiVersion + ", isGraph=" + this.isGraph + ", isCodeGraph=" + this.isCodeGraph + ", autoRotateDegrees=" + this.autoRotateDegrees + ", multiPhotoImageUrls=" + this.multiPhotoImageUrls + ", multiPhotoLocalPaths=" + this.multiPhotoLocalPaths + ", multiPhotoCount=" + this.multiPhotoCount + ", questionRenderProtocol=" + this.questionRenderProtocol + ", htmlVideoStatus=" + this.htmlVideoStatus + ", htmlVideoUrl=" + this.htmlVideoUrl + ", htmlVideoCoverUrl=" + this.htmlVideoCoverUrl + ", htmlImageStatus=" + this.htmlImageStatus + ", htmlImages=" + this.htmlImages + ")";
    }

    public /* synthetic */ SolvedProblem(String str, String str2, String str3, Long l, String str4, String str5, List list, String str6, Integer num, Boolean bool, String str7, String str8, String str9, Boolean bool2, String str10, String str11, Integer num2, String str12, String str13, List list2, String str14, Boolean bool3, String str15, Boolean bool4, Boolean bool5, Integer num3, String str16, String str17, Integer num4, String str18, String str19, String str20, String str21, String str22, String str23, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? Long.valueOf(System.currentTimeMillis()) : l, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? null : list, (i & 128) != 0 ? "" : str6, (i & 256) != 0 ? 1 : num, (i & 512) != 0 ? Boolean.FALSE : bool, (i & 1024) != 0 ? "" : str7, (i & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? "" : str8, (i & 4096) != 0 ? "" : str9, (i & 8192) != 0 ? Boolean.FALSE : bool2, (i & 16384) != 0 ? "" : str10, (i & 32768) != 0 ? "" : str11, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? 0 : num2, (i & 131072) != 0 ? "" : str12, (i & 262144) != 0 ? "" : str13, (i & 524288) != 0 ? null : list2, (i & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? "" : str14, (i & 2097152) != 0 ? null : bool3, (i & 4194304) != 0 ? "v10" : str15, (i & 8388608) != 0 ? Boolean.FALSE : bool4, (i & C.DEFAULT_MUXED_BUFFER_SIZE) != 0 ? Boolean.FALSE : bool5, (i & 33554432) != 0 ? 0 : num3, (i & 67108864) != 0 ? "" : str16, (i & 134217728) != 0 ? "" : str17, (i & 268435456) != 0 ? 1 : num4, (i & 536870912) != 0 ? RenderProtocol.LEGACY_V4 : str18, (i & 1073741824) != 0 ? QuestionStatusFieldMapper.VIDEO_STATUS_NOT_STARTED : str19, (i & Integer.MIN_VALUE) != 0 ? "" : str20, (i2 & 1) == 0 ? str21 : "", (i2 & 2) == 0 ? str22 : QuestionStatusFieldMapper.VIDEO_STATUS_NOT_STARTED, (i2 & 4) != 0 ? "[]" : str23);
    }
}
