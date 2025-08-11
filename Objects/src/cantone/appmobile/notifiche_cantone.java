package cantone.appmobile;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.debug.*;

public class notifiche_cantone extends  android.app.Service{
	public static class notifiche_cantone_BR extends android.content.BroadcastReceiver {

		@Override
		public void onReceive(android.content.Context context, android.content.Intent intent) {
            BA.LogInfo("** Receiver (notifiche_cantone) OnReceive **");
			android.content.Intent in = new android.content.Intent(context, notifiche_cantone.class);
			if (intent != null)
				in.putExtra("b4a_internal_intent", intent);
            ServiceHelper.StarterHelper.startServiceFromReceiver (context, in, false, BA.class);
		}

	}
    static notifiche_cantone mostCurrent;
	public static BA processBA;
    private ServiceHelper _service;
    public static Class<?> getObject() {
		return notifiche_cantone.class;
	}
	@Override
	public void onCreate() {
        super.onCreate();
        mostCurrent = this;
        if (processBA == null) {
		    processBA = new BA(this, null, null, "cantone.appmobile", "cantone.appmobile.notifiche_cantone");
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
			processBA.raiseEvent2(null, true, "CREATE", true, "cantone.appmobile.notifiche_cantone", processBA, _service, anywheresoftware.b4a.keywords.Common.Density);
		}
        if (!false && ServiceHelper.StarterHelper.startFromServiceCreate(processBA, false) == false) {
				
		}
		else {
            processBA.setActivityPaused(false);
            BA.LogInfo("*** Service (notifiche_cantone) Create ***");
            processBA.raiseEvent(null, "service_create");
        }
        processBA.runHook("oncreate", this, null);
        if (false) {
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
                    BA.LogInfo("** Service (notifiche_cantone) Create **");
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
        if (false)
            processBA.raiseEvent(null, "service_taskremoved");
            
    }
    private void handleStart(android.content.Intent intent) {
    	BA.LogInfo("** Service (notifiche_cantone) Start **");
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
        if (false) {
            BA.LogInfo("** Service (notifiche_cantone) Destroy (ignored)**");
        }
        else {
            BA.LogInfo("** Service (notifiche_cantone) Destroy **");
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
public static boolean _startingintento = false;
public static anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper _icona = null;
public static boolean _servicerunning = false;
public static boolean _testmode = false;
public cantone.appmobile.main _main = null;
public cantone.appmobile.starter _starter = null;
public cantone.appmobile.changelog _changelog = null;
public cantone.appmobile.codici _codici = null;
public cantone.appmobile.httputils2service _httputils2service = null;
public cantone.appmobile.mostracondizioni _mostracondizioni = null;
public cantone.appmobile.visualizza _visualizza = null;
public static String  _changecheck(boolean _value) throws Exception{
 //BA.debugLineNum = 19;BA.debugLine="Public Sub ChangeCheck(Value As Boolean)";
 //BA.debugLineNum = 20;BA.debugLine="Main.AlreadyChecking = Value";
mostCurrent._main._alreadychecking /*boolean*/  = _value;
 //BA.debugLineNum = 21;BA.debugLine="End Sub";
return "";
}
public static boolean  _checkifstoporstart() throws Exception{
 //BA.debugLineNum = 161;BA.debugLine="Sub checkifstoporstart As Boolean";
 //BA.debugLineNum = 162;BA.debugLine="If (Codici.ReadCustomSettings(\"settings\", \"checkn";
if (((mostCurrent._codici._readcustomsettings /*String*/ (processBA,"settings","checknotice")).equals("true") || (mostCurrent._codici._readcustomsettings /*String*/ (processBA,"settings","checkcircolari")).equals("true") || (mostCurrent._codici._readcustomsettings /*String*/ (processBA,"settings","checkeventi")).equals("true")) && (mostCurrent._codici._readcustomsettings /*String*/ (processBA,"settings","checknotifiche")).equals("false") == false) { 
 //BA.debugLineNum = 163;BA.debugLine="If File.Exists(File.DirInternal,\"servizio\") Then";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"servizio")) { 
 //BA.debugLineNum = 164;BA.debugLine="Try";
try { //BA.debugLineNum = 165;BA.debugLine="If File.ReadString(File.DirInternal,\"servizio\")";
if ((double)(Double.parseDouble(anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"servizio")))<2) { 
 //BA.debugLineNum = 166;BA.debugLine="File.WriteString(File.DirInternal,\"servizio\"";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"servizio","0");
 }else {
 //BA.debugLineNum = 169;BA.debugLine="Log(\"Il servizio risulta già essere avviato!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("417039368","Il servizio risulta già essere avviato!",0);
 //BA.debugLineNum = 170;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 };
 } 
       catch (Exception e11) {
			processBA.setLastException(e11); //BA.debugLineNum = 173;BA.debugLine="Log(\"C'è stato un errore durante la configurazi";
anywheresoftware.b4a.keywords.Common.LogImpl("417039372","C'è stato un errore durante la configurazione del servizio in 'checkifstoporstart'",0);
 //BA.debugLineNum = 174;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("417039373",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 176;BA.debugLine="File.WriteString(File.DirInternal,\"servizio\",\"0";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"servizio","0");
 };
 }else {
 //BA.debugLineNum = 179;BA.debugLine="File.WriteString(File.DirInternal,\"servizio\",\"";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"servizio","0");
 };
 //BA.debugLineNum = 181;BA.debugLine="StartServiceAt(Null, TimeToNextMinute, True)";
anywheresoftware.b4a.keywords.Common.StartServiceAt(processBA,anywheresoftware.b4a.keywords.Common.Null,_timetonextminute(),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 182;BA.debugLine="servicerunning = True";
_servicerunning = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 183;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 }else {
 //BA.debugLineNum = 185;BA.debugLine="StopAll";
_stopall();
 //BA.debugLineNum = 186;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 };
 //BA.debugLineNum = 188;BA.debugLine="End Sub";
return false;
}
public static String  _creanotifica(String _testo,String _titolo,int _numnotifica,String _tag) throws Exception{
cantone.appmobile.nb6 _n = null;
anywheresoftware.b4a.objects.CSBuilder _cs = null;
Object _title = null;
Object _content = null;
anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper _largeicon = null;
 //BA.debugLineNum = 426;BA.debugLine="Sub CreaNotifica(testo As String, titolo As String";
 //BA.debugLineNum = 427;BA.debugLine="Dim n As NB6";
_n = new cantone.appmobile.nb6();
 //BA.debugLineNum = 428;BA.debugLine="n.Initialize(\"default\", Application.LabelName, \"H";
_n._initialize /*cantone.appmobile.nb6*/ (processBA,"default",(Object)(anywheresoftware.b4a.keywords.Common.Application.getLabelName()),"HIGH")._autocancel /*cantone.appmobile.nb6*/ (anywheresoftware.b4a.keywords.Common.True)._smallicon /*cantone.appmobile.nb6*/ (_icona);
 //BA.debugLineNum = 429;BA.debugLine="Dim cs As CSBuilder";
_cs = new anywheresoftware.b4a.objects.CSBuilder();
 //BA.debugLineNum = 430;BA.debugLine="Dim title As Object = cs.Initialize.Append(titolo";
_title = (Object)(_cs.Initialize().Append(BA.ObjectToCharSequence(_titolo)).PopAll().getObject());
 //BA.debugLineNum = 431;BA.debugLine="Dim Content As Object = cs.Initialize.Bold.Append";
_content = (Object)(_cs.Initialize().Bold().Append(BA.ObjectToCharSequence(_testo)).PopAll().getObject());
 //BA.debugLineNum = 432;BA.debugLine="Dim largeIcon As Bitmap = LoadBitmapResize(File.D";
_largeicon = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
_largeicon = anywheresoftware.b4a.keywords.Common.LoadBitmapResize(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"logo_scuola_scontorn.png",anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (256)),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (256)),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 433;BA.debugLine="n.LargeIcon(largeIcon)";
_n._largeicon /*cantone.appmobile.nb6*/ (_largeicon);
 //BA.debugLineNum = 434;BA.debugLine="n.BadgeIconType(\"SMALL\").Number(1)";
_n._badgeicontype /*cantone.appmobile.nb6*/ ("SMALL")._number /*cantone.appmobile.nb6*/ ((int) (1));
 //BA.debugLineNum = 435;BA.debugLine="n.ShowWhen(DateTime.Now)";
_n._showwhen /*cantone.appmobile.nb6*/ (anywheresoftware.b4a.keywords.Common.DateTime.getNow());
 //BA.debugLineNum = 436;BA.debugLine="If IsPaused(Main) And IsPaused(Visualizza) Then";
if (anywheresoftware.b4a.keywords.Common.IsPaused(processBA,(Object)(mostCurrent._main.getObject())) && anywheresoftware.b4a.keywords.Common.IsPaused(processBA,(Object)(mostCurrent._visualizza.getObject()))) { 
 //BA.debugLineNum = 437;BA.debugLine="n.Build(title, Content, tag, Main).Notify(numnot";
_n._build /*anywheresoftware.b4a.objects.NotificationWrapper*/ (_title,_content,_tag,(Object)(mostCurrent._main.getObject())).Notify(_numnotifica);
 //BA.debugLineNum = 438;BA.debugLine="Starter.latestaction = \"home\"";
mostCurrent._starter._latestaction /*String*/  = "home";
 };
 //BA.debugLineNum = 440;BA.debugLine="End Sub";
return "";
}
public static String  _parsing_avvisi(String _testo_completo,int _numero_circolari) throws Exception{
anywheresoftware.b4a.objects.collections.List _listtemp = null;
String _ultima = "";
boolean _notifica = false;
anywheresoftware.b4a.objects.collections.List _readultime = null;
anywheresoftware.b4a.objects.collections.List _titolo = null;
anywheresoftware.b4a.objects.collections.List _titolo2 = null;
String _temptit = "";
anywheresoftware.b4a.objects.collections.List _data1 = null;
anywheresoftware.b4a.objects.collections.List _data2 = null;
anywheresoftware.b4a.objects.collections.List _description1 = null;
anywheresoftware.b4a.objects.collections.List _description2 = null;
 //BA.debugLineNum = 261;BA.debugLine="Sub parsing_avvisi(testo_completo As String,numero";
 //BA.debugLineNum = 262;BA.debugLine="Dim listtemp As List";
_listtemp = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 263;BA.debugLine="If listtemp.IsInitialized = False Then listtemp.I";
if (_listtemp.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_listtemp.Initialize();};
 //BA.debugLineNum = 264;BA.debugLine="Dim ultima As String";
_ultima = "";
 //BA.debugLineNum = 265;BA.debugLine="Dim notifica As Boolean = False";
_notifica = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 266;BA.debugLine="Dim readultime As List";
_readultime = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 267;BA.debugLine="If readultime.IsInitialized = False Then readulti";
if (_readultime.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_readultime.Initialize();};
 //BA.debugLineNum = 268;BA.debugLine="Try";
try { //BA.debugLineNum = 269;BA.debugLine="readultime.Clear";
_readultime.Clear();
 } 
       catch (Exception e10) {
			processBA.setLastException(e10); };
 //BA.debugLineNum = 272;BA.debugLine="If File.Exists(File.DirInternal,\"ultimoavviso\") T";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"ultimoavviso")) { 
 //BA.debugLineNum = 273;BA.debugLine="readultime = File.ReadList(File.DirInternal, \"ul";
_readultime = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"ultimoavviso");
 //BA.debugLineNum = 274;BA.debugLine="If testmode Then readultime.Set(1,\"HEY!\")";
if (_testmode) { 
_readultime.Set((int) (1),(Object)("HEY!"));};
 };
 //BA.debugLineNum = 277;BA.debugLine="Try";
try { //BA.debugLineNum = 278;BA.debugLine="Dim titolo As List = Regex.Split(\"<title>\",";
_titolo = new anywheresoftware.b4a.objects.collections.List();
_titolo = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<title>",_testo_completo));
 //BA.debugLineNum = 279;BA.debugLine="Dim titolo2 As List = Regex.Split(\"</title>\"";
_titolo2 = new anywheresoftware.b4a.objects.collections.List();
_titolo2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</title>",BA.ObjectToString(_titolo.Get((int) (1+1)))));
 //BA.debugLineNum = 280;BA.debugLine="Dim temptit As String = titolo2.Get(0)";
_temptit = BA.ObjectToString(_titolo2.Get((int) (0)));
 //BA.debugLineNum = 281;BA.debugLine="temptit = Codici.RimuoviACapo(temptit.Replace(\"";
_temptit = mostCurrent._codici._rimuoviacapo /*String*/ (processBA,_temptit.replace("&quot;","\""));
 //BA.debugLineNum = 282;BA.debugLine="Dim data1 As List = Regex.Split(\"<pubDate>\",";
_data1 = new anywheresoftware.b4a.objects.collections.List();
_data1 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<pubDate>",_testo_completo));
 //BA.debugLineNum = 283;BA.debugLine="Dim data2 As List = Regex.Split(\"\\+\", data1.";
_data2 = new anywheresoftware.b4a.objects.collections.List();
_data2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\+",BA.ObjectToString(_data1.Get((int) (1)))));
 //BA.debugLineNum = 284;BA.debugLine="Dim description1 As List = Regex.Split(\"<des";
_description1 = new anywheresoftware.b4a.objects.collections.List();
_description1 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<description>",_testo_completo));
 //BA.debugLineNum = 285;BA.debugLine="Dim description2 As List = Regex.Split(\"</de";
_description2 = new anywheresoftware.b4a.objects.collections.List();
_description2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</description>",BA.ObjectToString(_description1.Get((int) (1+1)))));
 //BA.debugLineNum = 287;BA.debugLine="listtemp.AddAll(Array As String(temptit, Cod";
_listtemp.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{_temptit,mostCurrent._codici._traducidatarss /*String*/ (processBA,BA.ObjectToString(_data2.Get((int) (0)))),mostCurrent._codici._rimuoviacapo /*String*/ (processBA,mostCurrent._codici._ottienidescrizione /*String*/ (processBA,BA.ObjectToString(_description2.Get((int) (0))))),mostCurrent._codici._ottieniimmagine /*String*/ (processBA,BA.ObjectToString(_description2.Get((int) (0))))}));
 //BA.debugLineNum = 289;BA.debugLine="If File.Exists(File.DirInternal,\"ultimoavviso\")";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"ultimoavviso")) { 
 //BA.debugLineNum = 290;BA.debugLine="If readultime.Get(1) <> Codici.TraduciDataR";
if ((_readultime.Get((int) (1))).equals((Object)(mostCurrent._codici._traducidatarss /*String*/ (processBA,BA.ObjectToString(_data2.Get((int) (0)))))) == false) { 
 //BA.debugLineNum = 291;BA.debugLine="ultima = temptit";
_ultima = _temptit;
 //BA.debugLineNum = 292;BA.debugLine="notifica = True";
_notifica = anywheresoftware.b4a.keywords.Common.True;
 };
 };
 //BA.debugLineNum = 296;BA.debugLine="File.WriteList(File.DirInternal, \"ultimoavviso\"";
anywheresoftware.b4a.keywords.Common.File.WriteList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"ultimoavviso",_listtemp);
 //BA.debugLineNum = 297;BA.debugLine="listtemp.Clear";
_listtemp.Clear();
 } 
       catch (Exception e34) {
			processBA.setLastException(e34); //BA.debugLineNum = 299;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("417236006",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 303;BA.debugLine="If notifica = True Then CreaNotifica(ultima, \"Nuo";
if (_notifica==anywheresoftware.b4a.keywords.Common.True) { 
_creanotifica(_ultima,"Nuovo Avviso Disponibile!",(int) (2),"avvisi");};
 //BA.debugLineNum = 305;BA.debugLine="Service.StopAutomaticForeground";
mostCurrent._service.StopAutomaticForeground();
 //BA.debugLineNum = 306;BA.debugLine="End Sub";
return "";
}
public static String  _parsing_eventi(String _testo_completo) throws Exception{
String _ultima = "";
boolean _notifica = false;
anywheresoftware.b4a.objects.collections.List _readultime = null;
anywheresoftware.b4a.objects.collections.List _ultimieventi = null;
anywheresoftware.b4a.objects.collections.List _contenuto = null;
int _i = 0;
String _content = "";
anywheresoftware.b4a.objects.collections.List _bah = null;
int _a = 0;
anywheresoftware.b4a.objects.collections.List _titolo = null;
anywheresoftware.b4a.objects.collections.List _titolo2 = null;
String _temptit = "";
 //BA.debugLineNum = 370;BA.debugLine="Sub parsing_eventi(testo_completo As String)";
 //BA.debugLineNum = 371;BA.debugLine="Dim ultima As String = \"\"";
_ultima = "";
 //BA.debugLineNum = 372;BA.debugLine="Dim notifica As Boolean = False";
_notifica = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 373;BA.debugLine="Dim readultime As List";
_readultime = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 374;BA.debugLine="If readultime.IsInitialized = False Then readulti";
if (_readultime.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_readultime.Initialize();};
 //BA.debugLineNum = 375;BA.debugLine="Dim ultimieventi As List";
_ultimieventi = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 376;BA.debugLine="If ultimieventi.IsInitialized = False Then ultimi";
if (_ultimieventi.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_ultimieventi.Initialize();};
 //BA.debugLineNum = 377;BA.debugLine="Try";
try { //BA.debugLineNum = 378;BA.debugLine="readultime.Clear";
_readultime.Clear();
 } 
       catch (Exception e10) {
			processBA.setLastException(e10); };
 //BA.debugLineNum = 381;BA.debugLine="If File.Exists(File.DirInternal, \"ultimieventi\")";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"ultimieventi")) { 
 //BA.debugLineNum = 382;BA.debugLine="readultime = File.ReadList(File.DirInternal, \"ul";
_readultime = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"ultimieventi");
 //BA.debugLineNum = 383;BA.debugLine="If testmode Then ultimieventi.Add(\"HEY!\")";
if (_testmode) { 
_ultimieventi.Add((Object)("HEY!"));};
 };
 //BA.debugLineNum = 386;BA.debugLine="Try";
try { //BA.debugLineNum = 387;BA.debugLine="Dim contenuto As List = Regex.Split(\"<td class=\"";
_contenuto = new anywheresoftware.b4a.objects.collections.List();
_contenuto = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<td class=\"ev_td_left\">",_testo_completo));
 //BA.debugLineNum = 388;BA.debugLine="For i = 0 To contenuto.Size - 2";
{
final int step17 = 1;
final int limit17 = (int) (_contenuto.getSize()-2);
_i = (int) (0) ;
for (;_i <= limit17 ;_i = _i + step17 ) {
 //BA.debugLineNum = 389;BA.debugLine="Dim content As String = contenuto.Get(i + 1)";
_content = BA.ObjectToString(_contenuto.Get((int) (_i+1)));
 //BA.debugLineNum = 390;BA.debugLine="Dim bah As List = Regex.Split(\"<li class='ev_td";
_bah = new anywheresoftware.b4a.objects.collections.List();
_bah = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<li class='ev_td_li'",_content));
 //BA.debugLineNum = 391;BA.debugLine="For a = 0 To bah.Size - 2";
{
final int step20 = 1;
final int limit20 = (int) (_bah.getSize()-2);
_a = (int) (0) ;
for (;_a <= limit20 ;_a = _a + step20 ) {
 //BA.debugLineNum = 392;BA.debugLine="Dim titolo As List = Regex.Split(\"<a class=\"\"e";
_titolo = new anywheresoftware.b4a.objects.collections.List();
_titolo = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<a class=\"ev_link_row\"",_content));
 //BA.debugLineNum = 393;BA.debugLine="Dim titolo2 As List = Regex.Split(\"</a>\", tito";
_titolo2 = new anywheresoftware.b4a.objects.collections.List();
_titolo2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</a>",BA.ObjectToString(_titolo.Get((int) (1+_a)))));
 //BA.debugLineNum = 394;BA.debugLine="Dim temptit As String = Codici.RemoveTags(\"<\"";
_temptit = mostCurrent._codici._removetags /*String*/ (processBA,"<"+BA.ObjectToString(_titolo2.Get((int) (0)))).trim();
 //BA.debugLineNum = 397;BA.debugLine="ultimieventi.Add(temptit)";
_ultimieventi.Add((Object)(_temptit));
 }
};
 }
};
 //BA.debugLineNum = 401;BA.debugLine="For i = 0 To ultimieventi.Size - 1";
{
final int step27 = 1;
final int limit27 = (int) (_ultimieventi.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit27 ;_i = _i + step27 ) {
 //BA.debugLineNum = 402;BA.debugLine="If readultime.IndexOf(ultimieventi.Get(i)) = -";
if (_readultime.IndexOf(_ultimieventi.Get(_i))==-1) { 
 //BA.debugLineNum = 403;BA.debugLine="notifica = True";
_notifica = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 404;BA.debugLine="ultima = ultimieventi.Get(i)";
_ultima = BA.ObjectToString(_ultimieventi.Get(_i));
 //BA.debugLineNum = 405;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 //BA.debugLineNum = 409;BA.debugLine="If testmode Then ultimieventi.RemoveAt(0)";
if (_testmode) { 
_ultimieventi.RemoveAt((int) (0));};
 //BA.debugLineNum = 412;BA.debugLine="File.WriteList(File.DirInternal, \"ultimieventi\",";
anywheresoftware.b4a.keywords.Common.File.WriteList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"ultimieventi",_ultimieventi);
 } 
       catch (Exception e37) {
			processBA.setLastException(e37); //BA.debugLineNum = 414;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("417367084",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 415;BA.debugLine="Log(\"Errore durante il caricamento degli Eventi!";
anywheresoftware.b4a.keywords.Common.LogImpl("417367085","Errore durante il caricamento degli Eventi! -Notifiche",0);
 };
 //BA.debugLineNum = 419;BA.debugLine="If notifica = True Then CreaNotifica(ultima, \"Nuo";
if (_notifica==anywheresoftware.b4a.keywords.Common.True) { 
_creanotifica(_ultima,"Nuovi Eventi Disponibili!",(int) (4),"eventinotifica");};
 //BA.debugLineNum = 421;BA.debugLine="Service.StopAutomaticForeground";
mostCurrent._service.StopAutomaticForeground();
 //BA.debugLineNum = 422;BA.debugLine="End Sub";
return "";
}
public static String  _parsing_notizie(String _testo_completo,int _numero_circolari) throws Exception{
String _ultima = "";
boolean _notifica = false;
anywheresoftware.b4a.objects.collections.List _readultime = null;
int _numero = 0;
anywheresoftware.b4a.objects.collections.List _titolo = null;
anywheresoftware.b4a.objects.collections.List _titolo2 = null;
String _temptit = "";
anywheresoftware.b4a.objects.collections.List _data1 = null;
anywheresoftware.b4a.objects.collections.List _data2 = null;
anywheresoftware.b4a.objects.collections.List _description1 = null;
anywheresoftware.b4a.objects.collections.List _description2 = null;
anywheresoftware.b4a.objects.collections.List _link1 = null;
anywheresoftware.b4a.objects.collections.List _link2 = null;
String _indirizzo = "";
String _linko = "";
 //BA.debugLineNum = 310;BA.debugLine="Sub parsing_notizie(testo_completo As String,numer";
 //BA.debugLineNum = 311;BA.debugLine="Dim ultima As String";
_ultima = "";
 //BA.debugLineNum = 312;BA.debugLine="Dim notifica As Boolean = False";
_notifica = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 313;BA.debugLine="Dim readultime As List";
_readultime = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 314;BA.debugLine="If readultime.IsInitialized = False Then readulti";
if (_readultime.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_readultime.Initialize();};
 //BA.debugLineNum = 315;BA.debugLine="Try";
try { //BA.debugLineNum = 316;BA.debugLine="readultime.Clear";
_readultime.Clear();
 } 
       catch (Exception e8) {
			processBA.setLastException(e8); };
 //BA.debugLineNum = 320;BA.debugLine="Try";
try { //BA.debugLineNum = 321;BA.debugLine="If File.Exists(File.DirInternal,\"RecentNotice\")";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"RecentNotice")) { 
 //BA.debugLineNum = 322;BA.debugLine="readultime = Regex.Split(\"\\|\", File.ReadString(";
_readultime = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"RecentNotice")));
 //BA.debugLineNum = 323;BA.debugLine="If testmode Then readultime.Set(1, \"HEY!\")";
if (_testmode) { 
_readultime.Set((int) (1),(Object)("HEY!"));};
 };
 //BA.debugLineNum = 326;BA.debugLine="For numero = 1 To numero_circolari";
{
final int step14 = 1;
final int limit14 = _numero_circolari;
_numero = (int) (1) ;
for (;_numero <= limit14 ;_numero = _numero + step14 ) {
 //BA.debugLineNum = 327;BA.debugLine="Dim titolo As List = Regex.Split(\"<title>\", tes";
_titolo = new anywheresoftware.b4a.objects.collections.List();
_titolo = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<title>",_testo_completo));
 //BA.debugLineNum = 328;BA.debugLine="Dim titolo2 As List = Regex.Split(\"</title>\", t";
_titolo2 = new anywheresoftware.b4a.objects.collections.List();
_titolo2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</title>",BA.ObjectToString(_titolo.Get((int) (_numero+1)))));
 //BA.debugLineNum = 329;BA.debugLine="Dim temptit As String = titolo2.Get(0)";
_temptit = BA.ObjectToString(_titolo2.Get((int) (0)));
 //BA.debugLineNum = 330;BA.debugLine="temptit = Codici.RimuoviACapo(temptit.Replace(\"";
_temptit = mostCurrent._codici._rimuoviacapo /*String*/ (processBA,_temptit.replace("&quot;","\""));
 //BA.debugLineNum = 331;BA.debugLine="Dim data1 As List = Regex.Split(\"<pubDate>\", te";
_data1 = new anywheresoftware.b4a.objects.collections.List();
_data1 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<pubDate>",_testo_completo));
 //BA.debugLineNum = 332;BA.debugLine="Dim data2 As List = Regex.Split(\"\\+\", data1.get";
_data2 = new anywheresoftware.b4a.objects.collections.List();
_data2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\+",BA.ObjectToString(_data1.Get(_numero))));
 //BA.debugLineNum = 333;BA.debugLine="Dim description1 As List = Regex.Split(\"<descri";
_description1 = new anywheresoftware.b4a.objects.collections.List();
_description1 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<description>",_testo_completo));
 //BA.debugLineNum = 334;BA.debugLine="Dim description2 As List = Regex.Split(\"</descr";
_description2 = new anywheresoftware.b4a.objects.collections.List();
_description2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</description>",BA.ObjectToString(_description1.Get((int) (_numero+1)))));
 //BA.debugLineNum = 335;BA.debugLine="Dim link1 As List = Regex.Split(\"<link>\", testo";
_link1 = new anywheresoftware.b4a.objects.collections.List();
_link1 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<link>",_testo_completo));
 //BA.debugLineNum = 336;BA.debugLine="Dim link2 As List = Regex.Split(\"</link>\", link";
_link2 = new anywheresoftware.b4a.objects.collections.List();
_link2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</link>",BA.ObjectToString(_link1.Get((int) (_numero+1)))));
 //BA.debugLineNum = 337;BA.debugLine="Dim indirizzo As String = Codici.RimuoviACapo(l";
_indirizzo = mostCurrent._codici._rimuoviacapo /*String*/ (processBA,BA.ObjectToString(_link2.Get((int) (0)))+"|"+_temptit+"|"+mostCurrent._codici._traducidatarss /*String*/ (processBA,BA.ObjectToString(_data2.Get((int) (0))))+"|"+mostCurrent._codici._rimuoviacapo /*String*/ (processBA,mostCurrent._codici._ottienidescrizione /*String*/ (processBA,BA.ObjectToString(_description2.Get((int) (0))))));
 //BA.debugLineNum = 339;BA.debugLine="Dim linko As String = link2.Get(0)";
_linko = BA.ObjectToString(_link2.Get((int) (0)));
 //BA.debugLineNum = 340;BA.debugLine="If linko.Contains(\"/circolari/\") Or linko.Conta";
if (_linko.contains("/circolari/") || _linko.contains("/avvisi/")) { 
 //BA.debugLineNum = 341;BA.debugLine="If numero < numero_circolari Then Continue";
if (_numero<_numero_circolari) { 
if (true) continue;};
 //BA.debugLineNum = 342;BA.debugLine="If numero = numero_circolari Then Return";
if (_numero==_numero_circolari) { 
if (true) return "";};
 };
 //BA.debugLineNum = 345;BA.debugLine="If File.Exists(File.DirInternal,\"RecentNotic";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"RecentNotice")) { 
 //BA.debugLineNum = 346;BA.debugLine="If readultime.Get(1) <> temptit Then";
if ((_readultime.Get((int) (1))).equals((Object)(_temptit)) == false) { 
 //BA.debugLineNum = 347;BA.debugLine="ultima = temptit";
_ultima = _temptit;
 //BA.debugLineNum = 348;BA.debugLine="notifica = True";
_notifica = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 349;BA.debugLine="Exit";
if (true) break;
 }else {
 //BA.debugLineNum = 351;BA.debugLine="Return";
if (true) return "";
 };
 }else {
 //BA.debugLineNum = 354;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 //BA.debugLineNum = 358;BA.debugLine="File.WriteString(File.DirInternal, \"RecentNotice";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"RecentNotice",_indirizzo);
 } 
       catch (Exception e45) {
			processBA.setLastException(e45); //BA.debugLineNum = 360;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("417301554",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 363;BA.debugLine="If notifica = True Then CreaNotifica(ultima, \"Nuo";
if (_notifica==anywheresoftware.b4a.keywords.Common.True) { 
_creanotifica(_ultima,"Nuove Notizie Disponibili!",(int) (3),"notizie");};
 //BA.debugLineNum = 365;BA.debugLine="Service.StopAutomaticForeground";
mostCurrent._service.StopAutomaticForeground();
 //BA.debugLineNum = 366;BA.debugLine="End Sub";
return "";
}
public static String  _parsing_testo(String _testo_completo,int _numero_circolari) throws Exception{
String _ultima = "";
boolean _notifica = false;
anywheresoftware.b4a.objects.collections.List _readultime = null;
anywheresoftware.b4a.objects.collections.List _scriviultime = null;
int _numero = 0;
anywheresoftware.b4a.objects.collections.List _titolo = null;
anywheresoftware.b4a.objects.collections.List _titolo2 = null;
String _temptit = "";
anywheresoftware.b4a.objects.streams.File.TextWriterWrapper _textwriter1 = null;
 //BA.debugLineNum = 204;BA.debugLine="Sub parsing_testo(testo_completo As String,numero_";
 //BA.debugLineNum = 205;BA.debugLine="Dim ultima As String";
_ultima = "";
 //BA.debugLineNum = 206;BA.debugLine="Dim notifica As Boolean = False";
_notifica = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 207;BA.debugLine="Dim readultime As List";
_readultime = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 208;BA.debugLine="If readultime.IsInitialized = False Then readulti";
if (_readultime.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_readultime.Initialize();};
 //BA.debugLineNum = 209;BA.debugLine="Dim scriviultime As List";
_scriviultime = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 210;BA.debugLine="If scriviultime.IsInitialized = False Then scrivi";
if (_scriviultime.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_scriviultime.Initialize();};
 //BA.debugLineNum = 211;BA.debugLine="Try";
try { //BA.debugLineNum = 212;BA.debugLine="scriviultime.Clear";
_scriviultime.Clear();
 //BA.debugLineNum = 213;BA.debugLine="readultime.Clear";
_readultime.Clear();
 } 
       catch (Exception e11) {
			processBA.setLastException(e11); };
 //BA.debugLineNum = 216;BA.debugLine="If File.Exists(File.DirInternal,\"recentcircs\") Th";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"recentcircs")) { 
 //BA.debugLineNum = 217;BA.debugLine="readultime = File.ReadList(File.DirInternal, \"re";
_readultime = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"recentcircs");
 //BA.debugLineNum = 218;BA.debugLine="If testmode Then readultime.Set(0,\"HEY!\")";
if (_testmode) { 
_readultime.Set((int) (0),(Object)("HEY!"));};
 };
 //BA.debugLineNum = 221;BA.debugLine="For numero = 1 To 3";
{
final int step16 = 1;
final int limit16 = (int) (3);
_numero = (int) (1) ;
for (;_numero <= limit16 ;_numero = _numero + step16 ) {
 //BA.debugLineNum = 222;BA.debugLine="Try";
try { //BA.debugLineNum = 223;BA.debugLine="Dim titolo As List = Regex.Split(\"<title>\", tes";
_titolo = new anywheresoftware.b4a.objects.collections.List();
_titolo = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<title>",_testo_completo));
 //BA.debugLineNum = 224;BA.debugLine="Dim titolo2 As List = Regex.Split(\"</title>\", t";
_titolo2 = new anywheresoftware.b4a.objects.collections.List();
_titolo2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</title>",BA.ObjectToString(_titolo.Get((int) (_numero+1)))));
 //BA.debugLineNum = 225;BA.debugLine="Dim temptit As String = titolo2.Get(0)";
_temptit = BA.ObjectToString(_titolo2.Get((int) (0)));
 //BA.debugLineNum = 226;BA.debugLine="temptit = Codici.RimuoviACapo(temptit.Replace(\"";
_temptit = mostCurrent._codici._rimuoviacapo /*String*/ (processBA,_temptit.replace("&quot;","\""));
 //BA.debugLineNum = 227;BA.debugLine="If File.Exists(File.DirInternal,\"recentcircs\")";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"recentcircs")) { 
 //BA.debugLineNum = 228;BA.debugLine="If readultime.Get(numero - 1) <> temptit Then";
if ((_readultime.Get((int) (_numero-1))).equals((Object)(_temptit)) == false) { 
 //BA.debugLineNum = 229;BA.debugLine="If numero = 1 Then";
if (_numero==1) { 
 //BA.debugLineNum = 230;BA.debugLine="ultima = temptit";
_ultima = _temptit;
 };
 //BA.debugLineNum = 232;BA.debugLine="notifica = True";
_notifica = anywheresoftware.b4a.keywords.Common.True;
 };
 };
 //BA.debugLineNum = 235;BA.debugLine="scriviultime.Add(temptit)";
_scriviultime.Add((Object)(_temptit));
 } 
       catch (Exception e32) {
			processBA.setLastException(e32); //BA.debugLineNum = 237;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("417170465",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 }
};
 //BA.debugLineNum = 241;BA.debugLine="File.Delete(File.DirInternal,\"recentcircs\"";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"recentcircs");
 //BA.debugLineNum = 242;BA.debugLine="For numero = 0 To 2";
{
final int step36 = 1;
final int limit36 = (int) (2);
_numero = (int) (0) ;
for (;_numero <= limit36 ;_numero = _numero + step36 ) {
 //BA.debugLineNum = 243;BA.debugLine="Try";
try { //BA.debugLineNum = 244;BA.debugLine="Dim TextWriter1 As TextWriter";
_textwriter1 = new anywheresoftware.b4a.objects.streams.File.TextWriterWrapper();
 //BA.debugLineNum = 245;BA.debugLine="TextWriter1.Initialize(File.OpenOutput(File.Di";
_textwriter1.Initialize((java.io.OutputStream)(anywheresoftware.b4a.keywords.Common.File.OpenOutput(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"recentcircs",anywheresoftware.b4a.keywords.Common.True).getObject()));
 //BA.debugLineNum = 246;BA.debugLine="TextWriter1.WriteLine(scriviultime.Get(numero)";
_textwriter1.WriteLine(BA.ObjectToString(_scriviultime.Get(_numero)));
 //BA.debugLineNum = 247;BA.debugLine="TextWriter1.Close";
_textwriter1.Close();
 } 
       catch (Exception e43) {
			processBA.setLastException(e43); //BA.debugLineNum = 249;BA.debugLine="Log(\"Errore Aggiunta elemento a Circolari R";
anywheresoftware.b4a.keywords.Common.LogImpl("417170477","Errore Aggiunta elemento a Circolari Recenti",0);
 //BA.debugLineNum = 250;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("417170478",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 }
};
 //BA.debugLineNum = 254;BA.debugLine="If notifica = True Then CreaNotifica(ultima, \"Nuo";
if (_notifica==anywheresoftware.b4a.keywords.Common.True) { 
_creanotifica(_ultima,"Nuove Circolari Diponibili!",(int) (1),"circolari");};
 //BA.debugLineNum = 256;BA.debugLine="Service.StopAutomaticForeground";
mostCurrent._service.StopAutomaticForeground();
 //BA.debugLineNum = 257;BA.debugLine="End Sub";
return "";
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 5;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 6;BA.debugLine="Public startingintento As Boolean = False";
_startingintento = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 8;BA.debugLine="Dim icona As Bitmap = LoadBitmapResize(File.DirAs";
_icona = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
_icona = anywheresoftware.b4a.keywords.Common.LoadBitmapResize(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"logo_scuola_scontorn.png",anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (24)),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (24)),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 9;BA.debugLine="Dim servicerunning As Boolean = False";
_servicerunning = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 12;BA.debugLine="Dim testmode As Boolean = False";
_testmode = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 13;BA.debugLine="End Sub";
return "";
}
public static String  _restartservice() throws Exception{
 //BA.debugLineNum = 151;BA.debugLine="Public Sub RestartService";
 //BA.debugLineNum = 152;BA.debugLine="Try";
try { //BA.debugLineNum = 153;BA.debugLine="CancelScheduledService(Me)";
anywheresoftware.b4a.keywords.Common.CancelScheduledService(processBA,notifiche_cantone.getObject());
 } 
       catch (Exception e4) {
			processBA.setLastException(e4); //BA.debugLineNum = 155;BA.debugLine="Log(\"Errore Riavvio Servizio Notifiche\")";
anywheresoftware.b4a.keywords.Common.LogImpl("416973828","Errore Riavvio Servizio Notifiche",0);
 //BA.debugLineNum = 156;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("416973829",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 159;BA.debugLine="checkifstoporstart";
_checkifstoporstart();
 //BA.debugLineNum = 160;BA.debugLine="End Sub";
return "";
}
public static anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _scarica(String _link) throws Exception{
ResumableSub_Scarica rsub = new ResumableSub_Scarica(null,_link);
rsub.resume(processBA, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_Scarica extends BA.ResumableSub {
public ResumableSub_Scarica(cantone.appmobile.notifiche_cantone parent,String _link) {
this.parent = parent;
this._link = _link;
}
cantone.appmobile.notifiche_cantone parent;
String _link;
cantone.appmobile.starter._downloaddatamio _dd = null;
String _value = "";

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
{
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = -1;
 //BA.debugLineNum = 443;BA.debugLine="Dim dd As DownloadDataMio";
_dd = new cantone.appmobile.starter._downloaddatamio();
 //BA.debugLineNum = 444;BA.debugLine="dd.link = link";
_dd.link /*String*/  = _link;
 //BA.debugLineNum = 445;BA.debugLine="dd.tipo = \"string\"";
_dd.tipo /*String*/  = "string";
 //BA.debugLineNum = 446;BA.debugLine="dd.posizione = \"\"";
_dd.posizione /*String*/  = "";
 //BA.debugLineNum = 447;BA.debugLine="dd.timeout = 10000";
_dd.timeout /*int*/  = (int) (10000);
 //BA.debugLineNum = 448;BA.debugLine="dd.cache = False";
_dd.cache /*boolean*/  = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 449;BA.debugLine="dd.attivita = Null";
_dd.attivita /*Object*/  = anywheresoftware.b4a.keywords.Common.Null;
 //BA.debugLineNum = 450;BA.debugLine="dd.attivitaname = \"Notifiche\"";
_dd.attivitaname /*String*/  = "Notifiche";
 //BA.debugLineNum = 452;BA.debugLine="Wait For (CallSub2(Starter, \"Scarica\", dd)) Compl";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew2(processBA,(Object)(parent.mostCurrent._starter.getObject()),"Scarica",(Object)(_dd)));
this.state = 1;
return;
case 1:
//C
this.state = -1;
_value = (String) result[0];
;
 //BA.debugLineNum = 453;BA.debugLine="Return Value";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(_value));return;};
 //BA.debugLineNum = 454;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _complete(String _value) throws Exception{
}
public static String  _service_create() throws Exception{
 //BA.debugLineNum = 15;BA.debugLine="Sub Service_Create";
 //BA.debugLineNum = 17;BA.debugLine="End Sub";
return "";
}
public static String  _service_destroy() throws Exception{
 //BA.debugLineNum = 123;BA.debugLine="Sub Service_Destroy";
 //BA.debugLineNum = 124;BA.debugLine="servicerunning = False";
_servicerunning = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 125;BA.debugLine="File.Delete(File.DirInternal,\"servizio\")";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"servizio");
 //BA.debugLineNum = 126;BA.debugLine="Log(\"Servizio Arrestato\")";
anywheresoftware.b4a.keywords.Common.LogImpl("416842755","Servizio Arrestato",0);
 //BA.debugLineNum = 127;BA.debugLine="End Sub";
return "";
}
public static void  _service_start(anywheresoftware.b4a.objects.IntentWrapper _startingintent) throws Exception{
ResumableSub_Service_Start rsub = new ResumableSub_Service_Start(null,_startingintent);
rsub.resume(processBA, null);
}
public static class ResumableSub_Service_Start extends BA.ResumableSub {
public ResumableSub_Service_Start(cantone.appmobile.notifiche_cantone parent,anywheresoftware.b4a.objects.IntentWrapper _startingintent) {
this.parent = parent;
this._startingintent = _startingintent;
}
cantone.appmobile.notifiche_cantone parent;
anywheresoftware.b4a.objects.IntentWrapper _startingintent;
anywheresoftware.b4a.phone.Phone _p = null;
String _result = "";
anywheresoftware.b4a.objects.collections.List _pages = null;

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
 //BA.debugLineNum = 24;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"autoriz";
if (true) break;

case 1:
//if
this.state = 4;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (processBA,"settings","autorized")).equals("")) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 25;BA.debugLine="StopService(Me)";
anywheresoftware.b4a.keywords.Common.StopService(processBA,notifiche_cantone.getObject());
 //BA.debugLineNum = 26;BA.debugLine="Return";
if (true) return ;
 if (true) break;
;
 //BA.debugLineNum = 29;BA.debugLine="If checkifstoporstart = True Then";

case 4:
//if
this.state = 7;
if (_checkifstoporstart()==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 30;BA.debugLine="Service.StopAutomaticForeground";
parent.mostCurrent._service.StopAutomaticForeground();
 //BA.debugLineNum = 31;BA.debugLine="Return";
if (true) return ;
 if (true) break;
;
 //BA.debugLineNum = 35;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"onlywif";

case 7:
//if
this.state = 22;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (processBA,"settings","onlywifi")).equals("true")) { 
this.state = 9;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 36;BA.debugLine="Dim p As Phone";
_p = new anywheresoftware.b4a.phone.Phone();
 //BA.debugLineNum = 37;BA.debugLine="If p.GetSettings (\"wifi_on\") = 1 Then 'Se il wif";
if (true) break;

case 10:
//if
this.state = 21;
if ((_p.GetSettings("wifi_on")).equals(BA.NumberToString(1))) { 
this.state = 12;
}else {
this.state = 20;
}if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 38;BA.debugLine="If p.GetDataState = \"DISCONNECTED\" Then 'Vuol d";
if (true) break;

case 13:
//if
this.state = 18;
if ((_p.GetDataState()).equals("DISCONNECTED")) { 
this.state = 15;
}else {
this.state = 17;
}if (true) break;

case 15:
//C
this.state = 18;
 if (true) break;

case 17:
//C
this.state = 18;
 //BA.debugLineNum = 42;BA.debugLine="Service.StopAutomaticForeground";
parent.mostCurrent._service.StopAutomaticForeground();
 //BA.debugLineNum = 43;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 18:
//C
this.state = 21;
;
 if (true) break;

case 20:
//C
this.state = 21;
 //BA.debugLineNum = 47;BA.debugLine="Service.StopAutomaticForeground";
parent.mostCurrent._service.StopAutomaticForeground();
 //BA.debugLineNum = 48;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 21:
//C
this.state = 22;
;
 if (true) break;
;
 //BA.debugLineNum = 52;BA.debugLine="If IsPaused(Main)And IsPaused(Visualizza) Then";

case 22:
//if
this.state = 86;
if (anywheresoftware.b4a.keywords.Common.IsPaused(processBA,(Object)(parent.mostCurrent._main.getObject())) && anywheresoftware.b4a.keywords.Common.IsPaused(processBA,(Object)(parent.mostCurrent._visualizza.getObject()))) { 
this.state = 24;
}if (true) break;

case 24:
//C
this.state = 25;
 //BA.debugLineNum = 53;BA.debugLine="startingintento = False";
parent._startingintento = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 56;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"checkc";
if (true) break;

case 25:
//if
this.state = 40;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (processBA,"settings","checkcircolari")).equals("true")) { 
this.state = 27;
}if (true) break;

case 27:
//C
this.state = 28;
 //BA.debugLineNum = 57;BA.debugLine="Try";
if (true) break;

case 28:
//try
this.state = 39;
this.catchState = 38;
this.state = 30;
if (true) break;

case 30:
//C
this.state = 31;
this.catchState = 38;
 //BA.debugLineNum = 58;BA.debugLine="Wait For(Scarica(Main.veryurl & \"circolari?for";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica(parent.mostCurrent._main._veryurl /*String*/ +"circolari?format=feed&type=rss&start=0"));
this.state = 87;
return;
case 87:
//C
this.state = 31;
_result = (String) result[0];
;
 //BA.debugLineNum = 59;BA.debugLine="If Result <> \"\" Then";
if (true) break;

case 31:
//if
this.state = 36;
if ((_result).equals("") == false) { 
this.state = 33;
}else {
this.state = 35;
}if (true) break;

case 33:
//C
this.state = 36;
 //BA.debugLineNum = 60;BA.debugLine="Dim pages As List = Regex.split(\"<pubDate>\",";
_pages = new anywheresoftware.b4a.objects.collections.List();
_pages = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<pubDate>",_result));
 //BA.debugLineNum = 61;BA.debugLine="parsing_testo(Result, pages.Size - 1)";
_parsing_testo(_result,(int) (_pages.getSize()-1));
 if (true) break;

case 35:
//C
this.state = 36;
 //BA.debugLineNum = 63;BA.debugLine="Log(\"Errore Caricamento Circolari!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("416777256","Errore Caricamento Circolari!",0);
 if (true) break;

case 36:
//C
this.state = 39;
;
 if (true) break;

case 38:
//C
this.state = 39;
this.catchState = 0;
 //BA.debugLineNum = 66;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("416777259",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 67;BA.debugLine="Log(\"Errore durante il controllo delle Circola";
anywheresoftware.b4a.keywords.Common.LogImpl("416777260","Errore durante il controllo delle Circolari -Servizio Notifiche",0);
 if (true) break;
if (true) break;

case 39:
//C
this.state = 40;
this.catchState = 0;
;
 if (true) break;
;
 //BA.debugLineNum = 72;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"checkn";

case 40:
//if
this.state = 55;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (processBA,"settings","checknotice")).equals("true")) { 
this.state = 42;
}if (true) break;

case 42:
//C
this.state = 43;
 //BA.debugLineNum = 73;BA.debugLine="Try";
if (true) break;

case 43:
//try
this.state = 54;
this.catchState = 53;
this.state = 45;
if (true) break;

case 45:
//C
this.state = 46;
this.catchState = 53;
 //BA.debugLineNum = 74;BA.debugLine="Wait For(Scarica(Main.veryurl & \"avvisi?format";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica(parent.mostCurrent._main._veryurl /*String*/ +"avvisi?format=feed&type=rss&start=0"));
this.state = 88;
return;
case 88:
//C
this.state = 46;
_result = (String) result[0];
;
 //BA.debugLineNum = 75;BA.debugLine="If Result <> \"\" Then";
if (true) break;

case 46:
//if
this.state = 51;
if ((_result).equals("") == false) { 
this.state = 48;
}else {
this.state = 50;
}if (true) break;

case 48:
//C
this.state = 51;
 //BA.debugLineNum = 76;BA.debugLine="Dim pages As List = Regex.split(\"<pubDate>\",";
_pages = new anywheresoftware.b4a.objects.collections.List();
_pages = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<pubDate>",_result));
 //BA.debugLineNum = 77;BA.debugLine="parsing_avvisi(Result, pages.Size - 1)";
_parsing_avvisi(_result,(int) (_pages.getSize()-1));
 if (true) break;

case 50:
//C
this.state = 51;
 //BA.debugLineNum = 79;BA.debugLine="Log(\"Errore Caricamento Avvisi!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("416777272","Errore Caricamento Avvisi!",0);
 if (true) break;

case 51:
//C
this.state = 54;
;
 if (true) break;

case 53:
//C
this.state = 54;
this.catchState = 0;
 //BA.debugLineNum = 82;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("416777275",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 83;BA.debugLine="Log(\"Errore durante il controllo degli Avvisi";
anywheresoftware.b4a.keywords.Common.LogImpl("416777276","Errore durante il controllo degli Avvisi -Servizio Notifiche",0);
 if (true) break;
if (true) break;

case 54:
//C
this.state = 55;
this.catchState = 0;
;
 if (true) break;
;
 //BA.debugLineNum = 88;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"checkn";

case 55:
//if
this.state = 70;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (processBA,"settings","checknotice")).equals("true")) { 
this.state = 57;
}if (true) break;

case 57:
//C
this.state = 58;
 //BA.debugLineNum = 89;BA.debugLine="Try";
if (true) break;

case 58:
//try
this.state = 69;
this.catchState = 68;
this.state = 60;
if (true) break;

case 60:
//C
this.state = 61;
this.catchState = 68;
 //BA.debugLineNum = 90;BA.debugLine="Wait For(Scarica(Main.veryurl & \"?format=feed&";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica(parent.mostCurrent._main._veryurl /*String*/ +"?format=feed&type=rss&start=0"));
this.state = 89;
return;
case 89:
//C
this.state = 61;
_result = (String) result[0];
;
 //BA.debugLineNum = 91;BA.debugLine="If Result <> \"\" Then";
if (true) break;

case 61:
//if
this.state = 66;
if ((_result).equals("") == false) { 
this.state = 63;
}else {
this.state = 65;
}if (true) break;

case 63:
//C
this.state = 66;
 //BA.debugLineNum = 92;BA.debugLine="Dim pages As List = Regex.split(\"<pubDate>\",";
_pages = new anywheresoftware.b4a.objects.collections.List();
_pages = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<pubDate>",_result));
 //BA.debugLineNum = 93;BA.debugLine="parsing_notizie(Result, pages.Size - 1)";
_parsing_notizie(_result,(int) (_pages.getSize()-1));
 if (true) break;

case 65:
//C
this.state = 66;
 //BA.debugLineNum = 95;BA.debugLine="Log(\"Errore Caricamento Notizie!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("416777288","Errore Caricamento Notizie!",0);
 if (true) break;

case 66:
//C
this.state = 69;
;
 if (true) break;

case 68:
//C
this.state = 69;
this.catchState = 0;
 //BA.debugLineNum = 98;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("416777291",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 99;BA.debugLine="Log(\"Errore durante il controllo delle Notizie";
anywheresoftware.b4a.keywords.Common.LogImpl("416777292","Errore durante il controllo delle Notizie -Servizio Notifiche",0);
 if (true) break;
if (true) break;

case 69:
//C
this.state = 70;
this.catchState = 0;
;
 if (true) break;
;
 //BA.debugLineNum = 104;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"checke";

case 70:
//if
this.state = 85;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (processBA,"settings","checkeventi")).equals("false") == false) { 
this.state = 72;
}if (true) break;

case 72:
//C
this.state = 73;
 //BA.debugLineNum = 105;BA.debugLine="Try";
if (true) break;

case 73:
//try
this.state = 84;
this.catchState = 83;
this.state = 75;
if (true) break;

case 75:
//C
this.state = 76;
this.catchState = 83;
 //BA.debugLineNum = 106;BA.debugLine="Wait For(Scarica(Main.veryurl & \"eventi/next-3";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica(parent.mostCurrent._main._veryurl /*String*/ +"eventi/next-30/range.listevents/-"));
this.state = 90;
return;
case 90:
//C
this.state = 76;
_result = (String) result[0];
;
 //BA.debugLineNum = 107;BA.debugLine="If Result <> \"\" Then";
if (true) break;

case 76:
//if
this.state = 81;
if ((_result).equals("") == false) { 
this.state = 78;
}else {
this.state = 80;
}if (true) break;

case 78:
//C
this.state = 81;
 //BA.debugLineNum = 108;BA.debugLine="parsing_eventi(Result)";
_parsing_eventi(_result);
 if (true) break;

case 80:
//C
this.state = 81;
 //BA.debugLineNum = 110;BA.debugLine="Log(\"Errore Caricamento Eventi!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("416777303","Errore Caricamento Eventi!",0);
 if (true) break;

case 81:
//C
this.state = 84;
;
 if (true) break;

case 83:
//C
this.state = 84;
this.catchState = 0;
 //BA.debugLineNum = 113;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("416777306",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 114;BA.debugLine="Log(\"Errore durante il controllo degli Eventi";
anywheresoftware.b4a.keywords.Common.LogImpl("416777307","Errore durante il controllo degli Eventi -Servizio Notifiche",0);
 if (true) break;
if (true) break;

case 84:
//C
this.state = 85;
this.catchState = 0;
;
 if (true) break;

case 85:
//C
this.state = 86;
;
 if (true) break;

case 86:
//C
this.state = -1;
;
 //BA.debugLineNum = 119;BA.debugLine="Service.StopAutomaticForeground";
parent.mostCurrent._service.StopAutomaticForeground();
 //BA.debugLineNum = 120;BA.debugLine="End Sub";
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
public static String  _stopall() throws Exception{
 //BA.debugLineNum = 189;BA.debugLine="Sub StopAll";
 //BA.debugLineNum = 190;BA.debugLine="Try";
try { //BA.debugLineNum = 191;BA.debugLine="CancelScheduledService(Me)";
anywheresoftware.b4a.keywords.Common.CancelScheduledService(processBA,notifiche_cantone.getObject());
 } 
       catch (Exception e4) {
			processBA.setLastException(e4); //BA.debugLineNum = 193;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("417104900",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 195;BA.debugLine="Try";
try { //BA.debugLineNum = 196;BA.debugLine="StopService(Me)";
anywheresoftware.b4a.keywords.Common.StopService(processBA,notifiche_cantone.getObject());
 } 
       catch (Exception e9) {
			processBA.setLastException(e9); //BA.debugLineNum = 198;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("417104905",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 200;BA.debugLine="End Sub";
return "";
}
public static long  _timetonextminute() throws Exception{
String _lettura = "";
 //BA.debugLineNum = 129;BA.debugLine="Sub TimeToNextMinute As Long";
 //BA.debugLineNum = 130;BA.debugLine="Dim lettura As String = Codici.ReadCustomSettings";
_lettura = mostCurrent._codici._readcustomsettings /*String*/ (processBA,"settings","checktime");
 //BA.debugLineNum = 131;BA.debugLine="If lettura = \"\" Then lettura = 60";
if ((_lettura).equals("")) { 
_lettura = BA.NumberToString(60);};
 //BA.debugLineNum = 132;BA.debugLine="Log(\"Controllo Impostato tra \" & lettura & \" minu";
anywheresoftware.b4a.keywords.Common.LogImpl("416908291","Controllo Impostato tra "+_lettura+" minuti",0);
 //BA.debugLineNum = 134;BA.debugLine="If testmode Then lettura = 0.1";
if (_testmode) { 
_lettura = BA.NumberToString(0.1);};
 //BA.debugLineNum = 142;BA.debugLine="Try";
try { //BA.debugLineNum = 143;BA.debugLine="File.WriteString(File.DirInternal, \"servizio\", F";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"servizio",BA.NumberToString((double)(Double.parseDouble(anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"servizio")))+1));
 } 
       catch (Exception e8) {
			processBA.setLastException(e8); //BA.debugLineNum = 145;BA.debugLine="File.WriteString(File.DirInternal, \"servizio\", 1";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"servizio",BA.NumberToString(1));
 };
 //BA.debugLineNum = 148;BA.debugLine="Return DateTime.Now + (lettura * 60) * 1000";
if (true) return (long) (anywheresoftware.b4a.keywords.Common.DateTime.getNow()+((double)(Double.parseDouble(_lettura))*60)*1000);
 //BA.debugLineNum = 149;BA.debugLine="End Sub";
return 0L;
}
}
