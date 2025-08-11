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

public class main extends androidx.appcompat.app.AppCompatActivity implements B4AActivity{
	public static main mostCurrent;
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
			processBA = new BA(this.getApplicationContext(), null, null, "cantone.appmobile", "cantone.appmobile.main");
			processBA.loadHtSubs(this.getClass());
	        float deviceScale = getApplicationContext().getResources().getDisplayMetrics().density;
	        BALayout.setDeviceScale(deviceScale);
            
		}
		else if (previousOne != null) {
			Activity p = previousOne.get();
			if (p != null && p != this) {
                BA.LogInfo("Killing previous instance (main).");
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
		activityBA = new BA(this, layout, processBA, "cantone.appmobile", "cantone.appmobile.main");
        
        processBA.sharedProcessBA.activityBA = new java.lang.ref.WeakReference<BA>(activityBA);
        anywheresoftware.b4a.objects.ViewWrapper.lastId = 0;
        _activity = new ActivityWrapper(activityBA, "activity");
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        if (BA.isShellModeRuntimeCheck(processBA)) {
			if (isFirst)
				processBA.raiseEvent2(null, true, "SHELL", false);
			processBA.raiseEvent2(null, true, "CREATE", true, "cantone.appmobile.main", processBA, activityBA, _activity, anywheresoftware.b4a.keywords.Common.Density, mostCurrent);
			_activity.reinitializeForShell(activityBA, "activity");
		}
        initializeProcessGlobals();		
        initializeGlobals();
        
        BA.LogInfo("** Activity (main) Create, isFirst = " + isFirst + " **");
        processBA.raiseEvent2(null, true, "activity_create", false, isFirst);
		isFirst = false;
		if (this != mostCurrent)
			return;
        processBA.setActivityPaused(false);
        BA.LogInfo("** Activity (main) Resume **");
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
		return main.class;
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
        BA.LogInfo("** Activity (main) Pause, UserClosed = " + activityBA.activity.isFinishing() + " **");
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
            main mc = mostCurrent;
			if (mc == null || mc != activity.get())
				return;
			processBA.setActivityPaused(false);
            BA.LogInfo("** Activity (main) Resume **");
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
public static String _veryurl = "";
public static anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public static anywheresoftware.b4a.objects.RuntimePermissions _rp = null;
public static anywheresoftware.b4a.objects.Timer _loadtimer = null;
public static int _page = 0;
public static boolean _finecircolari = false;
public static boolean _alreadychecking = false;
public static String _errortype = "";
public static anywheresoftware.b4a.objects.Timer _slidetimer = null;
public static String _mode = "";
public b4a.example3.customlistview _currentclv = null;
public de.amberhome.objects.SnackbarWrapper _snack = null;
public de.amberhome.objects.BottomNavigationViewWrapper _dsbottomnavigationview1 = null;
public de.amberhome.objects.NavigationDrawerWrapper _navdrawer = null;
public de.amberhome.objects.appcompat.ACToolbarLightWrapper _toolbar = null;
public de.amberhome.objects.BottomNavigationViewWrapper _sceglielementi = null;
public static boolean _avviata = false;
public anywheresoftware.b4a.objects.PanelWrapper _timmypanel = null;
public static boolean _finishload = false;
public static String _latestdialog = "";
public anywheresoftware.b4a.object.XmlLayoutBuilder _xml = null;
public anywheresoftware.b4a.objects.PanelWrapper _paneldefault = null;
public cantone.appmobile.imageslider _slideshow = null;
public b4a.example3.customlistview _clvd = null;
public anywheresoftware.b4a.objects.PanelWrapper _panelload = null;
public anywheresoftware.b4a.objects.PanelWrapper _panelother = null;
public static boolean _got = false;
public static int _numeroselezionato = 0;
public static String _recentview = "";
public anywheresoftware.b4a.objects.PanelWrapper _panelmenu = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ultimoavviso = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _ultimecircolari = null;
public anywheresoftware.b4a.objects.LabelWrapper _noticetitle = null;
public anywheresoftware.b4a.objects.LabelWrapper _noticedescription = null;
public anywheresoftware.b4a.objects.PanelWrapper _panelnotice = null;
public cantone.appmobile.clvswipe _swipehome = null;
public anywheresoftware.b4a.objects.ProgressBarWrapper _progressbarhome = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblpulltorefreshhome = null;
public static boolean _reloadinfos = false;
public anywheresoftware.b4a.objects.LabelWrapper _readmorenotice = null;
public static int _panelnothingheight = 0;
public anywheresoftware.b4a.objects.collections.List _indirizzi = null;
public static String _url = "";
public static boolean _notop = false;
public b4a.example3.customlistview _clv1 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbltitle = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblaction1 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblaction2 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbldate = null;
public static int _selected = 0;
public static boolean _reloadmode = false;
public anywheresoftware.b4a.objects.B4XViewWrapper _lblpulltorefresh = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _progressbar1 = null;
public cantone.appmobile.clvswipe _swipe = null;
public static int _numeroselezionato2 = 0;
public static int _numeroarticoliperpage = 0;
public static int _pagenotizia = 0;
public static boolean _scrollato = false;
public static int _scrollaa = 0;
public anywheresoftware.b4a.objects.LabelWrapper _lbldescrizione = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbldescrizionemore = null;
public b4a.example3.customlistview _clv2 = null;
public anywheresoftware.b4a.objects.PanelWrapper _nofav = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbltitlefav = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblaction1fav = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblaction2fav = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbldatefav = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblnumfav = null;
public anywheresoftware.b4a.objects.collections.List _preferiti = null;
public static boolean _reloadfav = false;
public anywheresoftware.b4a.objects.LabelWrapper _lbldescrizionefav = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbldescrizionemorefav = null;
public anywheresoftware.b4a.objects.PanelWrapper _tutorialpanel = null;
public b4a.example3.customlistview _clv3 = null;
public anywheresoftware.b4a.objects.PanelWrapper _resetpanel = null;
public anywheresoftware.b4a.objects.PanelWrapper _functionspanel = null;
public anywheresoftware.b4a.objects.PanelWrapper _updatepanel = null;
public anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper _checkseen = null;
public static boolean _loadset = false;
public anywheresoftware.b4a.objects.LabelWrapper _labelversion = null;
public anywheresoftware.b4a.objects.PanelWrapper _panelinfosettings = null;
public anywheresoftware.b4a.objects.SeekBarWrapper _determinetime = null;
public anywheresoftware.b4a.objects.LabelWrapper _determinetimetext = null;
public anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper _checkcircolari = null;
public anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper _checknotice = null;
public anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper _checkonlywifi = null;
public anywheresoftware.b4a.objects.PanelWrapper _stylepanel = null;
public anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper _checksavefav = null;
public anywheresoftware.b4a.objects.ButtonWrapper _classicstyle = null;
public anywheresoftware.b4a.objects.ButtonWrapper _newstyle = null;
public anywheresoftware.b4a.objects.PanelWrapper _attivitapanel = null;
public anywheresoftware.b4a.objects.ButtonWrapper _buttonacthome = null;
public anywheresoftware.b4a.objects.ButtonWrapper _buttonactnotizie = null;
public anywheresoftware.b4a.objects.ButtonWrapper _buttonactorario = null;
public anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper _checkeventi = null;
public anywheresoftware.b4a.objects.SwitchWrapper _checknotifiche = null;
public anywheresoftware.b4a.objects.LabelWrapper _recentcirc1 = null;
public anywheresoftware.b4a.objects.LabelWrapper _recentcirc2 = null;
public anywheresoftware.b4a.objects.LabelWrapper _recentcirc3 = null;
public anywheresoftware.b4a.objects.collections.List _recentcirc = null;
public anywheresoftware.b4a.objects.PanelWrapper _circolaripanel = null;
public cantone.appmobile.searchview _searchview1 = null;
public anywheresoftware.b4a.objects.IME _ime = null;
public static String _latestsearchrem = "";
public anywheresoftware.b4a.objects.ButtonWrapper _searchcircolari = null;
public anywheresoftware.b4a.objects.ButtonWrapper _searchnotizie = null;
public b4a.example3.customlistview _clv4 = null;
public anywheresoftware.b4a.objects.PanelWrapper _contactspanel = null;
public b4a.example3.customlistview _linkscroll = null;
public anywheresoftware.b4a.objects.LabelWrapper _linkname = null;
public anywheresoftware.b4a.objects.PanelWrapper _panelweb = null;
public anywheresoftware.b4a.objects.ButtonWrapper _website = null;
public anywheresoftware.b4a.objects.collections.List _linklist = null;
public anywheresoftware.b4a.objects.PanelWrapper _phonepanel = null;
public anywheresoftware.b4a.objects.PanelWrapper _contactmepanel = null;
public anywheresoftware.b4a.objects.PanelWrapper _schoolinfopanel = null;
public anywheresoftware.b4a.objects.LabelWrapper _schoolinfo = null;
public anywheresoftware.b4a.objects.LabelWrapper _medescription = null;
public anywheresoftware.b4a.objects.PanelWrapper _panelaboutme = null;
public b4a.example3.customlistview _clv5 = null;
public anywheresoftware.b4a.objects.PanelWrapper _docentipanel = null;
public anywheresoftware.b4a.objects.LabelWrapper _docentelabel = null;
public anywheresoftware.b4a.objects.LabelWrapper _giornolabel = null;
public anywheresoftware.b4a.objects.LabelWrapper _ora1 = null;
public anywheresoftware.b4a.objects.LabelWrapper _ora2 = null;
public anywheresoftware.b4a.objects.LabelWrapper _ora3 = null;
public anywheresoftware.b4a.objects.LabelWrapper _ora4 = null;
public anywheresoftware.b4a.objects.LabelWrapper _ora5 = null;
public anywheresoftware.b4a.objects.LabelWrapper _ora6 = null;
public anywheresoftware.b4a.objects.ImageViewWrapper _imagelibero = null;
public de.amberhome.objects.FloatlabelEditTextWrapper _nomeutente = null;
public anywheresoftware.b4a.objects.PanelWrapper _panelnothing = null;
public b4a.example3.customlistview _panelnothing2 = null;
public anywheresoftware.b4a.objects.LabelWrapper _usertext = null;
public anywheresoftware.b4a.objects.LabelWrapper _usercontrol = null;
public static boolean _primavolta = false;
public anywheresoftware.b4a.objects.ButtonWrapper _saveuser = null;
public anywheresoftware.b4a.objects.ProgressBarWrapper _loadeventprogress = null;
public anywheresoftware.b4a.objects.PanelWrapper _panelrecentevents = null;
public de.amberhome.viewpager.AHViewPager _panelrecentevents2 = null;
public de.amberhome.viewpager.AHPageContainer _pc = null;
public anywheresoftware.b4a.objects.collections.List _listaeventi = null;
public anywheresoftware.b4a.objects.LabelWrapper _dataevento = null;
public anywheresoftware.b4a.objects.LabelWrapper _titoloevento = null;
public anywheresoftware.b4a.objects.LabelWrapper _descrizioneevento = null;
public anywheresoftware.b4a.objects.LabelWrapper _numeroevento = null;
public de.amberhome.objects.TabLayoutWrapper _eventtabs = null;
public anywheresoftware.b4a.objects.LabelWrapper _readmoreevent = null;
public static boolean _reloadevents = false;
public anywheresoftware.b4a.objects.LabelWrapper _luogoevento = null;
public anywheresoftware.b4a.objects.LabelWrapper _iconaevento = null;
public anywheresoftware.b4a.objects.ButtonWrapper _unobutton = null;
public anywheresoftware.b4a.objects.ButtonWrapper _duebutton = null;
public anywheresoftware.b4a.objects.ButtonWrapper _trebutton = null;
public anywheresoftware.b4a.objects.LabelWrapper _unolabel = null;
public anywheresoftware.b4a.objects.LabelWrapper _duelabel = null;
public anywheresoftware.b4a.objects.LabelWrapper _trelabel = null;
public b4a.example3.customlistview _listicons = null;
public anywheresoftware.b4a.objects.LabelWrapper _unoedit2 = null;
public anywheresoftware.b4a.objects.LabelWrapper _unoedit3 = null;
public anywheresoftware.b4a.objects.LabelWrapper _dueedit2 = null;
public anywheresoftware.b4a.objects.LabelWrapper _dueedit3 = null;
public anywheresoftware.b4a.objects.LabelWrapper _treedit2 = null;
public anywheresoftware.b4a.objects.LabelWrapper _treedit3 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblavviso = null;
public anywheresoftware.b4a.objects.ImageViewWrapper _imageavviso = null;
public anywheresoftware.b4a.objects.ProgressBarWrapper _progressbaravviso = null;
public anywheresoftware.b4a.objects.PanelWrapper _panelavvisoload = null;
public anywheresoftware.b4a.objects.WebViewWrapper _immaginezoom = null;
public cantone.appmobile.starter _starter = null;
public cantone.appmobile.changelog _changelog = null;
public cantone.appmobile.codici _codici = null;
public cantone.appmobile.httputils2service _httputils2service = null;
public cantone.appmobile.mostracondizioni _mostracondizioni = null;
public cantone.appmobile.notifiche_cantone _notifiche_cantone = null;
public cantone.appmobile.visualizza _visualizza = null;

public static boolean isAnyActivityVisible() {
    boolean vis = false;
vis = vis | (main.mostCurrent != null);
vis = vis | (mostracondizioni.mostCurrent != null);
vis = vis | (visualizza.mostCurrent != null);
return vis;}
public static String  _actionbutton_click() throws Exception{
anywheresoftware.b4a.objects.ButtonWrapper _boh = null;
 //BA.debugLineNum = 2844;BA.debugLine="Sub ActionButton_Click";
 //BA.debugLineNum = 2845;BA.debugLine="Dim boh As Button = Sender";
_boh = new anywheresoftware.b4a.objects.ButtonWrapper();
_boh.setObject((android.widget.Button)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA)));
 //BA.debugLineNum = 2847;BA.debugLine="If boh.Text = Chr(0xE148) Then";
if ((_boh.getText()).equals(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xe148))))) { 
 //BA.debugLineNum = 2848;BA.debugLine="EditActions_Click";
_editactions_click();
 //BA.debugLineNum = 2849;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 2852;BA.debugLine="gotoAction(boh.Tag)";
_gotoaction(BA.ObjectToString(_boh.getTag()));
 //BA.debugLineNum = 2853;BA.debugLine="End Sub";
return "";
}
public static String  _actionbutton_longclick() throws Exception{
 //BA.debugLineNum = 2866;BA.debugLine="Sub ActionButton_LongClick";
 //BA.debugLineNum = 2867;BA.debugLine="EditActions_Click";
_editactions_click();
 //BA.debugLineNum = 2868;BA.debugLine="End Sub";
return "";
}
public static String  _actionlabel_click() throws Exception{
anywheresoftware.b4a.objects.LabelWrapper _boh = null;
 //BA.debugLineNum = 2855;BA.debugLine="Sub ActionLabel_Click";
 //BA.debugLineNum = 2856;BA.debugLine="Dim boh As Label = Sender";
_boh = new anywheresoftware.b4a.objects.LabelWrapper();
_boh.setObject((android.widget.TextView)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA)));
 //BA.debugLineNum = 2858;BA.debugLine="If boh.Text = \"Aggiungi\" Then";
if ((_boh.getText()).equals("Aggiungi")) { 
 //BA.debugLineNum = 2859;BA.debugLine="EditActions_Click";
_editactions_click();
 //BA.debugLineNum = 2860;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 2863;BA.debugLine="gotoAction(boh.Tag)";
_gotoaction(BA.ObjectToString(_boh.getTag()));
 //BA.debugLineNum = 2864;BA.debugLine="End Sub";
return "";
}
public static String  _actionlabel_longclick() throws Exception{
 //BA.debugLineNum = 2870;BA.debugLine="Sub ActionLabel_LongClick";
 //BA.debugLineNum = 2871;BA.debugLine="EditActions_Click";
_editactions_click();
 //BA.debugLineNum = 2872;BA.debugLine="End Sub";
return "";
}
public static void  _activity_create(boolean _firsttime) throws Exception{
ResumableSub_Activity_Create rsub = new ResumableSub_Activity_Create(null,_firsttime);
rsub.resume(processBA, null);
}
public static class ResumableSub_Activity_Create extends BA.ResumableSub {
public ResumableSub_Activity_Create(cantone.appmobile.main parent,boolean _firsttime) {
this.parent = parent;
this._firsttime = _firsttime;
}
cantone.appmobile.main parent;
boolean _firsttime;
String _latestaction = "";
anywheresoftware.b4a.objects.B4XViewWrapper _pulltorefreshpanel = null;
String _changelogmsg = "";
String _startaction = "";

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
 //BA.debugLineNum = 227;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 98;
this.catchState = 97;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 4;
this.catchState = 97;
 //BA.debugLineNum = 228;BA.debugLine="finishload = False";
parent._finishload = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 231;BA.debugLine="ime.Initialize(\"ime\")";
parent.mostCurrent._ime.Initialize("ime");
 //BA.debugLineNum = 232;BA.debugLine="ime.AddHeightChangedEvent";
parent.mostCurrent._ime.AddHeightChangedEvent(mostCurrent.activityBA);
 //BA.debugLineNum = 234;BA.debugLine="mode = Codici.ReadCustomSettings(\"settings\", \"st";
parent.mostCurrent._mode = parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","style");
 //BA.debugLineNum = 236;BA.debugLine="If mode = \"classic\" Then NavDrawer.Initialize2(\"";
if (true) break;

case 4:
//if
this.state = 9;
if ((parent.mostCurrent._mode).equals("classic")) { 
this.state = 6;
;}if (true) break;

case 6:
//C
this.state = 9;
parent.mostCurrent._navdrawer.Initialize2(mostCurrent.activityBA,"NavDrawer",(anywheresoftware.b4a.objects.PanelWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.PanelWrapper(), (android.view.ViewGroup)(parent.mostCurrent._activity.getParent())),parent.mostCurrent._navdrawer.getDefaultDrawerWidth(),parent.mostCurrent._navdrawer.GRAVITY_START);
if (true) break;

case 9:
//C
this.state = 10;
;
 //BA.debugLineNum = 238;BA.debugLine="Activity.LoadLayout(\"Menu\")";
parent.mostCurrent._activity.LoadLayout("Menu",mostCurrent.activityBA);
 //BA.debugLineNum = 239;BA.debugLine="Codici.SetStatusBarColor(Colors.White, Activity)";
parent.mostCurrent._codici._setstatusbarcolor /*String*/ (mostCurrent.activityBA,anywheresoftware.b4a.keywords.Common.Colors.White,parent.mostCurrent._activity);
 //BA.debugLineNum = 242;BA.debugLine="If Codici.CheckRequisiti = False Then";
if (true) break;

case 10:
//if
this.state = 19;
if (parent.mostCurrent._codici._checkrequisiti /*boolean*/ (mostCurrent.activityBA)==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 12;
}if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 243;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"lchan";
if (true) break;

case 13:
//if
this.state = 18;
if ((double)(Double.parseDouble(parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","lchange")))<anywheresoftware.b4a.keywords.Common.Application.getVersionCode()) { 
this.state = 15;
;}if (true) break;

case 15:
//C
this.state = 18;
anywheresoftware.b4a.keywords.Common.Msgbox(BA.ObjectToCharSequence(parent.mostCurrent._changelog._getchanges /*String*/ (mostCurrent.activityBA,(int)(Double.parseDouble(parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","lchange"))))),BA.ObjectToCharSequence("Ecco cosa è cambiato negli ultimi Aggiornamenti"),mostCurrent.activityBA);
if (true) break;

case 18:
//C
this.state = 19;
;
 //BA.debugLineNum = 244;BA.debugLine="DeleteFolderRecursive(File.DirInternal)";
_deletefolderrecursive(anywheresoftware.b4a.keywords.Common.File.getDirInternal());
 //BA.debugLineNum = 245;BA.debugLine="Msgbox(\"Per poter applicare alcuni cambiamenti";
anywheresoftware.b4a.keywords.Common.Msgbox(BA.ObjectToCharSequence("Per poter applicare alcuni cambiamenti e' necessario ripristinare Cantone App Mobile. Clicca su OK per proseguire."+anywheresoftware.b4a.keywords.Common.CRLF+"(Dopo dovrai riaprire l'Applicazione)"),BA.ObjectToCharSequence("Reset"),mostCurrent.activityBA);
 //BA.debugLineNum = 246;BA.debugLine="Activity.Finish";
parent.mostCurrent._activity.Finish();
 //BA.debugLineNum = 247;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 19:
//C
this.state = 20;
;
 //BA.debugLineNum = 250;BA.debugLine="avviata = True";
parent._avviata = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 252;BA.debugLine="If mode = \"classic\" Then";
if (true) break;

case 20:
//if
this.state = 25;
if ((parent.mostCurrent._mode).equals("classic")) { 
this.state = 22;
}else {
this.state = 24;
}if (true) break;

case 22:
//C
this.state = 25;
 //BA.debugLineNum = 253;BA.debugLine="DSBottomNavigationView1.RemoveView";
parent.mostCurrent._dsbottomnavigationview1.RemoveView();
 if (true) break;

case 24:
//C
this.state = 25;
 //BA.debugLineNum = 255;BA.debugLine="PanelOther.Height = PanelOther.Height - DSBotto";
parent.mostCurrent._panelother.setHeight((int) (parent.mostCurrent._panelother.getHeight()-parent.mostCurrent._dsbottomnavigationview1.getHeight()));
 //BA.debugLineNum = 256;BA.debugLine="PanelLoad.Height = PanelLoad.Height - DSBottomN";
parent.mostCurrent._panelload.setHeight((int) (parent.mostCurrent._panelload.getHeight()-parent.mostCurrent._dsbottomnavigationview1.getHeight()));
 //BA.debugLineNum = 257;BA.debugLine="PanelDefault.Height = PanelDefault.Height - DSB";
parent.mostCurrent._paneldefault.setHeight((int) (parent.mostCurrent._paneldefault.getHeight()-parent.mostCurrent._dsbottomnavigationview1.getHeight()));
 //BA.debugLineNum = 258;BA.debugLine="CLVD.Base_Resize(PanelDefault.Width,PanelDefaul";
parent.mostCurrent._clvd._base_resize(parent.mostCurrent._paneldefault.getWidth(),parent.mostCurrent._paneldefault.getHeight());
 //BA.debugLineNum = 259;BA.debugLine="CLV1.Base_Resize(PanelLoad.Width,CLV1.AsView.He";
parent.mostCurrent._clv1._base_resize(parent.mostCurrent._panelload.getWidth(),parent.mostCurrent._clv1._asview().getHeight()-parent.mostCurrent._dsbottomnavigationview1.getHeight());
 if (true) break;

case 25:
//C
this.state = 26;
;
 //BA.debugLineNum = 263;BA.debugLine="DSBottomNavigationView1.Menu.Add2(1, 1, \"Home\",";
parent.mostCurrent._dsbottomnavigationview1.getMenu().Add2((int) (1),(int) (1),BA.ObjectToCharSequence("Home"),parent.mostCurrent._xml.GetDrawable("ic_home_black_24dp")).setChecked(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 264;BA.debugLine="DSBottomNavigationView1.Menu.Add2(2, 2, \"News\",x";
parent.mostCurrent._dsbottomnavigationview1.getMenu().Add2((int) (2),(int) (2),BA.ObjectToCharSequence("News"),parent.mostCurrent._xml.GetDrawable("baseline_school_black_24"));
 //BA.debugLineNum = 265;BA.debugLine="DSBottomNavigationView1.Menu.Add2(3, 3, \"Ricerca";
parent.mostCurrent._dsbottomnavigationview1.getMenu().Add2((int) (3),(int) (3),BA.ObjectToCharSequence("Ricerca"),parent.mostCurrent._xml.GetDrawable("baseline_search_black_24"));
 //BA.debugLineNum = 266;BA.debugLine="DSBottomNavigationView1.Menu.Add2(4, 4, \"Preferi";
parent.mostCurrent._dsbottomnavigationview1.getMenu().Add2((int) (4),(int) (4),BA.ObjectToCharSequence("Preferiti"),parent.mostCurrent._xml.GetDrawable("ic_bookmark_black_24dp"));
 //BA.debugLineNum = 267;BA.debugLine="DSBottomNavigationView1.Menu.Add2(5, 5, \"Altro\",";
parent.mostCurrent._dsbottomnavigationview1.getMenu().Add2((int) (5),(int) (5),BA.ObjectToCharSequence("Altro"),parent.mostCurrent._xml.GetDrawable("baseline_explore_black_24"));
 //BA.debugLineNum = 270;BA.debugLine="ScegliElementi.Menu.Add2(1, 1, \"Avvisi\", xml.Get";
parent.mostCurrent._sceglielementi.getMenu().Add2((int) (1),(int) (1),BA.ObjectToCharSequence("Avvisi"),parent.mostCurrent._xml.GetDrawable("baseline_notification_important_black_24"));
 //BA.debugLineNum = 271;BA.debugLine="ScegliElementi.Menu.Add2(2, 2, \"Circolari\", xml.";
parent.mostCurrent._sceglielementi.getMenu().Add2((int) (2),(int) (2),BA.ObjectToCharSequence("Circolari"),parent.mostCurrent._xml.GetDrawable("baseline_description_black_24")).setChecked(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 272;BA.debugLine="ScegliElementi.Menu.Add2(3, 3, \"Notizie\", xml.Ge";
parent.mostCurrent._sceglielementi.getMenu().Add2((int) (3),(int) (3),BA.ObjectToCharSequence("Notizie"),parent.mostCurrent._xml.GetDrawable("baseline_receipt_black_24"));
 //BA.debugLineNum = 274;BA.debugLine="If mode = \"classic\" Then Inizializza_Drawer";
if (true) break;

case 26:
//if
this.state = 31;
if ((parent.mostCurrent._mode).equals("classic")) { 
this.state = 28;
;}if (true) break;

case 28:
//C
this.state = 31;
_inizializza_drawer();
if (true) break;

case 31:
//C
this.state = 32;
;
 //BA.debugLineNum = 276;BA.debugLine="PanelDefault.BringToFront";
parent.mostCurrent._paneldefault.BringToFront();
 //BA.debugLineNum = 277;BA.debugLine="PanelDefault.SetVisibleAnimated(200, True)";
parent.mostCurrent._paneldefault.SetVisibleAnimated((int) (200),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 279;BA.debugLine="Activity.Color = Colors.White";
parent.mostCurrent._activity.setColor(anywheresoftware.b4a.keywords.Common.Colors.White);
 //BA.debugLineNum = 282;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"aut";
if (true) break;

case 32:
//if
this.state = 43;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","autorized")).equals("")) { 
this.state = 34;
}else {
this.state = 36;
}if (true) break;

case 34:
//C
this.state = 43;
 //BA.debugLineNum = 283;BA.debugLine="StartActivity(\"MostraCondizioni\")";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)("MostraCondizioni"));
 //BA.debugLineNum = 284;BA.debugLine="Activity.Finish";
parent.mostCurrent._activity.Finish();
 //BA.debugLineNum = 285;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 36:
//C
this.state = 37;
 //BA.debugLineNum = 288;BA.debugLine="If Notifiche_Cantone.servicerunning = False";
if (true) break;

case 37:
//if
this.state = 42;
if (parent.mostCurrent._notifiche_cantone._servicerunning /*boolean*/ ==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 39;
;}if (true) break;

case 39:
//C
this.state = 42;
anywheresoftware.b4a.keywords.Common.StartService(processBA,(Object)(parent.mostCurrent._notifiche_cantone.getObject()));
if (true) break;

case 42:
//C
this.state = 43;
;
 if (true) break;

case 43:
//C
this.state = 44;
;
 //BA.debugLineNum = 291;BA.debugLine="Dim latestaction As String = Starter.latestactio";
_latestaction = parent.mostCurrent._starter._latestaction /*String*/ ;
 //BA.debugLineNum = 292;BA.debugLine="Wait For (setdefault) Complete";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _setdefault());
this.state = 99;
return;
case 99:
//C
this.state = 44;
;
 //BA.debugLineNum = 295;BA.debugLine="snack.Initialize(\"Snack\", Activity, \"Caricamento";
parent.mostCurrent._snack.Initialize(mostCurrent.activityBA,"Snack",(android.view.View)(parent.mostCurrent._activity.getObject()),BA.ObjectToCharSequence("Caricamento in Corso ..."),parent.mostCurrent._snack.DURATION_LONG);
 //BA.debugLineNum = 298;BA.debugLine="Sleep(0)";
anywheresoftware.b4a.keywords.Common.Sleep(mostCurrent.activityBA,this,(int) (0));
this.state = 100;
return;
case 100:
//C
this.state = 44;
;
 //BA.debugLineNum = 299;BA.debugLine="SlideShow.NumberOfImages = 10";
parent.mostCurrent._slideshow._numberofimages /*int*/  = (int) (10);
 //BA.debugLineNum = 300;BA.debugLine="SlideShow.NextImage";
parent.mostCurrent._slideshow._nextimage /*void*/ ();
 //BA.debugLineNum = 301;BA.debugLine="If SlideTimer.IsInitialized = False Then";
if (true) break;

case 44:
//if
this.state = 47;
if (parent._slidetimer.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 46;
}if (true) break;

case 46:
//C
this.state = 47;
 //BA.debugLineNum = 302;BA.debugLine="SlideTimer.Initialize(\"SlideTimer\", 10000)";
parent._slidetimer.Initialize(processBA,"SlideTimer",(long) (10000));
 //BA.debugLineNum = 303;BA.debugLine="SlideTimer.Enabled = True";
parent._slidetimer.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 if (true) break;

case 47:
//C
this.state = 48;
;
 //BA.debugLineNum = 307;BA.debugLine="PanelNothingHeight = PanelNothing2.AsView.Height";
parent._panelnothingheight = parent.mostCurrent._panelnothing2._asview().getHeight();
 //BA.debugLineNum = 310;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"firstt";
if (true) break;

case 48:
//if
this.state = 65;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","firsttime")).equals("true")) { 
this.state = 50;
}else {
this.state = 52;
}if (true) break;

case 50:
//C
this.state = 65;
 //BA.debugLineNum = 311;BA.debugLine="Codici.FreezeOrientation";
parent.mostCurrent._codici._freezeorientation /*String*/ (mostCurrent.activityBA);
 //BA.debugLineNum = 312;BA.debugLine="PanelNothing_ShowHide(True, \"\")";
_panelnothing_showhide(anywheresoftware.b4a.keywords.Common.True,"");
 //BA.debugLineNum = 313;BA.debugLine="ScegliElementi.CheckedItem = 2";
parent.mostCurrent._sceglielementi.setCheckedItem((int) (2));
 if (true) break;

case 52:
//C
this.state = 53;
 //BA.debugLineNum = 316;BA.debugLine="If Codici.ReadCustomSettings(\"user\", \"picture\")";
if (true) break;

case 53:
//if
this.state = 58;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","picture")).equals("") == false) { 
this.state = 55;
;}if (true) break;

case 55:
//C
this.state = 58;
parent.mostCurrent._usercontrol.SetBackgroundImageNew((android.graphics.Bitmap)(anywheresoftware.b4a.keywords.Common.LoadBitmap(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","picture")).getObject()));
if (true) break;

case 58:
//C
this.state = 59;
;
 //BA.debugLineNum = 317;BA.debugLine="If Codici.ReadCustomSettings(\"user\", \"gender\")";
if (true) break;

case 59:
//if
this.state = 64;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","gender")).equals("female") == false) { 
this.state = 61;
}else {
this.state = 63;
}if (true) break;

case 61:
//C
this.state = 64;
 //BA.debugLineNum = 318;BA.debugLine="UserText.Text = \"Benvenuto \" & Codici.ReadCust";
parent.mostCurrent._usertext.setText(BA.ObjectToCharSequence("Benvenuto "+parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","name")+"."));
 if (true) break;

case 63:
//C
this.state = 64;
 //BA.debugLineNum = 320;BA.debugLine="UserText.Text = \"Benvenuta \" & Codici.ReadCust";
parent.mostCurrent._usertext.setText(BA.ObjectToCharSequence("Benvenuta "+parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","name")+"."));
 if (true) break;

case 64:
//C
this.state = 65;
;
 if (true) break;
;
 //BA.debugLineNum = 325;BA.debugLine="If SwipeHome.IsInitialized = False Then";

case 65:
//if
this.state = 68;
if (parent.mostCurrent._swipehome.IsInitialized /*boolean*/ ()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 67;
}if (true) break;

case 67:
//C
this.state = 68;
 //BA.debugLineNum = 326;BA.debugLine="Log(\"Inizializza SwipeHome\")";
anywheresoftware.b4a.keywords.Common.LogImpl("4131172","Inizializza SwipeHome",0);
 //BA.debugLineNum = 327;BA.debugLine="SwipeHome.Initialize(CLVD, Me, \"SwipeHome\")";
parent.mostCurrent._swipehome._initialize /*String*/ (mostCurrent.activityBA,parent.mostCurrent._clvd,main.getObject(),"SwipeHome");
 //BA.debugLineNum = 328;BA.debugLine="Dim PullToRefreshPanel As B4XView = xui.CreateP";
_pulltorefreshpanel = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pulltorefreshpanel = parent._xui.CreatePanel(processBA,"");
 //BA.debugLineNum = 329;BA.debugLine="PullToRefreshPanel.SetLayoutAnimated(0, 0, 0, 1";
_pulltorefreshpanel.SetLayoutAnimated((int) (0),(int) (0),(int) (0),anywheresoftware.b4a.keywords.Common.PerXToCurrent((float) (100),mostCurrent.activityBA),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (70)));
 //BA.debugLineNum = 330;BA.debugLine="PullToRefreshPanel.LoadLayout(\"PullToRefreshHom";
_pulltorefreshpanel.LoadLayout("PullToRefreshHome",mostCurrent.activityBA);
 //BA.debugLineNum = 331;BA.debugLine="SwipeHome.PullToRefreshPanel = PullToRefreshPan";
parent.mostCurrent._swipehome._setpulltorefreshpanel /*anywheresoftware.b4a.objects.B4XViewWrapper*/ (_pulltorefreshpanel);
 //BA.debugLineNum = 332;BA.debugLine="lblPullToRefreshHome.TextSize = Codici.AdattaTe";
parent.mostCurrent._lblpulltorefreshhome.setTextSize((float) (parent.mostCurrent._codici._adattatesto /*int*/ (mostCurrent.activityBA,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(parent.mostCurrent._lblpulltorefreshhome.getObject())),"Ricarico le Informazioni ..."+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf251))))));
 if (true) break;
;
 //BA.debugLineNum = 336;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"lch";

case 68:
//if
this.state = 77;
if ((double)(Double.parseDouble(parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","lchange")))<anywheresoftware.b4a.keywords.Common.Application.getVersionCode()) { 
this.state = 70;
}if (true) break;

case 70:
//C
this.state = 71;
 //BA.debugLineNum = 337;BA.debugLine="Dim changelogmsg As String = Changelog.GetChang";
_changelogmsg = parent.mostCurrent._changelog._getchanges /*String*/ (mostCurrent.activityBA,(int)(Double.parseDouble(parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","lchange"))));
 //BA.debugLineNum = 338;BA.debugLine="If changelogmsg.Replace(\" \", \"\") <> \"\" Then Msg";
if (true) break;

case 71:
//if
this.state = 76;
if ((_changelogmsg.replace(" ","")).equals("") == false) { 
this.state = 73;
;}if (true) break;

case 73:
//C
this.state = 76;
anywheresoftware.b4a.keywords.Common.MsgboxAsync(BA.ObjectToCharSequence(_changelogmsg),BA.ObjectToCharSequence("Ecco cosa è cambiato negli ultimi Aggiornamenti"),processBA);
if (true) break;

case 76:
//C
this.state = 77;
;
 if (true) break;

case 77:
//C
this.state = 78;
;
 //BA.debugLineNum = 340;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"lchange\"";
parent.mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","lchange",BA.NumberToString(anywheresoftware.b4a.keywords.Common.Application.getVersionCode()));
 //BA.debugLineNum = 343;BA.debugLine="Dim startaction As String = Codici.ReadCustomSet";
_startaction = parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","startaction");
 //BA.debugLineNum = 344;BA.debugLine="If startaction = \"notizie\" Then gotoAction(\"noti";
if (true) break;

case 78:
//if
this.state = 83;
if ((_startaction).equals("notizie")) { 
this.state = 80;
;}if (true) break;

case 80:
//C
this.state = 83;
_gotoaction("notizie");
if (true) break;

case 83:
//C
this.state = 84;
;
 //BA.debugLineNum = 345;BA.debugLine="If startaction = \"orario\" Then gotoAction(\"orari";
if (true) break;

case 84:
//if
this.state = 89;
if ((_startaction).equals("orario")) { 
this.state = 86;
;}if (true) break;

case 86:
//C
this.state = 89;
_gotoaction("orario");
if (true) break;

case 89:
//C
this.state = 90;
;
 //BA.debugLineNum = 348;BA.debugLine="If latestaction <> \"home\" Then gotoAction(Starte";
if (true) break;

case 90:
//if
this.state = 95;
if ((_latestaction).equals("home") == false) { 
this.state = 92;
;}if (true) break;

case 92:
//C
this.state = 95;
_gotoaction(parent.mostCurrent._starter._latestaction /*String*/ );
if (true) break;

case 95:
//C
this.state = 98;
;
 //BA.debugLineNum = 351;BA.debugLine="CancellaNotifiche";
_cancellanotifiche();
 //BA.debugLineNum = 353;BA.debugLine="finishload = True";
parent._finishload = anywheresoftware.b4a.keywords.Common.True;
 if (true) break;

case 97:
//C
this.state = 98;
this.catchState = 0;
 //BA.debugLineNum = 355;BA.debugLine="Log(\"ERRORE GENERALE DURANTE IL CARICAMENTO DEL";
anywheresoftware.b4a.keywords.Common.LogImpl("4131201","ERRORE GENERALE DURANTE IL CARICAMENTO DEL PROGRAMMA!",0);
 //BA.debugLineNum = 356;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("4131202",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 357;BA.debugLine="MsgboxAsync(\"Si è verificato un errore durante l";
anywheresoftware.b4a.keywords.Common.MsgboxAsync(BA.ObjectToCharSequence("Si è verificato un errore durante l'avvio di Cantone APP! Contatta lo sviluppatore all'indirizzo e-mail luca.tartaglia01@gmail.com e specifica ciò che è accaduto"),BA.ObjectToCharSequence("Oops!"),processBA);
 if (true) break;
if (true) break;

case 98:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 359;BA.debugLine="End Sub";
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
public static boolean  _activity_keypress(int _keycode) throws Exception{
 //BA.debugLineNum = 869;BA.debugLine="Sub Activity_KeyPress (KeyCode As Int) As Boolean";
 //BA.debugLineNum = 870;BA.debugLine="If KeyCode = KeyCodes.KEYCODE_BACK Then";
if (_keycode==anywheresoftware.b4a.keywords.Common.KeyCodes.KEYCODE_BACK) { 
 //BA.debugLineNum = 871;BA.debugLine="If mode = \"classic\" Then";
if ((mostCurrent._mode).equals("classic")) { 
 //BA.debugLineNum = 872;BA.debugLine="If NavDrawer.IsDrawerOpen2(NavDrawer.GRAVITY_S";
if (mostCurrent._navdrawer.IsDrawerOpen2(mostCurrent._navdrawer.GRAVITY_START) || mostCurrent._navdrawer.IsDrawerOpen2(mostCurrent._navdrawer.GRAVITY_END)) { 
 //BA.debugLineNum = 873;BA.debugLine="Log(\"Chiudi il Drawer quando clicchi il pu";
anywheresoftware.b4a.keywords.Common.LogImpl("41572868","Chiudi il Drawer quando clicchi il pulsante indietro",0);
 //BA.debugLineNum = 874;BA.debugLine="NavDrawer.CloseDrawers";
mostCurrent._navdrawer.CloseDrawers();
 //BA.debugLineNum = 875;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 };
 };
 //BA.debugLineNum = 879;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"firstt";
if ((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","firsttime")).equals("true") || _reloadinfos) { 
 //BA.debugLineNum = 880;BA.debugLine="snackshow(\"Attendi il caricamento ...\", True)";
_snackshow("Attendi il caricamento ...",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 881;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 };
 //BA.debugLineNum = 884;BA.debugLine="If PanelNothing.Visible = True Then";
if (mostCurrent._panelnothing.getVisible()==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 885;BA.debugLine="PanelNothing_ShowHide(False, \"\")";
_panelnothing_showhide(anywheresoftware.b4a.keywords.Common.False,"");
 //BA.debugLineNum = 886;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 };
 //BA.debugLineNum = 889;BA.debugLine="If numeroselezionato <> 1 Then";
if (_numeroselezionato!=1) { 
 //BA.debugLineNum = 890;BA.debugLine="DSBottomNavigationView1.CheckedItem = 1";
mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (1));
 //BA.debugLineNum = 891;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 };
 };
 //BA.debugLineNum = 895;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 896;BA.debugLine="End Sub";
return false;
}
public static String  _activity_pause(boolean _userclosed) throws Exception{
 //BA.debugLineNum = 1257;BA.debugLine="Sub Activity_Pause (UserClosed As Boolean)";
 //BA.debugLineNum = 1258;BA.debugLine="SlideTimer.Enabled = False";
_slidetimer.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1260;BA.debugLine="If UserClosed = True Then";
if (_userclosed==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 1261;BA.debugLine="Starter.latestaction = \"home\"";
mostCurrent._starter._latestaction /*String*/  = "home";
 //BA.debugLineNum = 1262;BA.debugLine="ChiudiTutto";
_chiuditutto();
 };
 //BA.debugLineNum = 1264;BA.debugLine="End Sub";
return "";
}
public static void  _activity_resume() throws Exception{
ResumableSub_Activity_Resume rsub = new ResumableSub_Activity_Resume(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_Activity_Resume extends BA.ResumableSub {
public ResumableSub_Activity_Resume(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 1165;BA.debugLine="If avviata = False And finishload = False Then";
if (true) break;

case 1:
//if
this.state = 4;
if (parent._avviata==anywheresoftware.b4a.keywords.Common.False && parent._finishload==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 1166;BA.debugLine="RecreateActivity";
_recreateactivity();
 //BA.debugLineNum = 1167;BA.debugLine="Return";
if (true) return ;
 if (true) break;
;
 //BA.debugLineNum = 1170;BA.debugLine="Do While finishload = False";

case 4:
//do while
this.state = 7;
while (parent._finishload==anywheresoftware.b4a.keywords.Common.False) {
this.state = 6;
if (true) break;
}
if (true) break;

case 6:
//C
this.state = 4;
 //BA.debugLineNum = 1171;BA.debugLine="Wait For (CallSub3(Starter, \"Sleepy\", 500, Me))";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"Sleepy",(Object)(500),main.getObject()));
this.state = 34;
return;
case 34:
//C
this.state = 4;
;
 if (true) break;
;
 //BA.debugLineNum = 1175;BA.debugLine="If latestdialog <> \"\" Then Caricamento(latestdial";

case 7:
//if
this.state = 12;
if ((parent.mostCurrent._latestdialog).equals("") == false) { 
this.state = 9;
;}if (true) break;

case 9:
//C
this.state = 12;
_caricamento(parent.mostCurrent._latestdialog,anywheresoftware.b4a.keywords.Common.True);
if (true) break;

case 12:
//C
this.state = 13;
;
 //BA.debugLineNum = 1178;BA.debugLine="ErroreGenerico";
_erroregenerico();
 //BA.debugLineNum = 1181;BA.debugLine="If recentview = \"Favorites\" Then";
if (true) break;

case 13:
//if
this.state = 16;
if ((parent.mostCurrent._recentview).equals("Favorites")) { 
this.state = 15;
}if (true) break;

case 15:
//C
this.state = 16;
 //BA.debugLineNum = 1182;BA.debugLine="CLV2.Clear";
parent.mostCurrent._clv2._clear();
 //BA.debugLineNum = 1183;BA.debugLine="mostra_preferiti";
_mostra_preferiti();
 if (true) break;
;
 //BA.debugLineNum = 1187;BA.debugLine="If recentview = \"school\" Or recentview = \"Favorit";

case 16:
//if
this.state = 21;
if ((parent.mostCurrent._recentview).equals("school") || (parent.mostCurrent._recentview).equals("Favorites") || (parent.mostCurrent._recentview).equals("search")) { 
this.state = 18;
;}if (true) break;

case 18:
//C
this.state = 21;
_reloadselected();
if (true) break;

case 21:
//C
this.state = 22;
;
 //BA.debugLineNum = 1190;BA.debugLine="If Notifiche_Cantone.startingintento = False Then";
if (true) break;

case 22:
//if
this.state = 27;
if (parent.mostCurrent._notifiche_cantone._startingintento /*boolean*/ ==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 24;
;}if (true) break;

case 24:
//C
this.state = 27;
_controllanotifica();
if (true) break;

case 27:
//C
this.state = 28;
;
 //BA.debugLineNum = 1193;BA.debugLine="If SlideTimer.IsInitialized Then SlideTimer.Enabl";
if (true) break;

case 28:
//if
this.state = 33;
if (parent._slidetimer.IsInitialized()) { 
this.state = 30;
;}if (true) break;

case 30:
//C
this.state = 33;
parent._slidetimer.setEnabled(anywheresoftware.b4a.keywords.Common.True);
if (true) break;

case 33:
//C
this.state = -1;
;
 //BA.debugLineNum = 1194;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _adddays(String _nomeprof) throws Exception{
ResumableSub_AddDays rsub = new ResumableSub_AddDays(null,_nomeprof);
rsub.resume(processBA, null);
}
public static class ResumableSub_AddDays extends BA.ResumableSub {
public ResumableSub_AddDays(cantone.appmobile.main parent,String _nomeprof) {
this.parent = parent;
this._nomeprof = _nomeprof;
}
cantone.appmobile.main parent;
String _nomeprof;
int _cosowidth = 0;
int _cosoleft = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
String _typesearch = "";
anywheresoftware.b4a.objects.WorkbookWrapper _workbook1 = null;
anywheresoftware.b4a.objects.WorkbookWrapper.SheetWrapper _moviessheet = null;
int _numriga = 0;
int _row = 0;
int _colonna = 0;
int _giorno = 0;
int _avanza = 0;
boolean _giornolibero = false;
int _col = 0;
String _val = "";
String _prof = "";
int _day = 0;
int step28;
int limit28;
int step35;
int limit35;
int step67;
int limit67;
int step92;
int limit92;
int step118;
int limit118;
int step121;
int limit121;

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
 //BA.debugLineNum = 3212;BA.debugLine="Caricamento(\"Sto Calcolando le Informazioni...\",";
_caricamento("Sto Calcolando le Informazioni...",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3213;BA.debugLine="Wait For (CallSub3(Starter, \"Sleepy\", 500, Me)) C";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"Sleepy",(Object)(500),main.getObject()));
this.state = 183;
return;
case 183:
//C
this.state = 1;
;
 //BA.debugLineNum = 3214;BA.debugLine="LinkScroll.Clear";
parent.mostCurrent._linkscroll._clear();
 //BA.debugLineNum = 3215;BA.debugLine="Dim cosowidth As Int";
_cosowidth = 0;
 //BA.debugLineNum = 3216;BA.debugLine="Dim cosoleft As Int";
_cosoleft = 0;
 //BA.debugLineNum = 3218;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = parent._xui.CreatePanel(processBA,"");
 //BA.debugLineNum = 3219;BA.debugLine="p.SetlayoutAnimated(0,0,0,420dip,LinkScroll.AsVie";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (420)),parent.mostCurrent._linkscroll._asview().getHeight());
 //BA.debugLineNum = 3220;BA.debugLine="p.LoadLayout(\"GiornoOrario\")";
_p.LoadLayout("GiornoOrario",mostCurrent.activityBA);
 //BA.debugLineNum = 3221;BA.debugLine="LinkScroll.Add(p,\"\")";
parent.mostCurrent._linkscroll._add(_p,(Object)(""));
 //BA.debugLineNum = 3222;BA.debugLine="cosowidth = ora1.Width";
_cosowidth = parent.mostCurrent._ora1.getWidth();
 //BA.debugLineNum = 3223;BA.debugLine="cosoleft = ora1.Left";
_cosoleft = parent.mostCurrent._ora1.getLeft();
 //BA.debugLineNum = 3224;BA.debugLine="LinkScroll.RemoveAt(0)";
parent.mostCurrent._linkscroll._removeat((int) (0));
 //BA.debugLineNum = 3227;BA.debugLine="NomeProf = NomeProf.ToLowerCase";
_nomeprof = _nomeprof.toLowerCase();
 //BA.debugLineNum = 3228;BA.debugLine="Dim TypeSearch As String = \"docente\"";
_typesearch = "docente";
 //BA.debugLineNum = 3229;BA.debugLine="If NomeProf.ToLowerCase.Contains(\"classe\") Then";
if (true) break;

case 1:
//if
this.state = 6;
if (_nomeprof.toLowerCase().contains("classe")) { 
this.state = 3;
}else {
this.state = 5;
}if (true) break;

case 3:
//C
this.state = 6;
 //BA.debugLineNum = 3230;BA.debugLine="TypeSearch = \"classe\"";
_typesearch = "classe";
 //BA.debugLineNum = 3231;BA.debugLine="NomeProf = NomeProf.Replace(Chr(0xF0C0) & \" clas";
_nomeprof = _nomeprof.replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf0c0)))+" classe ","");
 if (true) break;

case 5:
//C
this.state = 6;
 //BA.debugLineNum = 3233;BA.debugLine="NomeProf = NomeProf.Replace(Chr(0xF2BE) & \" doce";
_nomeprof = _nomeprof.replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf2be)))+" docente ","");
 if (true) break;
;
 //BA.debugLineNum = 3237;BA.debugLine="Try";

case 6:
//try
this.state = 146;
this.catchState = 139;
this.state = 8;
if (true) break;

case 8:
//C
this.state = 9;
this.catchState = 139;
 //BA.debugLineNum = 3238;BA.debugLine="Dim workbook1 As ReadableWorkbook";
_workbook1 = new anywheresoftware.b4a.objects.WorkbookWrapper();
 //BA.debugLineNum = 3239;BA.debugLine="Dim moviesSheet As ReadableSheet";
_moviessheet = new anywheresoftware.b4a.objects.WorkbookWrapper.SheetWrapper();
 //BA.debugLineNum = 3240;BA.debugLine="workbook1.Initialize(File.DirInternal, \"prof.xls";
_workbook1.Initialize(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"prof.xls");
 //BA.debugLineNum = 3241;BA.debugLine="moviesSheet = workbook1.GetSheet(0)";
_moviessheet = _workbook1.GetSheet((int) (0));
 //BA.debugLineNum = 3242;BA.debugLine="If TypeSearch = \"docente\" Then";
if (true) break;

case 9:
//if
this.state = 137;
if ((_typesearch).equals("docente")) { 
this.state = 11;
}else if((_typesearch).equals("classe")) { 
this.state = 84;
}if (true) break;

case 11:
//C
this.state = 12;
 //BA.debugLineNum = 3243;BA.debugLine="Dim NumRiga As Int";
_numriga = 0;
 //BA.debugLineNum = 3244;BA.debugLine="For row = 4 To moviesSheet.RowsCount - 1";
if (true) break;

case 12:
//for
this.state = 19;
step28 = 1;
limit28 = (int) (_moviessheet.getRowsCount()-1);
_row = (int) (4) ;
this.state = 184;
if (true) break;

case 184:
//C
this.state = 19;
if ((step28 > 0 && _row <= limit28) || (step28 < 0 && _row >= limit28)) this.state = 14;
if (true) break;

case 185:
//C
this.state = 184;
_row = ((int)(0 + _row + step28)) ;
if (true) break;

case 14:
//C
this.state = 15;
 //BA.debugLineNum = 3245;BA.debugLine="If moviesSheet.GetCellValue(1,row).ToLowerCas";
if (true) break;

case 15:
//if
this.state = 18;
if ((_moviessheet.GetCellValue((int) (1),_row).toLowerCase()).equals(_nomeprof)) { 
this.state = 17;
}if (true) break;

case 17:
//C
this.state = 18;
 //BA.debugLineNum = 3246;BA.debugLine="NumRiga = row";
_numriga = _row;
 //BA.debugLineNum = 3247;BA.debugLine="Exit";
this.state = 19;
if (true) break;
 if (true) break;

case 18:
//C
this.state = 185;
;
 if (true) break;
if (true) break;

case 19:
//C
this.state = 20;
;
 //BA.debugLineNum = 3250;BA.debugLine="Dim Colonna As Int = 2";
_colonna = (int) (2);
 //BA.debugLineNum = 3251;BA.debugLine="For giorno = 1 To 6";
if (true) break;

case 20:
//for
this.state = 82;
step35 = 1;
limit35 = (int) (6);
_giorno = (int) (1) ;
this.state = 186;
if (true) break;

case 186:
//C
this.state = 82;
if ((step35 > 0 && _giorno <= limit35) || (step35 < 0 && _giorno >= limit35)) this.state = 22;
if (true) break;

case 187:
//C
this.state = 186;
_giorno = ((int)(0 + _giorno + step35)) ;
if (true) break;

case 22:
//C
this.state = 23;
 //BA.debugLineNum = 3252;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = parent._xui.CreatePanel(processBA,"");
 //BA.debugLineNum = 3253;BA.debugLine="p.SetlayoutAnimated(0,0,0,(cosowidth * 2) + (";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) ((_cosowidth*2)+(_cosoleft*6)),parent.mostCurrent._linkscroll._asview().getHeight());
 //BA.debugLineNum = 3254;BA.debugLine="p.LoadLayout(\"GiornoOrario\")";
_p.LoadLayout("GiornoOrario",mostCurrent.activityBA);
 //BA.debugLineNum = 3255;BA.debugLine="LinkScroll.Add(p,\"\")";
parent.mostCurrent._linkscroll._add(_p,(Object)(""));
 //BA.debugLineNum = 3257;BA.debugLine="Dim avanza As Int";
_avanza = 0;
 //BA.debugLineNum = 3258;BA.debugLine="Select giorno";
if (true) break;

case 23:
//select
this.state = 36;
switch (_giorno) {
case 1: {
this.state = 25;
if (true) break;
}
case 2: {
this.state = 27;
if (true) break;
}
case 3: {
this.state = 29;
if (true) break;
}
case 4: {
this.state = 31;
if (true) break;
}
case 5: {
this.state = 33;
if (true) break;
}
case 6: {
this.state = 35;
if (true) break;
}
}
if (true) break;

case 25:
//C
this.state = 36;
 //BA.debugLineNum = 3260;BA.debugLine="GiornoLabel.Text = \"Lunedì\"";
parent.mostCurrent._giornolabel.setText(BA.ObjectToCharSequence("Lunedì"));
 //BA.debugLineNum = 3261;BA.debugLine="avanza = Colonna + 5";
_avanza = (int) (_colonna+5);
 if (true) break;

case 27:
//C
this.state = 36;
 //BA.debugLineNum = 3263;BA.debugLine="GiornoLabel.Text = \"Martedì\"";
parent.mostCurrent._giornolabel.setText(BA.ObjectToCharSequence("Martedì"));
 //BA.debugLineNum = 3264;BA.debugLine="avanza = Colonna + 5";
_avanza = (int) (_colonna+5);
 if (true) break;

case 29:
//C
this.state = 36;
 //BA.debugLineNum = 3266;BA.debugLine="GiornoLabel.Text = \"Mercoledì\"";
parent.mostCurrent._giornolabel.setText(BA.ObjectToCharSequence("Mercoledì"));
 //BA.debugLineNum = 3267;BA.debugLine="avanza = Colonna + 5";
_avanza = (int) (_colonna+5);
 if (true) break;

case 31:
//C
this.state = 36;
 //BA.debugLineNum = 3269;BA.debugLine="GiornoLabel.Text = \"Giovedì\"";
parent.mostCurrent._giornolabel.setText(BA.ObjectToCharSequence("Giovedì"));
 //BA.debugLineNum = 3270;BA.debugLine="avanza = Colonna + 5";
_avanza = (int) (_colonna+5);
 if (true) break;

case 33:
//C
this.state = 36;
 //BA.debugLineNum = 3272;BA.debugLine="GiornoLabel.Text = \"Venerdì\"";
parent.mostCurrent._giornolabel.setText(BA.ObjectToCharSequence("Venerdì"));
 //BA.debugLineNum = 3273;BA.debugLine="avanza = Colonna + 5";
_avanza = (int) (_colonna+5);
 if (true) break;

case 35:
//C
this.state = 36;
 //BA.debugLineNum = 3275;BA.debugLine="GiornoLabel.Text = \"Sabato\"";
parent.mostCurrent._giornolabel.setText(BA.ObjectToCharSequence("Sabato"));
 //BA.debugLineNum = 3276;BA.debugLine="avanza = Colonna - moviesSheet.ColumnsCo";
_avanza = (int) (_colonna-_moviessheet.getColumnsCount()-2);
 if (true) break;

case 36:
//C
this.state = 37;
;
 //BA.debugLineNum = 3280;BA.debugLine="Dim giornolibero As Boolean = False";
_giornolibero = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 3281;BA.debugLine="If moviesSheet.GetCellValue(Colonna,NumRiga).";
if (true) break;

case 37:
//if
this.state = 40;
if (_moviessheet.GetCellValue(_colonna,_numriga).toLowerCase().contains("libero")) { 
this.state = 39;
}if (true) break;

case 39:
//C
this.state = 40;
 //BA.debugLineNum = 3282;BA.debugLine="giornolibero = True";
_giornolibero = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 3283;BA.debugLine="ImageLibero.Visible = True";
parent.mostCurrent._imagelibero.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3284;BA.debugLine="GiornoLabel.Text = GiornoLabel.Text & \" - Li";
parent.mostCurrent._giornolabel.setText(BA.ObjectToCharSequence(parent.mostCurrent._giornolabel.getText()+" - Libero"));
 if (true) break;
;
 //BA.debugLineNum = 3286;BA.debugLine="For col = Colonna To avanza";

case 40:
//for
this.state = 81;
step67 = 1;
limit67 = _avanza;
_col = _colonna ;
this.state = 188;
if (true) break;

case 188:
//C
this.state = 81;
if ((step67 > 0 && _col <= limit67) || (step67 < 0 && _col >= limit67)) this.state = 42;
if (true) break;

case 189:
//C
this.state = 188;
_col = ((int)(0 + _col + step67)) ;
if (true) break;

case 42:
//C
this.state = 43;
 //BA.debugLineNum = 3287;BA.debugLine="If giornolibero = True Then Exit";
if (true) break;

case 43:
//if
this.state = 48;
if (_giornolibero==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 45;
;}if (true) break;

case 45:
//C
this.state = 48;
this.state = 81;
if (true) break;
if (true) break;

case 48:
//C
this.state = 49;
;
 //BA.debugLineNum = 3288;BA.debugLine="Dim val As String = ClassDecode(moviesSheet.";
_val = _classdecode(_moviessheet.GetCellValue(_col,_numriga));
 //BA.debugLineNum = 3289;BA.debugLine="If val.Trim = \"\" Then val = \"ORA LIBERA\"";
if (true) break;

case 49:
//if
this.state = 54;
if ((_val.trim()).equals("")) { 
this.state = 51;
;}if (true) break;

case 51:
//C
this.state = 54;
_val = "ORA LIBERA";
if (true) break;

case 54:
//C
this.state = 55;
;
 //BA.debugLineNum = 3290;BA.debugLine="If val.Trim = \"R\" Then val = \"RICEVIMENTO";
if (true) break;

case 55:
//if
this.state = 60;
if ((_val.trim()).equals("R")) { 
this.state = 57;
;}if (true) break;

case 57:
//C
this.state = 60;
_val = "RICEVIMENTO";
if (true) break;

case 60:
//C
this.state = 61;
;
 //BA.debugLineNum = 3291;BA.debugLine="If val.Trim = \"D\" Then val = \"A DISPOSIZI";
if (true) break;

case 61:
//if
this.state = 66;
if ((_val.trim()).equals("D")) { 
this.state = 63;
;}if (true) break;

case 63:
//C
this.state = 66;
_val = "A DISPOSIZIONE";
if (true) break;

case 66:
//C
this.state = 67;
;
 //BA.debugLineNum = 3292;BA.debugLine="Select col - Colonna";
if (true) break;

case 67:
//select
this.state = 80;
switch (BA.switchObjectToInt(_col-_colonna,0,1,2,3,4,5)) {
case 0: {
this.state = 69;
if (true) break;
}
case 1: {
this.state = 71;
if (true) break;
}
case 2: {
this.state = 73;
if (true) break;
}
case 3: {
this.state = 75;
if (true) break;
}
case 4: {
this.state = 77;
if (true) break;
}
case 5: {
this.state = 79;
if (true) break;
}
}
if (true) break;

case 69:
//C
this.state = 80;
 //BA.debugLineNum = 3294;BA.debugLine="ora1.Text = ora1.Text & CRLF & val";
parent.mostCurrent._ora1.setText(BA.ObjectToCharSequence(parent.mostCurrent._ora1.getText()+anywheresoftware.b4a.keywords.Common.CRLF+_val));
 if (true) break;

case 71:
//C
this.state = 80;
 //BA.debugLineNum = 3296;BA.debugLine="ora2.Text = ora2.Text & CRLF & val";
parent.mostCurrent._ora2.setText(BA.ObjectToCharSequence(parent.mostCurrent._ora2.getText()+anywheresoftware.b4a.keywords.Common.CRLF+_val));
 if (true) break;

case 73:
//C
this.state = 80;
 //BA.debugLineNum = 3298;BA.debugLine="ora3.Text = ora3.Text & CRLF & val";
parent.mostCurrent._ora3.setText(BA.ObjectToCharSequence(parent.mostCurrent._ora3.getText()+anywheresoftware.b4a.keywords.Common.CRLF+_val));
 if (true) break;

case 75:
//C
this.state = 80;
 //BA.debugLineNum = 3300;BA.debugLine="ora4.Text = ora4.Text & CRLF & val";
parent.mostCurrent._ora4.setText(BA.ObjectToCharSequence(parent.mostCurrent._ora4.getText()+anywheresoftware.b4a.keywords.Common.CRLF+_val));
 if (true) break;

case 77:
//C
this.state = 80;
 //BA.debugLineNum = 3302;BA.debugLine="ora5.Text = ora5.Text & CRLF & val";
parent.mostCurrent._ora5.setText(BA.ObjectToCharSequence(parent.mostCurrent._ora5.getText()+anywheresoftware.b4a.keywords.Common.CRLF+_val));
 if (true) break;

case 79:
//C
this.state = 80;
 //BA.debugLineNum = 3304;BA.debugLine="ora6.Text = ora6.Text & CRLF & val";
parent.mostCurrent._ora6.setText(BA.ObjectToCharSequence(parent.mostCurrent._ora6.getText()+anywheresoftware.b4a.keywords.Common.CRLF+_val));
 if (true) break;

case 80:
//C
this.state = 189;
;
 if (true) break;
if (true) break;

case 81:
//C
this.state = 187;
;
 //BA.debugLineNum = 3308;BA.debugLine="Colonna = avanza + 1";
_colonna = (int) (_avanza+1);
 if (true) break;
if (true) break;

case 82:
//C
this.state = 137;
;
 if (true) break;

case 84:
//C
this.state = 85;
 //BA.debugLineNum = 3311;BA.debugLine="Dim Colonna As Int = 2";
_colonna = (int) (2);
 //BA.debugLineNum = 3312;BA.debugLine="For giorno = 1 To 6";
if (true) break;

case 85:
//for
this.state = 136;
step92 = 1;
limit92 = (int) (6);
_giorno = (int) (1) ;
this.state = 190;
if (true) break;

case 190:
//C
this.state = 136;
if ((step92 > 0 && _giorno <= limit92) || (step92 < 0 && _giorno >= limit92)) this.state = 87;
if (true) break;

case 191:
//C
this.state = 190;
_giorno = ((int)(0 + _giorno + step92)) ;
if (true) break;

case 87:
//C
this.state = 88;
 //BA.debugLineNum = 3313;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = parent._xui.CreatePanel(processBA,"");
 //BA.debugLineNum = 3314;BA.debugLine="p.SetlayoutAnimated(0,0,0,(cosowidth * 2) + (c";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),(int) ((_cosowidth*2)+(_cosoleft*6)),parent.mostCurrent._linkscroll._asview().getHeight());
 //BA.debugLineNum = 3315;BA.debugLine="p.LoadLayout(\"GiornoOrario\")";
_p.LoadLayout("GiornoOrario",mostCurrent.activityBA);
 //BA.debugLineNum = 3316;BA.debugLine="LinkScroll.Add(p,\"\")";
parent.mostCurrent._linkscroll._add(_p,(Object)(""));
 //BA.debugLineNum = 3318;BA.debugLine="Dim avanza As Int";
_avanza = 0;
 //BA.debugLineNum = 3319;BA.debugLine="Select giorno";
if (true) break;

case 88:
//select
this.state = 101;
switch (_giorno) {
case 1: {
this.state = 90;
if (true) break;
}
case 2: {
this.state = 92;
if (true) break;
}
case 3: {
this.state = 94;
if (true) break;
}
case 4: {
this.state = 96;
if (true) break;
}
case 5: {
this.state = 98;
if (true) break;
}
case 6: {
this.state = 100;
if (true) break;
}
}
if (true) break;

case 90:
//C
this.state = 101;
 //BA.debugLineNum = 3321;BA.debugLine="GiornoLabel.Text = \"Lunedì\"";
parent.mostCurrent._giornolabel.setText(BA.ObjectToCharSequence("Lunedì"));
 //BA.debugLineNum = 3322;BA.debugLine="avanza = Colonna + 5";
_avanza = (int) (_colonna+5);
 if (true) break;

case 92:
//C
this.state = 101;
 //BA.debugLineNum = 3324;BA.debugLine="GiornoLabel.Text = \"Martedì\"";
parent.mostCurrent._giornolabel.setText(BA.ObjectToCharSequence("Martedì"));
 //BA.debugLineNum = 3325;BA.debugLine="avanza = Colonna + 5";
_avanza = (int) (_colonna+5);
 if (true) break;

case 94:
//C
this.state = 101;
 //BA.debugLineNum = 3327;BA.debugLine="GiornoLabel.Text = \"Mercoledì\"";
parent.mostCurrent._giornolabel.setText(BA.ObjectToCharSequence("Mercoledì"));
 //BA.debugLineNum = 3328;BA.debugLine="avanza = Colonna + 5";
_avanza = (int) (_colonna+5);
 if (true) break;

case 96:
//C
this.state = 101;
 //BA.debugLineNum = 3330;BA.debugLine="GiornoLabel.Text = \"Giovedì\"";
parent.mostCurrent._giornolabel.setText(BA.ObjectToCharSequence("Giovedì"));
 //BA.debugLineNum = 3331;BA.debugLine="avanza = Colonna + 5";
_avanza = (int) (_colonna+5);
 if (true) break;

case 98:
//C
this.state = 101;
 //BA.debugLineNum = 3333;BA.debugLine="GiornoLabel.Text = \"Venerdì\"";
parent.mostCurrent._giornolabel.setText(BA.ObjectToCharSequence("Venerdì"));
 //BA.debugLineNum = 3334;BA.debugLine="avanza = Colonna + 5";
_avanza = (int) (_colonna+5);
 if (true) break;

case 100:
//C
this.state = 101;
 //BA.debugLineNum = 3336;BA.debugLine="GiornoLabel.Text = \"Sabato\"";
parent.mostCurrent._giornolabel.setText(BA.ObjectToCharSequence("Sabato"));
 //BA.debugLineNum = 3337;BA.debugLine="avanza = Colonna - moviesSheet.ColumnsCount";
_avanza = (int) (_colonna-_moviessheet.getColumnsCount()-2);
 if (true) break;
;
 //BA.debugLineNum = 3340;BA.debugLine="For row = 4 To moviesSheet.RowsCount - 2";

case 101:
//for
this.state = 132;
step118 = 1;
limit118 = (int) (_moviessheet.getRowsCount()-2);
_row = (int) (4) ;
this.state = 192;
if (true) break;

case 192:
//C
this.state = 132;
if ((step118 > 0 && _row <= limit118) || (step118 < 0 && _row >= limit118)) this.state = 103;
if (true) break;

case 193:
//C
this.state = 192;
_row = ((int)(0 + _row + step118)) ;
if (true) break;

case 103:
//C
this.state = 104;
 //BA.debugLineNum = 3341;BA.debugLine="Dim prof As String = moviesSheet.GetCellValue";
_prof = _moviessheet.GetCellValue((int) (1),_row);
 //BA.debugLineNum = 3342;BA.debugLine="If prof.Replace(\" \", \"\") = \"\" Then Continue";
if (true) break;

case 104:
//if
this.state = 109;
if ((_prof.replace(" ","")).equals("")) { 
this.state = 106;
;}if (true) break;

case 106:
//C
this.state = 109;
this.state = 193;
if (true) break;;
if (true) break;

case 109:
//C
this.state = 110;
;
 //BA.debugLineNum = 3343;BA.debugLine="For col = Colonna To avanza";
if (true) break;

case 110:
//for
this.state = 131;
step121 = 1;
limit121 = _avanza;
_col = _colonna ;
this.state = 194;
if (true) break;

case 194:
//C
this.state = 131;
if ((step121 > 0 && _col <= limit121) || (step121 < 0 && _col >= limit121)) this.state = 112;
if (true) break;

case 195:
//C
this.state = 194;
_col = ((int)(0 + _col + step121)) ;
if (true) break;

case 112:
//C
this.state = 113;
 //BA.debugLineNum = 3344;BA.debugLine="If ClassDecode(moviesSheet.GetCellValue(col,";
if (true) break;

case 113:
//if
this.state = 130;
if ((_classdecode(_moviessheet.GetCellValue(_col,_row)).toLowerCase()).equals(_nomeprof)) { 
this.state = 115;
}if (true) break;

case 115:
//C
this.state = 116;
 //BA.debugLineNum = 3345;BA.debugLine="Dim val As String = prof";
_val = _prof;
 //BA.debugLineNum = 3346;BA.debugLine="Select col - Colonna";
if (true) break;

case 116:
//select
this.state = 129;
switch (BA.switchObjectToInt(_col-_colonna,0,1,2,3,4,5)) {
case 0: {
this.state = 118;
if (true) break;
}
case 1: {
this.state = 120;
if (true) break;
}
case 2: {
this.state = 122;
if (true) break;
}
case 3: {
this.state = 124;
if (true) break;
}
case 4: {
this.state = 126;
if (true) break;
}
case 5: {
this.state = 128;
if (true) break;
}
}
if (true) break;

case 118:
//C
this.state = 129;
 //BA.debugLineNum = 3348;BA.debugLine="ora1.Text = ora1.Text & CRLF & val";
parent.mostCurrent._ora1.setText(BA.ObjectToCharSequence(parent.mostCurrent._ora1.getText()+anywheresoftware.b4a.keywords.Common.CRLF+_val));
 if (true) break;

case 120:
//C
this.state = 129;
 //BA.debugLineNum = 3350;BA.debugLine="ora2.Text = ora2.Text & CRLF & val";
parent.mostCurrent._ora2.setText(BA.ObjectToCharSequence(parent.mostCurrent._ora2.getText()+anywheresoftware.b4a.keywords.Common.CRLF+_val));
 if (true) break;

case 122:
//C
this.state = 129;
 //BA.debugLineNum = 3352;BA.debugLine="ora3.Text = ora3.Text & CRLF & val";
parent.mostCurrent._ora3.setText(BA.ObjectToCharSequence(parent.mostCurrent._ora3.getText()+anywheresoftware.b4a.keywords.Common.CRLF+_val));
 if (true) break;

case 124:
//C
this.state = 129;
 //BA.debugLineNum = 3354;BA.debugLine="ora4.Text = ora4.Text & CRLF & val";
parent.mostCurrent._ora4.setText(BA.ObjectToCharSequence(parent.mostCurrent._ora4.getText()+anywheresoftware.b4a.keywords.Common.CRLF+_val));
 if (true) break;

case 126:
//C
this.state = 129;
 //BA.debugLineNum = 3356;BA.debugLine="ora5.Text = ora5.Text & CRLF & val";
parent.mostCurrent._ora5.setText(BA.ObjectToCharSequence(parent.mostCurrent._ora5.getText()+anywheresoftware.b4a.keywords.Common.CRLF+_val));
 if (true) break;

case 128:
//C
this.state = 129;
 //BA.debugLineNum = 3358;BA.debugLine="ora6.Text = ora6.Text & CRLF & val";
parent.mostCurrent._ora6.setText(BA.ObjectToCharSequence(parent.mostCurrent._ora6.getText()+anywheresoftware.b4a.keywords.Common.CRLF+_val));
 if (true) break;

case 129:
//C
this.state = 130;
;
 if (true) break;

case 130:
//C
this.state = 195;
;
 if (true) break;
if (true) break;

case 131:
//C
this.state = 193;
;
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 3364;BA.debugLine="If GiornoLabel.Text = \"Sabato\" And (ora1";

case 132:
//if
this.state = 135;
if ((parent.mostCurrent._giornolabel.getText()).equals("Sabato") && ((parent.mostCurrent._ora1.getText()).equals("1° Ora")) && ((parent.mostCurrent._ora2.getText()).equals("2° Ora"))) { 
this.state = 134;
}if (true) break;

case 134:
//C
this.state = 135;
 //BA.debugLineNum = 3365;BA.debugLine="ImageLibero.Visible = True";
parent.mostCurrent._imagelibero.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3366;BA.debugLine="GiornoLabel.Text = GiornoLabel.Text & \" - Lib";
parent.mostCurrent._giornolabel.setText(BA.ObjectToCharSequence(parent.mostCurrent._giornolabel.getText()+" - Libero"));
 if (true) break;

case 135:
//C
this.state = 191;
;
 //BA.debugLineNum = 3369;BA.debugLine="Colonna = avanza + 1";
_colonna = (int) (_avanza+1);
 if (true) break;
if (true) break;

case 136:
//C
this.state = 137;
;
 if (true) break;

case 137:
//C
this.state = 146;
;
 //BA.debugLineNum = 3372;BA.debugLine="workbook1.Close";
_workbook1.Close();
 //BA.debugLineNum = 3374;BA.debugLine="dlgdismiss";
_dlgdismiss();
 //BA.debugLineNum = 3375;BA.debugLine="CLV5.ScrollToItem(CLV5.Size - 1)";
parent.mostCurrent._clv5._scrolltoitem((int) (parent.mostCurrent._clv5._getsize()-1));
 //BA.debugLineNum = 3376;BA.debugLine="LinkScroll.ScrollToItem(0)";
parent.mostCurrent._linkscroll._scrolltoitem((int) (0));
 if (true) break;

case 139:
//C
this.state = 140;
this.catchState = 0;
 //BA.debugLineNum = 3378;BA.debugLine="snackshow(\"Errore durante il caricamento degli o";
_snackshow("Errore durante il caricamento degli orari!",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3379;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("46881448",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 3380;BA.debugLine="Try";
if (true) break;

case 140:
//try
this.state = 145;
this.catchState = 144;
this.state = 142;
if (true) break;

case 142:
//C
this.state = 145;
this.catchState = 144;
 //BA.debugLineNum = 3381;BA.debugLine="workbook1.close";
_workbook1.Close();
 if (true) break;

case 144:
//C
this.state = 145;
this.catchState = 0;
 if (true) break;
if (true) break;

case 145:
//C
this.state = 146;
this.catchState = 0;
;
 if (true) break;
if (true) break;

case 146:
//C
this.state = 147;
this.catchState = 0;
;
 //BA.debugLineNum = 3387;BA.debugLine="Wait For (CallSub3(Starter, \"Sleepy\", 250, Me)) C";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"Sleepy",(Object)(250),main.getObject()));
this.state = 196;
return;
case 196:
//C
this.state = 147;
;
 //BA.debugLineNum = 3390;BA.debugLine="Try";
if (true) break;

case 147:
//try
this.state = 182;
this.catchState = 181;
this.state = 149;
if (true) break;

case 149:
//C
this.state = 150;
this.catchState = 181;
 //BA.debugLineNum = 3391;BA.debugLine="Sleep(0)";
anywheresoftware.b4a.keywords.Common.Sleep(mostCurrent.activityBA,this,(int) (0));
this.state = 197;
return;
case 197:
//C
this.state = 150;
;
 //BA.debugLineNum = 3393;BA.debugLine="Dim day As Int = DateTime.GetDayOfWeek(DateTime.";
_day = anywheresoftware.b4a.keywords.Common.DateTime.GetDayOfWeek(anywheresoftware.b4a.keywords.Common.DateTime.getNow());
 //BA.debugLineNum = 3394;BA.debugLine="If day = 3 Then LinkScroll.ScrollToItem(1)";
if (true) break;

case 150:
//if
this.state = 155;
if (_day==3) { 
this.state = 152;
;}if (true) break;

case 152:
//C
this.state = 155;
parent.mostCurrent._linkscroll._scrolltoitem((int) (1));
if (true) break;

case 155:
//C
this.state = 156;
;
 //BA.debugLineNum = 3395;BA.debugLine="If day = 4 Then LinkScroll.ScrollToItem(2)";
if (true) break;

case 156:
//if
this.state = 161;
if (_day==4) { 
this.state = 158;
;}if (true) break;

case 158:
//C
this.state = 161;
parent.mostCurrent._linkscroll._scrolltoitem((int) (2));
if (true) break;

case 161:
//C
this.state = 162;
;
 //BA.debugLineNum = 3396;BA.debugLine="If day = 5 Then LinkScroll.ScrollToItem(3)";
if (true) break;

case 162:
//if
this.state = 167;
if (_day==5) { 
this.state = 164;
;}if (true) break;

case 164:
//C
this.state = 167;
parent.mostCurrent._linkscroll._scrolltoitem((int) (3));
if (true) break;

case 167:
//C
this.state = 168;
;
 //BA.debugLineNum = 3397;BA.debugLine="If day = 6 Then LinkScroll.ScrollToItem(4)";
if (true) break;

case 168:
//if
this.state = 173;
if (_day==6) { 
this.state = 170;
;}if (true) break;

case 170:
//C
this.state = 173;
parent.mostCurrent._linkscroll._scrolltoitem((int) (4));
if (true) break;

case 173:
//C
this.state = 174;
;
 //BA.debugLineNum = 3398;BA.debugLine="If day = 7 And GiornoLabel.Text.Contains(\"Libero";
if (true) break;

case 174:
//if
this.state = 179;
if (_day==7 && parent.mostCurrent._giornolabel.getText().contains("Libero")==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 176;
;}if (true) break;

case 176:
//C
this.state = 179;
parent.mostCurrent._linkscroll._scrolltoitem((int) (5));
if (true) break;

case 179:
//C
this.state = 182;
;
 if (true) break;

case 181:
//C
this.state = 182;
this.catchState = 0;
 //BA.debugLineNum = 3400;BA.debugLine="Log(\"Errore Calcolo del giorno corrente per la d";
anywheresoftware.b4a.keywords.Common.LogImpl("46881469","Errore Calcolo del giorno corrente per la data da mostrare, niente panico però",0);
 if (true) break;
if (true) break;

case 182:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 3402;BA.debugLine="End Sub";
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
public static void  _applicaimmagine(String _testo,anywheresoftware.b4a.objects.ImageViewWrapper _pannello,anywheresoftware.b4a.objects.ProgressBarWrapper _progress) throws Exception{
ResumableSub_ApplicaImmagine rsub = new ResumableSub_ApplicaImmagine(null,_testo,_pannello,_progress);
rsub.resume(processBA, null);
}
public static class ResumableSub_ApplicaImmagine extends BA.ResumableSub {
public ResumableSub_ApplicaImmagine(cantone.appmobile.main parent,String _testo,anywheresoftware.b4a.objects.ImageViewWrapper _pannello,anywheresoftware.b4a.objects.ProgressBarWrapper _progress) {
this.parent = parent;
this._testo = _testo;
this._pannello = _pannello;
this._progress = _progress;
}
cantone.appmobile.main parent;
String _testo;
anywheresoftware.b4a.objects.ImageViewWrapper _pannello;
anywheresoftware.b4a.objects.ProgressBarWrapper _progress;
int _sel = 0;
String _result = "";
anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper _bg = null;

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
 //BA.debugLineNum = 1881;BA.debugLine="progress.Visible = True";
_progress.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1882;BA.debugLine="Dim sel As Int = selected";
_sel = parent._selected;
 //BA.debugLineNum = 1883;BA.debugLine="Wait For(Scarica(testo, \"file\", \"immaginecache\" &";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica(_testo,"file","immaginecache"+BA.NumberToString(_sel),(int) (0),anywheresoftware.b4a.keywords.Common.True));
this.state = 11;
return;
case 11:
//C
this.state = 1;
_result = (String) result[0];
;
 //BA.debugLineNum = 1885;BA.debugLine="progress.Visible = False";
_progress.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1887;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 10;
this.catchState = 9;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 4;
this.catchState = 9;
 //BA.debugLineNum = 1888;BA.debugLine="If File.Exists(File.DirInternalCache, \"immaginec";
if (true) break;

case 4:
//if
this.state = 7;
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternalCache(),"immaginecache"+BA.NumberToString(_sel))) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 1889;BA.debugLine="Dim bg As Bitmap = LoadBitmapResize(File.DirInt";
_bg = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
_bg = anywheresoftware.b4a.keywords.Common.LoadBitmapResize(anywheresoftware.b4a.keywords.Common.File.getDirInternalCache(),"immaginecache"+BA.NumberToString(_sel),_pannello.getWidth(),_pannello.getHeight(),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1890;BA.debugLine="pannello.SetBackgroundImage(bg).Gravity = Gravi";
_pannello.SetBackgroundImageNew((android.graphics.Bitmap)(_bg.getObject())).setGravity(anywheresoftware.b4a.keywords.Common.Gravity.CENTER);
 //BA.debugLineNum = 1891;BA.debugLine="File.Delete(File.DirInternalCache, \"immaginecac";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternalCache(),"immaginecache"+BA.NumberToString(_sel));
 if (true) break;

case 7:
//C
this.state = 10;
;
 if (true) break;

case 9:
//C
this.state = 10;
this.catchState = 0;
 //BA.debugLineNum = 1894;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("43080206",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 1895;BA.debugLine="Log(\"Errore durante il caricamento dell'immagine";
anywheresoftware.b4a.keywords.Common.LogImpl("43080207","Errore durante il caricamento dell'immagine: "+_testo,0);
 if (true) break;
if (true) break;

case 10:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 1897;BA.debugLine="End Sub";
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
public static String  _buttonact_click() throws Exception{
anywheresoftware.b4a.objects.ButtonWrapper _boh = null;
 //BA.debugLineNum = 2468;BA.debugLine="Sub ButtonAct_Click";
 //BA.debugLineNum = 2469;BA.debugLine="Dim boh As Button = Sender";
_boh = new anywheresoftware.b4a.objects.ButtonWrapper();
_boh.setObject((android.widget.Button)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA)));
 //BA.debugLineNum = 2470;BA.debugLine="If boh.Tag = Codici.ReadCustomSettings(\"settings\"";
if ((_boh.getTag()).equals((Object)(mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","startaction")))) { 
if (true) return "";};
 //BA.debugLineNum = 2473;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"startacti";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","startaction",BA.ObjectToString(_boh.getTag()));
 //BA.debugLineNum = 2476;BA.debugLine="ButtonActHome.Color = Colors.White";
mostCurrent._buttonacthome.setColor(anywheresoftware.b4a.keywords.Common.Colors.White);
 //BA.debugLineNum = 2477;BA.debugLine="ButtonActNotizie.Color = Colors.White";
mostCurrent._buttonactnotizie.setColor(anywheresoftware.b4a.keywords.Common.Colors.White);
 //BA.debugLineNum = 2478;BA.debugLine="ButtonActOrario.Color = Colors.White";
mostCurrent._buttonactorario.setColor(anywheresoftware.b4a.keywords.Common.Colors.White);
 //BA.debugLineNum = 2480;BA.debugLine="boh.Color = 0xFFF0E68C";
_boh.setColor((int) (0xfff0e68c));
 //BA.debugLineNum = 2481;BA.debugLine="End Sub";
return "";
}
public static void  _callsegreteria_click() throws Exception{
ResumableSub_CallSegreteria_Click rsub = new ResumableSub_CallSegreteria_Click(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_CallSegreteria_Click extends BA.ResumableSub {
public ResumableSub_CallSegreteria_Click(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;
String _permission = "";
boolean _result = false;
anywheresoftware.b4a.phone.Phone.PhoneCalls _pc1 = null;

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
 //BA.debugLineNum = 2795;BA.debugLine="rp.CheckAndRequest(rp.PERMISSION_CALL_PHONE)";
parent._rp.CheckAndRequest(processBA,parent._rp.PERMISSION_CALL_PHONE);
 //BA.debugLineNum = 2796;BA.debugLine="Wait For Activity_PermissionResult (Permission As";
anywheresoftware.b4a.keywords.Common.WaitFor("activity_permissionresult", processBA, this, null);
this.state = 13;
return;
case 13:
//C
this.state = 1;
_permission = (String) result[0];
_result = (Boolean) result[1];
;
 //BA.debugLineNum = 2797;BA.debugLine="If Result = False Then snackshow(\"Impossibile eff";
if (true) break;

case 1:
//if
this.state = 6;
if (_result==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
_snackshow("Impossibile effettuare la chiamata!"+anywheresoftware.b4a.keywords.Common.CRLF+"Clicca su Consenti se vuoi Autorizzare.",anywheresoftware.b4a.keywords.Common.True);
if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 2798;BA.debugLine="Try";
if (true) break;

case 7:
//try
this.state = 12;
this.catchState = 11;
this.state = 9;
if (true) break;

case 9:
//C
this.state = 12;
this.catchState = 11;
 //BA.debugLineNum = 2799;BA.debugLine="Dim PC1 As PhoneCalls";
_pc1 = new anywheresoftware.b4a.phone.Phone.PhoneCalls();
 //BA.debugLineNum = 2800;BA.debugLine="StartActivity(PC1.Call(\"081 803 0377\"))";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_pc1.Call("081 803 0377")));
 if (true) break;

case 11:
//C
this.state = 12;
this.catchState = 0;
 if (true) break;
if (true) break;

case 12:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 2803;BA.debugLine="End Sub";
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
public static void  _activity_permissionresult(String _permission,boolean _result) throws Exception{
}
public static String  _cancellanotifiche() throws Exception{
anywheresoftware.b4a.objects.NotificationWrapper _n = null;
 //BA.debugLineNum = 1214;BA.debugLine="Sub CancellaNotifiche";
 //BA.debugLineNum = 1215;BA.debugLine="Dim n As Notification";
_n = new anywheresoftware.b4a.objects.NotificationWrapper();
 //BA.debugLineNum = 1216;BA.debugLine="n.Cancel(1)";
_n.Cancel((int) (1));
 //BA.debugLineNum = 1217;BA.debugLine="n.Cancel(2)";
_n.Cancel((int) (2));
 //BA.debugLineNum = 1218;BA.debugLine="n.Cancel(3)";
_n.Cancel((int) (3));
 //BA.debugLineNum = 1219;BA.debugLine="n.Cancel(4)";
_n.Cancel((int) (4));
 //BA.debugLineNum = 1220;BA.debugLine="End Sub";
return "";
}
public static String  _cantonelogo_click() throws Exception{
anywheresoftware.b4a.phone.Phone.PhoneVibrate _vibrate = null;
 //BA.debugLineNum = 381;BA.debugLine="Sub CantoneLogo_Click";
 //BA.debugLineNum = 382;BA.debugLine="Try";
try { //BA.debugLineNum = 383;BA.debugLine="SlideTimer.Enabled = False";
_slidetimer.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 384;BA.debugLine="Dim Vibrate As PhoneVibrate";
_vibrate = new anywheresoftware.b4a.phone.Phone.PhoneVibrate();
 //BA.debugLineNum = 385;BA.debugLine="Vibrate.Vibrate(25)";
_vibrate.Vibrate(processBA,(long) (25));
 //BA.debugLineNum = 386;BA.debugLine="SlideShow.NextImage";
mostCurrent._slideshow._nextimage /*void*/ ();
 //BA.debugLineNum = 387;BA.debugLine="SlideTimer.Enabled = True";
_slidetimer.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 } 
       catch (Exception e8) {
			processBA.setLastException(e8); //BA.debugLineNum = 389;BA.debugLine="SlideShow.NextImage";
mostCurrent._slideshow._nextimage /*void*/ ();
 //BA.debugLineNum = 390;BA.debugLine="Log(\"Errore durante il Reset del Timer!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("4786441","Errore durante il Reset del Timer!",0);
 //BA.debugLineNum = 391;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("4786442",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 };
 //BA.debugLineNum = 393;BA.debugLine="End Sub";
return "";
}
public static String  _caricamento(String _testo,boolean _forza) throws Exception{
 //BA.debugLineNum = 1392;BA.debugLine="Sub Caricamento(Testo As String, Forza As Boolean)";
 //BA.debugLineNum = 1393;BA.debugLine="Try";
try { //BA.debugLineNum = 1394;BA.debugLine="dlgdismiss";
_dlgdismiss();
 //BA.debugLineNum = 1395;BA.debugLine="ProgressDialogShow2(Testo, Not(Forza))";
anywheresoftware.b4a.keywords.Common.ProgressDialogShow2(mostCurrent.activityBA,BA.ObjectToCharSequence(_testo),anywheresoftware.b4a.keywords.Common.Not(_forza));
 //BA.debugLineNum = 1396;BA.debugLine="If Forza = True Then latestdialog = Testo";
if (_forza==anywheresoftware.b4a.keywords.Common.True) { 
mostCurrent._latestdialog = _testo;};
 } 
       catch (Exception e6) {
			processBA.setLastException(e6); //BA.debugLineNum = 1398;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42621446",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 };
 //BA.debugLineNum = 1400;BA.debugLine="End Sub";
return "";
}
public static String  _checkcircolari_checkedchange(boolean _checked) throws Exception{
 //BA.debugLineNum = 2352;BA.debugLine="Sub checkcircolari_CheckedChange(Checked As Boolea";
 //BA.debugLineNum = 2354;BA.debugLine="If LoadSet Or checkcircolari.Enabled = False Then";
if (_loadset || mostCurrent._checkcircolari.getEnabled()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 2356;BA.debugLine="If Checked Then";
if (_checked) { 
 //BA.debugLineNum = 2357;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"checkcir";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","checkcircolari","true");
 }else {
 //BA.debugLineNum = 2359;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"checkcir";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","checkcircolari","false");
 };
 //BA.debugLineNum = 2362;BA.debugLine="CallSub(Me,\"checkdisable\")";
anywheresoftware.b4a.keywords.Common.CallSubNew(processBA,main.getObject(),"checkdisable");
 //BA.debugLineNum = 2363;BA.debugLine="End Sub";
return "";
}
public static String  _checkdisable() throws Exception{
boolean _todisable = false;
 //BA.debugLineNum = 2387;BA.debugLine="Sub checkdisable";
 //BA.debugLineNum = 2388;BA.debugLine="Dim todisable As Boolean = False";
_todisable = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 2389;BA.debugLine="If (checknotice.Checked = False And checkcircolar";
if ((mostCurrent._checknotice.getChecked()==anywheresoftware.b4a.keywords.Common.False && mostCurrent._checkcircolari.getChecked()==anywheresoftware.b4a.keywords.Common.False && mostCurrent._checkeventi.getChecked()==anywheresoftware.b4a.keywords.Common.False) || mostCurrent._checknotifiche.getChecked()==anywheresoftware.b4a.keywords.Common.False) { 
_todisable = anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 2390;BA.debugLine="If todisable = True And checknotifiche.Checked An";
if (_todisable==anywheresoftware.b4a.keywords.Common.True && mostCurrent._checknotifiche.getChecked() && _loadset==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 2391;BA.debugLine="checknotifiche.Enabled = False";
mostCurrent._checknotifiche.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2392;BA.debugLine="checknotifiche.Checked = False";
mostCurrent._checknotifiche.setChecked(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2393;BA.debugLine="checknotifiche.Enabled = True";
mostCurrent._checknotifiche.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 };
 //BA.debugLineNum = 2396;BA.debugLine="If todisable Then";
if (_todisable) { 
 //BA.debugLineNum = 2397;BA.debugLine="If LoadSet Then Return";
if (_loadset) { 
if (true) return "";};
 //BA.debugLineNum = 2398;BA.debugLine="CallSub(Notifiche_Cantone,\"StopAll\")";
anywheresoftware.b4a.keywords.Common.CallSubNew(processBA,(Object)(mostCurrent._notifiche_cantone.getObject()),"StopAll");
 }else {
 //BA.debugLineNum = 2400;BA.debugLine="DetermineTime.Enabled = True";
mostCurrent._determinetime.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 2401;BA.debugLine="If LoadSet Then Return";
if (_loadset) { 
if (true) return "";};
 //BA.debugLineNum = 2402;BA.debugLine="If Notifiche_Cantone.servicerunning = False Then";
if (mostCurrent._notifiche_cantone._servicerunning /*boolean*/ ==anywheresoftware.b4a.keywords.Common.False) { 
anywheresoftware.b4a.keywords.Common.StartService(processBA,(Object)(mostCurrent._notifiche_cantone.getObject()));};
 };
 //BA.debugLineNum = 2405;BA.debugLine="If todisable And LoadSet = False Then";
if (_todisable && _loadset==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 2406;BA.debugLine="DetermineTime.Enabled = False";
mostCurrent._determinetime.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2407;BA.debugLine="checknotifiche.Enabled = False";
mostCurrent._checknotifiche.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2408;BA.debugLine="checknotifiche.Checked = False";
mostCurrent._checknotifiche.setChecked(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2409;BA.debugLine="checknotifiche.Enabled = True";
mostCurrent._checknotifiche.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 };
 //BA.debugLineNum = 2411;BA.debugLine="End Sub";
return "";
}
public static String  _checkeventi_checkedchange(boolean _checked) throws Exception{
 //BA.debugLineNum = 2376;BA.debugLine="Sub checkeventi_CheckedChange(Checked As Boolean)";
 //BA.debugLineNum = 2377;BA.debugLine="If LoadSet Or checkeventi.Enabled = False Then";
if (_loadset || mostCurrent._checkeventi.getEnabled()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 2379;BA.debugLine="If Checked Then";
if (_checked) { 
 //BA.debugLineNum = 2380;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"checkeve";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","checkeventi","true");
 }else {
 //BA.debugLineNum = 2382;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"checkeve";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","checkeventi","false");
 };
 //BA.debugLineNum = 2385;BA.debugLine="CallSub(Me,\"checkdisable\")";
anywheresoftware.b4a.keywords.Common.CallSubNew(processBA,main.getObject(),"checkdisable");
 //BA.debugLineNum = 2386;BA.debugLine="End Sub";
return "";
}
public static String  _checkindirizzo(String _indirizzo) throws Exception{
int _num = 0;
 //BA.debugLineNum = 1936;BA.debugLine="Sub CheckIndirizzo(indirizzo As String)";
 //BA.debugLineNum = 1937;BA.debugLine="If indirizzi.IsInitialized = False Then Return";
if (mostCurrent._indirizzi.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 1938;BA.debugLine="Try";
try { //BA.debugLineNum = 1939;BA.debugLine="For num = 0 To indirizzi.Size - 1";
{
final int step3 = 1;
final int limit3 = (int) (mostCurrent._indirizzi.getSize()-1);
_num = (int) (0) ;
for (;_num <= limit3 ;_num = _num + step3 ) {
 //BA.debugLineNum = 1940;BA.debugLine="If indirizzi.Get(num) = indirizzo Then";
if ((mostCurrent._indirizzi.Get(_num)).equals((Object)(_indirizzo))) { 
 //BA.debugLineNum = 1941;BA.debugLine="selected = num";
_selected = _num;
 //BA.debugLineNum = 1942;BA.debugLine="Try";
try { //BA.debugLineNum = 1943;BA.debugLine="Reloadselected";
_reloadselected();
 } 
       catch (Exception e9) {
			processBA.setLastException(e9); //BA.debugLineNum = 1945;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("43276809",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 };
 //BA.debugLineNum = 1947;BA.debugLine="Return";
if (true) return "";
 };
 }
};
 } 
       catch (Exception e15) {
			processBA.setLastException(e15); //BA.debugLineNum = 1951;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("43276815",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 1952;BA.debugLine="If got = True Then";
if (_got==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 1953;BA.debugLine="got = False";
_got = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1954;BA.debugLine="reloadfav = True";
_reloadfav = anywheresoftware.b4a.keywords.Common.True;
 };
 };
 //BA.debugLineNum = 1957;BA.debugLine="End Sub";
return "";
}
public static String  _checknotice_checkedchange(boolean _checked) throws Exception{
 //BA.debugLineNum = 2364;BA.debugLine="Sub checknotice_CheckedChange(Checked As Boolean)";
 //BA.debugLineNum = 2366;BA.debugLine="If LoadSet Or checknotice.Enabled = False Then Re";
if (_loadset || mostCurrent._checknotice.getEnabled()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 2368;BA.debugLine="If Checked = True Then";
if (_checked==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 2369;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"checknot";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","checknotice","true");
 }else {
 //BA.debugLineNum = 2371;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"checknot";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","checknotice","false");
 };
 //BA.debugLineNum = 2374;BA.debugLine="CallSub(Me,\"checkdisable\")";
anywheresoftware.b4a.keywords.Common.CallSubNew(processBA,main.getObject(),"checkdisable");
 //BA.debugLineNum = 2375;BA.debugLine="End Sub";
return "";
}
public static String  _checknotifiche_checkedchange(boolean _checked) throws Exception{
 //BA.debugLineNum = 2324;BA.debugLine="Sub checknotifiche_CheckedChange(Checked As Boolea";
 //BA.debugLineNum = 2325;BA.debugLine="If Checked And LoadSet = False Then";
if (_checked && _loadset==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 2326;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"checknot";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","checknotifiche","true");
 //BA.debugLineNum = 2327;BA.debugLine="If checknotice.Checked = False And checkcircolar";
if (mostCurrent._checknotice.getChecked()==anywheresoftware.b4a.keywords.Common.False && mostCurrent._checkcircolari.getChecked()==anywheresoftware.b4a.keywords.Common.False && mostCurrent._checkeventi.getChecked()==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 2328;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"checkci";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","checkcircolari","true");
 //BA.debugLineNum = 2329;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"checkev";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","checkeventi","true");
 //BA.debugLineNum = 2331;BA.debugLine="checknotice.Enabled = True";
mostCurrent._checknotice.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 2332;BA.debugLine="checknotice.Checked = True";
mostCurrent._checknotice.setChecked(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 2333;BA.debugLine="checkcircolari.Checked = True";
mostCurrent._checkcircolari.setChecked(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 2334;BA.debugLine="checkeventi.Checked = True";
mostCurrent._checkeventi.setChecked(anywheresoftware.b4a.keywords.Common.True);
 }else {
 //BA.debugLineNum = 2336;BA.debugLine="CallSub(Me,\"checkdisable\")";
anywheresoftware.b4a.keywords.Common.CallSubNew(processBA,main.getObject(),"checkdisable");
 };
 //BA.debugLineNum = 2338;BA.debugLine="Log(\"Abilito le Notifiche\")";
anywheresoftware.b4a.keywords.Common.LogImpl("44194318","Abilito le Notifiche",0);
 }else if(_checked==anywheresoftware.b4a.keywords.Common.False && _loadset==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 2340;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"checknot";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","checknotifiche","false");
 //BA.debugLineNum = 2341;BA.debugLine="Log(\"Disabilito le Notifiche\")";
anywheresoftware.b4a.keywords.Common.LogImpl("44194321","Disabilito le Notifiche",0);
 //BA.debugLineNum = 2343;BA.debugLine="CallSub(Me,\"checkdisable\")";
anywheresoftware.b4a.keywords.Common.CallSubNew(processBA,main.getObject(),"checkdisable");
 };
 //BA.debugLineNum = 2346;BA.debugLine="checkcircolari.Enabled = Checked";
mostCurrent._checkcircolari.setEnabled(_checked);
 //BA.debugLineNum = 2347;BA.debugLine="checknotice.Enabled = Checked";
mostCurrent._checknotice.setEnabled(_checked);
 //BA.debugLineNum = 2348;BA.debugLine="checkonlywifi.Enabled = Checked";
mostCurrent._checkonlywifi.setEnabled(_checked);
 //BA.debugLineNum = 2349;BA.debugLine="checkeventi.Enabled = Checked";
mostCurrent._checkeventi.setEnabled(_checked);
 //BA.debugLineNum = 2350;BA.debugLine="DetermineTime.Enabled = Checked";
mostCurrent._determinetime.setEnabled(_checked);
 //BA.debugLineNum = 2351;BA.debugLine="End Sub";
return "";
}
public static String  _checkonlywifi_checkedchange(boolean _checked) throws Exception{
 //BA.debugLineNum = 2414;BA.debugLine="Sub checkonlywifi_CheckedChange(Checked As Boolean";
 //BA.debugLineNum = 2416;BA.debugLine="If LoadSet Then Return";
if (_loadset) { 
if (true) return "";};
 //BA.debugLineNum = 2418;BA.debugLine="If Checked = True Then";
if (_checked==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 2419;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"onlywifi";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","onlywifi","true");
 }else {
 //BA.debugLineNum = 2421;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"onlywifi";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","onlywifi","false");
 };
 //BA.debugLineNum = 2423;BA.debugLine="End Sub";
return "";
}
public static void  _checkother(boolean _firsttime) throws Exception{
ResumableSub_checkother rsub = new ResumableSub_checkother(null,_firsttime);
rsub.resume(processBA, null);
}
public static class ResumableSub_checkother extends BA.ResumableSub {
public ResumableSub_checkother(cantone.appmobile.main parent,boolean _firsttime) {
this.parent = parent;
this._firsttime = _firsttime;
}
cantone.appmobile.main parent;
boolean _firsttime;
anywheresoftware.b4a.objects.StringUtils _su = null;
int _difference = 0;
anywheresoftware.b4a.objects.collections.List _ue = null;
anywheresoftware.b4a.objects.PanelWrapper _panelprima = null;
int _diff = 0;
int _correct1 = 0;
int _correct2 = 0;
int _correct3 = 0;
cantone.appmobile.starter._animationdata _ad = null;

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
 //BA.debugLineNum = 436;BA.debugLine="If TutorialPanel.Visible = False Then ShowTutoria";
if (true) break;

case 1:
//if
this.state = 6;
if (parent.mostCurrent._tutorialpanel.getVisible()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
_showtutorial();
if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 437;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 438;BA.debugLine="Dim difference As Int = 0";
_difference = (int) (0);
 //BA.debugLineNum = 441;BA.debugLine="DSBottomNavigationView1.Menu.GetItem(4).Title = \"";
parent.mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (4)).setTitle(BA.ObjectToCharSequence("Altro"));
 //BA.debugLineNum = 442;BA.debugLine="DSBottomNavigationView1.Menu.GetItem(4).Icon = xm";
parent.mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (4)).setIcon(parent.mostCurrent._xml.GetDrawable("baseline_explore_black_24"));
 //BA.debugLineNum = 445;BA.debugLine="If FirstTime Then";
if (true) break;

case 7:
//if
this.state = 18;
if (_firsttime) { 
this.state = 9;
}else {
this.state = 11;
}if (true) break;

case 9:
//C
this.state = 18;
 //BA.debugLineNum = 446;BA.debugLine="listaeventi.Initialize";
parent.mostCurrent._listaeventi.Initialize();
 //BA.debugLineNum = 447;BA.debugLine="PanelRecentEvents.RemoveView";
parent.mostCurrent._panelrecentevents.RemoveView();
 //BA.debugLineNum = 448;BA.debugLine="CLVD.Add(PanelRecentEvents, \"\")";
parent.mostCurrent._clvd._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(parent.mostCurrent._panelrecentevents.getObject())),(Object)(""));
 //BA.debugLineNum = 449;BA.debugLine="LoadEvents";
_loadevents();
 if (true) break;

case 11:
//C
this.state = 12;
 //BA.debugLineNum = 451;BA.debugLine="If reloadevents = True And LoadEventProgress.Vis";
if (true) break;

case 12:
//if
this.state = 17;
if (parent._reloadevents==anywheresoftware.b4a.keywords.Common.True && parent.mostCurrent._loadeventprogress.getVisible()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 14;
;}if (true) break;

case 14:
//C
this.state = 17;
_loadevents();
if (true) break;

case 17:
//C
this.state = 18;
;
 if (true) break;
;
 //BA.debugLineNum = 455;BA.debugLine="If FirstTime Then LoadAvviso(False)";

case 18:
//if
this.state = 23;
if (_firsttime) { 
this.state = 20;
;}if (true) break;

case 20:
//C
this.state = 23;
_loadavviso(anywheresoftware.b4a.keywords.Common.False);
if (true) break;

case 23:
//C
this.state = 24;
;
 //BA.debugLineNum = 458;BA.debugLine="If File.Exists(File.DirInternal,\"RecentNotice\") T";
if (true) break;

case 24:
//if
this.state = 42;
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"RecentNotice")) { 
this.state = 26;
}if (true) break;

case 26:
//C
this.state = 27;
 //BA.debugLineNum = 459;BA.debugLine="If PanelNotice.Visible = False Then";
if (true) break;

case 27:
//if
this.state = 30;
if (parent.mostCurrent._panelnotice.getVisible()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 29;
}if (true) break;

case 29:
//C
this.state = 30;
 //BA.debugLineNum = 460;BA.debugLine="PanelNotice.RemoveView";
parent.mostCurrent._panelnotice.RemoveView();
 //BA.debugLineNum = 461;BA.debugLine="CLVD.Add(PanelNotice,\"\")";
parent.mostCurrent._clvd._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(parent.mostCurrent._panelnotice.getObject())),(Object)(""));
 //BA.debugLineNum = 462;BA.debugLine="PanelNotice.Visible = True";
parent.mostCurrent._panelnotice.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 463;BA.debugLine="Codici.SetColorStateList(ReadMoreNotice, xui.Co";
parent.mostCurrent._codici._setcolorstatelist /*String*/ (mostCurrent.activityBA,parent.mostCurrent._readmorenotice,parent._xui.Color_LightGray,parent.mostCurrent._readmorenotice.getTextColor());
 if (true) break;
;
 //BA.debugLineNum = 466;BA.debugLine="Try";

case 30:
//try
this.state = 41;
this.catchState = 34;
this.state = 32;
if (true) break;

case 32:
//C
this.state = 41;
this.catchState = 34;
 //BA.debugLineNum = 467;BA.debugLine="Dim ue As List = Regex.Split(\"\\|\", File.ReadStr";
_ue = new anywheresoftware.b4a.objects.collections.List();
_ue = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"RecentNotice")));
 //BA.debugLineNum = 468;BA.debugLine="NoticeTitle.Text = \"Titolo mancante\"";
parent.mostCurrent._noticetitle.setText(BA.ObjectToCharSequence("Titolo mancante"));
 //BA.debugLineNum = 469;BA.debugLine="NoticeTitle.Text = ue.Get(1)";
parent.mostCurrent._noticetitle.setText(BA.ObjectToCharSequence(_ue.Get((int) (1))));
 //BA.debugLineNum = 470;BA.debugLine="NoticeDescription.Text = ue.Get(3)";
parent.mostCurrent._noticedescription.setText(BA.ObjectToCharSequence(_ue.Get((int) (3))));
 if (true) break;

case 34:
//C
this.state = 35;
this.catchState = 0;
 //BA.debugLineNum = 472;BA.debugLine="Log(\"Errore caricamento ultima Notizia pagina H";
anywheresoftware.b4a.keywords.Common.LogImpl("41048613","Errore caricamento ultima Notizia pagina Home",0);
 //BA.debugLineNum = 473;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048614",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 474;BA.debugLine="If NoticeTitle.Text = \"Titolo mancante\" Then";
if (true) break;

case 35:
//if
this.state = 40;
if ((parent.mostCurrent._noticetitle.getText()).equals("Titolo mancante")) { 
this.state = 37;
}else {
this.state = 39;
}if (true) break;

case 37:
//C
this.state = 40;
 //BA.debugLineNum = 475;BA.debugLine="NoticeTitle.Text = \"Errore caricamento Notizia";
parent.mostCurrent._noticetitle.setText(BA.ObjectToCharSequence("Errore caricamento Notizia"));
 //BA.debugLineNum = 476;BA.debugLine="NoticeDescription.Text = \"Aggiorna la pagina p";
parent.mostCurrent._noticedescription.setText(BA.ObjectToCharSequence("Aggiorna la pagina per riprovare"));
 if (true) break;

case 39:
//C
this.state = 40;
 //BA.debugLineNum = 478;BA.debugLine="NoticeDescription.Text = \"Nessuna descrizione";
parent.mostCurrent._noticedescription.setText(BA.ObjectToCharSequence("Nessuna descrizione disponibile per questa notizia."));
 if (true) break;

case 40:
//C
this.state = 41;
;
 if (true) break;
if (true) break;

case 41:
//C
this.state = 42;
this.catchState = 0;
;
 if (true) break;
;
 //BA.debugLineNum = 484;BA.debugLine="If FirstTime = False Then LoadAvviso(True)";

case 42:
//if
this.state = 47;
if (_firsttime==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 44;
;}if (true) break;

case 44:
//C
this.state = 47;
_loadavviso(anywheresoftware.b4a.keywords.Common.True);
if (true) break;

case 47:
//C
this.state = 48;
;
 //BA.debugLineNum = 487;BA.debugLine="If RecentCirc.IsInitialized = False Then RecentCi";
if (true) break;

case 48:
//if
this.state = 53;
if (parent.mostCurrent._recentcirc.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 50;
;}if (true) break;

case 50:
//C
this.state = 53;
parent.mostCurrent._recentcirc.Initialize();
if (true) break;

case 53:
//C
this.state = 54;
;
 //BA.debugLineNum = 488;BA.debugLine="If File.Exists(File.DirInternal,\"recentcircs\") Th";
if (true) break;

case 54:
//if
this.state = 97;
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"recentcircs")) { 
this.state = 56;
}if (true) break;

case 56:
//C
this.state = 57;
 //BA.debugLineNum = 489;BA.debugLine="If CircolariPanel.Visible Then";
if (true) break;

case 57:
//if
this.state = 66;
if (parent.mostCurrent._circolaripanel.getVisible()) { 
this.state = 59;
}if (true) break;

case 59:
//C
this.state = 60;
 //BA.debugLineNum = 490;BA.debugLine="Try";
if (true) break;

case 60:
//try
this.state = 65;
this.catchState = 64;
this.state = 62;
if (true) break;

case 62:
//C
this.state = 65;
this.catchState = 64;
 //BA.debugLineNum = 491;BA.debugLine="CLVD.RemoveAt(CLVD.GetItemFromView(ultimecirco";
parent.mostCurrent._clvd._removeat(parent.mostCurrent._clvd._getitemfromview(parent.mostCurrent._ultimecircolari));
 if (true) break;

case 64:
//C
this.state = 65;
this.catchState = 0;
 //BA.debugLineNum = 493;BA.debugLine="Log(\"Tentativo di Rimozione Ultime Circolari d";
anywheresoftware.b4a.keywords.Common.LogImpl("41048634","Tentativo di Rimozione Ultime Circolari dalla Pagina Home fallito",0);
 if (true) break;
if (true) break;

case 65:
//C
this.state = 66;
this.catchState = 0;
;
 //BA.debugLineNum = 495;BA.debugLine="CircolariPanel.Visible = False";
parent.mostCurrent._circolaripanel.setVisible(anywheresoftware.b4a.keywords.Common.False);
 if (true) break;
;
 //BA.debugLineNum = 497;BA.debugLine="If CircolariPanel.Visible = False Then";

case 66:
//if
this.state = 69;
if (parent.mostCurrent._circolaripanel.getVisible()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 68;
}if (true) break;

case 68:
//C
this.state = 69;
 //BA.debugLineNum = 498;BA.debugLine="CircolariPanel.RemoveView";
parent.mostCurrent._circolaripanel.RemoveView();
 if (true) break;

case 69:
//C
this.state = 70;
;
 //BA.debugLineNum = 501;BA.debugLine="RecentCirc = File.ReadList(File.DirInternal, \"re";
parent.mostCurrent._recentcirc = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"recentcircs");
 //BA.debugLineNum = 502;BA.debugLine="Try";
if (true) break;

case 70:
//try
this.state = 79;
this.catchState = 78;
this.state = 72;
if (true) break;

case 72:
//C
this.state = 73;
this.catchState = 78;
 //BA.debugLineNum = 503;BA.debugLine="If CircolariPanel.Visible = False Then";
if (true) break;

case 73:
//if
this.state = 76;
if (parent.mostCurrent._circolaripanel.getVisible()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 75;
}if (true) break;

case 75:
//C
this.state = 76;
 //BA.debugLineNum = 504;BA.debugLine="ultimecircolari = CircolariPanel";
parent.mostCurrent._ultimecircolari.setObject((java.lang.Object)(parent.mostCurrent._circolaripanel.getObject()));
 //BA.debugLineNum = 505;BA.debugLine="ultimecircolari.SetLayoutAnimated(0, 0, 0, CLV";
parent.mostCurrent._ultimecircolari.SetLayoutAnimated((int) (0),(int) (0),(int) (0),parent.mostCurrent._clvd._asview().getWidth(),parent.mostCurrent._circolaripanel.getHeight());
 //BA.debugLineNum = 506;BA.debugLine="CLVD.Add(ultimecircolari, \"\")";
parent.mostCurrent._clvd._add(parent.mostCurrent._ultimecircolari,(Object)(""));
 if (true) break;

case 76:
//C
this.state = 79;
;
 if (true) break;

case 78:
//C
this.state = 79;
this.catchState = 0;
 //BA.debugLineNum = 509;BA.debugLine="Log(\"Errore aggiunta pannello ultimecircolari\")";
anywheresoftware.b4a.keywords.Common.LogImpl("41048650","Errore aggiunta pannello ultimecircolari",0);
 //BA.debugLineNum = 510;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048651",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 512;BA.debugLine="Try";

case 79:
//try
this.state = 96;
this.catchState = 0;
this.catchState = 95;
this.state = 81;
if (true) break;

case 81:
//C
this.state = 82;
this.catchState = 95;
 //BA.debugLineNum = 513;BA.debugLine="RecentCirc1.Text = Chr(0xF192) & \" \" & RecentCi";
parent.mostCurrent._recentcirc1.setText(BA.ObjectToCharSequence(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf192)))+" "+BA.ObjectToString(parent.mostCurrent._recentcirc.Get((int) (0)))));
 //BA.debugLineNum = 514;BA.debugLine="RecentCirc2.Text = Chr(0xF192) & \" \" & RecentCi";
parent.mostCurrent._recentcirc2.setText(BA.ObjectToCharSequence(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf192)))+" "+BA.ObjectToString(parent.mostCurrent._recentcirc.Get((int) (1)))));
 //BA.debugLineNum = 515;BA.debugLine="RecentCirc3.Text = Chr(0xF192) & \" \" & RecentCi";
parent.mostCurrent._recentcirc3.setText(BA.ObjectToCharSequence(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf192)))+" "+BA.ObjectToString(parent.mostCurrent._recentcirc.Get((int) (2)))));
 //BA.debugLineNum = 516;BA.debugLine="CircolariPanel.Visible = True";
parent.mostCurrent._circolaripanel.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 519;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 520;BA.debugLine="Dim PanelPrima As Panel = RecentCirc1.Parent";
_panelprima = new anywheresoftware.b4a.objects.PanelWrapper();
_panelprima.setObject((android.view.ViewGroup)(parent.mostCurrent._recentcirc1.getParent()));
 //BA.debugLineNum = 521;BA.debugLine="Dim diff As Int = 0";
_diff = (int) (0);
 //BA.debugLineNum = 522;BA.debugLine="Dim correct1 As Int = su.MeasureMultilineTextHe";
_correct1 = _su.MeasureMultilineTextHeight((android.widget.TextView)(parent.mostCurrent._recentcirc1.getObject()),BA.ObjectToCharSequence(parent.mostCurrent._recentcirc1.getText()));
 //BA.debugLineNum = 523;BA.debugLine="Dim correct2 As Int = su.MeasureMultilineTextHe";
_correct2 = _su.MeasureMultilineTextHeight((android.widget.TextView)(parent.mostCurrent._recentcirc2.getObject()),BA.ObjectToCharSequence(parent.mostCurrent._recentcirc2.getText()));
 //BA.debugLineNum = 524;BA.debugLine="Dim correct3 As Int = su.MeasureMultilineTextHe";
_correct3 = _su.MeasureMultilineTextHeight((android.widget.TextView)(parent.mostCurrent._recentcirc3.getObject()),BA.ObjectToCharSequence(parent.mostCurrent._recentcirc3.getText()));
 //BA.debugLineNum = 526;BA.debugLine="If correct1 > RecentCirc1.Height Then";
if (true) break;

case 82:
//if
this.state = 85;
if (_correct1>parent.mostCurrent._recentcirc1.getHeight()) { 
this.state = 84;
}if (true) break;

case 84:
//C
this.state = 85;
 //BA.debugLineNum = 527;BA.debugLine="diff = diff + (correct1 - RecentCirc1.Height)";
_diff = (int) (_diff+(_correct1-parent.mostCurrent._recentcirc1.getHeight()));
 //BA.debugLineNum = 528;BA.debugLine="RecentCirc1.Height = correct1";
parent.mostCurrent._recentcirc1.setHeight(_correct1);
 if (true) break;

case 85:
//C
this.state = 86;
;
 //BA.debugLineNum = 530;BA.debugLine="RecentCirc2.Top = RecentCirc1.Height + RecentCi";
parent.mostCurrent._recentcirc2.setTop((int) (parent.mostCurrent._recentcirc1.getHeight()+parent.mostCurrent._recentcirc1.getTop()+5));
 //BA.debugLineNum = 532;BA.debugLine="If correct2 > RecentCirc2.Height Then";
if (true) break;

case 86:
//if
this.state = 89;
if (_correct2>parent.mostCurrent._recentcirc2.getHeight()) { 
this.state = 88;
}if (true) break;

case 88:
//C
this.state = 89;
 //BA.debugLineNum = 533;BA.debugLine="diff = diff + (correct2 - RecentCirc2.Height)";
_diff = (int) (_diff+(_correct2-parent.mostCurrent._recentcirc2.getHeight()));
 //BA.debugLineNum = 534;BA.debugLine="RecentCirc2.Height = correct2";
parent.mostCurrent._recentcirc2.setHeight(_correct2);
 if (true) break;

case 89:
//C
this.state = 90;
;
 //BA.debugLineNum = 536;BA.debugLine="RecentCirc3.Top = RecentCirc2.Height + RecentCi";
parent.mostCurrent._recentcirc3.setTop((int) (parent.mostCurrent._recentcirc2.getHeight()+parent.mostCurrent._recentcirc2.getTop()+5));
 //BA.debugLineNum = 538;BA.debugLine="If correct3 > RecentCirc3.Height Then";
if (true) break;

case 90:
//if
this.state = 93;
if (_correct3>parent.mostCurrent._recentcirc3.getHeight()) { 
this.state = 92;
}if (true) break;

case 92:
//C
this.state = 93;
 //BA.debugLineNum = 539;BA.debugLine="diff = diff + (correct3 - RecentCirc3.Height)";
_diff = (int) (_diff+(_correct3-parent.mostCurrent._recentcirc3.getHeight()));
 //BA.debugLineNum = 540;BA.debugLine="RecentCirc3.Height = correct3";
parent.mostCurrent._recentcirc3.setHeight(_correct3);
 if (true) break;

case 93:
//C
this.state = 96;
;
 //BA.debugLineNum = 543;BA.debugLine="CircolariPanel.Height = diff + CircolariPanel.H";
parent.mostCurrent._circolaripanel.setHeight((int) (_diff+parent.mostCurrent._circolaripanel.getHeight()));
 //BA.debugLineNum = 544;BA.debugLine="PanelPrima.Height = diff + PanelPrima.height";
_panelprima.setHeight((int) (_diff+_panelprima.getHeight()));
 //BA.debugLineNum = 545;BA.debugLine="CLVD.ResizeItem(CLVD.GetItemFromView(ultimecirc";
parent.mostCurrent._clvd._resizeitem(parent.mostCurrent._clvd._getitemfromview(parent.mostCurrent._ultimecircolari),parent.mostCurrent._circolaripanel.getHeight());
 if (true) break;

case 95:
//C
this.state = 96;
this.catchState = 0;
 //BA.debugLineNum = 547;BA.debugLine="Log(\"Errore Lettura Testo Circolari Recenti!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("41048688","Errore Lettura Testo Circolari Recenti!",0);
 //BA.debugLineNum = 548;BA.debugLine="CLVD.RemoveAt(CLVD.Size - 1)";
parent.mostCurrent._clvd._removeat((int) (parent.mostCurrent._clvd._getsize()-1));
 //BA.debugLineNum = 549;BA.debugLine="CircolariPanel.Visible = False";
parent.mostCurrent._circolaripanel.setVisible(anywheresoftware.b4a.keywords.Common.False);
 if (true) break;
if (true) break;

case 96:
//C
this.state = 97;
this.catchState = 0;
;
 if (true) break;
;
 //BA.debugLineNum = 553;BA.debugLine="If errortype = \"vaievento\" Then";

case 97:
//if
this.state = 106;
if ((parent._errortype).equals("vaievento")) { 
this.state = 99;
}if (true) break;

case 99:
//C
this.state = 100;
 //BA.debugLineNum = 554;BA.debugLine="Try";
if (true) break;

case 100:
//try
this.state = 105;
this.catchState = 104;
this.state = 102;
if (true) break;

case 102:
//C
this.state = 105;
this.catchState = 104;
 //BA.debugLineNum = 555;BA.debugLine="Sleep(1)";
anywheresoftware.b4a.keywords.Common.Sleep(mostCurrent.activityBA,this,(int) (1));
this.state = 116;
return;
case 116:
//C
this.state = 105;
;
 //BA.debugLineNum = 556;BA.debugLine="CLVD.JumpToItem(1 + difference)";
parent.mostCurrent._clvd._jumptoitem((int) (1+_difference));
 if (true) break;

case 104:
//C
this.state = 105;
this.catchState = 0;
 //BA.debugLineNum = 558;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048699",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 559;BA.debugLine="Log(\"Errore durante lo Scrolling al Pannello Ev";
anywheresoftware.b4a.keywords.Common.LogImpl("41048700","Errore durante lo Scrolling al Pannello Eventi",0);
 if (true) break;
if (true) break;

case 105:
//C
this.state = 106;
this.catchState = 0;
;
 //BA.debugLineNum = 562;BA.debugLine="errortype = \"\"";
parent._errortype = "";
 if (true) break;
;
 //BA.debugLineNum = 564;BA.debugLine="If PanelNothing.Visible = True Then PanelNothing_";

case 106:
//if
this.state = 111;
if (parent.mostCurrent._panelnothing.getVisible()==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 108;
;}if (true) break;

case 108:
//C
this.state = 111;
_panelnothing_showhide(anywheresoftware.b4a.keywords.Common.True,"");
if (true) break;

case 111:
//C
this.state = 112;
;
 //BA.debugLineNum = 566;BA.debugLine="If FirstTime Then";
if (true) break;

case 112:
//if
this.state = 115;
if (_firsttime) { 
this.state = 114;
}if (true) break;

case 114:
//C
this.state = 115;
 //BA.debugLineNum = 567;BA.debugLine="Dim ad As AnimationData";
_ad = new cantone.appmobile.starter._animationdata();
 //BA.debugLineNum = 568;BA.debugLine="ad.CLV = CLVD";
_ad.CLV /*b4a.example3.customlistview*/  = parent.mostCurrent._clvd;
 //BA.debugLineNum = 569;BA.debugLine="ad.temposuccessivo = 250";
_ad.temposuccessivo /*int*/  = (int) (250);
 //BA.debugLineNum = 571;BA.debugLine="Wait For (CallSub3(Starter, \"AnimazioneCLV\", ad,";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"AnimazioneCLV",(Object)(_ad),main.getObject()));
this.state = 117;
return;
case 117:
//C
this.state = 115;
;
 if (true) break;

case 115:
//C
this.state = -1;
;
 //BA.debugLineNum = 573;BA.debugLine="End Sub";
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
public static String  _checksavefav_checkedchange(boolean _checked) throws Exception{
 //BA.debugLineNum = 2459;BA.debugLine="Sub checksavefav_CheckedChange(Checked As Boolean)";
 //BA.debugLineNum = 2460;BA.debugLine="If LoadSet Then Return";
if (_loadset) { 
if (true) return "";};
 //BA.debugLineNum = 2461;BA.debugLine="If checksavefav.Checked Then";
if (mostCurrent._checksavefav.getChecked()) { 
 //BA.debugLineNum = 2462;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"nosavefa";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","nosavefav","false");
 }else {
 //BA.debugLineNum = 2464;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"nosavefa";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","nosavefav","true");
 };
 //BA.debugLineNum = 2466;BA.debugLine="End Sub";
return "";
}
public static String  _checkseen_checkedchange(boolean _checked) throws Exception{
 //BA.debugLineNum = 2245;BA.debugLine="Sub checkseen_CheckedChange(Checked As Boolean)";
 //BA.debugLineNum = 2247;BA.debugLine="If LoadSet = True Then";
if (_loadset==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 2248;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 2251;BA.debugLine="If Checked = False Then";
if (_checked==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 2252;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"noseen\",";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","noseen","true");
 }else {
 //BA.debugLineNum = 2254;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"noseen\",";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","noseen","false");
 };
 //BA.debugLineNum = 2257;BA.debugLine="If got = True Then";
if (_got==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 2258;BA.debugLine="got = False";
_got = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 2259;BA.debugLine="reloadfav = True";
_reloadfav = anywheresoftware.b4a.keywords.Common.True;
 };
 //BA.debugLineNum = 2261;BA.debugLine="End Sub";
return "";
}
public static void  _checksettings() throws Exception{
ResumableSub_CheckSettings rsub = new ResumableSub_CheckSettings(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_CheckSettings extends BA.ResumableSub {
public ResumableSub_CheckSettings(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;
String _startaction = "";
int _lettura = 0;
cantone.appmobile.starter._animationdata _ad = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 2139;BA.debugLine="LoadSet = True";
parent._loadset = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 2142;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"nose";
if (true) break;

case 1:
//if
this.state = 6;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","noseen")).equals("true")) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
parent.mostCurrent._checkseen.setChecked(anywheresoftware.b4a.keywords.Common.False);
if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 2143;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"checkci";
if (true) break;

case 7:
//if
this.state = 12;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","checkcircolari")).equals("true") == false) { 
this.state = 9;
;}if (true) break;

case 9:
//C
this.state = 12;
parent.mostCurrent._checkcircolari.setChecked(anywheresoftware.b4a.keywords.Common.False);
if (true) break;

case 12:
//C
this.state = 13;
;
 //BA.debugLineNum = 2144;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"checkno";
if (true) break;

case 13:
//if
this.state = 18;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","checknotice")).equals("true") == false) { 
this.state = 15;
;}if (true) break;

case 15:
//C
this.state = 18;
parent.mostCurrent._checknotice.setChecked(anywheresoftware.b4a.keywords.Common.False);
if (true) break;

case 18:
//C
this.state = 19;
;
 //BA.debugLineNum = 2145;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"onlywif";
if (true) break;

case 19:
//if
this.state = 24;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","onlywifi")).equals("true") == false) { 
this.state = 21;
;}if (true) break;

case 21:
//C
this.state = 24;
parent.mostCurrent._checkonlywifi.setChecked(anywheresoftware.b4a.keywords.Common.False);
if (true) break;

case 24:
//C
this.state = 25;
;
 //BA.debugLineNum = 2146;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"nosavef";
if (true) break;

case 25:
//if
this.state = 30;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","nosavefav")).equals("true")) { 
this.state = 27;
;}if (true) break;

case 27:
//C
this.state = 30;
parent.mostCurrent._checksavefav.setChecked(anywheresoftware.b4a.keywords.Common.False);
if (true) break;

case 30:
//C
this.state = 31;
;
 //BA.debugLineNum = 2147;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"checkev";
if (true) break;

case 31:
//if
this.state = 36;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","checkeventi")).equals("true") == false) { 
this.state = 33;
;}if (true) break;

case 33:
//C
this.state = 36;
parent.mostCurrent._checkeventi.setChecked(anywheresoftware.b4a.keywords.Common.False);
if (true) break;

case 36:
//C
this.state = 37;
;
 //BA.debugLineNum = 2149;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"checkno";
if (true) break;

case 37:
//if
this.state = 42;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","checknotifiche")).equals("false") == false) { 
this.state = 39;
}else {
this.state = 41;
}if (true) break;

case 39:
//C
this.state = 42;
 //BA.debugLineNum = 2150;BA.debugLine="checknotifiche.Checked = True";
parent.mostCurrent._checknotifiche.setChecked(anywheresoftware.b4a.keywords.Common.True);
 if (true) break;

case 41:
//C
this.state = 42;
 //BA.debugLineNum = 2152;BA.debugLine="checknotifiche_CheckedChange(False)";
_checknotifiche_checkedchange(anywheresoftware.b4a.keywords.Common.False);
 if (true) break;

case 42:
//C
this.state = 43;
;
 //BA.debugLineNum = 2156;BA.debugLine="Dim startaction As String = Codici.ReadCustomSett";
_startaction = parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","startaction");
 //BA.debugLineNum = 2157;BA.debugLine="If startaction = \"\" Or startaction = \"home\" Then";
if (true) break;

case 43:
//if
this.state = 48;
if ((_startaction).equals("") || (_startaction).equals("home")) { 
this.state = 45;
;}if (true) break;

case 45:
//C
this.state = 48;
parent.mostCurrent._buttonacthome.setColor((int) (0xfff0e68c));
if (true) break;

case 48:
//C
this.state = 49;
;
 //BA.debugLineNum = 2158;BA.debugLine="If startaction = \"notizie\" Then ButtonActNotizie.";
if (true) break;

case 49:
//if
this.state = 54;
if ((_startaction).equals("notizie")) { 
this.state = 51;
;}if (true) break;

case 51:
//C
this.state = 54;
parent.mostCurrent._buttonactnotizie.setColor((int) (0xfff0e68c));
if (true) break;

case 54:
//C
this.state = 55;
;
 //BA.debugLineNum = 2159;BA.debugLine="If startaction = \"orario\" Then ButtonActOrario.Co";
if (true) break;

case 55:
//if
this.state = 60;
if ((_startaction).equals("orario")) { 
this.state = 57;
;}if (true) break;

case 57:
//C
this.state = 60;
parent.mostCurrent._buttonactorario.setColor((int) (0xfff0e68c));
if (true) break;

case 60:
//C
this.state = 61;
;
 //BA.debugLineNum = 2162;BA.debugLine="Dim lettura As Int = Codici.ReadCustomSettings(\"s";
_lettura = (int)(Double.parseDouble(parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","checktime")));
 //BA.debugLineNum = 2164;BA.debugLine="Select lettura";
if (true) break;

case 61:
//select
this.state = 84;
switch (_lettura) {
case 15: {
this.state = 63;
if (true) break;
}
case 30: {
this.state = 65;
if (true) break;
}
case 45: {
this.state = 67;
if (true) break;
}
case 60: {
this.state = 69;
if (true) break;
}
case 90: {
this.state = 71;
if (true) break;
}
case 120: {
this.state = 73;
if (true) break;
}
case 180: {
this.state = 75;
if (true) break;
}
case 360: {
this.state = 77;
if (true) break;
}
case 720: {
this.state = 79;
if (true) break;
}
case 1440: {
this.state = 81;
if (true) break;
}
default: {
this.state = 83;
if (true) break;
}
}
if (true) break;

case 63:
//C
this.state = 84;
 //BA.debugLineNum = 2166;BA.debugLine="DetermineTime.Value = 0";
parent.mostCurrent._determinetime.setValue((int) (0));
 if (true) break;

case 65:
//C
this.state = 84;
 //BA.debugLineNum = 2168;BA.debugLine="DetermineTime.Value = 1";
parent.mostCurrent._determinetime.setValue((int) (1));
 if (true) break;

case 67:
//C
this.state = 84;
 //BA.debugLineNum = 2170;BA.debugLine="DetermineTime.Value = 2";
parent.mostCurrent._determinetime.setValue((int) (2));
 if (true) break;

case 69:
//C
this.state = 84;
 //BA.debugLineNum = 2172;BA.debugLine="DetermineTime.Value = 3";
parent.mostCurrent._determinetime.setValue((int) (3));
 if (true) break;

case 71:
//C
this.state = 84;
 //BA.debugLineNum = 2174;BA.debugLine="DetermineTime.Value = 4";
parent.mostCurrent._determinetime.setValue((int) (4));
 if (true) break;

case 73:
//C
this.state = 84;
 //BA.debugLineNum = 2176;BA.debugLine="DetermineTime.Value = 5";
parent.mostCurrent._determinetime.setValue((int) (5));
 if (true) break;

case 75:
//C
this.state = 84;
 //BA.debugLineNum = 2178;BA.debugLine="DetermineTime.Value = 6";
parent.mostCurrent._determinetime.setValue((int) (6));
 if (true) break;

case 77:
//C
this.state = 84;
 //BA.debugLineNum = 2180;BA.debugLine="DetermineTime.Value = 7";
parent.mostCurrent._determinetime.setValue((int) (7));
 if (true) break;

case 79:
//C
this.state = 84;
 //BA.debugLineNum = 2182;BA.debugLine="DetermineTime.Value = 8";
parent.mostCurrent._determinetime.setValue((int) (8));
 if (true) break;

case 81:
//C
this.state = 84;
 //BA.debugLineNum = 2184;BA.debugLine="DetermineTime.Value = 9";
parent.mostCurrent._determinetime.setValue((int) (9));
 if (true) break;

case 83:
//C
this.state = 84;
 //BA.debugLineNum = 2186;BA.debugLine="DetermineTime.Value = 3";
parent.mostCurrent._determinetime.setValue((int) (3));
 //BA.debugLineNum = 2187;BA.debugLine="lettura = 60";
_lettura = (int) (60);
 if (true) break;
;
 //BA.debugLineNum = 2190;BA.debugLine="If lettura <= 60 Then";

case 84:
//if
this.state = 91;
if (_lettura<=60) { 
this.state = 86;
}else if(_lettura==90) { 
this.state = 88;
}else if(_lettura>90) { 
this.state = 90;
}if (true) break;

case 86:
//C
this.state = 91;
 //BA.debugLineNum = 2191;BA.debugLine="DetermineTimeText.Text = \"Controllerò nuovi avvi";
parent.mostCurrent._determinetimetext.setText(BA.ObjectToCharSequence("Controllerò nuovi avvisi ogni "+BA.NumberToString(_lettura)+" minuti"));
 if (true) break;

case 88:
//C
this.state = 91;
 //BA.debugLineNum = 2193;BA.debugLine="DetermineTimeText.Text = \"Controllerò nuovi avvi";
parent.mostCurrent._determinetimetext.setText(BA.ObjectToCharSequence("Controllerò nuovi avvisi ogni ora e mezza"));
 if (true) break;

case 90:
//C
this.state = 91;
 //BA.debugLineNum = 2195;BA.debugLine="DetermineTimeText.Text = \"Controllerò nuovi avvi";
parent.mostCurrent._determinetimetext.setText(BA.ObjectToCharSequence("Controllerò nuovi avvisi ogni "+BA.NumberToString((_lettura/(double)60))+" ore"));
 if (true) break;
;
 //BA.debugLineNum = 2198;BA.debugLine="If checknotice.Checked = False And checkcircolari";

case 91:
//if
this.state = 96;
if (parent.mostCurrent._checknotice.getChecked()==anywheresoftware.b4a.keywords.Common.False && parent.mostCurrent._checkcircolari.getChecked()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 93;
;}if (true) break;

case 93:
//C
this.state = 96;
parent.mostCurrent._determinetime.setEnabled(anywheresoftware.b4a.keywords.Common.False);
if (true) break;

case 96:
//C
this.state = -1;
;
 //BA.debugLineNum = 2200;BA.debugLine="LoadSet = False";
parent._loadset = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 2203;BA.debugLine="Dim ad As AnimationData";
_ad = new cantone.appmobile.starter._animationdata();
 //BA.debugLineNum = 2204;BA.debugLine="ad.CLV = CLV3";
_ad.CLV /*b4a.example3.customlistview*/  = parent.mostCurrent._clv3;
 //BA.debugLineNum = 2205;BA.debugLine="Wait For (CallSub3(Starter, \"AnimazioneCLV\", ad,";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"AnimazioneCLV",(Object)(_ad),main.getObject()));
this.state = 97;
return;
case 97:
//C
this.state = -1;
;
 //BA.debugLineNum = 2206;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static String  _checkupdate_click() throws Exception{
anywheresoftware.b4a.phone.Phone.PhoneIntents _p = null;
 //BA.debugLineNum = 2447;BA.debugLine="Sub Checkupdate_Click";
 //BA.debugLineNum = 2449;BA.debugLine="Try";
try { //BA.debugLineNum = 2450;BA.debugLine="Dim p As PhoneIntents";
_p = new anywheresoftware.b4a.phone.Phone.PhoneIntents();
 //BA.debugLineNum = 2451;BA.debugLine="StartActivity(p.OpenBrowser(\"https://play.google";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_p.OpenBrowser("https://play.google.com/store/apps/details?id=cantone.appmobile")));
 //BA.debugLineNum = 2452;BA.debugLine="Return";
if (true) return "";
 } 
       catch (Exception e6) {
			processBA.setLastException(e6); //BA.debugLineNum = 2454;BA.debugLine="snackshow(\"Errore durante l'Apertura del Play St";
_snackshow("Errore durante l'Apertura del Play Store ...",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 2455;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("44718600",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 };
 //BA.debugLineNum = 2457;BA.debugLine="End Sub";
return "";
}
public static String  _chiuditutto() throws Exception{
 //BA.debugLineNum = 1266;BA.debugLine="Sub ChiudiTutto";
 //BA.debugLineNum = 1267;BA.debugLine="If Starter.inchiusura = False Then CallSub(Starte";
if (mostCurrent._starter._inchiusura /*boolean*/ ==anywheresoftware.b4a.keywords.Common.False) { 
anywheresoftware.b4a.keywords.Common.CallSubNew(processBA,(Object)(mostCurrent._starter.getObject()),"forzachiusura");};
 //BA.debugLineNum = 1269;BA.debugLine="latestdialog = \"\"";
mostCurrent._latestdialog = "";
 //BA.debugLineNum = 1270;BA.debugLine="page = 0";
_page = (int) (0);
 //BA.debugLineNum = 1271;BA.debugLine="pagenotizia = 0";
_pagenotizia = (int) (0);
 //BA.debugLineNum = 1272;BA.debugLine="If listaeventi.IsInitialized Then listaeventi.Cle";
if (mostCurrent._listaeventi.IsInitialized()) { 
mostCurrent._listaeventi.Clear();};
 //BA.debugLineNum = 1273;BA.debugLine="If indirizzi.IsInitialized = True Then indirizzi.";
if (mostCurrent._indirizzi.IsInitialized()==anywheresoftware.b4a.keywords.Common.True) { 
mostCurrent._indirizzi.Clear();};
 //BA.debugLineNum = 1274;BA.debugLine="Try";
try { //BA.debugLineNum = 1275;BA.debugLine="If PC.IsInitialized Then PC.Pages.Clear";
if (mostCurrent._pc.getIsInitialized()) { 
mostCurrent._pc.getPages().Clear();};
 } 
       catch (Exception e10) {
			processBA.setLastException(e10); //BA.debugLineNum = 1277;BA.debugLine="Log(\"Errore pulizia PageContainer durante la chi";
anywheresoftware.b4a.keywords.Common.LogImpl("42359307","Errore pulizia PageContainer durante la chiusura",0);
 };
 //BA.debugLineNum = 1279;BA.debugLine="Try";
try { //BA.debugLineNum = 1280;BA.debugLine="PanelRecentEvents2.RemoveView";
mostCurrent._panelrecentevents2.RemoveView();
 } 
       catch (Exception e15) {
			processBA.setLastException(e15); //BA.debugLineNum = 1282;BA.debugLine="Log(\"Errore pulizia PanelRecentEvents2 durante l";
anywheresoftware.b4a.keywords.Common.LogImpl("42359312","Errore pulizia PanelRecentEvents2 durante la chiusura",0);
 };
 //BA.debugLineNum = 1284;BA.debugLine="got = False";
_got = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1285;BA.debugLine="Try";
try { //BA.debugLineNum = 1286;BA.debugLine="CLV1.Clear";
mostCurrent._clv1._clear();
 } 
       catch (Exception e21) {
			processBA.setLastException(e21); //BA.debugLineNum = 1288;BA.debugLine="Log(\"Errore pulizia CLV1 durante la chiusura\")";
anywheresoftware.b4a.keywords.Common.LogImpl("42359318","Errore pulizia CLV1 durante la chiusura",0);
 };
 //BA.debugLineNum = 1290;BA.debugLine="Try";
try { //BA.debugLineNum = 1291;BA.debugLine="PanelLoad.RemoveAllViews";
mostCurrent._panelload.RemoveAllViews();
 } 
       catch (Exception e26) {
			processBA.setLastException(e26); //BA.debugLineNum = 1293;BA.debugLine="Log(\"Errore pulizia PanelLoad durante la chiusur";
anywheresoftware.b4a.keywords.Common.LogImpl("42359323","Errore pulizia PanelLoad durante la chiusura",0);
 };
 //BA.debugLineNum = 1295;BA.debugLine="End Sub";
return "";
}
public static String  _circolaripanel2_click() throws Exception{
 //BA.debugLineNum = 856;BA.debugLine="Sub CircolariPanel2_Click";
 //BA.debugLineNum = 857;BA.debugLine="ScegliElementi.CheckedItem = 2";
mostCurrent._sceglielementi.setCheckedItem((int) (2));
 //BA.debugLineNum = 858;BA.debugLine="DSBottomNavigationView1.CheckedItem = 2";
mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (2));
 //BA.debugLineNum = 859;BA.debugLine="End Sub";
return "";
}
public static String  _classdecode(String _class) throws Exception{
String _hei = "";
 //BA.debugLineNum = 3404;BA.debugLine="Sub ClassDecode(Class As String) As String";
 //BA.debugLineNum = 3405;BA.debugLine="Dim hei As String = Class";
_hei = _class;
 //BA.debugLineNum = 3406;BA.debugLine="hei = hei.Replace(\"[$\",\"\")";
_hei = _hei.replace("[$","");
 //BA.debugLineNum = 3407;BA.debugLine="hei = hei.Replace(\"]\",\"\")";
_hei = _hei.replace("]","");
 //BA.debugLineNum = 3408;BA.debugLine="Return hei.ToUpperCase";
if (true) return _hei.toUpperCase();
 //BA.debugLineNum = 3409;BA.debugLine="End Sub";
return "";
}
public static String  _classicstyle_click() throws Exception{
 //BA.debugLineNum = 2425;BA.debugLine="Sub ClassicStyle_Click";
 //BA.debugLineNum = 2426;BA.debugLine="If mode = \"classic\" Then";
if ((mostCurrent._mode).equals("classic")) { 
 //BA.debugLineNum = 2427;BA.debugLine="snackshow(\"Lo Stile Classico è stato già applica";
_snackshow("Lo Stile Classico è stato già applicato!",anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2428;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 2430;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"style\", \"";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","style","classic");
 //BA.debugLineNum = 2431;BA.debugLine="page = 0";
_page = (int) (0);
 //BA.debugLineNum = 2432;BA.debugLine="pagenotizia = 0";
_pagenotizia = (int) (0);
 //BA.debugLineNum = 2433;BA.debugLine="RecreateActivity";
_recreateactivity();
 //BA.debugLineNum = 2434;BA.debugLine="End Sub";
return "";
}
public static void  _closetutorial_click() throws Exception{
ResumableSub_CloseTutorial_Click rsub = new ResumableSub_CloseTutorial_Click(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_CloseTutorial_Click extends BA.ResumableSub {
public ResumableSub_CloseTutorial_Click(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;
int _index = 0;
String _tempview = "";
cantone.appmobile.starter._animationdata _ad = null;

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
 //BA.debugLineNum = 2486;BA.debugLine="Dim index As Int = CurrentCLV.GetItemFromView(Sen";
_index = parent.mostCurrent._currentclv._getitemfromview((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA))));
 //BA.debugLineNum = 2487;BA.debugLine="Dim tempview As String = recentview";
_tempview = parent.mostCurrent._recentview;
 //BA.debugLineNum = 2490;BA.debugLine="Dim ad As AnimationData";
_ad = new cantone.appmobile.starter._animationdata();
 //BA.debugLineNum = 2491;BA.debugLine="ad.CLV = CurrentCLV";
_ad.CLV /*b4a.example3.customlistview*/  = parent.mostCurrent._currentclv;
 //BA.debugLineNum = 2492;BA.debugLine="ad.inverso = True";
_ad.inverso /*boolean*/  = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 2493;BA.debugLine="ad.Massimo = 1";
_ad.Massimo /*int*/  = (int) (1);
 //BA.debugLineNum = 2494;BA.debugLine="ad.Inizio = index + 1";
_ad.Inizio /*int*/  = (int) (_index+1);
 //BA.debugLineNum = 2495;BA.debugLine="ad.tempoanimazione = 400";
_ad.tempoanimazione /*int*/  = (int) (400);
 //BA.debugLineNum = 2496;BA.debugLine="ad.temposuccessivo = 400";
_ad.temposuccessivo /*int*/  = (int) (400);
 //BA.debugLineNum = 2497;BA.debugLine="Wait For (CallSub3(Starter, \"AnimazioneCLV\", ad,";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"AnimazioneCLV",(Object)(_ad),main.getObject()));
this.state = 13;
return;
case 13:
//C
this.state = 1;
;
 //BA.debugLineNum = 2498;BA.debugLine="If recentview <> tempview Then Return";
if (true) break;

case 1:
//if
this.state = 6;
if ((parent.mostCurrent._recentview).equals(_tempview) == false) { 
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
 //BA.debugLineNum = 2500;BA.debugLine="Try";
if (true) break;

case 7:
//try
this.state = 12;
this.catchState = 11;
this.state = 9;
if (true) break;

case 9:
//C
this.state = 12;
this.catchState = 11;
 //BA.debugLineNum = 2501;BA.debugLine="CurrentCLV.RemoveAt(index)";
parent.mostCurrent._currentclv._removeat(_index);
 //BA.debugLineNum = 2502;BA.debugLine="TutorialPanel.Visible = False";
parent.mostCurrent._tutorialpanel.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2505;BA.debugLine="Codici.WriteCustomSettings(\"settings\", SetTutori";
parent.mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings",_settutorialname(),"true");
 if (true) break;

case 11:
//C
this.state = 12;
this.catchState = 0;
 //BA.debugLineNum = 2507;BA.debugLine="Log(\"Si è verificato un errore durante la cancel";
anywheresoftware.b4a.keywords.Common.LogImpl("44915222","Si è verificato un errore durante la cancellazione del Tutorial!",0);
 //BA.debugLineNum = 2508;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("44915223",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 if (true) break;
if (true) break;

case 12:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 2510;BA.debugLine="End Sub";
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
public static String  _clv1_reachend() throws Exception{
 //BA.debugLineNum = 2549;BA.debugLine="Sub CLV1_ReachEnd";
 //BA.debugLineNum = 2551;BA.debugLine="If scrollato = False Then";
if (_scrollato==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 2552;BA.debugLine="scrollato = True";
_scrollato = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 2553;BA.debugLine="Log(\"Provo a caricare Altre Informazioni [\" & nu";
anywheresoftware.b4a.keywords.Common.LogImpl("45177348","Provo a caricare Altre Informazioni ["+BA.NumberToString(_numeroarticoliperpage)+"]"+" Valore Corrente page="+BA.NumberToString(_page),0);
 //BA.debugLineNum = 2554;BA.debugLine="LoadTimer.Initialize(\"LoadTimer\",100)";
_loadtimer.Initialize(processBA,"LoadTimer",(long) (100));
 //BA.debugLineNum = 2555;BA.debugLine="LoadTimer.Enabled = True";
_loadtimer.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 };
 //BA.debugLineNum = 2557;BA.debugLine="End Sub";
return "";
}
public static String  _contactme_click() throws Exception{
anywheresoftware.b4a.phone.Phone.Email _msg = null;
anywheresoftware.b4a.objects.IntentWrapper _intent1 = null;
String _intento = "";
anywheresoftware.b4a.phone.PackageManagerWrapper _pm = null;
String _em = "";
anywheresoftware.b4a.objects.collections.List _trova = null;
 //BA.debugLineNum = 2805;BA.debugLine="Sub ContactMe_Click";
 //BA.debugLineNum = 2806;BA.debugLine="Dim msg As Email";
_msg = new anywheresoftware.b4a.phone.Phone.Email();
 //BA.debugLineNum = 2807;BA.debugLine="Dim intent1 As Intent";
_intent1 = new anywheresoftware.b4a.objects.IntentWrapper();
 //BA.debugLineNum = 2808;BA.debugLine="Dim intento As String";
_intento = "";
 //BA.debugLineNum = 2809;BA.debugLine="Dim pm As PackageManager";
_pm = new anywheresoftware.b4a.phone.PackageManagerWrapper();
 //BA.debugLineNum = 2810;BA.debugLine="For Each em As String In pm.QueryIntentActivities";
{
final anywheresoftware.b4a.BA.IterableList group5 = _pm.QueryIntentActivities(_msg.GetIntent());
final int groupLen5 = group5.getSize()
;int index5 = 0;
;
for (; index5 < groupLen5;index5++){
_em = BA.ObjectToString(group5.Get(index5));
 //BA.debugLineNum = 2811;BA.debugLine="Dim trova As List = Regex.Split(\"ComposeActivity";
_trova = new anywheresoftware.b4a.objects.collections.List();
_trova = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("ComposeActivityGmail",_em));
 //BA.debugLineNum = 2812;BA.debugLine="If trova.Size > 1 Then";
if (_trova.getSize()>1) { 
 //BA.debugLineNum = 2813;BA.debugLine="intento = em";
_intento = _em;
 //BA.debugLineNum = 2814;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 //BA.debugLineNum = 2818;BA.debugLine="msg.Subject=\"Problemi su Cantone APP Mobile\"";
_msg.Subject = "Problemi su Cantone APP Mobile";
 //BA.debugLineNum = 2819;BA.debugLine="msg.Body= \"Descrivi qui il Problema riscontrato..";
_msg.Body = "Descrivi qui il Problema riscontrato...";
 //BA.debugLineNum = 2820;BA.debugLine="msg.To.Add(\"luca.tartaglia01@gmail.com\")";
_msg.To.Add((Object)("luca.tartaglia01@gmail.com"));
 //BA.debugLineNum = 2821;BA.debugLine="intent1 = msg.GetIntent";
_intent1.setObject((android.content.Intent)(_msg.GetIntent()));
 //BA.debugLineNum = 2822;BA.debugLine="intent1.SetComponent(intento)";
_intent1.SetComponent(_intento);
 //BA.debugLineNum = 2823;BA.debugLine="Try";
try { //BA.debugLineNum = 2824;BA.debugLine="StartActivity(intent1)";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_intent1.getObject()));
 } 
       catch (Exception e20) {
			processBA.setLastException(e20); //BA.debugLineNum = 2826;BA.debugLine="snackshow(\"Non hai Gmail Installato! Contatta lu";
_snackshow("Non hai Gmail Installato! Contatta luca.tartaglia01@gmail.com",anywheresoftware.b4a.keywords.Common.True);
 };
 //BA.debugLineNum = 2828;BA.debugLine="End Sub";
return "";
}
public static String  _controllanotifica() throws Exception{
anywheresoftware.b4a.objects.IntentWrapper _in = null;
String _intento = "";
 //BA.debugLineNum = 1196;BA.debugLine="Sub ControllaNotifica";
 //BA.debugLineNum = 1197;BA.debugLine="Try";
try { //BA.debugLineNum = 1198;BA.debugLine="Dim in As Intent = Activity.GetStartingIntent";
_in = new anywheresoftware.b4a.objects.IntentWrapper();
_in = mostCurrent._activity.GetStartingIntent();
 //BA.debugLineNum = 1199;BA.debugLine="If in.IsInitialized Then";
if (_in.IsInitialized()) { 
 //BA.debugLineNum = 1200;BA.debugLine="If in.HasExtra(\"Notification_Tag\") Then";
if (_in.HasExtra("Notification_Tag")) { 
 //BA.debugLineNum = 1201;BA.debugLine="Dim intento As String = in.GetExtra(\"Notificat";
_intento = BA.ObjectToString(_in.GetExtra("Notification_Tag"));
 //BA.debugLineNum = 1202;BA.debugLine="CancellaNotifiche";
_cancellanotifiche();
 //BA.debugLineNum = 1203;BA.debugLine="Notifiche_Cantone.startingintento = True";
mostCurrent._notifiche_cantone._startingintento /*boolean*/  = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 1204;BA.debugLine="If intento <> \"eventinotifica\" Then ResettaCir";
if ((_intento).equals("eventinotifica") == false) { 
_resettacircolari();};
 //BA.debugLineNum = 1205;BA.debugLine="gotoAction(intento)";
_gotoaction(_intento);
 };
 };
 } 
       catch (Exception e13) {
			processBA.setLastException(e13); //BA.debugLineNum = 1209;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42162701",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 1210;BA.debugLine="Log(\"Errore controllo Intent per Notifica\")";
anywheresoftware.b4a.keywords.Common.LogImpl("42162702","Errore controllo Intent per Notifica",0);
 };
 //BA.debugLineNum = 1212;BA.debugLine="End Sub";
return "";
}
public static anywheresoftware.b4a.objects.PanelWrapper  _createavviso(int _width,String _title,String _idate,String _descrizione,String _immagine) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
int _height = 0;
anywheresoftware.b4a.objects.PanelWrapper _panelboh = null;
anywheresoftware.b4a.objects.StringUtils _su = null;
int _diff = 0;
 //BA.debugLineNum = 1840;BA.debugLine="Private Sub CreateAvviso(Width As Int, Title As St";
 //BA.debugLineNum = 1841;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = _xui.CreatePanel(processBA,"");
 //BA.debugLineNum = 1842;BA.debugLine="Dim height As Int = 190dip";
_height = anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (190));
 //BA.debugLineNum = 1843;BA.debugLine="If GetDeviceLayoutValues.ApproximateScreenSize <";
if (anywheresoftware.b4a.keywords.Common.GetDeviceLayoutValues(mostCurrent.activityBA).getApproximateScreenSize()<4.5) { 
_height = (int) (_height+30);};
 //BA.debugLineNum = 1844;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, Width, height)";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),_width,_height);
 //BA.debugLineNum = 1845;BA.debugLine="p.LoadLayout(\"CardAvviso\")";
_p.LoadLayout("CardAvviso",mostCurrent.activityBA);
 //BA.debugLineNum = 1847;BA.debugLine="Dim Panelboh As Panel = lblAvviso.Parent";
_panelboh = new anywheresoftware.b4a.objects.PanelWrapper();
_panelboh.setObject((android.view.ViewGroup)(mostCurrent._lblavviso.getParent()));
 //BA.debugLineNum = 1849;BA.debugLine="If Title = \"loading\" Then";
if ((_title).equals("loading")) { 
 //BA.debugLineNum = 1850;BA.debugLine="PanelAvvisoLoad.Visible = True";
mostCurrent._panelavvisoload.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1851;BA.debugLine="Panelboh.Visible = False";
_panelboh.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1852;BA.debugLine="PanelAvvisoLoad.BringToFront";
mostCurrent._panelavvisoload.BringToFront();
 //BA.debugLineNum = 1853;BA.debugLine="Return p";
if (true) return (anywheresoftware.b4a.objects.PanelWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.PanelWrapper(), (android.view.ViewGroup)(_p.getObject()));
 };
 //BA.debugLineNum = 1856;BA.debugLine="lblTitle.Text = Title";
mostCurrent._lbltitle.setText(BA.ObjectToCharSequence(_title));
 //BA.debugLineNum = 1857;BA.debugLine="lblDate.text = IDate";
mostCurrent._lbldate.setText(BA.ObjectToCharSequence(_idate));
 //BA.debugLineNum = 1858;BA.debugLine="lblAvviso.Text = descrizione";
mostCurrent._lblavviso.setText(BA.ObjectToCharSequence(_descrizione));
 //BA.debugLineNum = 1860;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 1861;BA.debugLine="Dim diff As Int = su.MeasureMultilineTextHeight(l";
_diff = (int) (_su.MeasureMultilineTextHeight((android.widget.TextView)(mostCurrent._lblavviso.getObject()),BA.ObjectToCharSequence(mostCurrent._lblavviso.getText()))-mostCurrent._lblavviso.getHeight());
 //BA.debugLineNum = 1862;BA.debugLine="lblAvviso.Height = su.MeasureMultilineTextHeight(";
mostCurrent._lblavviso.setHeight(_su.MeasureMultilineTextHeight((android.widget.TextView)(mostCurrent._lblavviso.getObject()),BA.ObjectToCharSequence(mostCurrent._lblavviso.getText())));
 //BA.debugLineNum = 1863;BA.debugLine="diff = diff + 10dip";
_diff = (int) (_diff+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (10)));
 //BA.debugLineNum = 1864;BA.debugLine="Panelboh.Height = diff + Panelboh.height";
_panelboh.setHeight((int) (_diff+_panelboh.getHeight()));
 //BA.debugLineNum = 1865;BA.debugLine="p.SetLayoutAnimated(0,0,0,Width,diff + height)";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),_width,(int) (_diff+_height));
 //BA.debugLineNum = 1867;BA.debugLine="If immagine <> \"\" Then";
if ((_immagine).equals("") == false) { 
 //BA.debugLineNum = 1868;BA.debugLine="ImageAvviso.Tag = immagine";
mostCurrent._imageavviso.setTag((Object)(_immagine));
 //BA.debugLineNum = 1869;BA.debugLine="ApplicaImmagine(immagine, ImageAvviso, ProgressB";
_applicaimmagine(_immagine,mostCurrent._imageavviso,mostCurrent._progressbaravviso);
 }else {
 //BA.debugLineNum = 1871;BA.debugLine="lblTitle.Width = lblAvviso.Width";
mostCurrent._lbltitle.setWidth(mostCurrent._lblavviso.getWidth());
 //BA.debugLineNum = 1872;BA.debugLine="lblDate.Width = lblAvviso.Width";
mostCurrent._lbldate.setWidth(mostCurrent._lblavviso.getWidth());
 //BA.debugLineNum = 1873;BA.debugLine="ImageAvviso.Visible = False";
mostCurrent._imageavviso.setVisible(anywheresoftware.b4a.keywords.Common.False);
 };
 //BA.debugLineNum = 1877;BA.debugLine="Return p";
if (true) return (anywheresoftware.b4a.objects.PanelWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.PanelWrapper(), (android.view.ViewGroup)(_p.getObject()));
 //BA.debugLineNum = 1878;BA.debugLine="End Sub";
return null;
}
public static anywheresoftware.b4a.objects.PanelWrapper  _createevent(String _titolo,String _data,String _descrizione,String _luogo,String _categoria,String _modalita,int _number) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
anywheresoftware.b4a.objects.StringUtils _su = null;
 //BA.debugLineNum = 787;BA.debugLine="Private Sub CreateEvent(Titolo As String, Data As";
 //BA.debugLineNum = 788;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = _xui.CreatePanel(processBA,"");
 //BA.debugLineNum = 789;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, PanelRecentEvents2.W";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),mostCurrent._panelrecentevents2.getWidth(),mostCurrent._panelrecentevents2.getHeight());
 //BA.debugLineNum = 791;BA.debugLine="If modalita = \"set\" Then";
if ((_modalita).equals("set")) { 
 //BA.debugLineNum = 792;BA.debugLine="p.LoadLayout(\"CardEvento\")";
_p.LoadLayout("CardEvento",mostCurrent.activityBA);
 }else {
 //BA.debugLineNum = 794;BA.debugLine="p.LoadLayout(\"CardEvento2\")";
_p.LoadLayout("CardEvento2",mostCurrent.activityBA);
 };
 //BA.debugLineNum = 797;BA.debugLine="Select modalita";
switch (BA.switchObjectToInt(_modalita,"set","loading","error","none")) {
case 0: {
 //BA.debugLineNum = 799;BA.debugLine="If categoria = \"Scuola\" Then IconaEvento.Text =";
if ((_categoria).equals("Scuola")) { 
mostCurrent._iconaevento.setText(BA.ObjectToCharSequence(anywheresoftware.b4a.keywords.Common.Chr((int) (0xe88a))));};
 //BA.debugLineNum = 800;BA.debugLine="If categoria = \"Docenti\" Then IconaEvento.Text";
if ((_categoria).equals("Docenti")) { 
mostCurrent._iconaevento.setText(BA.ObjectToCharSequence(anywheresoftware.b4a.keywords.Common.Chr((int) (0xe85e))));};
 //BA.debugLineNum = 801;BA.debugLine="If categoria = \"Studenti\" Then IconaEvento.Text";
if ((_categoria).equals("Studenti")) { 
mostCurrent._iconaevento.setText(BA.ObjectToCharSequence(anywheresoftware.b4a.keywords.Common.Chr((int) (0xe865))));};
 //BA.debugLineNum = 803;BA.debugLine="TitoloEvento.Text = Titolo";
mostCurrent._titoloevento.setText(BA.ObjectToCharSequence(_titolo));
 //BA.debugLineNum = 804;BA.debugLine="DataEvento.text = Data";
mostCurrent._dataevento.setText(BA.ObjectToCharSequence(_data));
 //BA.debugLineNum = 805;BA.debugLine="DescrizioneEvento.Text = Descrizione";
mostCurrent._descrizioneevento.setText(BA.ObjectToCharSequence(_descrizione));
 //BA.debugLineNum = 806;BA.debugLine="NumeroEvento.Text = categoria & \" #\" & Number";
mostCurrent._numeroevento.setText(BA.ObjectToCharSequence(_categoria+" #"+BA.NumberToString(_number)));
 //BA.debugLineNum = 807;BA.debugLine="LuogoEvento.Text = LuogoEvento.Text & Luogo";
mostCurrent._luogoevento.setText(BA.ObjectToCharSequence(mostCurrent._luogoevento.getText()+_luogo));
 //BA.debugLineNum = 808;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 809;BA.debugLine="If su.MeasureMultilineTextHeight(DescrizioneEve";
if (_su.MeasureMultilineTextHeight((android.widget.TextView)(mostCurrent._descrizioneevento.getObject()),BA.ObjectToCharSequence(mostCurrent._descrizioneevento.getText()))>mostCurrent._descrizioneevento.getHeight()) { 
 //BA.debugLineNum = 810;BA.debugLine="ReadMoreEvent.Visible = True";
mostCurrent._readmoreevent.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 811;BA.debugLine="Codici.SetColorStateList(ReadMoreEvent, xui.Co";
mostCurrent._codici._setcolorstatelist /*String*/ (mostCurrent.activityBA,mostCurrent._readmoreevent,_xui.Color_LightGray,mostCurrent._readmoreevent.getTextColor());
 };
 //BA.debugLineNum = 814;BA.debugLine="TitoloEvento.TextSize = Codici.AdattaTesto(Tito";
mostCurrent._titoloevento.setTextSize((float) (mostCurrent._codici._adattatesto /*int*/ (mostCurrent.activityBA,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._titoloevento.getObject())),mostCurrent._titoloevento.getText())));
 //BA.debugLineNum = 815;BA.debugLine="LuogoEvento.TextSize = Codici.AdattaTesto(Luogo";
mostCurrent._luogoevento.setTextSize((float) (mostCurrent._codici._adattatesto /*int*/ (mostCurrent.activityBA,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._luogoevento.getObject())),mostCurrent._luogoevento.getText())));
 //BA.debugLineNum = 816;BA.debugLine="NumeroEvento.TextSize = Codici.AdattaTesto(Nume";
mostCurrent._numeroevento.setTextSize((float) (mostCurrent._codici._adattatesto /*int*/ (mostCurrent.activityBA,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._numeroevento.getObject())),mostCurrent._numeroevento.getText())));
 break; }
case 1: {
 //BA.debugLineNum = 818;BA.debugLine="DescrizioneEvento.Text = \"Scarico gli eventi ..";
mostCurrent._descrizioneevento.setText(BA.ObjectToCharSequence("Scarico gli eventi ..."));
 //BA.debugLineNum = 819;BA.debugLine="TitoloEvento.Text = \"\"";
mostCurrent._titoloevento.setText(BA.ObjectToCharSequence(""));
 break; }
case 2: {
 //BA.debugLineNum = 821;BA.debugLine="DescrizioneEvento.Text = \"C'è stato un errore\"";
mostCurrent._descrizioneevento.setText(BA.ObjectToCharSequence("C'è stato un errore"));
 //BA.debugLineNum = 822;BA.debugLine="TitoloEvento.Text = Chr(0xF273)";
mostCurrent._titoloevento.setText(BA.ObjectToCharSequence(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf273))));
 break; }
case 3: {
 //BA.debugLineNum = 824;BA.debugLine="DescrizioneEvento.Text = \"Nessun Evento program";
mostCurrent._descrizioneevento.setText(BA.ObjectToCharSequence("Nessun Evento programmato!"));
 //BA.debugLineNum = 825;BA.debugLine="TitoloEvento.Text = Chr(0xF274)";
mostCurrent._titoloevento.setText(BA.ObjectToCharSequence(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf274))));
 break; }
}
;
 //BA.debugLineNum = 828;BA.debugLine="Return p";
if (true) return (anywheresoftware.b4a.objects.PanelWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.PanelWrapper(), (android.view.ViewGroup)(_p.getObject()));
 //BA.debugLineNum = 829;BA.debugLine="End Sub";
return null;
}
public static anywheresoftware.b4a.objects.PanelWrapper  _createitem(int _width,String _title,String _idate,String _descrizione) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
int _height = 0;
anywheresoftware.b4a.objects.collections.List _strlinea = null;
int _line = 0;
anywheresoftware.b4a.objects.PanelWrapper _pannello = null;
anywheresoftware.b4a.objects.StringUtils _su = null;
int _jij = 0;
 //BA.debugLineNum = 1769;BA.debugLine="Private Sub CreateItem(Width As Int, Title As Stri";
 //BA.debugLineNum = 1770;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = _xui.CreatePanel(processBA,"");
 //BA.debugLineNum = 1771;BA.debugLine="Dim height As Int = 230dip";
_height = anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (230));
 //BA.debugLineNum = 1772;BA.debugLine="If GetDeviceLayoutValues.ApproximateScreenSize <";
if (anywheresoftware.b4a.keywords.Common.GetDeviceLayoutValues(mostCurrent.activityBA).getApproximateScreenSize()<4.5) { 
_height = (int) (_height+30);};
 //BA.debugLineNum = 1773;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, Width, height)";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),_width,_height);
 //BA.debugLineNum = 1774;BA.debugLine="p.LoadLayout(\"Card1\")";
_p.LoadLayout("Card1",mostCurrent.activityBA);
 //BA.debugLineNum = 1776;BA.debugLine="lblTitle.Text = Title";
mostCurrent._lbltitle.setText(BA.ObjectToCharSequence(_title));
 //BA.debugLineNum = 1777;BA.debugLine="lblDate.text = IDate";
mostCurrent._lbldate.setText(BA.ObjectToCharSequence(_idate));
 //BA.debugLineNum = 1778;BA.debugLine="lblAction1.Text = Chr(0xF06E) & \" Visualizza\"";
mostCurrent._lblaction1.setText(BA.ObjectToCharSequence(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf06e)))+" Visualizza"));
 //BA.debugLineNum = 1779;BA.debugLine="lblAction2.Text = \"Agg. ai Preferiti \" & Chr(0xF0";
mostCurrent._lblaction2.setText(BA.ObjectToCharSequence("Agg. ai Preferiti "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf097)))));
 //BA.debugLineNum = 1780;BA.debugLine="lblDescrizione.Text = Descrizione";
mostCurrent._lbldescrizione.setText(BA.ObjectToCharSequence(_descrizione));
 //BA.debugLineNum = 1782;BA.debugLine="If Descrizione.Replace(\" \", \"\").Trim = \"\" Then lb";
if ((_descrizione.replace(" ","").trim()).equals("")) { 
mostCurrent._lbldescrizione.setText(BA.ObjectToCharSequence("Nessuna descrizione disponibile per quest'articolo."));};
 //BA.debugLineNum = 1785;BA.debugLine="If Codici.CheckPreferito(indirizzi.Get(selected))";
if (mostCurrent._codici._checkpreferito /*boolean*/ (mostCurrent.activityBA,BA.ObjectToString(mostCurrent._indirizzi.Get(_selected)))) { 
mostCurrent._lblaction2.setText(BA.ObjectToCharSequence("Rimuovi Preferito "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf02e)))));};
 //BA.debugLineNum = 1788;BA.debugLine="Try";
try { //BA.debugLineNum = 1789;BA.debugLine="If File.Exists(File.DirInternal,\"seen\") = True A";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"seen")==anywheresoftware.b4a.keywords.Common.True && (mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","noseen")).equals("true") == false) { 
 //BA.debugLineNum = 1790;BA.debugLine="Dim strLinea As List = File.ReadList(File.DirIn";
_strlinea = new anywheresoftware.b4a.objects.collections.List();
_strlinea = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"seen");
 //BA.debugLineNum = 1791;BA.debugLine="For line = 1 To strLinea.Size";
{
final int step16 = 1;
final int limit16 = _strlinea.getSize();
_line = (int) (1) ;
for (;_line <= limit16 ;_line = _line + step16 ) {
 //BA.debugLineNum = 1792;BA.debugLine="If strLinea.Get(line - 1) = indirizzi.Get(sele";
if ((_strlinea.Get((int) (_line-1))).equals(mostCurrent._indirizzi.Get(_selected))) { 
 //BA.debugLineNum = 1793;BA.debugLine="lblTitle.Typeface = Typeface.CreateNew(Typefa";
mostCurrent._lbltitle.setTypeface(anywheresoftware.b4a.keywords.Common.Typeface.CreateNew(anywheresoftware.b4a.keywords.Common.Typeface.DEFAULT,anywheresoftware.b4a.keywords.Common.Typeface.STYLE_NORMAL));
 //BA.debugLineNum = 1794;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 };
 } 
       catch (Exception e24) {
			processBA.setLastException(e24); //BA.debugLineNum = 1799;BA.debugLine="Log(\"Errore Caricamento Visualizzato in Notizie";
anywheresoftware.b4a.keywords.Common.LogImpl("42949150","Errore Caricamento Visualizzato in Notizie / Circolari !",0);
 //BA.debugLineNum = 1800;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42949151",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 };
 //BA.debugLineNum = 1805;BA.debugLine="Codici.SetColorStateList(lblAction1, xui.Color_Li";
mostCurrent._codici._setcolorstatelist /*String*/ (mostCurrent.activityBA,mostCurrent._lblaction1,_xui.Color_LightGray,mostCurrent._lblaction1.getTextColor());
 //BA.debugLineNum = 1806;BA.debugLine="Codici.SetColorStateList(lblAction2, xui.Color_Li";
mostCurrent._codici._setcolorstatelist /*String*/ (mostCurrent.activityBA,mostCurrent._lblaction2,_xui.Color_LightGray,mostCurrent._lblaction2.getTextColor());
 //BA.debugLineNum = 1809;BA.debugLine="Dim Pannello As Panel = lblTitle.Parent";
_pannello = new anywheresoftware.b4a.objects.PanelWrapper();
_pannello.setObject((android.view.ViewGroup)(mostCurrent._lbltitle.getParent()));
 //BA.debugLineNum = 1812;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 1813;BA.debugLine="If lblDescrizione.Height > su.MeasureMultilineTex";
if (mostCurrent._lbldescrizione.getHeight()>_su.MeasureMultilineTextHeight((android.widget.TextView)(mostCurrent._lbldescrizione.getObject()),BA.ObjectToCharSequence(mostCurrent._lbldescrizione.getText()))) { 
 //BA.debugLineNum = 1814;BA.debugLine="Dim jij As Int = lblDescrizione.Height";
_jij = mostCurrent._lbldescrizione.getHeight();
 //BA.debugLineNum = 1815;BA.debugLine="lblDescrizione.Height = su.MeasureMultilineTextH";
mostCurrent._lbldescrizione.setHeight(_su.MeasureMultilineTextHeight((android.widget.TextView)(mostCurrent._lbldescrizione.getObject()),BA.ObjectToCharSequence(mostCurrent._lbldescrizione.getText())));
 //BA.debugLineNum = 1816;BA.debugLine="jij = jij - lblDescrizione.Height";
_jij = (int) (_jij-mostCurrent._lbldescrizione.getHeight());
 //BA.debugLineNum = 1817;BA.debugLine="Pannello.Height = Pannello.Height - jij";
_pannello.setHeight((int) (_pannello.getHeight()-_jij));
 //BA.debugLineNum = 1818;BA.debugLine="lblAction1.Top = lblAction1.Top - jij";
mostCurrent._lblaction1.setTop((int) (mostCurrent._lblaction1.getTop()-_jij));
 //BA.debugLineNum = 1819;BA.debugLine="lblAction2.Top = lblAction1.Top";
mostCurrent._lblaction2.setTop(mostCurrent._lblaction1.getTop());
 //BA.debugLineNum = 1820;BA.debugLine="p.Height = Pannello.Height + 20dip";
_p.setHeight((int) (_pannello.getHeight()+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (20))));
 }else if(mostCurrent._lbldescrizione.getHeight()<_su.MeasureMultilineTextHeight((android.widget.TextView)(mostCurrent._lbldescrizione.getObject()),BA.ObjectToCharSequence(mostCurrent._lbldescrizione.getText()))) { 
 //BA.debugLineNum = 1822;BA.debugLine="lblDescrizioneMore.Visible = True";
mostCurrent._lbldescrizionemore.setVisible(anywheresoftware.b4a.keywords.Common.True);
 };
 //BA.debugLineNum = 1825;BA.debugLine="If lblTitle.Height < su.MeasureMultilineTextHeigh";
if (mostCurrent._lbltitle.getHeight()<_su.MeasureMultilineTextHeight((android.widget.TextView)(mostCurrent._lbltitle.getObject()),BA.ObjectToCharSequence(mostCurrent._lbltitle.getText()))) { 
 //BA.debugLineNum = 1826;BA.debugLine="lblTitle.Height = su.MeasureMultilineTextHeight(";
mostCurrent._lbltitle.setHeight(_su.MeasureMultilineTextHeight((android.widget.TextView)(mostCurrent._lbltitle.getObject()),BA.ObjectToCharSequence(mostCurrent._lbltitle.getText())));
 //BA.debugLineNum = 1827;BA.debugLine="lblDate.Top = lblTitle.Height + 3dip";
mostCurrent._lbldate.setTop((int) (mostCurrent._lbltitle.getHeight()+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (3))));
 //BA.debugLineNum = 1828;BA.debugLine="lblDescrizione.Top = lblDate.Top + lblDate.Heigh";
mostCurrent._lbldescrizione.setTop((int) (mostCurrent._lbldate.getTop()+mostCurrent._lbldate.getHeight()));
 //BA.debugLineNum = 1829;BA.debugLine="lblDescrizioneMore.Top = (lblDescrizione.Top + l";
mostCurrent._lbldescrizionemore.setTop((int) ((mostCurrent._lbldescrizione.getTop()+mostCurrent._lbldescrizione.getHeight())-mostCurrent._lbldescrizionemore.getHeight()));
 //BA.debugLineNum = 1830;BA.debugLine="lblAction1.Top = lblDescrizione.Top + lblDescriz";
mostCurrent._lblaction1.setTop((int) (mostCurrent._lbldescrizione.getTop()+mostCurrent._lbldescrizione.getHeight()));
 //BA.debugLineNum = 1831;BA.debugLine="lblAction2.Top = lblAction1.Top";
mostCurrent._lblaction2.setTop(mostCurrent._lblaction1.getTop());
 //BA.debugLineNum = 1832;BA.debugLine="Pannello.Height = lblAction1.Top + lblAction1.He";
_pannello.setHeight((int) (mostCurrent._lblaction1.getTop()+mostCurrent._lblaction1.getHeight()+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (3))));
 //BA.debugLineNum = 1834;BA.debugLine="p.Height = Pannello.Height + 15dip";
_p.setHeight((int) (_pannello.getHeight()+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (15))));
 };
 //BA.debugLineNum = 1837;BA.debugLine="Return p";
if (true) return (anywheresoftware.b4a.objects.PanelWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.PanelWrapper(), (android.view.ViewGroup)(_p.getObject()));
 //BA.debugLineNum = 1838;BA.debugLine="End Sub";
return null;
}
public static anywheresoftware.b4a.objects.PanelWrapper  _createitem2(int _width,String _title,String _idate,int _numero,String _descrizione) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
int _height = 0;
String _extratext = "";
String[] _dividi = null;
anywheresoftware.b4a.objects.PanelWrapper _pannello = null;
anywheresoftware.b4a.objects.StringUtils _su = null;
int _lowerpoint = 0;
 //BA.debugLineNum = 1999;BA.debugLine="Private Sub CreateItem2(Width As Int, Title As Str";
 //BA.debugLineNum = 2000;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = _xui.CreatePanel(processBA,"");
 //BA.debugLineNum = 2001;BA.debugLine="Dim Height As Int = 280dip";
_height = anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (280));
 //BA.debugLineNum = 2002;BA.debugLine="If GetDeviceLayoutValues.ApproximateScreenSize <";
if (anywheresoftware.b4a.keywords.Common.GetDeviceLayoutValues(mostCurrent.activityBA).getApproximateScreenSize()<4.5) { 
_height = (int) (_height+30);};
 //BA.debugLineNum = 2003;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, Width, Height)";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),_width,_height);
 //BA.debugLineNum = 2004;BA.debugLine="p.LoadLayout(\"CardFav\")";
_p.LoadLayout("CardFav",mostCurrent.activityBA);
 //BA.debugLineNum = 2006;BA.debugLine="lblTitleFav.Text = Title";
mostCurrent._lbltitlefav.setText(BA.ObjectToCharSequence(_title));
 //BA.debugLineNum = 2007;BA.debugLine="lblDateFav.text = IDate";
mostCurrent._lbldatefav.setText(BA.ObjectToCharSequence(_idate));
 //BA.debugLineNum = 2008;BA.debugLine="lblAction1Fav.Text = Chr(0xF06E) & \" Visualizza\"";
mostCurrent._lblaction1fav.setText(BA.ObjectToCharSequence(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf06e)))+" Visualizza"));
 //BA.debugLineNum = 2009;BA.debugLine="lblAction2Fav.Text = \"Rimuovi Preferito \" & Chr(0";
mostCurrent._lblaction2fav.setText(BA.ObjectToCharSequence("Rimuovi Preferito "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf02e)))));
 //BA.debugLineNum = 2010;BA.debugLine="lblDescrizioneFav.Text = Descrizione";
mostCurrent._lbldescrizionefav.setText(BA.ObjectToCharSequence(_descrizione));
 //BA.debugLineNum = 2012;BA.debugLine="Dim extratext As String";
_extratext = "";
 //BA.debugLineNum = 2013;BA.debugLine="Dim dividi() As String = Regex.Split(\"\\|\", prefer";
_dividi = anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(mostCurrent._preferiti.Get((int) (mostCurrent._preferiti.getSize()-1))));
 //BA.debugLineNum = 2014;BA.debugLine="If dividi(0).Contains(\"/circolari/\") Then";
if (_dividi[(int) (0)].contains("/circolari/")) { 
 //BA.debugLineNum = 2015;BA.debugLine="extratext = extratext & Chr(0xF15C)";
_extratext = _extratext+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf15c)));
 }else {
 //BA.debugLineNum = 2017;BA.debugLine="extratext = extratext & Chr(0xF1EA)";
_extratext = _extratext+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf1ea)));
 };
 //BA.debugLineNum = 2019;BA.debugLine="If File.Exists(File.DirInternal, Codici.Determine";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),mostCurrent._codici._determineofflinetitle /*String*/ (mostCurrent.activityBA,_dividi[(int) (0)]))) { 
_extratext = _extratext+"  "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf0ab)));};
 //BA.debugLineNum = 2020;BA.debugLine="lblNumFav.text = Chr(0xF02E) & \" #\" & Numero & CR";
mostCurrent._lblnumfav.setText(BA.ObjectToCharSequence(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf02e)))+" #"+BA.NumberToString(_numero)+anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF+_extratext));
 //BA.debugLineNum = 2022;BA.debugLine="Codici.SetColorStateList(lblAction1Fav, xui.Color";
mostCurrent._codici._setcolorstatelist /*String*/ (mostCurrent.activityBA,mostCurrent._lblaction1fav,_xui.Color_LightGray,mostCurrent._lblaction1fav.getTextColor());
 //BA.debugLineNum = 2023;BA.debugLine="Codici.SetColorStateList(lblAction2Fav, xui.Color";
mostCurrent._codici._setcolorstatelist /*String*/ (mostCurrent.activityBA,mostCurrent._lblaction2fav,_xui.Color_LightGray,mostCurrent._lblaction2fav.getTextColor());
 //BA.debugLineNum = 2025;BA.debugLine="Dim Pannello As Panel = lblTitleFav.Parent";
_pannello = new anywheresoftware.b4a.objects.PanelWrapper();
_pannello.setObject((android.view.ViewGroup)(mostCurrent._lbltitlefav.getParent()));
 //BA.debugLineNum = 2028;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 2029;BA.debugLine="If lblDescrizioneFav.Height > su.MeasureMultiline";
if (mostCurrent._lbldescrizionefav.getHeight()>_su.MeasureMultilineTextHeight((android.widget.TextView)(mostCurrent._lbldescrizionefav.getObject()),BA.ObjectToCharSequence(mostCurrent._lbldescrizionefav.getText()))) { 
 //BA.debugLineNum = 2030;BA.debugLine="lblDescrizioneFav.Height = su.MeasureMultilineTe";
mostCurrent._lbldescrizionefav.setHeight(_su.MeasureMultilineTextHeight((android.widget.TextView)(mostCurrent._lbldescrizionefav.getObject()),BA.ObjectToCharSequence(mostCurrent._lbldescrizionefav.getText())));
 }else if(mostCurrent._lbldescrizionefav.getHeight()<_su.MeasureMultilineTextHeight((android.widget.TextView)(mostCurrent._lbldescrizionefav.getObject()),BA.ObjectToCharSequence(mostCurrent._lbldescrizionefav.getText()))) { 
 //BA.debugLineNum = 2032;BA.debugLine="lblDescrizioneMoreFav.Visible = True";
mostCurrent._lbldescrizionemorefav.setVisible(anywheresoftware.b4a.keywords.Common.True);
 };
 //BA.debugLineNum = 2035;BA.debugLine="lblTitleFav.Height = su.MeasureMultilineTextHeigh";
mostCurrent._lbltitlefav.setHeight((int) (_su.MeasureMultilineTextHeight((android.widget.TextView)(mostCurrent._lbltitlefav.getObject()),BA.ObjectToCharSequence(mostCurrent._lbltitlefav.getText()))+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (6))));
 //BA.debugLineNum = 2036;BA.debugLine="lblNumFav.Top = lblTitleFav.Top + (lblTitleFav.He";
mostCurrent._lblnumfav.setTop((int) (mostCurrent._lbltitlefav.getTop()+(mostCurrent._lbltitlefav.getHeight()/(double)2)));
 //BA.debugLineNum = 2037;BA.debugLine="lblNumFav.Height = su.MeasureMultilineTextHeight(";
mostCurrent._lblnumfav.setHeight(_su.MeasureMultilineTextHeight((android.widget.TextView)(mostCurrent._lblnumfav.getObject()),BA.ObjectToCharSequence(mostCurrent._lblnumfav.getText())));
 //BA.debugLineNum = 2038;BA.debugLine="If lblTitleFav.Height < su.MeasureMultilineTextHe";
if (mostCurrent._lbltitlefav.getHeight()<_su.MeasureMultilineTextHeight((android.widget.TextView)(mostCurrent._lblnumfav.getObject()),BA.ObjectToCharSequence(mostCurrent._lblnumfav.getText()))) { 
mostCurrent._lbltitlefav.setHeight(mostCurrent._lblnumfav.getHeight());};
 //BA.debugLineNum = 2039;BA.debugLine="lblDateFav.Top = lblTitleFav.Height + 3dip";
mostCurrent._lbldatefav.setTop((int) (mostCurrent._lbltitlefav.getHeight()+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (3))));
 //BA.debugLineNum = 2041;BA.debugLine="Dim lowerpoint As Int = lblDateFav.Top + lblDateF";
_lowerpoint = (int) (mostCurrent._lbldatefav.getTop()+mostCurrent._lbldatefav.getHeight());
 //BA.debugLineNum = 2042;BA.debugLine="If (lblNumFav.Top + lblNumFav.Height) > lowerpoin";
if ((mostCurrent._lblnumfav.getTop()+mostCurrent._lblnumfav.getHeight())>_lowerpoint) { 
_lowerpoint = (int) (mostCurrent._lblnumfav.getTop()+mostCurrent._lblnumfav.getHeight());};
 //BA.debugLineNum = 2044;BA.debugLine="lblDescrizioneFav.Top = lowerpoint + 3dip";
mostCurrent._lbldescrizionefav.setTop((int) (_lowerpoint+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (3))));
 //BA.debugLineNum = 2045;BA.debugLine="lblDescrizioneMoreFav.Top = (lblDescrizioneFav.To";
mostCurrent._lbldescrizionemorefav.setTop((int) ((mostCurrent._lbldescrizionefav.getTop()+mostCurrent._lbldescrizionefav.getHeight())-mostCurrent._lbldescrizionemorefav.getHeight()));
 //BA.debugLineNum = 2046;BA.debugLine="lblAction1Fav.Top = lblDescrizioneFav.Top + lblDe";
mostCurrent._lblaction1fav.setTop((int) (mostCurrent._lbldescrizionefav.getTop()+mostCurrent._lbldescrizionefav.getHeight()-anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (20))));
 //BA.debugLineNum = 2047;BA.debugLine="lblAction2Fav.Top = lblAction1Fav.Top";
mostCurrent._lblaction2fav.setTop(mostCurrent._lblaction1fav.getTop());
 //BA.debugLineNum = 2048;BA.debugLine="Pannello.Height = lblAction1Fav.Top + lblAction1F";
_pannello.setHeight((int) (mostCurrent._lblaction1fav.getTop()+mostCurrent._lblaction1fav.getHeight()+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (15))));
 //BA.debugLineNum = 2049;BA.debugLine="p.Height = Pannello.Height + 15dip";
_p.setHeight((int) (_pannello.getHeight()+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (15))));
 //BA.debugLineNum = 2051;BA.debugLine="lblTitleFav.TextSize = Codici.AdattaTesto(lblTitl";
mostCurrent._lbltitlefav.setTextSize((float) (mostCurrent._codici._adattatesto /*int*/ (mostCurrent.activityBA,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._lbltitlefav.getObject())),mostCurrent._lbltitlefav.getText())));
 //BA.debugLineNum = 2053;BA.debugLine="Return p";
if (true) return (anywheresoftware.b4a.objects.PanelWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.PanelWrapper(), (android.view.ViewGroup)(_p.getObject()));
 //BA.debugLineNum = 2054;BA.debugLine="End Sub";
return null;
}
public static String  _deletefolderrecursive(String _folder) throws Exception{
String _f = "";
 //BA.debugLineNum = 2219;BA.debugLine="Sub DeleteFolderRecursive(Folder As String)";
 //BA.debugLineNum = 2220;BA.debugLine="For Each f As String In File.ListFiles(Folder)";
{
final anywheresoftware.b4a.BA.IterableList group1 = anywheresoftware.b4a.keywords.Common.File.ListFiles(_folder);
final int groupLen1 = group1.getSize()
;int index1 = 0;
;
for (; index1 < groupLen1;index1++){
_f = BA.ObjectToString(group1.Get(index1));
 //BA.debugLineNum = 2221;BA.debugLine="If File.IsDirectory(Folder, f) Then";
if (anywheresoftware.b4a.keywords.Common.File.IsDirectory(_folder,_f)) { 
 //BA.debugLineNum = 2222;BA.debugLine="DeleteFolderRecursive (File.Combine(Folder, f))";
_deletefolderrecursive(anywheresoftware.b4a.keywords.Common.File.Combine(_folder,_f));
 };
 //BA.debugLineNum = 2224;BA.debugLine="File.Delete(Folder, f)";
anywheresoftware.b4a.keywords.Common.File.Delete(_folder,_f);
 }
};
 //BA.debugLineNum = 2226;BA.debugLine="End Sub";
return "";
}
public static String  _descrizioneevento_click() throws Exception{
anywheresoftware.b4a.objects.collections.List _dividi = null;
 //BA.debugLineNum = 831;BA.debugLine="Sub DescrizioneEvento_Click";
 //BA.debugLineNum = 832;BA.debugLine="Try";
try { //BA.debugLineNum = 833;BA.debugLine="Dim dividi As List = Regex.Split(\"\\|\", listaeven";
_dividi = new anywheresoftware.b4a.objects.collections.List();
_dividi = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(mostCurrent._listaeventi.Get(mostCurrent._panelrecentevents2.getCurrentPage()))));
 //BA.debugLineNum = 834;BA.debugLine="MsgboxAsync(dividi.Get(1) & CRLF & \"Luogo Evento";
anywheresoftware.b4a.keywords.Common.MsgboxAsync(BA.ObjectToCharSequence(BA.ObjectToString(_dividi.Get((int) (1)))+anywheresoftware.b4a.keywords.Common.CRLF+"Luogo Evento: "+BA.ObjectToString(_dividi.Get((int) (4)))+anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF+BA.ObjectToString(_dividi.Get((int) (2)))),BA.ObjectToCharSequence(_dividi.Get((int) (0))),processBA);
 } 
       catch (Exception e5) {
			processBA.setLastException(e5); //BA.debugLineNum = 836;BA.debugLine="If LoadEventProgress.Visible Then";
if (mostCurrent._loadeventprogress.getVisible()) { 
 //BA.debugLineNum = 837;BA.debugLine="snackshow(\"Attendi il Caricamento!\", False)";
_snackshow("Attendi il Caricamento!",anywheresoftware.b4a.keywords.Common.False);
 }else if((mostCurrent._titoloevento.getText()).equals(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf274))))) { 
 //BA.debugLineNum = 839;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41310728",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 840;BA.debugLine="snackshow(\"Si è verificato un errore durante il";
_snackshow("Si è verificato un errore durante il Caricamento dell'Evento!",anywheresoftware.b4a.keywords.Common.True);
 };
 };
 //BA.debugLineNum = 843;BA.debugLine="End Sub";
return "";
}
public static String  _determinetime_valuechanged(int _value,boolean _userchanged) throws Exception{
int _num = 0;
 //BA.debugLineNum = 2284;BA.debugLine="Sub DetermineTime_ValueChanged (Value As Int, User";
 //BA.debugLineNum = 2285;BA.debugLine="If LoadSet Or UserChanged = False Then Return";
if (_loadset || _userchanged==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 2287;BA.debugLine="Dim num As Int = 60";
_num = (int) (60);
 //BA.debugLineNum = 2289;BA.debugLine="Select Value";
switch (_value) {
case 0: {
 //BA.debugLineNum = 2291;BA.debugLine="num = 15";
_num = (int) (15);
 break; }
case 1: {
 //BA.debugLineNum = 2293;BA.debugLine="num = 30";
_num = (int) (30);
 break; }
case 2: {
 //BA.debugLineNum = 2295;BA.debugLine="num = 45";
_num = (int) (45);
 break; }
case 3: {
 //BA.debugLineNum = 2297;BA.debugLine="num = 60";
_num = (int) (60);
 break; }
case 4: {
 //BA.debugLineNum = 2299;BA.debugLine="num = 90";
_num = (int) (90);
 break; }
case 5: {
 //BA.debugLineNum = 2301;BA.debugLine="num = 120";
_num = (int) (120);
 break; }
case 6: {
 //BA.debugLineNum = 2303;BA.debugLine="num = 180";
_num = (int) (180);
 break; }
case 7: {
 //BA.debugLineNum = 2305;BA.debugLine="num = 360";
_num = (int) (360);
 break; }
case 8: {
 //BA.debugLineNum = 2307;BA.debugLine="num = 720";
_num = (int) (720);
 break; }
case 9: {
 //BA.debugLineNum = 2309;BA.debugLine="num = 1440";
_num = (int) (1440);
 break; }
}
;
 //BA.debugLineNum = 2312;BA.debugLine="If num <= 60 Then";
if (_num<=60) { 
 //BA.debugLineNum = 2313;BA.debugLine="DetermineTimeText.Text = \"Controllerò nuovi avvi";
mostCurrent._determinetimetext.setText(BA.ObjectToCharSequence("Controllerò nuovi avvisi ogni "+BA.NumberToString(_num)+" minuti"));
 }else if(_num==90) { 
 //BA.debugLineNum = 2315;BA.debugLine="DetermineTimeText.Text = \"Controllerò nuovi avvi";
mostCurrent._determinetimetext.setText(BA.ObjectToCharSequence("Controllerò nuovi avvisi ogni ora e mezza"));
 }else if(_num>90) { 
 //BA.debugLineNum = 2317;BA.debugLine="DetermineTimeText.Text = \"Controllerò nuovi avvi";
mostCurrent._determinetimetext.setText(BA.ObjectToCharSequence("Controllerò nuovi avvisi ogni "+BA.NumberToString((_num/(double)60))+" ore"));
 };
 //BA.debugLineNum = 2319;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"checktime";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","checktime",BA.NumberToString(_num));
 //BA.debugLineNum = 2321;BA.debugLine="CallSub(Notifiche_Cantone,\"RestartService\")";
anywheresoftware.b4a.keywords.Common.CallSubNew(processBA,(Object)(mostCurrent._notifiche_cantone.getObject()),"RestartService");
 //BA.debugLineNum = 2322;BA.debugLine="End Sub";
return "";
}
public static String  _dlgdismiss() throws Exception{
 //BA.debugLineNum = 1402;BA.debugLine="Sub dlgdismiss";
 //BA.debugLineNum = 1403;BA.debugLine="Try";
try { //BA.debugLineNum = 1404;BA.debugLine="ProgressDialogHide";
anywheresoftware.b4a.keywords.Common.ProgressDialogHide();
 //BA.debugLineNum = 1405;BA.debugLine="latestdialog = \"\"";
mostCurrent._latestdialog = "";
 } 
       catch (Exception e5) {
			processBA.setLastException(e5); //BA.debugLineNum = 1407;BA.debugLine="Log(\"Ignora questo errore, riguarda il Dialog de";
anywheresoftware.b4a.keywords.Common.LogImpl("42686981","Ignora questo errore, riguarda il Dialog del Caricamento",0);
 };
 //BA.debugLineNum = 1409;BA.debugLine="End Sub";
return "";
}
public static void  _dsbottomnavigationview1_navigationitemselected(de.amberhome.objects.appcompat.ACMenuItemWrapper _menuitem) throws Exception{
ResumableSub_DSBottomNavigationView1_NavigationItemSelected rsub = new ResumableSub_DSBottomNavigationView1_NavigationItemSelected(null,_menuitem);
rsub.resume(processBA, null);
}
public static class ResumableSub_DSBottomNavigationView1_NavigationItemSelected extends BA.ResumableSub {
public ResumableSub_DSBottomNavigationView1_NavigationItemSelected(cantone.appmobile.main parent,de.amberhome.objects.appcompat.ACMenuItemWrapper _menuitem) {
this.parent = parent;
this._menuitem = _menuitem;
}
cantone.appmobile.main parent;
de.amberhome.objects.appcompat.ACMenuItemWrapper _menuitem;
int _elemento = 0;
anywheresoftware.b4a.objects.PanelWrapper _boh = null;
anywheresoftware.b4a.objects.StringUtils _su = null;
int _diff = 0;
int _hola = 0;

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
 //BA.debugLineNum = 993;BA.debugLine="Log(\"Menu selezionato: \" & MenuItem.Title)";
anywheresoftware.b4a.keywords.Common.LogImpl("41966081","Menu selezionato: "+_menuitem.getTitle(),0);
 //BA.debugLineNum = 994;BA.debugLine="If MenuItem.Id = numeroselezionato Then	Return";
if (true) break;

case 1:
//if
this.state = 6;
if (_menuitem.getId()==parent._numeroselezionato) { 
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
 //BA.debugLineNum = 995;BA.debugLine="If SeCambio = False Then";
if (true) break;

case 7:
//if
this.state = 16;
if (_secambio()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 9;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 996;BA.debugLine="Try";
if (true) break;

case 10:
//try
this.state = 15;
this.catchState = 14;
this.state = 12;
if (true) break;

case 12:
//C
this.state = 15;
this.catchState = 14;
 //BA.debugLineNum = 997;BA.debugLine="DSBottomNavigationView1.CheckedItem = numerosel";
parent.mostCurrent._dsbottomnavigationview1.setCheckedItem(parent._numeroselezionato);
 if (true) break;

case 14:
//C
this.state = 15;
this.catchState = 0;
 //BA.debugLineNum = 999;BA.debugLine="Log(\"ignora quest'errore, dipende dal tentativo";
anywheresoftware.b4a.keywords.Common.LogImpl("41966087","ignora quest'errore, dipende dal tentativo di annullamente di selezione al menù",0);
 if (true) break;
if (true) break;

case 15:
//C
this.state = 16;
this.catchState = 0;
;
 //BA.debugLineNum = 1001;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 16:
//C
this.state = 17;
;
 //BA.debugLineNum = 1003;BA.debugLine="numeroselezionato = MenuItem.id";
parent._numeroselezionato = _menuitem.getId();
 //BA.debugLineNum = 1004;BA.debugLine="TimmyPanel.Visible = False";
parent.mostCurrent._timmypanel.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1005;BA.debugLine="PanelDefault.Visible = False";
parent.mostCurrent._paneldefault.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1006;BA.debugLine="PanelOther.Visible = False";
parent.mostCurrent._panelother.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1007;BA.debugLine="PanelLoad.Visible = False";
parent.mostCurrent._panelload.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1008;BA.debugLine="Dim Elemento As Int = MenuItem.Id";
_elemento = _menuitem.getId();
 //BA.debugLineNum = 1010;BA.debugLine="If mode = \"modern\" Then";
if (true) break;

case 17:
//if
this.state = 20;
if ((parent.mostCurrent._mode).equals("modern")) { 
this.state = 19;
}if (true) break;

case 19:
//C
this.state = 20;
 //BA.debugLineNum = 1011;BA.debugLine="Wait For (CallSub3(Starter, \"Sleepy\", 150, Me))";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"Sleepy",(Object)(150),main.getObject()));
this.state = 65;
return;
case 65:
//C
this.state = 20;
;
 if (true) break;
;
 //BA.debugLineNum = 1014;BA.debugLine="If Not(recentview = \"\") Then";

case 20:
//if
this.state = 23;
if (anywheresoftware.b4a.keywords.Common.Not((parent.mostCurrent._recentview).equals(""))) { 
this.state = 22;
}if (true) break;

case 22:
//C
this.state = 23;
 //BA.debugLineNum = 1015;BA.debugLine="PanelOther.RemoveAllViews";
parent.mostCurrent._panelother.RemoveAllViews();
 //BA.debugLineNum = 1016;BA.debugLine="recentview = \"\"";
parent.mostCurrent._recentview = "";
 if (true) break;

case 23:
//C
this.state = 24;
;
 //BA.debugLineNum = 1019;BA.debugLine="ToolBar.Menu.clear";
parent.mostCurrent._toolbar.getMenu().Clear();
 //BA.debugLineNum = 1021;BA.debugLine="Select MenuItem.Id";
if (true) break;

case 24:
//select
this.state = 53;
switch (BA.switchObjectToInt(_menuitem.getId(),(int) (1),(int) (2),(int) (3),(int) (4),(int) (5))) {
case 0: {
this.state = 26;
if (true) break;
}
case 1: {
this.state = 28;
if (true) break;
}
case 2: {
this.state = 30;
if (true) break;
}
case 3: {
this.state = 38;
if (true) break;
}
case 4: {
this.state = 40;
if (true) break;
}
default: {
this.state = 52;
if (true) break;
}
}
if (true) break;

case 26:
//C
this.state = 53;
 //BA.debugLineNum = 1023;BA.debugLine="Starter.latestaction = \"home\"";
parent.mostCurrent._starter._latestaction /*String*/  = "home";
 //BA.debugLineNum = 1024;BA.debugLine="recentview = \"home\"";
parent.mostCurrent._recentview = "home";
 //BA.debugLineNum = 1025;BA.debugLine="PanelDefault.Visible = True";
parent.mostCurrent._paneldefault.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1026;BA.debugLine="PanelDefault.SetVisibleAnimated(0, False)";
parent.mostCurrent._paneldefault.SetVisibleAnimated((int) (0),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1027;BA.debugLine="PanelDefault.BringToFront";
parent.mostCurrent._paneldefault.BringToFront();
 //BA.debugLineNum = 1028;BA.debugLine="PanelDefault.SetVisibleAnimated(200, True)";
parent.mostCurrent._paneldefault.SetVisibleAnimated((int) (200),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1029;BA.debugLine="Activity.Title = \"Menù Principale\"";
parent.mostCurrent._activity.setTitle(BA.ObjectToCharSequence("Menù Principale"));
 //BA.debugLineNum = 1030;BA.debugLine="CurrentCLV = CLVD";
parent.mostCurrent._currentclv = parent.mostCurrent._clvd;
 //BA.debugLineNum = 1032;BA.debugLine="checkother(False)";
_checkother(anywheresoftware.b4a.keywords.Common.False);
 if (true) break;

case 28:
//C
this.state = 53;
 //BA.debugLineNum = 1034;BA.debugLine="recentview = \"school\"";
parent.mostCurrent._recentview = "school";
 //BA.debugLineNum = 1035;BA.debugLine="PanelLoad.Visible = True";
parent.mostCurrent._panelload.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1036;BA.debugLine="PanelLoad.SetVisibleAnimated(0, False)";
parent.mostCurrent._panelload.SetVisibleAnimated((int) (0),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1037;BA.debugLine="PanelLoad.BringToFront";
parent.mostCurrent._panelload.BringToFront();
 //BA.debugLineNum = 1038;BA.debugLine="PanelLoad.SetVisibleAnimated(200, True)";
parent.mostCurrent._panelload.SetVisibleAnimated((int) (200),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1040;BA.debugLine="notop = True";
parent._notop = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 1041;BA.debugLine="ScegliElementi.CheckedItem = numeroselezionato2";
parent.mostCurrent._sceglielementi.setCheckedItem(parent._numeroselezionato2);
 if (true) break;

case 30:
//C
this.state = 31;
 //BA.debugLineNum = 1043;BA.debugLine="Starter.latestaction = \"ricerca\"";
parent.mostCurrent._starter._latestaction /*String*/  = "ricerca";
 //BA.debugLineNum = 1044;BA.debugLine="recentview = \"Search\"";
parent.mostCurrent._recentview = "Search";
 //BA.debugLineNum = 1045;BA.debugLine="PanelOther.Visible = True";
parent.mostCurrent._panelother.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1046;BA.debugLine="PanelOther.SetVisibleAnimated(0, False)";
parent.mostCurrent._panelother.SetVisibleAnimated((int) (0),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1047;BA.debugLine="PanelOther.BringToFront";
parent.mostCurrent._panelother.BringToFront();
 //BA.debugLineNum = 1048;BA.debugLine="PanelOther.SetVisibleAnimated(200, True)";
parent.mostCurrent._panelother.SetVisibleAnimated((int) (200),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1049;BA.debugLine="Activity.Title = \"Ricerca Circolari\"";
parent.mostCurrent._activity.setTitle(BA.ObjectToCharSequence("Ricerca Circolari"));
 //BA.debugLineNum = 1050;BA.debugLine="PanelOther.LoadLayout(\"Ricerca\")";
parent.mostCurrent._panelother.LoadLayout("Ricerca",mostCurrent.activityBA);
 //BA.debugLineNum = 1051;BA.debugLine="CurrentCLV = CLV1";
parent.mostCurrent._currentclv = parent.mostCurrent._clv1;
 //BA.debugLineNum = 1054;BA.debugLine="Dim boh As Panel = SearchCircolari.Parent";
_boh = new anywheresoftware.b4a.objects.PanelWrapper();
_boh.setObject((android.view.ViewGroup)(parent.mostCurrent._searchcircolari.getParent()));
 //BA.debugLineNum = 1055;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 1056;BA.debugLine="Dim diff As Int = (su.MeasureMultilineTextHeigh";
_diff = (int) ((_su.MeasureMultilineTextHeight((android.widget.TextView)(parent.mostCurrent._searchcircolari.getObject()),BA.ObjectToCharSequence(parent.mostCurrent._searchcircolari.getText()))-parent.mostCurrent._searchcircolari.getHeight())+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (20)));
 //BA.debugLineNum = 1057;BA.debugLine="boh.Height = boh.Height + diff";
_boh.setHeight((int) (_boh.getHeight()+_diff));
 //BA.debugLineNum = 1058;BA.debugLine="SearchView1.mBase.Top = boh.Top + boh.height";
parent.mostCurrent._searchview1._mbase /*anywheresoftware.b4a.objects.PanelWrapper*/ .setTop((int) (_boh.getTop()+_boh.getHeight()));
 //BA.debugLineNum = 1059;BA.debugLine="SearchCircolari.Height = boh.Height";
parent.mostCurrent._searchcircolari.setHeight(_boh.getHeight());
 //BA.debugLineNum = 1060;BA.debugLine="SearchNotizie.Height = boh.Height";
parent.mostCurrent._searchnotizie.setHeight(_boh.getHeight());
 //BA.debugLineNum = 1061;BA.debugLine="Dim hola As Int = 0";
_hola = (int) (0);
 //BA.debugLineNum = 1062;BA.debugLine="If mode = \"classic\" Then hola = DSBottomNavigat";
if (true) break;

case 31:
//if
this.state = 36;
if ((parent.mostCurrent._mode).equals("classic")) { 
this.state = 33;
;}if (true) break;

case 33:
//C
this.state = 36;
_hola = parent.mostCurrent._dsbottomnavigationview1.getHeight();
if (true) break;

case 36:
//C
this.state = 53;
;
 //BA.debugLineNum = 1063;BA.debugLine="SearchView1.mBase.Height = 100%y - (boh.Height";
parent.mostCurrent._searchview1._mbase /*anywheresoftware.b4a.objects.PanelWrapper*/ .setHeight((int) (anywheresoftware.b4a.keywords.Common.PerYToCurrent((float) (100),mostCurrent.activityBA)-(_boh.getHeight()*1.8)-parent.mostCurrent._searchview1._et /*anywheresoftware.b4a.objects.EditTextWrapper*/ .getHeight()+_hola));
 //BA.debugLineNum = 1064;BA.debugLine="SearchView1.maxHeight = SearchView1.mBase.Heigh";
parent.mostCurrent._searchview1._maxheight /*int*/  = parent.mostCurrent._searchview1._mbase /*anywheresoftware.b4a.objects.PanelWrapper*/ .getHeight();
 //BA.debugLineNum = 1066;BA.debugLine="Ricerca(latestsearchrem)";
_ricerca(parent.mostCurrent._latestsearchrem);
 if (true) break;

case 38:
//C
this.state = 53;
 //BA.debugLineNum = 1068;BA.debugLine="Starter.latestaction = \"preferiti\"";
parent.mostCurrent._starter._latestaction /*String*/  = "preferiti";
 //BA.debugLineNum = 1069;BA.debugLine="recentview = \"Favorites\"";
parent.mostCurrent._recentview = "Favorites";
 //BA.debugLineNum = 1070;BA.debugLine="PanelOther.Visible = True";
parent.mostCurrent._panelother.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1071;BA.debugLine="PanelOther.SetVisibleAnimated(0, False)";
parent.mostCurrent._panelother.SetVisibleAnimated((int) (0),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1072;BA.debugLine="PanelOther.BringToFront";
parent.mostCurrent._panelother.BringToFront();
 //BA.debugLineNum = 1073;BA.debugLine="PanelOther.SetVisibleAnimated(200, True)";
parent.mostCurrent._panelother.SetVisibleAnimated((int) (200),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1074;BA.debugLine="Activity.Title = \"Gestione Preferiti\"";
parent.mostCurrent._activity.setTitle(BA.ObjectToCharSequence("Gestione Preferiti"));
 //BA.debugLineNum = 1075;BA.debugLine="PanelOther.LoadLayout(\"Favorites\")";
parent.mostCurrent._panelother.LoadLayout("Favorites",mostCurrent.activityBA);
 //BA.debugLineNum = 1076;BA.debugLine="CurrentCLV = CLV2";
parent.mostCurrent._currentclv = parent.mostCurrent._clv2;
 //BA.debugLineNum = 1077;BA.debugLine="mostra_preferiti";
_mostra_preferiti();
 if (true) break;

case 40:
//C
this.state = 41;
 //BA.debugLineNum = 1079;BA.debugLine="PanelOther.Visible = True";
parent.mostCurrent._panelother.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1080;BA.debugLine="PanelOther.SetVisibleAnimated(0, False)";
parent.mostCurrent._panelother.SetVisibleAnimated((int) (0),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1081;BA.debugLine="PanelOther.BringToFront";
parent.mostCurrent._panelother.BringToFront();
 //BA.debugLineNum = 1082;BA.debugLine="PanelOther.SetVisibleAnimated(200, True)";
parent.mostCurrent._panelother.SetVisibleAnimated((int) (200),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1083;BA.debugLine="Select DSBottomNavigationView1.Menu.GetItem(Men";
if (true) break;

case 41:
//select
this.state = 50;
switch (BA.switchObjectToInt(parent.mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (_menuitem.getId()-1)).getTitle(),"Impostazioni","Informazioni","Orario","Altro")) {
case 0: {
this.state = 43;
if (true) break;
}
case 1: {
this.state = 45;
if (true) break;
}
case 2: {
this.state = 47;
if (true) break;
}
case 3: {
this.state = 49;
if (true) break;
}
}
if (true) break;

case 43:
//C
this.state = 50;
 //BA.debugLineNum = 1085;BA.debugLine="Starter.latestaction = \"impostazioni\"";
parent.mostCurrent._starter._latestaction /*String*/  = "impostazioni";
 //BA.debugLineNum = 1086;BA.debugLine="Elemento = 5";
_elemento = (int) (5);
 //BA.debugLineNum = 1087;BA.debugLine="recentview = \"Settings\"";
parent.mostCurrent._recentview = "Settings";
 //BA.debugLineNum = 1088;BA.debugLine="Activity.Title = \"Impostazioni\"";
parent.mostCurrent._activity.setTitle(BA.ObjectToCharSequence("Impostazioni"));
 //BA.debugLineNum = 1089;BA.debugLine="PanelOther.LoadLayout(\"Settings\")";
parent.mostCurrent._panelother.LoadLayout("Settings",mostCurrent.activityBA);
 //BA.debugLineNum = 1090;BA.debugLine="CurrentCLV = CLV3";
parent.mostCurrent._currentclv = parent.mostCurrent._clv3;
 //BA.debugLineNum = 1091;BA.debugLine="SetSettings";
_setsettings();
 if (true) break;

case 45:
//C
this.state = 50;
 //BA.debugLineNum = 1093;BA.debugLine="Starter.latestaction = \"informazioni\"";
parent.mostCurrent._starter._latestaction /*String*/  = "informazioni";
 //BA.debugLineNum = 1094;BA.debugLine="Elemento = 6";
_elemento = (int) (6);
 //BA.debugLineNum = 1095;BA.debugLine="recentview = \"Infos\"";
parent.mostCurrent._recentview = "Infos";
 //BA.debugLineNum = 1096;BA.debugLine="Activity.Title = \"Informazioni\"";
parent.mostCurrent._activity.setTitle(BA.ObjectToCharSequence("Informazioni"));
 //BA.debugLineNum = 1097;BA.debugLine="PanelOther.LoadLayout(\"Infos\")";
parent.mostCurrent._panelother.LoadLayout("Infos",mostCurrent.activityBA);
 //BA.debugLineNum = 1098;BA.debugLine="CurrentCLV = CLV4";
parent.mostCurrent._currentclv = parent.mostCurrent._clv4;
 //BA.debugLineNum = 1099;BA.debugLine="SetInfos";
_setinfos();
 if (true) break;

case 47:
//C
this.state = 50;
 //BA.debugLineNum = 1101;BA.debugLine="Starter.latestaction = \"orario\"";
parent.mostCurrent._starter._latestaction /*String*/  = "orario";
 //BA.debugLineNum = 1102;BA.debugLine="Elemento = 7";
_elemento = (int) (7);
 //BA.debugLineNum = 1103;BA.debugLine="recentview = \"orario\"";
parent.mostCurrent._recentview = "orario";
 //BA.debugLineNum = 1104;BA.debugLine="Activity.Title = \"Orario Scolastico\"";
parent.mostCurrent._activity.setTitle(BA.ObjectToCharSequence("Orario Scolastico"));
 //BA.debugLineNum = 1105;BA.debugLine="PanelOther.LoadLayout(\"Orario\")";
parent.mostCurrent._panelother.LoadLayout("Orario",mostCurrent.activityBA);
 //BA.debugLineNum = 1106;BA.debugLine="CurrentCLV = CLV5";
parent.mostCurrent._currentclv = parent.mostCurrent._clv5;
 //BA.debugLineNum = 1107;BA.debugLine="SetOrari";
_setorari();
 if (true) break;

case 49:
//C
this.state = 50;
 //BA.debugLineNum = 1109;BA.debugLine="Starter.latestaction = \"scegli\"";
parent.mostCurrent._starter._latestaction /*String*/  = "scegli";
 //BA.debugLineNum = 1110;BA.debugLine="Elemento = 7";
_elemento = (int) (7);
 //BA.debugLineNum = 1111;BA.debugLine="recentview = \"Altro\"";
parent.mostCurrent._recentview = "Altro";
 //BA.debugLineNum = 1112;BA.debugLine="Activity.Title = \"Scegli\"";
parent.mostCurrent._activity.setTitle(BA.ObjectToCharSequence("Scegli"));
 //BA.debugLineNum = 1113;BA.debugLine="PanelOther.LoadLayout(\"Scegli\")";
parent.mostCurrent._panelother.LoadLayout("Scegli",mostCurrent.activityBA);
 if (true) break;

case 50:
//C
this.state = 53;
;
 if (true) break;

case 52:
//C
this.state = 53;
 //BA.debugLineNum = 1117;BA.debugLine="RecreateActivity";
_recreateactivity();
 if (true) break;
;
 //BA.debugLineNum = 1120;BA.debugLine="Try";

case 53:
//try
this.state = 64;
this.catchState = 63;
this.state = 55;
if (true) break;

case 55:
//C
this.state = 56;
this.catchState = 63;
 //BA.debugLineNum = 1121;BA.debugLine="If mode = \"classic\" Then NavDrawer.NavigationVie";
if (true) break;

case 56:
//if
this.state = 61;
if ((parent.mostCurrent._mode).equals("classic")) { 
this.state = 58;
;}if (true) break;

case 58:
//C
this.state = 61;
parent.mostCurrent._navdrawer.getNavigationView().setCheckedItem(_elemento);
if (true) break;

case 61:
//C
this.state = 64;
;
 if (true) break;

case 63:
//C
this.state = 64;
this.catchState = 0;
 //BA.debugLineNum = 1123;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41966211",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 1124;BA.debugLine="Log(\"Ho provato a cambiare l'elemento in NavDraw";
anywheresoftware.b4a.keywords.Common.LogImpl("41966212","Ho provato a cambiare l'elemento in NavDrawer, ma qualcosa è andato storto ..",0);
 if (true) break;
if (true) break;

case 64:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 1127;BA.debugLine="ToolBar.Title = Activity.Title";
parent.mostCurrent._toolbar.setTitle(parent.mostCurrent._activity.getTitle());
 //BA.debugLineNum = 1128;BA.debugLine="End Sub";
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
public static String  _editactions_click() throws Exception{
anywheresoftware.b4a.phone.Phone.PhoneVibrate _vibrate = null;
int _elemento = 0;
int _lungh = 0;
int _alt = 0;
int _e = 0;
anywheresoftware.b4a.objects.PanelWrapper _pannello = null;
int _u = 0;
anywheresoftware.b4a.objects.LabelWrapper _iconz = null;
anywheresoftware.b4a.objects.LabelWrapper _iconz2 = null;
int _i = 0;
String _ueue = "";
anywheresoftware.b4a.objects.LabelWrapper _curlabel = null;
anywheresoftware.b4a.objects.LabelWrapper _curlabel2 = null;
String _boh = "";
 //BA.debugLineNum = 2939;BA.debugLine="Sub EditActions_Click";
 //BA.debugLineNum = 2940;BA.debugLine="Dim Vibrate As PhoneVibrate";
_vibrate = new anywheresoftware.b4a.phone.Phone.PhoneVibrate();
 //BA.debugLineNum = 2941;BA.debugLine="Vibrate.Vibrate(25)";
_vibrate.Vibrate(processBA,(long) (25));
 //BA.debugLineNum = 2942;BA.debugLine="PanelNothing_ShowHide(True, \"ActionsEdit\")";
_panelnothing_showhide(anywheresoftware.b4a.keywords.Common.True,"ActionsEdit");
 //BA.debugLineNum = 2943;BA.debugLine="recentview = \"actionedit\"";
mostCurrent._recentview = "actionedit";
 //BA.debugLineNum = 2945;BA.debugLine="Dim elemento As Int = 1";
_elemento = (int) (1);
 //BA.debugLineNum = 2946;BA.debugLine="Dim lungh As Int = ListIcons.AsView.Width / 3";
_lungh = (int) (mostCurrent._listicons._asview().getWidth()/(double)3);
 //BA.debugLineNum = 2947;BA.debugLine="Dim alt As Int = ListIcons.AsView.Height / 2";
_alt = (int) (mostCurrent._listicons._asview().getHeight()/(double)2);
 //BA.debugLineNum = 2948;BA.debugLine="For e = 0 To 4";
{
final int step8 = 1;
final int limit8 = (int) (4);
_e = (int) (0) ;
for (;_e <= limit8 ;_e = _e + step8 ) {
 //BA.debugLineNum = 2949;BA.debugLine="Dim Pannello As Panel";
_pannello = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 2950;BA.debugLine="Pannello.Initialize(\"\")";
_pannello.Initialize(mostCurrent.activityBA,"");
 //BA.debugLineNum = 2951;BA.debugLine="Pannello.Width = lungh";
_pannello.setWidth(_lungh);
 //BA.debugLineNum = 2952;BA.debugLine="Pannello.Height = alt * 2";
_pannello.setHeight((int) (_alt*2));
 //BA.debugLineNum = 2954;BA.debugLine="For u = 0 To 1";
{
final int step13 = 1;
final int limit13 = (int) (1);
_u = (int) (0) ;
for (;_u <= limit13 ;_u = _u + step13 ) {
 //BA.debugLineNum = 2955;BA.debugLine="Dim iconz As Label";
_iconz = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 2956;BA.debugLine="Dim iconz2 As Label";
_iconz2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 2957;BA.debugLine="iconz2.Initialize(\"iconz\")";
_iconz2.Initialize(mostCurrent.activityBA,"iconz");
 //BA.debugLineNum = 2958;BA.debugLine="iconz.Initialize(\"iconz\")";
_iconz.Initialize(mostCurrent.activityBA,"iconz");
 //BA.debugLineNum = 2959;BA.debugLine="iconz.Tag = Codici.DaSezioneaTitolo(elemento).T";
_iconz.setTag((Object)(mostCurrent._codici._dasezioneatitolo /*String*/ (mostCurrent.activityBA,BA.NumberToString(_elemento)).toLowerCase()));
 //BA.debugLineNum = 2960;BA.debugLine="iconz.TextSize = 33";
_iconz.setTextSize((float) (33));
 //BA.debugLineNum = 2961;BA.debugLine="iconz.TextColor = Colors.Black";
_iconz.setTextColor(anywheresoftware.b4a.keywords.Common.Colors.Black);
 //BA.debugLineNum = 2962;BA.debugLine="iconz.Typeface = Typeface.MATERIALICONS";
_iconz.setTypeface(anywheresoftware.b4a.keywords.Common.Typeface.getMATERIALICONS());
 //BA.debugLineNum = 2963;BA.debugLine="iconz.Text = Codici.DaSezioneaIcona(elemento)";
_iconz.setText(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneaicona /*char*/ (mostCurrent.activityBA,BA.NumberToString(_elemento))));
 //BA.debugLineNum = 2964;BA.debugLine="iconz.Gravity = Gravity.CENTER";
_iconz.setGravity(anywheresoftware.b4a.keywords.Common.Gravity.CENTER);
 //BA.debugLineNum = 2965;BA.debugLine="iconz2.Tag = iconz.Tag";
_iconz2.setTag(_iconz.getTag());
 //BA.debugLineNum = 2966;BA.debugLine="iconz2.SingleLine = True";
_iconz2.setSingleLine(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 2967;BA.debugLine="iconz2.Text = Codici.DaSezioneaTitolo(elemento)";
_iconz2.setText(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneatitolo /*String*/ (mostCurrent.activityBA,BA.NumberToString(_elemento))));
 //BA.debugLineNum = 2968;BA.debugLine="iconz2.Gravity = Gravity.CENTER";
_iconz2.setGravity(anywheresoftware.b4a.keywords.Common.Gravity.CENTER);
 //BA.debugLineNum = 2969;BA.debugLine="Pannello.AddView(iconz, 0, u * alt, lungh, alt)";
_pannello.AddView((android.view.View)(_iconz.getObject()),(int) (0),(int) (_u*_alt),_lungh,_alt);
 //BA.debugLineNum = 2970;BA.debugLine="Pannello.AddView(iconz2, 0, (u * alt) + ((alt /";
_pannello.AddView((android.view.View)(_iconz2.getObject()),(int) (0),(int) ((_u*_alt)+((_alt/(double)100)*70)),_lungh,(int) ((_alt/(double)100)*20));
 //BA.debugLineNum = 2971;BA.debugLine="iconz2.TextSize = Codici.AdattaTesto(iconz2, ic";
_iconz2.setTextSize((float) (mostCurrent._codici._adattatesto /*int*/ (mostCurrent.activityBA,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_iconz2.getObject())),_iconz2.getText())));
 //BA.debugLineNum = 2972;BA.debugLine="elemento = elemento + 1";
_elemento = (int) (_elemento+1);
 }
};
 //BA.debugLineNum = 2975;BA.debugLine="ListIcons.Add(Pannello, \"\")";
mostCurrent._listicons._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_pannello.getObject())),(Object)(""));
 }
};
 //BA.debugLineNum = 2978;BA.debugLine="For i = 1 To 3";
{
final int step35 = 1;
final int limit35 = (int) (3);
_i = (int) (1) ;
for (;_i <= limit35 ;_i = _i + step35 ) {
 //BA.debugLineNum = 2979;BA.debugLine="Dim ueue As String";
_ueue = "";
 //BA.debugLineNum = 2980;BA.debugLine="Dim curLabel As Label";
_curlabel = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 2981;BA.debugLine="Dim curLabel2 As Label";
_curlabel2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 2982;BA.debugLine="If i = 1 Then";
if (_i==1) { 
 //BA.debugLineNum = 2983;BA.debugLine="ueue = \"uno\"";
_ueue = "uno";
 //BA.debugLineNum = 2984;BA.debugLine="curLabel = unoEdit2";
_curlabel = mostCurrent._unoedit2;
 //BA.debugLineNum = 2985;BA.debugLine="curLabel2 = unoEdit3";
_curlabel2 = mostCurrent._unoedit3;
 };
 //BA.debugLineNum = 2987;BA.debugLine="If i = 2 Then";
if (_i==2) { 
 //BA.debugLineNum = 2988;BA.debugLine="ueue = \"due\"";
_ueue = "due";
 //BA.debugLineNum = 2989;BA.debugLine="curLabel = dueEdit2";
_curlabel = mostCurrent._dueedit2;
 //BA.debugLineNum = 2990;BA.debugLine="curLabel2 = dueEdit3";
_curlabel2 = mostCurrent._dueedit3;
 };
 //BA.debugLineNum = 2992;BA.debugLine="If i = 3 Then";
if (_i==3) { 
 //BA.debugLineNum = 2993;BA.debugLine="ueue = \"tre\"";
_ueue = "tre";
 //BA.debugLineNum = 2994;BA.debugLine="curLabel = treEdit2";
_curlabel = mostCurrent._treedit2;
 //BA.debugLineNum = 2995;BA.debugLine="curLabel2 = treEdit3";
_curlabel2 = mostCurrent._treedit3;
 };
 //BA.debugLineNum = 2998;BA.debugLine="Dim boh As String = Codici.ReadCustomSettings(\"s";
_boh = mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","action"+_ueue);
 //BA.debugLineNum = 2999;BA.debugLine="If boh <> \"\" Then";
if ((_boh).equals("") == false) { 
 //BA.debugLineNum = 3000;BA.debugLine="curLabel.Text = Codici.DaSezioneaIcona(boh)";
_curlabel.setText(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneaicona /*char*/ (mostCurrent.activityBA,_boh)));
 //BA.debugLineNum = 3001;BA.debugLine="curLabel2.Text = Codici.DaSezioneaTitolo(boh)";
_curlabel2.setText(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneatitolo /*String*/ (mostCurrent.activityBA,_boh)));
 }else {
 //BA.debugLineNum = 3003;BA.debugLine="curLabel.Text = Codici.DaSezioneaIcona(i)";
_curlabel.setText(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneaicona /*char*/ (mostCurrent.activityBA,BA.NumberToString(_i))));
 //BA.debugLineNum = 3004;BA.debugLine="curLabel2.Text = Codici.DaSezioneaTitolo(i)";
_curlabel2.setText(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneatitolo /*String*/ (mostCurrent.activityBA,BA.NumberToString(_i))));
 };
 //BA.debugLineNum = 3006;BA.debugLine="curLabel2.TextSize = Codici.AdattaTesto(curLabel";
_curlabel2.setTextSize((float) (mostCurrent._codici._adattatesto /*int*/ (mostCurrent.activityBA,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_curlabel2.getObject())),_curlabel2.getText())));
 }
};
 //BA.debugLineNum = 3008;BA.debugLine="End Sub";
return "";
}
public static String  _erroregenerico() throws Exception{
 //BA.debugLineNum = 3666;BA.debugLine="Sub ErroreGenerico";
 //BA.debugLineNum = 3667;BA.debugLine="If errortype = \"generico\" Then Msgbox2Async(\"Uh-o";
if ((_errortype).equals("generico")) { 
anywheresoftware.b4a.keywords.Common.Msgbox2Async(BA.ObjectToCharSequence("Uh-oh, qualcosa è andato storto..."+anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF+"Per aiutare a risolvere il problema, recati nella Pagina Informazioni e contatta lo Sviluppatore con il pulsante apposito."),BA.ObjectToCharSequence("Caricamento Fallito!"),"","Chiudi","",(anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper(), (android.graphics.Bitmap)(anywheresoftware.b4a.keywords.Common.Null)),processBA,anywheresoftware.b4a.keywords.Common.True);};
 //BA.debugLineNum = 3668;BA.debugLine="If errortype = \"connessione\" Then Msgbox2Async(\"E";
if ((_errortype).equals("connessione")) { 
anywheresoftware.b4a.keywords.Common.Msgbox2Async(BA.ObjectToCharSequence("Errore di Scaricamento Informazioni! "+anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF+"[CAUSE POSSIBILI]:"+anywheresoftware.b4a.keywords.Common.CRLF+"Sito in Manutenzione / Connessione Scadente ..."),BA.ObjectToCharSequence("Ottenimento Informazioni Fallito!"),"","Torna Indietro","",(anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper(), (android.graphics.Bitmap)(anywheresoftware.b4a.keywords.Common.Null)),processBA,anywheresoftware.b4a.keywords.Common.True);};
 //BA.debugLineNum = 3669;BA.debugLine="If errortype = \"vuoto\" Then Msgbox2Async(\"L'artic";
if ((_errortype).equals("vuoto")) { 
anywheresoftware.b4a.keywords.Common.Msgbox2Async(BA.ObjectToCharSequence("L'articolo è vuoto!"),BA.ObjectToCharSequence("Caricamento Fallito!"),"","Chiudi","",(anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper(), (android.graphics.Bitmap)(anywheresoftware.b4a.keywords.Common.Null)),processBA,anywheresoftware.b4a.keywords.Common.True);};
 //BA.debugLineNum = 3670;BA.debugLine="If errortype = \"pausa\" Then Visualizzas(Visualizz";
if ((_errortype).equals("pausa")) { 
_visualizzas(mostCurrent._visualizza._urlw /*String*/ ,mostCurrent._visualizza._title /*String*/ ,mostCurrent._visualizza._indirizzo /*String*/ );};
 //BA.debugLineNum = 3672;BA.debugLine="errortype = \"\"";
_errortype = "";
 //BA.debugLineNum = 3673;BA.debugLine="End Sub";
return "";
}
public static void  _get_elenco_circolari(boolean _silenzioso,int _numeroarticoli,boolean _forcenoreload) throws Exception{
ResumableSub_get_elenco_circolari rsub = new ResumableSub_get_elenco_circolari(null,_silenzioso,_numeroarticoli,_forcenoreload);
rsub.resume(processBA, null);
}
public static class ResumableSub_get_elenco_circolari extends BA.ResumableSub {
public ResumableSub_get_elenco_circolari(cantone.appmobile.main parent,boolean _silenzioso,int _numeroarticoli,boolean _forcenoreload) {
this.parent = parent;
this._silenzioso = _silenzioso;
this._numeroarticoli = _numeroarticoli;
this._forcenoreload = _forcenoreload;
}
cantone.appmobile.main parent;
boolean _silenzioso;
int _numeroarticoli;
boolean _forcenoreload;
boolean _notizie = false;
int _num = 0;
anywheresoftware.b4a.objects.collections.List _dividi = null;
String _descr = "";
anywheresoftware.b4a.objects.B4XViewWrapper _pulltorefreshpanel = null;
int _backuppage = 0;
int _backuppagenotizia = 0;
String _urly = "";
String _result = "";
anywheresoftware.b4a.objects.collections.List _pages = null;
int step29;
int limit29;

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
 //BA.debugLineNum = 1412;BA.debugLine="Log(\"Ottieni Articoli Chiamato: | numeroarticoli";
anywheresoftware.b4a.keywords.Common.LogImpl("42752513","Ottieni Articoli Chiamato: | numeroarticoli "+BA.NumberToString(_numeroarticoli)+" | Valore page "+BA.NumberToString(parent._page)+" | Valore pagenotizia "+BA.NumberToString(parent._pagenotizia),0);
 //BA.debugLineNum = 1414;BA.debugLine="If CLV1.Size = 0 And forcenoreload = False Then";
if (true) break;

case 1:
//if
this.state = 4;
if (parent.mostCurrent._clv1._getsize()==0 && _forcenoreload==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 1415;BA.debugLine="page = 0";
parent._page = (int) (0);
 //BA.debugLineNum = 1416;BA.debugLine="pagenotizia = 0";
parent._pagenotizia = (int) (0);
 if (true) break;

case 4:
//C
this.state = 5;
;
 //BA.debugLineNum = 1419;BA.debugLine="Dim notizie As Boolean";
_notizie = false;
 //BA.debugLineNum = 1420;BA.debugLine="If ScegliElementi.Menu.GetItem(numeroselezionato2";
if (true) break;

case 5:
//if
this.state = 10;
if ((parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()).equals("Notizie")) { 
this.state = 7;
;}if (true) break;

case 7:
//C
this.state = 10;
_notizie = anywheresoftware.b4a.keywords.Common.True;
if (true) break;

case 10:
//C
this.state = 11;
;
 //BA.debugLineNum = 1421;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"firstti";
if (true) break;

case 11:
//if
this.state = 16;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","firsttime")).equals("true") || parent._reloadinfos) { 
this.state = 13;
;}if (true) break;

case 13:
//C
this.state = 16;
_silenzioso = anywheresoftware.b4a.keywords.Common.True;
if (true) break;

case 16:
//C
this.state = 17;
;
 //BA.debugLineNum = 1422;BA.debugLine="If silenzioso = False Then";
if (true) break;

case 17:
//if
this.state = 35;
if (_silenzioso==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 19;
}if (true) break;

case 19:
//C
this.state = 20;
 //BA.debugLineNum = 1423;BA.debugLine="Select ScegliElementi.Menu.GetItem(numeroselezio";
if (true) break;

case 20:
//select
this.state = 34;
switch (BA.switchObjectToInt(parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle(),"Notizie")) {
case 0: {
this.state = 22;
if (true) break;
}
default: {
this.state = 33;
if (true) break;
}
}
if (true) break;

case 22:
//C
this.state = 23;
 //BA.debugLineNum = 1425;BA.debugLine="If recentview = \"Search\" Then";
if (true) break;

case 23:
//if
this.state = 26;
if ((parent.mostCurrent._recentview).equals("Search")) { 
this.state = 25;
}if (true) break;

case 25:
//C
this.state = 26;
 //BA.debugLineNum = 1426;BA.debugLine="Caricamento(\"Carico le Notizie ...\", True)";
_caricamento("Carico le Notizie ...",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1427;BA.debugLine="Exit";
this.state = 34;
if (true) break;
 if (true) break;
;
 //BA.debugLineNum = 1429;BA.debugLine="If ((pagenotizia + numeroarticoli) / numeroart";

case 26:
//if
this.state = 31;
if (((parent._pagenotizia+_numeroarticoli)/(double)_numeroarticoli)==1) { 
this.state = 28;
}else {
this.state = 30;
}if (true) break;

case 28:
//C
this.state = 31;
 //BA.debugLineNum = 1430;BA.debugLine="Caricamento(\"Caricamento Notizie in Corso...\"";
_caricamento("Caricamento Notizie in Corso..."+anywheresoftware.b4a.keywords.Common.CRLF+"[Pagina 1]",anywheresoftware.b4a.keywords.Common.True);
 if (true) break;

case 30:
//C
this.state = 31;
 //BA.debugLineNum = 1432;BA.debugLine="Caricamento(\"Caricamento Notizie in Corso...\"";
_caricamento("Caricamento Notizie in Corso..."+anywheresoftware.b4a.keywords.Common.CRLF+"[Pagina "+BA.NumberToString(anywheresoftware.b4a.keywords.Common.Floor((((parent._pagenotizia+_numeroarticoli)/(double)_numeroarticoli)-1)))+"]",anywheresoftware.b4a.keywords.Common.True);
 if (true) break;

case 31:
//C
this.state = 34;
;
 if (true) break;

case 33:
//C
this.state = 34;
 //BA.debugLineNum = 1435;BA.debugLine="Caricamento(\"Caricamento \" & ScegliElementi.Me";
_caricamento("Caricamento "+parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()+" in Corso..."+anywheresoftware.b4a.keywords.Common.CRLF+"[Pagina "+BA.NumberToString(((parent._page+_numeroarticoli)/(double)_numeroarticoli))+"]",anywheresoftware.b4a.keywords.Common.True);
 if (true) break;

case 34:
//C
this.state = 35;
;
 if (true) break;
;
 //BA.debugLineNum = 1438;BA.debugLine="If reloadfav Then";

case 35:
//if
this.state = 48;
if (parent._reloadfav) { 
this.state = 37;
}if (true) break;

case 37:
//C
this.state = 38;
 //BA.debugLineNum = 1439;BA.debugLine="Sleep(100)";
anywheresoftware.b4a.keywords.Common.Sleep(mostCurrent.activityBA,this,(int) (100));
this.state = 137;
return;
case 137:
//C
this.state = 38;
;
 //BA.debugLineNum = 1440;BA.debugLine="Caricamento(\"Ricarico le Informazioni ...\", True";
_caricamento("Ricarico le Informazioni ...",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1441;BA.debugLine="CLV1.Clear";
parent.mostCurrent._clv1._clear();
 //BA.debugLineNum = 1442;BA.debugLine="For num = 0 To indirizzi.Size - 1";
if (true) break;

case 38:
//for
this.state = 47;
step29 = 1;
limit29 = (int) (parent.mostCurrent._indirizzi.getSize()-1);
_num = (int) (0) ;
this.state = 138;
if (true) break;

case 138:
//C
this.state = 47;
if ((step29 > 0 && _num <= limit29) || (step29 < 0 && _num >= limit29)) this.state = 40;
if (true) break;

case 139:
//C
this.state = 138;
_num = ((int)(0 + _num + step29)) ;
if (true) break;

case 40:
//C
this.state = 41;
 //BA.debugLineNum = 1443;BA.debugLine="selected = num";
parent._selected = _num;
 //BA.debugLineNum = 1444;BA.debugLine="Dim dividi As List = Regex.Split(\"\\|\", indirizz";
_dividi = new anywheresoftware.b4a.objects.collections.List();
_dividi = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(parent.mostCurrent._indirizzi.Get(parent._selected))));
 //BA.debugLineNum = 1445;BA.debugLine="Dim descr As String = \"\"";
_descr = "";
 //BA.debugLineNum = 1446;BA.debugLine="If dividi.Size > 3 Then descr = dividi.Get(3)";
if (true) break;

case 41:
//if
this.state = 46;
if (_dividi.getSize()>3) { 
this.state = 43;
;}if (true) break;

case 43:
//C
this.state = 46;
_descr = BA.ObjectToString(_dividi.Get((int) (3)));
if (true) break;

case 46:
//C
this.state = 139;
;
 //BA.debugLineNum = 1447;BA.debugLine="CLV1.InsertAt(selected, CreateItem(CLV1.AsView.";
parent.mostCurrent._clv1._insertat(parent._selected,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_createitem(parent.mostCurrent._clv1._asview().getWidth(),BA.ObjectToString(_dividi.Get((int) (1))),BA.ObjectToString(_dividi.Get((int) (2))),_descr).getObject())),(Object)(""));
 if (true) break;
if (true) break;

case 47:
//C
this.state = 48;
;
 //BA.debugLineNum = 1449;BA.debugLine="reloadfav = False";
parent._reloadfav = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1450;BA.debugLine="dlgdismiss";
_dlgdismiss();
 //BA.debugLineNum = 1451;BA.debugLine="Return";
if (true) return ;
 if (true) break;
;
 //BA.debugLineNum = 1455;BA.debugLine="If Swipe.IsInitialized = False Then";

case 48:
//if
this.state = 51;
if (parent.mostCurrent._swipe.IsInitialized /*boolean*/ ()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 50;
}if (true) break;

case 50:
//C
this.state = 51;
 //BA.debugLineNum = 1456;BA.debugLine="Swipe.Initialize(CLV1, Me, \"Swipe\")";
parent.mostCurrent._swipe._initialize /*String*/ (mostCurrent.activityBA,parent.mostCurrent._clv1,main.getObject(),"Swipe");
 //BA.debugLineNum = 1457;BA.debugLine="Dim PullToRefreshPanel As B4XView = xui.CreatePa";
_pulltorefreshpanel = new anywheresoftware.b4a.objects.B4XViewWrapper();
_pulltorefreshpanel = parent._xui.CreatePanel(processBA,"");
 //BA.debugLineNum = 1458;BA.debugLine="PullToRefreshPanel.SetLayoutAnimated(0, 0, 0, 10";
_pulltorefreshpanel.SetLayoutAnimated((int) (0),(int) (0),(int) (0),anywheresoftware.b4a.keywords.Common.PerXToCurrent((float) (100),mostCurrent.activityBA),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (70)));
 //BA.debugLineNum = 1459;BA.debugLine="PullToRefreshPanel.LoadLayout(\"PullToRefresh\")";
_pulltorefreshpanel.LoadLayout("PullToRefresh",mostCurrent.activityBA);
 //BA.debugLineNum = 1460;BA.debugLine="Swipe.PullToRefreshPanel = PullToRefreshPanel";
parent.mostCurrent._swipe._setpulltorefreshpanel /*anywheresoftware.b4a.objects.B4XViewWrapper*/ (_pulltorefreshpanel);
 //BA.debugLineNum = 1461;BA.debugLine="lblPullToRefresh.TextSize = Codici.AdattaTesto(l";
parent.mostCurrent._lblpulltorefresh.setTextSize((float) (parent.mostCurrent._codici._adattatesto /*int*/ (mostCurrent.activityBA,parent.mostCurrent._lblpulltorefresh,"Sto Ricaricando ...")));
 if (true) break;

case 51:
//C
this.state = 52;
;
 //BA.debugLineNum = 1464;BA.debugLine="numeroarticoliperpage = numeroarticoli";
parent._numeroarticoliperpage = _numeroarticoli;
 //BA.debugLineNum = 1465;BA.debugLine="Dim backuppage As Int = page";
_backuppage = parent._page;
 //BA.debugLineNum = 1466;BA.debugLine="Dim backuppagenotizia As Int = pagenotizia";
_backuppagenotizia = parent._pagenotizia;
 //BA.debugLineNum = 1467;BA.debugLine="If indirizzi.IsInitialized = False Then page = 0";
if (true) break;

case 52:
//if
this.state = 57;
if (parent.mostCurrent._indirizzi.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 54;
;}if (true) break;

case 54:
//C
this.state = 57;
parent._page = (int) (0);
if (true) break;

case 57:
//C
this.state = 58;
;
 //BA.debugLineNum = 1468;BA.debugLine="If reloadmode = True And forcenoreload = False Th";
if (true) break;

case 58:
//if
this.state = 61;
if (parent._reloadmode==anywheresoftware.b4a.keywords.Common.True && _forcenoreload==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 60;
}if (true) break;

case 60:
//C
this.state = 61;
 //BA.debugLineNum = 1469;BA.debugLine="page = 0";
parent._page = (int) (0);
 //BA.debugLineNum = 1470;BA.debugLine="pagenotizia = 0";
parent._pagenotizia = (int) (0);
 if (true) break;

case 61:
//C
this.state = 62;
;
 //BA.debugLineNum = 1472;BA.debugLine="Log(\"Carico Pagina \" & ((page + numeroarticoli) /";
anywheresoftware.b4a.keywords.Common.LogImpl("42752573","Carico Pagina "+BA.NumberToString(((parent._page+_numeroarticoli)/(double)_numeroarticoli))+" di "+BA.ObjectToString(parent.mostCurrent._activity.getTitle()),0);
 //BA.debugLineNum = 1473;BA.debugLine="Dim urly As String = url & page";
_urly = parent.mostCurrent._url+BA.NumberToString(parent._page);
 //BA.debugLineNum = 1474;BA.debugLine="Wait For(Scarica(urly, \"string\", \"\", 0, False)) C";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica(_urly,"string","",(int) (0),anywheresoftware.b4a.keywords.Common.False));
this.state = 140;
return;
case 140:
//C
this.state = 62;
_result = (String) result[0];
;
 //BA.debugLineNum = 1475;BA.debugLine="If Result <> \"\" Then";
if (true) break;

case 62:
//if
this.state = 133;
if ((_result).equals("") == false) { 
this.state = 64;
}else {
this.state = 81;
}if (true) break;

case 64:
//C
this.state = 65;
 //BA.debugLineNum = 1476;BA.debugLine="If reloadmode = True And forcenoreload = False T";
if (true) break;

case 65:
//if
this.state = 68;
if (parent._reloadmode==anywheresoftware.b4a.keywords.Common.True && _forcenoreload==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 67;
}if (true) break;

case 67:
//C
this.state = 68;
 //BA.debugLineNum = 1477;BA.debugLine="CLV1.Clear";
parent.mostCurrent._clv1._clear();
 //BA.debugLineNum = 1478;BA.debugLine="indirizzi.Clear";
parent.mostCurrent._indirizzi.Clear();
 if (true) break;
;
 //BA.debugLineNum = 1480;BA.debugLine="Try";

case 68:
//try
this.state = 79;
this.catchState = 78;
this.state = 70;
if (true) break;

case 70:
//C
this.state = 71;
this.catchState = 78;
 //BA.debugLineNum = 1481;BA.debugLine="Dim pages As List = Regex.split(\"<pubDate>\", Re";
_pages = new anywheresoftware.b4a.objects.collections.List();
_pages = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<pubDate>",_result));
 //BA.debugLineNum = 1482;BA.debugLine="If pages.Size - 1 < numeroarticoli Then";
if (true) break;

case 71:
//if
this.state = 76;
if (_pages.getSize()-1<_numeroarticoli) { 
this.state = 73;
}else {
this.state = 75;
}if (true) break;

case 73:
//C
this.state = 76;
 //BA.debugLineNum = 1483;BA.debugLine="Log(\"Numero Massimo Pagine Raggiunto!\" & \" [\"";
anywheresoftware.b4a.keywords.Common.LogImpl("42752584","Numero Massimo Pagine Raggiunto!"+" ["+BA.NumberToString(((parent._page+_numeroarticoli)/(double)_numeroarticoli))+"]",0);
 //BA.debugLineNum = 1484;BA.debugLine="finecircolari = True";
parent._finecircolari = anywheresoftware.b4a.keywords.Common.True;
 if (true) break;

case 75:
//C
this.state = 76;
 //BA.debugLineNum = 1486;BA.debugLine="finecircolari = False";
parent._finecircolari = anywheresoftware.b4a.keywords.Common.False;
 if (true) break;

case 76:
//C
this.state = 79;
;
 if (true) break;

case 78:
//C
this.state = 79;
this.catchState = 0;
 //BA.debugLineNum = 1489;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42752590",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 1490;BA.debugLine="Log(\"Errore fatale durante la divisione degli a";
anywheresoftware.b4a.keywords.Common.LogImpl("42752591","Errore fatale durante la divisione degli articoli!",0);
 if (true) break;
if (true) break;

case 79:
//C
this.state = 133;
this.catchState = 0;
;
 //BA.debugLineNum = 1492;BA.debugLine="parsing_testo(Result, pages.Size - 1)";
_parsing_testo(_result,(int) (_pages.getSize()-1));
 if (true) break;

case 81:
//C
this.state = 82;
 //BA.debugLineNum = 1494;BA.debugLine="dlgdismiss";
_dlgdismiss();
 //BA.debugLineNum = 1495;BA.debugLine="Log(\"Errore Caricamento \" & ScegliElementi.Menu.";
anywheresoftware.b4a.keywords.Common.LogImpl("42752596","Errore Caricamento "+parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()+"! Controlla il tuo collegamento a Internet!",0);
 //BA.debugLineNum = 1496;BA.debugLine="If silenzioso = False And Starter.inchiusura = F";
if (true) break;

case 82:
//if
this.state = 87;
if (_silenzioso==anywheresoftware.b4a.keywords.Common.False && parent.mostCurrent._starter._inchiusura /*boolean*/ ==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 84;
;}if (true) break;

case 84:
//C
this.state = 87;
_snackshow("Errore Caricamento "+parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()+"! Controlla il tuo collegamento a Internet!",anywheresoftware.b4a.keywords.Common.True);
if (true) break;

case 87:
//C
this.state = 88;
;
 //BA.debugLineNum = 1498;BA.debugLine="If indirizzi.IsInitialized = True Then";
if (true) break;

case 88:
//if
this.state = 103;
if (parent.mostCurrent._indirizzi.IsInitialized()==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 90;
}else {
this.state = 102;
}if (true) break;

case 90:
//C
this.state = 91;
 //BA.debugLineNum = 1499;BA.debugLine="If indirizzi.Size > 0 Then page = page - numero";
if (true) break;

case 91:
//if
this.state = 96;
if (parent.mostCurrent._indirizzi.getSize()>0) { 
this.state = 93;
;}if (true) break;

case 93:
//C
this.state = 96;
parent._page = (int) (parent._page-_numeroarticoli);
if (true) break;

case 96:
//C
this.state = 97;
;
 //BA.debugLineNum = 1500;BA.debugLine="If indirizzi.Size = 0 Then";
if (true) break;

case 97:
//if
this.state = 100;
if (parent.mostCurrent._indirizzi.getSize()==0) { 
this.state = 99;
}if (true) break;

case 99:
//C
this.state = 100;
 //BA.debugLineNum = 1501;BA.debugLine="got = False";
parent._got = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1502;BA.debugLine="DSBottomNavigationView1.CheckedItem = 1";
parent.mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (1));
 if (true) break;

case 100:
//C
this.state = 103;
;
 if (true) break;

case 102:
//C
this.state = 103;
 //BA.debugLineNum = 1505;BA.debugLine="got = False";
parent._got = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1506;BA.debugLine="DSBottomNavigationView1.CheckedItem = 1";
parent.mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (1));
 if (true) break;
;
 //BA.debugLineNum = 1509;BA.debugLine="If reloadmode Then page = backuppage";

case 103:
//if
this.state = 108;
if (parent._reloadmode) { 
this.state = 105;
;}if (true) break;

case 105:
//C
this.state = 108;
parent._page = _backuppage;
if (true) break;

case 108:
//C
this.state = 109;
;
 //BA.debugLineNum = 1510;BA.debugLine="If reloadmode Then pagenotizia = backuppagenotiz";
if (true) break;

case 109:
//if
this.state = 114;
if (parent._reloadmode) { 
this.state = 111;
;}if (true) break;

case 111:
//C
this.state = 114;
parent._pagenotizia = _backuppagenotizia;
if (true) break;

case 114:
//C
this.state = 115;
;
 //BA.debugLineNum = 1512;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"firstt";
if (true) break;

case 115:
//if
this.state = 132;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","firsttime")).equals("true") || parent._reloadinfos) { 
this.state = 117;
}if (true) break;

case 117:
//C
this.state = 118;
 //BA.debugLineNum = 1513;BA.debugLine="If reloadinfos = False Then";
if (true) break;

case 118:
//if
this.state = 121;
if (parent._reloadinfos==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 120;
}if (true) break;

case 120:
//C
this.state = 121;
 //BA.debugLineNum = 1514;BA.debugLine="Codici.DeleteCustomSettings(\"settings\", \"first";
parent.mostCurrent._codici._deletecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","firsttime");
 //BA.debugLineNum = 1515;BA.debugLine="primavolta = True";
parent._primavolta = anywheresoftware.b4a.keywords.Common.True;
 if (true) break;

case 121:
//C
this.state = 122;
;
 //BA.debugLineNum = 1517;BA.debugLine="numeroselezionato = 2";
parent._numeroselezionato = (int) (2);
 //BA.debugLineNum = 1518;BA.debugLine="DSBottomNavigationView1.CheckedItem = 1";
parent.mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (1));
 //BA.debugLineNum = 1519;BA.debugLine="If reloadinfos = False Then PanelNothing_ShowHi";
if (true) break;

case 122:
//if
this.state = 127;
if (parent._reloadinfos==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 124;
;}if (true) break;

case 124:
//C
this.state = 127;
_panelnothing_showhide(anywheresoftware.b4a.keywords.Common.True,"");
if (true) break;

case 127:
//C
this.state = 128;
;
 //BA.debugLineNum = 1520;BA.debugLine="If reloadinfos Then";
if (true) break;

case 128:
//if
this.state = 131;
if (parent._reloadinfos) { 
this.state = 130;
}if (true) break;

case 130:
//C
this.state = 131;
 //BA.debugLineNum = 1521;BA.debugLine="snackshow(\"Errore! Controlla il tuo collegamen";
_snackshow("Errore! Controlla il tuo collegamento ad Internet!",anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1522;BA.debugLine="SwipeHomeOK";
_swipehomeok();
 if (true) break;

case 131:
//C
this.state = 132;
;
 if (true) break;

case 132:
//C
this.state = 133;
;
 //BA.debugLineNum = 1526;BA.debugLine="notizie = False";
_notizie = anywheresoftware.b4a.keywords.Common.False;
 if (true) break;
;
 //BA.debugLineNum = 1529;BA.debugLine="If reloadmode = True And notizie = False Then";

case 133:
//if
this.state = 136;
if (parent._reloadmode==anywheresoftware.b4a.keywords.Common.True && _notizie==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 135;
}if (true) break;

case 135:
//C
this.state = 136;
 //BA.debugLineNum = 1530;BA.debugLine="Swipe.RefreshCompleted";
parent.mostCurrent._swipe._refreshcompleted /*String*/ ();
 //BA.debugLineNum = 1531;BA.debugLine="ProgressBar1.Visible = False";
parent.mostCurrent._progressbar1.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1532;BA.debugLine="reloadmode = False";
parent._reloadmode = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1533;BA.debugLine="lblPullToRefresh.Text = \"Ricarica \" & ScegliElem";
parent.mostCurrent._lblpulltorefresh.setText(BA.ObjectToCharSequence("Ricarica "+parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()));
 if (true) break;

case 136:
//C
this.state = -1;
;
 //BA.debugLineNum = 1537;BA.debugLine="scrollato = False";
parent._scrollato = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1538;BA.debugLine="End Sub";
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
public static String  _globals() throws Exception{
 //BA.debugLineNum = 33;BA.debugLine="Sub Globals";
 //BA.debugLineNum = 35;BA.debugLine="Private mode As String = \"classic\"";
mostCurrent._mode = "classic";
 //BA.debugLineNum = 36;BA.debugLine="Private CurrentCLV As CustomListView";
mostCurrent._currentclv = new b4a.example3.customlistview();
 //BA.debugLineNum = 37;BA.debugLine="Dim snack As DSSnackbar";
mostCurrent._snack = new de.amberhome.objects.SnackbarWrapper();
 //BA.debugLineNum = 38;BA.debugLine="Private DSBottomNavigationView1 As DSBottomNaviga";
mostCurrent._dsbottomnavigationview1 = new de.amberhome.objects.BottomNavigationViewWrapper();
 //BA.debugLineNum = 39;BA.debugLine="Private NavDrawer As DSNavigationDrawer";
mostCurrent._navdrawer = new de.amberhome.objects.NavigationDrawerWrapper();
 //BA.debugLineNum = 40;BA.debugLine="Private ToolBar As ACToolBarLight";
mostCurrent._toolbar = new de.amberhome.objects.appcompat.ACToolbarLightWrapper();
 //BA.debugLineNum = 41;BA.debugLine="Private ScegliElementi As DSBottomNavigationView";
mostCurrent._sceglielementi = new de.amberhome.objects.BottomNavigationViewWrapper();
 //BA.debugLineNum = 42;BA.debugLine="Private avviata As Boolean = False";
_avviata = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 43;BA.debugLine="Private TimmyPanel As Panel";
mostCurrent._timmypanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 44;BA.debugLine="Private finishload As Boolean = True";
_finishload = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 45;BA.debugLine="Private latestdialog As String = \"\"";
mostCurrent._latestdialog = "";
 //BA.debugLineNum = 48;BA.debugLine="Private xml As XmlLayoutBuilder";
mostCurrent._xml = new anywheresoftware.b4a.object.XmlLayoutBuilder();
 //BA.debugLineNum = 49;BA.debugLine="Private PanelDefault As Panel";
mostCurrent._paneldefault = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 50;BA.debugLine="Private SlideShow As ImageSlider";
mostCurrent._slideshow = new cantone.appmobile.imageslider();
 //BA.debugLineNum = 51;BA.debugLine="Private CLVD As CustomListView";
mostCurrent._clvd = new b4a.example3.customlistview();
 //BA.debugLineNum = 52;BA.debugLine="Private PanelLoad As Panel";
mostCurrent._panelload = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 53;BA.debugLine="Private PanelOther As Panel";
mostCurrent._panelother = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 54;BA.debugLine="Private got As Boolean = False";
_got = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 55;BA.debugLine="Dim numeroselezionato As Int = 1";
_numeroselezionato = (int) (1);
 //BA.debugLineNum = 56;BA.debugLine="Dim recentview As String = \"home\"";
mostCurrent._recentview = "home";
 //BA.debugLineNum = 57;BA.debugLine="Dim PanelMenu As Panel";
mostCurrent._panelmenu = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 58;BA.debugLine="Dim ultimoavviso As B4XView = Null";
mostCurrent._ultimoavviso = new anywheresoftware.b4a.objects.B4XViewWrapper();
mostCurrent._ultimoavviso.setObject((java.lang.Object)(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 59;BA.debugLine="Dim ultimecircolari As B4XView = Null";
mostCurrent._ultimecircolari = new anywheresoftware.b4a.objects.B4XViewWrapper();
mostCurrent._ultimecircolari.setObject((java.lang.Object)(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 60;BA.debugLine="Private NoticeTitle As Label";
mostCurrent._noticetitle = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 61;BA.debugLine="Private NoticeDescription As Label";
mostCurrent._noticedescription = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 62;BA.debugLine="Private PanelNotice As Panel";
mostCurrent._panelnotice = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 63;BA.debugLine="Private SwipeHome As CLVSwipe";
mostCurrent._swipehome = new cantone.appmobile.clvswipe();
 //BA.debugLineNum = 64;BA.debugLine="Private ProgressBarHome As ProgressBar";
mostCurrent._progressbarhome = new anywheresoftware.b4a.objects.ProgressBarWrapper();
 //BA.debugLineNum = 65;BA.debugLine="Private lblPullToRefreshHome As Label";
mostCurrent._lblpulltorefreshhome = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 66;BA.debugLine="Private reloadinfos As Boolean = False";
_reloadinfos = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 67;BA.debugLine="Private ReadMoreNotice As Label";
mostCurrent._readmorenotice = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 68;BA.debugLine="Private PanelNothingHeight As Int";
_panelnothingheight = 0;
 //BA.debugLineNum = 71;BA.debugLine="Public indirizzi As List";
mostCurrent._indirizzi = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 72;BA.debugLine="Dim url As String = veryurl & \"circolari?format=f";
mostCurrent._url = _veryurl+"circolari?format=feed&type=rss&start="+BA.NumberToString(0);
 //BA.debugLineNum = 73;BA.debugLine="Dim notop As Boolean = False";
_notop = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 74;BA.debugLine="Public CLV1 As CustomListView";
mostCurrent._clv1 = new b4a.example3.customlistview();
 //BA.debugLineNum = 75;BA.debugLine="Private lblTitle As Label";
mostCurrent._lbltitle = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 76;BA.debugLine="Private lblAction1 As Label";
mostCurrent._lblaction1 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 77;BA.debugLine="Private lblAction2 As Label";
mostCurrent._lblaction2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 78;BA.debugLine="Private lblDate As Label";
mostCurrent._lbldate = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 79;BA.debugLine="Private selected As Int";
_selected = 0;
 //BA.debugLineNum = 80;BA.debugLine="Private reloadmode As Boolean = False";
_reloadmode = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 81;BA.debugLine="Private lblPullToRefresh As B4XView";
mostCurrent._lblpulltorefresh = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 82;BA.debugLine="Private ProgressBar1 As B4XView";
mostCurrent._progressbar1 = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 83;BA.debugLine="Private Swipe As CLVSwipe";
mostCurrent._swipe = new cantone.appmobile.clvswipe();
 //BA.debugLineNum = 84;BA.debugLine="Dim numeroselezionato2 As Int = 2";
_numeroselezionato2 = (int) (2);
 //BA.debugLineNum = 85;BA.debugLine="Dim numeroarticoliperpage As Int = 30";
_numeroarticoliperpage = (int) (30);
 //BA.debugLineNum = 86;BA.debugLine="Dim pagenotizia As Int = 0";
_pagenotizia = (int) (0);
 //BA.debugLineNum = 87;BA.debugLine="Dim scrollato As Boolean = False";
_scrollato = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 88;BA.debugLine="Dim scrollaa As Int";
_scrollaa = 0;
 //BA.debugLineNum = 89;BA.debugLine="Private lblDescrizione As Label";
mostCurrent._lbldescrizione = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 90;BA.debugLine="Private lblDescrizioneMore As Label";
mostCurrent._lbldescrizionemore = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 93;BA.debugLine="Private CLV2 As CustomListView";
mostCurrent._clv2 = new b4a.example3.customlistview();
 //BA.debugLineNum = 94;BA.debugLine="Dim NoFav As Panel";
mostCurrent._nofav = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 95;BA.debugLine="Private lblTitleFav As Label";
mostCurrent._lbltitlefav = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 96;BA.debugLine="Private lblAction1Fav As Label";
mostCurrent._lblaction1fav = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 97;BA.debugLine="Private lblAction2Fav As Label";
mostCurrent._lblaction2fav = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 98;BA.debugLine="Private lblDateFav As Label";
mostCurrent._lbldatefav = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 99;BA.debugLine="Private lblNumFav As Label";
mostCurrent._lblnumfav = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 100;BA.debugLine="Private preferiti As List";
mostCurrent._preferiti = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 101;BA.debugLine="Private reloadfav As Boolean = False";
_reloadfav = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 102;BA.debugLine="Private lblDescrizioneFav As Label";
mostCurrent._lbldescrizionefav = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 103;BA.debugLine="Private lblDescrizioneMoreFav As Label";
mostCurrent._lbldescrizionemorefav = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 106;BA.debugLine="Private TutorialPanel As Panel";
mostCurrent._tutorialpanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 109;BA.debugLine="Private CLV3 As CustomListView";
mostCurrent._clv3 = new b4a.example3.customlistview();
 //BA.debugLineNum = 110;BA.debugLine="Private ResetPanel As Panel";
mostCurrent._resetpanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 111;BA.debugLine="Private FunctionsPanel As Panel";
mostCurrent._functionspanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 112;BA.debugLine="Private UpdatePanel As Panel";
mostCurrent._updatepanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 113;BA.debugLine="Private checkseen As CheckBox";
mostCurrent._checkseen = new anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper();
 //BA.debugLineNum = 114;BA.debugLine="Private LoadSet As Boolean";
_loadset = false;
 //BA.debugLineNum = 115;BA.debugLine="Private LabelVersion As Label";
mostCurrent._labelversion = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 116;BA.debugLine="Private PanelInfoSettings As Panel";
mostCurrent._panelinfosettings = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 117;BA.debugLine="Private DetermineTime As SeekBar";
mostCurrent._determinetime = new anywheresoftware.b4a.objects.SeekBarWrapper();
 //BA.debugLineNum = 118;BA.debugLine="Private DetermineTimeText As Label";
mostCurrent._determinetimetext = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 119;BA.debugLine="Private checkcircolari As CheckBox";
mostCurrent._checkcircolari = new anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper();
 //BA.debugLineNum = 120;BA.debugLine="Private checknotice As CheckBox";
mostCurrent._checknotice = new anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper();
 //BA.debugLineNum = 121;BA.debugLine="Private checkonlywifi As CheckBox";
mostCurrent._checkonlywifi = new anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper();
 //BA.debugLineNum = 122;BA.debugLine="Private StylePanel As Panel";
mostCurrent._stylepanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 123;BA.debugLine="Private checksavefav As CheckBox";
mostCurrent._checksavefav = new anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper();
 //BA.debugLineNum = 124;BA.debugLine="Private ClassicStyle As Button";
mostCurrent._classicstyle = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 125;BA.debugLine="Private NewStyle As Button";
mostCurrent._newstyle = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 126;BA.debugLine="Private AttivitaPanel As Panel";
mostCurrent._attivitapanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 127;BA.debugLine="Private ButtonActHome As Button";
mostCurrent._buttonacthome = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 128;BA.debugLine="Private ButtonActNotizie As Button";
mostCurrent._buttonactnotizie = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 129;BA.debugLine="Private ButtonActOrario As Button";
mostCurrent._buttonactorario = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 130;BA.debugLine="Private checkeventi As CheckBox";
mostCurrent._checkeventi = new anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper();
 //BA.debugLineNum = 131;BA.debugLine="Private checknotifiche As Switch";
mostCurrent._checknotifiche = new anywheresoftware.b4a.objects.SwitchWrapper();
 //BA.debugLineNum = 134;BA.debugLine="Private RecentCirc1 As Label";
mostCurrent._recentcirc1 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 135;BA.debugLine="Private RecentCirc2 As Label";
mostCurrent._recentcirc2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 136;BA.debugLine="Private RecentCirc3 As Label";
mostCurrent._recentcirc3 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 137;BA.debugLine="Private RecentCirc As List";
mostCurrent._recentcirc = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 138;BA.debugLine="Private CircolariPanel As Panel";
mostCurrent._circolaripanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 141;BA.debugLine="Private SearchView1 As SearchView";
mostCurrent._searchview1 = new cantone.appmobile.searchview();
 //BA.debugLineNum = 142;BA.debugLine="Private ime As IME";
mostCurrent._ime = new anywheresoftware.b4a.objects.IME();
 //BA.debugLineNum = 143;BA.debugLine="Dim latestsearchrem As String = \"circolari\"";
mostCurrent._latestsearchrem = "circolari";
 //BA.debugLineNum = 144;BA.debugLine="Private SearchCircolari As Button";
mostCurrent._searchcircolari = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 145;BA.debugLine="Private SearchNotizie As Button";
mostCurrent._searchnotizie = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 148;BA.debugLine="Private CLV4 As CustomListView";
mostCurrent._clv4 = new b4a.example3.customlistview();
 //BA.debugLineNum = 149;BA.debugLine="Private ContactsPanel As Panel";
mostCurrent._contactspanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 150;BA.debugLine="Private LinkScroll As CustomListView";
mostCurrent._linkscroll = new b4a.example3.customlistview();
 //BA.debugLineNum = 151;BA.debugLine="Private LinkName As Label";
mostCurrent._linkname = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 152;BA.debugLine="Private PanelWeb As Panel";
mostCurrent._panelweb = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 153;BA.debugLine="Private WebSite As Button";
mostCurrent._website = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 154;BA.debugLine="Public LinkList As List";
mostCurrent._linklist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 155;BA.debugLine="Private PhonePanel As Panel";
mostCurrent._phonepanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 156;BA.debugLine="Private ContactMePanel As Panel";
mostCurrent._contactmepanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 157;BA.debugLine="Private SchoolInfoPanel As Panel";
mostCurrent._schoolinfopanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 158;BA.debugLine="Private SchoolInfo As Label";
mostCurrent._schoolinfo = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 159;BA.debugLine="Private MeDescription As Label";
mostCurrent._medescription = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 160;BA.debugLine="Private PanelAboutMe As Panel";
mostCurrent._panelaboutme = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 163;BA.debugLine="Private CLV5 As CustomListView";
mostCurrent._clv5 = new b4a.example3.customlistview();
 //BA.debugLineNum = 164;BA.debugLine="Private DocentiPanel As Panel";
mostCurrent._docentipanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 165;BA.debugLine="Private DocenteLabel As Label";
mostCurrent._docentelabel = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 166;BA.debugLine="Private GiornoLabel As Label";
mostCurrent._giornolabel = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 167;BA.debugLine="Private ora1 As Label";
mostCurrent._ora1 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 168;BA.debugLine="Private ora2 As Label";
mostCurrent._ora2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 169;BA.debugLine="Private ora3 As Label";
mostCurrent._ora3 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 170;BA.debugLine="Private ora4 As Label";
mostCurrent._ora4 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 171;BA.debugLine="Private ora5 As Label";
mostCurrent._ora5 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 172;BA.debugLine="Private ora6 As Label";
mostCurrent._ora6 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 173;BA.debugLine="Private ImageLibero As ImageView";
mostCurrent._imagelibero = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 176;BA.debugLine="Private NomeUtente As DSFloatLabelEditText";
mostCurrent._nomeutente = new de.amberhome.objects.FloatlabelEditTextWrapper();
 //BA.debugLineNum = 177;BA.debugLine="Private PanelNothing As Panel";
mostCurrent._panelnothing = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 178;BA.debugLine="Private PanelNothing2 As CustomListView";
mostCurrent._panelnothing2 = new b4a.example3.customlistview();
 //BA.debugLineNum = 179;BA.debugLine="Private UserText As Label";
mostCurrent._usertext = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 180;BA.debugLine="Private UserControl As Label";
mostCurrent._usercontrol = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 181;BA.debugLine="Private primavolta As Boolean = False";
_primavolta = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 182;BA.debugLine="Private SaveUser As Button";
mostCurrent._saveuser = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 185;BA.debugLine="Private LoadEventProgress As ProgressBar";
mostCurrent._loadeventprogress = new anywheresoftware.b4a.objects.ProgressBarWrapper();
 //BA.debugLineNum = 186;BA.debugLine="Private PanelRecentEvents As Panel";
mostCurrent._panelrecentevents = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 187;BA.debugLine="Private PanelRecentEvents2 As AHViewPager";
mostCurrent._panelrecentevents2 = new de.amberhome.viewpager.AHViewPager();
 //BA.debugLineNum = 188;BA.debugLine="Private PC As AHPageContainer";
mostCurrent._pc = new de.amberhome.viewpager.AHPageContainer();
 //BA.debugLineNum = 189;BA.debugLine="Private listaeventi As List";
mostCurrent._listaeventi = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 190;BA.debugLine="Private DataEvento As Label";
mostCurrent._dataevento = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 191;BA.debugLine="Private TitoloEvento As Label";
mostCurrent._titoloevento = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 192;BA.debugLine="Private DescrizioneEvento As Label";
mostCurrent._descrizioneevento = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 193;BA.debugLine="Private NumeroEvento As Label";
mostCurrent._numeroevento = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 194;BA.debugLine="Private EventTabs As DSTabLayout";
mostCurrent._eventtabs = new de.amberhome.objects.TabLayoutWrapper();
 //BA.debugLineNum = 195;BA.debugLine="Private ReadMoreEvent As Label";
mostCurrent._readmoreevent = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 196;BA.debugLine="Dim reloadevents As Boolean = False";
_reloadevents = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 197;BA.debugLine="Private LuogoEvento As Label";
mostCurrent._luogoevento = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 198;BA.debugLine="Private IconaEvento As Label";
mostCurrent._iconaevento = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 201;BA.debugLine="Private unoButton As Button";
mostCurrent._unobutton = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 202;BA.debugLine="Private dueButton As Button";
mostCurrent._duebutton = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 203;BA.debugLine="Private treButton As Button";
mostCurrent._trebutton = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 204;BA.debugLine="Private unoLabel As Label";
mostCurrent._unolabel = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 205;BA.debugLine="Private dueLabel As Label";
mostCurrent._duelabel = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 206;BA.debugLine="Private treLabel As Label";
mostCurrent._trelabel = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 207;BA.debugLine="Private ListIcons As CustomListView";
mostCurrent._listicons = new b4a.example3.customlistview();
 //BA.debugLineNum = 208;BA.debugLine="Private unoEdit2 As Label";
mostCurrent._unoedit2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 209;BA.debugLine="Private unoEdit3 As Label";
mostCurrent._unoedit3 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 210;BA.debugLine="Private dueEdit2 As Label";
mostCurrent._dueedit2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 211;BA.debugLine="Private dueEdit3 As Label";
mostCurrent._dueedit3 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 212;BA.debugLine="Private treEdit2 As Label";
mostCurrent._treedit2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 213;BA.debugLine="Private treEdit3 As Label";
mostCurrent._treedit3 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 216;BA.debugLine="Private lblAvviso As Label";
mostCurrent._lblavviso = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 217;BA.debugLine="Private ImageAvviso As ImageView";
mostCurrent._imageavviso = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 218;BA.debugLine="Private ProgressBarAvviso As ProgressBar";
mostCurrent._progressbaravviso = new anywheresoftware.b4a.objects.ProgressBarWrapper();
 //BA.debugLineNum = 219;BA.debugLine="Private PanelAvvisoLoad As Panel";
mostCurrent._panelavvisoload = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 222;BA.debugLine="Private ImmagineZoom As WebView";
mostCurrent._immaginezoom = new anywheresoftware.b4a.objects.WebViewWrapper();
 //BA.debugLineNum = 223;BA.debugLine="End Sub";
return "";
}
public static String  _gotoaction(String _action) throws Exception{
String _leggi = "";
 //BA.debugLineNum = 2874;BA.debugLine="Sub gotoAction(action As String)";
 //BA.debugLineNum = 2875;BA.debugLine="If action = \"uno\" Or action = \"due\" Or action = \"";
if ((_action).equals("uno") || (_action).equals("due") || (_action).equals("tre")) { 
 //BA.debugLineNum = 2876;BA.debugLine="Dim leggi As String = Codici.ReadCustomSettings(";
_leggi = mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","action"+_action);
 //BA.debugLineNum = 2877;BA.debugLine="If leggi <> \"\" Then";
if ((_leggi).equals("") == false) { 
 //BA.debugLineNum = 2878;BA.debugLine="action = leggi";
_action = _leggi;
 }else {
 //BA.debugLineNum = 2880;BA.debugLine="If action = \"uno\" Then action = \"impostazioni\"";
if ((_action).equals("uno")) { 
_action = "impostazioni";};
 //BA.debugLineNum = 2881;BA.debugLine="If action = \"due\" Then action = \"orario\"";
if ((_action).equals("due")) { 
_action = "orario";};
 //BA.debugLineNum = 2882;BA.debugLine="If action = \"tre\" Then action = \"informazioni\"";
if ((_action).equals("tre")) { 
_action = "informazioni";};
 };
 };
 //BA.debugLineNum = 2886;BA.debugLine="Select action";
switch (BA.switchObjectToInt(_action,"orario","impostazioni","informazioni","avvisi","circolari","notizie","preferiti","ricerca","ricarica","pannello","scegli","eventinotifica")) {
case 0: {
 //BA.debugLineNum = 2888;BA.debugLine="DSBottomNavigationView1.Menu.GetItem(4).Title =";
mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (4)).setTitle(BA.ObjectToCharSequence("Orario"));
 //BA.debugLineNum = 2889;BA.debugLine="DSBottomNavigationView1.Menu.GetItem(4).Icon =";
mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (4)).setIcon(mostCurrent._xml.GetDrawable("baseline_date_range_black_24"));
 //BA.debugLineNum = 2890;BA.debugLine="numeroselezionato = 0";
_numeroselezionato = (int) (0);
 //BA.debugLineNum = 2891;BA.debugLine="DSBottomNavigationView1.CheckedItem = 5";
mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (5));
 break; }
case 1: {
 //BA.debugLineNum = 2893;BA.debugLine="DSBottomNavigationView1.Menu.GetItem(4).Title =";
mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (4)).setTitle(BA.ObjectToCharSequence("Impostazioni"));
 //BA.debugLineNum = 2894;BA.debugLine="DSBottomNavigationView1.Menu.GetItem(4).Icon =";
mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (4)).setIcon(mostCurrent._xml.GetDrawable("ic_settings_black_24dp"));
 //BA.debugLineNum = 2895;BA.debugLine="numeroselezionato = 0";
_numeroselezionato = (int) (0);
 //BA.debugLineNum = 2896;BA.debugLine="DSBottomNavigationView1.CheckedItem = 5";
mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (5));
 break; }
case 2: {
 //BA.debugLineNum = 2898;BA.debugLine="DSBottomNavigationView1.Menu.GetItem(4).Title =";
mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (4)).setTitle(BA.ObjectToCharSequence("Informazioni"));
 //BA.debugLineNum = 2899;BA.debugLine="DSBottomNavigationView1.Menu.GetItem(4).Icon =";
mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (4)).setIcon(mostCurrent._xml.GetDrawable("ic_help_black_24dp"));
 //BA.debugLineNum = 2900;BA.debugLine="numeroselezionato = 0";
_numeroselezionato = (int) (0);
 //BA.debugLineNum = 2901;BA.debugLine="DSBottomNavigationView1.CheckedItem = 5";
mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (5));
 break; }
case 3: {
 //BA.debugLineNum = 2903;BA.debugLine="notop = True";
_notop = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 2904;BA.debugLine="ScegliElementi.CheckedItem = 1";
mostCurrent._sceglielementi.setCheckedItem((int) (1));
 //BA.debugLineNum = 2905;BA.debugLine="DSBottomNavigationView1.CheckedItem = 2";
mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (2));
 break; }
case 4: {
 //BA.debugLineNum = 2907;BA.debugLine="notop = True";
_notop = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 2908;BA.debugLine="ScegliElementi.CheckedItem = 2";
mostCurrent._sceglielementi.setCheckedItem((int) (2));
 //BA.debugLineNum = 2909;BA.debugLine="DSBottomNavigationView1.CheckedItem = 2";
mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (2));
 break; }
case 5: {
 //BA.debugLineNum = 2911;BA.debugLine="notop = True";
_notop = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 2912;BA.debugLine="ScegliElementi.CheckedItem = 3";
mostCurrent._sceglielementi.setCheckedItem((int) (3));
 //BA.debugLineNum = 2913;BA.debugLine="DSBottomNavigationView1.CheckedItem = 2";
mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (2));
 break; }
case 6: {
 //BA.debugLineNum = 2915;BA.debugLine="DSBottomNavigationView1.CheckedItem = 4";
mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (4));
 break; }
case 7: {
 //BA.debugLineNum = 2917;BA.debugLine="DSBottomNavigationView1.CheckedItem = 3";
mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (3));
 break; }
case 8: {
 //BA.debugLineNum = 2919;BA.debugLine="Caricamento(\"Attendi ...\", True)";
_caricamento("Attendi ...",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 2920;BA.debugLine="SwipeHome_RefreshRequested";
_swipehome_refreshrequested();
 break; }
case 9: {
 //BA.debugLineNum = 2922;BA.debugLine="If mode = \"classic\" Then";
if ((mostCurrent._mode).equals("classic")) { 
 //BA.debugLineNum = 2923;BA.debugLine="NavDrawer.OpenDrawer";
mostCurrent._navdrawer.OpenDrawer();
 }else {
 //BA.debugLineNum = 2925;BA.debugLine="snackshow(\"Impossibile aprire il Pannello, è s";
_snackshow("Impossibile aprire il Pannello, è stato impostato lo stile moderno, passa a quello Classico.",anywheresoftware.b4a.keywords.Common.True);
 };
 break; }
case 10: {
 //BA.debugLineNum = 2928;BA.debugLine="DSBottomNavigationView1.Menu.GetItem(4).Title =";
mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (4)).setTitle(BA.ObjectToCharSequence("Altro"));
 //BA.debugLineNum = 2929;BA.debugLine="DSBottomNavigationView1.Menu.GetItem(4).Icon =";
mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (4)).setIcon(mostCurrent._xml.GetDrawable("baseline_explore_black_24"));
 //BA.debugLineNum = 2930;BA.debugLine="numeroselezionato = 0";
_numeroselezionato = (int) (0);
 //BA.debugLineNum = 2931;BA.debugLine="DSBottomNavigationView1.CheckedItem = 5";
mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (5));
 break; }
case 11: {
 //BA.debugLineNum = 2933;BA.debugLine="errortype = \"vaievento\"";
_errortype = "vaievento";
 //BA.debugLineNum = 2934;BA.debugLine="numeroselezionato = 0";
_numeroselezionato = (int) (0);
 //BA.debugLineNum = 2935;BA.debugLine="DSBottomNavigationView1.CheckedItem = 1";
mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (1));
 break; }
}
;
 //BA.debugLineNum = 2937;BA.debugLine="End Sub";
return "";
}
public static String  _iconremove_click() throws Exception{
anywheresoftware.b4a.objects.LabelWrapper _boh = null;
 //BA.debugLineNum = 3076;BA.debugLine="Sub IconRemove_Click";
 //BA.debugLineNum = 3077;BA.debugLine="Dim boh As Label = Sender";
_boh = new anywheresoftware.b4a.objects.LabelWrapper();
_boh.setObject((android.widget.TextView)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA)));
 //BA.debugLineNum = 3078;BA.debugLine="If Not(boh.Text <> Chr(0xE148) And boh.Text <> \"A";
if (anywheresoftware.b4a.keywords.Common.Not((_boh.getText()).equals(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xe148)))) == false && (_boh.getText()).equals("Aggiungi") == false)) { 
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("Premi una delle icone in basso per aggiungere elementi."),anywheresoftware.b4a.keywords.Common.True);};
 //BA.debugLineNum = 3079;BA.debugLine="End Sub";
return "";
}
public static String  _iconremove_longclick() throws Exception{
anywheresoftware.b4a.objects.LabelWrapper _boh = null;
anywheresoftware.b4a.objects.LabelWrapper _la = null;
anywheresoftware.b4a.objects.LabelWrapper _la2 = null;
 //BA.debugLineNum = 3051;BA.debugLine="Sub IconRemove_LongClick";
 //BA.debugLineNum = 3052;BA.debugLine="Dim boh As Label = Sender";
_boh = new anywheresoftware.b4a.objects.LabelWrapper();
_boh.setObject((android.widget.TextView)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA)));
 //BA.debugLineNum = 3053;BA.debugLine="If boh.Text <> Chr(0xE148) And boh.Text <> \"Aggiu";
if ((_boh.getText()).equals(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xe148)))) == false && (_boh.getText()).equals("Aggiungi") == false) { 
 //BA.debugLineNum = 3054;BA.debugLine="Dim la As Label";
_la = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 3055;BA.debugLine="Dim la2 As Label";
_la2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 3056;BA.debugLine="If boh.Tag = \"uno\" Then";
if ((_boh.getTag()).equals((Object)("uno"))) { 
 //BA.debugLineNum = 3057;BA.debugLine="la = unoEdit2";
_la = mostCurrent._unoedit2;
 //BA.debugLineNum = 3058;BA.debugLine="la2 = unoEdit3";
_la2 = mostCurrent._unoedit3;
 }else if((_boh.getTag()).equals((Object)("due"))) { 
 //BA.debugLineNum = 3060;BA.debugLine="la = dueEdit2";
_la = mostCurrent._dueedit2;
 //BA.debugLineNum = 3061;BA.debugLine="la2 = dueEdit3";
_la2 = mostCurrent._dueedit3;
 }else if((_boh.getTag()).equals((Object)("tre"))) { 
 //BA.debugLineNum = 3063;BA.debugLine="la = treEdit2";
_la = mostCurrent._treedit2;
 //BA.debugLineNum = 3064;BA.debugLine="la2 = treEdit3";
_la2 = mostCurrent._treedit3;
 };
 //BA.debugLineNum = 3067;BA.debugLine="la.Text = Codici.DaSezioneaIcona(\"aggiungi\")";
_la.setText(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneaicona /*char*/ (mostCurrent.activityBA,"aggiungi")));
 //BA.debugLineNum = 3068;BA.debugLine="la2.Text = Codici.DaSezioneaTitolo(\"aggiungi\")";
_la2.setText(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneatitolo /*String*/ (mostCurrent.activityBA,"aggiungi")));
 //BA.debugLineNum = 3069;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"action\"";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","action"+BA.ObjectToString(_boh.getTag()),"aggiungi");
 //BA.debugLineNum = 3070;BA.debugLine="la2.TextSize = Codici.AdattaTesto(la2, la2.Text)";
_la2.setTextSize((float) (mostCurrent._codici._adattatesto /*int*/ (mostCurrent.activityBA,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_la2.getObject())),_la2.getText())));
 }else {
 //BA.debugLineNum = 3072;BA.debugLine="ToastMessageShow(\"Premi una delle icone in basso";
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("Premi una delle icone in basso per aggiungere elementi."),anywheresoftware.b4a.keywords.Common.True);
 };
 //BA.debugLineNum = 3074;BA.debugLine="End Sub";
return "";
}
public static String  _iconz_click() throws Exception{
anywheresoftware.b4a.objects.LabelWrapper _boh = null;
anywheresoftware.b4a.objects.LabelWrapper _curlabel = null;
anywheresoftware.b4a.objects.LabelWrapper _curlabel2 = null;
 //BA.debugLineNum = 3010;BA.debugLine="Sub iconz_Click";
 //BA.debugLineNum = 3011;BA.debugLine="Dim boh As Label = Sender";
_boh = new anywheresoftware.b4a.objects.LabelWrapper();
_boh.setObject((android.widget.TextView)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA)));
 //BA.debugLineNum = 3013;BA.debugLine="Dim curLabel As Label";
_curlabel = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 3014;BA.debugLine="Dim curLabel2 As Label";
_curlabel2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 3016;BA.debugLine="If unoEdit3.Text <> \"Aggiungi\" And dueEdit3.Text";
if ((mostCurrent._unoedit3.getText()).equals("Aggiungi") == false && (mostCurrent._dueedit3.getText()).equals("Aggiungi") == false && (mostCurrent._treedit3.getText()).equals("Aggiungi") == false) { 
 //BA.debugLineNum = 3018;BA.debugLine="ToastMessageShow(\"Rimuovi almeno un elemento pri";
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("Rimuovi almeno un elemento prima di aggiungerne un altro!"),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3019;BA.debugLine="Return";
if (true) return "";
 }else if((_boh.getTag()).equals((Object)(mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","actionuno"))) || (_boh.getTag()).equals((Object)(mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","actiondue"))) || (_boh.getTag()).equals((Object)(mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","actiontre")))) { 
 //BA.debugLineNum = 3022;BA.debugLine="ToastMessageShow(\"Questo elemento è stato già ag";
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("Questo elemento è stato già aggiunto!"),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3023;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 3026;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"actionu";
if ((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","actionuno")).equals("aggiungi")) { 
 //BA.debugLineNum = 3027;BA.debugLine="curLabel = unoEdit2";
_curlabel = mostCurrent._unoedit2;
 //BA.debugLineNum = 3028;BA.debugLine="curLabel2 = unoEdit3";
_curlabel2 = mostCurrent._unoedit3;
 //BA.debugLineNum = 3029;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"actionun";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","actionuno",BA.ObjectToString(_boh.getTag()));
 }else if((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","actiondue")).equals("aggiungi")) { 
 //BA.debugLineNum = 3031;BA.debugLine="curLabel = dueEdit2";
_curlabel = mostCurrent._dueedit2;
 //BA.debugLineNum = 3032;BA.debugLine="curLabel2 = dueEdit3";
_curlabel2 = mostCurrent._dueedit3;
 //BA.debugLineNum = 3033;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"actiondu";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","actiondue",BA.ObjectToString(_boh.getTag()));
 }else if((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","actiontre")).equals("aggiungi")) { 
 //BA.debugLineNum = 3035;BA.debugLine="curLabel = treEdit2";
_curlabel = mostCurrent._treedit2;
 //BA.debugLineNum = 3036;BA.debugLine="curLabel2 = treEdit3";
_curlabel2 = mostCurrent._treedit3;
 //BA.debugLineNum = 3037;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"actiontr";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","actiontre",BA.ObjectToString(_boh.getTag()));
 };
 //BA.debugLineNum = 3040;BA.debugLine="curLabel.Text = Codici.DaSezioneaIcona(boh.Tag)";
_curlabel.setText(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneaicona /*char*/ (mostCurrent.activityBA,BA.ObjectToString(_boh.getTag()))));
 //BA.debugLineNum = 3041;BA.debugLine="curLabel2.Text = Codici.DaSezioneaTitolo(boh.Tag)";
_curlabel2.setText(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneatitolo /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_boh.getTag()))));
 //BA.debugLineNum = 3043;BA.debugLine="curLabel2.TextSize = Codici.AdattaTesto(curLabel2";
_curlabel2.setTextSize((float) (mostCurrent._codici._adattatesto /*int*/ (mostCurrent.activityBA,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_curlabel2.getObject())),_curlabel2.getText())));
 //BA.debugLineNum = 3044;BA.debugLine="End Sub";
return "";
}
public static String  _iconz_longclick() throws Exception{
anywheresoftware.b4a.objects.LabelWrapper _boh = null;
 //BA.debugLineNum = 3046;BA.debugLine="Sub iconz_LongClick";
 //BA.debugLineNum = 3047;BA.debugLine="Dim boh As Label = Sender";
_boh = new anywheresoftware.b4a.objects.LabelWrapper();
_boh.setObject((android.widget.TextView)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA)));
 //BA.debugLineNum = 3048;BA.debugLine="ToastMessageShow(Codici.DaSezioneaTitolo(boh.Tag)";
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneatitolo /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_boh.getTag()))),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3049;BA.debugLine="End Sub";
return "";
}
public static void  _imageavviso_click() throws Exception{
ResumableSub_ImageAvviso_Click rsub = new ResumableSub_ImageAvviso_Click(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_ImageAvviso_Click extends BA.ResumableSub {
public ResumableSub_ImageAvviso_Click(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;
anywheresoftware.b4a.objects.ImageViewWrapper _imageavvisos = null;
String _result = "";
anywheresoftware.b4j.object.JavaObject _jo = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 3692;BA.debugLine="Dim ImageAvvisos As ImageView = Sender";
_imageavvisos = new anywheresoftware.b4a.objects.ImageViewWrapper();
_imageavvisos.setObject((android.widget.ImageView)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA)));
 //BA.debugLineNum = 3693;BA.debugLine="If ImageAvvisos.Tag = \"\" Then Return";
if (true) break;

case 1:
//if
this.state = 6;
if ((_imageavvisos.getTag()).equals((Object)(""))) { 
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
 //BA.debugLineNum = 3695;BA.debugLine="Caricamento(\"Scarico l'Immagine ...\", True)";
_caricamento("Scarico l'Immagine ...",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3696;BA.debugLine="File.Delete(File.DirInternalCache, \"immagineavvis";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternalCache(),"immagineavvisocache");
 //BA.debugLineNum = 3697;BA.debugLine="Wait For(Scarica(ImageAvvisos.Tag, \"file\", \"immag";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica(BA.ObjectToString(_imageavvisos.getTag()),"file","immagineavvisocache",(int) (0),anywheresoftware.b4a.keywords.Common.True));
this.state = 13;
return;
case 13:
//C
this.state = 7;
_result = (String) result[0];
;
 //BA.debugLineNum = 3698;BA.debugLine="dlgdismiss";
_dlgdismiss();
 //BA.debugLineNum = 3700;BA.debugLine="If Result <> \"\" Then";
if (true) break;

case 7:
//if
this.state = 12;
if ((_result).equals("") == false) { 
this.state = 9;
}else {
this.state = 11;
}if (true) break;

case 9:
//C
this.state = 12;
 //BA.debugLineNum = 3701;BA.debugLine="PanelNothing_ShowHide(True, \"ZoomImmagine\")";
_panelnothing_showhide(anywheresoftware.b4a.keywords.Common.True,"ZoomImmagine");
 //BA.debugLineNum = 3703;BA.debugLine="Dim jo As JavaObject = Me";
_jo = new anywheresoftware.b4j.object.JavaObject();
_jo.setObject((java.lang.Object)(main.getObject()));
 //BA.debugLineNum = 3704;BA.debugLine="jo.RunMethod(\"zoom\", Array(ImmagineZoom))";
_jo.RunMethod("zoom",new Object[]{(Object)(parent.mostCurrent._immaginezoom.getObject())});
 //BA.debugLineNum = 3706;BA.debugLine="ImmagineZoom.LoadHtml($\"<img src=\"${xui.FileUri(";
parent.mostCurrent._immaginezoom.LoadHtml(("<img src=\""+anywheresoftware.b4a.keywords.Common.SmartStringFormatter("",(Object)(parent._xui.FileUri(anywheresoftware.b4a.keywords.Common.File.getDirInternalCache(),"immagineavvisocache")))+"\"/>"));
 if (true) break;

case 11:
//C
this.state = 12;
 //BA.debugLineNum = 3708;BA.debugLine="PanelNothing_ShowHide(False, \"ZoomImmagine\")";
_panelnothing_showhide(anywheresoftware.b4a.keywords.Common.False,"ZoomImmagine");
 //BA.debugLineNum = 3709;BA.debugLine="snackshow(\"Si è verificato un errore durante il";
_snackshow("Si è verificato un errore durante il caricamento dell'immagine! Riprova.",anywheresoftware.b4a.keywords.Common.True);
 if (true) break;

case 12:
//C
this.state = -1;
;
 //BA.debugLineNum = 3711;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static String  _ime_heightchanged(int _newheight,int _oldheight) throws Exception{
anywheresoftware.b4a.objects.PanelWrapper _hei = null;
 //BA.debugLineNum = 2629;BA.debugLine="Private Sub IME_HeightChanged (NewHeight As Int, O";
 //BA.debugLineNum = 2630;BA.debugLine="Select recentview";
switch (BA.switchObjectToInt(mostCurrent._recentview,"Search","nothing")) {
case 0: {
 //BA.debugLineNum = 2632;BA.debugLine="If NewHeight < OldHeight Then SearchView1.Activ";
if (_newheight<_oldheight) { 
mostCurrent._searchview1._activityheightchanged /*String*/ ((int) (_newheight-(mostCurrent._searchcircolari.getHeight()*1.5)));};
 //BA.debugLineNum = 2633;BA.debugLine="If NewHeight > OldHeight Then SearchView1.Activ";
if (_newheight>_oldheight) { 
mostCurrent._searchview1._activityheightchanged /*String*/ (mostCurrent._searchview1._maxheight /*int*/ );};
 break; }
case 1: {
 //BA.debugLineNum = 2635;BA.debugLine="Dim hei As Panel = PanelNothing2.AsView.Parent";
_hei = new anywheresoftware.b4a.objects.PanelWrapper();
_hei.setObject((android.view.ViewGroup)(mostCurrent._panelnothing2._asview().getParent().getObject()));
 //BA.debugLineNum = 2636;BA.debugLine="If NewHeight < OldHeight Then PanelNothing2.Bas";
if (_newheight<_oldheight) { 
mostCurrent._panelnothing2._base_resize(mostCurrent._panelnothing2._asview().getWidth(),_newheight-mostCurrent._dsbottomnavigationview1.getHeight()-(_panelnothingheight-_hei.getHeight()));};
 //BA.debugLineNum = 2637;BA.debugLine="If NewHeight > OldHeight Then PanelNothing2.Bas";
if (_newheight>_oldheight) { 
mostCurrent._panelnothing2._base_resize(_hei.getWidth(),_hei.getHeight());};
 break; }
}
;
 //BA.debugLineNum = 2639;BA.debugLine="End Sub";
return "";
}
public static String  _impostautente(b4a.example3.customlistview _pannello) throws Exception{
boolean _first = false;
anywheresoftware.b4a.objects.PanelWrapper _v = null;
int _i = 0;
anywheresoftware.b4a.objects.LabelWrapper _boh = null;
anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper _bg = null;
 //BA.debugLineNum = 3534;BA.debugLine="Sub ImpostaUtente(Pannello As CustomListView)";
 //BA.debugLineNum = 3535;BA.debugLine="If recentview <> \"nothing\" Then";
if ((mostCurrent._recentview).equals("nothing") == false) { 
 //BA.debugLineNum = 3536;BA.debugLine="recentview = \"nothing\"";
mostCurrent._recentview = "nothing";
 }else {
 //BA.debugLineNum = 3539;BA.debugLine="If NomeUtente.Text.Replace(\" \", \"\") <> \"\" Then C";
if ((mostCurrent._nomeutente.getText().replace(" ","")).equals("") == false) { 
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"user","name",mostCurrent._nomeutente.getText());};
 };
 //BA.debugLineNum = 3543;BA.debugLine="Dim first As Boolean = False";
_first = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 3544;BA.debugLine="If Codici.ReadCustomSettings(\"user\", \"type\") = \"\"";
if ((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","type")).equals("")) { 
_first = anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 3545;BA.debugLine="LoadSet = True";
_loadset = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 3546;BA.debugLine="If Codici.ReadCustomSettings(\"user\", \"name\") = \"\"";
if ((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","name")).equals("")) { 
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"user","name","Utente");};
 //BA.debugLineNum = 3547;BA.debugLine="NomeUtente.Text = Codici.ReadCustomSettings(\"user";
mostCurrent._nomeutente.setText(BA.ObjectToCharSequence(mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","name")));
 //BA.debugLineNum = 3548;BA.debugLine="NomeUtente.SelectionStart = NomeUtente.Text.Lengt";
mostCurrent._nomeutente.setSelectionStart(mostCurrent._nomeutente.getText().length());
 //BA.debugLineNum = 3551;BA.debugLine="If Pannello.Size = 0 Then";
if (_pannello._getsize()==0) { 
 //BA.debugLineNum = 3552;BA.debugLine="PanelNothing_ShowHide(False, \"\")";
_panelnothing_showhide(anywheresoftware.b4a.keywords.Common.False,"");
 //BA.debugLineNum = 3553;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 3556;BA.debugLine="Dim V As Panel = Pannello.GetPanel(0)";
_v = new anywheresoftware.b4a.objects.PanelWrapper();
_v.setObject((android.view.ViewGroup)(_pannello._getpanel((int) (0)).getObject()));
 //BA.debugLineNum = 3557;BA.debugLine="For i = 0 To V.NumberOfViews - 1";
{
final int step17 = 1;
final int limit17 = (int) (_v.getNumberOfViews()-1);
_i = (int) (0) ;
for (;_i <= limit17 ;_i = _i + step17 ) {
 //BA.debugLineNum = 3558;BA.debugLine="Try";
try { //BA.debugLineNum = 3559;BA.debugLine="Dim boh As Label = V.GetView(i)";
_boh = new anywheresoftware.b4a.objects.LabelWrapper();
_boh.setObject((android.widget.TextView)(_v.GetView(_i).getObject()));
 //BA.debugLineNum = 3560;BA.debugLine="Select V.GetView(i).Tag";
switch (BA.switchObjectToInt(_v.GetView(_i).getTag(),(Object)("typetext"),(Object)("nametext"),(Object)("teacher"),(Object)("student"),(Object)("male"),(Object)("female"))) {
case 0: {
 //BA.debugLineNum = 3562;BA.debugLine="If Codici.ReadCustomSettings(\"user\", \"type\")";
if ((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","type")).equals("") == false) { 
_boh.setText(BA.ObjectToCharSequence("Benvenuto "+mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","type")+"."));};
 //BA.debugLineNum = 3563;BA.debugLine="If first Then boh.Text = \"Personalizzati.\"";
if (_first) { 
_boh.setText(BA.ObjectToCharSequence("Personalizzati."));};
 break; }
case 1: {
 //BA.debugLineNum = 3565;BA.debugLine="boh.text = \"Ciao \" & Codici.ReadCustomSetting";
_boh.setText(BA.ObjectToCharSequence("Ciao "+mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","name")+", come va?"));
 //BA.debugLineNum = 3566;BA.debugLine="If first Then boh.Text = \"Imposta qui il tuo";
if (_first) { 
_boh.setText(BA.ObjectToCharSequence("Imposta qui il tuo profilo Utente."));};
 break; }
case 2: {
 //BA.debugLineNum = 3568;BA.debugLine="boh.Text = \"\"";
_boh.setText(BA.ObjectToCharSequence(""));
 //BA.debugLineNum = 3569;BA.debugLine="If Codici.ReadCustomSettings(\"user\", \"type\")";
if ((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","type")).equals("Docente")) { 
_boh.setText(BA.ObjectToCharSequence(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf058)))+" "));};
 //BA.debugLineNum = 3570;BA.debugLine="If Codici.ReadCustomSettings(\"user\", \"gender\"";
if ((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","gender")).equals("female")) { 
 //BA.debugLineNum = 3571;BA.debugLine="Dim bg As Bitmap = LoadBitmapResize(File.Dir";
_bg = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
_bg = anywheresoftware.b4a.keywords.Common.LoadBitmapResize(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"teacherfemale.png",_boh.getWidth(),_boh.getHeight(),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3572;BA.debugLine="If boh.Text <> \"\" Then Codici.WriteCustomSet";
if ((_boh.getText()).equals("") == false) { 
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"user","picture","teacherfemale.png");};
 }else {
 //BA.debugLineNum = 3574;BA.debugLine="Dim bg As Bitmap = LoadBitmapResize(File.Dir";
_bg = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
_bg = anywheresoftware.b4a.keywords.Common.LoadBitmapResize(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"teachermale.png",_boh.getWidth(),_boh.getHeight(),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3575;BA.debugLine="If boh.Text <> \"\" Then Codici.WriteCustomSet";
if ((_boh.getText()).equals("") == false) { 
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"user","picture","teachermale.png");};
 };
 //BA.debugLineNum = 3577;BA.debugLine="boh.SetBackgroundImage(bg).Gravity = Gravity.";
_boh.SetBackgroundImageNew((android.graphics.Bitmap)(_bg.getObject())).setGravity(anywheresoftware.b4a.keywords.Common.Gravity.CENTER);
 break; }
case 3: {
 //BA.debugLineNum = 3579;BA.debugLine="boh.Text = \"\"";
_boh.setText(BA.ObjectToCharSequence(""));
 //BA.debugLineNum = 3580;BA.debugLine="If Codici.ReadCustomSettings(\"user\", \"type\")";
if ((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","type")).equals("Studente")) { 
_boh.setText(BA.ObjectToCharSequence(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf058)))+" "));};
 //BA.debugLineNum = 3581;BA.debugLine="If Codici.ReadCustomSettings(\"user\", \"gender\"";
if ((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","gender")).equals("female")) { 
 //BA.debugLineNum = 3582;BA.debugLine="Dim bg As Bitmap = LoadBitmapResize(File.Dir";
_bg = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
_bg = anywheresoftware.b4a.keywords.Common.LoadBitmapResize(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"studentfemale.png",_boh.getWidth(),_boh.getHeight(),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3583;BA.debugLine="If boh.Text <> \"\" Then Codici.WriteCustomSet";
if ((_boh.getText()).equals("") == false) { 
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"user","picture","studentfemale.png");};
 }else {
 //BA.debugLineNum = 3585;BA.debugLine="Dim bg As Bitmap = LoadBitmapResize(File.Dir";
_bg = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
_bg = anywheresoftware.b4a.keywords.Common.LoadBitmapResize(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"studentmale.png",_boh.getWidth(),_boh.getHeight(),anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3586;BA.debugLine="If boh.Text <> \"\" Then Codici.WriteCustomSet";
if ((_boh.getText()).equals("") == false) { 
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"user","picture","studentmale.png");};
 };
 //BA.debugLineNum = 3588;BA.debugLine="boh.SetBackgroundImage(bg).Gravity = Gravity.";
_boh.SetBackgroundImageNew((android.graphics.Bitmap)(_bg.getObject())).setGravity(anywheresoftware.b4a.keywords.Common.Gravity.CENTER);
 break; }
case 4: {
 //BA.debugLineNum = 3590;BA.debugLine="boh.Text = \"\"";
_boh.setText(BA.ObjectToCharSequence(""));
 //BA.debugLineNum = 3591;BA.debugLine="If Codici.ReadCustomSettings(\"user\", \"gender\"";
if ((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","gender")).equals("male")) { 
_boh.setText(BA.ObjectToCharSequence(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf111))));};
 break; }
case 5: {
 //BA.debugLineNum = 3593;BA.debugLine="boh.Text = \"\"";
_boh.setText(BA.ObjectToCharSequence(""));
 //BA.debugLineNum = 3594;BA.debugLine="If Codici.ReadCustomSettings(\"user\", \"gender\"";
if ((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","gender")).equals("female")) { 
_boh.setText(BA.ObjectToCharSequence(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf111))));};
 break; }
}
;
 } 
       catch (Exception e57) {
			processBA.setLastException(e57); //BA.debugLineNum = 3597;BA.debugLine="Log(\"Errore durante la lettura delle informazio";
anywheresoftware.b4a.keywords.Common.LogImpl("47209023","Errore durante la lettura delle informazioni Utente!",0);
 //BA.debugLineNum = 3598;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("47209024",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 };
 }
};
 //BA.debugLineNum = 3602;BA.debugLine="LoadSet = False";
_loadset = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 3603;BA.debugLine="End Sub";
return "";
}
public static String  _inizializza_drawer() throws Exception{
 //BA.debugLineNum = 361;BA.debugLine="Sub Inizializza_Drawer";
 //BA.debugLineNum = 362;BA.debugLine="NavDrawer.InitDrawerToggle";
mostCurrent._navdrawer.InitDrawerToggle();
 //BA.debugLineNum = 363;BA.debugLine="ToolBar.InitMenuListener";
mostCurrent._toolbar.InitMenuListener();
 //BA.debugLineNum = 364;BA.debugLine="NavDrawer.NavigationView.ItemTextColor = 0xFF7572";
mostCurrent._navdrawer.getNavigationView().setItemTextColor((int) (0xff757272));
 //BA.debugLineNum = 365;BA.debugLine="NavDrawer.NavigationView.LoadLayout(\"navheaderLay";
mostCurrent._navdrawer.getNavigationView().LoadLayout(mostCurrent.activityBA,"navheaderLayout.bal",(int) (mostCurrent._navdrawer.getDefaultHeaderHeight()+mostCurrent._navdrawer.getDefaultHeaderHeight()/(double)2));
 //BA.debugLineNum = 366;BA.debugLine="NavDrawer.NavigationView.Menu.AddWithGroup2(1, 1,";
mostCurrent._navdrawer.getNavigationView().getMenu().AddWithGroup2((int) (1),(int) (1),(int) (1),BA.ObjectToCharSequence("Home"),mostCurrent._xml.GetDrawable("ic_home_black_24dp")).setCheckable(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 367;BA.debugLine="NavDrawer.NavigationView.Menu.AddWithGroup2(1, 7,";
mostCurrent._navdrawer.getNavigationView().getMenu().AddWithGroup2((int) (1),(int) (7),(int) (3),BA.ObjectToCharSequence("Orario Scolastico"),mostCurrent._xml.GetDrawable("baseline_date_range_black_24")).setCheckable(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 368;BA.debugLine="NavDrawer.NavigationView.Menu.AddWithGroup2(2, 21";
mostCurrent._navdrawer.getNavigationView().getMenu().AddWithGroup2((int) (2),(int) (21),(int) (5),BA.ObjectToCharSequence("Avvisi"),mostCurrent._xml.GetDrawable("baseline_notification_important_black_24")).setCheckable(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 369;BA.debugLine="NavDrawer.NavigationView.Menu.AddWithGroup2(3, 22";
mostCurrent._navdrawer.getNavigationView().getMenu().AddWithGroup2((int) (3),(int) (22),(int) (10),BA.ObjectToCharSequence("Circolari"),mostCurrent._xml.GetDrawable("baseline_description_black_24")).setCheckable(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 370;BA.debugLine="NavDrawer.NavigationView.Menu.AddWithGroup2(2, 23";
mostCurrent._navdrawer.getNavigationView().getMenu().AddWithGroup2((int) (2),(int) (23),(int) (6),BA.ObjectToCharSequence("Notizie"),mostCurrent._xml.GetDrawable("baseline_receipt_black_24")).setCheckable(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 371;BA.debugLine="NavDrawer.NavigationView.Menu.AddWithGroup2(3, 3,";
mostCurrent._navdrawer.getNavigationView().getMenu().AddWithGroup2((int) (3),(int) (3),(int) (11),BA.ObjectToCharSequence("Ricerca"),mostCurrent._xml.GetDrawable("baseline_search_black_24")).setCheckable(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 372;BA.debugLine="NavDrawer.NavigationView.Menu.AddWithGroup2(1, 4,";
mostCurrent._navdrawer.getNavigationView().getMenu().AddWithGroup2((int) (1),(int) (4),(int) (2),BA.ObjectToCharSequence("Preferiti"),mostCurrent._xml.GetDrawable("ic_bookmark_black_24dp")).setCheckable(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 373;BA.debugLine="NavDrawer.NavigationView.Menu.AddWithGroup2(4, 5,";
mostCurrent._navdrawer.getNavigationView().getMenu().AddWithGroup2((int) (4),(int) (5),(int) (99),BA.ObjectToCharSequence("Impostazioni"),mostCurrent._xml.GetDrawable("ic_settings_black_24dp")).setCheckable(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 374;BA.debugLine="NavDrawer.NavigationView.Menu.AddWithGroup2(4, 6,";
mostCurrent._navdrawer.getNavigationView().getMenu().AddWithGroup2((int) (4),(int) (6),(int) (100),BA.ObjectToCharSequence("Informazioni"),mostCurrent._xml.GetDrawable("ic_help_black_24dp")).setCheckable(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 376;BA.debugLine="NavDrawer.NavigationView.CheckedItem = 1";
mostCurrent._navdrawer.getNavigationView().setCheckedItem((int) (1));
 //BA.debugLineNum = 377;BA.debugLine="End Sub";
return "";
}
public static String  _labelversion_click() throws Exception{
 //BA.debugLineNum = 2229;BA.debugLine="Sub LabelVersion_Click";
 //BA.debugLineNum = 2230;BA.debugLine="MsgboxAsync(Changelog.GetChanges(249), \"Storico A";
anywheresoftware.b4a.keywords.Common.MsgboxAsync(BA.ObjectToCharSequence(mostCurrent._changelog._getchanges /*String*/ (mostCurrent.activityBA,(int) (249))),BA.ObjectToCharSequence("Storico Aggiornamenti"),processBA);
 //BA.debugLineNum = 2231;BA.debugLine="End Sub";
return "";
}
public static String  _lblaction1_click() throws Exception{
int _index = 0;
anywheresoftware.b4a.objects.collections.List _dividi = null;
 //BA.debugLineNum = 1899;BA.debugLine="Sub lblAction1_Click";
 //BA.debugLineNum = 1900;BA.debugLine="Try";
try { //BA.debugLineNum = 1901;BA.debugLine="Dim index As Int = CLV1.GetItemFromView(Sender)";
_index = mostCurrent._clv1._getitemfromview((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA))));
 //BA.debugLineNum = 1902;BA.debugLine="selected = index";
_selected = _index;
 //BA.debugLineNum = 1903;BA.debugLine="Dim dividi As List = Regex.Split(\"\\|\", indirizzi";
_dividi = new anywheresoftware.b4a.objects.collections.List();
_dividi = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(mostCurrent._indirizzi.Get(_index))));
 //BA.debugLineNum = 1904;BA.debugLine="Visualizzas(dividi.Get(0), dividi.Get(1), indiri";
_visualizzas(BA.ObjectToString(_dividi.Get((int) (0))),BA.ObjectToString(_dividi.Get((int) (1))),BA.ObjectToString(mostCurrent._indirizzi.Get(_index)));
 } 
       catch (Exception e7) {
			processBA.setLastException(e7); //BA.debugLineNum = 1906;BA.debugLine="snackshow(\"C'è stato un errore durante il carica";
_snackshow("C'è stato un errore durante il caricamento dell'articolo selezionato",anywheresoftware.b4a.keywords.Common.True);
 };
 //BA.debugLineNum = 1908;BA.debugLine="End Sub";
return "";
}
public static String  _lblaction1fav_click() throws Exception{
int _index = 0;
anywheresoftware.b4a.objects.collections.List _strlinea = null;
anywheresoftware.b4a.objects.collections.List _dividi = null;
 //BA.debugLineNum = 2056;BA.debugLine="Sub lblAction1Fav_Click";
 //BA.debugLineNum = 2057;BA.debugLine="Dim index As Int = CLV2.GetItemFromView(Sender)";
_index = mostCurrent._clv2._getitemfromview((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA))));
 //BA.debugLineNum = 2058;BA.debugLine="If TutorialPanel.Visible = True Then index = inde";
if (mostCurrent._tutorialpanel.getVisible()==anywheresoftware.b4a.keywords.Common.True) { 
_index = (int) (_index-1);};
 //BA.debugLineNum = 2059;BA.debugLine="Dim strLinea As List = File.ReadList(File.DirInte";
_strlinea = new anywheresoftware.b4a.objects.collections.List();
_strlinea = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites");
 //BA.debugLineNum = 2060;BA.debugLine="Dim dividi As List = Regex.Split(\"\\|\", strLinea.G";
_dividi = new anywheresoftware.b4a.objects.collections.List();
_dividi = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(_strlinea.Get((int) (_strlinea.getSize()-(_index+1))))));
 //BA.debugLineNum = 2061;BA.debugLine="Visualizzas(dividi.Get(0), dividi.Get(1), strLine";
_visualizzas(BA.ObjectToString(_dividi.Get((int) (0))),BA.ObjectToString(_dividi.Get((int) (1))),BA.ObjectToString(_strlinea.Get((int) (_strlinea.getSize()-(_index+1)))));
 //BA.debugLineNum = 2063;BA.debugLine="CheckIndirizzo(strLinea.get(strLinea.Size - (inde";
_checkindirizzo(BA.ObjectToString(_strlinea.Get((int) (_strlinea.getSize()-(_index+1)))));
 //BA.debugLineNum = 2064;BA.debugLine="End Sub";
return "";
}
public static void  _lblaction2_click() throws Exception{
ResumableSub_lblAction2_Click rsub = new ResumableSub_lblAction2_Click(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_lblAction2_Click extends BA.ResumableSub {
public ResumableSub_lblAction2_Click(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;
int _index = 0;
anywheresoftware.b4a.objects.LabelWrapper _b = null;
anywheresoftware.b4a.objects.collections.List _dividi = null;
String _result = "";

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
 //BA.debugLineNum = 1911;BA.debugLine="Dim index As Int = CLV1.GetItemFromView(Sender)";
_index = parent.mostCurrent._clv1._getitemfromview((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA))));
 //BA.debugLineNum = 1912;BA.debugLine="Dim b As Label = Sender";
_b = new anywheresoftware.b4a.objects.LabelWrapper();
_b.setObject((android.widget.TextView)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA)));
 //BA.debugLineNum = 1913;BA.debugLine="Dim dividi As List = Regex.Split(\"\\|\", indirizzi.";
_dividi = new anywheresoftware.b4a.objects.collections.List();
_dividi = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(parent.mostCurrent._indirizzi.Get(_index))));
 //BA.debugLineNum = 1915;BA.debugLine="If Not(b.Text = \"Rimuovi Preferito \" & Chr(0xF02E";
if (true) break;

case 1:
//if
this.state = 26;
if (anywheresoftware.b4a.keywords.Common.Not((_b.getText()).equals("Rimuovi Preferito "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf02e)))))) { 
this.state = 3;
}else {
this.state = 25;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 1916;BA.debugLine="b.Text = \"Rimuovi Preferito \" & Chr(0xF02E)";
_b.setText(BA.ObjectToCharSequence("Rimuovi Preferito "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf02e)))));
 //BA.debugLineNum = 1917;BA.debugLine="Codici.Aggiungi_Preferito(indirizzi.Get(index))";
parent.mostCurrent._codici._aggiungi_preferito /*String*/ (mostCurrent.activityBA,BA.ObjectToString(parent.mostCurrent._indirizzi.Get(_index)));
 //BA.debugLineNum = 1918;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"nosave";
if (true) break;

case 4:
//if
this.state = 23;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","nosavefav")).equals("true") == false) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 1920;BA.debugLine="Wait For(Scarica(dividi.Get(0), \"file\", Codici.";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica(BA.ObjectToString(_dividi.Get((int) (0))),"file",parent.mostCurrent._codici._determineofflinetitle /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_dividi.Get((int) (0)))),(int) (0),anywheresoftware.b4a.keywords.Common.False));
this.state = 27;
return;
case 27:
//C
this.state = 7;
_result = (String) result[0];
;
 //BA.debugLineNum = 1921;BA.debugLine="If Result <> \"\" Then";
if (true) break;

case 7:
//if
this.state = 22;
if ((_result).equals("") == false) { 
this.state = 9;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 1923;BA.debugLine="Try";
if (true) break;

case 10:
//try
this.state = 21;
this.catchState = 20;
this.state = 12;
if (true) break;

case 12:
//C
this.state = 13;
this.catchState = 20;
 //BA.debugLineNum = 1924;BA.debugLine="If Codici.CheckPreferito(indirizzi.Get(index)";
if (true) break;

case 13:
//if
this.state = 18;
if (parent.mostCurrent._codici._checkpreferito /*boolean*/ (mostCurrent.activityBA,BA.ObjectToString(parent.mostCurrent._indirizzi.Get(_index)))==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 15;
;}if (true) break;

case 15:
//C
this.state = 18;
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),parent.mostCurrent._codici._determineofflinetitle /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_dividi.Get((int) (0)))));
if (true) break;

case 18:
//C
this.state = 21;
;
 if (true) break;

case 20:
//C
this.state = 21;
this.catchState = 0;
 //BA.debugLineNum = 1926;BA.debugLine="File.Delete(File.DirInternal, Codici.Determin";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),parent.mostCurrent._codici._determineofflinetitle /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_dividi.Get((int) (0)))));
 if (true) break;
if (true) break;

case 21:
//C
this.state = 22;
this.catchState = 0;
;
 if (true) break;

case 22:
//C
this.state = 23;
;
 if (true) break;

case 23:
//C
this.state = 26;
;
 if (true) break;

case 25:
//C
this.state = 26;
 //BA.debugLineNum = 1931;BA.debugLine="Codici.Rimuovi_Preferito(indirizzi.Get(index))";
parent.mostCurrent._codici._rimuovi_preferito /*String*/ (mostCurrent.activityBA,BA.ObjectToString(parent.mostCurrent._indirizzi.Get(_index)));
 //BA.debugLineNum = 1932;BA.debugLine="b.Text = \"Agg. ai Preferiti \" & Chr(0xF097)";
_b.setText(BA.ObjectToCharSequence("Agg. ai Preferiti "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf097)))));
 if (true) break;

case 26:
//C
this.state = -1;
;
 //BA.debugLineNum = 1934;BA.debugLine="End Sub";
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
public static void  _lblaction2fav_click() throws Exception{
ResumableSub_lblAction2Fav_Click rsub = new ResumableSub_lblAction2Fav_Click(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_lblAction2Fav_Click extends BA.ResumableSub {
public ResumableSub_lblAction2Fav_Click(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;
int _index = 0;
String _recenti = "";
cantone.appmobile.starter._animationdata _ad = null;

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
 //BA.debugLineNum = 2067;BA.debugLine="Dim index As Int = CLV2.GetItemFromView(Sender)";
_index = parent.mostCurrent._clv2._getitemfromview((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA))));
 //BA.debugLineNum = 2069;BA.debugLine="If TutorialPanel.Visible = True Then index = inde";
if (true) break;

case 1:
//if
this.state = 6;
if (parent.mostCurrent._tutorialpanel.getVisible()==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
_index = (int) (_index-1);
if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 2070;BA.debugLine="Codici.Rimuovi_Preferito(preferiti.Get(index))";
parent.mostCurrent._codici._rimuovi_preferito /*String*/ (mostCurrent.activityBA,BA.ObjectToString(parent.mostCurrent._preferiti.Get(_index)));
 //BA.debugLineNum = 2071;BA.debugLine="Try";
if (true) break;

case 7:
//try
this.state = 12;
this.catchState = 11;
this.state = 9;
if (true) break;

case 9:
//C
this.state = 12;
this.catchState = 11;
 //BA.debugLineNum = 2073;BA.debugLine="CheckIndirizzo(preferiti.Get(index))";
_checkindirizzo(BA.ObjectToString(parent.mostCurrent._preferiti.Get(_index)));
 if (true) break;

case 11:
//C
this.state = 12;
this.catchState = 0;
 //BA.debugLineNum = 2075;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("43538953",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 2076;BA.debugLine="Log(\"Errore durante la rimozione del Preferito\")";
anywheresoftware.b4a.keywords.Common.LogImpl("43538954","Errore durante la rimozione del Preferito",0);
 if (true) break;
if (true) break;

case 12:
//C
this.state = 13;
this.catchState = 0;
;
 //BA.debugLineNum = 2080;BA.debugLine="Dim recenti As String = recentview";
_recenti = parent.mostCurrent._recentview;
 //BA.debugLineNum = 2081;BA.debugLine="Dim ad As AnimationData";
_ad = new cantone.appmobile.starter._animationdata();
 //BA.debugLineNum = 2082;BA.debugLine="ad.CLV = CLV2";
_ad.CLV /*b4a.example3.customlistview*/  = parent.mostCurrent._clv2;
 //BA.debugLineNum = 2083;BA.debugLine="ad.inverso = True";
_ad.inverso /*boolean*/  = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 2084;BA.debugLine="ad.Inizio = index + 1";
_ad.Inizio /*int*/  = (int) (_index+1);
 //BA.debugLineNum = 2085;BA.debugLine="If TutorialPanel.Visible Then ad.Inizio = ad.Iniz";
if (true) break;

case 13:
//if
this.state = 18;
if (parent.mostCurrent._tutorialpanel.getVisible()) { 
this.state = 15;
;}if (true) break;

case 15:
//C
this.state = 18;
_ad.Inizio /*int*/  = (int) (_ad.Inizio /*int*/ +1);
if (true) break;

case 18:
//C
this.state = 19;
;
 //BA.debugLineNum = 2086;BA.debugLine="ad.Massimo = 1";
_ad.Massimo /*int*/  = (int) (1);
 //BA.debugLineNum = 2087;BA.debugLine="ad.tempoanimazione = 400";
_ad.tempoanimazione /*int*/  = (int) (400);
 //BA.debugLineNum = 2088;BA.debugLine="ad.temposuccessivo = 400";
_ad.temposuccessivo /*int*/  = (int) (400);
 //BA.debugLineNum = 2089;BA.debugLine="Wait For (CallSub3(Starter, \"AnimazioneCLV\", ad,";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"AnimazioneCLV",(Object)(_ad),main.getObject()));
this.state = 25;
return;
case 25:
//C
this.state = 19;
;
 //BA.debugLineNum = 2090;BA.debugLine="If recentview <> recenti Then Return";
if (true) break;

case 19:
//if
this.state = 24;
if ((parent.mostCurrent._recentview).equals(_recenti) == false) { 
this.state = 21;
;}if (true) break;

case 21:
//C
this.state = 24;
if (true) return ;
if (true) break;

case 24:
//C
this.state = -1;
;
 //BA.debugLineNum = 2092;BA.debugLine="CLV2.Clear";
parent.mostCurrent._clv2._clear();
 //BA.debugLineNum = 2093;BA.debugLine="mostra_preferiti";
_mostra_preferiti();
 //BA.debugLineNum = 2094;BA.debugLine="End Sub";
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
public static void  _loadavviso(boolean _onlyload) throws Exception{
ResumableSub_LoadAvviso rsub = new ResumableSub_LoadAvviso(null,_onlyload);
rsub.resume(processBA, null);
}
public static class ResumableSub_LoadAvviso extends BA.ResumableSub {
public ResumableSub_LoadAvviso(cantone.appmobile.main parent,boolean _onlyload) {
this.parent = parent;
this._onlyload = _onlyload;
}
cantone.appmobile.main parent;
boolean _onlyload;
String _result = "";
anywheresoftware.b4a.objects.collections.List _titolo = null;
anywheresoftware.b4a.objects.collections.List _titolo2 = null;
String _temptit = "";
anywheresoftware.b4a.objects.collections.List _data1 = null;
anywheresoftware.b4a.objects.collections.List _data2 = null;
anywheresoftware.b4a.objects.collections.List _description1 = null;
anywheresoftware.b4a.objects.collections.List _description2 = null;
anywheresoftware.b4a.objects.collections.List _listtemp = null;
anywheresoftware.b4a.objects.collections.List _lettura = null;
boolean _ueo = false;
int _backavviso = 0;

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
 //BA.debugLineNum = 576;BA.debugLine="If onlyload = False Then";
if (true) break;

case 1:
//if
this.state = 32;
if (_onlyload==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 577;BA.debugLine="Try";
if (true) break;

case 4:
//try
this.state = 9;
this.catchState = 8;
this.state = 6;
if (true) break;

case 6:
//C
this.state = 9;
this.catchState = 8;
 //BA.debugLineNum = 578;BA.debugLine="CLVD.RemoveAt(CLVD.GetItemFromView(ultimoavviso";
parent.mostCurrent._clvd._removeat(parent.mostCurrent._clvd._getitemfromview(parent.mostCurrent._ultimoavviso));
 if (true) break;

case 8:
//C
this.state = 9;
this.catchState = 0;
 //BA.debugLineNum = 580;BA.debugLine="Log(\"Tentativo di rimozione del pannello avviso";
anywheresoftware.b4a.keywords.Common.LogImpl("41114117","Tentativo di rimozione del pannello avviso fallito, probabilmente non c'era quando ci ho provato...",0);
 if (true) break;
if (true) break;

case 9:
//C
this.state = 10;
this.catchState = 0;
;
 //BA.debugLineNum = 582;BA.debugLine="ultimoavviso = CreateAvviso(CLVD.AsView.Width, \"";
parent.mostCurrent._ultimoavviso.setObject((java.lang.Object)(_createavviso(parent.mostCurrent._clvd._asview().getWidth(),"loading","","","").getObject()));
 //BA.debugLineNum = 583;BA.debugLine="CLVD.Add(ultimoavviso,\"\")";
parent.mostCurrent._clvd._add(parent.mostCurrent._ultimoavviso,(Object)(""));
 //BA.debugLineNum = 585;BA.debugLine="Wait For(Scarica(veryurl & \"avvisi?format=feed&t";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica(parent._veryurl+"avvisi?format=feed&type=rss&start=","string","",(int) (8000),anywheresoftware.b4a.keywords.Common.False));
this.state = 64;
return;
case 64:
//C
this.state = 10;
_result = (String) result[0];
;
 //BA.debugLineNum = 587;BA.debugLine="Try";
if (true) break;

case 10:
//try
this.state = 31;
this.catchState = 30;
this.state = 12;
if (true) break;

case 12:
//C
this.state = 13;
this.catchState = 30;
 //BA.debugLineNum = 588;BA.debugLine="If Result <> \"\" Then";
if (true) break;

case 13:
//if
this.state = 28;
if ((_result).equals("") == false) { 
this.state = 15;
}if (true) break;

case 15:
//C
this.state = 16;
 //BA.debugLineNum = 589;BA.debugLine="Dim titolo As List = Regex.Split(\"<title>\", Re";
_titolo = new anywheresoftware.b4a.objects.collections.List();
_titolo = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<title>",_result));
 //BA.debugLineNum = 590;BA.debugLine="Dim titolo2 As List = Regex.Split(\"</title>\",";
_titolo2 = new anywheresoftware.b4a.objects.collections.List();
_titolo2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</title>",BA.ObjectToString(_titolo.Get((int) (1+1)))));
 //BA.debugLineNum = 591;BA.debugLine="Dim temptit As String = titolo2.Get(0)";
_temptit = BA.ObjectToString(_titolo2.Get((int) (0)));
 //BA.debugLineNum = 592;BA.debugLine="temptit = temptit.Replace(\"&quot;\",\"\"\"\")";
_temptit = _temptit.replace("&quot;","\"");
 //BA.debugLineNum = 593;BA.debugLine="Dim data1 As List = Regex.Split(\"<pubDate>\", R";
_data1 = new anywheresoftware.b4a.objects.collections.List();
_data1 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<pubDate>",_result));
 //BA.debugLineNum = 594;BA.debugLine="Dim data2 As List = Regex.Split(\"\\+\", data1.ge";
_data2 = new anywheresoftware.b4a.objects.collections.List();
_data2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\+",BA.ObjectToString(_data1.Get((int) (1)))));
 //BA.debugLineNum = 595;BA.debugLine="Dim description1 As List = Regex.Split(\"<descr";
_description1 = new anywheresoftware.b4a.objects.collections.List();
_description1 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<description>",_result));
 //BA.debugLineNum = 596;BA.debugLine="Dim description2 As List = Regex.Split(\"</desc";
_description2 = new anywheresoftware.b4a.objects.collections.List();
_description2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</description>",BA.ObjectToString(_description1.Get((int) (1+1)))));
 //BA.debugLineNum = 599;BA.debugLine="Try";
if (true) break;

case 16:
//try
this.state = 27;
this.catchState = 26;
this.state = 18;
if (true) break;

case 18:
//C
this.state = 19;
this.catchState = 26;
 //BA.debugLineNum = 600;BA.debugLine="Dim listtemp As List";
_listtemp = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 601;BA.debugLine="If listtemp.IsInitialized = False Then listte";
if (true) break;

case 19:
//if
this.state = 24;
if (_listtemp.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 21;
;}if (true) break;

case 21:
//C
this.state = 24;
_listtemp.Initialize();
if (true) break;

case 24:
//C
this.state = 27;
;
 //BA.debugLineNum = 602;BA.debugLine="listtemp.AddAll(Array As String(temptit, Codi";
_listtemp.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{_temptit,parent.mostCurrent._codici._traducidatarss /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_data2.Get((int) (0)))),parent.mostCurrent._codici._rimuoviacapo /*String*/ (mostCurrent.activityBA,parent.mostCurrent._codici._ottienidescrizione /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_description2.Get((int) (0))))),parent.mostCurrent._codici._ottieniimmagine /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_description2.Get((int) (0))))}));
 //BA.debugLineNum = 603;BA.debugLine="File.WriteList(File.DirInternal, \"ultimoavvis";
anywheresoftware.b4a.keywords.Common.File.WriteList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"ultimoavviso",_listtemp);
 //BA.debugLineNum = 604;BA.debugLine="listtemp.Clear";
_listtemp.Clear();
 if (true) break;

case 26:
//C
this.state = 27;
this.catchState = 30;
 //BA.debugLineNum = 606;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41114143",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 607;BA.debugLine="Log(\"Errore Scrittura Ultimo Avviso Caricato\"";
anywheresoftware.b4a.keywords.Common.LogImpl("41114144","Errore Scrittura Ultimo Avviso Caricato",0);
 if (true) break;
if (true) break;

case 27:
//C
this.state = 28;
this.catchState = 30;
;
 if (true) break;

case 28:
//C
this.state = 31;
;
 if (true) break;

case 30:
//C
this.state = 31;
this.catchState = 0;
 //BA.debugLineNum = 611;BA.debugLine="Log(\"Errore fatale durante il Caricamento del P";
anywheresoftware.b4a.keywords.Common.LogImpl("41114148","Errore fatale durante il Caricamento del Pannello Avviso (Online)",0);
 //BA.debugLineNum = 612;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41114149",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 if (true) break;
if (true) break;

case 31:
//C
this.state = 32;
this.catchState = 0;
;
 if (true) break;
;
 //BA.debugLineNum = 616;BA.debugLine="If File.Exists(File.DirInternal,\"ultimoavviso\") T";

case 32:
//if
this.state = 63;
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"ultimoavviso")) { 
this.state = 34;
}if (true) break;

case 34:
//C
this.state = 35;
 //BA.debugLineNum = 617;BA.debugLine="Dim lettura As List = File.ReadList(File.DirInte";
_lettura = new anywheresoftware.b4a.objects.collections.List();
_lettura = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"ultimoavviso");
 //BA.debugLineNum = 618;BA.debugLine="Dim ueo As Boolean = True";
_ueo = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 619;BA.debugLine="Try";
if (true) break;

case 35:
//try
this.state = 62;
this.catchState = 61;
this.state = 37;
if (true) break;

case 37:
//C
this.state = 38;
this.catchState = 61;
 //BA.debugLineNum = 620;BA.debugLine="If Codici.ReadCustomSettings(\"latests\", \"avviso";
if (true) break;

case 38:
//if
this.state = 47;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"latests","avviso")).equals(BA.ObjectToString(_lettura.Get((int) (0))))) { 
this.state = 40;
}if (true) break;

case 40:
//C
this.state = 41;
 //BA.debugLineNum = 621;BA.debugLine="Try";
if (true) break;

case 41:
//try
this.state = 46;
this.catchState = 45;
this.state = 43;
if (true) break;

case 43:
//C
this.state = 46;
this.catchState = 45;
 //BA.debugLineNum = 622;BA.debugLine="ueo = False";
_ueo = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 623;BA.debugLine="CLVD.RemoveAt(CLVD.GetItemFromView(ultimoavvi";
parent.mostCurrent._clvd._removeat(parent.mostCurrent._clvd._getitemfromview(parent.mostCurrent._ultimoavviso));
 if (true) break;

case 45:
//C
this.state = 46;
this.catchState = 61;
 //BA.debugLineNum = 625;BA.debugLine="Log(\"Tentativo di Rimozione Ultimo Avviso dal";
anywheresoftware.b4a.keywords.Common.LogImpl("41114162","Tentativo di Rimozione Ultimo Avviso dalla Pagina Home fallito",0);
 if (true) break;
if (true) break;

case 46:
//C
this.state = 47;
this.catchState = 61;
;
 if (true) break;

case 47:
//C
this.state = 48;
;
 //BA.debugLineNum = 629;BA.debugLine="Dim backavviso As Int = CLVD.Size - 1";
_backavviso = (int) (parent.mostCurrent._clvd._getsize()-1);
 //BA.debugLineNum = 630;BA.debugLine="If ueo Then backavviso = CLVD.GetItemFromView(u";
if (true) break;

case 48:
//if
this.state = 53;
if (_ueo) { 
this.state = 50;
;}if (true) break;

case 50:
//C
this.state = 53;
_backavviso = parent.mostCurrent._clvd._getitemfromview(parent.mostCurrent._ultimoavviso);
if (true) break;

case 53:
//C
this.state = 54;
;
 //BA.debugLineNum = 632;BA.debugLine="ultimoavviso = CreateAvviso(CLVD.AsView.Width,";
parent.mostCurrent._ultimoavviso.setObject((java.lang.Object)(_createavviso(parent.mostCurrent._clvd._asview().getWidth(),BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf06a)))+" AVVISO"+anywheresoftware.b4a.keywords.Common.CRLF+BA.ObjectToString(_lettura.Get((int) (0))),BA.ObjectToString(_lettura.Get((int) (1))),BA.ObjectToString(_lettura.Get((int) (2))),BA.ObjectToString(_lettura.Get((int) (3)))).getObject()));
 //BA.debugLineNum = 634;BA.debugLine="If ueo Then";
if (true) break;

case 54:
//if
this.state = 59;
if (_ueo) { 
this.state = 56;
}else {
this.state = 58;
}if (true) break;

case 56:
//C
this.state = 59;
 //BA.debugLineNum = 635;BA.debugLine="CLVD.ReplaceAt(backavviso, ultimoavviso, ultim";
parent.mostCurrent._clvd._replaceat(_backavviso,parent.mostCurrent._ultimoavviso,parent.mostCurrent._ultimoavviso.getHeight(),(Object)(""));
 //BA.debugLineNum = 636;BA.debugLine="Log(\"Sostituito Pannello Avviso\")";
anywheresoftware.b4a.keywords.Common.LogImpl("41114173","Sostituito Pannello Avviso",0);
 if (true) break;

case 58:
//C
this.state = 59;
 //BA.debugLineNum = 638;BA.debugLine="CLVD.Add(ultimoavviso, \"\")";
parent.mostCurrent._clvd._add(parent.mostCurrent._ultimoavviso,(Object)(""));
 //BA.debugLineNum = 639;BA.debugLine="Log(\"Aggiunto Pannello Avviso\")";
anywheresoftware.b4a.keywords.Common.LogImpl("41114176","Aggiunto Pannello Avviso",0);
 if (true) break;

case 59:
//C
this.state = 62;
;
 //BA.debugLineNum = 642;BA.debugLine="Codici.WriteCustomSettings(\"latests\", \"avviso\",";
parent.mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"latests","avviso",BA.ObjectToString(_lettura.Get((int) (0))));
 if (true) break;

case 61:
//C
this.state = 62;
this.catchState = 0;
 //BA.debugLineNum = 644;BA.debugLine="Log(\"Errore Caricamento Ultimo Avviso\")";
anywheresoftware.b4a.keywords.Common.LogImpl("41114181","Errore Caricamento Ultimo Avviso",0);
 //BA.debugLineNum = 645;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41114182",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 if (true) break;
if (true) break;

case 62:
//C
this.state = 63;
this.catchState = 0;
;
 if (true) break;

case 63:
//C
this.state = -1;
;
 //BA.debugLineNum = 648;BA.debugLine="End Sub";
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
public static void  _loadevents() throws Exception{
ResumableSub_LoadEvents rsub = new ResumableSub_LoadEvents(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_LoadEvents extends BA.ResumableSub {
public ResumableSub_LoadEvents(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;
boolean _loadmode = false;
String _result = "";
anywheresoftware.b4a.objects.collections.List _contenuto = null;
int _i = 0;
String _content = "";
anywheresoftware.b4a.objects.collections.List _bah = null;
int _a = 0;
anywheresoftware.b4a.objects.collections.List _contenuto2 = null;
anywheresoftware.b4a.objects.collections.List _contenuto3 = null;
anywheresoftware.b4a.objects.collections.List _titolo = null;
anywheresoftware.b4a.objects.collections.List _titolo2 = null;
String _temptit = "";
anywheresoftware.b4a.objects.collections.List _linko = null;
anywheresoftware.b4a.objects.collections.List _linko2 = null;
String _linktit = "";
anywheresoftware.b4a.objects.collections.List _data = null;
anywheresoftware.b4a.objects.collections.List _contenutopage = null;
anywheresoftware.b4a.objects.collections.List _descrizione = null;
String _descrizione2 = "";
anywheresoftware.b4a.objects.collections.List _luogo = null;
anywheresoftware.b4a.objects.collections.List _luogo2 = null;
String _luogo3 = "";
anywheresoftware.b4a.objects.collections.List _categoria = null;
anywheresoftware.b4a.objects.collections.List _categoria2 = null;
String _categoria3 = "";
String _daagg = "";
anywheresoftware.b4a.objects.collections.List _ultimieventi = null;
anywheresoftware.b4a.objects.collections.List _dividi = null;
int _contaggio = 0;
int _e = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _evento = null;
int step21;
int limit21;
int step24;
int limit24;
int step71;
int limit71;
int step81;
int limit81;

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
 //BA.debugLineNum = 651;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 102;
this.catchState = 101;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 4;
this.catchState = 101;
 //BA.debugLineNum = 652;BA.debugLine="Log(\"Carico gli ultimi Eventi della Scuola ...\")";
anywheresoftware.b4a.keywords.Common.LogImpl("41179650","Carico gli ultimi Eventi della Scuola ...",0);
 //BA.debugLineNum = 653;BA.debugLine="LoadEventProgress.Left = (PanelRecentEvents2.Wid";
parent.mostCurrent._loadeventprogress.setLeft((int) ((parent.mostCurrent._panelrecentevents2.getWidth()/(double)2)-(parent.mostCurrent._loadeventprogress.getWidth()/(double)2)));
 //BA.debugLineNum = 654;BA.debugLine="LoadEventProgress.Top = (PanelRecentEvents2.Heig";
parent.mostCurrent._loadeventprogress.setTop((int) ((parent.mostCurrent._panelrecentevents2.getHeight()/(double)2)-(parent.mostCurrent._loadeventprogress.getHeight()/(double)3)));
 //BA.debugLineNum = 655;BA.debugLine="reloadevents = False";
parent._reloadevents = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 656;BA.debugLine="If PC.IsInitialized = False Then PC.Initialize";
if (true) break;

case 4:
//if
this.state = 9;
if (parent.mostCurrent._pc.getIsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 6;
;}if (true) break;

case 6:
//C
this.state = 9;
parent.mostCurrent._pc.Initialize(mostCurrent.activityBA);
if (true) break;

case 9:
//C
this.state = 10;
;
 //BA.debugLineNum = 659;BA.debugLine="PanelRecentEvents2.PageContainer = PC";
parent.mostCurrent._panelrecentevents2.setPageContainer(parent.mostCurrent._pc);
 //BA.debugLineNum = 662;BA.debugLine="If listaeventi.Size > 0 Then";
if (true) break;

case 10:
//if
this.state = 13;
if (parent.mostCurrent._listaeventi.getSize()>0) { 
this.state = 12;
}if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 663;BA.debugLine="PC.Pages.Clear";
parent.mostCurrent._pc.getPages().Clear();
 //BA.debugLineNum = 664;BA.debugLine="PC.Titles.Clear";
parent.mostCurrent._pc.getTitles().Clear();
 //BA.debugLineNum = 665;BA.debugLine="listaeventi.Clear";
parent.mostCurrent._listaeventi.Clear();
 if (true) break;

case 13:
//C
this.state = 14;
;
 //BA.debugLineNum = 669;BA.debugLine="PC.AddPageAt(CreateEvent(\"\", \"\", \"\", \"\", \"\", \"lo";
parent.mostCurrent._pc.AddPageAt((android.view.View)(_createevent("","","","","","loading",(int) (0)).getObject()),"Caricamento",(int) (0));
 //BA.debugLineNum = 670;BA.debugLine="PanelRecentEvents2.CurrentPage = 0";
parent.mostCurrent._panelrecentevents2.setCurrentPage((int) (0));
 //BA.debugLineNum = 671;BA.debugLine="Dim loadmode As Boolean = True";
_loadmode = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 672;BA.debugLine="LoadEventProgress.Visible = True";
parent.mostCurrent._loadeventprogress.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 674;BA.debugLine="EventTabs.SetViewPager(PanelRecentEvents2)";
parent.mostCurrent._eventtabs.SetViewPager((androidx.viewpager.widget.ViewPager)(parent.mostCurrent._panelrecentevents2.getObject()));
 //BA.debugLineNum = 676;BA.debugLine="Wait For(Scarica(veryurl & \"eventi/next-30/range";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica(parent._veryurl+"eventi/next-30/range.listevents/-","string","",(int) (8000),anywheresoftware.b4a.keywords.Common.False));
this.state = 103;
return;
case 103:
//C
this.state = 14;
_result = (String) result[0];
;
 //BA.debugLineNum = 677;BA.debugLine="If Result <> \"\" Then";
if (true) break;

case 14:
//if
this.state = 91;
if ((_result).equals("") == false) { 
this.state = 16;
}else {
this.state = 64;
}if (true) break;

case 16:
//C
this.state = 17;
 //BA.debugLineNum = 678;BA.debugLine="Dim contenuto As List = Regex.Split(\"<td class=";
_contenuto = new anywheresoftware.b4a.objects.collections.List();
_contenuto = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<td class=\"ev_td_left\">",_result));
 //BA.debugLineNum = 679;BA.debugLine="For i = 0 To contenuto.Size - 2";
if (true) break;

case 17:
//for
this.state = 52;
step21 = 1;
limit21 = (int) (_contenuto.getSize()-2);
_i = (int) (0) ;
this.state = 104;
if (true) break;

case 104:
//C
this.state = 52;
if ((step21 > 0 && _i <= limit21) || (step21 < 0 && _i >= limit21)) this.state = 19;
if (true) break;

case 105:
//C
this.state = 104;
_i = ((int)(0 + _i + step21)) ;
if (true) break;

case 19:
//C
this.state = 20;
 //BA.debugLineNum = 680;BA.debugLine="Dim content As String = contenuto.Get(i + 1)";
_content = BA.ObjectToString(_contenuto.Get((int) (_i+1)));
 //BA.debugLineNum = 681;BA.debugLine="Dim bah As List = Regex.Split(\"<li class='ev_t";
_bah = new anywheresoftware.b4a.objects.collections.List();
_bah = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<li class='ev_td_li'",_content));
 //BA.debugLineNum = 682;BA.debugLine="For a = 0 To bah.Size - 2";
if (true) break;

case 20:
//for
this.state = 51;
step24 = 1;
limit24 = (int) (_bah.getSize()-2);
_a = (int) (0) ;
this.state = 106;
if (true) break;

case 106:
//C
this.state = 51;
if ((step24 > 0 && _a <= limit24) || (step24 < 0 && _a >= limit24)) this.state = 22;
if (true) break;

case 107:
//C
this.state = 106;
_a = ((int)(0 + _a + step24)) ;
if (true) break;

case 22:
//C
this.state = 23;
 //BA.debugLineNum = 683;BA.debugLine="Dim contenuto2 As List = Regex.Split(\"<div>\",";
_contenuto2 = new anywheresoftware.b4a.objects.collections.List();
_contenuto2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<div>",_content.replace("&nbsp;","")));
 //BA.debugLineNum = 684;BA.debugLine="Dim contenuto3 As List = Regex.Split(\"<br/>\",";
_contenuto3 = new anywheresoftware.b4a.objects.collections.List();
_contenuto3 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<br/>",BA.ObjectToString(_contenuto2.Get((int) (1+_a)))));
 //BA.debugLineNum = 685;BA.debugLine="Dim titolo As List = Regex.Split(\"<a class=\"\"";
_titolo = new anywheresoftware.b4a.objects.collections.List();
_titolo = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<a class=\"ev_link_row\"",_content));
 //BA.debugLineNum = 686;BA.debugLine="Dim titolo2 As List = Regex.Split(\"</a>\", tit";
_titolo2 = new anywheresoftware.b4a.objects.collections.List();
_titolo2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</a>",BA.ObjectToString(_titolo.Get((int) (1+_a)))));
 //BA.debugLineNum = 687;BA.debugLine="Dim temptit As String = Codici.RemoveTags(\"<\"";
_temptit = parent.mostCurrent._codici._removetags /*String*/ (mostCurrent.activityBA,"<"+BA.ObjectToString(_titolo2.Get((int) (0)))).trim();
 //BA.debugLineNum = 688;BA.debugLine="Dim linko As List = Regex.Split(\"<a class=\"\"e";
_linko = new anywheresoftware.b4a.objects.collections.List();
_linko = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<a class=\"ev_link_row\" href=\"",_content));
 //BA.debugLineNum = 689;BA.debugLine="Dim linko2 As List = Regex.Split(\"\"\" \", linko";
_linko2 = new anywheresoftware.b4a.objects.collections.List();
_linko2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\" ",BA.ObjectToString(_linko.Get((int) (1+_a)))));
 //BA.debugLineNum = 690;BA.debugLine="Dim linktit As String = linko2.Get(0)";
_linktit = BA.ObjectToString(_linko2.Get((int) (0)));
 //BA.debugLineNum = 691;BA.debugLine="linktit = linktit.Replace(\"/web/eventi/\", ver";
_linktit = _linktit.replace("/web/eventi/",parent._veryurl+"eventi/");
 //BA.debugLineNum = 692;BA.debugLine="Dim data As List = Regex.Split(\"</td>\", conte";
_data = new anywheresoftware.b4a.objects.collections.List();
_data = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</td>",_content));
 //BA.debugLineNum = 694;BA.debugLine="Wait For(Scarica(linktit, \"string\", \"\", 6000,";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica(_linktit,"string","",(int) (6000),anywheresoftware.b4a.keywords.Common.False));
this.state = 108;
return;
case 108:
//C
this.state = 23;
_result = (String) result[0];
;
 //BA.debugLineNum = 695;BA.debugLine="If Result <> \"\" Then";
if (true) break;

case 23:
//if
this.state = 40;
if ((_result).equals("") == false) { 
this.state = 25;
}else {
this.state = 39;
}if (true) break;

case 25:
//C
this.state = 26;
 //BA.debugLineNum = 696;BA.debugLine="Dim contenutopage As List = Regex.Split(\"<di";
_contenutopage = new anywheresoftware.b4a.objects.collections.List();
_contenutopage = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<div class=\"jev_evdt_desc\">",_result));
 //BA.debugLineNum = 697;BA.debugLine="Dim descrizione As List = Regex.Split(\"</div";
_descrizione = new anywheresoftware.b4a.objects.collections.List();
_descrizione = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</div>",BA.ObjectToString(_contenutopage.Get((int) (1)))));
 //BA.debugLineNum = 698;BA.debugLine="Dim descrizione2 As String = Codici.RimuoviA";
_descrizione2 = parent.mostCurrent._codici._rimuoviacapo /*String*/ (mostCurrent.activityBA,parent.mostCurrent._codici._removetags /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_descrizione.Get((int) (0)))).trim().replace("  "," ").replace("   ",". "));
 //BA.debugLineNum = 699;BA.debugLine="Dim luogo As List = Regex.Split(\"<div class=";
_luogo = new anywheresoftware.b4a.objects.collections.List();
_luogo = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<div class=\"jev_evdt_location\">",BA.ObjectToString(_contenutopage.Get((int) (1)))));
 //BA.debugLineNum = 700;BA.debugLine="Dim luogo2 As List = Regex.Split(\"</div>\", l";
_luogo2 = new anywheresoftware.b4a.objects.collections.List();
_luogo2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</div>",BA.ObjectToString(_luogo.Get((int) (1)))));
 //BA.debugLineNum = 701;BA.debugLine="Dim luogo3 As String = Codici.RimuoviACapo(C";
_luogo3 = parent.mostCurrent._codici._rimuoviacapo /*String*/ (mostCurrent.activityBA,parent.mostCurrent._codici._removetags /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_luogo2.Get((int) (0)))).trim().replace("Luogo",""));
 //BA.debugLineNum = 702;BA.debugLine="Dim categoria As List = Regex.Split(\"Categor";
_categoria = new anywheresoftware.b4a.objects.collections.List();
_categoria = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("Categoria evento: ",BA.ObjectToString(_contenutopage.Get((int) (1)))));
 //BA.debugLineNum = 703;BA.debugLine="Dim categoria2 As List = Regex.Split(\"</div>";
_categoria2 = new anywheresoftware.b4a.objects.collections.List();
_categoria2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</div>",BA.ObjectToString(_categoria.Get((int) (1)))));
 //BA.debugLineNum = 704;BA.debugLine="Dim categoria3 As String = Codici.RimuoviACa";
_categoria3 = parent.mostCurrent._codici._rimuoviacapo /*String*/ (mostCurrent.activityBA,parent.mostCurrent._codici._removetags /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_categoria2.Get((int) (0)))).trim());
 //BA.debugLineNum = 706;BA.debugLine="If descrizione2.Replace(\" \", \"\") = \"\" Then d";
if (true) break;

case 26:
//if
this.state = 31;
if ((_descrizione2.replace(" ","")).equals("")) { 
this.state = 28;
;}if (true) break;

case 28:
//C
this.state = 31;
_descrizione2 = "Nessuna Descrizione";
if (true) break;

case 31:
//C
this.state = 32;
;
 //BA.debugLineNum = 707;BA.debugLine="If luogo3.Replace(\" \", \"\") = \"\" Then luogo3";
if (true) break;

case 32:
//if
this.state = 37;
if ((_luogo3.replace(" ","")).equals("")) { 
this.state = 34;
;}if (true) break;

case 34:
//C
this.state = 37;
_luogo3 = "Non specificato";
if (true) break;

case 37:
//C
this.state = 40;
;
 if (true) break;

case 39:
//C
this.state = 40;
 //BA.debugLineNum = 709;BA.debugLine="Dim descrizione2 As String = \"Errore Scarica";
_descrizione2 = "Errore Scaricamento Contenuto!";
 //BA.debugLineNum = 710;BA.debugLine="Dim luogo3 As String = \"Errore!\"";
_luogo3 = "Errore!";
 //BA.debugLineNum = 711;BA.debugLine="Dim categoria3 As String = \"\"";
_categoria3 = "";
 if (true) break;

case 40:
//C
this.state = 41;
;
 //BA.debugLineNum = 715;BA.debugLine="Dim daagg As String = temptit & \"|\" & contenu";
_daagg = _temptit+"|"+BA.ObjectToString(_contenuto3.Get((int) (0)))+"|"+_descrizione2+"|"+parent.mostCurrent._codici._removetags /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_data.Get((int) (0))))+"|"+_luogo3+"|"+_categoria3;
 //BA.debugLineNum = 716;BA.debugLine="If listaeventi.IndexOf(daagg) = -1 Then";
if (true) break;

case 41:
//if
this.state = 50;
if (parent.mostCurrent._listaeventi.IndexOf((Object)(_daagg))==-1) { 
this.state = 43;
}if (true) break;

case 43:
//C
this.state = 44;
 //BA.debugLineNum = 717;BA.debugLine="listaeventi.Add(daagg)";
parent.mostCurrent._listaeventi.Add((Object)(_daagg));
 //BA.debugLineNum = 718;BA.debugLine="If loadmode Then";
if (true) break;

case 44:
//if
this.state = 49;
if (_loadmode) { 
this.state = 46;
}else {
this.state = 48;
}if (true) break;

case 46:
//C
this.state = 49;
 //BA.debugLineNum = 719;BA.debugLine="PC.DeletePage(0)";
parent.mostCurrent._pc.DeletePage((int) (0));
 //BA.debugLineNum = 720;BA.debugLine="PC.AddPageAt(CreateEvent(temptit, contenuto";
parent.mostCurrent._pc.AddPageAt((android.view.View)(_createevent(_temptit,BA.ObjectToString(_contenuto3.Get((int) (0))),_descrizione2,_luogo3,_categoria3,"set",parent.mostCurrent._listaeventi.getSize()).getObject()),parent.mostCurrent._codici._removetags /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_data.Get((int) (0)))),(int) (0));
 //BA.debugLineNum = 721;BA.debugLine="loadmode = False";
_loadmode = anywheresoftware.b4a.keywords.Common.False;
 if (true) break;

case 48:
//C
this.state = 49;
 //BA.debugLineNum = 723;BA.debugLine="PC.AddPage(CreateEvent(temptit, contenuto3.";
parent.mostCurrent._pc.AddPage((android.view.View)(_createevent(_temptit,BA.ObjectToString(_contenuto3.Get((int) (0))),_descrizione2,_luogo3,_categoria3,"set",parent.mostCurrent._listaeventi.getSize()).getObject()),parent.mostCurrent._codici._removetags /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_data.Get((int) (0)))));
 if (true) break;

case 49:
//C
this.state = 50;
;
 if (true) break;

case 50:
//C
this.state = 107;
;
 //BA.debugLineNum = 727;BA.debugLine="LoadEventProgress.Left = PanelRecentEvents2.W";
parent.mostCurrent._loadeventprogress.setLeft((int) (parent.mostCurrent._panelrecentevents2.getWidth()-parent.mostCurrent._loadeventprogress.getWidth()));
 //BA.debugLineNum = 728;BA.debugLine="LoadEventProgress.Top = PanelRecentEvents2.He";
parent.mostCurrent._loadeventprogress.setTop((int) (parent.mostCurrent._panelrecentevents2.getHeight()-parent.mostCurrent._loadeventprogress.getHeight()));
 if (true) break;
if (true) break;

case 51:
//C
this.state = 105;
;
 if (true) break;
if (true) break;

case 52:
//C
this.state = 53;
;
 //BA.debugLineNum = 733;BA.debugLine="File.WriteList(File.DirInternal, \"events\", list";
anywheresoftware.b4a.keywords.Common.File.WriteList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"events",parent.mostCurrent._listaeventi);
 //BA.debugLineNum = 736;BA.debugLine="Dim ultimieventi As List";
_ultimieventi = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 737;BA.debugLine="If ultimieventi.IsInitialized = False Then ulti";
if (true) break;

case 53:
//if
this.state = 58;
if (_ultimieventi.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 55;
;}if (true) break;

case 55:
//C
this.state = 58;
_ultimieventi.Initialize();
if (true) break;

case 58:
//C
this.state = 59;
;
 //BA.debugLineNum = 738;BA.debugLine="For i = 0 To listaeventi.Size - 1";
if (true) break;

case 59:
//for
this.state = 62;
step71 = 1;
limit71 = (int) (parent.mostCurrent._listaeventi.getSize()-1);
_i = (int) (0) ;
this.state = 109;
if (true) break;

case 109:
//C
this.state = 62;
if ((step71 > 0 && _i <= limit71) || (step71 < 0 && _i >= limit71)) this.state = 61;
if (true) break;

case 110:
//C
this.state = 109;
_i = ((int)(0 + _i + step71)) ;
if (true) break;

case 61:
//C
this.state = 110;
 //BA.debugLineNum = 739;BA.debugLine="Dim dividi As List = Regex.Split(\"\\|\", listaev";
_dividi = new anywheresoftware.b4a.objects.collections.List();
_dividi = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(parent.mostCurrent._listaeventi.Get(_i))));
 //BA.debugLineNum = 740;BA.debugLine="ultimieventi.Add(dividi.Get(0))";
_ultimieventi.Add(_dividi.Get((int) (0)));
 if (true) break;
if (true) break;

case 62:
//C
this.state = 91;
;
 //BA.debugLineNum = 742;BA.debugLine="File.WriteList(File.DirInternal, \"ultimieventi\"";
anywheresoftware.b4a.keywords.Common.File.WriteList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"ultimieventi",_ultimieventi);
 if (true) break;

case 64:
//C
this.state = 65;
 //BA.debugLineNum = 746;BA.debugLine="If File.Exists(File.DirInternal, \"events\") Then";
if (true) break;

case 65:
//if
this.state = 82;
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"events")) { 
this.state = 67;
}if (true) break;

case 67:
//C
this.state = 68;
 //BA.debugLineNum = 748;BA.debugLine="listaeventi = File.ReadList(File.DirInternal,";
parent.mostCurrent._listaeventi = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"events");
 //BA.debugLineNum = 749;BA.debugLine="If listaeventi.Size > 0 Then";
if (true) break;

case 68:
//if
this.state = 81;
if (parent.mostCurrent._listaeventi.getSize()>0) { 
this.state = 70;
}if (true) break;

case 70:
//C
this.state = 71;
 //BA.debugLineNum = 750;BA.debugLine="Dim contaggio As Int = 1";
_contaggio = (int) (1);
 //BA.debugLineNum = 751;BA.debugLine="For e = 0 To listaeventi.Size - 1";
if (true) break;

case 71:
//for
this.state = 80;
step81 = 1;
limit81 = (int) (parent.mostCurrent._listaeventi.getSize()-1);
_e = (int) (0) ;
this.state = 111;
if (true) break;

case 111:
//C
this.state = 80;
if ((step81 > 0 && _e <= limit81) || (step81 < 0 && _e >= limit81)) this.state = 73;
if (true) break;

case 112:
//C
this.state = 111;
_e = ((int)(0 + _e + step81)) ;
if (true) break;

case 73:
//C
this.state = 74;
 //BA.debugLineNum = 752;BA.debugLine="Try";
if (true) break;

case 74:
//try
this.state = 79;
this.catchState = 78;
this.state = 76;
if (true) break;

case 76:
//C
this.state = 79;
this.catchState = 78;
 //BA.debugLineNum = 753;BA.debugLine="Dim dividi As List = Regex.Split(\"\\|\", list";
_dividi = new anywheresoftware.b4a.objects.collections.List();
_dividi = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(parent.mostCurrent._listaeventi.Get(_e))));
 //BA.debugLineNum = 754;BA.debugLine="Dim evento As B4XView = CreateEvent(dividi.";
_evento = new anywheresoftware.b4a.objects.B4XViewWrapper();
_evento.setObject((java.lang.Object)(_createevent(BA.ObjectToString(_dividi.Get((int) (0))),BA.ObjectToString(_dividi.Get((int) (1))),BA.ObjectToString(_dividi.Get((int) (2))),BA.ObjectToString(_dividi.Get((int) (4))),BA.ObjectToString(_dividi.Get((int) (5))),"set",_contaggio).getObject()));
 //BA.debugLineNum = 755;BA.debugLine="PC.AddPage(evento, dividi.Get(3))";
parent.mostCurrent._pc.AddPage((android.view.View)(_evento.getObject()),BA.ObjectToString(_dividi.Get((int) (3))));
 //BA.debugLineNum = 756;BA.debugLine="contaggio = contaggio + 1";
_contaggio = (int) (_contaggio+1);
 if (true) break;

case 78:
//C
this.state = 79;
this.catchState = 101;
 //BA.debugLineNum = 758;BA.debugLine="Log(\"C'è stato un errore nella lettura degl";
anywheresoftware.b4a.keywords.Common.LogImpl("41179756","C'è stato un errore nella lettura degli eventi offline",0);
 if (true) break;
if (true) break;

case 79:
//C
this.state = 112;
this.catchState = 101;
;
 if (true) break;
if (true) break;

case 80:
//C
this.state = 81;
;
 if (true) break;

case 81:
//C
this.state = 82;
;
 if (true) break;
;
 //BA.debugLineNum = 764;BA.debugLine="If loadmode Then";

case 82:
//if
this.state = 85;
if (_loadmode) { 
this.state = 84;
}if (true) break;

case 84:
//C
this.state = 85;
 //BA.debugLineNum = 765;BA.debugLine="PC.DeletePage(PanelRecentEvents2.CurrentPage)";
parent.mostCurrent._pc.DeletePage(parent.mostCurrent._panelrecentevents2.getCurrentPage());
 //BA.debugLineNum = 766;BA.debugLine="loadmode = False";
_loadmode = anywheresoftware.b4a.keywords.Common.False;
 if (true) break;
;
 //BA.debugLineNum = 769;BA.debugLine="If PC.Count = 0 Then PC.AddPage(CreateEvent(\"\",";

case 85:
//if
this.state = 90;
if (parent.mostCurrent._pc.getCount()==0) { 
this.state = 87;
;}if (true) break;

case 87:
//C
this.state = 90;
parent.mostCurrent._pc.AddPage((android.view.View)(_createevent("","","","","","error",(int) (0)).getObject()),"Errore");
if (true) break;

case 90:
//C
this.state = 91;
;
 if (true) break;
;
 //BA.debugLineNum = 772;BA.debugLine="If loadmode Then";

case 91:
//if
this.state = 94;
if (_loadmode) { 
this.state = 93;
}if (true) break;

case 93:
//C
this.state = 94;
 //BA.debugLineNum = 773;BA.debugLine="PC.DeletePage(PanelRecentEvents2.CurrentPage)";
parent.mostCurrent._pc.DeletePage(parent.mostCurrent._panelrecentevents2.getCurrentPage());
 //BA.debugLineNum = 774;BA.debugLine="loadmode = False";
_loadmode = anywheresoftware.b4a.keywords.Common.False;
 if (true) break;
;
 //BA.debugLineNum = 778;BA.debugLine="If PC.Count = 0 Then PC.AddPage(CreateEvent(\"\",";

case 94:
//if
this.state = 99;
if (parent.mostCurrent._pc.getCount()==0) { 
this.state = 96;
;}if (true) break;

case 96:
//C
this.state = 99;
parent.mostCurrent._pc.AddPage((android.view.View)(_createevent("","","","","","none",(int) (0)).getObject()),"Nessun Evento");
if (true) break;

case 99:
//C
this.state = 102;
;
 //BA.debugLineNum = 779;BA.debugLine="LoadEventProgress.Visible = False";
parent.mostCurrent._loadeventprogress.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 780;BA.debugLine="Log(\"Ultimi eventi caricati\")";
anywheresoftware.b4a.keywords.Common.LogImpl("41179778","Ultimi eventi caricati",0);
 if (true) break;

case 101:
//C
this.state = 102;
this.catchState = 0;
 //BA.debugLineNum = 782;BA.debugLine="Log(\"C'è stato un errore fatale durante il caric";
anywheresoftware.b4a.keywords.Common.LogImpl("41179780","C'è stato un errore fatale durante il caricamento degli eventi!",0);
 //BA.debugLineNum = 783;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41179781",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 if (true) break;
if (true) break;

case 102:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 785;BA.debugLine="End Sub";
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
public static String  _loadtimer_tick() throws Exception{
 //BA.debugLineNum = 2558;BA.debugLine="Sub LoadTimer_tick";
 //BA.debugLineNum = 2559;BA.debugLine="LoadTimer.Enabled = False";
_loadtimer.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2560;BA.debugLine="If finecircolari = True Then";
if (_finecircolari==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 2561;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 2564;BA.debugLine="page = page + numeroarticoliperpage";
_page = (int) (_page+_numeroarticoliperpage);
 //BA.debugLineNum = 2565;BA.debugLine="Log(\"Timer Finito. Nuovo Valore di page=\" & page)";
anywheresoftware.b4a.keywords.Common.LogImpl("45242887","Timer Finito. Nuovo Valore di page="+BA.NumberToString(_page),0);
 //BA.debugLineNum = 2566;BA.debugLine="get_elenco_circolari(False,numeroarticoliperpage,";
_get_elenco_circolari(anywheresoftware.b4a.keywords.Common.False,_numeroarticoliperpage,anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2567;BA.debugLine="End Sub";
return "";
}
public static String  _mostra_preferiti() throws Exception{
anywheresoftware.b4a.objects.streams.File.TextReaderWrapper _leggitxt = null;
anywheresoftware.b4a.objects.collections.List _strlinea = null;
int _line = 0;
anywheresoftware.b4a.objects.collections.List _dividi = null;
String _descr = "";
 //BA.debugLineNum = 1960;BA.debugLine="Sub mostra_preferiti";
 //BA.debugLineNum = 1961;BA.debugLine="Dim LeggiTxt As TextReader";
_leggitxt = new anywheresoftware.b4a.objects.streams.File.TextReaderWrapper();
 //BA.debugLineNum = 1962;BA.debugLine="Dim strLinea As List";
_strlinea = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 1963;BA.debugLine="If preferiti.IsInitialized = False Then";
if (mostCurrent._preferiti.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 1964;BA.debugLine="preferiti.Initialize";
mostCurrent._preferiti.Initialize();
 }else {
 //BA.debugLineNum = 1966;BA.debugLine="preferiti.clear";
mostCurrent._preferiti.Clear();
 };
 //BA.debugLineNum = 1968;BA.debugLine="ShowTutorial";
_showtutorial();
 //BA.debugLineNum = 1970;BA.debugLine="If File.Exists(File.DirInternal,\"favourites\") = T";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites")==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 1971;BA.debugLine="NoFav.RemoveView";
mostCurrent._nofav.RemoveView();
 //BA.debugLineNum = 1972;BA.debugLine="LeggiTxt.Initialize(File.OpenInput(File.DirInter";
_leggitxt.Initialize((java.io.InputStream)(anywheresoftware.b4a.keywords.Common.File.OpenInput(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites").getObject()));
 //BA.debugLineNum = 1973;BA.debugLine="strLinea = LeggiTxt.ReadList";
_strlinea = _leggitxt.ReadList();
 }else {
 //BA.debugLineNum = 1975;BA.debugLine="NoFav.Visible = True";
mostCurrent._nofav.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1976;BA.debugLine="NoFav.RemoveView";
mostCurrent._nofav.RemoveView();
 //BA.debugLineNum = 1977;BA.debugLine="CLV2.Add(NoFav, \"\")";
mostCurrent._clv2._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._nofav.getObject())),(Object)(""));
 //BA.debugLineNum = 1978;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 1980;BA.debugLine="For line = 1 To strLinea.Size";
{
final int step19 = 1;
final int limit19 = _strlinea.getSize();
_line = (int) (1) ;
for (;_line <= limit19 ;_line = _line + step19 ) {
 //BA.debugLineNum = 1981;BA.debugLine="Try";
try { //BA.debugLineNum = 1982;BA.debugLine="preferiti.add(strLinea.Get(strLinea.Size - line";
mostCurrent._preferiti.Add(_strlinea.Get((int) (_strlinea.getSize()-_line)));
 //BA.debugLineNum = 1983;BA.debugLine="Dim dividi As List = Regex.Split(\"\\|\", strLinea";
_dividi = new anywheresoftware.b4a.objects.collections.List();
_dividi = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(_strlinea.Get((int) (_strlinea.getSize()-_line)))));
 //BA.debugLineNum = 1984;BA.debugLine="Dim descr As String = \"Nessuna Descrizione disp";
_descr = "Nessuna Descrizione disponibile ...";
 //BA.debugLineNum = 1985;BA.debugLine="If dividi.Size > 3 Then descr = dividi.Get(3)";
if (_dividi.getSize()>3) { 
_descr = BA.ObjectToString(_dividi.Get((int) (3)));};
 //BA.debugLineNum = 1986;BA.debugLine="CLV2.Add(CreateItem2(CLV2.AsView.Width, dividi.";
mostCurrent._clv2._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_createitem2(mostCurrent._clv2._asview().getWidth(),BA.ObjectToString(_dividi.Get((int) (1))),BA.ObjectToString(_dividi.Get((int) (2))),_line,_descr).getObject())),(Object)(""));
 } 
       catch (Exception e27) {
			processBA.setLastException(e27); };
 }
};
 //BA.debugLineNum = 1992;BA.debugLine="If strLinea.Size = 0 Then";
if (_strlinea.getSize()==0) { 
 //BA.debugLineNum = 1993;BA.debugLine="NoFav.Visible = True";
mostCurrent._nofav.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1994;BA.debugLine="NoFav.RemoveView";
mostCurrent._nofav.RemoveView();
 //BA.debugLineNum = 1995;BA.debugLine="CLV2.Add(NoFav, \"\")";
mostCurrent._clv2._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._nofav.getObject())),(Object)(""));
 };
 //BA.debugLineNum = 1997;BA.debugLine="End Sub";
return "";
}
public static void  _navdrawer_navigationitemselected(de.amberhome.objects.appcompat.ACMenuItemWrapper _menuitem,int _drawergravity) throws Exception{
ResumableSub_NavDrawer_NavigationItemSelected rsub = new ResumableSub_NavDrawer_NavigationItemSelected(null,_menuitem,_drawergravity);
rsub.resume(processBA, null);
}
public static class ResumableSub_NavDrawer_NavigationItemSelected extends BA.ResumableSub {
public ResumableSub_NavDrawer_NavigationItemSelected(cantone.appmobile.main parent,de.amberhome.objects.appcompat.ACMenuItemWrapper _menuitem,int _drawergravity) {
this.parent = parent;
this._menuitem = _menuitem;
this._drawergravity = _drawergravity;
}
cantone.appmobile.main parent;
de.amberhome.objects.appcompat.ACMenuItemWrapper _menuitem;
int _drawergravity;
int _elemento = 0;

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
 //BA.debugLineNum = 929;BA.debugLine="Dim Elemento As Int = MenuItem.Id";
_elemento = _menuitem.getId();
 //BA.debugLineNum = 931;BA.debugLine="NavDrawer.CloseDrawer2(DrawerGravity)";
parent.mostCurrent._navdrawer.CloseDrawer2(_drawergravity);
 //BA.debugLineNum = 932;BA.debugLine="TimmyPanel.Visible = True";
parent.mostCurrent._timmypanel.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 933;BA.debugLine="Wait For (CallSub3(Starter, \"Sleepy\", 220, Me)) C";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"Sleepy",(Object)(220),main.getObject()));
this.state = 64;
return;
case 64:
//C
this.state = 1;
;
 //BA.debugLineNum = 934;BA.debugLine="TimmyPanel.Visible = False";
parent.mostCurrent._timmypanel.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 936;BA.debugLine="Select Elemento";
if (true) break;

case 1:
//select
this.state = 14;
switch (_elemento) {
case 7: {
this.state = 3;
if (true) break;
}
case 6: {
this.state = 5;
if (true) break;
}
case 5: {
this.state = 7;
if (true) break;
}
case 21: {
this.state = 9;
if (true) break;
}
case 22: {
this.state = 11;
if (true) break;
}
case 23: {
this.state = 13;
if (true) break;
}
}
if (true) break;

case 3:
//C
this.state = 14;
 //BA.debugLineNum = 938;BA.debugLine="OrariButton_Click";
_oraributton_click();
 //BA.debugLineNum = 939;BA.debugLine="Elemento = -1";
_elemento = (int) (-1);
 if (true) break;

case 5:
//C
this.state = 14;
 //BA.debugLineNum = 941;BA.debugLine="ViewInfo_Click";
_viewinfo_click();
 //BA.debugLineNum = 942;BA.debugLine="Elemento = -1";
_elemento = (int) (-1);
 if (true) break;

case 7:
//C
this.state = 14;
 //BA.debugLineNum = 944;BA.debugLine="SettingButton_Click";
_settingbutton_click();
 //BA.debugLineNum = 945;BA.debugLine="Elemento = -1";
_elemento = (int) (-1);
 if (true) break;

case 9:
//C
this.state = 14;
 //BA.debugLineNum = 947;BA.debugLine="notop = True";
parent._notop = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 948;BA.debugLine="ScegliElementi.CheckedItem = 1";
parent.mostCurrent._sceglielementi.setCheckedItem((int) (1));
 //BA.debugLineNum = 949;BA.debugLine="Elemento = 2";
_elemento = (int) (2);
 if (true) break;

case 11:
//C
this.state = 14;
 //BA.debugLineNum = 951;BA.debugLine="notop = True";
parent._notop = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 952;BA.debugLine="ScegliElementi.CheckedItem = 2";
parent.mostCurrent._sceglielementi.setCheckedItem((int) (2));
 //BA.debugLineNum = 953;BA.debugLine="Elemento = 2";
_elemento = (int) (2);
 if (true) break;

case 13:
//C
this.state = 14;
 //BA.debugLineNum = 955;BA.debugLine="notop = True";
parent._notop = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 956;BA.debugLine="ScegliElementi.CheckedItem = 3";
parent.mostCurrent._sceglielementi.setCheckedItem((int) (3));
 //BA.debugLineNum = 957;BA.debugLine="Elemento = 2";
_elemento = (int) (2);
 if (true) break;
;
 //BA.debugLineNum = 960;BA.debugLine="If Elemento > 0 Then";

case 14:
//if
this.state = 63;
if (_elemento>0) { 
this.state = 16;
}if (true) break;

case 16:
//C
this.state = 17;
 //BA.debugLineNum = 961;BA.debugLine="If SeCambio = False Then";
if (true) break;

case 17:
//if
this.state = 62;
if (_secambio()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 19;
}if (true) break;

case 19:
//C
this.state = 20;
 //BA.debugLineNum = 962;BA.debugLine="Try";
if (true) break;

case 20:
//try
this.state = 61;
this.catchState = 60;
this.state = 22;
if (true) break;

case 22:
//C
this.state = 23;
this.catchState = 60;
 //BA.debugLineNum = 964;BA.debugLine="Elemento = numeroselezionato";
_elemento = parent._numeroselezionato;
 //BA.debugLineNum = 965;BA.debugLine="If DSBottomNavigationView1.Menu.GetItem(numero";
if (true) break;

case 23:
//if
this.state = 28;
if ((parent.mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (parent._numeroselezionato-1)).getTitle()).equals("Impostazioni")) { 
this.state = 25;
;}if (true) break;

case 25:
//C
this.state = 28;
_elemento = (int) (5);
if (true) break;

case 28:
//C
this.state = 29;
;
 //BA.debugLineNum = 966;BA.debugLine="If DSBottomNavigationView1.Menu.GetItem(numero";
if (true) break;

case 29:
//if
this.state = 34;
if ((parent.mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (parent._numeroselezionato-1)).getTitle()).equals("Informazioni")) { 
this.state = 31;
;}if (true) break;

case 31:
//C
this.state = 34;
_elemento = (int) (6);
if (true) break;

case 34:
//C
this.state = 35;
;
 //BA.debugLineNum = 967;BA.debugLine="If DSBottomNavigationView1.Menu.GetItem(numero";
if (true) break;

case 35:
//if
this.state = 40;
if ((parent.mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (parent._numeroselezionato-1)).getTitle()).equals("Orario")) { 
this.state = 37;
;}if (true) break;

case 37:
//C
this.state = 40;
_elemento = (int) (7);
if (true) break;

case 40:
//C
this.state = 41;
;
 //BA.debugLineNum = 968;BA.debugLine="If numeroselezionato2 = 3 And numeroselezionat";
if (true) break;

case 41:
//if
this.state = 46;
if (parent._numeroselezionato2==3 && parent._numeroselezionato==2) { 
this.state = 43;
;}if (true) break;

case 43:
//C
this.state = 46;
_elemento = (int) (23);
if (true) break;

case 46:
//C
this.state = 47;
;
 //BA.debugLineNum = 969;BA.debugLine="If numeroselezionato2 = 2 And numeroselezionat";
if (true) break;

case 47:
//if
this.state = 52;
if (parent._numeroselezionato2==2 && parent._numeroselezionato==2) { 
this.state = 49;
;}if (true) break;

case 49:
//C
this.state = 52;
_elemento = (int) (22);
if (true) break;

case 52:
//C
this.state = 53;
;
 //BA.debugLineNum = 970;BA.debugLine="If numeroselezionato2 = 1 And numeroselezionat";
if (true) break;

case 53:
//if
this.state = 58;
if (parent._numeroselezionato2==1 && parent._numeroselezionato==2) { 
this.state = 55;
;}if (true) break;

case 55:
//C
this.state = 58;
_elemento = (int) (21);
if (true) break;

case 58:
//C
this.state = 61;
;
 //BA.debugLineNum = 972;BA.debugLine="NavDrawer.NavigationView.CheckedItem = Element";
parent.mostCurrent._navdrawer.getNavigationView().setCheckedItem(_elemento);
 if (true) break;

case 60:
//C
this.state = 61;
this.catchState = 0;
 //BA.debugLineNum = 974;BA.debugLine="Log(\"C'è stato un problema durante il cambiame";
anywheresoftware.b4a.keywords.Common.LogImpl("41835054","C'è stato un problema durante il cambiamento dell'elemento nel Menù laterale",0);
 if (true) break;
if (true) break;

case 61:
//C
this.state = 62;
this.catchState = 0;
;
 //BA.debugLineNum = 976;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 62:
//C
this.state = 63;
;
 //BA.debugLineNum = 979;BA.debugLine="DSBottomNavigationView1.CheckedItem = Elemento";
parent.mostCurrent._dsbottomnavigationview1.setCheckedItem(_elemento);
 if (true) break;

case 63:
//C
this.state = -1;
;
 //BA.debugLineNum = 981;BA.debugLine="End Sub";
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
public static String  _newstyle_click() throws Exception{
 //BA.debugLineNum = 2436;BA.debugLine="Sub NewStyle_Click";
 //BA.debugLineNum = 2437;BA.debugLine="If mode = \"modern\" Then";
if ((mostCurrent._mode).equals("modern")) { 
 //BA.debugLineNum = 2438;BA.debugLine="snackshow(\"Lo Stile Moderno è stato già applicat";
_snackshow("Lo Stile Moderno è stato già applicato!",anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2439;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 2441;BA.debugLine="Codici.WriteCustomSettings(\"settings\", \"style\", \"";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","style","modern");
 //BA.debugLineNum = 2442;BA.debugLine="page = 0";
_page = (int) (0);
 //BA.debugLineNum = 2443;BA.debugLine="pagenotizia = 0";
_pagenotizia = (int) (0);
 //BA.debugLineNum = 2444;BA.debugLine="RecreateActivity";
_recreateactivity();
 //BA.debugLineNum = 2445;BA.debugLine="End Sub";
return "";
}
public static String  _nomeutente_textchanged(String _old,String _new) throws Exception{
anywheresoftware.b4a.objects.PanelWrapper _v = null;
int _i = 0;
anywheresoftware.b4a.objects.LabelWrapper _boh = null;
 //BA.debugLineNum = 3605;BA.debugLine="Sub NomeUtente_TextChanged (Old As String, New As";
 //BA.debugLineNum = 3606;BA.debugLine="If NomeUtente.Text.Replace(\" \", \"\") = \"\" Then";
if ((mostCurrent._nomeutente.getText().replace(" ","")).equals("")) { 
 //BA.debugLineNum = 3607;BA.debugLine="NomeUtente.Hint = \"Non Puoi impostare questo nom";
mostCurrent._nomeutente.setHint(BA.ObjectToCharSequence("Non Puoi impostare questo nome Utente!"));
 }else {
 //BA.debugLineNum = 3609;BA.debugLine="If NomeUtente.Text = Codici.ReadCustomSettings(\"";
if ((mostCurrent._nomeutente.getText()).equals(mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","name"))) { 
 //BA.debugLineNum = 3610;BA.debugLine="NomeUtente.Hint = \"Modifica qui il tuo nome\"";
mostCurrent._nomeutente.setHint(BA.ObjectToCharSequence("Modifica qui il tuo nome"));
 }else {
 //BA.debugLineNum = 3612;BA.debugLine="NomeUtente.Hint = \"Puoi impostare questo nome U";
mostCurrent._nomeutente.setHint(BA.ObjectToCharSequence("Puoi impostare questo nome Utente."));
 };
 };
 //BA.debugLineNum = 3616;BA.debugLine="If LoadSet Or PanelNothing2.Size < 1 Then Return";
if (_loadset || mostCurrent._panelnothing2._getsize()<1) { 
if (true) return "";};
 //BA.debugLineNum = 3617;BA.debugLine="Try";
try { //BA.debugLineNum = 3618;BA.debugLine="Dim V As Panel = PanelNothing2.GetPanel(0)";
_v = new anywheresoftware.b4a.objects.PanelWrapper();
_v.setObject((android.view.ViewGroup)(mostCurrent._panelnothing2._getpanel((int) (0)).getObject()));
 //BA.debugLineNum = 3619;BA.debugLine="For i = 0 To V.NumberOfViews - 1";
{
final int step13 = 1;
final int limit13 = (int) (_v.getNumberOfViews()-1);
_i = (int) (0) ;
for (;_i <= limit13 ;_i = _i + step13 ) {
 //BA.debugLineNum = 3620;BA.debugLine="Dim boh As Label = V.GetView(i)";
_boh = new anywheresoftware.b4a.objects.LabelWrapper();
_boh.setObject((android.widget.TextView)(_v.GetView(_i).getObject()));
 //BA.debugLineNum = 3621;BA.debugLine="If boh.Tag = \"nametext\" Then";
if ((_boh.getTag()).equals((Object)("nametext"))) { 
 //BA.debugLineNum = 3622;BA.debugLine="boh.text = \"Ciao \" & NomeUtente.Text & \", come";
_boh.setText(BA.ObjectToCharSequence("Ciao "+mostCurrent._nomeutente.getText()+", come va?"));
 //BA.debugLineNum = 3623;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 } 
       catch (Exception e21) {
			processBA.setLastException(e21); //BA.debugLineNum = 3627;BA.debugLine="Log(\"Ignora quest'errore, riguarda il tentativo";
anywheresoftware.b4a.keywords.Common.LogImpl("47274518","Ignora quest'errore, riguarda il tentativo di modifica del testo del Nome Utente (è lungo)",0);
 //BA.debugLineNum = 3628;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("47274519",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 };
 //BA.debugLineNum = 3630;BA.debugLine="End Sub";
return "";
}
public static String  _notice_click() throws Exception{
String _sciao = "";
anywheresoftware.b4a.objects.collections.List _ue = null;
 //BA.debugLineNum = 845;BA.debugLine="Sub Notice_Click";
 //BA.debugLineNum = 846;BA.debugLine="Try";
try { //BA.debugLineNum = 847;BA.debugLine="Dim sciao As String = File.ReadString(File.DirIn";
_sciao = anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"RecentNotice");
 //BA.debugLineNum = 848;BA.debugLine="Dim ue As List = Regex.Split(\"\\|\", sciao)";
_ue = new anywheresoftware.b4a.objects.collections.List();
_ue = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",_sciao));
 //BA.debugLineNum = 849;BA.debugLine="Visualizzas(ue.Get(0), ue.Get(1), sciao)";
_visualizzas(BA.ObjectToString(_ue.Get((int) (0))),BA.ObjectToString(_ue.Get((int) (1))),_sciao);
 } 
       catch (Exception e6) {
			processBA.setLastException(e6); //BA.debugLineNum = 851;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41376262",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 852;BA.debugLine="snackshow(\"Si è verificato un errore durante l'a";
_snackshow("Si è verificato un errore durante l'apertura della notizia",anywheresoftware.b4a.keywords.Common.False);
 };
 //BA.debugLineNum = 854;BA.debugLine="End Sub";
return "";
}
public static String  _oraributton_click() throws Exception{
 //BA.debugLineNum = 2832;BA.debugLine="Sub OrariButton_Click";
 //BA.debugLineNum = 2833;BA.debugLine="gotoAction(\"orario\")";
_gotoaction("orario");
 //BA.debugLineNum = 2834;BA.debugLine="End Sub";
return "";
}
public static String  _panelavviso_click() throws Exception{
 //BA.debugLineNum = 861;BA.debugLine="Sub PanelAvviso_Click";
 //BA.debugLineNum = 862;BA.debugLine="If recentview = \"home\" Then";
if ((mostCurrent._recentview).equals("home")) { 
 //BA.debugLineNum = 863;BA.debugLine="ScegliElementi.CheckedItem = 1";
mostCurrent._sceglielementi.setCheckedItem((int) (1));
 //BA.debugLineNum = 864;BA.debugLine="DSBottomNavigationView1.CheckedItem = 2";
mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (2));
 };
 //BA.debugLineNum = 866;BA.debugLine="End Sub";
return "";
}
public static String  _panelnothing_click() throws Exception{
 //BA.debugLineNum = 3524;BA.debugLine="Sub PanelNothing_Click";
 //BA.debugLineNum = 3525;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"firstti";
if ((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","firsttime")).equals("true")) { 
if (true) return "";};
 //BA.debugLineNum = 3526;BA.debugLine="PanelNothing_ShowHide(False, \"\")";
_panelnothing_showhide(anywheresoftware.b4a.keywords.Common.False,"");
 //BA.debugLineNum = 3527;BA.debugLine="End Sub";
return "";
}
public static void  _panelnothing_showhide(boolean _show,String _layout) throws Exception{
ResumableSub_PanelNothing_ShowHide rsub = new ResumableSub_PanelNothing_ShowHide(null,_show,_layout);
rsub.resume(processBA, null);
}
public static class ResumableSub_PanelNothing_ShowHide extends BA.ResumableSub {
public ResumableSub_PanelNothing_ShowHide(cantone.appmobile.main parent,boolean _show,String _layout) {
this.parent = parent;
this._show = _show;
this._layout = _layout;
}
cantone.appmobile.main parent;
boolean _show;
String _layout;
anywheresoftware.b4a.objects.PanelWrapper _hei = null;
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
int _api = 0;
anywheresoftware.b4a.agraham.reflection.Reflection _r = null;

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
 //BA.debugLineNum = 3414;BA.debugLine="If LoadSet = True Then Return";
if (true) break;

case 1:
//if
this.state = 6;
if (parent._loadset==anywheresoftware.b4a.keywords.Common.True) { 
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
 //BA.debugLineNum = 3415;BA.debugLine="LoadSet = True";
parent._loadset = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 3418;BA.debugLine="Dim hei As Panel = PanelNothing2.AsView.Parent";
_hei = new anywheresoftware.b4a.objects.PanelWrapper();
_hei.setObject((android.view.ViewGroup)(parent.mostCurrent._panelnothing2._asview().getParent().getObject()));
 //BA.debugLineNum = 3419;BA.debugLine="If Show Then";
if (true) break;

case 7:
//if
this.state = 10;
if (_show) { 
this.state = 9;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 3420;BA.debugLine="hei.Height = PanelNothingHeight";
_hei.setHeight(parent._panelnothingheight);
 //BA.debugLineNum = 3421;BA.debugLine="PanelNothing2.AsView.Height = hei.Height";
parent.mostCurrent._panelnothing2._asview().setHeight(_hei.getHeight());
 //BA.debugLineNum = 3422;BA.debugLine="PanelNothing2.Base_Resize(hei.Width, hei.Height)";
parent.mostCurrent._panelnothing2._base_resize(_hei.getWidth(),_hei.getHeight());
 if (true) break;
;
 //BA.debugLineNum = 3425;BA.debugLine="If (Show And PanelNothing.Visible = False) Or (Sh";

case 10:
//if
this.state = 85;
if ((_show && parent.mostCurrent._panelnothing.getVisible()==anywheresoftware.b4a.keywords.Common.False) || (_show && parent._primavolta)) { 
this.state = 12;
}else if(_show==anywheresoftware.b4a.keywords.Common.False && parent.mostCurrent._panelnothing.getVisible()==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 33;
}if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 3426;BA.debugLine="PanelNothing.BringToFront";
parent.mostCurrent._panelnothing.BringToFront();
 //BA.debugLineNum = 3427;BA.debugLine="PanelNothing2.Clear";
parent.mostCurrent._panelnothing2._clear();
 //BA.debugLineNum = 3429;BA.debugLine="If layout = \"utente\" Or layout = \"\" Then";
if (true) break;

case 13:
//if
this.state = 24;
if ((_layout).equals("utente") || (_layout).equals("")) { 
this.state = 15;
}else {
this.state = 23;
}if (true) break;

case 15:
//C
this.state = 16;
 //BA.debugLineNum = 3430;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"first";
if (true) break;

case 16:
//if
this.state = 21;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","firsttime")).equals("true")) { 
this.state = 18;
}else {
this.state = 20;
}if (true) break;

case 18:
//C
this.state = 21;
 //BA.debugLineNum = 3431;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = parent._xui.CreatePanel(processBA,"");
 //BA.debugLineNum = 3432;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, hei.Width, hei.He";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),_hei.getWidth(),_hei.getHeight());
 //BA.debugLineNum = 3433;BA.debugLine="p.LoadLayout(\"FirstLoad\")";
_p.LoadLayout("FirstLoad",mostCurrent.activityBA);
 //BA.debugLineNum = 3434;BA.debugLine="p.Height = SaveUser.Top + SaveUser.Height";
_p.setHeight((int) (parent.mostCurrent._saveuser.getTop()+parent.mostCurrent._saveuser.getHeight()));
 //BA.debugLineNum = 3435;BA.debugLine="PanelNothing2.Add(p, \"\")";
parent.mostCurrent._panelnothing2._add(_p,(Object)(""));
 if (true) break;

case 20:
//C
this.state = 21;
 //BA.debugLineNum = 3437;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = parent._xui.CreatePanel(processBA,"");
 //BA.debugLineNum = 3438;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, hei.Width, hei.He";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),_hei.getWidth(),_hei.getHeight());
 //BA.debugLineNum = 3439;BA.debugLine="p.LoadLayout(\"EditUser\")";
_p.LoadLayout("EditUser",mostCurrent.activityBA);
 //BA.debugLineNum = 3440;BA.debugLine="p.Height = SaveUser.Top + SaveUser.Height + 10";
_p.setHeight((int) (parent.mostCurrent._saveuser.getTop()+parent.mostCurrent._saveuser.getHeight()+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (10))));
 //BA.debugLineNum = 3441;BA.debugLine="PanelNothing2.Add(p, \"\")";
parent.mostCurrent._panelnothing2._add(_p,(Object)(""));
 //BA.debugLineNum = 3442;BA.debugLine="ImpostaUtente(PanelNothing2)";
_impostautente(parent.mostCurrent._panelnothing2);
 if (true) break;

case 21:
//C
this.state = 24;
;
 if (true) break;

case 23:
//C
this.state = 24;
 //BA.debugLineNum = 3445;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = parent._xui.CreatePanel(processBA,"");
 //BA.debugLineNum = 3446;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, hei.Width, hei.Hei";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),_hei.getWidth(),_hei.getHeight());
 //BA.debugLineNum = 3447;BA.debugLine="p.LoadLayout(layout)";
_p.LoadLayout(_layout,mostCurrent.activityBA);
 //BA.debugLineNum = 3448;BA.debugLine="p.Height = SaveUser.Top + SaveUser.Height + 10d";
_p.setHeight((int) (parent.mostCurrent._saveuser.getTop()+parent.mostCurrent._saveuser.getHeight()+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (10))));
 //BA.debugLineNum = 3449;BA.debugLine="PanelNothing2.Add(p, \"\")";
parent.mostCurrent._panelnothing2._add(_p,(Object)(""));
 if (true) break;
;
 //BA.debugLineNum = 3453;BA.debugLine="If p.Height < PanelNothingHeight Then";

case 24:
//if
this.state = 27;
if (_p.getHeight()<parent._panelnothingheight) { 
this.state = 26;
}if (true) break;

case 26:
//C
this.state = 27;
 //BA.debugLineNum = 3454;BA.debugLine="hei.height = p.Height + 7dip";
_hei.setHeight((int) (_p.getHeight()+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (7))));
 //BA.debugLineNum = 3455;BA.debugLine="PanelNothing2.AsView.Height = hei.Height";
parent.mostCurrent._panelnothing2._asview().setHeight(_hei.getHeight());
 //BA.debugLineNum = 3456;BA.debugLine="PanelNothing2.Base_Resize(hei.Width, hei.Height";
parent.mostCurrent._panelnothing2._base_resize(_hei.getWidth(),_hei.getHeight());
 if (true) break;

case 27:
//C
this.state = 28;
;
 //BA.debugLineNum = 3458;BA.debugLine="hei.Top = (PanelNothing.Height / 2) - (hei.Heigh";
_hei.setTop((int) ((parent.mostCurrent._panelnothing.getHeight()/(double)2)-(_hei.getHeight()/(double)2)));
 //BA.debugLineNum = 3460;BA.debugLine="DSBottomNavigationView1.Visible = False";
parent.mostCurrent._dsbottomnavigationview1.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 3461;BA.debugLine="If mode = \"classic\" Then";
if (true) break;

case 28:
//if
this.state = 31;
if ((parent.mostCurrent._mode).equals("classic")) { 
this.state = 30;
}if (true) break;

case 30:
//C
this.state = 31;
 //BA.debugLineNum = 3462;BA.debugLine="NavDrawer.SetLockMode(NavDrawer.GRAVITY_START,";
parent.mostCurrent._navdrawer.SetLockMode(parent.mostCurrent._navdrawer.GRAVITY_START,parent.mostCurrent._navdrawer.LOCK_MODE_LOCKED_CLOSED);
 if (true) break;

case 31:
//C
this.state = 85;
;
 if (true) break;

case 33:
//C
this.state = 34;
 //BA.debugLineNum = 3465;BA.debugLine="If recentview = \"nothing\" Then";
if (true) break;

case 34:
//if
this.state = 80;
if ((parent.mostCurrent._recentview).equals("nothing")) { 
this.state = 36;
}else if((parent.mostCurrent._recentview).equals("actionedit")) { 
this.state = 79;
}if (true) break;

case 36:
//C
this.state = 37;
 //BA.debugLineNum = 3466;BA.debugLine="Try";
if (true) break;

case 37:
//try
this.state = 77;
this.catchState = 76;
this.state = 39;
if (true) break;

case 39:
//C
this.state = 40;
this.catchState = 76;
 //BA.debugLineNum = 3468;BA.debugLine="If NomeUtente.Text.Replace(\" \", \"\") <> \"\" Then";
if (true) break;

case 40:
//if
this.state = 49;
if ((parent.mostCurrent._nomeutente.getText().replace(" ","")).equals("") == false) { 
this.state = 42;
}if (true) break;

case 42:
//C
this.state = 43;
 //BA.debugLineNum = 3469;BA.debugLine="If NomeUtente.Text <> Codici.ReadCustomSettin";
if (true) break;

case 43:
//if
this.state = 48;
if ((parent.mostCurrent._nomeutente.getText()).equals(parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","name")) == false) { 
this.state = 45;
;}if (true) break;

case 45:
//C
this.state = 48;
_snackshow("Le informazioni sono state salvate correttamente",anywheresoftware.b4a.keywords.Common.True);
if (true) break;

case 48:
//C
this.state = 49;
;
 //BA.debugLineNum = 3470;BA.debugLine="Codici.WriteCustomSettings(\"user\", \"name\", No";
parent.mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"user","name",parent.mostCurrent._nomeutente.getText());
 if (true) break;
;
 //BA.debugLineNum = 3474;BA.debugLine="If Codici.ReadCustomSettings(\"user\", \"picture\"";

case 49:
//if
this.state = 54;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","picture")).equals("") == false) { 
this.state = 51;
;}if (true) break;

case 51:
//C
this.state = 54;
parent.mostCurrent._usercontrol.SetBackgroundImageNew((android.graphics.Bitmap)(anywheresoftware.b4a.keywords.Common.LoadBitmap(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","picture")).getObject()));
if (true) break;

case 54:
//C
this.state = 55;
;
 //BA.debugLineNum = 3475;BA.debugLine="If Codici.ReadCustomSettings(\"user\", \"name\") <";
if (true) break;

case 55:
//if
this.state = 64;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","name")).equals("") == false) { 
this.state = 57;
}if (true) break;

case 57:
//C
this.state = 58;
 //BA.debugLineNum = 3476;BA.debugLine="If Codici.ReadCustomSettings(\"user\", \"gender\"";
if (true) break;

case 58:
//if
this.state = 63;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","gender")).equals("female") == false) { 
this.state = 60;
}else {
this.state = 62;
}if (true) break;

case 60:
//C
this.state = 63;
 //BA.debugLineNum = 3477;BA.debugLine="UserText.Text = \"Benvenuto \" & Codici.ReadCu";
parent.mostCurrent._usertext.setText(BA.ObjectToCharSequence("Benvenuto "+parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","name")+"."));
 if (true) break;

case 62:
//C
this.state = 63;
 //BA.debugLineNum = 3479;BA.debugLine="UserText.Text = \"Benvenuta \" & Codici.ReadCu";
parent.mostCurrent._usertext.setText(BA.ObjectToCharSequence("Benvenuta "+parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"user","name")+"."));
 if (true) break;

case 63:
//C
this.state = 64;
;
 if (true) break;

case 64:
//C
this.state = 65;
;
 //BA.debugLineNum = 3483;BA.debugLine="recentview = \"home\"";
parent.mostCurrent._recentview = "home";
 //BA.debugLineNum = 3485;BA.debugLine="If primavolta Then";
if (true) break;

case 65:
//if
this.state = 74;
if (parent._primavolta) { 
this.state = 67;
}if (true) break;

case 67:
//C
this.state = 68;
 //BA.debugLineNum = 3487;BA.debugLine="Dim Api As Int";
_api = 0;
 //BA.debugLineNum = 3488;BA.debugLine="Dim r As Reflector";
_r = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 3489;BA.debugLine="Api = r.GetStaticField(\"android.os.Build$VERS";
_api = (int)(BA.ObjectToNumber(_r.GetStaticField("android.os.Build$VERSION","SDK_INT")));
 //BA.debugLineNum = 3490;BA.debugLine="If Api < 21 Then MsgboxAsync(\"Stai utilizzand";
if (true) break;

case 68:
//if
this.state = 73;
if (_api<21) { 
this.state = 70;
;}if (true) break;

case 70:
//C
this.state = 73;
anywheresoftware.b4a.keywords.Common.MsgboxAsync(BA.ObjectToCharSequence("Stai utilizzando l'App su una versione di Android ormai obsoleta."+anywheresoftware.b4a.keywords.Common.CRLF+"L'App è ottimizzata per le versioni Android superiori o uguali a 5.0 , alcuni effetti grafici e funzioni potrebbero quindi non essere ottimizzati per il tuo dispositivo."),BA.ObjectToCharSequence("Funzionalità limitate"),processBA);
if (true) break;

case 73:
//C
this.state = 74;
;
 //BA.debugLineNum = 3492;BA.debugLine="NavDrawer.OpenDrawer";
parent.mostCurrent._navdrawer.OpenDrawer();
 //BA.debugLineNum = 3493;BA.debugLine="snackshow(\"Benvenuto in CantoneAPP!\", True)";
_snackshow("Benvenuto in CantoneAPP!",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3494;BA.debugLine="primavolta = False";
parent._primavolta = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 3495;BA.debugLine="Codici.ReleaseOrientation";
parent.mostCurrent._codici._releaseorientation /*String*/ (mostCurrent.activityBA);
 if (true) break;

case 74:
//C
this.state = 77;
;
 if (true) break;

case 76:
//C
this.state = 77;
this.catchState = 0;
 //BA.debugLineNum = 3498;BA.debugLine="Log(\"C'è stato un errore durante il salvataggi";
anywheresoftware.b4a.keywords.Common.LogImpl("47012437","C'è stato un errore durante il salvataggio delle informazioni di PanelNothing o altro!",0);
 //BA.debugLineNum = 3499;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("47012438",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 if (true) break;
if (true) break;

case 77:
//C
this.state = 80;
this.catchState = 0;
;
 if (true) break;

case 79:
//C
this.state = 80;
 //BA.debugLineNum = 3502;BA.debugLine="UpdateMenuIcons";
_updatemenuicons();
 //BA.debugLineNum = 3503;BA.debugLine="recentview = \"home\"";
parent.mostCurrent._recentview = "home";
 if (true) break;

case 80:
//C
this.state = 81;
;
 //BA.debugLineNum = 3506;BA.debugLine="DSBottomNavigationView1.Visible = True";
parent.mostCurrent._dsbottomnavigationview1.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3507;BA.debugLine="If mode = \"classic\" Then";
if (true) break;

case 81:
//if
this.state = 84;
if ((parent.mostCurrent._mode).equals("classic")) { 
this.state = 83;
}if (true) break;

case 83:
//C
this.state = 84;
 //BA.debugLineNum = 3508;BA.debugLine="NavDrawer.SetLockMode(NavDrawer.GRAVITY_START,";
parent.mostCurrent._navdrawer.SetLockMode(parent.mostCurrent._navdrawer.GRAVITY_START,parent.mostCurrent._navdrawer.LOCK_MODE_UNLOCKED);
 if (true) break;

case 84:
//C
this.state = 85;
;
 if (true) break;
;
 //BA.debugLineNum = 3512;BA.debugLine="If Show = True Then";

case 85:
//if
this.state = 88;
if (_show==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 87;
}if (true) break;

case 87:
//C
this.state = 88;
 //BA.debugLineNum = 3513;BA.debugLine="hei.Visible = False";
_hei.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 3514;BA.debugLine="PanelNothing.Visible = Show";
parent.mostCurrent._panelnothing.setVisible(_show);
 if (true) break;

case 88:
//C
this.state = 89;
;
 //BA.debugLineNum = 3516;BA.debugLine="hei.SetVisibleAnimated(200, Show)";
_hei.SetVisibleAnimated((int) (200),_show);
 //BA.debugLineNum = 3517;BA.debugLine="Wait For (CallSub3(Starter, \"Sleepy\", 200, Me)) C";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"Sleepy",(Object)(200),main.getObject()));
this.state = 95;
return;
case 95:
//C
this.state = 89;
;
 //BA.debugLineNum = 3518;BA.debugLine="PanelNothing.SetVisibleAnimated(150, Show)";
parent.mostCurrent._panelnothing.SetVisibleAnimated((int) (150),_show);
 //BA.debugLineNum = 3519;BA.debugLine="Wait For (CallSub3(Starter, \"Sleepy\", 150, Me)) C";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"Sleepy",(Object)(150),main.getObject()));
this.state = 96;
return;
case 96:
//C
this.state = 89;
;
 //BA.debugLineNum = 3520;BA.debugLine="If Show = False Then PanelNothing.SendToBack";
if (true) break;

case 89:
//if
this.state = 94;
if (_show==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 91;
;}if (true) break;

case 91:
//C
this.state = 94;
parent.mostCurrent._panelnothing.SendToBack();
if (true) break;

case 94:
//C
this.state = -1;
;
 //BA.debugLineNum = 3522;BA.debugLine="LoadSet = False";
parent._loadset = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 3523;BA.debugLine="End Sub";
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
public static String  _panelweb_click() throws Exception{
int _index = 0;
anywheresoftware.b4a.phone.Phone.PhoneIntents _p = null;
anywheresoftware.b4a.objects.ButtonWrapper _boh = null;
anywheresoftware.b4a.objects.collections.List _tempy = null;
 //BA.debugLineNum = 2759;BA.debugLine="Sub PanelWeb_Click";
 //BA.debugLineNum = 2760;BA.debugLine="Try";
try { //BA.debugLineNum = 2761;BA.debugLine="Try";
try { //BA.debugLineNum = 2762;BA.debugLine="Dim index As Int = LinkScroll.GetItemFromView(S";
_index = mostCurrent._linkscroll._getitemfromview((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA))));
 } 
       catch (Exception e5) {
			processBA.setLastException(e5); //BA.debugLineNum = 2764;BA.debugLine="Log(\"Index errato (PanelWeb_Click)\")";
anywheresoftware.b4a.keywords.Common.LogImpl("45636101","Index errato (PanelWeb_Click)",0);
 };
 //BA.debugLineNum = 2766;BA.debugLine="Dim p As PhoneIntents";
_p = new anywheresoftware.b4a.phone.Phone.PhoneIntents();
 //BA.debugLineNum = 2767;BA.debugLine="Try";
try { //BA.debugLineNum = 2768;BA.debugLine="Dim boh As Button = Sender";
_boh = new anywheresoftware.b4a.objects.ButtonWrapper();
_boh.setObject((android.widget.Button)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA)));
 } 
       catch (Exception e11) {
			processBA.setLastException(e11); //BA.debugLineNum = 2770;BA.debugLine="Dim boh As Button";
_boh = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 2771;BA.debugLine="boh.Initialize(\"boh\")";
_boh.Initialize(mostCurrent.activityBA,"boh");
 //BA.debugLineNum = 2772;BA.debugLine="boh.Tag = \"label\"";
_boh.setTag((Object)("label"));
 };
 //BA.debugLineNum = 2775;BA.debugLine="If boh.Tag = \"Instagram\" Then";
if ((_boh.getTag()).equals((Object)("Instagram"))) { 
 //BA.debugLineNum = 2776;BA.debugLine="StartActivity(p.OpenBrowser(\"https://www.instag";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_p.OpenBrowser("https://www.instagram.com/lucatarty/")));
 }else if((_boh.getTag()).equals((Object)("Telegram"))) { 
 //BA.debugLineNum = 2778;BA.debugLine="StartActivity(p.OpenBrowser(\"https://t.me/Luke3";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_p.OpenBrowser("https://t.me/Luke3012")));
 }else if((_boh.getTag()).equals((Object)("label"))) { 
 //BA.debugLineNum = 2780;BA.debugLine="Log(\"Utente ha Cliccato Label Per Collegamento";
anywheresoftware.b4a.keywords.Common.LogImpl("45636117","Utente ha Cliccato Label Per Collegamento Esterno",0);
 //BA.debugLineNum = 2781;BA.debugLine="Dim tempy As List = Regex.Split(\"\\|\", LinkList.";
_tempy = new anywheresoftware.b4a.objects.collections.List();
_tempy = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(mostCurrent._linklist.Get(_index))));
 //BA.debugLineNum = 2782;BA.debugLine="StartActivity(p.OpenBrowser(tempy.Get(2)))";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_p.OpenBrowser(BA.ObjectToString(_tempy.Get((int) (2))))));
 }else {
 //BA.debugLineNum = 2784;BA.debugLine="Log(\"Utente ha Cliccato Bottone Per Collegament";
anywheresoftware.b4a.keywords.Common.LogImpl("45636121","Utente ha Cliccato Bottone Per Collegamento Esterno",0);
 //BA.debugLineNum = 2785;BA.debugLine="Dim tempy As List = Regex.Split(\"\\|\", LinkList.";
_tempy = new anywheresoftware.b4a.objects.collections.List();
_tempy = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(mostCurrent._linklist.Get(_index))));
 //BA.debugLineNum = 2786;BA.debugLine="StartActivity(p.OpenBrowser(tempy.Get(2)))";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_p.OpenBrowser(BA.ObjectToString(_tempy.Get((int) (2))))));
 };
 } 
       catch (Exception e29) {
			processBA.setLastException(e29); //BA.debugLineNum = 2789;BA.debugLine="snackshow(\"Si è verificato un errore durante il";
_snackshow("Si è verificato un errore durante il Caricamento del Sito",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 2790;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("45636127",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 };
 //BA.debugLineNum = 2792;BA.debugLine="End Sub";
return "";
}
public static void  _parsing_testo(String _testo_completo,int _numero_circolari) throws Exception{
ResumableSub_parsing_testo rsub = new ResumableSub_parsing_testo(null,_testo_completo,_numero_circolari);
rsub.resume(processBA, null);
}
public static class ResumableSub_parsing_testo extends BA.ResumableSub {
public ResumableSub_parsing_testo(cantone.appmobile.main parent,String _testo_completo,int _numero_circolari) {
this.parent = parent;
this._testo_completo = _testo_completo;
this._numero_circolari = _numero_circolari;
}
cantone.appmobile.main parent;
String _testo_completo;
int _numero_circolari;
boolean _notizie = false;
boolean _wrotenotice = false;
int _numeroarticoli = 0;
int _aggiunti = 0;
int _numero = 0;
anywheresoftware.b4a.objects.collections.List _titolo = null;
anywheresoftware.b4a.objects.collections.List _titolo2 = null;
String _temptit = "";
anywheresoftware.b4a.objects.collections.List _data1 = null;
anywheresoftware.b4a.objects.collections.List _data2 = null;
anywheresoftware.b4a.objects.collections.List _link1 = null;
anywheresoftware.b4a.objects.collections.List _link2 = null;
anywheresoftware.b4a.objects.collections.List _description1 = null;
anywheresoftware.b4a.objects.collections.List _description2 = null;
String _linko = "";
anywheresoftware.b4a.objects.streams.File.TextWriterWrapper _textwriter1 = null;
anywheresoftware.b4a.objects.collections.List _listtemp = null;
cantone.appmobile.starter._animationdata _ad = null;
int step15;
int limit15;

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
 //BA.debugLineNum = 1548;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 247;
this.catchState = 246;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 4;
this.catchState = 246;
 //BA.debugLineNum = 1549;BA.debugLine="Dim notizie As Boolean";
_notizie = false;
 //BA.debugLineNum = 1550;BA.debugLine="Dim wrotenotice As Boolean = False";
_wrotenotice = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1551;BA.debugLine="If ScegliElementi.Menu.GetItem(numeroselezionato";
if (true) break;

case 4:
//if
this.state = 9;
if ((parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()).equals("Notizie")) { 
this.state = 6;
;}if (true) break;

case 6:
//C
this.state = 9;
_notizie = anywheresoftware.b4a.keywords.Common.True;
if (true) break;

case 9:
//C
this.state = 10;
;
 //BA.debugLineNum = 1553;BA.debugLine="If indirizzi.IsInitialized = False Then";
if (true) break;

case 10:
//if
this.state = 13;
if (parent.mostCurrent._indirizzi.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 12;
}if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 1554;BA.debugLine="indirizzi.Initialize";
parent.mostCurrent._indirizzi.Initialize();
 if (true) break;
;
 //BA.debugLineNum = 1556;BA.debugLine="If ScegliElementi.Menu.GetItem(numeroselezionato";

case 13:
//if
this.state = 16;
if ((parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()).equals("Circolari")) { 
this.state = 15;
}if (true) break;

case 15:
//C
this.state = 16;
 //BA.debugLineNum = 1557;BA.debugLine="RecentCirc.Clear";
parent.mostCurrent._recentcirc.Clear();
 //BA.debugLineNum = 1558;BA.debugLine="File.Delete(File.DirInternal,\"recentcircs\")";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"recentcircs");
 if (true) break;

case 16:
//C
this.state = 17;
;
 //BA.debugLineNum = 1561;BA.debugLine="Dim numeroarticoli As Int = numeroarticoliperpag";
_numeroarticoli = (int) (parent._numeroarticoliperpage+1);
 //BA.debugLineNum = 1562;BA.debugLine="Log(\"Numero Articoli: \" & numeroarticoliperpage";
anywheresoftware.b4a.keywords.Common.LogImpl("42883599","Numero Articoli: "+BA.NumberToString(parent._numeroarticoliperpage)+anywheresoftware.b4a.keywords.Common.CRLF+"Numero Articoli dopo Caricamento (Ipotetico): "+BA.NumberToString((parent.mostCurrent._indirizzi.getSize()+parent._numeroarticoliperpage)),0);
 //BA.debugLineNum = 1564;BA.debugLine="Dim aggiunti As Int = 0";
_aggiunti = (int) (0);
 //BA.debugLineNum = 1566;BA.debugLine="For numero = 1 To numero_circolari";
if (true) break;

case 17:
//for
this.state = 88;
step15 = 1;
limit15 = _numero_circolari;
_numero = (int) (1) ;
this.state = 248;
if (true) break;

case 248:
//C
this.state = 88;
if ((step15 > 0 && _numero <= limit15) || (step15 < 0 && _numero >= limit15)) this.state = 19;
if (true) break;

case 249:
//C
this.state = 248;
_numero = ((int)(0 + _numero + step15)) ;
if (true) break;

case 19:
//C
this.state = 20;
 //BA.debugLineNum = 1567;BA.debugLine="Try";
if (true) break;

case 20:
//try
this.state = 87;
this.catchState = 86;
this.state = 22;
if (true) break;

case 22:
//C
this.state = 23;
this.catchState = 86;
 //BA.debugLineNum = 1568;BA.debugLine="Dim titolo As List = Regex.Split(\"<title>\", te";
_titolo = new anywheresoftware.b4a.objects.collections.List();
_titolo = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<title>",_testo_completo));
 //BA.debugLineNum = 1569;BA.debugLine="Dim titolo2 As List = Regex.Split(\"</title>\",";
_titolo2 = new anywheresoftware.b4a.objects.collections.List();
_titolo2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</title>",BA.ObjectToString(_titolo.Get((int) (_numero+1)))));
 //BA.debugLineNum = 1570;BA.debugLine="Dim temptit As String = titolo2.Get(0)";
_temptit = BA.ObjectToString(_titolo2.Get((int) (0)));
 //BA.debugLineNum = 1571;BA.debugLine="temptit = Codici.RimuoviACapo(temptit.Replace(";
_temptit = parent.mostCurrent._codici._rimuoviacapo /*String*/ (mostCurrent.activityBA,_temptit.replace("&quot;","\""));
 //BA.debugLineNum = 1572;BA.debugLine="Dim data1 As List = Regex.Split(\"<pubDate>\", t";
_data1 = new anywheresoftware.b4a.objects.collections.List();
_data1 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<pubDate>",_testo_completo));
 //BA.debugLineNum = 1573;BA.debugLine="Dim data2 As List = Regex.Split(\"\\+\", data1.ge";
_data2 = new anywheresoftware.b4a.objects.collections.List();
_data2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\+",BA.ObjectToString(_data1.Get(_numero))));
 //BA.debugLineNum = 1574;BA.debugLine="Dim link1 As List = Regex.Split(\"<link>\", test";
_link1 = new anywheresoftware.b4a.objects.collections.List();
_link1 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<link>",_testo_completo));
 //BA.debugLineNum = 1575;BA.debugLine="Dim link2 As List = Regex.Split(\"</link>\", lin";
_link2 = new anywheresoftware.b4a.objects.collections.List();
_link2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</link>",BA.ObjectToString(_link1.Get((int) (_numero+1)))));
 //BA.debugLineNum = 1576;BA.debugLine="Dim description1 As List = Regex.Split(\"<descr";
_description1 = new anywheresoftware.b4a.objects.collections.List();
_description1 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<description>",_testo_completo));
 //BA.debugLineNum = 1577;BA.debugLine="Dim description2 As List = Regex.Split(\"</desc";
_description2 = new anywheresoftware.b4a.objects.collections.List();
_description2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</description>",BA.ObjectToString(_description1.Get((int) (_numero+1)))));
 //BA.debugLineNum = 1579;BA.debugLine="Try";
if (true) break;

case 23:
//try
this.state = 68;
this.catchState = 67;
this.state = 25;
if (true) break;

case 25:
//C
this.state = 26;
this.catchState = 67;
 //BA.debugLineNum = 1580;BA.debugLine="Dim linko As String = link2.Get(0)";
_linko = BA.ObjectToString(_link2.Get((int) (0)));
 //BA.debugLineNum = 1581;BA.debugLine="If (linko.Contains(\"/circolari/\") Or linko.Co";
if (true) break;

case 26:
//if
this.state = 29;
if ((_linko.contains("/circolari/") || _linko.contains("/avvisi/")) && _notizie) { 
this.state = 28;
}if (true) break;

case 28:
//C
this.state = 29;
 //BA.debugLineNum = 1582;BA.debugLine="Continue";
this.state = 249;
if (true) break;;
 if (true) break;

case 29:
//C
this.state = 30;
;
 //BA.debugLineNum = 1584;BA.debugLine="indirizzi.add(Codici.RimuoviACapo(link2.Get(0";
parent.mostCurrent._indirizzi.Add((Object)(parent.mostCurrent._codici._rimuoviacapo /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_link2.Get((int) (0)))+"|"+_temptit+"|"+parent.mostCurrent._codici._traducidatarss /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_data2.Get((int) (0))))+"|"+parent.mostCurrent._codici._rimuoviacapo /*String*/ (mostCurrent.activityBA,parent.mostCurrent._codici._ottienidescrizione /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_description2.Get((int) (0))))))));
 //BA.debugLineNum = 1585;BA.debugLine="aggiunti = aggiunti + 1";
_aggiunti = (int) (_aggiunti+1);
 //BA.debugLineNum = 1587;BA.debugLine="If page = 0 Then";
if (true) break;

case 30:
//if
this.state = 65;
if (parent._page==0) { 
this.state = 32;
}if (true) break;

case 32:
//C
this.state = 33;
 //BA.debugLineNum = 1588;BA.debugLine="If ScegliElementi.Menu.GetItem(numeroselezio";
if (true) break;

case 33:
//if
this.state = 64;
if ((parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()).equals("Circolari") && _numero<4) { 
this.state = 35;
}else if((parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()).equals("Avvisi") && _numero==1) { 
this.state = 43;
}else if((parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()).equals("Notizie") && _wrotenotice==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 57;
}if (true) break;

case 35:
//C
this.state = 36;
 //BA.debugLineNum = 1590;BA.debugLine="Try";
if (true) break;

case 36:
//try
this.state = 41;
this.catchState = 40;
this.state = 38;
if (true) break;

case 38:
//C
this.state = 41;
this.catchState = 40;
 //BA.debugLineNum = 1591;BA.debugLine="RecentCirc.Add(temptit)";
parent.mostCurrent._recentcirc.Add((Object)(_temptit));
 //BA.debugLineNum = 1592;BA.debugLine="Dim TextWriter1 As TextWriter";
_textwriter1 = new anywheresoftware.b4a.objects.streams.File.TextWriterWrapper();
 //BA.debugLineNum = 1593;BA.debugLine="TextWriter1.Initialize(File.OpenOutput(Fil";
_textwriter1.Initialize((java.io.OutputStream)(anywheresoftware.b4a.keywords.Common.File.OpenOutput(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"recentcircs",anywheresoftware.b4a.keywords.Common.True).getObject()));
 //BA.debugLineNum = 1594;BA.debugLine="TextWriter1.WriteLine(temptit)";
_textwriter1.WriteLine(_temptit);
 //BA.debugLineNum = 1595;BA.debugLine="TextWriter1.Close";
_textwriter1.Close();
 if (true) break;

case 40:
//C
this.state = 41;
this.catchState = 67;
 //BA.debugLineNum = 1597;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42883634",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 1598;BA.debugLine="Log(\"Errore Scrittura Circolare Recente Nu";
anywheresoftware.b4a.keywords.Common.LogImpl("42883635","Errore Scrittura Circolare Recente Numero "+BA.NumberToString(_numero),0);
 if (true) break;
if (true) break;

case 41:
//C
this.state = 64;
this.catchState = 67;
;
 if (true) break;

case 43:
//C
this.state = 44;
 //BA.debugLineNum = 1602;BA.debugLine="Try";
if (true) break;

case 44:
//try
this.state = 55;
this.catchState = 54;
this.state = 46;
if (true) break;

case 46:
//C
this.state = 47;
this.catchState = 54;
 //BA.debugLineNum = 1603;BA.debugLine="Dim listtemp As List";
_listtemp = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 1604;BA.debugLine="If listtemp.IsInitialized = False Then lis";
if (true) break;

case 47:
//if
this.state = 52;
if (_listtemp.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 49;
;}if (true) break;

case 49:
//C
this.state = 52;
_listtemp.Initialize();
if (true) break;

case 52:
//C
this.state = 55;
;
 //BA.debugLineNum = 1605;BA.debugLine="listtemp.AddAll(Array As String(temptit, C";
_listtemp.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{_temptit,parent.mostCurrent._codici._traducidatarss /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_data2.Get((int) (0)))),parent.mostCurrent._codici._rimuoviacapo /*String*/ (mostCurrent.activityBA,parent.mostCurrent._codici._ottienidescrizione /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_description2.Get((int) (0))))),parent.mostCurrent._codici._ottieniimmagine /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_description2.Get((int) (0))))}));
 //BA.debugLineNum = 1606;BA.debugLine="File.WriteList(File.DirInternal, \"ultimoav";
anywheresoftware.b4a.keywords.Common.File.WriteList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"ultimoavviso",_listtemp);
 //BA.debugLineNum = 1607;BA.debugLine="listtemp.clear";
_listtemp.Clear();
 if (true) break;

case 54:
//C
this.state = 55;
this.catchState = 67;
 //BA.debugLineNum = 1609;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42883646",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 1610;BA.debugLine="Log(\"Errore Scrittura Ultimo Avviso Carica";
anywheresoftware.b4a.keywords.Common.LogImpl("42883647","Errore Scrittura Ultimo Avviso Caricato",0);
 if (true) break;
if (true) break;

case 55:
//C
this.state = 64;
this.catchState = 67;
;
 if (true) break;

case 57:
//C
this.state = 58;
 //BA.debugLineNum = 1614;BA.debugLine="Try";
if (true) break;

case 58:
//try
this.state = 63;
this.catchState = 62;
this.state = 60;
if (true) break;

case 60:
//C
this.state = 63;
this.catchState = 62;
 //BA.debugLineNum = 1615;BA.debugLine="File.WriteString(File.DirInternal, \"Recent";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"RecentNotice",BA.ObjectToString(parent.mostCurrent._indirizzi.Get((int) (0))));
 //BA.debugLineNum = 1616;BA.debugLine="wrotenotice = True";
_wrotenotice = anywheresoftware.b4a.keywords.Common.True;
 if (true) break;

case 62:
//C
this.state = 63;
this.catchState = 67;
 //BA.debugLineNum = 1618;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42883655",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 1619;BA.debugLine="Log(\"Errore Scrittura Ultima Notizia Caric";
anywheresoftware.b4a.keywords.Common.LogImpl("42883656","Errore Scrittura Ultima Notizia Caricata",0);
 if (true) break;
if (true) break;

case 63:
//C
this.state = 64;
this.catchState = 67;
;
 if (true) break;

case 64:
//C
this.state = 65;
;
 if (true) break;

case 65:
//C
this.state = 68;
;
 if (true) break;

case 67:
//C
this.state = 68;
this.catchState = 86;
 //BA.debugLineNum = 1624;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42883661",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 1627;BA.debugLine="If indirizzi.Size < numeroarticoli Then";

case 68:
//if
this.state = 73;
this.catchState = 86;
if (parent.mostCurrent._indirizzi.getSize()<_numeroarticoli) { 
this.state = 70;
}else {
this.state = 72;
}if (true) break;

case 70:
//C
this.state = 73;
 //BA.debugLineNum = 1628;BA.debugLine="selected = numero - 1";
parent._selected = (int) (_numero-1);
 if (true) break;

case 72:
//C
this.state = 73;
 //BA.debugLineNum = 1630;BA.debugLine="selected = indirizzi.Size - 1";
parent._selected = (int) (parent.mostCurrent._indirizzi.getSize()-1);
 if (true) break;
;
 //BA.debugLineNum = 1632;BA.debugLine="If notizie Then selected = indirizzi.size - 1";

case 73:
//if
this.state = 78;
if (_notizie) { 
this.state = 75;
;}if (true) break;

case 75:
//C
this.state = 78;
parent._selected = (int) (parent.mostCurrent._indirizzi.getSize()-1);
if (true) break;

case 78:
//C
this.state = 79;
;
 //BA.debugLineNum = 1634;BA.debugLine="If ScegliElementi.Menu.GetItem(numeroseleziona";
if (true) break;

case 79:
//if
this.state = 84;
if ((parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()).equals("Avvisi")) { 
this.state = 81;
}else {
this.state = 83;
}if (true) break;

case 81:
//C
this.state = 84;
 //BA.debugLineNum = 1635;BA.debugLine="CLV1.Add(CreateAvviso(CLV1.AsView.Width, temp";
parent.mostCurrent._clv1._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_createavviso(parent.mostCurrent._clv1._asview().getWidth(),_temptit,parent.mostCurrent._codici._traducidatarss /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_data2.Get((int) (0)))),parent.mostCurrent._codici._ottienidescrizione /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_description2.Get((int) (0)))),parent.mostCurrent._codici._ottieniimmagine /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_description2.Get((int) (0))))).getObject())),(Object)(""));
 if (true) break;

case 83:
//C
this.state = 84;
 //BA.debugLineNum = 1637;BA.debugLine="CLV1.Add(CreateItem(CLV1.AsView.Width, tempti";
parent.mostCurrent._clv1._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_createitem(parent.mostCurrent._clv1._asview().getWidth(),_temptit,parent.mostCurrent._codici._traducidatarss /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_data2.Get((int) (0)))),parent.mostCurrent._codici._rimuoviacapo /*String*/ (mostCurrent.activityBA,parent.mostCurrent._codici._ottienidescrizione /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_description2.Get((int) (0)))))).getObject())),(Object)(""));
 if (true) break;

case 84:
//C
this.state = 87;
;
 if (true) break;

case 86:
//C
this.state = 87;
this.catchState = 246;
 if (true) break;
if (true) break;

case 87:
//C
this.state = 249;
this.catchState = 246;
;
 if (true) break;
if (true) break;

case 88:
//C
this.state = 89;
;
 //BA.debugLineNum = 1644;BA.debugLine="Log(\"Numero Articoli Caricati: \" & indirizzi.Siz";
anywheresoftware.b4a.keywords.Common.LogImpl("42883681","Numero Articoli Caricati: "+BA.NumberToString(parent.mostCurrent._indirizzi.getSize())+" | "+"Numero Articoli Mostrati: "+BA.NumberToString(parent.mostCurrent._clv1._getsize()),0);
 //BA.debugLineNum = 1646;BA.debugLine="If notizie Then";
if (true) break;

case 89:
//if
this.state = 151;
if (_notizie) { 
this.state = 91;
}if (true) break;

case 91:
//C
this.state = 92;
 //BA.debugLineNum = 1647;BA.debugLine="If pagenotizia = 0 Then";
if (true) break;

case 92:
//if
this.state = 95;
if (parent._pagenotizia==0) { 
this.state = 94;
}if (true) break;

case 94:
//C
this.state = 95;
 //BA.debugLineNum = 1648;BA.debugLine="pagenotizia = numeroarticoliperpage";
parent._pagenotizia = parent._numeroarticoliperpage;
 //BA.debugLineNum = 1649;BA.debugLine="scrollaa = -1";
parent._scrollaa = (int) (-1);
 if (true) break;
;
 //BA.debugLineNum = 1652;BA.debugLine="If indirizzi.Size <= pagenotizia And finecircol";

case 95:
//if
this.state = 150;
if (parent.mostCurrent._indirizzi.getSize()<=parent._pagenotizia && parent._finecircolari==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 97;
}else {
this.state = 133;
}if (true) break;

case 97:
//C
this.state = 98;
 //BA.debugLineNum = 1653;BA.debugLine="If indirizzi.Size = 0 And page = (numeroartico";
if (true) break;

case 98:
//if
this.state = 125;
if (parent.mostCurrent._indirizzi.getSize()==0 && parent._page==(parent._numeroarticoliperpage*6)) { 
this.state = 100;
}if (true) break;

case 100:
//C
this.state = 101;
 //BA.debugLineNum = 1654;BA.debugLine="dlgdismiss";
_dlgdismiss();
 //BA.debugLineNum = 1655;BA.debugLine="snackshow(\"Errore Caricamento Notizie, riprov";
_snackshow("Errore Caricamento Notizie, riprova più tardi!",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1656;BA.debugLine="pagenotizia = 0";
parent._pagenotizia = (int) (0);
 //BA.debugLineNum = 1657;BA.debugLine="page = 0";
parent._page = (int) (0);
 //BA.debugLineNum = 1658;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"fir";
if (true) break;

case 101:
//if
this.state = 124;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","firsttime")).equals("true") || parent._reloadinfos) { 
this.state = 103;
}else {
this.state = 123;
}if (true) break;

case 103:
//C
this.state = 104;
 //BA.debugLineNum = 1659;BA.debugLine="dlgdismiss";
_dlgdismiss();
 //BA.debugLineNum = 1660;BA.debugLine="If reloadinfos Then";
if (true) break;

case 104:
//if
this.state = 109;
if (parent._reloadinfos) { 
this.state = 106;
}else {
this.state = 108;
}if (true) break;

case 106:
//C
this.state = 109;
 //BA.debugLineNum = 1661;BA.debugLine="lblPullToRefreshHome.Text = \"Ricarico le In";
parent.mostCurrent._lblpulltorefreshhome.setText(BA.ObjectToCharSequence("Ricarico le Informazioni ..."+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf254)))));
 if (true) break;

case 108:
//C
this.state = 109;
 //BA.debugLineNum = 1663;BA.debugLine="Codici.DeleteCustomSettings(\"settings\", \"fi";
parent.mostCurrent._codici._deletecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","firsttime");
 //BA.debugLineNum = 1664;BA.debugLine="primavolta = True";
parent._primavolta = anywheresoftware.b4a.keywords.Common.True;
 if (true) break;

case 109:
//C
this.state = 110;
;
 //BA.debugLineNum = 1666;BA.debugLine="numeroselezionato = 2";
parent._numeroselezionato = (int) (2);
 //BA.debugLineNum = 1667;BA.debugLine="DSBottomNavigationView1.CheckedItem = 1";
parent.mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (1));
 //BA.debugLineNum = 1668;BA.debugLine="If reloadinfos = False Then PanelNothing_Sho";
if (true) break;

case 110:
//if
this.state = 115;
if (parent._reloadinfos==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 112;
;}if (true) break;

case 112:
//C
this.state = 115;
_panelnothing_showhide(anywheresoftware.b4a.keywords.Common.True,"");
if (true) break;

case 115:
//C
this.state = 116;
;
 //BA.debugLineNum = 1669;BA.debugLine="If reloadinfos Then SwipeHomeOK";
if (true) break;

case 116:
//if
this.state = 121;
if (parent._reloadinfos) { 
this.state = 118;
;}if (true) break;

case 118:
//C
this.state = 121;
_swipehomeok();
if (true) break;

case 121:
//C
this.state = 124;
;
 if (true) break;

case 123:
//C
this.state = 124;
 //BA.debugLineNum = 1671;BA.debugLine="DSBottomNavigationView1.CheckedItem = 1";
parent.mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (1));
 if (true) break;

case 124:
//C
this.state = 125;
;
 //BA.debugLineNum = 1674;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 125:
//C
this.state = 126;
;
 //BA.debugLineNum = 1676;BA.debugLine="page = page + numeroarticoliperpage";
parent._page = (int) (parent._page+parent._numeroarticoliperpage);
 //BA.debugLineNum = 1677;BA.debugLine="If scrollaa = 0 And pagenotizia > numeroartico";
if (true) break;

case 126:
//if
this.state = 131;
if (parent._scrollaa==0 && parent._pagenotizia>parent._numeroarticoliperpage) { 
this.state = 128;
;}if (true) break;

case 128:
//C
this.state = 131;
parent._scrollaa = (int) (parent.mostCurrent._clv1._getsize()-_aggiunti);
if (true) break;

case 131:
//C
this.state = 150;
;
 //BA.debugLineNum = 1678;BA.debugLine="get_elenco_circolari(True, numeroarticoliperpa";
_get_elenco_circolari(anywheresoftware.b4a.keywords.Common.True,parent._numeroarticoliperpage,anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1679;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 133:
//C
this.state = 134;
 //BA.debugLineNum = 1681;BA.debugLine="Log(\"Caricamento Notizie terminato! Valore ind";
anywheresoftware.b4a.keywords.Common.LogImpl("42883718","Caricamento Notizie terminato! Valore indirizzi.Size="+BA.NumberToString(parent.mostCurrent._indirizzi.getSize())+" Valore pagenotizia(prima)="+BA.NumberToString(parent._pagenotizia)+" Valore pagenotizia(dopo)="+BA.NumberToString((parent._pagenotizia+parent._numeroarticoliperpage)),0);
 //BA.debugLineNum = 1682;BA.debugLine="If reloadmode Then";
if (true) break;

case 134:
//if
this.state = 137;
if (parent._reloadmode) { 
this.state = 136;
}if (true) break;

case 136:
//C
this.state = 137;
 //BA.debugLineNum = 1683;BA.debugLine="Swipe.RefreshCompleted";
parent.mostCurrent._swipe._refreshcompleted /*String*/ ();
 //BA.debugLineNum = 1684;BA.debugLine="ProgressBar1.Visible = False";
parent.mostCurrent._progressbar1.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1685;BA.debugLine="reloadmode = False";
parent._reloadmode = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1686;BA.debugLine="lblPullToRefresh.Text = \"Ricarica \" & ScegliE";
parent.mostCurrent._lblpulltorefresh.setText(BA.ObjectToCharSequence("Ricarica "+parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()));
 if (true) break;

case 137:
//C
this.state = 138;
;
 //BA.debugLineNum = 1689;BA.debugLine="pagenotizia = pagenotizia + numeroarticoliperp";
parent._pagenotizia = (int) (parent._pagenotizia+parent._numeroarticoliperpage);
 //BA.debugLineNum = 1690;BA.debugLine="If (pagenotizia - indirizzi.Size) < numeroarti";
if (true) break;

case 138:
//if
this.state = 143;
if ((parent._pagenotizia-parent.mostCurrent._indirizzi.getSize())<parent._numeroarticoliperpage) { 
this.state = 140;
;}if (true) break;

case 140:
//C
this.state = 143;
parent._pagenotizia = (int) (parent.mostCurrent._indirizzi.getSize()+parent._numeroarticoliperpage);
if (true) break;

case 143:
//C
this.state = 144;
;
 //BA.debugLineNum = 1691;BA.debugLine="If scrollaa = 0 And pagenotizia > numeroartico";
if (true) break;

case 144:
//if
this.state = 149;
if (parent._scrollaa==0 && parent._pagenotizia>parent._numeroarticoliperpage) { 
this.state = 146;
;}if (true) break;

case 146:
//C
this.state = 149;
parent._scrollaa = (int) (parent.mostCurrent._clv1._getsize()-_aggiunti);
if (true) break;

case 149:
//C
this.state = 150;
;
 if (true) break;

case 150:
//C
this.state = 151;
;
 if (true) break;
;
 //BA.debugLineNum = 1695;BA.debugLine="If reloadinfos = False Then dlgdismiss";

case 151:
//if
this.state = 156;
if (parent._reloadinfos==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 153;
;}if (true) break;

case 153:
//C
this.state = 156;
_dlgdismiss();
if (true) break;

case 156:
//C
this.state = 157;
;
 //BA.debugLineNum = 1698;BA.debugLine="If got = False Then";
if (true) break;

case 157:
//if
this.state = 166;
if (parent._got==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 159;
}if (true) break;

case 159:
//C
this.state = 160;
 //BA.debugLineNum = 1699;BA.debugLine="got = True";
parent._got = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 1700;BA.debugLine="Try";
if (true) break;

case 160:
//try
this.state = 165;
this.catchState = 164;
this.state = 162;
if (true) break;

case 162:
//C
this.state = 165;
this.catchState = 164;
 //BA.debugLineNum = 1701;BA.debugLine="Ricerca(latestsearchrem)";
_ricerca(parent.mostCurrent._latestsearchrem);
 if (true) break;

case 164:
//C
this.state = 165;
this.catchState = 246;
 //BA.debugLineNum = 1703;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42883740",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 1704;BA.debugLine="Log(\"Errore durante il richiamo della Sub Rice";
anywheresoftware.b4a.keywords.Common.LogImpl("42883741","Errore durante il richiamo della Sub Ricerca",0);
 if (true) break;
if (true) break;

case 165:
//C
this.state = 166;
this.catchState = 246;
;
 if (true) break;
;
 //BA.debugLineNum = 1709;BA.debugLine="If recentview = \"school\" Then";

case 166:
//if
this.state = 197;
if ((parent.mostCurrent._recentview).equals("school")) { 
this.state = 168;
}if (true) break;

case 168:
//C
this.state = 169;
 //BA.debugLineNum = 1710;BA.debugLine="If CLV1.Size > numeroarticoli Then";
if (true) break;

case 169:
//if
this.state = 196;
if (parent.mostCurrent._clv1._getsize()>_numeroarticoli) { 
this.state = 171;
}if (true) break;

case 171:
//C
this.state = 172;
 //BA.debugLineNum = 1711;BA.debugLine="Try";
if (true) break;

case 172:
//try
this.state = 195;
this.catchState = 194;
this.state = 174;
if (true) break;

case 174:
//C
this.state = 175;
this.catchState = 194;
 //BA.debugLineNum = 1713;BA.debugLine="If scrollaa = 0 And notizie = False Then scro";
if (true) break;

case 175:
//if
this.state = 180;
if (parent._scrollaa==0 && _notizie==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 177;
;}if (true) break;

case 177:
//C
this.state = 180;
parent._scrollaa = (int) (parent.mostCurrent._clv1._getsize()-_aggiunti);
if (true) break;

case 180:
//C
this.state = 181;
;
 //BA.debugLineNum = 1714;BA.debugLine="If pagenotizia = numeroarticoliperpage Then s";
if (true) break;

case 181:
//if
this.state = 186;
if (parent._pagenotizia==parent._numeroarticoliperpage) { 
this.state = 183;
;}if (true) break;

case 183:
//C
this.state = 186;
parent._scrollaa = (int) (-1);
if (true) break;

case 186:
//C
this.state = 187;
;
 //BA.debugLineNum = 1715;BA.debugLine="Log(\"Scrollo all'articolo: \" & scrollaa)";
anywheresoftware.b4a.keywords.Common.LogImpl("42883752","Scrollo all'articolo: "+BA.NumberToString(parent._scrollaa),0);
 //BA.debugLineNum = 1716;BA.debugLine="Sleep(1)";
anywheresoftware.b4a.keywords.Common.Sleep(mostCurrent.activityBA,this,(int) (1));
this.state = 250;
return;
case 250:
//C
this.state = 187;
;
 //BA.debugLineNum = 1717;BA.debugLine="If scrollaa > -1 Then CLV1.ScrollToItem(scrol";
if (true) break;

case 187:
//if
this.state = 192;
if (parent._scrollaa>-1) { 
this.state = 189;
;}if (true) break;

case 189:
//C
this.state = 192;
parent.mostCurrent._clv1._scrolltoitem(parent._scrollaa);
if (true) break;

case 192:
//C
this.state = 195;
;
 if (true) break;

case 194:
//C
this.state = 195;
this.catchState = 246;
 //BA.debugLineNum = 1719;BA.debugLine="Log(\"Errore durante lo Scrolling\")";
anywheresoftware.b4a.keywords.Common.LogImpl("42883756","Errore durante lo Scrolling",0);
 //BA.debugLineNum = 1720;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42883757",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 if (true) break;
if (true) break;

case 195:
//C
this.state = 196;
this.catchState = 246;
;
 if (true) break;

case 196:
//C
this.state = 197;
;
 if (true) break;

case 197:
//C
this.state = 198;
;
 //BA.debugLineNum = 1725;BA.debugLine="scrollaa = 0";
parent._scrollaa = (int) (0);
 //BA.debugLineNum = 1727;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"firstt";
if (true) break;

case 198:
//if
this.state = 235;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","firsttime")).equals("true") || parent._reloadinfos) { 
this.state = 200;
}if (true) break;

case 200:
//C
this.state = 201;
 //BA.debugLineNum = 1728;BA.debugLine="If numeroselezionato2 = 2 Then";
if (true) break;

case 201:
//if
this.state = 234;
if (parent._numeroselezionato2==2) { 
this.state = 203;
}else if(parent._numeroselezionato2==1) { 
this.state = 209;
}else if(parent._numeroselezionato2==3) { 
this.state = 215;
}if (true) break;

case 203:
//C
this.state = 204;
 //BA.debugLineNum = 1729;BA.debugLine="If reloadinfos Then";
if (true) break;

case 204:
//if
this.state = 207;
if (parent._reloadinfos) { 
this.state = 206;
}if (true) break;

case 206:
//C
this.state = 207;
 //BA.debugLineNum = 1730;BA.debugLine="lblPullToRefreshHome.Text = \"Ricarico le Info";
parent.mostCurrent._lblpulltorefreshhome.setText(BA.ObjectToCharSequence("Ricarico le Informazioni ..."+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf252)))));
 if (true) break;

case 207:
//C
this.state = 234;
;
 //BA.debugLineNum = 1732;BA.debugLine="selectitem(1)";
_selectitem((int) (1));
 //BA.debugLineNum = 1733;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 209:
//C
this.state = 210;
 //BA.debugLineNum = 1735;BA.debugLine="If reloadinfos Then";
if (true) break;

case 210:
//if
this.state = 213;
if (parent._reloadinfos) { 
this.state = 212;
}if (true) break;

case 212:
//C
this.state = 213;
 //BA.debugLineNum = 1736;BA.debugLine="lblPullToRefreshHome.Text = \"Ricarico le Info";
parent.mostCurrent._lblpulltorefreshhome.setText(BA.ObjectToCharSequence("Ricarico le Informazioni ..."+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf253)))));
 if (true) break;

case 213:
//C
this.state = 234;
;
 //BA.debugLineNum = 1738;BA.debugLine="selectitem(3)";
_selectitem((int) (3));
 //BA.debugLineNum = 1739;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 215:
//C
this.state = 216;
 //BA.debugLineNum = 1741;BA.debugLine="dlgdismiss";
_dlgdismiss();
 //BA.debugLineNum = 1742;BA.debugLine="If reloadinfos Then";
if (true) break;

case 216:
//if
this.state = 221;
if (parent._reloadinfos) { 
this.state = 218;
}else {
this.state = 220;
}if (true) break;

case 218:
//C
this.state = 221;
 //BA.debugLineNum = 1743;BA.debugLine="lblPullToRefreshHome.Text = \"Ricarico le Info";
parent.mostCurrent._lblpulltorefreshhome.setText(BA.ObjectToCharSequence("Ricarico le Informazioni ..."+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf254)))));
 if (true) break;

case 220:
//C
this.state = 221;
 //BA.debugLineNum = 1745;BA.debugLine="Codici.DeleteCustomSettings(\"settings\", \"firs";
parent.mostCurrent._codici._deletecustomsettings /*boolean*/ (mostCurrent.activityBA,"settings","firsttime");
 //BA.debugLineNum = 1746;BA.debugLine="primavolta = True";
parent._primavolta = anywheresoftware.b4a.keywords.Common.True;
 if (true) break;

case 221:
//C
this.state = 222;
;
 //BA.debugLineNum = 1748;BA.debugLine="numeroselezionato = 2";
parent._numeroselezionato = (int) (2);
 //BA.debugLineNum = 1749;BA.debugLine="DSBottomNavigationView1.CheckedItem = 1";
parent.mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (1));
 //BA.debugLineNum = 1750;BA.debugLine="If reloadinfos = False Then PanelNothing_ShowH";
if (true) break;

case 222:
//if
this.state = 227;
if (parent._reloadinfos==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 224;
;}if (true) break;

case 224:
//C
this.state = 227;
_panelnothing_showhide(anywheresoftware.b4a.keywords.Common.True,"");
if (true) break;

case 227:
//C
this.state = 228;
;
 //BA.debugLineNum = 1751;BA.debugLine="If reloadinfos Then SwipeHomeOK";
if (true) break;

case 228:
//if
this.state = 233;
if (parent._reloadinfos) { 
this.state = 230;
;}if (true) break;

case 230:
//C
this.state = 233;
_swipehomeok();
if (true) break;

case 233:
//C
this.state = 234;
;
 if (true) break;

case 234:
//C
this.state = 235;
;
 if (true) break;
;
 //BA.debugLineNum = 1755;BA.debugLine="If recentview = \"school\" Then";

case 235:
//if
this.state = 244;
if ((parent.mostCurrent._recentview).equals("school")) { 
this.state = 237;
}if (true) break;

case 237:
//C
this.state = 238;
 //BA.debugLineNum = 1757;BA.debugLine="Dim ad As AnimationData";
_ad = new cantone.appmobile.starter._animationdata();
 //BA.debugLineNum = 1758;BA.debugLine="ad.CLV = CLV1";
_ad.CLV /*b4a.example3.customlistview*/  = parent.mostCurrent._clv1;
 //BA.debugLineNum = 1759;BA.debugLine="If CLV1.Size > numeroarticoliperpage Then ad.In";
if (true) break;

case 238:
//if
this.state = 243;
if (parent.mostCurrent._clv1._getsize()>parent._numeroarticoliperpage) { 
this.state = 240;
;}if (true) break;

case 240:
//C
this.state = 243;
_ad.Inizio /*int*/  = (int) (parent.mostCurrent._clv1._getfirstvisibleindex()+4);
if (true) break;

case 243:
//C
this.state = 244;
;
 //BA.debugLineNum = 1760;BA.debugLine="ad.Massimo = 10";
_ad.Massimo /*int*/  = (int) (10);
 //BA.debugLineNum = 1761;BA.debugLine="Wait For (CallSub3(Starter, \"AnimazioneCLV\", ad";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"AnimazioneCLV",(Object)(_ad),main.getObject()));
this.state = 251;
return;
case 251:
//C
this.state = 244;
;
 if (true) break;

case 244:
//C
this.state = 247;
;
 if (true) break;

case 246:
//C
this.state = 247;
this.catchState = 0;
 //BA.debugLineNum = 1764;BA.debugLine="snackshow(\"C'è stato un errore durante il carica";
_snackshow("C'è stato un errore durante il caricamento degli articoli... Riprova.",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1765;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42883802",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 if (true) break;
if (true) break;

case 247:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 1767;BA.debugLine="End Sub";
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

public static void initializeProcessGlobals() {
    
    if (main.processGlobalsRun == false) {
	    main.processGlobalsRun = true;
		try {
		        main._process_globals();
starter._process_globals();
changelog._process_globals();
codici._process_globals();
httputils2service._process_globals();
mostracondizioni._process_globals();
notifiche_cantone._process_globals();
visualizza._process_globals();
		
        } catch (Exception e) {
			throw new RuntimeException(e);
		}
    }
}public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 17;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 19;BA.debugLine="Public veryurl As String = \"https://www.cantone.e";
_veryurl = "https://www.cantone.edu.it/web/";
 //BA.debugLineNum = 21;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 22;BA.debugLine="Private rp As RuntimePermissions";
_rp = new anywheresoftware.b4a.objects.RuntimePermissions();
 //BA.debugLineNum = 23;BA.debugLine="Dim LoadTimer As Timer";
_loadtimer = new anywheresoftware.b4a.objects.Timer();
 //BA.debugLineNum = 25;BA.debugLine="Public page As Int = 0";
_page = (int) (0);
 //BA.debugLineNum = 26;BA.debugLine="Public finecircolari As Boolean = False";
_finecircolari = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 27;BA.debugLine="Public AlreadyChecking As Boolean = False";
_alreadychecking = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 29;BA.debugLine="Public errortype As String = \"\"";
_errortype = "";
 //BA.debugLineNum = 30;BA.debugLine="Private SlideTimer As Timer";
_slidetimer = new anywheresoftware.b4a.objects.Timer();
 //BA.debugLineNum = 31;BA.debugLine="End Sub";
return "";
}
public static String  _recreateactivity() throws Exception{
anywheresoftware.b4j.object.JavaObject _javaobject1 = null;
 //BA.debugLineNum = 1131;BA.debugLine="Sub RecreateActivity";
 //BA.debugLineNum = 1132;BA.debugLine="Log(\"Ricreazione Attività\")";
anywheresoftware.b4a.keywords.Common.LogImpl("42031617","Ricreazione Attività",0);
 //BA.debugLineNum = 1133;BA.debugLine="Activity_Pause(True)";
_activity_pause(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1134;BA.debugLine="Dim JavaObject1 As JavaObject";
_javaobject1 = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 1135;BA.debugLine="JavaObject1.InitializeContext";
_javaobject1.InitializeContext(processBA);
 //BA.debugLineNum = 1136;BA.debugLine="JavaObject1.RunMethod(\"NativeRecreateActivity\", N";
_javaobject1.RunMethod("NativeRecreateActivity",(Object[])(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 1137;BA.debugLine="End Sub";
return "";
}
public static String  _reloadselected() throws Exception{
anywheresoftware.b4a.objects.collections.List _strlinea = null;
anywheresoftware.b4a.objects.collections.List _dividi = null;
anywheresoftware.b4a.objects.PanelWrapper _p = null;
String _descr = "";
int _line = 0;
 //BA.debugLineNum = 1222;BA.debugLine="Sub Reloadselected";
 //BA.debugLineNum = 1223;BA.debugLine="Try";
try { //BA.debugLineNum = 1224;BA.debugLine="If selected < 0 Or ScegliElementi.Menu.GetItem(n";
if (_selected<0 || (mostCurrent._sceglielementi.getMenu().GetItem((int) (_numeroselezionato2-1)).getTitle()).equals("Avvisi")) { 
if (true) return "";};
 //BA.debugLineNum = 1225;BA.debugLine="If indirizzi.IsInitialized = False Then Return";
if (mostCurrent._indirizzi.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 1226;BA.debugLine="If File.Exists(File.DirInternal,\"favourites\") =";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites")==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 1227;BA.debugLine="Dim strLinea As List = File.ReadList(File.DirIn";
_strlinea = new anywheresoftware.b4a.objects.collections.List();
_strlinea = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites");
 //BA.debugLineNum = 1228;BA.debugLine="Dim dividi As List = Regex.Split(\"\\|\", indirizz";
_dividi = new anywheresoftware.b4a.objects.collections.List();
_dividi = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(mostCurrent._indirizzi.Get(_selected))));
 //BA.debugLineNum = 1229;BA.debugLine="Dim p As Panel = CLV1.GetPanel(selected)";
_p = new anywheresoftware.b4a.objects.PanelWrapper();
_p.setObject((android.view.ViewGroup)(mostCurrent._clv1._getpanel(_selected).getObject()));
 //BA.debugLineNum = 1230;BA.debugLine="CLV1.RemoveAt(selected)";
mostCurrent._clv1._removeat(_selected);
 //BA.debugLineNum = 1231;BA.debugLine="p.RemoveView";
_p.RemoveView();
 //BA.debugLineNum = 1232;BA.debugLine="Dim descr As String = \"\"";
_descr = "";
 //BA.debugLineNum = 1233;BA.debugLine="If dividi.Size > 3 Then descr = dividi.Get(3)";
if (_dividi.getSize()>3) { 
_descr = BA.ObjectToString(_dividi.Get((int) (3)));};
 //BA.debugLineNum = 1234;BA.debugLine="CLV1.InsertAt(selected, CreateItem(CLV1.AsView.";
mostCurrent._clv1._insertat(_selected,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_createitem(mostCurrent._clv1._asview().getWidth(),BA.ObjectToString(_dividi.Get((int) (1))),BA.ObjectToString(_dividi.Get((int) (2))),_descr).getObject())),(Object)(""));
 //BA.debugLineNum = 1236;BA.debugLine="For line = 0 To strLinea.Size - 1";
{
final int step13 = 1;
final int limit13 = (int) (_strlinea.getSize()-1);
_line = (int) (0) ;
for (;_line <= limit13 ;_line = _line + step13 ) {
 //BA.debugLineNum = 1237;BA.debugLine="If strLinea.Get(line) = indirizzi.Get(selected";
if ((_strlinea.Get(_line)).equals(mostCurrent._indirizzi.Get(_selected))) { 
 //BA.debugLineNum = 1238;BA.debugLine="lblAction2.Text = \"Rimuovi Preferito \" & Chr(";
mostCurrent._lblaction2.setText(BA.ObjectToCharSequence("Rimuovi Preferito "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf02e)))));
 };
 }
};
 }else {
 //BA.debugLineNum = 1242;BA.debugLine="Dim dividi As List = Regex.Split(\"\\|\", indirizz";
_dividi = new anywheresoftware.b4a.objects.collections.List();
_dividi = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(mostCurrent._indirizzi.Get(_selected))));
 //BA.debugLineNum = 1243;BA.debugLine="Dim p As Panel = CLV1.GetPanel(selected)";
_p = new anywheresoftware.b4a.objects.PanelWrapper();
_p.setObject((android.view.ViewGroup)(mostCurrent._clv1._getpanel(_selected).getObject()));
 //BA.debugLineNum = 1244;BA.debugLine="CLV1.RemoveAt(selected)";
mostCurrent._clv1._removeat(_selected);
 //BA.debugLineNum = 1245;BA.debugLine="p.RemoveView";
_p.RemoveView();
 //BA.debugLineNum = 1246;BA.debugLine="Dim descr As String = \"\"";
_descr = "";
 //BA.debugLineNum = 1247;BA.debugLine="If dividi.Size > 3 Then descr = dividi.Get(3)";
if (_dividi.getSize()>3) { 
_descr = BA.ObjectToString(_dividi.Get((int) (3)));};
 //BA.debugLineNum = 1248;BA.debugLine="CLV1.InsertAt(selected, CreateItem(CLV1.AsView.";
mostCurrent._clv1._insertat(_selected,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_createitem(mostCurrent._clv1._asview().getWidth(),BA.ObjectToString(_dividi.Get((int) (1))),BA.ObjectToString(_dividi.Get((int) (2))),_descr).getObject())),(Object)(""));
 };
 } 
       catch (Exception e28) {
			processBA.setLastException(e28); //BA.debugLineNum = 1251;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42293789",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 1252;BA.debugLine="Log(\"Errore Caricamento Circolare Visualizzata\")";
anywheresoftware.b4a.keywords.Common.LogImpl("42293790","Errore Caricamento Circolare Visualizzata",0);
 };
 //BA.debugLineNum = 1254;BA.debugLine="End Sub";
return "";
}
public static void  _resetbutton_click() throws Exception{
ResumableSub_ResetButton_Click rsub = new ResumableSub_ResetButton_Click(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_ResetButton_Click extends BA.ResumableSub {
public ResumableSub_ResetButton_Click(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;
int _result = 0;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 2209;BA.debugLine="Msgbox2Async(\"Vuoi Eliminare TUTTI i dati dell'Ap";
anywheresoftware.b4a.keywords.Common.Msgbox2Async(BA.ObjectToCharSequence("Vuoi Eliminare TUTTI i dati dell'App Cantone? Una volta cliccato su sì l'azione è Irreversibile!"),BA.ObjectToCharSequence("Resettare i Dati?"),"Sì, Procedi.","","No, Non fare nulla!",(anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper(), (android.graphics.Bitmap)(anywheresoftware.b4a.keywords.Common.Null)),processBA,anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2210;BA.debugLine="Wait For Msgbox_Result (Result As Int)";
anywheresoftware.b4a.keywords.Common.WaitFor("msgbox_result", processBA, this, null);
this.state = 5;
return;
case 5:
//C
this.state = 1;
_result = (Integer) result[0];
;
 //BA.debugLineNum = 2211;BA.debugLine="If Result = DialogResponse.POSITIVE Then";
if (true) break;

case 1:
//if
this.state = 4;
if (_result==anywheresoftware.b4a.keywords.Common.DialogResponse.POSITIVE) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 2213;BA.debugLine="DeleteFolderRecursive(File.DirInternal)";
_deletefolderrecursive(anywheresoftware.b4a.keywords.Common.File.getDirInternal());
 //BA.debugLineNum = 2214;BA.debugLine="Msgbox(\"Tutto è stato resettato, chiudo.\",\"Azion";
anywheresoftware.b4a.keywords.Common.Msgbox(BA.ObjectToCharSequence("Tutto è stato resettato, chiudo."),BA.ObjectToCharSequence("Azione Completata."),mostCurrent.activityBA);
 //BA.debugLineNum = 2215;BA.debugLine="Activity.Finish";
parent.mostCurrent._activity.Finish();
 if (true) break;

case 4:
//C
this.state = -1;
;
 //BA.debugLineNum = 2217;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _msgbox_result(int _result) throws Exception{
}
public static void  _resetfav_click() throws Exception{
ResumableSub_ResetFav_Click rsub = new ResumableSub_ResetFav_Click(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_ResetFav_Click extends BA.ResumableSub {
public ResumableSub_ResetFav_Click(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;
int _result = 0;
anywheresoftware.b4a.objects.collections.List _strlinea = null;
int _line = 0;
int step6;
int limit6;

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
 //BA.debugLineNum = 2264;BA.debugLine="Msgbox2Async(\"Vuoi Cancellare TUTTI i Preferiti e";
anywheresoftware.b4a.keywords.Common.Msgbox2Async(BA.ObjectToCharSequence("Vuoi Cancellare TUTTI i Preferiti e le relative pagine abilitate alla lettura Offline?"),BA.ObjectToCharSequence("Elimino?"),"Sì, Cancella.","","No, aspetta!",(anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper(), (android.graphics.Bitmap)(anywheresoftware.b4a.keywords.Common.Null)),processBA,anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2265;BA.debugLine="Wait For Msgbox_Result (Result As Int)";
anywheresoftware.b4a.keywords.Common.WaitFor("msgbox_result", processBA, this, null);
this.state = 19;
return;
case 19:
//C
this.state = 1;
_result = (Integer) result[0];
;
 //BA.debugLineNum = 2266;BA.debugLine="If Result = DialogResponse.POSITIVE Then";
if (true) break;

case 1:
//if
this.state = 18;
if (_result==anywheresoftware.b4a.keywords.Common.DialogResponse.POSITIVE) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 2267;BA.debugLine="Try";
if (true) break;

case 4:
//try
this.state = 13;
this.catchState = 12;
this.state = 6;
if (true) break;

case 6:
//C
this.state = 7;
this.catchState = 12;
 //BA.debugLineNum = 2268;BA.debugLine="Dim strLinea As List = File.ReadList(File.DirIn";
_strlinea = new anywheresoftware.b4a.objects.collections.List();
_strlinea = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites");
 //BA.debugLineNum = 2269;BA.debugLine="For line = 0 To strLinea.Size - 1";
if (true) break;

case 7:
//for
this.state = 10;
step6 = 1;
limit6 = (int) (_strlinea.getSize()-1);
_line = (int) (0) ;
this.state = 20;
if (true) break;

case 20:
//C
this.state = 10;
if ((step6 > 0 && _line <= limit6) || (step6 < 0 && _line >= limit6)) this.state = 9;
if (true) break;

case 21:
//C
this.state = 20;
_line = ((int)(0 + _line + step6)) ;
if (true) break;

case 9:
//C
this.state = 21;
 //BA.debugLineNum = 2270;BA.debugLine="Codici.Rimuovi_Preferito(strLinea.Get(line))";
parent.mostCurrent._codici._rimuovi_preferito /*String*/ (mostCurrent.activityBA,BA.ObjectToString(_strlinea.Get(_line)));
 if (true) break;
if (true) break;

case 10:
//C
this.state = 13;
;
 if (true) break;

case 12:
//C
this.state = 13;
this.catchState = 0;
 //BA.debugLineNum = 2273;BA.debugLine="Log(\"Nessun errore, il file Preferiti non esist";
anywheresoftware.b4a.keywords.Common.LogImpl("44063242","Nessun errore, il file Preferiti non esiste, quindi non lo cancello",0);
 if (true) break;
if (true) break;

case 13:
//C
this.state = 14;
this.catchState = 0;
;
 //BA.debugLineNum = 2275;BA.debugLine="File.Delete(File.DirInternal,\"favourites\")";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites");
 //BA.debugLineNum = 2276;BA.debugLine="If got = True Then";
if (true) break;

case 14:
//if
this.state = 17;
if (parent._got==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 16;
}if (true) break;

case 16:
//C
this.state = 17;
 //BA.debugLineNum = 2277;BA.debugLine="got = False";
parent._got = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 2278;BA.debugLine="reloadfav = True";
parent._reloadfav = anywheresoftware.b4a.keywords.Common.True;
 if (true) break;

case 17:
//C
this.state = 18;
;
 if (true) break;

case 18:
//C
this.state = -1;
;
 //BA.debugLineNum = 2281;BA.debugLine="End Sub";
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
public static void  _resetseen_click() throws Exception{
ResumableSub_ResetSeen_Click rsub = new ResumableSub_ResetSeen_Click(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_ResetSeen_Click extends BA.ResumableSub {
public ResumableSub_ResetSeen_Click(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;
int _result = 0;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 2234;BA.debugLine="Msgbox2Async(\"Vuoi Eliminare la Cronologia degli";
anywheresoftware.b4a.keywords.Common.Msgbox2Async(BA.ObjectToCharSequence("Vuoi Eliminare la Cronologia degli Articoli Visualizzati?"),BA.ObjectToCharSequence("Elimino?"),"Sì, Cancella.","","No, aspetta!",(anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper(), (android.graphics.Bitmap)(anywheresoftware.b4a.keywords.Common.Null)),processBA,anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2235;BA.debugLine="Wait For Msgbox_Result (Result As Int)";
anywheresoftware.b4a.keywords.Common.WaitFor("msgbox_result", processBA, this, null);
this.state = 9;
return;
case 9:
//C
this.state = 1;
_result = (Integer) result[0];
;
 //BA.debugLineNum = 2236;BA.debugLine="If Result = DialogResponse.POSITIVE Then";
if (true) break;

case 1:
//if
this.state = 8;
if (_result==anywheresoftware.b4a.keywords.Common.DialogResponse.POSITIVE) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 2237;BA.debugLine="File.Delete(File.DirInternal,\"seen\")";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"seen");
 //BA.debugLineNum = 2238;BA.debugLine="If got = True Then";
if (true) break;

case 4:
//if
this.state = 7;
if (parent._got==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 2239;BA.debugLine="got = False";
parent._got = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 2240;BA.debugLine="reloadfav = True";
parent._reloadfav = anywheresoftware.b4a.keywords.Common.True;
 if (true) break;

case 7:
//C
this.state = 8;
;
 if (true) break;

case 8:
//C
this.state = -1;
;
 //BA.debugLineNum = 2243;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static String  _resettacircolari() throws Exception{
 //BA.debugLineNum = 1302;BA.debugLine="Sub ResettaCircolari";
 //BA.debugLineNum = 1303;BA.debugLine="CLV1.Clear";
mostCurrent._clv1._clear();
 //BA.debugLineNum = 1304;BA.debugLine="If indirizzi.IsInitialized Then indirizzi.Clear";
if (mostCurrent._indirizzi.IsInitialized()) { 
mostCurrent._indirizzi.Clear();};
 //BA.debugLineNum = 1305;BA.debugLine="pagenotizia = 0";
_pagenotizia = (int) (0);
 //BA.debugLineNum = 1306;BA.debugLine="page = 0";
_page = (int) (0);
 //BA.debugLineNum = 1307;BA.debugLine="got = False";
_got = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1308;BA.debugLine="reloadfav = False";
_reloadfav = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1309;BA.debugLine="End Sub";
return "";
}
public static void  _ricerca(String _modalita) throws Exception{
ResumableSub_Ricerca rsub = new ResumableSub_Ricerca(null,_modalita);
rsub.resume(processBA, null);
}
public static class ResumableSub_Ricerca extends BA.ResumableSub {
public ResumableSub_Ricerca(cantone.appmobile.main parent,String _modalita) {
this.parent = parent;
this._modalita = _modalita;
}
cantone.appmobile.main parent;
String _modalita;
int _minimo = 0;
int _caricato = 0;
anywheresoftware.b4a.objects.collections.List _nomi = null;
int _num = 0;
anywheresoftware.b4a.objects.collections.List _dividi = null;
int _maxipage = 0;
int step36;
int limit36;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 2571;BA.debugLine="If (indirizzi.IsInitialized = False Or ScegliElem";
if (true) break;

case 1:
//if
this.state = 10;
if ((parent.mostCurrent._indirizzi.IsInitialized()==anywheresoftware.b4a.keywords.Common.False || (parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()).equals("Circolari") == false) && (_modalita).equals("circolari")) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 2572;BA.debugLine="numeroselezionato2 = 2";
parent._numeroselezionato2 = (int) (2);
 //BA.debugLineNum = 2573;BA.debugLine="CLV1.Clear";
parent.mostCurrent._clv1._clear();
 //BA.debugLineNum = 2574;BA.debugLine="If indirizzi.IsInitialized Then indirizzi.Clear";
if (true) break;

case 4:
//if
this.state = 9;
if (parent.mostCurrent._indirizzi.IsInitialized()) { 
this.state = 6;
;}if (true) break;

case 6:
//C
this.state = 9;
parent.mostCurrent._indirizzi.Clear();
if (true) break;

case 9:
//C
this.state = 10;
;
 //BA.debugLineNum = 2575;BA.debugLine="page = 0";
parent._page = (int) (0);
 //BA.debugLineNum = 2576;BA.debugLine="pagenotizia = 0";
parent._pagenotizia = (int) (0);
 //BA.debugLineNum = 2577;BA.debugLine="got = False";
parent._got = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 2578;BA.debugLine="url = veryurl & \"circolari?format=feed&type=rss&";
parent.mostCurrent._url = parent._veryurl+"circolari?format=feed&type=rss&start=";
 //BA.debugLineNum = 2579;BA.debugLine="latestsearchrem = \"circolari\"";
parent.mostCurrent._latestsearchrem = "circolari";
 //BA.debugLineNum = 2580;BA.debugLine="SearchCircolari.Color = 0xFF31E7B6";
parent.mostCurrent._searchcircolari.setColor((int) (0xff31e7b6));
 //BA.debugLineNum = 2581;BA.debugLine="SearchNotizie.Color = Colors.Transparent";
parent.mostCurrent._searchnotizie.setColor(anywheresoftware.b4a.keywords.Common.Colors.Transparent);
 //BA.debugLineNum = 2582;BA.debugLine="ToolBar.Title = \"Ricerca Circolari\"";
parent.mostCurrent._toolbar.setTitle(BA.ObjectToCharSequence("Ricerca Circolari"));
 //BA.debugLineNum = 2583;BA.debugLine="get_elenco_circolari(False,30,False)";
_get_elenco_circolari(anywheresoftware.b4a.keywords.Common.False,(int) (30),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2584;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 10:
//C
this.state = 11;
;
 //BA.debugLineNum = 2587;BA.debugLine="Dim Minimo As Int = 16";
_minimo = (int) (16);
 //BA.debugLineNum = 2588;BA.debugLine="Dim caricato As Int = 0";
_caricato = (int) (0);
 //BA.debugLineNum = 2589;BA.debugLine="If indirizzi.IsInitialized Then caricato = indiri";
if (true) break;

case 11:
//if
this.state = 16;
if (parent.mostCurrent._indirizzi.IsInitialized()) { 
this.state = 13;
;}if (true) break;

case 13:
//C
this.state = 16;
_caricato = parent.mostCurrent._indirizzi.getSize();
if (true) break;

case 16:
//C
this.state = 17;
;
 //BA.debugLineNum = 2590;BA.debugLine="If (indirizzi.IsInitialized = False Or ScegliElem";
if (true) break;

case 17:
//if
this.state = 26;
if ((parent.mostCurrent._indirizzi.IsInitialized()==anywheresoftware.b4a.keywords.Common.False || (parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()).equals("Notizie") == false || _caricato<_minimo) && (_modalita).equals("notizie")) { 
this.state = 19;
}if (true) break;

case 19:
//C
this.state = 20;
 //BA.debugLineNum = 2591;BA.debugLine="numeroselezionato2 = 3";
parent._numeroselezionato2 = (int) (3);
 //BA.debugLineNum = 2592;BA.debugLine="CLV1.Clear";
parent.mostCurrent._clv1._clear();
 //BA.debugLineNum = 2593;BA.debugLine="If indirizzi.IsInitialized Then indirizzi.Clear";
if (true) break;

case 20:
//if
this.state = 25;
if (parent.mostCurrent._indirizzi.IsInitialized()) { 
this.state = 22;
;}if (true) break;

case 22:
//C
this.state = 25;
parent.mostCurrent._indirizzi.Clear();
if (true) break;

case 25:
//C
this.state = 26;
;
 //BA.debugLineNum = 2594;BA.debugLine="page = 0";
parent._page = (int) (0);
 //BA.debugLineNum = 2595;BA.debugLine="pagenotizia = 0";
parent._pagenotizia = (int) (0);
 //BA.debugLineNum = 2596;BA.debugLine="got = False";
parent._got = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 2597;BA.debugLine="url = veryurl & \"?format=feed&type=rss&start=\"";
parent.mostCurrent._url = parent._veryurl+"?format=feed&type=rss&start=";
 //BA.debugLineNum = 2598;BA.debugLine="latestsearchrem = \"notizie\"";
parent.mostCurrent._latestsearchrem = "notizie";
 //BA.debugLineNum = 2599;BA.debugLine="SearchNotizie.Color = 0xFF31E7B6";
parent.mostCurrent._searchnotizie.setColor((int) (0xff31e7b6));
 //BA.debugLineNum = 2600;BA.debugLine="SearchCircolari.Color = Colors.Transparent";
parent.mostCurrent._searchcircolari.setColor(anywheresoftware.b4a.keywords.Common.Colors.Transparent);
 //BA.debugLineNum = 2601;BA.debugLine="ToolBar.Title = \"Ricerca Notizie\"";
parent.mostCurrent._toolbar.setTitle(BA.ObjectToCharSequence("Ricerca Notizie"));
 //BA.debugLineNum = 2602;BA.debugLine="get_elenco_circolari(False, 16, False)";
_get_elenco_circolari(anywheresoftware.b4a.keywords.Common.False,(int) (16),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2603;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 26:
//C
this.state = 27;
;
 //BA.debugLineNum = 2606;BA.debugLine="Dim nomi As List";
_nomi = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 2607;BA.debugLine="nomi.Initialize";
_nomi.Initialize();
 //BA.debugLineNum = 2608;BA.debugLine="For num = 0 To indirizzi.Size - 1";
if (true) break;

case 27:
//for
this.state = 30;
step36 = 1;
limit36 = (int) (parent.mostCurrent._indirizzi.getSize()-1);
_num = (int) (0) ;
this.state = 35;
if (true) break;

case 35:
//C
this.state = 30;
if ((step36 > 0 && _num <= limit36) || (step36 < 0 && _num >= limit36)) this.state = 29;
if (true) break;

case 36:
//C
this.state = 35;
_num = ((int)(0 + _num + step36)) ;
if (true) break;

case 29:
//C
this.state = 36;
 //BA.debugLineNum = 2609;BA.debugLine="Dim dividi As List = Regex.Split(\"\\|\", indirizzi";
_dividi = new anywheresoftware.b4a.objects.collections.List();
_dividi = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(parent.mostCurrent._indirizzi.Get(_num))));
 //BA.debugLineNum = 2610;BA.debugLine="nomi.Add(dividi.get(1) & \" | \" & dividi.Get(2))";
_nomi.Add((Object)(BA.ObjectToString(_dividi.Get((int) (1)))+" | "+BA.ObjectToString(_dividi.Get((int) (2)))));
 if (true) break;
if (true) break;

case 30:
//C
this.state = 31;
;
 //BA.debugLineNum = 2613;BA.debugLine="ToolBar.Title = \"Ricerca \" & ScegliElementi.Menu.";
parent.mostCurrent._toolbar.setTitle(BA.ObjectToCharSequence("Ricerca "+parent.mostCurrent._sceglielementi.getMenu().GetItem((int) (parent._numeroselezionato2-1)).getTitle()));
 //BA.debugLineNum = 2614;BA.debugLine="Activity.Title = ToolBar.Title";
parent.mostCurrent._activity.setTitle(BA.ObjectToCharSequence(parent.mostCurrent._toolbar.getTitle()));
 //BA.debugLineNum = 2615;BA.debugLine="Dim maxipage As Int = 90";
_maxipage = (int) (90);
 //BA.debugLineNum = 2616;BA.debugLine="SearchCircolari.Color = 0xFF31E7B6";
parent.mostCurrent._searchcircolari.setColor((int) (0xff31e7b6));
 //BA.debugLineNum = 2617;BA.debugLine="SearchNotizie.Color = Colors.Transparent";
parent.mostCurrent._searchnotizie.setColor(anywheresoftware.b4a.keywords.Common.Colors.Transparent);
 //BA.debugLineNum = 2618;BA.debugLine="If modalita = \"notizie\" Then";
if (true) break;

case 31:
//if
this.state = 34;
if ((_modalita).equals("notizie")) { 
this.state = 33;
}if (true) break;

case 33:
//C
this.state = 34;
 //BA.debugLineNum = 2619;BA.debugLine="maxipage = 147";
_maxipage = (int) (147);
 //BA.debugLineNum = 2620;BA.debugLine="SearchNotizie.Color = 0xFF31E7B6";
parent.mostCurrent._searchnotizie.setColor((int) (0xff31e7b6));
 //BA.debugLineNum = 2621;BA.debugLine="SearchCircolari.Color = Colors.Transparent";
parent.mostCurrent._searchcircolari.setColor(anywheresoftware.b4a.keywords.Common.Colors.Transparent);
 if (true) break;

case 34:
//C
this.state = -1;
;
 //BA.debugLineNum = 2623;BA.debugLine="SearchView1.SetItems(nomi,False,maxipage)";
parent.mostCurrent._searchview1._setitems /*Object*/ (_nomi,anywheresoftware.b4a.keywords.Common.False,_maxipage);
 //BA.debugLineNum = 2625;BA.debugLine="Sleep(0)";
anywheresoftware.b4a.keywords.Common.Sleep(mostCurrent.activityBA,this,(int) (0));
this.state = 37;
return;
case 37:
//C
this.state = -1;
;
 //BA.debugLineNum = 2626;BA.debugLine="ime.ShowKeyboard(SearchView1.et)";
parent.mostCurrent._ime.ShowKeyboard((android.view.View)(parent.mostCurrent._searchview1._et /*anywheresoftware.b4a.objects.EditTextWrapper*/ .getObject()));
 //BA.debugLineNum = 2627;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _scarica(String _link,String _tipo,String _posizione,int _timeout,boolean _cache) throws Exception{
ResumableSub_Scarica rsub = new ResumableSub_Scarica(null,_link,_tipo,_posizione,_timeout,_cache);
rsub.resume(processBA, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_Scarica extends BA.ResumableSub {
public ResumableSub_Scarica(cantone.appmobile.main parent,String _link,String _tipo,String _posizione,int _timeout,boolean _cache) {
this.parent = parent;
this._link = _link;
this._tipo = _tipo;
this._posizione = _posizione;
this._timeout = _timeout;
this._cache = _cache;
}
cantone.appmobile.main parent;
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
 //BA.debugLineNum = 3676;BA.debugLine="Dim dd As DownloadDataMio";
_dd = new cantone.appmobile.starter._downloaddatamio();
 //BA.debugLineNum = 3677;BA.debugLine="dd.link = link";
_dd.link /*String*/  = _link;
 //BA.debugLineNum = 3678;BA.debugLine="dd.tipo = tipo";
_dd.tipo /*String*/  = _tipo;
 //BA.debugLineNum = 3679;BA.debugLine="dd.posizione = posizione";
_dd.posizione /*String*/  = _posizione;
 //BA.debugLineNum = 3680;BA.debugLine="dd.timeout = timeout";
_dd.timeout /*int*/  = _timeout;
 //BA.debugLineNum = 3681;BA.debugLine="dd.cache = cache";
_dd.cache /*boolean*/  = _cache;
 //BA.debugLineNum = 3682;BA.debugLine="dd.attivita = Me";
_dd.attivita /*Object*/  = main.getObject();
 //BA.debugLineNum = 3683;BA.debugLine="dd.attivitaname = \"Main\"";
_dd.attivitaname /*String*/  = "Main";
 //BA.debugLineNum = 3685;BA.debugLine="Wait For (CallSub2(Starter, \"Scarica\", dd)) Compl";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew2(processBA,(Object)(parent.mostCurrent._starter.getObject()),"Scarica",(Object)(_dd)));
this.state = 1;
return;
case 1:
//C
this.state = -1;
_value = (String) result[0];
;
 //BA.debugLineNum = 3686;BA.debugLine="Return Value";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(_value));return;};
 //BA.debugLineNum = 3687;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static String  _sceglielementi_navigationitemselected(de.amberhome.objects.appcompat.ACMenuItemWrapper _menuitem) throws Exception{
 //BA.debugLineNum = 1298;BA.debugLine="Sub ScegliElementi_NavigationItemSelected(MenuItem";
 //BA.debugLineNum = 1299;BA.debugLine="selectitem(MenuItem.Id)";
_selectitem(_menuitem.getId());
 //BA.debugLineNum = 1300;BA.debugLine="End Sub";
return "";
}
public static String  _searchchange_click() throws Exception{
anywheresoftware.b4a.objects.ButtonWrapper _bottone = null;
 //BA.debugLineNum = 2678;BA.debugLine="Sub SearchChange_Click";
 //BA.debugLineNum = 2679;BA.debugLine="Dim Bottone As Button = Sender";
_bottone = new anywheresoftware.b4a.objects.ButtonWrapper();
_bottone.setObject((android.widget.Button)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA)));
 //BA.debugLineNum = 2680;BA.debugLine="Bottone.Color = 0xFF31E7B6";
_bottone.setColor((int) (0xff31e7b6));
 //BA.debugLineNum = 2681;BA.debugLine="If Bottone.tag = \"Circolari\" Then Ricerca(\"circol";
if ((_bottone.getTag()).equals((Object)("Circolari"))) { 
_ricerca("circolari");};
 //BA.debugLineNum = 2682;BA.debugLine="If Bottone.Tag = \"Notizie\" Then Ricerca(\"notizie\"";
if ((_bottone.getTag()).equals((Object)("Notizie"))) { 
_ricerca("notizie");};
 //BA.debugLineNum = 2683;BA.debugLine="End Sub";
return "";
}
public static String  _searchview1_itemclick(String _value) throws Exception{
int _num = 0;
anywheresoftware.b4a.objects.collections.List _dividi = null;
anywheresoftware.b4a.objects.collections.List _tempy = null;
 //BA.debugLineNum = 2641;BA.debugLine="Sub SearchView1_ItemClick(Value As String)";
 //BA.debugLineNum = 2642;BA.debugLine="Select DSBottomNavigationView1.Menu.GetItem(numer";
switch (BA.switchObjectToInt(mostCurrent._dsbottomnavigationview1.getMenu().GetItem((int) (_numeroselezionato-1)).getTitle(),"Ricerca","Orario")) {
case 0: {
 //BA.debugLineNum = 2644;BA.debugLine="If Value = \"Ricerca più Approfondita\" Then";
if ((_value).equals("Ricerca più Approfondita")) { 
 //BA.debugLineNum = 2645;BA.debugLine="page = page + numeroarticoliperpage";
_page = (int) (_page+_numeroarticoliperpage);
 //BA.debugLineNum = 2646;BA.debugLine="got = False";
_got = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 2647;BA.debugLine="get_elenco_circolari(False,numeroarticoliperpa";
_get_elenco_circolari(anywheresoftware.b4a.keywords.Common.False,_numeroarticoliperpage,anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2648;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 2651;BA.debugLine="For num = 0 To indirizzi.Size - 1";
{
final int step9 = 1;
final int limit9 = (int) (mostCurrent._indirizzi.getSize()-1);
_num = (int) (0) ;
for (;_num <= limit9 ;_num = _num + step9 ) {
 //BA.debugLineNum = 2652;BA.debugLine="Dim dividi As List = Regex.Split(\"\\|\", indiriz";
_dividi = new anywheresoftware.b4a.objects.collections.List();
_dividi = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",BA.ObjectToString(mostCurrent._indirizzi.Get(_num))));
 //BA.debugLineNum = 2653;BA.debugLine="Dim tempy As List = Regex.Split(\" \\| \", Value)";
_tempy = new anywheresoftware.b4a.objects.collections.List();
_tempy = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split(" \\| ",_value));
 //BA.debugLineNum = 2654;BA.debugLine="If (dividi.Get(1) = tempy.Get(0)) And (dividi.";
if (((_dividi.Get((int) (1))).equals(_tempy.Get((int) (0)))) && ((_dividi.Get((int) (2))).equals(_tempy.Get((int) (1))))) { 
 //BA.debugLineNum = 2655;BA.debugLine="selected = num";
_selected = _num;
 //BA.debugLineNum = 2656;BA.debugLine="Visualizzas(dividi.Get(0), dividi.Get(1), ind";
_visualizzas(BA.ObjectToString(_dividi.Get((int) (0))),BA.ObjectToString(_dividi.Get((int) (1))),BA.ObjectToString(mostCurrent._indirizzi.Get(_num)));
 //BA.debugLineNum = 2657;BA.debugLine="Return";
if (true) return "";
 };
 }
};
 //BA.debugLineNum = 2661;BA.debugLine="Reloadselected";
_reloadselected();
 break; }
case 1: {
 //BA.debugLineNum = 2663;BA.debugLine="If Value = DocenteLabel.Text Then";
if ((_value).equals(mostCurrent._docentelabel.getText())) { 
 //BA.debugLineNum = 2664;BA.debugLine="CLV5.ScrollToItem(CLV5.Size - 1)";
mostCurrent._clv5._scrolltoitem((int) (mostCurrent._clv5._getsize()-1));
 //BA.debugLineNum = 2665;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 2668;BA.debugLine="DocenteLabel.Text = Value";
mostCurrent._docentelabel.setText(BA.ObjectToCharSequence(_value));
 //BA.debugLineNum = 2669;BA.debugLine="ime.HideKeyboard";
mostCurrent._ime.HideKeyboard(mostCurrent.activityBA);
 //BA.debugLineNum = 2670;BA.debugLine="If CLV5.Size = 1 Then";
if (mostCurrent._clv5._getsize()==1) { 
 //BA.debugLineNum = 2671;BA.debugLine="CLV5.Add(ContactsPanel,\"\")";
mostCurrent._clv5._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._contactspanel.getObject())),(Object)(""));
 };
 //BA.debugLineNum = 2673;BA.debugLine="CLV5.ScrollToItem(CLV5.Size - 1)";
mostCurrent._clv5._scrolltoitem((int) (mostCurrent._clv5._getsize()-1));
 //BA.debugLineNum = 2674;BA.debugLine="AddDays(Value)";
_adddays(_value);
 break; }
}
;
 //BA.debugLineNum = 2676;BA.debugLine="End Sub";
return "";
}
public static boolean  _secambio() throws Exception{
 //BA.debugLineNum = 983;BA.debugLine="Sub SeCambio() As Boolean";
 //BA.debugLineNum = 984;BA.debugLine="If reloadinfos Or Codici.ReadCustomSettings(\"sett";
if (_reloadinfos || (mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","firsttime")).equals("true") || _reloadmode || (mostCurrent._panelnothing.getVisible() && _primavolta==anywheresoftware.b4a.keywords.Common.False)) { 
 //BA.debugLineNum = 985;BA.debugLine="If PanelNothing.Visible = False Then snackshow(\"";
if (mostCurrent._panelnothing.getVisible()==anywheresoftware.b4a.keywords.Common.False) { 
_snackshow("Attendi un momento ...",anywheresoftware.b4a.keywords.Common.False);};
 //BA.debugLineNum = 986;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 989;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 990;BA.debugLine="End Sub";
return false;
}
public static String  _selectdocente_click() throws Exception{
 //BA.debugLineNum = 3632;BA.debugLine="Sub SelectDocente_Click";
 //BA.debugLineNum = 3633;BA.debugLine="Codici.WriteCustomSettings(\"user\", \"type\", \"Docen";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"user","type","Docente");
 //BA.debugLineNum = 3634;BA.debugLine="ImpostaUtente(PanelNothing2)";
_impostautente(mostCurrent._panelnothing2);
 //BA.debugLineNum = 3635;BA.debugLine="End Sub";
return "";
}
public static String  _selectfemale_click() throws Exception{
 //BA.debugLineNum = 3647;BA.debugLine="Sub SelectFemale_Click";
 //BA.debugLineNum = 3648;BA.debugLine="Codici.WriteCustomSettings(\"user\", \"gender\", \"fem";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"user","gender","female");
 //BA.debugLineNum = 3649;BA.debugLine="ImpostaUtente(PanelNothing2)";
_impostautente(mostCurrent._panelnothing2);
 //BA.debugLineNum = 3650;BA.debugLine="End Sub";
return "";
}
public static String  _selectitem(int _id) throws Exception{
 //BA.debugLineNum = 1311;BA.debugLine="Sub selectitem(Id As Int)";
 //BA.debugLineNum = 1312;BA.debugLine="Try";
try { //BA.debugLineNum = 1313;BA.debugLine="If reloadmode Then";
if (_reloadmode) { 
 //BA.debugLineNum = 1314;BA.debugLine="snackshow(\"Aspetta, sto ricaricando!\", False)";
_snackshow("Aspetta, sto ricaricando!",anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1315;BA.debugLine="Try";
try { //BA.debugLineNum = 1316;BA.debugLine="ScegliElementi.CheckedItem = numeroselezionato";
mostCurrent._sceglielementi.setCheckedItem(_numeroselezionato2);
 } 
       catch (Exception e7) {
			processBA.setLastException(e7); //BA.debugLineNum = 1318;BA.debugLine="Log(\"ignora quest'errore, dipende dal tentativ";
anywheresoftware.b4a.keywords.Common.LogImpl("42555911","ignora quest'errore, dipende dal tentativo di annullamente di selezione al menù piccolo durante il reload",0);
 };
 //BA.debugLineNum = 1320;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 1323;BA.debugLine="Log(\"Elemento Scuola selezionato: \" & ScegliElem";
anywheresoftware.b4a.keywords.Common.LogImpl("42555916","Elemento Scuola selezionato: "+mostCurrent._sceglielementi.getMenu().GetItem((int) (_id-1)).getTitle(),0);
 //BA.debugLineNum = 1325;BA.debugLine="If Id <> numeroselezionato2 Then";
if (_id!=_numeroselezionato2) { 
 //BA.debugLineNum = 1326;BA.debugLine="ResettaCircolari";
_resettacircolari();
 }else {
 //BA.debugLineNum = 1328;BA.debugLine="If CLV1.Size > 0 And notop = False Then";
if (mostCurrent._clv1._getsize()>0 && _notop==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 1329;BA.debugLine="CLV1.ScrollToItem(0)";
mostCurrent._clv1._scrolltoitem((int) (0));
 //BA.debugLineNum = 1330;BA.debugLine="Return";
if (true) return "";
 };
 };
 //BA.debugLineNum = 1334;BA.debugLine="numeroselezionato2 = Id";
_numeroselezionato2 = _id;
 //BA.debugLineNum = 1336;BA.debugLine="If mode = \"classic\" Then NavDrawer.NavigationVie";
if ((mostCurrent._mode).equals("classic")) { 
mostCurrent._navdrawer.getNavigationView().setCheckedItem((int) (20+_id));};
 //BA.debugLineNum = 1338;BA.debugLine="Select Id";
switch (_id) {
case 1: {
 //BA.debugLineNum = 1340;BA.debugLine="Activity.Title = \"Avvisi\"";
mostCurrent._activity.setTitle(BA.ObjectToCharSequence("Avvisi"));
 //BA.debugLineNum = 1341;BA.debugLine="If reloadinfos = False Then Starter.latestacti";
if (_reloadinfos==anywheresoftware.b4a.keywords.Common.False) { 
mostCurrent._starter._latestaction /*String*/  = "avvisi";};
 //BA.debugLineNum = 1343;BA.debugLine="If got = False Then";
if (_got==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 1344;BA.debugLine="got = True";
_got = anywheresoftware.b4a.keywords.Common.True;
 }else {
 //BA.debugLineNum = 1346;BA.debugLine="Reloadselected";
_reloadselected();
 //BA.debugLineNum = 1347;BA.debugLine="Exit";
if (true) break;
 };
 //BA.debugLineNum = 1350;BA.debugLine="url = veryurl & \"avvisi?format=feed&type=rss&s";
mostCurrent._url = _veryurl+"avvisi?format=feed&type=rss&start=";
 //BA.debugLineNum = 1351;BA.debugLine="get_elenco_circolari(False, 30, False)";
_get_elenco_circolari(anywheresoftware.b4a.keywords.Common.False,(int) (30),anywheresoftware.b4a.keywords.Common.False);
 break; }
case 2: {
 //BA.debugLineNum = 1353;BA.debugLine="Activity.Title = \"Circolari\"";
mostCurrent._activity.setTitle(BA.ObjectToCharSequence("Circolari"));
 //BA.debugLineNum = 1354;BA.debugLine="If reloadinfos = False Then Starter.latestacti";
if (_reloadinfos==anywheresoftware.b4a.keywords.Common.False) { 
mostCurrent._starter._latestaction /*String*/  = "circolari";};
 //BA.debugLineNum = 1356;BA.debugLine="If got = False Then";
if (_got==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 1357;BA.debugLine="got = True";
_got = anywheresoftware.b4a.keywords.Common.True;
 }else {
 //BA.debugLineNum = 1359;BA.debugLine="Reloadselected";
_reloadselected();
 //BA.debugLineNum = 1360;BA.debugLine="Exit";
if (true) break;
 };
 //BA.debugLineNum = 1363;BA.debugLine="url = veryurl & \"circolari?format=feed&type=rs";
mostCurrent._url = _veryurl+"circolari?format=feed&type=rss&start=";
 //BA.debugLineNum = 1364;BA.debugLine="latestsearchrem = \"circolari\"";
mostCurrent._latestsearchrem = "circolari";
 //BA.debugLineNum = 1365;BA.debugLine="get_elenco_circolari(False, 30, False)";
_get_elenco_circolari(anywheresoftware.b4a.keywords.Common.False,(int) (30),anywheresoftware.b4a.keywords.Common.False);
 break; }
case 3: {
 //BA.debugLineNum = 1367;BA.debugLine="Activity.Title = \"Notizie\"";
mostCurrent._activity.setTitle(BA.ObjectToCharSequence("Notizie"));
 //BA.debugLineNum = 1368;BA.debugLine="If reloadinfos = False Then Starter.latestacti";
if (_reloadinfos==anywheresoftware.b4a.keywords.Common.False) { 
mostCurrent._starter._latestaction /*String*/  = "notizie";};
 //BA.debugLineNum = 1370;BA.debugLine="If got = False Then";
if (_got==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 1371;BA.debugLine="got = True";
_got = anywheresoftware.b4a.keywords.Common.True;
 }else {
 //BA.debugLineNum = 1373;BA.debugLine="Reloadselected";
_reloadselected();
 //BA.debugLineNum = 1374;BA.debugLine="Exit";
if (true) break;
 };
 //BA.debugLineNum = 1377;BA.debugLine="url = veryurl & \"?format=feed&type=rss&start=\"";
mostCurrent._url = _veryurl+"?format=feed&type=rss&start=";
 //BA.debugLineNum = 1378;BA.debugLine="latestsearchrem = \"notizie\"";
mostCurrent._latestsearchrem = "notizie";
 //BA.debugLineNum = 1379;BA.debugLine="get_elenco_circolari(False, 16, False)";
_get_elenco_circolari(anywheresoftware.b4a.keywords.Common.False,(int) (16),anywheresoftware.b4a.keywords.Common.False);
 break; }
}
;
 //BA.debugLineNum = 1382;BA.debugLine="notop = False";
_notop = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1383;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", \"firstt";
if ((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","firsttime")).equals("true") || _reloadinfos) { 
mostCurrent._activity.setTitle(BA.ObjectToCharSequence("Attendi ..."));};
 //BA.debugLineNum = 1384;BA.debugLine="ToolBar.Title = Activity.Title";
mostCurrent._toolbar.setTitle(mostCurrent._activity.getTitle());
 //BA.debugLineNum = 1385;BA.debugLine="lblPullToRefresh.Text = \"Ricarica \" & ScegliElem";
mostCurrent._lblpulltorefresh.setText(BA.ObjectToCharSequence("Ricarica "+mostCurrent._sceglielementi.getMenu().GetItem((int) (_numeroselezionato2-1)).getTitle()));
 } 
       catch (Exception e64) {
			processBA.setLastException(e64); //BA.debugLineNum = 1387;BA.debugLine="snackshow(\"C'è stato un errore durante il Carica";
_snackshow("C'è stato un errore durante il Caricamento degli Articoli!",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1388;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42555981",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 };
 //BA.debugLineNum = 1390;BA.debugLine="End Sub";
return "";
}
public static String  _selectmale_click() throws Exception{
 //BA.debugLineNum = 3642;BA.debugLine="Sub SelectMale_Click";
 //BA.debugLineNum = 3643;BA.debugLine="Codici.WriteCustomSettings(\"user\", \"gender\", \"mal";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"user","gender","male");
 //BA.debugLineNum = 3644;BA.debugLine="ImpostaUtente(PanelNothing2)";
_impostautente(mostCurrent._panelnothing2);
 //BA.debugLineNum = 3645;BA.debugLine="End Sub";
return "";
}
public static String  _selectstudente_click() throws Exception{
 //BA.debugLineNum = 3637;BA.debugLine="Sub SelectStudente_Click";
 //BA.debugLineNum = 3638;BA.debugLine="Codici.WriteCustomSettings(\"user\", \"type\", \"Stude";
mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"user","type","Studente");
 //BA.debugLineNum = 3639;BA.debugLine="ImpostaUtente(PanelNothing2)";
_impostautente(mostCurrent._panelnothing2);
 //BA.debugLineNum = 3640;BA.debugLine="End Sub";
return "";
}
public static anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _setdefault() throws Exception{
ResumableSub_setdefault rsub = new ResumableSub_setdefault(null);
rsub.resume(processBA, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_setdefault extends BA.ResumableSub {
public ResumableSub_setdefault(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;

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
 //BA.debugLineNum = 413;BA.debugLine="CurrentCLV = CLVD";
parent.mostCurrent._currentclv = parent.mostCurrent._clvd;
 //BA.debugLineNum = 414;BA.debugLine="PanelMenu.RemoveView";
parent.mostCurrent._panelmenu.RemoveView();
 //BA.debugLineNum = 415;BA.debugLine="CLVD.Add(PanelMenu, \"\")";
parent.mostCurrent._clvd._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(parent.mostCurrent._panelmenu.getObject())),(Object)(""));
 //BA.debugLineNum = 416;BA.debugLine="UpdateMenuIcons";
_updatemenuicons();
 //BA.debugLineNum = 417;BA.debugLine="If Starter.infunzione Then";
if (true) break;

case 1:
//if
this.state = 14;
if (parent.mostCurrent._starter._infunzione /*boolean*/ ) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 418;BA.debugLine="Log(\"Il Servizio Starter era già in funzione! Bi";
anywheresoftware.b4a.keywords.Common.LogImpl("4983046","Il Servizio Starter era già in funzione! Bisogna chiuderlo...",0);
 //BA.debugLineNum = 419;BA.debugLine="If Starter.inchiusura = False Then CallSub(Start";
if (true) break;

case 4:
//if
this.state = 9;
if (parent.mostCurrent._starter._inchiusura /*boolean*/ ==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 6;
;}if (true) break;

case 6:
//C
this.state = 9;
anywheresoftware.b4a.keywords.Common.CallSubNew(processBA,(Object)(parent.mostCurrent._starter.getObject()),"forzachiusura");
if (true) break;

case 9:
//C
this.state = 10;
;
 //BA.debugLineNum = 421;BA.debugLine="Caricamento(\"Attendi un momento ...\", True)";
_caricamento("Attendi un momento ...",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 423;BA.debugLine="Do While Starter.inchiusura";
if (true) break;

case 10:
//do while
this.state = 13;
while (parent.mostCurrent._starter._inchiusura /*boolean*/ ) {
this.state = 12;
if (true) break;
}
if (true) break;

case 12:
//C
this.state = 10;
 //BA.debugLineNum = 424;BA.debugLine="Wait For (CallSub3(Starter, \"Sleepy\", 501, Me))";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"Sleepy",(Object)(501),main.getObject()));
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
 //BA.debugLineNum = 427;BA.debugLine="dlgdismiss";
_dlgdismiss();
 if (true) break;

case 14:
//C
this.state = -1;
;
 //BA.debugLineNum = 430;BA.debugLine="checkother(True)";
_checkother(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 432;BA.debugLine="Return True";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(anywheresoftware.b4a.keywords.Common.True));return;};
 //BA.debugLineNum = 433;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _setinfos() throws Exception{
ResumableSub_SetInfos rsub = new ResumableSub_SetInfos(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_SetInfos extends BA.ResumableSub {
public ResumableSub_SetInfos(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;
String _item = "";
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
anywheresoftware.b4a.objects.collections.List _current = null;
anywheresoftware.b4a.objects.StringUtils _su = null;
int _diff = 0;
anywheresoftware.b4a.objects.PanelWrapper _parent = null;
cantone.appmobile.starter._animationdata _ad = null;
anywheresoftware.b4a.BA.IterableList group11;
int index11;
int groupLen11;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 2688;BA.debugLine="ShowTutorial";
_showtutorial();
 //BA.debugLineNum = 2693;BA.debugLine="ContactsPanel.RemoveView";
parent.mostCurrent._contactspanel.RemoveView();
 //BA.debugLineNum = 2694;BA.debugLine="CLV4.Add(ContactsPanel,\"\")";
parent.mostCurrent._clv4._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(parent.mostCurrent._contactspanel.getObject())),(Object)(""));
 //BA.debugLineNum = 2699;BA.debugLine="If LinkList.IsInitialized = False Then";
if (true) break;

case 1:
//if
this.state = 4;
if (parent.mostCurrent._linklist.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 2700;BA.debugLine="LinkList.Initialize";
parent.mostCurrent._linklist.Initialize();
 //BA.debugLineNum = 2701;BA.debugLine="LinkList.Add(\"logo_scuola_scontorn.png\" & \"|\"";
parent.mostCurrent._linklist.Add((Object)("logo_scuola_scontorn.png"+"|"+"Sito Cantone"+"|"+parent._veryurl));
 //BA.debugLineNum = 2702;BA.debugLine="LinkList.Add(\"Facebook.png\" & \"|\" & \"Facebook\"";
parent.mostCurrent._linklist.Add((Object)("Facebook.png"+"|"+"Facebook"+"|"+"https://www.facebook.com/liceocantone"));
 //BA.debugLineNum = 2703;BA.debugLine="LinkList.Add(\"moodle.png\" & \"|\" & \"Moodle\" & \"";
parent.mostCurrent._linklist.Add((Object)("moodle.png"+"|"+"Moodle"+"|"+"https://www.cantone.edu.it/moodlecantone/"));
 if (true) break;

case 4:
//C
this.state = 5;
;
 //BA.debugLineNum = 2708;BA.debugLine="PanelWeb.RemoveView";
parent.mostCurrent._panelweb.RemoveView();
 //BA.debugLineNum = 2710;BA.debugLine="For Each Item As String In LinkList";
if (true) break;

case 5:
//for
this.state = 8;
group11 = parent.mostCurrent._linklist;
index11 = 0;
groupLen11 = group11.getSize();
this.state = 9;
if (true) break;

case 9:
//C
this.state = 8;
if (index11 < groupLen11) {
this.state = 7;
_item = BA.ObjectToString(group11.Get(index11));}
if (true) break;

case 10:
//C
this.state = 9;
index11++;
if (true) break;

case 7:
//C
this.state = 10;
 //BA.debugLineNum = 2711;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = parent._xui.CreatePanel(processBA,"");
 //BA.debugLineNum = 2712;BA.debugLine="p.SetlayoutAnimated(0, 0, 0, PanelWeb.Width, Pan";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),parent.mostCurrent._panelweb.getWidth(),parent.mostCurrent._panelweb.getHeight());
 //BA.debugLineNum = 2713;BA.debugLine="p.LoadLayout(\"PanelWeb\")";
_p.LoadLayout("PanelWeb",mostCurrent.activityBA);
 //BA.debugLineNum = 2714;BA.debugLine="Dim current As List = Regex.Split(\"\\|\", Item)";
_current = new anywheresoftware.b4a.objects.collections.List();
_current = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",_item));
 //BA.debugLineNum = 2715;BA.debugLine="LinkScroll.Add(p,\"\")";
parent.mostCurrent._linkscroll._add(_p,(Object)(""));
 //BA.debugLineNum = 2716;BA.debugLine="WebSite.SetBackgroundImage(LoadBitmapResize(File";
parent.mostCurrent._website.SetBackgroundImageNew((android.graphics.Bitmap)(anywheresoftware.b4a.keywords.Common.LoadBitmapResize(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),BA.ObjectToString(_current.Get((int) (0))),parent.mostCurrent._website.getWidth(),parent.mostCurrent._website.getHeight(),anywheresoftware.b4a.keywords.Common.True).getObject())).setGravity(anywheresoftware.b4a.keywords.Common.Gravity.CENTER);
 //BA.debugLineNum = 2717;BA.debugLine="LinkName.Text = current.Get(1)";
parent.mostCurrent._linkname.setText(BA.ObjectToCharSequence(_current.Get((int) (1))));
 if (true) break;
if (true) break;

case 8:
//C
this.state = -1;
;
 //BA.debugLineNum = 2721;BA.debugLine="PhonePanel.RemoveView";
parent.mostCurrent._phonepanel.RemoveView();
 //BA.debugLineNum = 2722;BA.debugLine="CLV4.Add(PhonePanel,\"\")";
parent.mostCurrent._clv4._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(parent.mostCurrent._phonepanel.getObject())),(Object)(""));
 //BA.debugLineNum = 2724;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 2727;BA.debugLine="Dim diff As Int = su.MeasureMultilineTextHeight(M";
_diff = (int) (_su.MeasureMultilineTextHeight((android.widget.TextView)(parent.mostCurrent._medescription.getObject()),BA.ObjectToCharSequence(parent.mostCurrent._medescription.getText()))-parent.mostCurrent._medescription.getHeight());
 //BA.debugLineNum = 2728;BA.debugLine="MeDescription.Height = su.MeasureMultilineTextHei";
parent.mostCurrent._medescription.setHeight(_su.MeasureMultilineTextHeight((android.widget.TextView)(parent.mostCurrent._medescription.getObject()),BA.ObjectToCharSequence(parent.mostCurrent._medescription.getText())));
 //BA.debugLineNum = 2729;BA.debugLine="Dim parent As Panel = MeDescription.parent";
_parent = new anywheresoftware.b4a.objects.PanelWrapper();
_parent.setObject((android.view.ViewGroup)(parent.mostCurrent._medescription.getParent()));
 //BA.debugLineNum = 2730;BA.debugLine="parent.Height = parent.Height + diff";
_parent.setHeight((int) (_parent.getHeight()+_diff));
 //BA.debugLineNum = 2732;BA.debugLine="PanelAboutMe.Height = PanelAboutMe.Height + diff";
parent.mostCurrent._panelaboutme.setHeight((int) (parent.mostCurrent._panelaboutme.getHeight()+_diff));
 //BA.debugLineNum = 2734;BA.debugLine="PanelAboutMe.RemoveView";
parent.mostCurrent._panelaboutme.RemoveView();
 //BA.debugLineNum = 2735;BA.debugLine="CLV4.Add(PanelAboutMe,\"\")";
parent.mostCurrent._clv4._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(parent.mostCurrent._panelaboutme.getObject())),(Object)(""));
 //BA.debugLineNum = 2738;BA.debugLine="ContactMePanel.RemoveView";
parent.mostCurrent._contactmepanel.RemoveView();
 //BA.debugLineNum = 2739;BA.debugLine="CLV4.Add(ContactMePanel,\"\")";
parent.mostCurrent._clv4._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(parent.mostCurrent._contactmepanel.getObject())),(Object)(""));
 //BA.debugLineNum = 2742;BA.debugLine="Dim diff As Int = su.MeasureMultilineTextHeight(S";
_diff = (int) (_su.MeasureMultilineTextHeight((android.widget.TextView)(parent.mostCurrent._schoolinfo.getObject()),BA.ObjectToCharSequence(parent.mostCurrent._schoolinfo.getText()))-parent.mostCurrent._schoolinfo.getHeight());
 //BA.debugLineNum = 2743;BA.debugLine="SchoolInfo.Height = su.MeasureMultilineTextHeight";
parent.mostCurrent._schoolinfo.setHeight(_su.MeasureMultilineTextHeight((android.widget.TextView)(parent.mostCurrent._schoolinfo.getObject()),BA.ObjectToCharSequence(parent.mostCurrent._schoolinfo.getText())));
 //BA.debugLineNum = 2744;BA.debugLine="Dim parent As Panel = SchoolInfo.parent";
_parent = new anywheresoftware.b4a.objects.PanelWrapper();
_parent.setObject((android.view.ViewGroup)(parent.mostCurrent._schoolinfo.getParent()));
 //BA.debugLineNum = 2745;BA.debugLine="parent.Height = parent.Height + diff";
_parent.setHeight((int) (_parent.getHeight()+_diff));
 //BA.debugLineNum = 2746;BA.debugLine="SchoolInfoPanel.Height = SchoolInfoPanel.Height +";
parent.mostCurrent._schoolinfopanel.setHeight((int) (parent.mostCurrent._schoolinfopanel.getHeight()+_diff));
 //BA.debugLineNum = 2748;BA.debugLine="SchoolInfoPanel.RemoveView";
parent.mostCurrent._schoolinfopanel.RemoveView();
 //BA.debugLineNum = 2749;BA.debugLine="CLV4.add(SchoolInfoPanel,\"\")";
parent.mostCurrent._clv4._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(parent.mostCurrent._schoolinfopanel.getObject())),(Object)(""));
 //BA.debugLineNum = 2752;BA.debugLine="Dim ad As AnimationData";
_ad = new cantone.appmobile.starter._animationdata();
 //BA.debugLineNum = 2753;BA.debugLine="ad.CLV = CLV4";
_ad.CLV /*b4a.example3.customlistview*/  = parent.mostCurrent._clv4;
 //BA.debugLineNum = 2754;BA.debugLine="Wait For (CallSub3(Starter, \"AnimazioneCLV\", ad,";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, anywheresoftware.b4a.keywords.Common.CallSubNew3(processBA,(Object)(parent.mostCurrent._starter.getObject()),"AnimazioneCLV",(Object)(_ad),main.getObject()));
this.state = 11;
return;
case 11:
//C
this.state = -1;
;
 //BA.debugLineNum = 2755;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _setorari() throws Exception{
ResumableSub_SetOrari rsub = new ResumableSub_SetOrari(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_SetOrari extends BA.ResumableSub {
public ResumableSub_SetOrari(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;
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
 //BA.debugLineNum = 3118;BA.debugLine="Caricamento(\"Scarico i Dati...\", True)";
_caricamento("Scarico i Dati...",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3119;BA.debugLine="DocentiPanel.RemoveView";
parent.mostCurrent._docentipanel.RemoveView();
 //BA.debugLineNum = 3120;BA.debugLine="CLV5.Add(DocentiPanel,\"\")";
parent.mostCurrent._clv5._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(parent.mostCurrent._docentipanel.getObject())),(Object)(""));
 //BA.debugLineNum = 3121;BA.debugLine="ContactsPanel.RemoveView";
parent.mostCurrent._contactspanel.RemoveView();
 //BA.debugLineNum = 3122;BA.debugLine="SearchView1.Edit(\"Digita qui per Cercare Docenti";
parent.mostCurrent._searchview1._edit /*String*/ ("Digita qui per Cercare Docenti / Classi ...",anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (60)));
 //BA.debugLineNum = 3124;BA.debugLine="If File.Exists(File.DirInternal, \"prof.xls\") Then";
if (true) break;

case 1:
//if
this.state = 6;
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"prof.xls")) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
_setorari_dati();
if (true) break;

case 6:
//C
this.state = 7;
;
 //BA.debugLineNum = 3130;BA.debugLine="Wait For(Scarica(\"https://onedrive.live.com/downl";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _scarica("https://onedrive.live.com/download?cid=3781DC0B8F8FC809&resid=3781DC0B8F8FC809%2134882&authkey=ABb0xJyoJBOvAFk","file","prof.xls",(int) (15000),anywheresoftware.b4a.keywords.Common.False));
this.state = 27;
return;
case 27:
//C
this.state = 7;
_result = (String) result[0];
;
 //BA.debugLineNum = 3131;BA.debugLine="If Result <> \"\" Then";
if (true) break;

case 7:
//if
this.state = 26;
if ((_result).equals("") == false) { 
this.state = 9;
}else {
this.state = 21;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 3132;BA.debugLine="If File.Exists(File.DirInternal, \"prof.xls\") The";
if (true) break;

case 10:
//if
this.state = 19;
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"prof.xls")) { 
this.state = 12;
}if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 3133;BA.debugLine="If Codici.ReadCustomSettings(\"\", \"orarisize\") =";
if (true) break;

case 13:
//if
this.state = 18;
if ((parent.mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"","orarisize")).equals(BA.NumberToString(anywheresoftware.b4a.keywords.Common.File.Size(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"prof.xls")))) { 
this.state = 15;
}else {
this.state = 17;
}if (true) break;

case 15:
//C
this.state = 18;
 //BA.debugLineNum = 3134;BA.debugLine="Log(\"La grandezza è la stessa! Non è necessari";
anywheresoftware.b4a.keywords.Common.LogImpl("46750225","La grandezza è la stessa! Non è necessario aggiornare il file ...",0);
 //BA.debugLineNum = 3135;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 17:
//C
this.state = 18;
 //BA.debugLineNum = 3137;BA.debugLine="Codici.WriteCustomSettings(\"\", \"orarisize\", Fi";
parent.mostCurrent._codici._writecustomsettings /*boolean*/ (mostCurrent.activityBA,"","orarisize",BA.NumberToString(anywheresoftware.b4a.keywords.Common.File.Size(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"prof.xls")));
 //BA.debugLineNum = 3138;BA.debugLine="snackshow(\"L'orario scolastico è stato aggiorn";
_snackshow("L'orario scolastico è stato aggiornato con successo!",anywheresoftware.b4a.keywords.Common.False);
 if (true) break;

case 18:
//C
this.state = 19;
;
 if (true) break;

case 19:
//C
this.state = 26;
;
 if (true) break;

case 21:
//C
this.state = 22;
 //BA.debugLineNum = 3142;BA.debugLine="If File.Exists(File.DirInternal, \"prof.xls\") = F";
if (true) break;

case 22:
//if
this.state = 25;
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"prof.xls")==anywheresoftware.b4a.keywords.Common.False && parent.mostCurrent._starter._inchiusura /*boolean*/ ==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 24;
}if (true) break;

case 24:
//C
this.state = 25;
 //BA.debugLineNum = 3143;BA.debugLine="dlgdismiss";
_dlgdismiss();
 //BA.debugLineNum = 3144;BA.debugLine="snackshow(\"Errore Scaricamento Informazioni! Co";
_snackshow("Errore Scaricamento Informazioni! Controlla il tuo collegamento ad Internet!",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3145;BA.debugLine="DSBottomNavigationView1.CheckedItem = 1";
parent.mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (1));
 if (true) break;

case 25:
//C
this.state = 26;
;
 //BA.debugLineNum = 3147;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 26:
//C
this.state = -1;
;
 //BA.debugLineNum = 3150;BA.debugLine="SetOrari_Dati";
_setorari_dati();
 //BA.debugLineNum = 3151;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _setorari_dati() throws Exception{
ResumableSub_SetOrari_Dati rsub = new ResumableSub_SetOrari_Dati(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_SetOrari_Dati extends BA.ResumableSub {
public ResumableSub_SetOrari_Dati(cantone.appmobile.main parent) {
this.parent = parent;
}
cantone.appmobile.main parent;
anywheresoftware.b4a.objects.WorkbookWrapper _workbook1 = null;
anywheresoftware.b4a.objects.WorkbookWrapper.SheetWrapper _moviessheet = null;
anywheresoftware.b4a.objects.collections.List _dati = null;
int _row = 0;
int _cur = 0;
int step8;
int limit8;
int step11;
int limit11;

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
 //BA.debugLineNum = 3154;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 47;
this.catchState = 46;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 4;
this.catchState = 46;
 //BA.debugLineNum = 3156;BA.debugLine="Dim workbook1 As ReadableWorkbook";
_workbook1 = new anywheresoftware.b4a.objects.WorkbookWrapper();
 //BA.debugLineNum = 3157;BA.debugLine="Dim moviesSheet As ReadableSheet";
_moviessheet = new anywheresoftware.b4a.objects.WorkbookWrapper.SheetWrapper();
 //BA.debugLineNum = 3158;BA.debugLine="workbook1.Initialize(File.DirInternal, \"prof.xls";
_workbook1.Initialize(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"prof.xls");
 //BA.debugLineNum = 3159;BA.debugLine="moviesSheet = workbook1.GetSheet(0)";
_moviessheet = _workbook1.GetSheet((int) (0));
 //BA.debugLineNum = 3160;BA.debugLine="Dim dati As List";
_dati = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 3161;BA.debugLine="dati.Initialize";
_dati.Initialize();
 //BA.debugLineNum = 3164;BA.debugLine="For row = 3 To moviesSheet.RowsCount - 1";
if (true) break;

case 4:
//for
this.state = 29;
step8 = 1;
limit8 = (int) (_moviessheet.getRowsCount()-1);
_row = (int) (3) ;
this.state = 48;
if (true) break;

case 48:
//C
this.state = 29;
if ((step8 > 0 && _row <= limit8) || (step8 < 0 && _row >= limit8)) this.state = 6;
if (true) break;

case 49:
//C
this.state = 48;
_row = ((int)(0 + _row + step8)) ;
if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 3166;BA.debugLine="If moviesSheet.GetCellValue(1,row).Replace(\" \",";
if (true) break;

case 7:
//if
this.state = 12;
if ((_moviessheet.GetCellValue((int) (1),_row).replace(" ","")).equals("D") == false && (_moviessheet.GetCellValue((int) (1),_row).replace(" ","")).equals("") == false) { 
this.state = 9;
;}if (true) break;

case 9:
//C
this.state = 12;
_dati.Add((Object)(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf2be)))+" Docente "+_moviessheet.GetCellValue((int) (1),_row)));
if (true) break;

case 12:
//C
this.state = 13;
;
 //BA.debugLineNum = 3167;BA.debugLine="If row < moviesSheet.RowsCount - 2 Then";
if (true) break;

case 13:
//if
this.state = 28;
if (_row<_moviessheet.getRowsCount()-2) { 
this.state = 15;
}if (true) break;

case 15:
//C
this.state = 16;
 //BA.debugLineNum = 3169;BA.debugLine="For cur = 2 To moviesSheet.ColumnsCount - 3";
if (true) break;

case 16:
//for
this.state = 27;
step11 = 1;
limit11 = (int) (_moviessheet.getColumnsCount()-3);
_cur = (int) (2) ;
this.state = 50;
if (true) break;

case 50:
//C
this.state = 27;
if ((step11 > 0 && _cur <= limit11) || (step11 < 0 && _cur >= limit11)) this.state = 18;
if (true) break;

case 51:
//C
this.state = 50;
_cur = ((int)(0 + _cur + step11)) ;
if (true) break;

case 18:
//C
this.state = 19;
 //BA.debugLineNum = 3170;BA.debugLine="If moviesSheet.GetCellValue(cur,row).Replace(";
if (true) break;

case 19:
//if
this.state = 26;
if ((_moviessheet.GetCellValue(_cur,_row).replace(" ","")).equals("") == false && _dati.IndexOf((Object)(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf0c0)))+" Classe "+_classdecode(_moviessheet.GetCellValue(_cur,_row))))==-1) { 
this.state = 21;
}if (true) break;

case 21:
//C
this.state = 22;
 //BA.debugLineNum = 3172;BA.debugLine="If moviesSheet.GetCellValue(cur,row).Contain";
if (true) break;

case 22:
//if
this.state = 25;
if (_moviessheet.GetCellValue(_cur,_row).contains("1") || _moviessheet.GetCellValue(_cur,_row).contains("2") || _moviessheet.GetCellValue(_cur,_row).contains("3") || _moviessheet.GetCellValue(_cur,_row).contains("4") || _moviessheet.GetCellValue(_cur,_row).contains("5")) { 
this.state = 24;
}if (true) break;

case 24:
//C
this.state = 25;
 //BA.debugLineNum = 3173;BA.debugLine="dati.Add(Chr(0xF0C0) & \" Classe \" & ClassDe";
_dati.Add((Object)(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf0c0)))+" Classe "+_classdecode(_moviessheet.GetCellValue(_cur,_row))));
 if (true) break;

case 25:
//C
this.state = 26;
;
 if (true) break;

case 26:
//C
this.state = 51;
;
 if (true) break;
if (true) break;

case 27:
//C
this.state = 28;
;
 if (true) break;

case 28:
//C
this.state = 49;
;
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 3181;BA.debugLine="If moviesSheet.GetCellValue(0, 0).Replace(\" \", \"";

case 29:
//if
this.state = 40;
if ((_moviessheet.GetCellValue((int) (0),(int) (0)).replace(" ","")).equals("") == false) { 
this.state = 31;
}else {
this.state = 33;
}if (true) break;

case 31:
//C
this.state = 40;
 //BA.debugLineNum = 3182;BA.debugLine="Activity.Title = moviesSheet.GetCellValue(0, 0)";
parent.mostCurrent._activity.setTitle(BA.ObjectToCharSequence(_moviessheet.GetCellValue((int) (0),(int) (0))));
 if (true) break;

case 33:
//C
this.state = 34;
 //BA.debugLineNum = 3184;BA.debugLine="If moviesSheet.GetCellValue(0, 1).Replace(\" \",";
if (true) break;

case 34:
//if
this.state = 39;
if ((_moviessheet.GetCellValue((int) (0),(int) (1)).replace(" ","")).equals("") == false) { 
this.state = 36;
;}if (true) break;

case 36:
//C
this.state = 39;
parent.mostCurrent._activity.setTitle(BA.ObjectToCharSequence(_moviessheet.GetCellValue((int) (0),(int) (1))));
if (true) break;

case 39:
//C
this.state = 40;
;
 if (true) break;

case 40:
//C
this.state = 41;
;
 //BA.debugLineNum = 3187;BA.debugLine="workbook1.Close";
_workbook1.Close();
 //BA.debugLineNum = 3189;BA.debugLine="SearchView1.SetItems(dati,True,60)";
parent.mostCurrent._searchview1._setitems /*Object*/ (_dati,anywheresoftware.b4a.keywords.Common.True,(int) (60));
 //BA.debugLineNum = 3192;BA.debugLine="If CLV5.Size > 1 Then";
if (true) break;

case 41:
//if
this.state = 44;
if (parent.mostCurrent._clv5._getsize()>1) { 
this.state = 43;
}if (true) break;

case 43:
//C
this.state = 44;
 //BA.debugLineNum = 3193;BA.debugLine="DocenteLabel.Text = \"\"";
parent.mostCurrent._docentelabel.setText(BA.ObjectToCharSequence(""));
 //BA.debugLineNum = 3194;BA.debugLine="CLV5.RemoveAt(CLV5.Size - 1)";
parent.mostCurrent._clv5._removeat((int) (parent.mostCurrent._clv5._getsize()-1));
 if (true) break;

case 44:
//C
this.state = 47;
;
 //BA.debugLineNum = 3198;BA.debugLine="dlgdismiss";
_dlgdismiss();
 //BA.debugLineNum = 3200;BA.debugLine="Sleep(0)";
anywheresoftware.b4a.keywords.Common.Sleep(mostCurrent.activityBA,this,(int) (0));
this.state = 52;
return;
case 52:
//C
this.state = 47;
;
 //BA.debugLineNum = 3201;BA.debugLine="ime.ShowKeyboard(SearchView1.et)";
parent.mostCurrent._ime.ShowKeyboard((android.view.View)(parent.mostCurrent._searchview1._et /*anywheresoftware.b4a.objects.EditTextWrapper*/ .getObject()));
 if (true) break;

case 46:
//C
this.state = 47;
this.catchState = 0;
 //BA.debugLineNum = 3203;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("46815794",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 3204;BA.debugLine="File.Delete(File.DirInternal, \"prof.xls\")";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"prof.xls");
 //BA.debugLineNum = 3205;BA.debugLine="dlgdismiss";
_dlgdismiss();
 //BA.debugLineNum = 3206;BA.debugLine="snackshow(\"C'è stato un errore durante il Carica";
_snackshow("C'è stato un errore durante il Caricamento dell'Orario Scolastico!",anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 3207;BA.debugLine="DSBottomNavigationView1.CheckedItem = 1";
parent.mostCurrent._dsbottomnavigationview1.setCheckedItem((int) (1));
 if (true) break;
if (true) break;

case 47:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 3209;BA.debugLine="End Sub";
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
public static String  _setsettings() throws Exception{
 //BA.debugLineNum = 2097;BA.debugLine="Sub SetSettings";
 //BA.debugLineNum = 2098;BA.debugLine="ShowTutorial";
_showtutorial();
 //BA.debugLineNum = 2103;BA.debugLine="PanelInfoSettings.RemoveView";
mostCurrent._panelinfosettings.RemoveView();
 //BA.debugLineNum = 2104;BA.debugLine="CLV3.Add(PanelInfoSettings,\"\")";
mostCurrent._clv3._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._panelinfosettings.getObject())),(Object)(""));
 //BA.debugLineNum = 2107;BA.debugLine="StylePanel.RemoveView";
mostCurrent._stylepanel.RemoveView();
 //BA.debugLineNum = 2108;BA.debugLine="CLV3.Add(StylePanel,\"\")";
mostCurrent._clv3._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._stylepanel.getObject())),(Object)(""));
 //BA.debugLineNum = 2109;BA.debugLine="ClassicStyle.SetBackgroundImage(LoadBitmapResize(";
mostCurrent._classicstyle.SetBackgroundImageNew((android.graphics.Bitmap)(anywheresoftware.b4a.keywords.Common.LoadBitmapResize(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"classic.jpg",mostCurrent._classicstyle.getWidth(),mostCurrent._classicstyle.getHeight(),anywheresoftware.b4a.keywords.Common.True).getObject())).setGravity(anywheresoftware.b4a.keywords.Common.Gravity.CENTER);
 //BA.debugLineNum = 2110;BA.debugLine="NewStyle.SetBackgroundImage(LoadBitmapResize(File";
mostCurrent._newstyle.SetBackgroundImageNew((android.graphics.Bitmap)(anywheresoftware.b4a.keywords.Common.LoadBitmapResize(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"modern.jpg",mostCurrent._newstyle.getWidth(),mostCurrent._newstyle.getHeight(),anywheresoftware.b4a.keywords.Common.True).getObject())).setGravity(anywheresoftware.b4a.keywords.Common.Gravity.CENTER);
 //BA.debugLineNum = 2113;BA.debugLine="AttivitaPanel.RemoveView";
mostCurrent._attivitapanel.RemoveView();
 //BA.debugLineNum = 2114;BA.debugLine="CLV3.Add(AttivitaPanel,\"\")";
mostCurrent._clv3._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._attivitapanel.getObject())),(Object)(""));
 //BA.debugLineNum = 2115;BA.debugLine="ButtonActHome.Text = Chr(0xF015) & CRLF & \"Home\"";
mostCurrent._buttonacthome.setText(BA.ObjectToCharSequence(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf015)))+anywheresoftware.b4a.keywords.Common.CRLF+"Home"));
 //BA.debugLineNum = 2116;BA.debugLine="ButtonActNotizie.Text = Chr(0xF1EA) & CRLF & \"Not";
mostCurrent._buttonactnotizie.setText(BA.ObjectToCharSequence(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf1ea)))+anywheresoftware.b4a.keywords.Common.CRLF+"Notizie"));
 //BA.debugLineNum = 2117;BA.debugLine="ButtonActOrario.Text = Chr(0xF017) & CRLF & \"Orar";
mostCurrent._buttonactorario.setText(BA.ObjectToCharSequence(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf017)))+anywheresoftware.b4a.keywords.Common.CRLF+"Orario"));
 //BA.debugLineNum = 2118;BA.debugLine="ButtonActOrario.TextSize = Codici.AdattaTesto(But";
mostCurrent._buttonactorario.setTextSize((float) (mostCurrent._codici._adattatesto /*int*/ (mostCurrent.activityBA,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._buttonactorario.getObject())),mostCurrent._buttonactorario.getText())));
 //BA.debugLineNum = 2119;BA.debugLine="ButtonActHome.TextSize = Codici.AdattaTesto(Butto";
mostCurrent._buttonacthome.setTextSize((float) (mostCurrent._codici._adattatesto /*int*/ (mostCurrent.activityBA,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._buttonacthome.getObject())),mostCurrent._buttonacthome.getText())));
 //BA.debugLineNum = 2120;BA.debugLine="ButtonActNotizie.TextSize = Codici.AdattaTesto(Bu";
mostCurrent._buttonactnotizie.setTextSize((float) (mostCurrent._codici._adattatesto /*int*/ (mostCurrent.activityBA,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._buttonactnotizie.getObject())),mostCurrent._buttonactnotizie.getText())));
 //BA.debugLineNum = 2123;BA.debugLine="FunctionsPanel.RemoveView";
mostCurrent._functionspanel.RemoveView();
 //BA.debugLineNum = 2124;BA.debugLine="CLV3.Add(FunctionsPanel,\"\")";
mostCurrent._clv3._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._functionspanel.getObject())),(Object)(""));
 //BA.debugLineNum = 2127;BA.debugLine="UpdatePanel.RemoveView";
mostCurrent._updatepanel.RemoveView();
 //BA.debugLineNum = 2128;BA.debugLine="CLV3.Add(UpdatePanel,\"\")";
mostCurrent._clv3._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._updatepanel.getObject())),(Object)(""));
 //BA.debugLineNum = 2129;BA.debugLine="LabelVersion.Text = \"Versione \" & Application.Ver";
mostCurrent._labelversion.setText(BA.ObjectToCharSequence("Versione "+anywheresoftware.b4a.keywords.Common.Application.getVersionName()+" (Clicca per il Changelog)"));
 //BA.debugLineNum = 2132;BA.debugLine="ResetPanel.RemoveView";
mostCurrent._resetpanel.RemoveView();
 //BA.debugLineNum = 2133;BA.debugLine="CLV3.Add(ResetPanel,\"\")";
mostCurrent._clv3._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._resetpanel.getObject())),(Object)(""));
 //BA.debugLineNum = 2135;BA.debugLine="CheckSettings";
_checksettings();
 //BA.debugLineNum = 2136;BA.debugLine="End Sub";
return "";
}
public static String  _settingbutton_click() throws Exception{
 //BA.debugLineNum = 2836;BA.debugLine="Sub SettingButton_Click";
 //BA.debugLineNum = 2837;BA.debugLine="gotoAction(\"impostazioni\")";
_gotoaction("impostazioni");
 //BA.debugLineNum = 2838;BA.debugLine="End Sub";
return "";
}
public static String  _settutorialname() throws Exception{
String _retv = "";
 //BA.debugLineNum = 2523;BA.debugLine="Sub SetTutorialName() As String";
 //BA.debugLineNum = 2526;BA.debugLine="Dim retv As String";
_retv = "";
 //BA.debugLineNum = 2527;BA.debugLine="If CurrentCLV = CLVD Then";
if ((mostCurrent._currentclv).equals(mostCurrent._clvd)) { 
 //BA.debugLineNum = 2528;BA.debugLine="retv = \"tutmenu\"";
_retv = "tutmenu";
 };
 //BA.debugLineNum = 2530;BA.debugLine="If CurrentCLV = CLV3 Then";
if ((mostCurrent._currentclv).equals(mostCurrent._clv3)) { 
 //BA.debugLineNum = 2531;BA.debugLine="retv = \"tutoptions\"";
_retv = "tutoptions";
 };
 //BA.debugLineNum = 2533;BA.debugLine="If CurrentCLV = CLV2 Then";
if ((mostCurrent._currentclv).equals(mostCurrent._clv2)) { 
 //BA.debugLineNum = 2534;BA.debugLine="retv = \"tutfav\"";
_retv = "tutfav";
 };
 //BA.debugLineNum = 2536;BA.debugLine="If CurrentCLV = CLV4 Then";
if ((mostCurrent._currentclv).equals(mostCurrent._clv4)) { 
 //BA.debugLineNum = 2537;BA.debugLine="retv = \"tutinfo\"";
_retv = "tutinfo";
 };
 //BA.debugLineNum = 2539;BA.debugLine="Return retv";
if (true) return _retv;
 //BA.debugLineNum = 2540;BA.debugLine="End Sub";
return "";
}
public static String  _showtutorial() throws Exception{
 //BA.debugLineNum = 2512;BA.debugLine="Sub ShowTutorial";
 //BA.debugLineNum = 2513;BA.debugLine="If Codici.ReadCustomSettings(\"settings\", SetTutor";
if ((mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings",_settutorialname())).equals("true")) { 
 //BA.debugLineNum = 2514;BA.debugLine="TutorialPanel.Visible = False";
mostCurrent._tutorialpanel.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2515;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 2517;BA.debugLine="TutorialPanel.RemoveView";
mostCurrent._tutorialpanel.RemoveView();
 //BA.debugLineNum = 2518;BA.debugLine="CurrentCLV.Add(TutorialPanel,\"\")";
mostCurrent._currentclv._add((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._tutorialpanel.getObject())),(Object)(""));
 //BA.debugLineNum = 2519;BA.debugLine="TutorialPanel.Visible = True";
mostCurrent._tutorialpanel.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 2520;BA.debugLine="CurrentCLV.AsView.Height = CurrentCLV.AsView.Heig";
mostCurrent._currentclv._asview().setHeight((int) (mostCurrent._currentclv._asview().getHeight()+mostCurrent._tutorialpanel.getHeight()));
 //BA.debugLineNum = 2521;BA.debugLine="End Sub";
return "";
}
public static anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _slideshow_getimage(int _index) throws Exception{
ResumableSub_SlideShow_GetImage rsub = new ResumableSub_SlideShow_GetImage(null,_index);
rsub.resume(processBA, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_SlideShow_GetImage extends BA.ResumableSub {
public ResumableSub_SlideShow_GetImage(cantone.appmobile.main parent,int _index) {
this.parent = parent;
this._index = _index;
}
cantone.appmobile.main parent;
int _index;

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
 //BA.debugLineNum = 396;BA.debugLine="Try";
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
 //BA.debugLineNum = 397;BA.debugLine="Return xui.LoadBitmapResize(File.DirAssets, $\"im";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(parent._xui.LoadBitmapResize(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),("immagine"+anywheresoftware.b4a.keywords.Common.SmartStringFormatter("",(Object)(_index+1))+".png"),parent.mostCurrent._slideshow._windowbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getWidth(),parent.mostCurrent._slideshow._windowbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getHeight(),anywheresoftware.b4a.keywords.Common.True)));return;};
 if (true) break;

case 5:
//C
this.state = 6;
this.catchState = 0;
 //BA.debugLineNum = 400;BA.debugLine="Log(\"Errore, Immagine non trovata!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("4851973","Errore, Immagine non trovata!",0);
 //BA.debugLineNum = 401;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("4851974",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 403;BA.debugLine="Return xui.LoadBitmapResize(File.DirAssets, $\"im";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(parent._xui.LoadBitmapResize(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),("immagine"+anywheresoftware.b4a.keywords.Common.SmartStringFormatter("",(Object)(_index))+".png"),parent.mostCurrent._slideshow._windowbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getWidth(),parent.mostCurrent._slideshow._windowbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getHeight(),anywheresoftware.b4a.keywords.Common.True)));return;};
 if (true) break;
if (true) break;

case 6:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 406;BA.debugLine="End Sub";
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
public static String  _slidetimer_tick() throws Exception{
 //BA.debugLineNum = 408;BA.debugLine="Sub SlideTimer_Tick";
 //BA.debugLineNum = 409;BA.debugLine="SlideShow.NextImage";
mostCurrent._slideshow._nextimage /*void*/ ();
 //BA.debugLineNum = 410;BA.debugLine="End Sub";
return "";
}
public static String  _snackshow(String _testo,boolean _longtime) throws Exception{
 //BA.debugLineNum = 1145;BA.debugLine="Sub snackshow(testo As String,LongTime As Boolean)";
 //BA.debugLineNum = 1146;BA.debugLine="Try";
try { //BA.debugLineNum = 1147;BA.debugLine="snack.Duration = snack.DURATION_SHORT";
mostCurrent._snack.setDuration(mostCurrent._snack.DURATION_SHORT);
 //BA.debugLineNum = 1148;BA.debugLine="If LongTime = True Then snack.Duration = snack.D";
if (_longtime==anywheresoftware.b4a.keywords.Common.True) { 
mostCurrent._snack.setDuration(mostCurrent._snack.DURATION_LONG);};
 } 
       catch (Exception e5) {
			processBA.setLastException(e5); //BA.debugLineNum = 1150;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42097157",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 1151;BA.debugLine="Log(\"Errore durante l'impostazione della durata";
anywheresoftware.b4a.keywords.Common.LogImpl("42097158","Errore durante l'impostazione della durata della snackbar",0);
 };
 //BA.debugLineNum = 1153;BA.debugLine="Try";
try { //BA.debugLineNum = 1154;BA.debugLine="snack.Text = testo";
mostCurrent._snack.setText(BA.ObjectToCharSequence(_testo));
 //BA.debugLineNum = 1155;BA.debugLine="snack.show";
mostCurrent._snack.Show();
 //BA.debugLineNum = 1156;BA.debugLine="Log(testo)";
anywheresoftware.b4a.keywords.Common.LogImpl("42097163",_testo,0);
 } 
       catch (Exception e13) {
			processBA.setLastException(e13); //BA.debugLineNum = 1158;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42097165",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 //BA.debugLineNum = 1159;BA.debugLine="Log(\"Errore durante l'avvio della snackbar\")";
anywheresoftware.b4a.keywords.Common.LogImpl("42097166","Errore durante l'avvio della snackbar",0);
 };
 //BA.debugLineNum = 1161;BA.debugLine="End Sub";
return "";
}
public static String  _swipe_refreshrequested() throws Exception{
 //BA.debugLineNum = 1540;BA.debugLine="Sub Swipe_RefreshRequested";
 //BA.debugLineNum = 1541;BA.debugLine="lblPullToRefresh.Text = \"Sto Ricaricando ...\"";
mostCurrent._lblpulltorefresh.setText(BA.ObjectToCharSequence("Sto Ricaricando ..."));
 //BA.debugLineNum = 1542;BA.debugLine="ProgressBar1.Visible = True";
mostCurrent._progressbar1.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1543;BA.debugLine="reloadmode = True";
_reloadmode = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 1544;BA.debugLine="get_elenco_circolari(True, numeroarticoliperpage,";
_get_elenco_circolari(anywheresoftware.b4a.keywords.Common.True,_numeroarticoliperpage,anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1545;BA.debugLine="End Sub";
return "";
}
public static String  _swipehome_refreshrequested() throws Exception{
 //BA.debugLineNum = 907;BA.debugLine="Sub SwipeHome_RefreshRequested";
 //BA.debugLineNum = 908;BA.debugLine="lblPullToRefreshHome.Text = \"Ricarico le Informaz";
mostCurrent._lblpulltorefreshhome.setText(BA.ObjectToCharSequence("Ricarico le Informazioni ..."+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf251)))));
 //BA.debugLineNum = 910;BA.debugLine="ProgressBarHome.Visible = True";
mostCurrent._progressbarhome.setVisible(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 911;BA.debugLine="numeroselezionato2 = 0";
_numeroselezionato2 = (int) (0);
 //BA.debugLineNum = 912;BA.debugLine="ScegliElementi.CheckedItem = 2";
mostCurrent._sceglielementi.setCheckedItem((int) (2));
 //BA.debugLineNum = 913;BA.debugLine="reloadevents = True";
_reloadevents = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 914;BA.debugLine="reloadinfos = True";
_reloadinfos = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 915;BA.debugLine="End Sub";
return "";
}
public static String  _swipehomeok() throws Exception{
 //BA.debugLineNum = 917;BA.debugLine="Sub SwipeHomeOK";
 //BA.debugLineNum = 918;BA.debugLine="lblPullToRefreshHome.Text = \"Scorri per Aggiornar";
mostCurrent._lblpulltorefreshhome.setText(BA.ObjectToCharSequence("Scorri per Aggiornare "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (0xf250)))));
 //BA.debugLineNum = 920;BA.debugLine="reloadinfos = False";
_reloadinfos = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 921;BA.debugLine="ProgressBarHome.Visible = False";
mostCurrent._progressbarhome.setVisible(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 922;BA.debugLine="SwipeHome.RefreshCompleted";
mostCurrent._swipehome._refreshcompleted /*String*/ ();
 //BA.debugLineNum = 923;BA.debugLine="End Sub";
return "";
}
public static String  _toolbar_navigationitemclick() throws Exception{
 //BA.debugLineNum = 899;BA.debugLine="Sub Toolbar_NavigationItemClick";
 //BA.debugLineNum = 900;BA.debugLine="If NavDrawer.IsDrawerOpen Then";
if (mostCurrent._navdrawer.IsDrawerOpen()) { 
 //BA.debugLineNum = 901;BA.debugLine="NavDrawer.CloseDrawer";
mostCurrent._navdrawer.CloseDrawer();
 }else {
 //BA.debugLineNum = 903;BA.debugLine="If PanelNothing.Visible = False Then NavDrawer.O";
if (mostCurrent._panelnothing.getVisible()==anywheresoftware.b4a.keywords.Common.False) { 
mostCurrent._navdrawer.OpenDrawer();};
 };
 //BA.debugLineNum = 905;BA.debugLine="End Sub";
return "";
}
public static String  _tutorialpanel2_click() throws Exception{
 //BA.debugLineNum = 2542;BA.debugLine="Sub TutorialPanel2_Click";
 //BA.debugLineNum = 2543;BA.debugLine="snackshow(\"Premi sulla X in alto a destra per rim";
_snackshow("Premi sulla X in alto a destra per rimuovere la scheda",anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 2544;BA.debugLine="End Sub";
return "";
}
public static String  _updatemenuicons() throws Exception{
int _i = 0;
String _ueue = "";
anywheresoftware.b4a.objects.ButtonWrapper _curbutton = null;
anywheresoftware.b4a.objects.LabelWrapper _curlabel = null;
String _boh = "";
 //BA.debugLineNum = 3081;BA.debugLine="Sub UpdateMenuIcons";
 //BA.debugLineNum = 3082;BA.debugLine="For i = 1 To 3";
{
final int step1 = 1;
final int limit1 = (int) (3);
_i = (int) (1) ;
for (;_i <= limit1 ;_i = _i + step1 ) {
 //BA.debugLineNum = 3083;BA.debugLine="Dim ueue As String";
_ueue = "";
 //BA.debugLineNum = 3084;BA.debugLine="Dim curButton As Button";
_curbutton = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 3085;BA.debugLine="Dim curLabel As Label";
_curlabel = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 3086;BA.debugLine="If i = 1 Then";
if (_i==1) { 
 //BA.debugLineNum = 3087;BA.debugLine="ueue = \"uno\"";
_ueue = "uno";
 //BA.debugLineNum = 3088;BA.debugLine="curButton = unoButton";
_curbutton = mostCurrent._unobutton;
 //BA.debugLineNum = 3089;BA.debugLine="curLabel = unoLabel";
_curlabel = mostCurrent._unolabel;
 };
 //BA.debugLineNum = 3091;BA.debugLine="If i = 2 Then";
if (_i==2) { 
 //BA.debugLineNum = 3092;BA.debugLine="ueue = \"due\"";
_ueue = "due";
 //BA.debugLineNum = 3093;BA.debugLine="curButton = dueButton";
_curbutton = mostCurrent._duebutton;
 //BA.debugLineNum = 3094;BA.debugLine="curLabel = dueLabel";
_curlabel = mostCurrent._duelabel;
 };
 //BA.debugLineNum = 3096;BA.debugLine="If i = 3 Then";
if (_i==3) { 
 //BA.debugLineNum = 3097;BA.debugLine="ueue = \"tre\"";
_ueue = "tre";
 //BA.debugLineNum = 3098;BA.debugLine="curButton = treButton";
_curbutton = mostCurrent._trebutton;
 //BA.debugLineNum = 3099;BA.debugLine="curLabel = treLabel";
_curlabel = mostCurrent._trelabel;
 };
 //BA.debugLineNum = 3102;BA.debugLine="Dim boh As String = Codici.ReadCustomSettings(\"s";
_boh = mostCurrent._codici._readcustomsettings /*String*/ (mostCurrent.activityBA,"settings","action"+_ueue);
 //BA.debugLineNum = 3103;BA.debugLine="If boh <> \"\" Then";
if ((_boh).equals("") == false) { 
 //BA.debugLineNum = 3104;BA.debugLine="curButton.Text = Codici.DaSezioneaIcona(boh)";
_curbutton.setText(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneaicona /*char*/ (mostCurrent.activityBA,_boh)));
 //BA.debugLineNum = 3105;BA.debugLine="curLabel.Text = Codici.DaSezioneaTitolo(boh)";
_curlabel.setText(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneatitolo /*String*/ (mostCurrent.activityBA,_boh)));
 }else {
 //BA.debugLineNum = 3107;BA.debugLine="curButton.Text = Codici.DaSezioneaIcona(i)";
_curbutton.setText(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneaicona /*char*/ (mostCurrent.activityBA,BA.NumberToString(_i))));
 //BA.debugLineNum = 3108;BA.debugLine="curLabel.Text = Codici.DaSezioneaTitolo(i)";
_curlabel.setText(BA.ObjectToCharSequence(mostCurrent._codici._dasezioneatitolo /*String*/ (mostCurrent.activityBA,BA.NumberToString(_i))));
 };
 //BA.debugLineNum = 3111;BA.debugLine="curLabel.TextSize = Codici.AdattaTesto(curLabel,";
_curlabel.setTextSize((float) (mostCurrent._codici._adattatesto /*int*/ (mostCurrent.activityBA,(anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_curlabel.getObject())),_curlabel.getText())));
 }
};
 //BA.debugLineNum = 3113;BA.debugLine="End Sub";
return "";
}
public static String  _usercontrol_click() throws Exception{
 //BA.debugLineNum = 3529;BA.debugLine="Sub UserControl_Click";
 //BA.debugLineNum = 3530;BA.debugLine="PanelNothing_ShowHide(True, \"\")";
_panelnothing_showhide(anywheresoftware.b4a.keywords.Common.True,"");
 //BA.debugLineNum = 3531;BA.debugLine="End Sub";
return "";
}
public static String  _viewinfo_click() throws Exception{
 //BA.debugLineNum = 2840;BA.debugLine="Sub ViewInfo_Click";
 //BA.debugLineNum = 2841;BA.debugLine="gotoAction(\"informazioni\")";
_gotoaction("informazioni");
 //BA.debugLineNum = 2842;BA.debugLine="End Sub";
return "";
}
public static String  _visualizzas(String _vurl,String _vtitle,String _vindirizzo) throws Exception{
 //BA.debugLineNum = 3655;BA.debugLine="Sub Visualizzas (vurl As String, vtitle As String,";
 //BA.debugLineNum = 3656;BA.debugLine="Visualizza.urlw = vurl";
mostCurrent._visualizza._urlw /*String*/  = _vurl;
 //BA.debugLineNum = 3657;BA.debugLine="Visualizza.title = vtitle";
mostCurrent._visualizza._title /*String*/  = _vtitle;
 //BA.debugLineNum = 3658;BA.debugLine="Visualizza.indirizzo = vindirizzo";
mostCurrent._visualizza._indirizzo /*String*/  = _vindirizzo;
 //BA.debugLineNum = 3659;BA.debugLine="errortype = \"visualizzaview\"";
_errortype = "visualizzaview";
 //BA.debugLineNum = 3661;BA.debugLine="Log(\"Visualizzo: \" & CRLF & \"Url: \" & vurl & CRLF";
anywheresoftware.b4a.keywords.Common.LogImpl("47602182","Visualizzo: "+anywheresoftware.b4a.keywords.Common.CRLF+"Url: "+_vurl+anywheresoftware.b4a.keywords.Common.CRLF+"Titolo: "+_vtitle+anywheresoftware.b4a.keywords.Common.CRLF+"Indirizzo: "+_vindirizzo,0);
 //BA.debugLineNum = 3662;BA.debugLine="StartActivity(\"Visualizza\")";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)("Visualizza"));
 //BA.debugLineNum = 3664;BA.debugLine="Codici.AddSeen(vindirizzo)";
mostCurrent._codici._addseen /*boolean*/ (mostCurrent.activityBA,_vindirizzo);
 //BA.debugLineNum = 3665;BA.debugLine="End Sub";
return "";
}
public void NativeRecreateActivity(){
    this.recreate();
}
public static void zoom(android.webkit.WebView wv) {
   wv.getSettings().setUseWideViewPort(true);
   wv.setInitialScale(1);
}
}
