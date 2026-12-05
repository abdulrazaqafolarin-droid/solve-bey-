package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.internal.measurement.zznj;
import com.google.android.gms.internal.measurement.zznk;
import com.google.android.gms.internal.measurement.zznp;
import com.google.android.gms.internal.measurement.zznq;
import com.google.android.gms.internal.measurement.zznv;
import com.google.android.gms.internal.measurement.zznw;
import com.google.android.gms.internal.measurement.zzob;
import com.google.android.gms.internal.measurement.zzoc;
import com.google.android.gms.internal.measurement.zzoh;
import com.google.android.gms.internal.measurement.zzoi;
import com.google.android.gms.internal.measurement.zzon;
import com.google.android.gms.internal.measurement.zzoo;
import com.google.android.gms.internal.measurement.zzot;
import com.google.android.gms.internal.measurement.zzou;
import com.google.android.gms.internal.measurement.zzoz;
import com.google.android.gms.internal.measurement.zzpa;
import com.google.android.gms.internal.measurement.zzpf;
import com.google.android.gms.internal.measurement.zzpg;
import com.google.android.gms.internal.measurement.zzpl;
import com.google.android.gms.internal.measurement.zzpm;
import com.google.android.gms.internal.measurement.zzpr;
import com.google.android.gms.internal.measurement.zzps;
import com.google.android.gms.internal.measurement.zzpx;
import com.google.android.gms.internal.measurement.zzpy;
import com.google.android.gms.internal.measurement.zzqd;
import com.google.android.gms.internal.measurement.zzqe;
import com.google.android.gms.internal.measurement.zzqj;
import com.google.android.gms.internal.measurement.zzqk;
import com.google.common.annotations.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzbi {
    public static final zzfi<Boolean> zzak;
    public static final zzfi<String> zzal;
    public static final zzfi<Long> zzam;
    public static final zzfi<Integer> zzan;
    public static final zzfi<Double> zzao;
    public static final zzfi<Integer> zzap;
    public static final zzfi<Integer> zzaq;
    public static final zzfi<Integer> zzar;
    public static final zzfi<Long> zzas;
    public static final zzfi<Long> zzat;
    public static final zzfi<Integer> zzau;
    public static final zzfi<String> zzav;
    public static final zzfi<String> zzaw;
    public static final zzfi<String> zzax;
    public static final zzfi<String> zzay;
    public static final zzfi<String> zzaz;
    public static final zzfi<String> zzba;
    public static final zzfi<String> zzbb;
    public static final zzfi<Boolean> zzbc;
    public static final zzfi<Boolean> zzbd;
    public static final zzfi<Boolean> zzbe;
    public static final zzfi<Boolean> zzbf;
    public static final zzfi<Boolean> zzbg;
    public static final zzfi<Boolean> zzbh;
    public static final zzfi<Boolean> zzbi;
    public static final zzfi<Boolean> zzbj;
    public static final zzfi<Boolean> zzbk;
    public static final zzfi<Boolean> zzbl;
    public static final zzfi<Boolean> zzbm;
    public static final zzfi<Boolean> zzbn;
    public static final zzfi<Integer> zzbo;
    public static final zzfi<Boolean> zzbp;
    public static final zzfi<Boolean> zzbq;
    public static final zzfi<Boolean> zzbr;
    public static final zzfi<Boolean> zzbs;
    public static final zzfi<Boolean> zzbt;
    public static final zzfi<Boolean> zzbu;
    public static final zzfi<Boolean> zzbv;
    public static final zzfi<Boolean> zzbw;
    public static final zzfi<Boolean> zzbx;
    public static final zzfi<Boolean> zzby;
    public static final zzfi<Boolean> zzbz;
    public static final zzfi<Boolean> zzca;
    public static final zzfi<Boolean> zzcb;
    public static final zzfi<Boolean> zzcc;
    public static final zzfi<Boolean> zzcd;
    public static final zzfi<Boolean> zzce;
    public static final zzfi<Boolean> zzcf;
    public static final zzfi<Boolean> zzcg;
    public static final zzfi<Boolean> zzch;
    public static final zzfi<Boolean> zzci;
    public static final zzfi<Boolean> zzcj;
    public static final zzfi<Boolean> zzck;
    public static final zzfi<Boolean> zzcl;
    public static final zzfi<Boolean> zzcm;
    public static final zzfi<Boolean> zzcn;
    public static final zzfi<Boolean> zzco;
    public static final zzfi<Boolean> zzcp;
    public static final zzfi<Boolean> zzcq;
    public static final zzfi<Boolean> zzcr;
    public static final zzfi<Boolean> zzcs;
    public static final zzfi<Boolean> zzct;
    public static zzfi<Boolean> zzcu;
    private static final zzfi<Integer> zzcx;
    private static final zzfi<Boolean> zzcy;
    private static final zzfi<Boolean> zzcz;
    private static final zzfi<Boolean> zzda;
    private static final zzfi<Boolean> zzdb;
    private static final List<zzfi<?>> zzcv = Collections.synchronizedList(new ArrayList());
    private static final Set<zzfi<?>> zzcw = Collections.synchronizedSet(new HashSet());
    public static final zzfi<Long> zza = zza("measurement.ad_id_cache_time", 10000L, 10000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbk
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zza());
        }
    });
    public static final zzfi<Long> zzb = zza("measurement.app_uninstalled_additional_ad_id_cache_time", 3600000L, 3600000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbo
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzb());
        }
    });
    public static final zzfi<Long> zzc = zza("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzca
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzo());
        }
    });
    public static final zzfi<Long> zzd = zza("measurement.config.cache_time", 86400000L, 3600000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcm
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzd());
        }
    });
    public static final zzfi<String> zze = zza("measurement.config.url_scheme", "https", "https", new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcy
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return com.google.android.gms.internal.measurement.zzne.zzam();
        }
    });
    public static final zzfi<String> zzf = zza("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdk
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return com.google.android.gms.internal.measurement.zzne.zzal();
        }
    });
    public static final zzfi<Integer> zzg = zza("measurement.upload.max_bundles", 100, 100, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdw
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzz());
        }
    });
    public static final zzfi<Integer> zzh = zza("measurement.upload.max_batch_size", 65536, 65536, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzei
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzah());
        }
    });
    public static final zzfi<Integer> zzi = zza("measurement.upload.max_bundle_size", 65536, 65536, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzeu
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzy());
        }
    });
    public static final zzfi<Integer> zzj = zza("measurement.upload.max_events_per_bundle", 1000, 1000, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbm
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzac());
        }
    });
    public static final zzfi<Integer> zzk = zza("measurement.upload.max_events_per_day", 100000, 100000, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbw
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzad());
        }
    });
    public static final zzfi<Integer> zzl = zza("measurement.upload.max_error_events_per_day", 1000, 1000, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcf
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzab());
        }
    });
    public static final zzfi<Integer> zzm = zza("measurement.upload.max_public_events_per_day", 50000, 50000, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcs
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzae());
        }
    });
    public static final zzfi<Integer> zzn = zza("measurement.upload.max_conversions_per_day", 10000, 10000, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdb
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzaa());
        }
    });
    public static final zzfi<Integer> zzo = zza("measurement.upload.max_realtime_events_per_day", 10, 10, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdo
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzag());
        }
    });
    public static final zzfi<Integer> zzp = zza("measurement.store.max_stored_events_per_app", 100000, 100000, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdx
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzh());
        }
    });
    public static final zzfi<String> zzq = zza("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", new zzfg() { // from class: com.google.android.gms.measurement.internal.zzek
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return com.google.android.gms.internal.measurement.zzne.zzat();
        }
    });
    public static final zzfi<Long> zzr = zza("measurement.upload.backoff_period", 43200000L, 43200000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzet
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzv());
        }
    });
    public static final zzfi<Long> zzs = zza("measurement.upload.window_interval", 3600000L, 3600000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbj
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzak());
        }
    });
    public static final zzfi<Long> zzt = zza("measurement.upload.interval", 3600000L, 3600000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbl
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzx());
        }
    });
    public static final zzfi<Long> zzu = zza("measurement.upload.realtime_upload_interval", 10000L, 10000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbn
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzp());
        }
    });
    public static final zzfi<Long> zzv = zza("measurement.upload.debug_upload_interval", 1000L, 1000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbq
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zze());
        }
    });
    public static final zzfi<Long> zzw = zza("measurement.upload.minimum_delay", 500L, 500L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbp
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzn());
        }
    });
    public static final zzfi<Long> zzx = zza("measurement.alarm_manager.minimum_interval", 60000L, 60000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbs
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzm());
        }
    });
    public static final zzfi<Long> zzy = zza("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbr
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzs());
        }
    });
    public static final zzfi<Long> zzz = zza("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbu
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzq());
        }
    });
    public static final zzfi<Long> zzaa = zza("measurement.upload.initial_upload_delay_time", 15000L, 15000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbt
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzw());
        }
    });
    public static final zzfi<Long> zzab = zza("measurement.upload.retry_time", 1800000L, 1800000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbv
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzaj());
        }
    });
    public static final zzfi<Integer> zzac = zza("measurement.upload.retry_count", 6, 6, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzby
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzai());
        }
    });
    public static final zzfi<Long> zzad = zza("measurement.upload.max_queue_time", 2419200000L, 2419200000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbx
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzaf());
        }
    });
    public static final zzfi<Integer> zzae = zza("measurement.lifetimevalue.max_currency_tracked", 4, 4, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzbz
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzf());
        }
    });
    public static final zzfi<Integer> zzaf = zza("measurement.audience.filter_result_max_count", 200, 200, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcc
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzj());
        }
    });
    public static final zzfi<Integer> zzag = zza("measurement.upload.max_public_user_properties", 25, 25, null);
    public static final zzfi<Integer> zzah = zza("measurement.upload.max_event_name_cardinality", 500, 500, null);
    public static final zzfi<Integer> zzai = zza("measurement.upload.max_public_event_params", 25, 25, null);
    public static final zzfi<Long> zzaj = zza("measurement.service_client.idle_disconnect_millis", 5000L, 5000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcb
        @Override // com.google.android.gms.measurement.internal.zzfg
        public final Object zza() {
            return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzr());
        }
    });

    static {
        Boolean bool = Boolean.FALSE;
        zzak = zza("measurement.test.boolean_flag", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzce
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzpa.zze());
            }
        });
        zzal = zza("measurement.test.string_flag", "---", "---", new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcd
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return zzpa.zzd();
            }
        });
        zzam = zza("measurement.test.long_flag", -1L, -1L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcg
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Long.valueOf(zzpa.zzc());
            }
        });
        zzan = zza("measurement.test.int_flag", -2, -2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzci
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Integer.valueOf((int) zzpa.zzb());
            }
        });
        Double dValueOf = Double.valueOf(-3.0d);
        zzao = zza("measurement.test.double_flag", dValueOf, dValueOf, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzch
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Double.valueOf(zzpa.zza());
            }
        });
        zzap = zza("measurement.experiment.max_ids", 50, 50, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzck
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzi());
            }
        });
        zzaq = zza("measurement.upload.max_item_scoped_custom_parameters", 27, 27, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcj
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzk());
            }
        });
        zzcx = zza("measurement.upload.max_event_parameter_value_length", 100, 100, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcl
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzg());
            }
        });
        zzar = zza("measurement.max_bundles_per_iteration", 100, 100, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzco
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzc());
            }
        });
        zzas = zza("measurement.sdk.attribution.cache.ttl", 604800000L, 604800000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcn
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzt());
            }
        });
        zzat = zza("measurement.redaction.app_instance_id.ttl", 7200000L, 7200000L, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcq
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Long.valueOf(com.google.android.gms.internal.measurement.zzne.zzu());
            }
        });
        zzau = zza("measurement.rb.attribution.client.min_ad_services_version", 7, 7, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcp
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Integer.valueOf((int) com.google.android.gms.internal.measurement.zzne.zzl());
            }
        });
        zzav = zza("measurement.rb.attribution.uri_scheme", "https", "https", new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcr
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zzne.zzas();
            }
        });
        zzaw = zza("measurement.rb.attribution.uri_authority", "google-analytics.com", "google-analytics.com", new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcu
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zzne.zzap();
            }
        });
        zzax = zza("measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion", "privacy-sandbox/register-app-conversion", new zzfg() { // from class: com.google.android.gms.measurement.internal.zzct
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zzne.zzaq();
            }
        });
        zzay = zza("measurement.rb.attribution.app_allowlist", "com.labpixies.flood,", "com.labpixies.flood,", new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcw
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zzne.zzao();
            }
        });
        zzaz = zza("measurement.rb.attribution.user_properties", "_npa,npa", "_npa,npa", new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcv
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zzne.zzau();
            }
        });
        zzba = zza("measurement.rb.attribution.event_params", "value|currency", "value|currency", new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcx
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zzne.zzan();
            }
        });
        zzbb = zza("measurement.rb.attribution.query_parameters_to_remove", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzda
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return com.google.android.gms.internal.measurement.zzne.zzar();
            }
        });
        Boolean bool2 = Boolean.TRUE;
        zzbc = zza("measurement.collection.log_event_and_bundle_v2", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzcz
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzpf.zza());
            }
        });
        zzbd = zza("measurement.quality.checksum", bool, bool, null);
        zzbe = zza("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdc
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzob.zzc());
            }
        });
        zzbf = zza("measurement.audience.refresh_event_count_filters_timestamp", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzde
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzob.zzb());
            }
        });
        zzbg = zza("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdd
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzob.zzd());
            }
        });
        zzbh = zza("measurement.sdk.collection.retrieve_deeplink_from_bow_2", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdg
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzqj.zza());
            }
        });
        zzbi = zza("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdf
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzou.zza());
            }
        });
        zzbj = zza("measurement.lifecycle.app_in_background_parameter", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdi
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzoz.zza());
            }
        });
        zzbk = zza("measurement.integration.disable_firebase_instance_id", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdh
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzqe.zzb());
            }
        });
        zzbl = zza("measurement.collection.service.update_with_analytics_fix", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdj
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzqk.zza());
            }
        });
        zzbm = zza("measurement.client.firebase_feature_rollout.v1.enable", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdm
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zznv.zzb());
            }
        });
        zzbn = zza("measurement.client.sessions.check_on_reset_and_enable2", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdl
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzoh.zzb());
            }
        });
        zzbo = zza("measurement.service.storage_consent_support_version", 203600, 203600, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdn
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Integer.valueOf((int) zznj.zza());
            }
        });
        zzcy = zza("measurement.client.click_identifier_control.dev", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdq
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzmy.zza());
            }
        });
        zzcz = zza("measurement.service.click_identifier_control", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdp
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zznd.zza());
            }
        });
        zzbp = zza("measurement.service.store_null_safelist", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzds
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zznq.zzb());
            }
        });
        zzbq = zza("measurement.service.store_safelist", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdr
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zznq.zzc());
            }
        });
        zzbr = zza("measurement.collection.enable_session_stitching_token.first_open_fix", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdu
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzps.zzc());
            }
        });
        zzbs = zza("measurement.collection.enable_session_stitching_token.client.dev", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdt
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzps.zzb());
            }
        });
        zzbt = zza("measurement.session_stitching_token_enabled", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdv
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzps.zzd());
            }
        });
        zzda = zza("measurement.sgtm.client.dev", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdy
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzqd.zzb());
            }
        });
        zzbu = zza("measurement.sgtm.service", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzea
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzqd.zzc());
            }
        });
        zzbv = zza("measurement.redaction.retain_major_os_version", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzdz
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzpl.zza());
            }
        });
        zzbw = zza("measurement.redaction.scion_payload_generator", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzec
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzpl.zzb());
            }
        });
        zzbx = zza("measurement.sessionid.enable_client_session_id", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzeb
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzpr.zzb());
            }
        });
        zzby = zza("measurement.sfmc.client", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzee
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzpy.zzb());
            }
        });
        zzbz = zza("measurement.sfmc.service", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzed
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzpy.zzc());
            }
        });
        zzca = zza("measurement.gmscore_feature_tracking", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzeg
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzon.zzb());
            }
        });
        zzcb = zza("measurement.fix_health_monitor_stack_trace", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzef
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzoc.zzb());
            }
        });
        zzcc = zza("measurement.item_scoped_custom_parameters.client", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzeh
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzot.zzb());
            }
        });
        zzcd = zza("measurement.item_scoped_custom_parameters.service", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzej
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzot.zzc());
            }
        });
        zzce = zza("measurement.remove_app_background.client", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzem
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzpm.zzb());
            }
        });
        zzcf = zza("measurement.rb.attribution.service", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzel
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzpg.zzd());
            }
        });
        zzcg = zza("measurement.rb.attribution.client2", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzeo
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzpg.zzb());
            }
        });
        zzch = zza("measurement.rb.attribution.uuid_generation", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzen
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzpg.zzf());
            }
        });
        zzci = zza("measurement.rb.attribution.enable_trigger_redaction", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzeq
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzpg.zze());
            }
        });
        zzdb = zza("measurement.rb.attribution.followup1.service", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzep
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzpg.zzc());
            }
        });
        zzcj = zza("measurement.client.sessions.enable_fix_background_engagement", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzes
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzpx.zza());
            }
        });
        zzck = zza("measurement.client.ad_id_consent_fix", bool2, bool2, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzer
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zznw.zzb());
            }
        });
        zzcl = zza("measurement.dma_consent.client", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzew
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zznp.zzb());
            }
        });
        zzcm = zza("measurement.dma_consent.service", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzev
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zznp.zzd());
            }
        });
        zzcn = zza("measurement.dma_consent.client_bow_check", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzey
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zznp.zzc());
            }
        });
        zzco = zza("measurement.dma_consent.service_gcs_v2", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzex
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zznp.zze());
            }
        });
        zzcp = zza("measurement.dma_consent.service_npa_remote_default", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzfa
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zznp.zzf());
            }
        });
        zzcq = zza("measurement.dma_consent.service_split_batch_on_consent", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzez
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zznp.zzg());
            }
        });
        zzcr = zza("measurement.service.deferred_first_open", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzfc
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zznk.zzb());
            }
        });
        zzcs = zza("measurement.gbraid_campaign.gbraid.client.dev", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzfb
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzoi.zzb());
            }
        });
        zzct = zza("measurement.gbraid_campaign.gbraid.service", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzfe
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzoi.zzc());
            }
        });
        zzcu = zza("measurement.increase_param_lengths", bool, bool, new zzfg() { // from class: com.google.android.gms.measurement.internal.zzfd
            @Override // com.google.android.gms.measurement.internal.zzfg
            public final Object zza() {
                return Boolean.valueOf(zzoo.zzb());
            }
        });
    }

    @VisibleForTesting
    private static <V> zzfi<V> zza(String str, V v, V v2, zzfg<V> zzfgVar) {
        zzfi<V> zzfiVar = new zzfi<>(str, v, v2, zzfgVar);
        zzcv.add(zzfiVar);
        return zzfiVar;
    }

    public static Map<String, String> zza(Context context) {
        com.google.android.gms.internal.measurement.zzfy zzfyVarZza = com.google.android.gms.internal.measurement.zzfy.zza(context.getContentResolver(), com.google.android.gms.internal.measurement.zzgk.zza("com.google.android.gms.measurement"), new Runnable() { // from class: com.google.android.gms.measurement.internal.zzbh
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.gms.internal.measurement.zzgn.zzc();
            }
        });
        return zzfyVarZza == null ? Collections.emptyMap() : zzfyVarZza.zza();
    }
}
