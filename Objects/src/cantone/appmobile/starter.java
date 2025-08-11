package cantone.appmobile;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.debug.*;

public class starter extends  android.app.Service{
	public static class starter_BR extends android.content.BroadcastReceiver {

		@Override
		public void onReceive(android.content.Context context, android.content.Intent intent) {
            BA.LogInfo("** Receiver (starter) OnReceive **");
			android.content.Intent in = new android.content.Intent(context, starter.class);
			if (intent != null)
				in.putExtra("b4a_internal_intent", intent);
            ServiceHelper.StarterHelper.startServiceFromReceiver (context, in, true, BA.class);
		}

	}
    static starter mostCurrent;
	public static BA processBA;
    private ServiceHelper _service;
    public static Class<?> getObject() {
		return starter.class;
	}
	@Override
	public void onCreate() {
        super.onCreate();
        mostCurrent = this;
        if (processBA == null) {
		    processBA = new BA(this, null, null, "cantone.appmobile", "cantone.appmobile.starter");
            if (BA.isShellModeRuntimeCheck(processBA)) {
                processBA.raiseEvent2(null, true, "SHELL", false);
		    }
            try {
                Class.forName(BA.applicationContext.getPackageName() + ".main").getMethod("initializeProcessGlobals").invoke(null, null);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            processBA.loadHtSubs(this.getClass());
            ServiceHelper.init();
        }
        _service = new ServiceHelper(this);
        processBA.service = this;
        
        if (BA.isShellModeRuntimeCheck(processBA)) {
			processBA.raiseEvent2(null, true, "CREATE", true, "cantone.appmobile.starter", processBA, _service, anywheresoftware.b4a.keywords.Common.Density);
		}
        if (!true && ServiceHelper.StarterHelper.startFromServiceCreate(processBA, false) == false) {
				
		}
		else {
            processBA.setActivityPaused(false);
            BA.LogInfo("*** Service (starter) Create ***");
            processBA.raiseEvent(null, "service_create");
        }
        processBA.runHook("oncreate", this, null);
        if (true) {
			ServiceHelper.StarterHelper.runWaitForLayouts();
		}
    }
		@Override
	public void onStart(android.content.Intent intent, int startId) {
		onStartCommand(intent, 0, 0);
    }
    @Override
    public int onStartCommand(final android.content.Intent intent, int flags, int startId) {
    	if (ServiceHelper.StarterHelper.onStartCommand(processBA, new Runnable() {
            public void run() {
                handleStart(intent);
            }}))
			;
		else {
			ServiceHelper.StarterHelper.addWaitForLayout (new Runnable() {
				public void run() {
                    processBA.setActivityPaused(false);
                    BA.LogInfo("** Service (starter) Create **");
                    processBA.raiseEvent(null, "service_create");
					handleStart(intent);
                    ServiceHelper.StarterHelper.removeWaitForLayout();
				}
			});
		}
        processBA.runHook("onstartcommand", this, new Object[] {intent, flags, startId});
		return android.app.Service.START_NOT_STICKY;
    }
    public void onTaskRemoved(android.content.Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
        if (true)
            processBA.raiseEvent(null, "service_taskremoved");
            
    }
    private void handleStart(android.content.Intent intent) {
    	BA.LogInfo("** Service (starter) Start **");
    	java.lang.reflect.Method startEvent = processBA.htSubs.get("service_start");
    	if (startEvent != null) {
    		if (startEvent.getParameterTypes().length > 0) {
    			anywheresoftware.b4a.objects.IntentWrapper iw = ServiceHelper.StarterHelper.handleStartIntent(intent, _service, processBA);
    			processBA.raiseEvent(null, "service_start", iw);
    		}
    		else {
    			processBA.raiseEvent(null, "service_start");
    		}
    	}
    }
	
	@Override
	public void onDestroy() {
        super.onDestroy();
        if (true) {
            BA.LogInfo("** Service (starter) Destroy (ignored)**");
        }
        else {
            BA.LogInfo("** Service (starter) Destroy **");
		    processBA.raiseEvent(null, "service_destroy");
            processBA.service = null;
		    mostCurrent = null;
		    processBA.setActivityPaused(true);
            processBA.runHook("ondestroy", this, null);
        }
	}

@Override
	public android.os.IBinder onBind(android.content.Intent intent) {
		return null;
	}public anywheresoftware.b4a.keywords.Common __c = null;
public static String _latestaction = "";
public static cantone.appmobile.httpjob _j = null;
public static anywheresoftware.b4a.objects.collections.List _coda = null;
public static boolean _hascaricato = false;
public static anywheresoftware.b4a.objects.Timer _uao = null;
public static boolean _forzachiudi = false;
public static boolean _infunzione = false;
public static boolean _inchiusura = false;
public cantone.appmobile.main _main = null;
public cantone.appmobile.changelog _changelog = null;
public cantone.appmobile.codici _codici = null;
public cantone.appmobile.httputils2service _httputils2service = null;
public cantone.appmobile.mostracondizioni _mostracondizioni = null;
public cantone.appmobile.notifiche_cantone _notifiche_cantone = null;
public cantone.appmobile.visualizza _visualizza = null;
public static class _downloaddatamio{
public boolean IsInitialized;
public String link;
public String tipo;
public String posizione;
public int timeout;
public boolean cache;
public Object attivita;
public String attivitaname;
public void Initialize() {
IsInitialized = true;
link = "";
tipo = "";
posizione = "";
timeout = 0;
cache = false;
attivita = new Object();
attivitaname = "";
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static class _animationdata{
public boolean IsInitialized;
public b4a.example3.customlistview CLV;
public int Inizio;
public int Massimo;
public int tempoanimazione;
public int temposuccessivo;
public boolean inverso;
public void Initialize() {
IsInitialized = true;
CLV = new b4a.example3.customlistview();
Inizio = 0;
Massimo = 0;
tempoanimazione = 0;
temposuccessivo = 0;
inverso = false;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _animazioneclv(cantone.appmobile.starter._animationdata _ad,Object _activity) throws Exception{
ResumableSub_AnimazioneCLV rsub = new ResumableSub_AnimazioneCLV(null,_ad,_activity);
rsub.resume(processBA, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_AnimazioneCLV extends BA.ResumableSub {
public ResumableSub_AnimazioneCLV(cantone.appmobile.starter parent,cantone.appmobile.starter._animationdata _ad,Object _activity) {
this.parent = parent;
this._ad = _ad;
this._activity = _activity;
}
cantone.appmobile.starter parent;
cantone.appmobile.starter._animationdata _ad;
Object _activity;
int _i = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _panel = null;
int step7;
int limit7;
int step18;
int limit18;
int step29;
int limit29;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
try {

        switch (state) {
            case -1:
{
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = 1;
 //BA.debugLineNum = 235;BA.debugLine="If ad.temposuccessivo = 0 Then ad.temposuccessivo";
if (true) break;

case 1:
//if
this.state = 6;
if (_ad.temposuccessivo /*int*/ ==0) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
_ad.temposuccessivo /*int*/  = (int) (100);
if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 237;BA.debugLine="If ad.tempoanimazione = 0 Then ad.tempoanimazione";
if (true) break;

case 7:
//if
this.state = 12;
if (_ad.tempoanimazione /*int*/ ==0) { 
this.state = 9;
;}if (true) break;

case 9:
//C
this.state = 12;
_ad.tempoanimazione /*int*/  = (int) (400);
if (true) break;

case 12:
//C
this.state = 13;
;
 //BA.debugLineNum = 238;BA.debugLine="If ad.Inizio > 0 Then ad.Inizio = ad.Inizio - 1";
if (true) break;

case 13:
//if
this.state = 18;
if (_ad.Inizio /*int*/ >0) { 
this.state = 15;
;}if (true) break;

case 15:
//C
this.state = 18;
_ad.Inizio /*int*/  = (int) (_ad.Inizio /*int*/ -1);
if (true) break;

case 18:
//C
this.state = 19;
;
 //BA.debugLineNum = 239;BA.debugLine="If ad.Inizio = 0 And ad.CLV.Size > 0 Then ad.Iniz";
if (true) break;

case 19:
//if
this.state = 24;
if (_ad.Inizio /*int*/ ==0 && _ad.CLV /*b4a.example3.customlistview*/ ._getsize()>0) { 
this.state = 21;
;}if (true) break;

case 21:
//C
this.state = 24;
_ad.Inizio /*int*/  = _ad.CLV /*b4a.example3.customlistview*/ ._getfirstvisibleindex();
if (true) break;

case 24:
//C
this.state = 25;
;
 //BA.debugLineNum = 240;BA.debugLine="If ad.Massimo = 0 And ad.CLV.Size > 0 Then ad.Mas";
if (true) break;

case 25:
//if
this.state = 30;
if (_ad.Massimo /*int*/ ==0 && _ad.CLV /*b4a.example3.customlistview*/ ._getsize()>0) { 
this.state = 27;
;}if (true) break;

case 27:
//C
this.state = 30;
_ad.Massimo /*int*/  = (int) ((_ad.CLV /*b4a.example3.customlistview*/ ._getlastvisibleindex()+1)-_ad.Inizio /*int*/ );
if (true) break;

case 30:
//C
this.state = 31;
;
 //BA.debugLineNum = 241;BA.debugLine="If (ad.Massimo + ad.Inizio) > ad.CLV.Size Then ad";
if (true) break;

case 31:
//if
this.state = 36;
if ((_ad.Massimo /*int*/ +_ad.Inizio /*int*/ )>_ad.CLV /*b4a.example3.customlistview*/ ._getsize()) { 
this.state = 33;
;}if (true) break;

case 33:
//C
this.state = 36;
_ad.Massimo /*int*/  = (int) ((_ad.CLV /*b4a.example3.customlistview*/ ._getsize()-_ad.Inizio /*int*/ ));
if (true) break;

case 36:
//C
this.state = 37;
;
 //BA.debugLineNum = 243;BA.debugLine="For i = ad.Inizio To (ad.Massimo + ad.Inizio) - 1";
if (true) break;

case 37:
//for
this.state = 52;
step7 = 1;
limit7 = (int) ((_ad.Massimo /*int*/ +_ad.Inizio /*int*/ )-1);
_i = _ad.Inizio /*int*/  ;
this.state = 95;
if (true) break;

case 95:
//C
this.state = 52;
if ((step7 > 0 && _i <= limit7) || (step7 < 0 && _i >= limit7)) this.state = 39;
if (true) break;

case 96:
//C
this.state = 95;
_i = ((int)(0 + _i + step7)) ;
if (true) break;

case 39:
//C
this.state = 40;
 //BA.debugLineNum = 244;BA.debugLine="Try";
if (true) break;

case 40:
//try
this.state = 51;
this.catchState = 50;
this.state = 42;
if (true) break;

case 42:
//C
this.state = 43;
this.catchState = 50;
 //BA.debugLineNum = 245;BA.debugLine="If ad.CLV.Size - 1 < i Then Exit";
if (true) break;

case 43:
//if
this.state = 48;
if (_ad.CLV /*b4a.example3.customlistview*/ ._getsize()-1<_i) { 
this.state = 45;
;}if (true) break;

case 45:
//C
this.state = 48;
this.state = 52;
if (true) break;
if (true) break;

case 48:
//C
this.state = 51;
;
 //BA.debugLineNum = 247;BA.debugLine="Dim panel As B4XView = ad.CLV.GetPanel(i)";
_panel = new anywheresoftware.b4a.objects.B4XViewWrapper();
_panel = _ad.CLV /*b4a.example3.customlistview*/ ._getpanel(_i);
 //BA.debugLineNum = 248;BA.debugLine="panel.Visible = ad.inverso";
_panel.setVisible(_ad.inverso /*boolean*/ );
 if (true) break;

case 50:
//C
this.state = 51;
this.catchState = 0;
 //BA.debugLineNum = 250;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("48192016",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 251;BA.debugLine="Log(\"Errore durante il primo passaggio di Anima";
anywheresoftware.b4a.keywords.Common.LogImpl("48192017","Errore durante il primo passaggio di Animazione CLV",0);
 if (true) break;
if (true) break;

case 51:
//C
this.state = 96;
this.catchState = 0;
;
 if (true) break;
if (true) break;

case 52:
//C
this.state = 53;
;
 //BA.debugLineNum = 255;BA.debugLine="Sleep(0)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (0));
this.state = 97;
return;
case 97:
//C
this.state = 53;
;
 //BA.debugLineNum = 257;BA.debugLine="For i = ad.Inizio To (ad.Massimo + ad.Inizio) - 1";
if (true) break;

case 53:
//for
this.state = 68;
step18 = 1;
limit18 = (int) ((_ad.Massimo /*int*/ +_ad.Inizio /*int*/ )-1);
_i = _ad.Inizio /*int*/  ;
this.state = 98;
if (true) break;

case 98:
//C
this.state = 68;
if ((step18 > 0 && _i <= limit18) || (step18 < 0 && _i >= limit18)) this.state = 55;
if (true) break;

case 99:
//C
this.state = 98;
_i = ((int)(0 + _i + step18)) ;
if (true) break;

case 55:
//C
this.state = 56;
 //BA.debugLineNum = 258;BA.debugLine="Try";
if (true) break;

case 56:
//try
this.state = 67;
this.catchState = 66;
this.state = 58;
if (true) break;

case 58:
//C
this.state = 59;
this.catchState = 66;
 //BA.debugLineNum = 259;BA.debugLine="If ad.CLV.Size - 1 < i Then Exit";
if (true) break;

case 59:
//if
this.state = 64;
if (_ad.CLV /*b4a.example3.customlistview*/ ._getsize()-1<_i) { 
this.state = 61;
;}if (true) break;

case 61:
//C
this.state = 64;
this.state = 68;
if (true) break;
if (true) break;

case 64:
//C
this.state = 67;
;
 //BA.debugLineNum = 261;BA.debugLine="Dim panel As B4XView = ad.CLV.GetPanel(i)";
_panel = new anywheresoftware.b4a.objects.B4XViewWrapper();
_panel = _ad.CLV /*b4a.example3.customlistview*/ ._getpanel(_i);
 //BA.debugLineNum = 262;BA.debugLine="panel.SetVisibleAnimated(ad.tempoanimazione, No";
_panel.SetVisibleAnimated(_ad.tempoanimazione /*int*/ ,anywheresoftware.b4a.keywords.Common.Not(_ad.inverso /*boolean*/ ));
 //BA.debugLineNum = 263;BA.debugLine="Wait For (Sleepy(ad.temposuccessivo, Null)) Com";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _sleepy((long) (_ad.temposuccessivo /*int*/ ),anywheresoftware.b4a.keywords.Common.Null));
this.state = 100;
return;
case 100:
//C
this.state = 67;
;
 if (true) break;

case 66:
//C
this.state = 67;
this.catchState = 0;
 //BA.debugLineNum = 265;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("48192031",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 266;BA.debugLine="Log(\"Errore durante il secondo passaggio di Ani";
anywheresoftware.b4a.keywords.Common.LogImpl("48192032","Errore durante il secondo passaggio di Animazione CLV",0);
 if (true) break;
if (true) break;

case 67:
//C
this.state = 99;
this.catchState = 0;
;
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 270;BA.debugLine="For i = ad.Inizio To (ad.Massimo + ad.Inizio) - 1";

case 68:
//for
this.state = 83;
step29 = 1;
limit29 = (int) ((_ad.Massimo /*int*/ +_ad.Inizio /*int*/ )-1);
_i = _ad.Inizio /*int*/  ;
this.state = 101;
if (true) break;

case 101:
//C
this.state = 83;
if ((step29 > 0 && _i <= limit29) || (step29 < 0 && _i >= limit29)) this.state = 70;
if (true) break;

case 102:
//C
this.state = 101;
_i = ((int)(0 + _i + step29)) ;
if (true) break;

case 70:
//C
this.state = 71;
 //BA.debugLineNum = 271;BA.debugLine="Try";
if (true) break;

case 71:
//try
this.state = 82;
this.catchState = 81;
this.state = 73;
if (true) break;

case 73:
//C
this.state = 74;
this.catchState = 81;
 //BA.debugLineNum = 272;BA.debugLine="If ad.CLV.Size - 1 < i Then Exit";
if (true) break;

case 74:
//if
this.state = 79;
if (_ad.CLV /*b4a.example3.customlistview*/ ._getsize()-1<_i) { 
this.state = 76;
;}if (true) break;

case 76:
//C
this.state = 79;
this.state = 83;
if (true) break;
if (true) break;

case 79:
//C
this.state = 82;
;
 //BA.debugLineNum = 273;BA.debugLine="Dim panel As B4XView = ad.CLV.GetPanel(i)";
_panel = new anywheresoftware.b4a.objects.B4XViewWrapper();
_panel = _ad.CLV /*b4a.example3.customlistview*/ ._getpanel(_i);
 //BA.debugLineNum = 274;BA.debugLine="panel.Visible = Not(ad.inverso)";
_panel.setVisible(anywheresoftware.b4a.keywords.Common.Not(_ad.inverso /*boolean*/ ));
 if (true) break;

case 81:
//C
this.state = 82;
this.catchState = 0;
 //BA.debugLineNum = 276;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("48192042",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 277;BA.debugLine="Log(\"Errore durante il terzo passaggio di Anima";
anywheresoftware.b4a.keywords.Common.LogImpl("48192043","Errore durante il terzo passaggio di Animazione CLV",0);
 if (true) break;
if (true) break;

case 82:
//C
this.state = 102;
this.catchState = 0;
;
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 281;BA.debugLine="If Activity <> Null Then";

case 83:
//if
this.state = 94;
if (_activity!= null) { 
this.state = 85;
}if (true) break;

case 85:
//C
this.state = 86;
 //BA.debugLineNum = 282;BA.debugLine="If IsPaused(Activity) And forzachiudi = False Th";
if (true) break;

case 86:
//if
this.state = 93;
if (anywheresoftware.b4a.keywords.Common.IsPaused(processBA,_activity) && parent._forzachiudi==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 88;
}if (true) break;

case 88:
//C
this.state = 89;
 //BA.debugLineNum = 283;BA.debugLine="Do While IsPaused(Activity)";
if (true) break;

case 89:
//do while
this.state = 92;
while (anywheresoftware.b4a.keywords.Common.IsPaused(processBA,_activity)) {
this.state = 91;
if (true) break;
}
if (true) break;

case 91:
//C
this.state = 89;
 //BA.debugLineNum = 284;BA.debugLine="Wait For (Sleepy(1000, Null)) Complete";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _sleepy((long) (1000),anywheresoftware.b4a.keywords.Common.Null));
this.state = 103;
return;
case 103:
//C
this.state = 89;
;
 if (true) break;

case 92:
//C
this.state = 93;
;
 if (true) break;

case 93:
//C
this.state = 94;
;
 if (true) break;

case 94:
//C
this.state = -1;
;
 //BA.debugLineNum = 289;BA.debugLine="Return Null";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,anywheresoftware.b4a.keywords.Common.Null);return;};
 //BA.debugLineNum = 290;BA.debugLine="End Sub";
if (true) break;
}} 
       catch (Exception e0) {
			
if (catchState == 0)
    throw e0;
else {
    state = catchState;
processBA.setLastException(e0);}
            }
        }
    }
}
public static void  _complete() throws Exception{
}
public static boolean  _application_error(anywheresoftware.b4a.objects.B4AException _error,String _stacktrace) throws Exception{
 //BA.debugLineNum = 38;BA.debugLine="Sub Application_Error (Error As Exception, StackTr";
 //BA.debugLineNum = 39;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 40;BA.debugLine="End Sub";
return false;
}
public static void  _forzachiusura() throws Exception{
ResumableSub_forzachiusura rsub = new ResumableSub_forzachiusura(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_forzachiusura extends BA.ResumableSub {
public ResumableSub_forzachiusura(cantone.appmobile.starter parent) {
this.parent = parent;
}
cantone.appmobile.starter parent;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
try {

        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 205;BA.debugLine="inchiusura = True";
parent._inchiusura = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 206;BA.debugLine="Log(\"Forza la chiusura del servizio Starter...\")";
anywheresoftware.b4a.keywords.Common.LogImpl("48126466","Forza la chiusura del servizio Starter...",0);
 //BA.debugLineNum = 208;BA.debugLine="forzachiudi = True";
parent._forzachiudi = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 209;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 6;
this.catchState = 5;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 6;
this.catchState = 5;
 //BA.debugLineNum = 210;BA.debugLine="j.Release";
parent._j._release /*String*/ ();
 if (true) break;

case 5:
//C
this.state = 6;
this.catchState = 0;
 //BA.debugLineNum = 212;BA.debugLine="Log(\"Errore j.Release in forzachiusura [Servizio";
anywheresoftware.b4a.keywords.Common.LogImpl("48126472","Errore j.Release in forzachiusura [Servizio Starter]",0);
 if (true) break;
if (true) break;

case 6:
//C
this.state = 7;
this.catchState = 0;
;
 //BA.debugLineNum = 214;BA.debugLine="StopService(HttpUtils2Service)";
anywheresoftware.b4a.keywords.Common.StopService(processBA,(Object)(parent.mostCurrent._httputils2service.getObject()));
 //BA.debugLineNum = 215;BA.debugLine="hascaricato = True";
parent._hascaricato = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 216;BA.debugLine="uao.Enabled = False";
parent._uao.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 218;BA.debugLine="If coda.IsInitialized Then";
if (true) break;

case 7:
//if
this.state = 14;
if (parent._coda.IsInitialized()) { 
this.state = 9;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 219;BA.debugLine="Do While coda.Size > 0 Or forzachiudi = False";
if (true) break;

case 10:
//do while
this.state = 13;
while (parent._coda.getSize()>0 || parent._forzachiudi==anywheresoftware.b4a.keywords.Common.False) {
this.state = 12;
if (true) break;
}
if (true) break;

case 12:
//C
this.state = 10;
 //BA.debugLineNum = 220;BA.debugLine="forzachiudi = True";
parent._forzachiudi = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 221;BA.debugLine="coda.Clear";
parent._coda.Clear();
 //BA.debugLineNum = 222;BA.debugLine="Wait For (Sleepy(200, Null)) Complete";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _sleepy((long) (200),anywheresoftware.b4a.keywords.Common.Null));
this.state = 15;
return;
case 15:
//C
this.state = 10;
;
 if (true) break;

case 13:
//C
this.state = 14;
;
 if (true) break;

case 14:
//C
this.state = -1;
;
 //BA.debugLineNum = 226;BA.debugLine="infunzione = False";
parent._infunzione = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 228;BA.debugLine="inchiusura = False";
parent._inchiusura = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 229;BA.debugLine="End Sub";
if (true) break;
}} 
       catch (Exception e0) {
			
if (catchState == 0)
    throw e0;
else {
    state = catchState;
processBA.setLastException(e0);}
            }
        }
    }
}
public static String  _jobdone(cantone.appmobile.httpjob _job) throws Exception{
 //BA.debugLineNum = 161;BA.debugLine="Sub JobDone (job As HttpJob)";
 //BA.debugLineNum = 162;BA.debugLine="hascaricato = True";
_hascaricato = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 163;BA.debugLine="uao.Enabled = False";
_uao.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 164;BA.debugLine="End Sub";
return "";
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 6;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 8;BA.debugLine="Public latestaction As String = \"home\"";
_latestaction = "home";
 //BA.debugLineNum = 10;BA.debugLine="Type DownloadDataMio (link As String, tipo As Str";
;
 //BA.debugLineNum = 11;BA.debugLine="Type AnimationData (CLV As CustomListView, Inizio";
;
 //BA.debugLineNum = 14;BA.debugLine="Private j As HttpJob";
_j = new cantone.appmobile.httpjob();
 //BA.debugLineNum = 15;BA.debugLine="Public coda As List";
_coda = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 16;BA.debugLine="Private hascaricato As Boolean = True";
_hascaricato = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 17;BA.debugLine="Private uao As Timer";
_uao = new anywheresoftware.b4a.objects.Timer();
 //BA.debugLineNum = 19;BA.debugLine="Private forzachiudi As Boolean = False";
_forzachiudi = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 21;BA.debugLine="Public infunzione As Boolean = False";
_infunzione = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 22;BA.debugLine="Public inchiusura As Boolean = False";
_inchiusura = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 23;BA.debugLine="End Sub";
return "";
}
public static anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _scarica(cantone.appmobile.starter._downloaddatamio _dd) throws Exception{
ResumableSub_Scarica rsub = new ResumableSub_Scarica(null,_dd);
rsub.resume(processBA, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_Scarica extends BA.ResumableSub {
public ResumableSub_Scarica(cantone.appmobile.starter parent,cantone.appmobile.starter._downloaddatamio _dd) {
this.parent = parent;
this._dd = _dd;
}
cantone.appmobile.starter parent;
cantone.appmobile.starter._downloaddatamio _dd;
String _toreturn = "";
String _position = "";
anywheresoftware.b4a.objects.streams.File.OutputStreamWrapper _outstream = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
try {

        switch (state) {
            case -1:
{
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = 1;
 //BA.debugLineNum = 48;BA.debugLine="infunzione = True";
parent._infunzione = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 50;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 118;
this.catchState = 101;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 4;
this.catchState = 101;
 //BA.debugLineNum = 51;BA.debugLine="If coda.IsInitialized = False Then coda.Initiali";
if (true) break;

case 4:
//if
this.state = 9;
if (parent._coda.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 6;
;}if (true) break;

case 6:
//C
this.state = 9;
parent._coda.Initialize();
if (true) break;

case 9:
//C
this.state = 10;
;
 //BA.debugLineNum = 53;BA.debugLine="If dd.timeout = 0 Then dd.timeout = 10000";
if (true) break;

case 10:
//if
this.state = 15;
if (_dd.timeout /*int*/ ==0) { 
this.state = 12;
;}if (true) break;

case 12:
//C
this.state = 15;
_dd.timeout /*int*/  = (int) (10000);
if (true) break;

case 15:
//C
this.state = 16;
;
 //BA.debugLineNum = 54;BA.debugLine="coda.Add(dd.link)";
parent._coda.Add((Object)(_dd.link /*String*/ ));
 //BA.debugLineNum = 56;BA.debugLine="If coda.IndexOf(dd.link) > 0 Then";
if (true) break;

case 16:
//if
this.state = 31;
if (parent._coda.IndexOf((Object)(_dd.link /*String*/ ))>0) { 
this.state = 18;
}if (true) break;

case 18:
//C
this.state = 19;
 //BA.debugLineNum = 57;BA.debugLine="Log(\"Attendo il Download in Corso ... [\" & coda";
anywheresoftware.b4a.keywords.Common.LogImpl("47864330","Attendo il Download in Corso ... ["+BA.ObjectToString(parent._coda.Get((int) (0)))+"]",0);
 //BA.debugLineNum = 59;BA.debugLine="Do While coda.IndexOf(dd.link) > 0";
if (true) break;

case 19:
//do while
this.state = 22;
while (parent._coda.IndexOf((Object)(_dd.link /*String*/ ))>0) {
this.state = 21;
if (true) break;
}
if (true) break;

case 21:
//C
this.state = 19;
 //BA.debugLineNum = 60;BA.debugLine="Wait For (Sleepy(500, Null)) Complete";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _sleepy((long) (500),anywheresoftware.b4a.keywords.Common.Null));
this.state = 119;
return;
case 119:
//C
this.state = 19;
;
 if (true) break;
;
 //BA.debugLineNum = 63;BA.debugLine="If forzachiudi Then";

case 22:
//if
this.state = 25;
if (parent._forzachiudi) { 
this.state = 24;
}if (true) break;

case 24:
//C
this.state = 25;
 //BA.debugLineNum = 64;BA.debugLine="forzachiusura";
_forzachiusura();
 //BA.debugLineNum = 65;BA.debugLine="Return \"\"";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(""));return;};
 if (true) break;
;
 //BA.debugLineNum = 67;BA.debugLine="If coda.IndexOf(dd.link) = -1 Then Return \"\"";

case 25:
//if
this.state = 30;
if (parent._coda.IndexOf((Object)(_dd.link /*String*/ ))==-1) { 
this.state = 27;
;}if (true) break;

case 27:
//C
this.state = 30;
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(""));return;};
if (true) break;

case 30:
//C
this.state = 31;
;
 if (true) break;

case 31:
//C
this.state = 32;
;
 //BA.debugLineNum = 70;BA.debugLine="forzachiudi = False";
parent._forzachiudi = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 72;BA.debugLine="Dim toreturn As String = \"\"";
_toreturn = "";
 //BA.debugLineNum = 73;BA.debugLine="If uao.IsInitialized = False Then uao.Initialize";
if (true) break;

case 32:
//if
this.state = 37;
if (parent._uao.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 34;
;}if (true) break;

case 34:
//C
this.state = 37;
parent._uao.Initialize(processBA,"uao",(long) (_dd.timeout /*int*/ ));
if (true) break;

case 37:
//C
this.state = 38;
;
 //BA.debugLineNum = 74;BA.debugLine="uao.Interval = dd.timeout";
parent._uao.setInterval((long) (_dd.timeout /*int*/ ));
 //BA.debugLineNum = 75;BA.debugLine="uao.Enabled = True";
parent._uao.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 77;BA.debugLine="Try";
if (true) break;

case 38:
//try
this.state = 75;
this.catchState = 68;
this.state = 40;
if (true) break;

case 40:
//C
this.state = 41;
this.catchState = 68;
 //BA.debugLineNum = 78;BA.debugLine="Log(\"Eseguo il Download di: \" & dd.link)";
anywheresoftware.b4a.keywords.Common.LogImpl("47864351","Eseguo il Download di: "+_dd.link /*String*/ ,0);
 //BA.debugLineNum = 79;BA.debugLine="j.Initialize(\"\", Me)";
parent._j._initialize /*String*/ (processBA,"",starter.getObject());
 //BA.debugLineNum = 80;BA.debugLine="j.Download(dd.link)";
parent._j._download /*String*/ (_dd.link /*String*/ );
 //BA.debugLineNum = 81;BA.debugLine="j.GetRequest.Timeout = dd.timeout";
parent._j._getrequest /*anywheresoftware.b4h.okhttp.OkHttpClientWrapper.OkHttpRequest*/ ().setTimeout(_dd.timeout /*int*/ );
 //BA.debugLineNum = 83;BA.debugLine="hascaricato = False";
parent._hascaricato = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 85;BA.debugLine="Do While hascaricato = False";
if (true) break;

case 41:
//do while
this.state = 44;
while (parent._hascaricato==anywheresoftware.b4a.keywords.Common.False) {
this.state = 43;
if (true) break;
}
if (true) break;

case 43:
//C
this.state = 41;
 //BA.debugLineNum = 86;BA.debugLine="Wait For (Sleepy(200, Null)) Complete";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _sleepy((long) (200),anywheresoftware.b4a.keywords.Common.Null));
this.state = 120;
return;
case 120:
//C
this.state = 41;
;
 if (true) break;

case 44:
//C
this.state = 45;
;
 //BA.debugLineNum = 89;BA.debugLine="uao.Enabled = False";
parent._uao.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 91;BA.debugLine="If j.Success Then";
if (true) break;

case 45:
//if
this.state = 66;
if (parent._j._success /*boolean*/ ) { 
this.state = 47;
}if (true) break;

case 47:
//C
this.state = 48;
 //BA.debugLineNum = 92;BA.debugLine="Select dd.tipo";
if (true) break;

case 48:
//select
this.state = 65;
switch (BA.switchObjectToInt(_dd.tipo /*String*/ ,"file","string")) {
case 0: {
this.state = 50;
if (true) break;
}
case 1: {
this.state = 64;
if (true) break;
}
}
if (true) break;

case 50:
//C
this.state = 51;
 //BA.debugLineNum = 94;BA.debugLine="Try";
if (true) break;

case 51:
//try
this.state = 62;
this.catchState = 61;
this.state = 53;
if (true) break;

case 53:
//C
this.state = 54;
this.catchState = 61;
 //BA.debugLineNum = 95;BA.debugLine="Dim position As String = File.DirInternal";
_position = anywheresoftware.b4a.keywords.Common.File.getDirInternal();
 //BA.debugLineNum = 96;BA.debugLine="If dd.cache Then position = File.DirInterna";
if (true) break;

case 54:
//if
this.state = 59;
if (_dd.cache /*boolean*/ ) { 
this.state = 56;
;}if (true) break;

case 56:
//C
this.state = 59;
_position = anywheresoftware.b4a.keywords.Common.File.getDirInternalCache();
if (true) break;

case 59:
//C
this.state = 62;
;
 //BA.debugLineNum = 98;BA.debugLine="File.Delete(position, dd.posizione)";
anywheresoftware.b4a.keywords.Common.File.Delete(_position,_dd.posizione /*String*/ );
 //BA.debugLineNum = 99;BA.debugLine="Dim OutStream As OutputStream";
_outstream = new anywheresoftware.b4a.objects.streams.File.OutputStreamWrapper();
 //BA.debugLineNum = 100;BA.debugLine="OutStream = File.OpenOutput(position, dd.po";
_outstream = anywheresoftware.b4a.keywords.Common.File.OpenOutput(_position,_dd.posizione /*String*/ ,anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 101;BA.debugLine="File.Copy2(j.GetInputStream, OutStream)";
anywheresoftware.b4a.keywords.Common.File.Copy2((java.io.InputStream)(parent._j._getinputstream /*anywheresoftware.b4a.objects.streams.File.InputStreamWrapper*/ ().getObject()),(java.io.OutputStream)(_outstream.getObject()));
 //BA.debugLineNum = 102;BA.debugLine="OutStream.Close";
_outstream.Close();
 //BA.debugLineNum = 104;BA.debugLine="toreturn = \"ok\"";
_toreturn = "ok";
 if (true) break;

case 61:
//C
this.state = 62;
this.catchState = 68;
 //BA.debugLineNum = 106;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("47864379",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 107;BA.debugLine="Log(\"Errore durante la copia del File: \" &";
anywheresoftware.b4a.keywords.Common.LogImpl("47864380","Errore durante la copia del File: "+_dd.posizione /*String*/ ,0);
 if (true) break;
if (true) break;

case 62:
//C
this.state = 65;
this.catchState = 68;
;
 if (true) break;

case 64:
//C
this.state = 65;
 //BA.debugLineNum = 110;BA.debugLine="toreturn = j.GetString";
_toreturn = parent._j._getstring /*String*/ ();
 if (true) break;

case 65:
//C
this.state = 66;
;
 if (true) break;

case 66:
//C
this.state = 75;
;
 if (true) break;

case 68:
//C
this.state = 69;
this.catchState = 101;
 //BA.debugLineNum = 114;BA.debugLine="If uao.IsInitialized Then uao.Enabled = False";
if (true) break;

case 69:
//if
this.state = 74;
if (parent._uao.IsInitialized()) { 
this.state = 71;
;}if (true) break;

case 71:
//C
this.state = 74;
parent._uao.setEnabled(anywheresoftware.b4a.keywords.Common.False);
if (true) break;

case 74:
//C
this.state = 75;
;
 //BA.debugLineNum = 115;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("47864388",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 116;BA.debugLine="Log(\"Errore durante il Download del File: \" & d";
anywheresoftware.b4a.keywords.Common.LogImpl("47864389","Errore durante il Download del File: "+_dd.link /*String*/ ,0);
 if (true) break;
if (true) break;

case 75:
//C
this.state = 76;
this.catchState = 101;
;
 //BA.debugLineNum = 119;BA.debugLine="j.Release";
parent._j._release /*String*/ ();
 //BA.debugLineNum = 121;BA.debugLine="If coda.Size > 0 Then";
if (true) break;

case 76:
//if
this.state = 85;
if (parent._coda.getSize()>0) { 
this.state = 78;
}if (true) break;

case 78:
//C
this.state = 79;
 //BA.debugLineNum = 122;BA.debugLine="If coda.Get(0) = dd.link Then coda.RemoveAt(0)";
if (true) break;

case 79:
//if
this.state = 84;
if ((parent._coda.Get((int) (0))).equals((Object)(_dd.link /*String*/ ))) { 
this.state = 81;
;}if (true) break;

case 81:
//C
this.state = 84;
parent._coda.RemoveAt((int) (0));
if (true) break;

case 84:
//C
this.state = 85;
;
 //BA.debugLineNum = 123;BA.debugLine="Log(\"Rimosso dalla coda: \" & dd.link)";
anywheresoftware.b4a.keywords.Common.LogImpl("47864396","Rimosso dalla coda: "+_dd.link /*String*/ ,0);
 if (true) break;
;
 //BA.debugLineNum = 126;BA.debugLine="If dd.attivita <> Null Then";

case 85:
//if
this.state = 96;
if (_dd.attivita /*Object*/ != null) { 
this.state = 87;
}if (true) break;

case 87:
//C
this.state = 88;
 //BA.debugLineNum = 127;BA.debugLine="If IsPaused(dd.attivita) And forzachiudi = Fals";
if (true) break;

case 88:
//if
this.state = 95;
if (anywheresoftware.b4a.keywords.Common.IsPaused(processBA,_dd.attivita /*Object*/ ) && parent._forzachiudi==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 90;
}if (true) break;

case 90:
//C
this.state = 91;
 //BA.debugLineNum = 128;BA.debugLine="Log(\"Attività in pausa, attendo... [\" & dd.lin";
anywheresoftware.b4a.keywords.Common.LogImpl("47864401","Attività in pausa, attendo... ["+_dd.link /*String*/ +"]",0);
 //BA.debugLineNum = 130;BA.debugLine="Do While IsPaused(dd.attivita) And forzachiudi";
if (true) break;

case 91:
//do while
this.state = 94;
while (anywheresoftware.b4a.keywords.Common.IsPaused(processBA,_dd.attivita /*Object*/ ) && parent._forzachiudi==anywheresoftware.b4a.keywords.Common.False) {
this.state = 93;
if (true) break;
}
if (true) break;

case 93:
//C
this.state = 91;
 //BA.debugLineNum = 131;BA.debugLine="Wait For (Sleepy(1000, Null)) Complete";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _sleepy((long) (1000),anywheresoftware.b4a.keywords.Common.Null));
this.state = 121;
return;
case 121:
//C
this.state = 91;
;
 if (true) break;

case 94:
//C
this.state = 95;
;
 //BA.debugLineNum = 134;BA.debugLine="Log(\"Attività ripristinata! [\" & dd.link & \"]\"";
anywheresoftware.b4a.keywords.Common.LogImpl("47864407","Attività ripristinata! ["+_dd.link /*String*/ +"]",0);
 if (true) break;

case 95:
//C
this.state = 96;
;
 if (true) break;
;
 //BA.debugLineNum = 138;BA.debugLine="If forzachiudi Then";

case 96:
//if
this.state = 99;
if (parent._forzachiudi) { 
this.state = 98;
}if (true) break;

case 98:
//C
this.state = 99;
 //BA.debugLineNum = 139;BA.debugLine="forzachiusura";
_forzachiusura();
 //BA.debugLineNum = 140;BA.debugLine="Return \"\"";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(""));return;};
 if (true) break;

case 99:
//C
this.state = 118;
;
 //BA.debugLineNum = 143;BA.debugLine="Return toreturn";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(_toreturn));return;};
 if (true) break;

case 101:
//C
this.state = 102;
this.catchState = 0;
 //BA.debugLineNum = 145;BA.debugLine="Log(\"Errore fatale del Servizio Download!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("47864418","Errore fatale del Servizio Download!",0);
 //BA.debugLineNum = 146;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("47864419",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 148;BA.debugLine="Try";
if (true) break;

case 102:
//try
this.state = 117;
this.catchState = 116;
this.state = 104;
if (true) break;

case 104:
//C
this.state = 105;
this.catchState = 116;
 //BA.debugLineNum = 149;BA.debugLine="If coda.IsInitialized Then";
if (true) break;

case 105:
//if
this.state = 114;
if (parent._coda.IsInitialized()) { 
this.state = 107;
}if (true) break;

case 107:
//C
this.state = 108;
 //BA.debugLineNum = 150;BA.debugLine="If coda.IndexOf(dd.link) > -1 Then coda.Remove";
if (true) break;

case 108:
//if
this.state = 113;
if (parent._coda.IndexOf((Object)(_dd.link /*String*/ ))>-1) { 
this.state = 110;
;}if (true) break;

case 110:
//C
this.state = 113;
parent._coda.RemoveAt(parent._coda.IndexOf((Object)(_dd.link /*String*/ )));
if (true) break;

case 113:
//C
this.state = 114;
;
 if (true) break;

case 114:
//C
this.state = 117;
;
 if (true) break;

case 116:
//C
this.state = 117;
this.catchState = 0;
 //BA.debugLineNum = 153;BA.debugLine="Log(\"Errore di Rimozione di [\" & dd.link & \"] d";
anywheresoftware.b4a.keywords.Common.LogImpl("47864426","Errore di Rimozione di ["+_dd.link /*String*/ +"] durante l'errore super fatale [Starter]",0);
 //BA.debugLineNum = 154;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("47864427",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 117:
//C
this.state = 118;
this.catchState = 0;
;
 if (true) break;
if (true) break;

case 118:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 158;BA.debugLine="Return \"\"";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(""));return;};
 //BA.debugLineNum = 159;BA.debugLine="End Sub";
if (true) break;
}} 
       catch (Exception e0) {
			
if (catchState == 0)
    throw e0;
else {
    state = catchState;
processBA.setLastException(e0);}
            }
        }
    }
}
public static String  _service_create() throws Exception{
 //BA.debugLineNum = 25;BA.debugLine="Sub Service_Create";
 //BA.debugLineNum = 27;BA.debugLine="End Sub";
return "";
}
public static String  _service_destroy() throws Exception{
 //BA.debugLineNum = 42;BA.debugLine="Sub Service_Destroy";
 //BA.debugLineNum = 43;BA.debugLine="Log(\"Servizio Starter Arrestato.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("4655361","Servizio Starter Arrestato.",0);
 //BA.debugLineNum = 44;BA.debugLine="End Sub";
return "";
}
public static String  _service_start(anywheresoftware.b4a.objects.IntentWrapper _startingintent) throws Exception{
 //BA.debugLineNum = 29;BA.debugLine="Sub Service_Start (StartingIntent As Intent)";
 //BA.debugLineNum = 31;BA.debugLine="End Sub";
return "";
}
public static String  _service_taskremoved() throws Exception{
 //BA.debugLineNum = 33;BA.debugLine="Sub Service_TaskRemoved";
 //BA.debugLineNum = 35;BA.debugLine="End Sub";
return "";
}
public static anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _sleepy(long _ms,Object _activity) throws Exception{
ResumableSub_Sleepy rsub = new ResumableSub_Sleepy(null,_ms,_activity);
rsub.resume(processBA, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_Sleepy extends BA.ResumableSub {
public ResumableSub_Sleepy(cantone.appmobile.starter parent,long _ms,Object _activity) {
this.parent = parent;
this._ms = _ms;
this._activity = _activity;
}
cantone.appmobile.starter parent;
long _ms;
Object _activity;
anywheresoftware.b4a.objects.Timer _heiii = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
{
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = 1;
 //BA.debugLineNum = 178;BA.debugLine="infunzione = True";
parent._infunzione = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 180;BA.debugLine="Dim heiii As Timer";
_heiii = new anywheresoftware.b4a.objects.Timer();
 //BA.debugLineNum = 181;BA.debugLine="heiii.Initialize(\"heiii\", ms)";
_heiii.Initialize(processBA,"heiii",_ms);
 //BA.debugLineNum = 183;BA.debugLine="If Activity <> Null Then";
if (true) break;

case 1:
//if
this.state = 10;
if (_activity!= null) { 
this.state = 3;
}else {
this.state = 9;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 184;BA.debugLine="heiii.Enabled = True";
_heiii.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 185;BA.debugLine="Wait For (heiii) heiii_Tick";
anywheresoftware.b4a.keywords.Common.WaitFor("heiii_tick", processBA, this, (Object)(_heiii));
this.state = 11;
return;
case 11:
//C
this.state = 4;
;
 //BA.debugLineNum = 186;BA.debugLine="heiii.Enabled = False";
_heiii.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 187;BA.debugLine="heiii.Interval = 1000";
_heiii.setInterval((long) (1000));
 //BA.debugLineNum = 190;BA.debugLine="Do While IsPaused(Activity) And (forzachiudi = F";
if (true) break;

case 4:
//do while
this.state = 7;
while (anywheresoftware.b4a.keywords.Common.IsPaused(processBA,_activity) && (parent._forzachiudi==anywheresoftware.b4a.keywords.Common.False || _ms==501)) {
this.state = 6;
if (true) break;
}
if (true) break;

case 6:
//C
this.state = 4;
 //BA.debugLineNum = 191;BA.debugLine="heiii.Enabled = True";
_heiii.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 192;BA.debugLine="Wait For (heiii) heiii_Tick";
anywheresoftware.b4a.keywords.Common.WaitFor("heiii_tick", processBA, this, (Object)(_heiii));
this.state = 12;
return;
case 12:
//C
this.state = 4;
;
 //BA.debugLineNum = 193;BA.debugLine="heiii.Enabled = False";
_heiii.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 if (true) break;

case 7:
//C
this.state = 10;
;
 if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 196;BA.debugLine="heiii.Enabled = True";
_heiii.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 197;BA.debugLine="Wait For (heiii) heiii_Tick";
anywheresoftware.b4a.keywords.Common.WaitFor("heiii_tick", processBA, this, (Object)(_heiii));
this.state = 13;
return;
case 13:
//C
this.state = 10;
;
 //BA.debugLineNum = 198;BA.debugLine="heiii.Enabled = False";
_heiii.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 if (true) break;

case 10:
//C
this.state = -1;
;
 //BA.debugLineNum = 201;BA.debugLine="Return True";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(anywheresoftware.b4a.keywords.Common.True));return;};
 //BA.debugLineNum = 202;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _heiii_tick() throws Exception{
}
public static String  _uao_tick() throws Exception{
 //BA.debugLineNum = 166;BA.debugLine="Sub uao_Tick";
 //BA.debugLineNum = 167;BA.debugLine="If hascaricato = False Then";
if (_hascaricato==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 168;BA.debugLine="Log(\"Tempo scaduto per Downloader!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("47995394","Tempo scaduto per Downloader!",0);
 //BA.debugLineNum = 169;BA.debugLine="StopService(HttpUtils2Service)";
anywheresoftware.b4a.keywords.Common.StopService(processBA,(Object)(mostCurrent._httputils2service.getObject()));
 //BA.debugLineNum = 171;BA.debugLine="hascaricato = True";
_hascaricato = anywheresoftware.b4a.keywords.Common.True;
 };
 //BA.debugLineNum = 174;BA.debugLine="uao.Enabled = False";
_uao.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 175;BA.debugLine="End Sub";
return "";
}
}
