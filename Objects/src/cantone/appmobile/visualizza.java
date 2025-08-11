package cantone.appmobile;


import anywheresoftware.b4a.B4AMenuItem;
import android.app.Activity;
import android.os.Bundle;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.ObjectWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import java.lang.reflect.InvocationTargetException;
import anywheresoftware.b4a.B4AUncaughtException;
import anywheresoftware.b4a.debug.*;
import java.lang.ref.WeakReference;

public class visualizza extends Activity implements B4AActivity{
	public static visualizza mostCurrent;
	static boolean afterFirstLayout;
	static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
	BALayout layout;
	public static BA processBA;
	BA activityBA;
    ActivityWrapper _activity;
    java.util.ArrayList<B4AMenuItem> menuItems;
	public static final boolean fullScreen = false;
	public static final boolean includeTitle = true;
    public static WeakReference<Activity> previousOne;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
        mostCurrent = this;
		if (processBA == null) {
			processBA = new BA(this.getApplicationContext(), null, null, "cantone.appmobile", "cantone.appmobile.visualizza");
			processBA.loadHtSubs(this.getClass());
	        float deviceScale = getApplicationContext().getResources().getDisplayMetrics().density;
	        BALayout.setDeviceScale(deviceScale);
            
		}
		else if (previousOne != null) {
			Activity p = previousOne.get();
			if (p != null && p != this) {
                BA.LogInfo("Killing previous instance (visualizza).");
				p.finish();
			}
		}
        processBA.setActivityPaused(true);
        processBA.runHook("oncreate", this, null);
		if (!includeTitle) {
        	this.getWindow().requestFeature(android.view.Window.FEATURE_NO_TITLE);
        }
        if (fullScreen) {
        	getWindow().setFlags(android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN,   
        			android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN);
        }
		
        processBA.sharedProcessBA.activityBA = null;
		layout = new BALayout(this);
		setContentView(layout);
		afterFirstLayout = false;
        WaitForLayout wl = new WaitForLayout();
        if (anywheresoftware.b4a.objects.ServiceHelper.StarterHelper.startFromActivity(this, processBA, wl, false))
		    BA.handler.postDelayed(wl, 5);

	}
	static class WaitForLayout implements Runnable {
		public void run() {
			if (afterFirstLayout)
				return;
			if (mostCurrent == null)
				return;
            
			if (mostCurrent.layout.getWidth() == 0) {
				BA.handler.postDelayed(this, 5);
				return;
			}
			mostCurrent.layout.getLayoutParams().height = mostCurrent.layout.getHeight();
			mostCurrent.layout.getLayoutParams().width = mostCurrent.layout.getWidth();
			afterFirstLayout = true;
			mostCurrent.afterFirstLayout();
		}
	}
	private void afterFirstLayout() {
        if (this != mostCurrent)
			return;
		activityBA = new BA(this, layout, processBA, "cantone.appmobile", "cantone.appmobile.visualizza");
        
        processBA.sharedProcessBA.activityBA = new java.lang.ref.WeakReference<BA>(activityBA);
        anywheresoftware.b4a.objects.ViewWrapper.lastId = 0;
        _activity = new ActivityWrapper(activityBA, "activity");
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        if (BA.isShellModeRuntimeCheck(processBA)) {
			if (isFirst)
				processBA.raiseEvent2(null, true, "SHELL", false);
			processBA.raiseEvent2(null, true, "CREATE", true, "cantone.appmobile.visualizza", processBA, activityBA, _activity, anywheresoftware.b4a.keywords.Common.Density, mostCurrent);
			_activity.reinitializeForShell(activityBA, "activity");
		}
        initializeProcessGlobals();		
        initializeGlobals();
        
        BA.LogInfo("** Activity (visualizza) Create, isFirst = " + isFirst + " **");
        processBA.raiseEvent2(null, true, "activity_create", false, isFirst);
		isFirst = false;
		if (this != mostCurrent)
			return;
        processBA.setActivityPaused(false);
        BA.LogInfo("** Activity (visualizza) Resume **");
        processBA.raiseEvent(null, "activity_resume");
        if (android.os.Build.VERSION.SDK_INT >= 11) {
			try {
				android.app.Activity.class.getMethod("invalidateOptionsMenu").invoke(this,(Object[]) null);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}
	public void addMenuItem(B4AMenuItem item) {
		if (menuItems == null)
			menuItems = new java.util.ArrayList<B4AMenuItem>();
		menuItems.add(item);
	}
	@Override
	public boolean onCreateOptionsMenu(android.view.Menu menu) {
		super.onCreateOptionsMenu(menu);
        try {
            if (processBA.subExists("activity_actionbarhomeclick")) {
                Class.forName("android.app.ActionBar").getMethod("setHomeButtonEnabled", boolean.class).invoke(
                    getClass().getMethod("getActionBar").invoke(this), true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (processBA.runHook("oncreateoptionsmenu", this, new Object[] {menu}))
            return true;
		if (menuItems == null)
			return false;
		for (B4AMenuItem bmi : menuItems) {
			android.view.MenuItem mi = menu.add(bmi.title);
			if (bmi.drawable != null)
				mi.setIcon(bmi.drawable);
            if (android.os.Build.VERSION.SDK_INT >= 11) {
				try {
                    if (bmi.addToBar) {
				        android.view.MenuItem.class.getMethod("setShowAsAction", int.class).invoke(mi, 1);
                    }
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			mi.setOnMenuItemClickListener(new B4AMenuItemsClickListener(bmi.eventName.toLowerCase(BA.cul)));
		}
        
		return true;
	}   
 @Override
 public boolean onOptionsItemSelected(android.view.MenuItem item) {
    if (item.getItemId() == 16908332) {
        processBA.raiseEvent(null, "activity_actionbarhomeclick");
        return true;
    }
    else
        return super.onOptionsItemSelected(item); 
}
@Override
 public boolean onPrepareOptionsMenu(android.view.Menu menu) {
    super.onPrepareOptionsMenu(menu);
    processBA.runHook("onprepareoptionsmenu", this, new Object[] {menu});
    return true;
    
 }
 protected void onStart() {
    super.onStart();
    processBA.runHook("onstart", this, null);
}
 protected void onStop() {
    super.onStop();
    processBA.runHook("onstop", this, null);
}
    public void onWindowFocusChanged(boolean hasFocus) {
       super.onWindowFocusChanged(hasFocus);
       if (processBA.subExists("activity_windowfocuschanged"))
           processBA.raiseEvent2(null, true, "activity_windowfocuschanged", false, hasFocus);
    }
	private class B4AMenuItemsClickListener implements android.view.MenuItem.OnMenuItemClickListener {
		private final String eventName;
		public B4AMenuItemsClickListener(String eventName) {
			this.eventName = eventName;
		}
		public boolean onMenuItemClick(android.view.MenuItem item) {
			processBA.raiseEventFromUI(item.getTitle(), eventName + "_click");
			return true;
		}
	}
    public static Class<?> getObject() {
		return visualizza.class;
	}
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
	@Override
	public boolean onKeyDown(int keyCode, android.view.KeyEvent event) {
        if (processBA.runHook("onkeydown", this, new Object[] {keyCode, event}))
            return true;
		if (onKeySubExist == null)
			onKeySubExist = processBA.subExists("activity_keypress");
		if (onKeySubExist) {
			if (keyCode == anywheresoftware.b4a.keywords.constants.KeyCodes.KEYCODE_BACK &&
					android.os.Build.VERSION.SDK_INT >= 18) {
				HandleKeyDelayed hk = new HandleKeyDelayed();
				hk.kc = keyCode;
				BA.handler.post(hk);
				return true;
			}
			else {
				boolean res = new HandleKeyDelayed().runDirectly(keyCode);
				if (res)
					return true;
			}
		}
		return super.onKeyDown(keyCode, event);
	}
	private class HandleKeyDelayed implements Runnable {
		int kc;
		public void run() {
			runDirectly(kc);
		}
		public boolean runDirectly(int keyCode) {
			Boolean res =  (Boolean)processBA.raiseEvent2(_activity, false, "activity_keypress", false, keyCode);
			if (res == null || res == true) {
                return true;
            }
            else if (keyCode == anywheresoftware.b4a.keywords.constants.KeyCodes.KEYCODE_BACK) {
				finish();
				return true;
			}
            return false;
		}
		
	}
    @Override
	public boolean onKeyUp(int keyCode, android.view.KeyEvent event) {
        if (processBA.runHook("onkeyup", this, new Object[] {keyCode, event}))
            return true;
		if (onKeyUpSubExist == null)
			onKeyUpSubExist = processBA.subExists("activity_keyup");
		if (onKeyUpSubExist) {
			Boolean res =  (Boolean)processBA.raiseEvent2(_activity, false, "activity_keyup", false, keyCode);
			if (res == null || res == true)
				return true;
		}
		return super.onKeyUp(keyCode, event);
	}
	@Override
	public void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent);
		this.setIntent(intent);
        processBA.runHook("onnewintent", this, new Object[] {intent});
	}
    @Override 
	public void onPause() {
		super.onPause();
        if (_activity == null)
            return;
        if (this != mostCurrent)
			return;
		anywheresoftware.b4a.Msgbox.dismiss(true);
        BA.LogInfo("** Activity (visualizza) Pause, UserClosed = " + activityBA.activity.isFinishing() + " **");
        if (mostCurrent != null)
            processBA.raiseEvent2(_activity, true, "activity_pause", false, activityBA.activity.isFinishing());		
        processBA.setActivityPaused(true);
        mostCurrent = null;
        if (!activityBA.activity.isFinishing())
			previousOne = new WeakReference<Activity>(this);
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        processBA.runHook("onpause", this, null);
	}

	@Override
	public void onDestroy() {
        super.onDestroy();
		previousOne = null;
        processBA.runHook("ondestroy", this, null);
	}
    @Override 
	public void onResume() {
		super.onResume();
        mostCurrent = this;
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        if (activityBA != null) { //will be null during activity create (which waits for AfterLayout).
        	ResumeMessage rm = new ResumeMessage(mostCurrent);
        	BA.handler.post(rm);
        }
        processBA.runHook("onresume", this, null);
	}
    private static class ResumeMessage implements Runnable {
    	private final WeakReference<Activity> activity;
    	public ResumeMessage(Activity activity) {
    		this.activity = new WeakReference<Activity>(activity);
    	}
		public void run() {
            visualizza mc = mostCurrent;
			if (mc == null || mc != activity.get())
				return;
			processBA.setActivityPaused(false);
            BA.LogInfo("** Activity (visualizza) Resume **");
            if (mc != mostCurrent)
                return;
		    processBA.raiseEvent(mc._activity, "activity_resume", (Object[])null);
		}
    }
	@Override
	protected void onActivityResult(int requestCode, int resultCode,
	      android.content.Intent data) {
		processBA.onActivityResult(requestCode, resultCode, data);
        processBA.runHook("onactivityresult", this, new Object[] {requestCode, resultCode});
	}
	private static void initializeGlobals() {
		processBA.raiseEvent2(null, true, "globals", false, (Object[])null);
	}
    public void onRequestPermissionsResult(int requestCode,
        String permissions[], int[] grantResults) {
        for (int i = 0;i < permissions.length;i++) {
            Object[] o = new Object[] {permissions[i], grantResults[i] == 0};
            processBA.raiseEventFromDifferentThread(null,null, 0, "activity_permissionresult", true, o);
        }
            
    }

public anywheresoftware.b4a.keywords.Common __c = null;
public static String _urlw = "";
public static String _title = "";
public static String _indirizzo = "";
public anywheresoftware.b4a.objects.PanelWrapper _viewpanel = null;
public anywheresoftware.b4a.objects.WebViewWrapper _webbig = null;
public de.amberhome.objects.BottomNavigationViewWrapper _dsbottomnavigationview1 = null;
public anywheresoftware.b4a.object.XmlLayoutBuilder _xml = null;
public anywheresoftware.b4a.objects.LabelWrapper _articletitle = null;
public anywheresoftware.b4a.objects.WebViewWrapper _webview1 = null;
public anywheresoftware.b4a.objects.WebViewWrapper _webview2 = null;
public anywheresoftware.b4a.objects.PanelWrapper _immagine = null;
public static String _content = "";
public static String _allegato = "";
public static String _temp = "";
public static String _imgtemp = "";
public static String _imgtemp2 = "";
public static String _dadire = "";
public static String _allegatodaagg = "";
public uk.co.martinpearman.b4a.webkit.WebViewExtras _webviewextras = null;
public uk.co.martinpearman.b4a.webkit.WebViewExtras _webviewextras2 = null;
public b4a.example3.customlistview _clv = null;
public anywheresoftware.b4a.objects.PanelWrapper _titlepanel = null;
public anywheresoftware.b4a.objects.PanelWrapper _webview1panel = null;
public anywheresoftware.b4a.objects.PanelWrapper _webview2panel = null;
public anywheresoftware.b4a.objects.PanelWrapper _imagepanel = null;
public anywheresoftware.b4a.objects.PanelWrapper _panelfav = null;
public anywheresoftware.b4a.objects.LabelWrapper _labelfav = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblaction2 = null;
public anywheresoftware.b4a.objects.ProgressBarWrapper _loading = null;
public anywheresoftware.b4a.objects.PanelWrapper _panelloading = null;
public anywheresoftware.b4a.objects.ProgressBarWrapper _loadinganimation = null;
public anywheresoftware.b4a.objects.LabelWrapper _loadingtext = null;
public static boolean _hofatto = false;
public static boolean _animating = false;
public static boolean _annulla = false;
public static boolean _extimg = false;
public static String _latestdialog = "";
public cantone.appmobile.main _main = null;
public cantone.appmobile.starter _starter = null;
public cantone.appmobile.changelog _changelog = null;
public cantone.appmobile.codici _codici = null;
public cantone.appmobile.httputils2service _httputils2service = null;
public cantone.appmobile.mostracondizioni _mostracondizioni = null;
public cantone.appmobile.notifiche_cantone _notifiche_cantone = null;

public static void initializeProcessGlobals() {
             try {
                Class.forName(BA.applicationContext.getPackageName() + ".main").getMethod("initializeProcessGlobals").invoke(null, null);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
}
public static void  _activity_create(boolean _firsttime) throws Exception{
ResumableSub_Activity_Create rsub = new ResumableSub_Activity_Create(null,_firsttime);
rsub.resume(processBA, null);
}
public static class ResumableSub_Activity_Create extends BA.ResumableSub {
public ResumableSub_Activity_Create(cantone.appmobile.visualizza parent,boolean _firsttime) {
this.parent = parent;
this._firsttime = _firsttime;
}
cantone.appmobile.visualizza parent;
boolean _firsttime;
anywheresoftware.b4a.objects.StringUtils _su = null;
int _diff = 0;
anywheresoftware.b4a.objects.PanelWrapper _panelboh = null;
anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
cantone.appmobile.starter._animationdata _ad = null;
anywheresoftware.b4a.objects.collections.List _pages = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 63;BA.debugLine="hofatto = True";
parent._hofatto = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 64;BA.debugLine="animating = True";
parent._animating = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 65;BA.debugLine="annulla = False";
parent._annulla = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 67;BA.debugLine="Activity.LoadLayout(\"ShowArticle\")";
parent.mostCurrent._activity.LoadLayout("ShowArticle",mostCurrent.activityBA);
 //BA.debugLineNum = 68;BA.debugLine="Codici.SetStatusBarColor(Colors.White, Activity)";
parent.mostCurrent._codici._setstatusbarcolor /*String*/ (mostCurrent.activityBA,anywheresoftware.b4a.keywords.Common.Colors.White,parent.mostCurrent._activity);
 //BA.debugLineNum = 69;BA.debugLine="ArticleTitle.Text = title";
parent.mostCurrent._articletitle.setText(BA.ObjectToCharSequence(parent._title));
 //BA.debugLineNum = 70;BA.debugLine="CLV.AsView.Height = 100%y";
parent.mostCurrent._clv._asview().setHeight(anywheresoftware.b4a.keywords.Common.PerYToCurrent((float) (100),mostCurrent.activityBA));
 //BA.debugLineNum = 73;BA.debugLine="ImagePanel.RemoveView";
parent.mostCurrent._imagepanel.RemoveView();
 //BA.debugLineNum = 76;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 77;BA.debugLine="If ArticleTitle.Height < su.MeasureMultilineTe";
if (true) break;

case 1:
//if
this.state = 4;
if (parent.mostCurrent._articletitle.getHeight()<_su.MeasureMultilineTextHeight((android.widget.TextView)(parent.mostCurrent._articletitle.getObject()),BA.ObjectToCharSequence(parent.mostCurrent._articletitle.getText()))) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 78;BA.debugLine="Dim diff As Int = su.MeasureMultilineTextHeight(";
_diff = (int) (_su.MeasureMultilineTextHeight((android.widget.TextView)(parent.mostCurrent._articletitle.getObject()),BA.ObjectToCharSequence(parent.mostCurrent._articletitle.getText()))-parent.mostCurrent._articletitle.getHeight());
 //BA.debugLineNum = 79;BA.debugLine="ArticleTitle.Height = su.MeasureMultilineTextHei";
parent.mostCurrent._articletitle.setHeight(_su.MeasureMultilineTextHeight((android.widget.TextView)(parent.mostCurrent._articletitle.getObject()),BA.ObjectToCharSequence(parent.mostCurrent._articletitle.getText())));
 //BA.debugLineNum = 80;BA.debugLine="Dim Panelboh As Panel = ArticleTitle.Parent";
_panelboh = new anywheresoftware.b4a.objects.PanelWrapper();
_panelboh.setObject((android.view.ViewGroup)(parent.mostCurrent._articletitle.getParent()));
 //BA.debugLineNum = 81;BA.debugLine="Panelboh.Height = diff + Panelboh.height";
_panelboh.setHeight((int) (_diff+_panelboh.getHeight()));
 //BA.debugLineNum = 82;BA.debugLine="TitlePanel.Height = diff + TitlePanel.Height";
parent.mostCurrent._titlepanel.setHeight((int) (_diff+parent.mostCurrent._titlepanel.getHeight()));
 if (true) break;

case 4:
//C
this.state = 5;
;
 //BA.debugLineNum = 84;BA.debugLine="AddItem(TitlePanel)";
_additem(parent.mostCurrent._titlepanel);
 //BA.debugLineNum = 86;BA.debugLine="Dim xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 87;BA.debugLine="Codici.SetColorStateList(lblAction2, xui.Color_Li";
parent.mostCurrent._codici._setcolorstatelist /*String*/ (mostCurrent.activityBA,parent.mostCurrent._lblaction2,_xui.Color_LightGray,parent.mostCurrent._lblaction2.getTextColor());
 //BA.debugLineNum = 90;BA.debugLine="Dim ad As AnimationData";
_ad = new cantone.appmobile.starter._animationdata();
 //BA.debugLineNum = 91;BA.debugLine="ad.CLV = CLV";
_ad.CLV /*b4a.example3.customlistview*/  = parent.mostCurrent._clv;
 //BA.debugLineNum = 92;BA.debugLine="ad.tempoanimazione = 50";
_ad.tempoanimazione /*int*/  = (int) (50);
 //BA.debugLineNum = 93;BA.debugLine="ad.temposuccessivo = 50";
_ad.temposuccessivo /*int*/  = (int) (50);
 //BA.debugLineNum = 94;BA.debugLine="ad.Inizio = 0";
_ad.Inizio /*int*/  = (int) (0);
 //BA.debugLineNum = 96;BA.debugLine="ad.Massimo = 1";
_ad.Massimo /*int*/  = (int) (1);
 //BA.debugLineNum = 97;BA.debugLine="Wait For (CallSub3(Starter, \"AnimazioneCLV\", ad,";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"AnimazioneCLV",(Object)(_ad),visualizza.getObject()));
this.state = 11;
return;
case 11:
//C
this.state = 5;
;
 //BA.debugLineNum = 99;BA.debugLine="If File.Exists(File.DirInternal, Codici.Determ";
if (true) break;

case 5:
//if
this.state = 10;
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),parent.mostCurrent._codici._determineofflinetitle /*String*/ (mostCurrent.activityBA,parent._urlw))==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 7;
}else {
this.state = 9;
}if (true) break;

case 7:
//C
this.state = 10;
 //BA.debugLineNum = 100;BA.debugLine="Parse_pagina";
_parse_pagina();
 if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 102;BA.debugLine="Dim pages As List = Regex.split(\"<div itemprop=\"";
_pages = new anywheresoftware.b4a.objects.collections.List();
_pages = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<div itemprop=\"articleBody\">",anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),parent.mostCurrent._codici._determineofflinetitle /*String*/ (mostCurrent.activityBA,parent._urlw))));
 //BA.debugLineNum = 103;BA.debugLine="parsing_testo(File.ReadString(File.DirInternal,C";
_parsing_testo(anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),parent.mostCurrent._codici._determineofflinetitle /*String*/ (mostCurrent.activityBA,parent._urlw)),(int) (_pages.getSize()-1));
 if (true) break;

case 10:
//C
this.state = -1;
;
 //BA.debugLineNum = 106;BA.debugLine="animating = False";
parent._animating = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 107;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _complete() throws Exception{
}
public static boolean  _activity_keypress(int _keycode) throws Exception{
 //BA.debugLineNum = 418;BA.debugLine="Sub Activity_KeyPress (KeyCode As Int) As Boolean";
 //BA.debugLineNum = 419;BA.debugLine="If KeyCode = KeyCodes.KEYCODE_BACK Then";
if (_keycode==anywheresoftware.b4a.keywords.Common.KeyCodes.KEYCODE_BACK) { 
 //BA.debugLineNum = 420;BA.debugLine="If ViewPanel.Visible Then";
if (mostCurrent._viewpanel.getVisible()) { 
 //BA.debugLineNum = 421;BA.debugLine="DSBottomNavigationView1.CheckedItem = 1";
mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (1));
 //BA.debugLineNum = 422;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 };
 //BA.debugLineNum = 425;BA.debugLine="If annulla = False And (Starter.coda.IndexOf(url";
if (_annulla==anywheresoftware.b4a.keywords.Common.False && (mostCurrent._starter._coda /*anywheresoftware.b4a.objects.collections.List*/ .IndexOf((Object)(_urlw))!=-1 || _hofatto==anywheresoftware.b4a.keywords.Common.False)) { 
 //BA.debugLineNum = 426;BA.debugLine="annulla = True";
_annulla = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 427;BA.debugLine="PanelLoadingShow(True, \"Annullo ...\")";
_panelloadingshow(anywheresoftware.b4a.keywords.Common.True,"Annullo ...");
 //BA.debugLineNum = 429;BA.debugLine="If Starter.coda.IndexOf(urlw) <> -1 Then Starte";
if (mostCurrent._starter._coda /*anywheresoftware.b4a.objects.collections.List*/ .IndexOf((Object)(_urlw))!=-1) { 
mostCurrent._starter._coda /*anywheresoftware.b4a.objects.collections.List*/ .RemoveAt(mostCurrent._starter._coda /*anywheresoftware.b4a.objects.collections.List*/ .IndexOf((Object)(_urlw)));};
 //BA.debugLineNum = 430;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 };
 //BA.debugLineNum = 433;BA.debugLine="If animating Or PanelLoading.Visible Then Return";
if (_animating || mostCurrent._panelloading.getVisible()) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 };
 //BA.debugLineNum = 436;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 437;BA.debugLine="End Sub";
return false;
}
public static String  _activity_pause(boolean _userclosed) throws Exception{
 //BA.debugLineNum = 414;BA.debugLine="Sub Activity_Pause (UserClosed As Boolean)";
 //BA.debugLineNum = 416;BA.debugLine="End Sub";
return "";
}
public static String  _activity_resume() throws Exception{
 //BA.debugLineNum = 394;BA.debugLine="Sub Activity_Resume";
 //BA.debugLineNum = 396;BA.debugLine="If title <> ArticleTitle.Text Then";
if ((_title).equals(mostCurrent._articletitle.getText()) == false) { 
 //BA.debugLineNum = 397;BA.debugLine="Main.errortype = \"pausa\"";
mostCurrent._main._errortype /*String*/  = "pausa";
 //BA.debugLineNum = 398;BA.debugLine="Activity.Finish";
mostCurrent._activity.Finish();
 };
 //BA.debugLineNum = 402;BA.debugLine="If hofatto = False Then";
if (_hofatto==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 403;BA.debugLine="If (dadire.Trim.Replace(\" \", \"\") <> \"\" Or extimg";
if (((mostCurrent._dadire.trim().replace(" ","")).equals("") == false || _extimg==anywheresoftware.b4a.keywords.Common.True) && mostCurrent._webviewextras.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 404;BA.debugLine="WebView1.LoadUrl(\"file://\" & File.Combine(File.";
mostCurrent._webview1.LoadUrl("file://"+anywheresoftware.b4a.keywords.Common.File.Combine(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"htmltemp.html"));
 //BA.debugLineNum = 405;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 407;BA.debugLine="If allegato.Trim.Replace(\" \", \"\") <> \"\" And WebV";
if ((mostCurrent._allegato.trim().replace(" ","")).equals("") == false && mostCurrent._webviewextras2.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
mostCurrent._webview2.LoadHtml(mostCurrent._temp);};
 };
 //BA.debugLineNum = 411;BA.debugLine="If latestdialog <> \"\" Then Caricamento(latestdial";
if ((mostCurrent._latestdialog).equals("") == false) { 
_caricamento(mostCurrent._latestdialog);};
 //BA.debugLineNum = 412;BA.debugLine="End Sub";
return "";
}
public static String  _adattaimmagine(String _path,String _imm) throws Exception{
int _diff = 0;
anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper _bg = null;
 //BA.debugLineNum = 375;BA.debugLine="Sub AdattaImmagine(Path As String, imm As String)";
 //BA.debugLineNum = 376;BA.debugLine="Try";
try { //BA.debugLineNum = 377;BA.debugLine="Dim diff As Int = Immagine.Height";
_diff = mostCurrent._immagine.getHeight();
 //BA.debugLineNum = 378;BA.debugLine="Dim bg As Bitmap = LoadBitmapResize(Path, imm, I";
_bg = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
_bg = anywheresoftware.b4a.keywords.Common.LoadBitmapResize(_path,_imm,mostCurrent._immagine.getWidth(),mostCurrent._immagine.getHeight(),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 379;BA.debugLine="Immagine.SetBackgroundImage(bg).Gravity = Gravit";
mostCurrent._immagine.SetBackgroundImageNew((android.graphics.Bitmap)(_bg.getObject())).setGravity(anywheresoftware.b4a.keywords.Common.Gravity.CENTER);
 //BA.debugLineNum = 380;BA.debugLine="diff = diff - bg.Height";
_diff = (int) (_diff-_bg.getHeight());
 //BA.debugLineNum = 381;BA.debugLine="Immagine.Height = Immagine.Height - diff";
mostCurrent._immagine.setHeight((int) (mostCurrent._immagine.getHeight()-_diff));
 //BA.debugLineNum = 382;BA.debugLine="ImagePanel.Height = ImagePanel.Height - diff";
mostCurrent._imagepanel.setHeight((int) (mostCurrent._imagepanel.getHeight()-_diff));
 //BA.debugLineNum = 383;BA.debugLine="ImagePanel.RemoveView";
mostCurrent._imagepanel.RemoveView();
 //BA.debugLineNum = 384;BA.debugLine="CLV.ReplaceAt(1, ImagePanel, ImagePanel.Height,";
mostCurrent._clv._replaceat((int) (1),(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._imagepanel.getObject())),mostCurrent._imagepanel.getHeight(),(Object)(""));
 //BA.debugLineNum = 386;BA.debugLine="Loading.Left = (Immagine.Width / 2) - (Loading.W";
mostCurrent._loading.setLeft((int) ((mostCurrent._immagine.getWidth()/(double)2)-(mostCurrent._loading.getWidth()/(double)2)));
 //BA.debugLineNum = 387;BA.debugLine="Loading.Top = (Immagine.Height / 2) - (Loading.H";
mostCurrent._loading.setTop((int) ((mostCurrent._immagine.getHeight()/(double)2)-(mostCurrent._loading.getHeight()/(double)2)));
 } 
       catch (Exception e13) {
			processBA.setLastException(e13); //BA.debugLineNum = 389;BA.debugLine="Log(\"[Visualizza] Errore durante l'Adattamento d";
anywheresoftware.b4a.keywords.Common.LogImpl("419005454","[Visualizza] Errore durante l'Adattamento dell'immagine!",0);
 //BA.debugLineNum = 390;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("419005455",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 };
 //BA.debugLineNum = 392;BA.debugLine="End Sub";
return "";
}
public static String  _additem(anywheresoftware.b4a.objects.PanelWrapper _pannello) throws Exception{
 //BA.debugLineNum = 109;BA.debugLine="Sub AddItem(Pannello As Panel)";
 //BA.debugLineNum = 110;BA.debugLine="Pannello.RemoveView";
_pannello.RemoveView();
 //BA.debugLineNum = 111;BA.debugLine="CLV.Add(Pannello, \"\")";
mostCurrent._clv._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_pannello.getObject())),(Object)(""));
 //BA.debugLineNum = 112;BA.debugLine="Pannello.Visible = True";
_pannello.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 113;BA.debugLine="End Sub";
return "";
}
public static void  _aggiungioffline() throws Exception{
ResumableSub_AggiungiOffline rsub = new ResumableSub_AggiungiOffline(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_AggiungiOffline extends BA.ResumableSub {
public ResumableSub_AggiungiOffline(cantone.appmobile.visualizza parent) {
this.parent = parent;
}
cantone.appmobile.visualizza parent;
String _result = "";

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 548;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"nosa";
if (true) break;

case 1:
//if
this.state = 6;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","nosavefav")).equals("true")) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
if (true) return ;
if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 549;BA.debugLine="Caricamento(\"Salvo la Pagina per utilizzo Offline";
_caricamento("Salvo la Pagina per utilizzo Offline ...");
 //BA.debugLineNum = 551;BA.debugLine="Wait For(Scarica(urlw, \"file\", Codici.DetermineOf";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica(parent._urlw,"file",parent.mostCurrent._codici._determineofflinetitle /*String*/ (mostCurrent.activityBA,parent._urlw),(int) (0),anywheresoftware.b4a.keywords.Common.False));
this.state = 13;
return;
case 13:
//C
this.state = 7;
_result = (String) result[0];
;
 //BA.debugLineNum = 553;BA.debugLine="dlgdismiss";
_dlgdismiss();
 //BA.debugLineNum = 554;BA.debugLine="If Result = \"\" Then ToastMessageShow(\"Salvataggio";
if (true) break;

case 7:
//if
this.state = 12;
if ((_result).equals("")) { 
this.state = 9;
;}if (true) break;

case 9:
//C
this.state = 12;
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("Salvataggio pagina Offline fallito"),anywheresoftware.b4a.keywords.Common.False);
if (true) break;

case 12:
//C
this.state = -1;
;
 //BA.debugLineNum = 555;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static String  _caricamento(String _testo) throws Exception{
 //BA.debugLineNum = 525;BA.debugLine="Sub Caricamento(Testo As String)";
 //BA.debugLineNum = 526;BA.debugLine="Try";
try { //BA.debugLineNum = 527;BA.debugLine="latestdialog = \"\"";
mostCurrent._latestdialog = "";
 //BA.debugLineNum = 528;BA.debugLine="Try";
try { //BA.debugLineNum = 529;BA.debugLine="ProgressDialogHide";
anywheresoftware.b4a.keywords.Common.ProgressDialogHide();
 } 
       catch (Exception e6) {
			processBA.setLastException(e6); //BA.debugLineNum = 531;BA.debugLine="Log(\"Ignora questo errore, riguarda il Dialog d";
anywheresoftware.b4a.keywords.Common.LogImpl("419660806","Ignora questo errore, riguarda il Dialog del Caricamento",0);
 };
 //BA.debugLineNum = 534;BA.debugLine="ProgressDialogShow2(Testo, False)";
anywheresoftware.b4a.keywords.Common.ProgressDialogShow2(mostCurrent.activityBA,BA.ObjectToCharSequence(_testo),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 535;BA.debugLine="latestdialog = Testo";
mostCurrent._latestdialog = _testo;
 } 
       catch (Exception e11) {
			processBA.setLastException(e11); //BA.debugLineNum = 537;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("419660812",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 };
 //BA.debugLineNum = 539;BA.debugLine="End Sub";
return "";
}
public static String  _dlgdismiss() throws Exception{
 //BA.debugLineNum = 541;BA.debugLine="Sub dlgdismiss";
 //BA.debugLineNum = 542;BA.debugLine="latestdialog = \"\"";
mostCurrent._latestdialog = "";
 //BA.debugLineNum = 543;BA.debugLine="ProgressDialogHide";
anywheresoftware.b4a.keywords.Common.ProgressDialogHide();
 //BA.debugLineNum = 544;BA.debugLine="End Sub";
return "";
}
public static String  _dsbottomnavigationview1_navigationitemselected(de.amberhome.objects.appcompat.ACMenuItemWrapper _menuitem) throws Exception{
anywheresoftware.b4a.objects.IntentWrapper _in = null;
 //BA.debugLineNum = 137;BA.debugLine="Sub DSBottomNavigationView1_NavigationItemSelected";
 //BA.debugLineNum = 139;BA.debugLine="If MenuItem.Id = 1 Then";
if (_menuitem.getId()==1) { 
 //BA.debugLineNum = 140;BA.debugLine="If ViewPanel.Visible = True Then";
if (mostCurrent._viewpanel.getVisible()==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 141;BA.debugLine="CLV.AsView.BringToFront";
mostCurrent._clv._asview().BringToFront();
 //BA.debugLineNum = 142;BA.debugLine="ViewPanel.Visible = False";
mostCurrent._viewpanel.setVisible(anywheresoftware.b4a.keywords.Common.False);
 }else {
 //BA.debugLineNum = 144;BA.debugLine="Activity.Finish";
mostCurrent._activity.Finish();
 };
 }else if(_menuitem.getId()==2) { 
 //BA.debugLineNum = 147;BA.debugLine="If ViewPanel.Visible = True Then";
if (mostCurrent._viewpanel.getVisible()==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 148;BA.debugLine="CLV.AsView.BringToFront";
mostCurrent._clv._asview().BringToFront();
 //BA.debugLineNum = 149;BA.debugLine="ViewPanel.Visible = False";
mostCurrent._viewpanel.setVisible(anywheresoftware.b4a.keywords.Common.False);
 }else {
 //BA.debugLineNum = 152;BA.debugLine="ViewPanel.Visible = True";
mostCurrent._viewpanel.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 153;BA.debugLine="ViewPanel.BringToFront";
mostCurrent._viewpanel.BringToFront();
 };
 }else if(_menuitem.getId()==3) { 
 //BA.debugLineNum = 156;BA.debugLine="Dim in As Intent";
_in = new anywheresoftware.b4a.objects.IntentWrapper();
 //BA.debugLineNum = 157;BA.debugLine="in.Initialize(in.ACTION_SEND, \"\")";
_in.Initialize(_in.ACTION_SEND,"");
 //BA.debugLineNum = 158;BA.debugLine="in.PutExtra(\"android.intent.extra.TEXT\", urlw.Tr";
_in.PutExtra("android.intent.extra.TEXT",(Object)(_urlw.trim()+anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF+mostCurrent._dadire.trim()));
 //BA.debugLineNum = 159;BA.debugLine="in.SetType(\"text/plain\")";
_in.SetType("text/plain");
 //BA.debugLineNum = 160;BA.debugLine="in.WrapAsIntentChooser(\"Condividi Tramite ...\")";
_in.WrapAsIntentChooser("Condividi Tramite ...");
 //BA.debugLineNum = 161;BA.debugLine="StartActivity(in)";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_in.getObject()));
 };
 //BA.debugLineNum = 164;BA.debugLine="End Sub";
return "";
}
public static String  _globals() throws Exception{
 //BA.debugLineNum = 12;BA.debugLine="Sub Globals";
 //BA.debugLineNum = 13;BA.debugLine="Private ViewPanel As Panel";
mostCurrent._viewpanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 14;BA.debugLine="Private WebBig As WebView";
mostCurrent._webbig = new anywheresoftware.b4a.objects.WebViewWrapper();
 //BA.debugLineNum = 15;BA.debugLine="Private DSBottomNavigationView1 As DSBottomNaviga";
mostCurrent._dsbottomnavigationview1 = new de.amberhome.objects.BottomNavigationViewWrapper();
 //BA.debugLineNum = 16;BA.debugLine="Private xml As XmlLayoutBuilder";
mostCurrent._xml = new anywheresoftware.b4a.object.XmlLayoutBuilder();
 //BA.debugLineNum = 17;BA.debugLine="Private ArticleTitle As Label";
mostCurrent._articletitle = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 18;BA.debugLine="Private WebView1 As WebView";
mostCurrent._webview1 = new anywheresoftware.b4a.objects.WebViewWrapper();
 //BA.debugLineNum = 19;BA.debugLine="Private WebView2 As WebView";
mostCurrent._webview2 = new anywheresoftware.b4a.objects.WebViewWrapper();
 //BA.debugLineNum = 20;BA.debugLine="Private Immagine As Panel";
mostCurrent._immagine = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 22;BA.debugLine="Private content As String";
mostCurrent._content = "";
 //BA.debugLineNum = 23;BA.debugLine="Private allegato As String";
mostCurrent._allegato = "";
 //BA.debugLineNum = 24;BA.debugLine="Private temp As String";
mostCurrent._temp = "";
 //BA.debugLineNum = 25;BA.debugLine="Private imgtemp As String";
mostCurrent._imgtemp = "";
 //BA.debugLineNum = 26;BA.debugLine="Private imgtemp2 As String";
mostCurrent._imgtemp2 = "";
 //BA.debugLineNum = 27;BA.debugLine="Private dadire As String";
mostCurrent._dadire = "";
 //BA.debugLineNum = 28;BA.debugLine="Private allegatodaagg As String";
mostCurrent._allegatodaagg = "";
 //BA.debugLineNum = 30;BA.debugLine="Dim WebViewExtras As WebViewExtras";
mostCurrent._webviewextras = new uk.co.martinpearman.b4a.webkit.WebViewExtras();
 //BA.debugLineNum = 31;BA.debugLine="Dim WebViewExtras2 As WebViewExtras";
mostCurrent._webviewextras2 = new uk.co.martinpearman.b4a.webkit.WebViewExtras();
 //BA.debugLineNum = 32;BA.debugLine="Private CLV As CustomListView";
mostCurrent._clv = new b4a.example3.customlistview();
 //BA.debugLineNum = 33;BA.debugLine="Private TitlePanel As Panel";
mostCurrent._titlepanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 34;BA.debugLine="Private WebView1Panel As Panel";
mostCurrent._webview1panel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 35;BA.debugLine="Private WebView2Panel As Panel";
mostCurrent._webview2panel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 36;BA.debugLine="Private ImagePanel As Panel";
mostCurrent._imagepanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 38;BA.debugLine="Private PanelFav As Panel";
mostCurrent._panelfav = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 39;BA.debugLine="Private LabelFav As Label";
mostCurrent._labelfav = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 40;BA.debugLine="Private lblAction2 As Label";
mostCurrent._lblaction2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 42;BA.debugLine="Private Loading As ProgressBar";
mostCurrent._loading = new anywheresoftware.b4a.objects.ProgressBarWrapper();
 //BA.debugLineNum = 46;BA.debugLine="Dim PanelLoading As Panel";
mostCurrent._panelloading = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 47;BA.debugLine="Dim LoadingAnimation As ProgressBar";
mostCurrent._loadinganimation = new anywheresoftware.b4a.objects.ProgressBarWrapper();
 //BA.debugLineNum = 48;BA.debugLine="Dim LoadingText As Label";
mostCurrent._loadingtext = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 50;BA.debugLine="Dim hofatto As Boolean = True";
_hofatto = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 52;BA.debugLine="Dim animating As Boolean = False";
_animating = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 53;BA.debugLine="Dim annulla As Boolean = False";
_annulla = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 56;BA.debugLine="Dim extimg As Boolean = False";
_extimg = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 59;BA.debugLine="Private latestdialog As String = \"\"";
mostCurrent._latestdialog = "";
 //BA.debugLineNum = 60;BA.debugLine="End Sub";
return "";
}
public static String  _impostapreferiti() throws Exception{
anywheresoftware.b4a.objects.streams.File.TextReaderWrapper _leggitxt = null;
anywheresoftware.b4a.objects.collections.List _strlinea = null;
int _line = 0;
 //BA.debugLineNum = 475;BA.debugLine="Sub ImpostaPreferiti";
 //BA.debugLineNum = 476;BA.debugLine="animating = True";
_animating = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 478;BA.debugLine="CLV.AsView.Height = 100%y - DSBottomNavigationVie";
mostCurrent._clv._asview().setHeight((int) (anywheresoftware.b4a.keywords.Common.PerYToCurrent((float) (100),mostCurrent.activityBA)-mostCurrent._dsbottomnavigationview1.getHeight()));
 //BA.debugLineNum = 479;BA.debugLine="PanelLoadingShow(False, \"\")";
_panelloadingshow(anywheresoftware.b4a.keywords.Common.False,"");
 //BA.debugLineNum = 482;BA.debugLine="DSBottomNavigationView1.Menu.Add2(1, 1, \"Indietro";
mostCurrent._dsbottomnavigationview1.getMenu().Add2((int) (1),(int) (1),BA.ObjectToCharSequence("Indietro"),mostCurrent._xml.GetDrawable("baseline_arrow_back_black_24"));
 //BA.debugLineNum = 483;BA.debugLine="DSBottomNavigationView1.Menu.Add2(2, 2, \"Mostra\",";
mostCurrent._dsbottomnavigationview1.getMenu().Add2((int) (2),(int) (2),BA.ObjectToCharSequence("Mostra"),mostCurrent._xml.GetDrawable("baseline_remove_red_eye_black_24"));
 //BA.debugLineNum = 484;BA.debugLine="DSBottomNavigationView1.Menu.Add2(3, 3, \"Condivid";
mostCurrent._dsbottomnavigationview1.getMenu().Add2((int) (3),(int) (3),BA.ObjectToCharSequence("Condividi"),mostCurrent._xml.GetDrawable("baseline_share_black_24"));
 //BA.debugLineNum = 486;BA.debugLine="CLV.AsView.BringToFront";
mostCurrent._clv._asview().BringToFront();
 //BA.debugLineNum = 487;BA.debugLine="DSBottomNavigationView1.BringToFront";
mostCurrent._dsbottomnavigationview1.BringToFront();
 //BA.debugLineNum = 488;BA.debugLine="AddItem(PanelFav)";
_additem(mostCurrent._panelfav);
 //BA.debugLineNum = 492;BA.debugLine="If File.Exists(File.DirInternal,\"favourites\") = T";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites")==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 493;BA.debugLine="Dim LeggiTxt As TextReader";
_leggitxt = new anywheresoftware.b4a.objects.streams.File.TextReaderWrapper();
 //BA.debugLineNum = 494;BA.debugLine="Dim strLinea As List";
_strlinea = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 495;BA.debugLine="LeggiTxt.Initialize(File.OpenInput(File.DirInter";
_leggitxt.Initialize((java.io.InputStream)(anywheresoftware.b4a.keywords.Common.File.OpenInput(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites").getObject()));
 //BA.debugLineNum = 496;BA.debugLine="strLinea = LeggiTxt.ReadList";
_strlinea = _leggitxt.ReadList();
 //BA.debugLineNum = 497;BA.debugLine="LeggiTxt.Close";
_leggitxt.Close();
 //BA.debugLineNum = 498;BA.debugLine="For line = 1 To strLinea.Size";
{
final int step16 = 1;
final int limit16 = _strlinea.getSize();
_line = (int) (1) ;
for (;_line <= limit16 ;_line = _line + step16 ) {
 //BA.debugLineNum = 499;BA.debugLine="If strLinea.Get(line - 1) = indirizzo Then";
if ((_strlinea.Get((int) (_line-1))).equals((Object)(_indirizzo))) { 
 //BA.debugLineNum = 500;BA.debugLine="lblAction2.Text = \"Rimuovi Preferito\"";
mostCurrent._lblaction2.setText(BA.ObjectToCharSequence("Rimuovi Preferito"));
 //BA.debugLineNum = 501;BA.debugLine="LabelFav.Text = Chr(0xE866)";
mostCurrent._labelfav.setText(BA.ObjectToCharSequence(anywheresoftware.b4a.keywords.Common.Chr((int) (0xe866))));
 //BA.debugLineNum = 502;BA.debugLine="If File.Exists(File.DirInternal, Codici.Determ";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),mostCurrent._codici._determineofflinetitle /*String*/ (mostCurrent.activityBA,_urlw))==anywheresoftware.b4a.keywords.Common.False) { 
_aggiungioffline();};
 };
 }
};
 };
 //BA.debugLineNum = 507;BA.debugLine="animating = False";
_animating = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 508;BA.debugLine="End Sub";
return "";
}
public static String  _lblaction2_click() throws Exception{
anywheresoftware.b4a.objects.LabelWrapper _b = null;
 //BA.debugLineNum = 510;BA.debugLine="Sub lblAction2_Click";
 //BA.debugLineNum = 511;BA.debugLine="Dim b As Label = Sender";
_b = new anywheresoftware.b4a.objects.LabelWrapper();
_b.setObject((android.widget.TextView)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA)));
 //BA.debugLineNum = 512;BA.debugLine="If Not(b.Text = \"Rimuovi Preferito\") Then";
if (anywheresoftware.b4a.keywords.Common.Not((_b.getText()).equals("Rimuovi Preferito"))) { 
 //BA.debugLineNum = 513;BA.debugLine="Codici.Aggiungi_Preferito(indirizzo)";
mostCurrent._codici._aggiungi_preferito /*String*/ (mostCurrent.activityBA,_indirizzo);
 //BA.debugLineNum = 514;BA.debugLine="b.Text = \"Rimuovi Preferito\"";
_b.setText(BA.ObjectToCharSequence("Rimuovi Preferito"));
 //BA.debugLineNum = 515;BA.debugLine="LabelFav.Text = Chr(0xE866)";
mostCurrent._labelfav.setText(BA.ObjectToCharSequence(anywheresoftware.b4a.keywords.Common.Chr((int) (0xe866))));
 //BA.debugLineNum = 516;BA.debugLine="AggiungiOffline";
_aggiungioffline();
 }else {
 //BA.debugLineNum = 518;BA.debugLine="Codici.Rimuovi_Preferito(indirizzo)";
mostCurrent._codici._rimuovi_preferito /*String*/ (mostCurrent.activityBA,_indirizzo);
 //BA.debugLineNum = 519;BA.debugLine="b.Text = \"Agg. ai Preferiti\"";
_b.setText(BA.ObjectToCharSequence("Agg. ai Preferiti"));
 //BA.debugLineNum = 520;BA.debugLine="LabelFav.Text = Chr(0xE867)";
mostCurrent._labelfav.setText(BA.ObjectToCharSequence(anywheresoftware.b4a.keywords.Common.Chr((int) (0xe867))));
 };
 //BA.debugLineNum = 522;BA.debugLine="End Sub";
return "";
}
public static String  _panelloadingshow(boolean _show,String _testo) throws Exception{
 //BA.debugLineNum = 115;BA.debugLine="Sub PanelLoadingShow(Show As Boolean, Testo As Str";
 //BA.debugLineNum = 116;BA.debugLine="If Show = True Then";
if (_show==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 117;BA.debugLine="If PanelLoading.Visible = False Then";
if (mostCurrent._panelloading.getVisible()==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 118;BA.debugLine="PanelLoading.Visible = True";
mostCurrent._panelloading.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 119;BA.debugLine="PanelLoading.Height = 100%y";
mostCurrent._panelloading.setHeight(anywheresoftware.b4a.keywords.Common.PerYToCurrent((float) (100),mostCurrent.activityBA));
 //BA.debugLineNum = 120;BA.debugLine="PanelLoading.Width = 100%x";
mostCurrent._panelloading.setWidth(anywheresoftware.b4a.keywords.Common.PerXToCurrent((float) (100),mostCurrent.activityBA));
 //BA.debugLineNum = 121;BA.debugLine="PanelLoading.BringToFront";
mostCurrent._panelloading.BringToFront();
 //BA.debugLineNum = 122;BA.debugLine="PanelLoading.LoadLayout(\"LoadingView\")";
mostCurrent._panelloading.LoadLayout("LoadingView",mostCurrent.activityBA);
 };
 //BA.debugLineNum = 129;BA.debugLine="If Testo <> \"\" Then LoadingText.Text = Testo";
if ((_testo).equals("") == false) { 
mostCurrent._loadingtext.setText(BA.ObjectToCharSequence(_testo));};
 }else {
 //BA.debugLineNum = 131;BA.debugLine="PanelLoading.Visible = False";
mostCurrent._panelloading.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 132;BA.debugLine="PanelLoading.SendToBack";
mostCurrent._panelloading.SendToBack();
 //BA.debugLineNum = 133;BA.debugLine="PanelLoading.RemoveView";
mostCurrent._panelloading.RemoveView();
 };
 //BA.debugLineNum = 135;BA.debugLine="End Sub";
return "";
}
public static void  _parse_pagina() throws Exception{
ResumableSub_Parse_pagina rsub = new ResumableSub_Parse_pagina(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_Parse_pagina extends BA.ResumableSub {
public ResumableSub_Parse_pagina(cantone.appmobile.visualizza parent) {
this.parent = parent;
}
cantone.appmobile.visualizza parent;
String _result = "";
anywheresoftware.b4a.objects.collections.List _pages = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 167;BA.debugLine="PanelLoadingShow(True, \"\")";
_panelloadingshow(anywheresoftware.b4a.keywords.Common.True,"");
 //BA.debugLineNum = 169;BA.debugLine="Wait For(Scarica(urlw, \"string\", \"\", 0, False)) C";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica(parent._urlw,"string","",(int) (0),anywheresoftware.b4a.keywords.Common.False));
this.state = 17;
return;
case 17:
//C
this.state = 1;
_result = (String) result[0];
;
 //BA.debugLineNum = 170;BA.debugLine="If Result <> \"\" Then";
if (true) break;

case 1:
//if
this.state = 16;
if ((_result).equals("") == false) { 
this.state = 3;
}else {
this.state = 9;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 171;BA.debugLine="If annulla Then";
if (true) break;

case 4:
//if
this.state = 7;
if (parent._annulla) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 172;BA.debugLine="Activity.Finish";
parent.mostCurrent._activity.Finish();
 //BA.debugLineNum = 173;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 7:
//C
this.state = 16;
;
 //BA.debugLineNum = 176;BA.debugLine="Dim pages As List = Regex.split(\"<div itemprop=\"";
_pages = new anywheresoftware.b4a.objects.collections.List();
_pages = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<div itemprop=\"articleBody\">",_result));
 //BA.debugLineNum = 177;BA.debugLine="parsing_testo(Result, pages.Size - 1)";
_parsing_testo(_result,(int) (_pages.getSize()-1));
 if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 179;BA.debugLine="If annulla = False Then Main.errortype = \"connes";
if (true) break;

case 10:
//if
this.state = 15;
if (parent._annulla==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 12;
;}if (true) break;

case 12:
//C
this.state = 15;
parent.mostCurrent._main._errortype /*String*/  = "connessione";
if (true) break;

case 15:
//C
this.state = 16;
;
 //BA.debugLineNum = 180;BA.debugLine="Activity.Finish";
parent.mostCurrent._activity.Finish();
 if (true) break;

case 16:
//C
this.state = -1;
;
 //BA.debugLineNum = 182;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _parsing_testo(String _testo,int _numero) throws Exception{
ResumableSub_parsing_testo rsub = new ResumableSub_parsing_testo(null,_testo,_numero);
rsub.resume(processBA, null);
}
public static class ResumableSub_parsing_testo extends BA.ResumableSub {
public ResumableSub_parsing_testo(cantone.appmobile.visualizza parent,String _testo,int _numero) {
this.parent = parent;
this._testo = _testo;
this._numero = _numero;
}
cantone.appmobile.visualizza parent;
String _testo;
int _numero;
anywheresoftware.b4a.objects.collections.List _contenuto = null;
anywheresoftware.b4a.objects.collections.List _titolo = null;
anywheresoftware.b4a.objects.collections.List _titolo2 = null;
anywheresoftware.b4a.objects.collections.List _uno = null;
anywheresoftware.b4a.objects.collections.List _uno2 = null;
anywheresoftware.b4a.objects.collections.List _due = null;
anywheresoftware.b4a.objects.collections.List _due2 = null;
anywheresoftware.b4a.objects.collections.List _tempy = null;
anywheresoftware.b4a.objects.collections.List _tre = null;
anywheresoftware.b4a.objects.collections.List _tre2 = null;
anywheresoftware.b4a.objects.collections.List _quattro = null;
anywheresoftware.b4a.objects.collections.List _quattro2 = null;
String _adding = "";
anywheresoftware.b4a.objects.collections.List _split0 = null;
anywheresoftware.b4a.objects.collections.List _split1 = null;
anywheresoftware.b4a.objects.collections.List _split2 = null;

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
 //BA.debugLineNum = 185;BA.debugLine="animating = True";
parent._animating = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 187;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 70;
this.catchState = 69;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 4;
this.catchState = 69;
 //BA.debugLineNum = 188;BA.debugLine="Dim contenuto As List = Regex.Split(\"</head>\", t";
_contenuto = new anywheresoftware.b4a.objects.collections.List();
_contenuto = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</head>",_testo));
 //BA.debugLineNum = 189;BA.debugLine="Dim titolo As List = Regex.Split(\"<div itemprop=";
_titolo = new anywheresoftware.b4a.objects.collections.List();
_titolo = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<div itemprop=\"articleBody\">",_testo));
 //BA.debugLineNum = 190;BA.debugLine="Dim titolo2 As List = Regex.Split(\"</div></div><";
_titolo2 = new anywheresoftware.b4a.objects.collections.List();
_titolo2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</div></div></div></div></div></main>",BA.ObjectToString(_titolo.Get(_numero))));
 //BA.debugLineNum = 191;BA.debugLine="content = titolo2.get(0)";
parent.mostCurrent._content = BA.ObjectToString(_titolo2.Get((int) (0)));
 //BA.debugLineNum = 192;BA.debugLine="content = \"<div itemprop=\"\"articleBody\"\">\" & con";
parent.mostCurrent._content = "<div itemprop=\"articleBody\">"+parent.mostCurrent._content;
 //BA.debugLineNum = 193;BA.debugLine="content = content.Replace(\"src=\"\"/web/\", \"src=\"\"";
parent.mostCurrent._content = parent.mostCurrent._content.replace("src=\"/web/","src=\""+parent.mostCurrent._main._veryurl /*String*/ );
 //BA.debugLineNum = 194;BA.debugLine="content = content.Replace(\"href=\"\"/web/\", \"href=";
parent.mostCurrent._content = parent.mostCurrent._content.replace("href=\"/web/","href=\""+parent.mostCurrent._main._veryurl /*String*/ );
 //BA.debugLineNum = 195;BA.debugLine="Dim uno As List = Regex.Split(\"<div class=\"\"atta";
_uno = new anywheresoftware.b4a.objects.collections.List();
_uno = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<div class=\"attachmentsContainer\">",parent.mostCurrent._content));
 //BA.debugLineNum = 196;BA.debugLine="Dim uno2 As List = Regex.Split(\"</div>	</div>\",";
_uno2 = new anywheresoftware.b4a.objects.collections.List();
_uno2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</div>	</div>",BA.ObjectToString(_uno.Get(_numero))));
 //BA.debugLineNum = 197;BA.debugLine="allegato = \"<div class=\"\"attachmentsContainer\"\">";
parent.mostCurrent._allegato = "<div class=\"attachmentsContainer\">"+BA.ObjectToString(_uno2.Get((int) (0)))+"</div> </div>";
 //BA.debugLineNum = 198;BA.debugLine="Dim due As List = Regex.Split(\"<div itemprop=\"\"a";
_due = new anywheresoftware.b4a.objects.collections.List();
_due = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<div itemprop=\"articleBody\">",parent.mostCurrent._content));
 //BA.debugLineNum = 199;BA.debugLine="Dim due2 As List = Regex.Split(\"<div class=\"\"att";
_due2 = new anywheresoftware.b4a.objects.collections.List();
_due2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<div class=\"attachmentsContainer\">",BA.ObjectToString(_due.Get(_numero))));
 //BA.debugLineNum = 200;BA.debugLine="temp = due2.get(0)";
parent.mostCurrent._temp = BA.ObjectToString(_due2.Get((int) (0)));
 //BA.debugLineNum = 201;BA.debugLine="Dim tempy As List = Regex.Split(\"<img src=\"\"\", t";
_tempy = new anywheresoftware.b4a.objects.collections.List();
_tempy = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<img src=\"",parent.mostCurrent._temp));
 //BA.debugLineNum = 202;BA.debugLine="If tempy.Size >= numero + 1 Then";
if (true) break;

case 4:
//if
this.state = 19;
if (_tempy.getSize()>=_numero+1) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 203;BA.debugLine="Dim tre As List = Regex.Split(\"<img src=\"\"\", te";
_tre = new anywheresoftware.b4a.objects.collections.List();
_tre = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<img src=\"",parent.mostCurrent._temp));
 //BA.debugLineNum = 204;BA.debugLine="Dim tre2 As List = Regex.Split(\"\"\" alt=\"\"\", tre";
_tre2 = new anywheresoftware.b4a.objects.collections.List();
_tre2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\" alt=\"",BA.ObjectToString(_tre.Get(_numero))));
 //BA.debugLineNum = 205;BA.debugLine="imgtemp = tre2.get(0)";
parent.mostCurrent._imgtemp = BA.ObjectToString(_tre2.Get((int) (0)));
 //BA.debugLineNum = 206;BA.debugLine="Dim quattro As List = Regex.Split(\"<img src=\"\"\"";
_quattro = new anywheresoftware.b4a.objects.collections.List();
_quattro = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<img src=\"",parent.mostCurrent._temp));
 //BA.debugLineNum = 207;BA.debugLine="Dim quattro2 As List = Regex.Split(\" />\", quatt";
_quattro2 = new anywheresoftware.b4a.objects.collections.List();
_quattro2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split(" />",BA.ObjectToString(_quattro.Get(_numero))));
 //BA.debugLineNum = 208;BA.debugLine="imgtemp2 = quattro2.get(0)";
parent.mostCurrent._imgtemp2 = BA.ObjectToString(_quattro2.Get((int) (0)));
 //BA.debugLineNum = 209;BA.debugLine="If File.Exists(File.DirInternalCache, \"immagine";
if (true) break;

case 7:
//if
this.state = 12;
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternalCache(),"immaginecache")==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 9;
;}if (true) break;

case 9:
//C
this.state = 12;
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternalCache(),"immaginecache");
if (true) break;

case 12:
//C
this.state = 13;
;
 //BA.debugLineNum = 210;BA.debugLine="If imgtemp.ToLowerCase.Contains(\"intestaz\") The";
if (true) break;

case 13:
//if
this.state = 18;
if (parent.mostCurrent._imgtemp.toLowerCase().contains("intestaz")) { 
this.state = 15;
}else {
this.state = 17;
}if (true) break;

case 15:
//C
this.state = 18;
 //BA.debugLineNum = 211;BA.debugLine="AddItem(ImagePanel)";
_additem(parent.mostCurrent._imagepanel);
 //BA.debugLineNum = 212;BA.debugLine="AdattaImmagine(File.DirAssets, \"intestazione_g";
_adattaimmagine(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"intestazione_grey_small.png");
 //BA.debugLineNum = 213;BA.debugLine="ScaricaImmagine(imgtemp)";
_scaricaimmagine(parent.mostCurrent._imgtemp);
 //BA.debugLineNum = 214;BA.debugLine="temp = temp.Replace(\"<img src=\"\"\" & imgtemp2 &";
parent.mostCurrent._temp = parent.mostCurrent._temp.replace("<img src=\""+parent.mostCurrent._imgtemp2+" />","");
 if (true) break;

case 17:
//C
this.state = 18;
 //BA.debugLineNum = 216;BA.debugLine="extimg = True";
parent._extimg = anywheresoftware.b4a.keywords.Common.True;
 if (true) break;

case 18:
//C
this.state = 19;
;
 if (true) break;

case 19:
//C
this.state = 20;
;
 //BA.debugLineNum = 219;BA.debugLine="Dim adding As String = \"\"";
_adding = "";
 //BA.debugLineNum = 220;BA.debugLine="If temp.Contains(\"<div class=\"\"marked-block-ligh";
if (true) break;

case 20:
//if
this.state = 25;
if (parent.mostCurrent._temp.contains("<div class=\"marked-block-light\">")==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 22;
;}if (true) break;

case 22:
//C
this.state = 25;
_adding = _adding+"<div class=\"marked-block-light\">";
if (true) break;

case 25:
//C
this.state = 26;
;
 //BA.debugLineNum = 221;BA.debugLine="content = contenuto.Get(0) & \"</head> <body> \" &";
parent.mostCurrent._content = BA.ObjectToString(_contenuto.Get((int) (0)))+"</head> <body> "+_adding+parent.mostCurrent._temp+" </div>  </body></html>";
 //BA.debugLineNum = 224;BA.debugLine="If content.Contains(\"\"\"https://www.cantone.edu.i";
if (true) break;

case 26:
//if
this.state = 37;
if (parent.mostCurrent._content.contains("\"https://www.cantone.edu.it/web/templates/zhong/zf/assets/css/min/main.css?zf-v=4.0.0\"")) { 
this.state = 28;
}else if(parent.mostCurrent._content.contains("main.css")) { 
this.state = 30;
}if (true) break;

case 28:
//C
this.state = 37;
 //BA.debugLineNum = 225;BA.debugLine="content = content.Replace(\"\"\"https://www.canton";
parent.mostCurrent._content = parent.mostCurrent._content.replace("\"https://www.cantone.edu.it/web/templates/zhong/zf/assets/css/min/main.css?zf-v=4.0.0\"","ue.css");
 if (true) break;

case 30:
//C
this.state = 31;
 //BA.debugLineNum = 227;BA.debugLine="Try";
if (true) break;

case 31:
//try
this.state = 36;
this.catchState = 35;
this.state = 33;
if (true) break;

case 33:
//C
this.state = 36;
this.catchState = 35;
 //BA.debugLineNum = 228;BA.debugLine="Dim split0 As List = Regex.Split(\"main.css\", c";
_split0 = new anywheresoftware.b4a.objects.collections.List();
_split0 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("main.css",parent.mostCurrent._content));
 //BA.debugLineNum = 229;BA.debugLine="Dim split1 As List = Regex.Split(\"<link rel=\"\"";
_split1 = new anywheresoftware.b4a.objects.collections.List();
_split1 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<link rel=\"stylesheet\" type=\"text/css\" href=\""+parent.mostCurrent._main._veryurl /*String*/ ,BA.ObjectToString(_split0.Get((int) (0)))));
 //BA.debugLineNum = 230;BA.debugLine="Dim split2 As List = Regex.Split(\"\"\"\", split0.";
_split2 = new anywheresoftware.b4a.objects.collections.List();
_split2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\"",BA.ObjectToString(_split0.Get((int) (1)))));
 //BA.debugLineNum = 231;BA.debugLine="content = content.Replace(\"href=\"\"\" & Main.ver";
parent.mostCurrent._content = parent.mostCurrent._content.replace("href=\""+parent.mostCurrent._main._veryurl /*String*/ +BA.ObjectToString(_split1.Get((int) (1)))+"main.css"+BA.ObjectToString(_split2.Get((int) (0)))+"\"","href=ue.css");
 //BA.debugLineNum = 232;BA.debugLine="Log(\"Contenuto CSS Sostituito: href=\"\"\" & Main";
anywheresoftware.b4a.keywords.Common.LogImpl("418677808","Contenuto CSS Sostituito: href=\""+parent.mostCurrent._main._veryurl /*String*/ +BA.ObjectToString(_split1.Get((int) (1)))+"main.css"+BA.ObjectToString(_split2.Get((int) (0)))+"\"",0);
 if (true) break;

case 35:
//C
this.state = 36;
this.catchState = 69;
 //BA.debugLineNum = 234;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("418677810",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 235;BA.debugLine="Log(\"Errore sostituzione del link main.css (in";
anywheresoftware.b4a.keywords.Common.LogImpl("418677811","Errore sostituzione del link main.css (in modalità manuale)",0);
 if (true) break;
if (true) break;

case 36:
//C
this.state = 37;
this.catchState = 69;
;
 if (true) break;

case 37:
//C
this.state = 38;
;
 //BA.debugLineNum = 239;BA.debugLine="File.WriteString(File.DirInternal, \"htmltemp.htm";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"htmltemp.html",parent.mostCurrent._content);
 //BA.debugLineNum = 240;BA.debugLine="File.Copy(File.DirAssets, \"ue.css\", File.DirInte";
anywheresoftware.b4a.keywords.Common.File.Copy(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"ue.css",anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"ue.css");
 //BA.debugLineNum = 242;BA.debugLine="temp = temp.Replace(\"><\",\"> <\")";
parent.mostCurrent._temp = parent.mostCurrent._temp.replace("><","> <");
 //BA.debugLineNum = 243;BA.debugLine="temp = temp.Replace(\"> \",\">\")";
parent.mostCurrent._temp = parent.mostCurrent._temp.replace("> ",">");
 //BA.debugLineNum = 244;BA.debugLine="temp = temp.Replace(\"<\",\" <\")";
parent.mostCurrent._temp = parent.mostCurrent._temp.replace("<"," <");
 //BA.debugLineNum = 245;BA.debugLine="dadire = Codici.RemoveTags(temp)";
parent.mostCurrent._dadire = parent.mostCurrent._codici._removetags /*String*/ (mostCurrent.activityBA,parent.mostCurrent._temp);
 //BA.debugLineNum = 246;BA.debugLine="allegatodaagg = allegato";
parent.mostCurrent._allegatodaagg = parent.mostCurrent._allegato;
 //BA.debugLineNum = 247;BA.debugLine="temp = \"</head><body> <div itemprop=\"\"articleBod";
parent.mostCurrent._temp = "</head><body> <div itemprop=\"articleBody\"> "+parent.mostCurrent._allegato+"</div></body></html>";
 //BA.debugLineNum = 249;BA.debugLine="If dadire.Trim.Replace(\" \", \"\") <> \"\" Or extimg";
if (true) break;

case 38:
//if
this.state = 50;
if ((parent.mostCurrent._dadire.trim().replace(" ","")).equals("") == false || parent._extimg==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 40;
}else {
this.state = 49;
}if (true) break;

case 40:
//C
this.state = 41;
 //BA.debugLineNum = 250;BA.debugLine="AddItem(WebView1Panel)";
_additem(parent.mostCurrent._webview1panel);
 //BA.debugLineNum = 251;BA.debugLine="WebView1.LoadUrl(\"file://\" & File.Combine(File.";
parent.mostCurrent._webview1.LoadUrl("file://"+anywheresoftware.b4a.keywords.Common.File.Combine(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"htmltemp.html"));
 //BA.debugLineNum = 252;BA.debugLine="hofatto = False";
parent._hofatto = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 253;BA.debugLine="Do While hofatto = False";
if (true) break;

case 41:
//do while
this.state = 44;
while (parent._hofatto==anywheresoftware.b4a.keywords.Common.False) {
this.state = 43;
if (true) break;
}
if (true) break;

case 43:
//C
this.state = 41;
 //BA.debugLineNum = 254;BA.debugLine="Wait For (CallSub3(Starter, \"Sleepy\", 100, Me)";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"Sleepy",(Object)(100),visualizza.getObject()));
this.state = 71;
return;
case 71:
//C
this.state = 41;
;
 if (true) break;
;
 //BA.debugLineNum = 257;BA.debugLine="If annulla Then";

case 44:
//if
this.state = 47;
if (parent._annulla) { 
this.state = 46;
}if (true) break;

case 46:
//C
this.state = 47;
 //BA.debugLineNum = 258;BA.debugLine="Activity.Finish";
parent.mostCurrent._activity.Finish();
 //BA.debugLineNum = 259;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 47:
//C
this.state = 50;
;
 if (true) break;

case 49:
//C
this.state = 50;
 //BA.debugLineNum = 262;BA.debugLine="WebView1.Visible = False";
parent.mostCurrent._webview1.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 263;BA.debugLine="WebView1Panel.RemoveView";
parent.mostCurrent._webview1panel.RemoveView();
 if (true) break;

case 50:
//C
this.state = 51;
;
 //BA.debugLineNum = 266;BA.debugLine="PanelLoadingShow(True, \"Adatto il contenuto ...\"";
_panelloadingshow(anywheresoftware.b4a.keywords.Common.True,"Adatto il contenuto ...");
 //BA.debugLineNum = 268;BA.debugLine="allegato = allegato.Replace(\"><\",\"> <\")";
parent.mostCurrent._allegato = parent.mostCurrent._allegato.replace("><","> <");
 //BA.debugLineNum = 269;BA.debugLine="allegato = allegato.Replace(\"> \",\">\")";
parent.mostCurrent._allegato = parent.mostCurrent._allegato.replace("> ",">");
 //BA.debugLineNum = 270;BA.debugLine="allegato = allegato.Replace(\"<\",\" <\")";
parent.mostCurrent._allegato = parent.mostCurrent._allegato.replace("<"," <");
 //BA.debugLineNum = 271;BA.debugLine="allegato = Codici.RemoveTags(allegato)";
parent.mostCurrent._allegato = parent.mostCurrent._codici._removetags /*String*/ (mostCurrent.activityBA,parent.mostCurrent._allegato);
 //BA.debugLineNum = 272;BA.debugLine="allegato = RTrimSpaces(allegato)";
parent.mostCurrent._allegato = _rtrimspaces(parent.mostCurrent._allegato);
 //BA.debugLineNum = 273;BA.debugLine="If allegato.Trim.Replace(\" \", \"\") = \"\" Then";
if (true) break;

case 51:
//if
this.state = 67;
if ((parent.mostCurrent._allegato.trim().replace(" ","")).equals("")) { 
this.state = 53;
}else {
this.state = 59;
}if (true) break;

case 53:
//C
this.state = 54;
 //BA.debugLineNum = 274;BA.debugLine="WebView2.Visible = False";
parent.mostCurrent._webview2.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 275;BA.debugLine="WebView2Panel.RemoveView";
parent.mostCurrent._webview2panel.RemoveView();
 //BA.debugLineNum = 278;BA.debugLine="If dadire.Trim.Replace(\" \", \"\") = \"\" And extimg";
if (true) break;

case 54:
//if
this.state = 57;
if ((parent.mostCurrent._dadire.trim().replace(" ","")).equals("") && parent._extimg==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 56;
}if (true) break;

case 56:
//C
this.state = 57;
 //BA.debugLineNum = 279;BA.debugLine="Main.errortype = \"vuoto\"";
parent.mostCurrent._main._errortype /*String*/  = "vuoto";
 //BA.debugLineNum = 280;BA.debugLine="Activity.Finish";
parent.mostCurrent._activity.Finish();
 //BA.debugLineNum = 281;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 57:
//C
this.state = 67;
;
 if (true) break;

case 59:
//C
this.state = 60;
 //BA.debugLineNum = 284;BA.debugLine="AddItem(WebView2Panel)";
_additem(parent.mostCurrent._webview2panel);
 //BA.debugLineNum = 285;BA.debugLine="WebView2.LoadHtml(temp)";
parent.mostCurrent._webview2.LoadHtml(parent.mostCurrent._temp);
 //BA.debugLineNum = 286;BA.debugLine="hofatto = False";
parent._hofatto = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 287;BA.debugLine="Do While hofatto = False";
if (true) break;

case 60:
//do while
this.state = 63;
while (parent._hofatto==anywheresoftware.b4a.keywords.Common.False) {
this.state = 62;
if (true) break;
}
if (true) break;

case 62:
//C
this.state = 60;
 //BA.debugLineNum = 288;BA.debugLine="Wait For (CallSub3(Starter, \"Sleepy\", 100, Me)";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"Sleepy",(Object)(100),visualizza.getObject()));
this.state = 72;
return;
case 72:
//C
this.state = 60;
;
 if (true) break;
;
 //BA.debugLineNum = 291;BA.debugLine="If annulla Then";

case 63:
//if
this.state = 66;
if (parent._annulla) { 
this.state = 65;
}if (true) break;

case 65:
//C
this.state = 66;
 //BA.debugLineNum = 292;BA.debugLine="Activity.Finish";
parent.mostCurrent._activity.Finish();
 //BA.debugLineNum = 293;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 66:
//C
this.state = 67;
;
 if (true) break;

case 67:
//C
this.state = 70;
;
 //BA.debugLineNum = 297;BA.debugLine="File.WriteString(File.DirInternal, \"htmltemp.htm";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"htmltemp.html",parent.mostCurrent._content+parent.mostCurrent._allegatodaagg);
 //BA.debugLineNum = 298;BA.debugLine="WebBig.LoadUrl(\"file://\" & File.Combine(File.Dir";
parent.mostCurrent._webbig.LoadUrl("file://"+anywheresoftware.b4a.keywords.Common.File.Combine(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"htmltemp.html"));
 //BA.debugLineNum = 300;BA.debugLine="ImpostaPreferiti";
_impostapreferiti();
 if (true) break;

case 69:
//C
this.state = 70;
this.catchState = 0;
 //BA.debugLineNum = 302;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("418677878",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 303;BA.debugLine="Main.errortype = \"generico\"";
parent.mostCurrent._main._errortype /*String*/  = "generico";
 //BA.debugLineNum = 304;BA.debugLine="Activity.Finish";
parent.mostCurrent._activity.Finish();
 if (true) break;
if (true) break;

case 70:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 306;BA.debugLine="End Sub";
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
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 6;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 7;BA.debugLine="Public urlw As String";
_urlw = "";
 //BA.debugLineNum = 8;BA.debugLine="Public title As String";
_title = "";
 //BA.debugLineNum = 9;BA.debugLine="Public indirizzo As String";
_indirizzo = "";
 //BA.debugLineNum = 10;BA.debugLine="End Sub";
return "";
}
public static String  _rtrimspaces(String _s) throws Exception{
int _i = 0;
 //BA.debugLineNum = 352;BA.debugLine="Sub RTrimSpaces(s As String) As String";
 //BA.debugLineNum = 353;BA.debugLine="Dim i As Int";
_i = 0;
 //BA.debugLineNum = 355;BA.debugLine="For i = s.Length - 1 To 0 Step -1";
{
final int step2 = -1;
final int limit2 = (int) (0);
_i = (int) (_s.length()-1) ;
for (;_i >= limit2 ;_i = _i + step2 ) {
 //BA.debugLineNum = 356;BA.debugLine="If s.CharAt(i) <> \" \" Then Exit";
if (_s.charAt(_i)!=BA.ObjectToChar(" ")) { 
if (true) break;};
 }
};
 //BA.debugLineNum = 359;BA.debugLine="Return s.SubString2(0, i + 1)";
if (true) return _s.substring((int) (0),(int) (_i+1));
 //BA.debugLineNum = 360;BA.debugLine="End Sub";
return "";
}
public static anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _scarica(String _link,String _tipo,String _posizione,int _timeout,boolean _cache) throws Exception{
ResumableSub_Scarica rsub = new ResumableSub_Scarica(null,_link,_tipo,_posizione,_timeout,_cache);
rsub.resume(processBA, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_Scarica extends BA.ResumableSub {
public ResumableSub_Scarica(cantone.appmobile.visualizza parent,String _link,String _tipo,String _posizione,int _timeout,boolean _cache) {
this.parent = parent;
this._link = _link;
this._tipo = _tipo;
this._posizione = _posizione;
this._timeout = _timeout;
this._cache = _cache;
}
cantone.appmobile.visualizza parent;
String _link;
String _tipo;
String _posizione;
int _timeout;
boolean _cache;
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
 //BA.debugLineNum = 558;BA.debugLine="Dim dd As DownloadDataMio";
_dd = new cantone.appmobile.starter._downloaddatamio();
 //BA.debugLineNum = 559;BA.debugLine="dd.link = link";
_dd.link /*String*/  = _link;
 //BA.debugLineNum = 560;BA.debugLine="dd.tipo = tipo";
_dd.tipo /*String*/  = _tipo;
 //BA.debugLineNum = 561;BA.debugLine="dd.posizione = posizione";
_dd.posizione /*String*/  = _posizione;
 //BA.debugLineNum = 562;BA.debugLine="dd.timeout = timeout";
_dd.timeout /*int*/  = _timeout;
 //BA.debugLineNum = 563;BA.debugLine="dd.cache = cache";
_dd.cache /*boolean*/  = _cache;
 //BA.debugLineNum = 564;BA.debugLine="dd.attivita = Me";
_dd.attivita /*Object*/  = visualizza.getObject();
 //BA.debugLineNum = 565;BA.debugLine="dd.attivitaname = \"Visualizza\"";
_dd.attivitaname /*String*/  = "Visualizza";
 //BA.debugLineNum = 567;BA.debugLine="Wait For (CallSub2(Starter, \"Scarica\", dd)) Compl";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew2(processBA,(Object)(parent.mostCurrent._starter.getObject()),"Scarica",(Object)(_dd)));
this.state = 1;
return;
case 1:
//C
this.state = -1;
_value = (String) result[0];
;
 //BA.debugLineNum = 568;BA.debugLine="Return Value";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(_value));return;};
 //BA.debugLineNum = 569;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _scaricaimmagine(String _imagepath) throws Exception{
ResumableSub_ScaricaImmagine rsub = new ResumableSub_ScaricaImmagine(null,_imagepath);
rsub.resume(processBA, null);
}
public static class ResumableSub_ScaricaImmagine extends BA.ResumableSub {
public ResumableSub_ScaricaImmagine(cantone.appmobile.visualizza parent,String _imagepath) {
this.parent = parent;
this._imagepath = _imagepath;
}
cantone.appmobile.visualizza parent;
String _imagepath;
String _result = "";

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 363;BA.debugLine="Loading.Visible = True";
parent.mostCurrent._loading.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 365;BA.debugLine="Wait For(Scarica(imagepath, \"file\", \"immaginecach";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica(_imagepath,"file","immaginecache",(int) (0),anywheresoftware.b4a.keywords.Common.True));
this.state = 7;
return;
case 7:
//C
this.state = 1;
_result = (String) result[0];
;
 //BA.debugLineNum = 366;BA.debugLine="If Result <> \"\" Then";
if (true) break;

case 1:
//if
this.state = 6;
if ((_result).equals("") == false) { 
this.state = 3;
}else {
this.state = 5;
}if (true) break;

case 3:
//C
this.state = 6;
 //BA.debugLineNum = 367;BA.debugLine="AdattaImmagine(File.DirInternalCache, \"immaginec";
_adattaimmagine(anywheresoftware.b4a.keywords.Common.File.getDirInternalCache(),"immaginecache");
 if (true) break;

case 5:
//C
this.state = 6;
 //BA.debugLineNum = 369;BA.debugLine="Log(\"Errore Caricamento Immagine!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("418939911","Errore Caricamento Immagine!",0);
 if (true) break;

case 6:
//C
this.state = -1;
;
 //BA.debugLineNum = 372;BA.debugLine="Loading.Visible = False";
parent.mostCurrent._loading.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 373;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static String  _sceglilettore(String _urli) throws Exception{
anywheresoftware.b4a.objects.IntentWrapper _i = null;
anywheresoftware.b4a.phone.Phone.PhoneIntents _p = null;
 //BA.debugLineNum = 452;BA.debugLine="Sub ScegliLettore(urli As String)";
 //BA.debugLineNum = 453;BA.debugLine="If urli.Contains(\".pdf\") Then";
if (_urli.contains(".pdf")) { 
 //BA.debugLineNum = 454;BA.debugLine="Try";
try { //BA.debugLineNum = 455;BA.debugLine="Dim i As Intent";
_i = new anywheresoftware.b4a.objects.IntentWrapper();
 //BA.debugLineNum = 456;BA.debugLine="i.Initialize(i.ACTION_VIEW, urli)";
_i.Initialize(_i.ACTION_VIEW,_urli);
 //BA.debugLineNum = 457;BA.debugLine="i.SetType(\"application/pdf\")";
_i.SetType("application/pdf");
 //BA.debugLineNum = 458;BA.debugLine="StartActivity(i)";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_i.getObject()));
 //BA.debugLineNum = 459;BA.debugLine="Return";
if (true) return "";
 } 
       catch (Exception e9) {
			processBA.setLastException(e9); //BA.debugLineNum = 461;BA.debugLine="Log(\"Tentativo di apertura \" & urli & \" fallito";
anywheresoftware.b4a.keywords.Common.LogImpl("419464201","Tentativo di apertura "+_urli+" fallito! (PDF) Provo col Secondo metodo",0);
 //BA.debugLineNum = 462;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("419464202",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 };
 };
 //BA.debugLineNum = 466;BA.debugLine="Try";
try { //BA.debugLineNum = 467;BA.debugLine="Dim p As PhoneIntents";
_p = new anywheresoftware.b4a.phone.Phone.PhoneIntents();
 //BA.debugLineNum = 468;BA.debugLine="StartActivity(p.OpenBrowser(urli))";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_p.OpenBrowser(_urli)));
 } 
       catch (Exception e17) {
			processBA.setLastException(e17); //BA.debugLineNum = 470;BA.debugLine="Log(\"Tutti i tentativi di apertira di \" & urli &";
anywheresoftware.b4a.keywords.Common.LogImpl("419464210","Tutti i tentativi di apertira di "+_urli+" falliti!",0);
 //BA.debugLineNum = 471;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("419464211",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 };
 //BA.debugLineNum = 473;BA.debugLine="End Sub";
return "";
}
public static boolean  _webbig_overrideurl(String _url3) throws Exception{
 //BA.debugLineNum = 447;BA.debugLine="Sub WebBig_OverrideUrl (url3 As String) As Boolean";
 //BA.debugLineNum = 448;BA.debugLine="ScegliLettore(url3)";
_sceglilettore(_url3);
 //BA.debugLineNum = 449;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 450;BA.debugLine="End Sub";
return false;
}
public static boolean  _webview1_overrideurl(String _url1) throws Exception{
 //BA.debugLineNum = 439;BA.debugLine="Sub WebView1_OverrideUrl (url1 As String) As Boole";
 //BA.debugLineNum = 440;BA.debugLine="ScegliLettore(url1)";
_sceglilettore(_url1);
 //BA.debugLineNum = 441;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 442;BA.debugLine="End Sub";
return false;
}
public static void  _webview1_pagefinished(String _url) throws Exception{
ResumableSub_WebView1_PageFinished rsub = new ResumableSub_WebView1_PageFinished(null,_url);
rsub.resume(processBA, null);
}
public static class ResumableSub_WebView1_PageFinished extends BA.ResumableSub {
public ResumableSub_WebView1_PageFinished(cantone.appmobile.visualizza parent,String _url) {
this.parent = parent;
this._url = _url;
}
cantone.appmobile.visualizza parent;
String _url;
anywheresoftware.b4a.objects.PanelWrapper _boh1 = null;
anywheresoftware.b4a.objects.PanelWrapper _boh2 = null;
int _altezza = 0;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 309;BA.debugLine="If annulla Then";
if (true) break;

case 1:
//if
this.state = 4;
if (parent._annulla) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 310;BA.debugLine="hofatto = True";
parent._hofatto = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 311;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 4:
//C
this.state = -1;
;
 //BA.debugLineNum = 314;BA.debugLine="WebViewExtras.Initialize(WebView1)";
parent.mostCurrent._webviewextras.Initialize((android.webkit.WebView)(parent.mostCurrent._webview1.getObject()));
 //BA.debugLineNum = 315;BA.debugLine="Sleep(100)";
anywheresoftware.b4a.keywords.Common.Sleep(mostCurrent.activityBA,this,(int) (100));
this.state = 5;
return;
case 5:
//C
this.state = -1;
;
 //BA.debugLineNum = 317;BA.debugLine="Dim boh1 As Panel = WebView1.Parent";
_boh1 = new anywheresoftware.b4a.objects.PanelWrapper();
_boh1.setObject((android.view.ViewGroup)(parent.mostCurrent._webview1.getParent()));
 //BA.debugLineNum = 318;BA.debugLine="Dim boh2 As Panel = boh1.Parent";
_boh2 = new anywheresoftware.b4a.objects.PanelWrapper();
_boh2.setObject((android.view.ViewGroup)(_boh1.getParent()));
 //BA.debugLineNum = 320;BA.debugLine="Dim altezza As Int = (WebViewExtras.GetContentHei";
_altezza = (int) ((parent.mostCurrent._webviewextras.GetContentHeight()*parent.mostCurrent._webviewextras.GetScale())+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (18)));
 //BA.debugLineNum = 321;BA.debugLine="Log(\"Altezza WebView1 \" & altezza)";
anywheresoftware.b4a.keywords.Common.LogImpl("418743309","Altezza WebView1 "+BA.NumberToString(_altezza),0);
 //BA.debugLineNum = 322;BA.debugLine="boh2.Height = altezza";
_boh2.setHeight(_altezza);
 //BA.debugLineNum = 323;BA.debugLine="boh1.height = altezza";
_boh1.setHeight(_altezza);
 //BA.debugLineNum = 324;BA.debugLine="WebView1.Height = altezza";
parent.mostCurrent._webview1.setHeight(_altezza);
 //BA.debugLineNum = 325;BA.debugLine="CLV.ResizeItem(CLV.Size - 1, boh2.Height + 24dip)";
parent.mostCurrent._clv._resizeitem((int) (parent.mostCurrent._clv._getsize()-1),(int) (_boh2.getHeight()+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (24))));
 //BA.debugLineNum = 327;BA.debugLine="hofatto = True";
parent._hofatto = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 328;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static boolean  _webview2_overrideurl(String _url2) throws Exception{
 //BA.debugLineNum = 443;BA.debugLine="Sub WebView2_OverrideUrl (url2 As String) As Boole";
 //BA.debugLineNum = 444;BA.debugLine="ScegliLettore(url2)";
_sceglilettore(_url2);
 //BA.debugLineNum = 445;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 446;BA.debugLine="End Sub";
return false;
}
public static void  _webview2_pagefinished(String _url) throws Exception{
ResumableSub_WebView2_PageFinished rsub = new ResumableSub_WebView2_PageFinished(null,_url);
rsub.resume(processBA, null);
}
public static class ResumableSub_WebView2_PageFinished extends BA.ResumableSub {
public ResumableSub_WebView2_PageFinished(cantone.appmobile.visualizza parent,String _url) {
this.parent = parent;
this._url = _url;
}
cantone.appmobile.visualizza parent;
String _url;
anywheresoftware.b4a.objects.PanelWrapper _boh1 = null;
anywheresoftware.b4a.objects.PanelWrapper _boh2 = null;
int _altezza = 0;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 331;BA.debugLine="If annulla Then";
if (true) break;

case 1:
//if
this.state = 4;
if (parent._annulla) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 332;BA.debugLine="hofatto = True";
parent._hofatto = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 333;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 4:
//C
this.state = -1;
;
 //BA.debugLineNum = 336;BA.debugLine="WebViewExtras2.Initialize(WebView2)";
parent.mostCurrent._webviewextras2.Initialize((android.webkit.WebView)(parent.mostCurrent._webview2.getObject()));
 //BA.debugLineNum = 337;BA.debugLine="Sleep(100)";
anywheresoftware.b4a.keywords.Common.Sleep(mostCurrent.activityBA,this,(int) (100));
this.state = 5;
return;
case 5:
//C
this.state = -1;
;
 //BA.debugLineNum = 339;BA.debugLine="Dim boh1 As Panel = WebView2.Parent";
_boh1 = new anywheresoftware.b4a.objects.PanelWrapper();
_boh1.setObject((android.view.ViewGroup)(parent.mostCurrent._webview2.getParent()));
 //BA.debugLineNum = 340;BA.debugLine="Dim boh2 As Panel = boh1.Parent";
_boh2 = new anywheresoftware.b4a.objects.PanelWrapper();
_boh2.setObject((android.view.ViewGroup)(_boh1.getParent()));
 //BA.debugLineNum = 342;BA.debugLine="Dim altezza As Int = WebViewExtras2.GetContentHei";
_altezza = (int) (parent.mostCurrent._webviewextras2.GetContentHeight()*parent.mostCurrent._webviewextras2.GetScale()+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (18)));
 //BA.debugLineNum = 343;BA.debugLine="Log(\"Altezza WebView2 \" & altezza)";
anywheresoftware.b4a.keywords.Common.LogImpl("418808845","Altezza WebView2 "+BA.NumberToString(_altezza),0);
 //BA.debugLineNum = 344;BA.debugLine="boh2.Height = altezza";
_boh2.setHeight(_altezza);
 //BA.debugLineNum = 345;BA.debugLine="boh1.height = altezza";
_boh1.setHeight(_altezza);
 //BA.debugLineNum = 346;BA.debugLine="WebView2.Height = altezza";
parent.mostCurrent._webview2.setHeight(_altezza);
 //BA.debugLineNum = 347;BA.debugLine="CLV.ResizeItem(CLV.Size - 1, boh2.Height + 24dip)";
parent.mostCurrent._clv._resizeitem((int) (parent.mostCurrent._clv._getsize()-1),(int) (_boh2.getHeight()+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (24))));
 //BA.debugLineNum = 349;BA.debugLine="hofatto = True";
parent._hofatto = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 350;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
}
