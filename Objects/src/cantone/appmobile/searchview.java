package cantone.appmobile;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class searchview extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "cantone.appmobile.searchview");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", cantone.appmobile.searchview.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.collections.Map _prefixlist = null;
public anywheresoftware.b4a.objects.collections.Map _substringlist = null;
public anywheresoftware.b4a.objects.EditTextWrapper _et = null;
public anywheresoftware.b4a.objects.ListViewWrapper _lv = null;
public int _min_limit = 0;
public int _max_limit = 0;
public Object _mcallback = null;
public String _meventname = "";
public anywheresoftware.b4a.objects.PanelWrapper _mbase = null;
public anywheresoftware.b4a.objects.IME _ime = null;
public int _maxheight = 0;
public int _highlightcolor = 0;
public int _defaultcolorconstant = 0;
public boolean _nomore = false;
public int _maxpage = 0;
public cantone.appmobile.main _main = null;
public cantone.appmobile.starter _starter = null;
public cantone.appmobile.changelog _changelog = null;
public cantone.appmobile.codici _codici = null;
public cantone.appmobile.httputils2service _httputils2service = null;
public cantone.appmobile.mostracondizioni _mostracondizioni = null;
public cantone.appmobile.notifiche_cantone _notifiche_cantone = null;
public cantone.appmobile.visualizza _visualizza = null;
public String  _activityheightchanged(int _newheight) throws Exception{
int _baseheight = 0;
 //BA.debugLineNum = 54;BA.debugLine="Public Sub ActivityHeightChanged(NewHeight As Int)";
 //BA.debugLineNum = 55;BA.debugLine="Dim baseHeight As Int = Min(maxHeight, NewHeight";
_baseheight = (int) (__c.Min(_maxheight,_newheight-_mbase.getTop()));
 //BA.debugLineNum = 56;BA.debugLine="mBase.SetLayout(mBase.Left, mBase.Top, mBase.Widt";
_mbase.SetLayout(_mbase.getLeft(),_mbase.getTop(),_mbase.getWidth(),_baseheight);
 //BA.debugLineNum = 57;BA.debugLine="lv.SetLayout(0, lv.Top, lv.Width, baseHeight - lv";
_lv.SetLayout((int) (0),_lv.getTop(),_lv.getWidth(),(int) (_baseheight-_lv.getTop()));
 //BA.debugLineNum = 58;BA.debugLine="End Sub";
return "";
}
public String  _additemstolist(anywheresoftware.b4a.objects.collections.List _li,String _full) throws Exception{
anywheresoftware.b4a.objects.CSBuilder _cs = null;
int _i = 0;
String _item = "";
int _x = 0;
 //BA.debugLineNum = 111;BA.debugLine="Private Sub AddItemsToList(li As List, full As Str";
 //BA.debugLineNum = 112;BA.debugLine="If li.IsInitialized = False Then Return";
if (_li.IsInitialized()==__c.False) { 
if (true) return "";};
 //BA.debugLineNum = 113;BA.debugLine="Dim cs As CSBuilder";
_cs = new anywheresoftware.b4a.objects.CSBuilder();
 //BA.debugLineNum = 114;BA.debugLine="For i = 0 To li.Size - 1";
{
final int step3 = 1;
final int limit3 = (int) (_li.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 115;BA.debugLine="Dim item As String = li.Get(i)";
_item = BA.ObjectToString(_li.Get(_i));
 //BA.debugLineNum = 116;BA.debugLine="Dim x As Int = item.ToLowerCase.IndexOf(full)";
_x = _item.toLowerCase().indexOf(_full);
 //BA.debugLineNum = 117;BA.debugLine="If x = -1 Then";
if (_x==-1) { 
 //BA.debugLineNum = 118;BA.debugLine="Continue";
if (true) continue;
 };
 //BA.debugLineNum = 120;BA.debugLine="cs.Initialize.Append(item.SubString2(0, x)).Colo";
_cs.Initialize().Append(BA.ObjectToCharSequence(_item.substring((int) (0),_x))).Color(_highlightcolor).Append(BA.ObjectToCharSequence(_item.substring(_x,(int) (_x+_full.length())))).Pop();
 //BA.debugLineNum = 121;BA.debugLine="cs.Append(item.SubString(x + full.Length))";
_cs.Append(BA.ObjectToCharSequence(_item.substring((int) (_x+_full.length()))));
 //BA.debugLineNum = 122;BA.debugLine="lv.AddSingleLine(cs)";
_lv.AddSingleLine(BA.ObjectToCharSequence(_cs.getObject()));
 }
};
 //BA.debugLineNum = 124;BA.debugLine="End Sub";
return "";
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 6;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 7;BA.debugLine="Private prefixList As Map";
_prefixlist = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 8;BA.debugLine="Private substringList As Map";
_substringlist = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 9;BA.debugLine="Public et As EditText";
_et = new anywheresoftware.b4a.objects.EditTextWrapper();
 //BA.debugLineNum = 10;BA.debugLine="Public lv As ListView";
_lv = new anywheresoftware.b4a.objects.ListViewWrapper();
 //BA.debugLineNum = 11;BA.debugLine="Private MIN_LIMIT = 2, MAX_LIMIT = 4 As Int 'does";
_min_limit = (int) (2);
_max_limit = (int) (4);
 //BA.debugLineNum = 12;BA.debugLine="Private mCallback As Object";
_mcallback = new Object();
 //BA.debugLineNum = 13;BA.debugLine="Private mEventName As String";
_meventname = "";
 //BA.debugLineNum = 14;BA.debugLine="Public mBase As Panel";
_mbase = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 15;BA.debugLine="Private ime As IME";
_ime = new anywheresoftware.b4a.objects.IME();
 //BA.debugLineNum = 16;BA.debugLine="Public maxHeight As Int";
_maxheight = 0;
 //BA.debugLineNum = 17;BA.debugLine="Private highlightColor As Int = 0xFFADD8E6";
_highlightcolor = (int) (0xffadd8e6);
 //BA.debugLineNum = 18;BA.debugLine="Private Const DefaultColorConstant As Int = -9848";
_defaultcolorconstant = (int) (-984833);
 //BA.debugLineNum = 19;BA.debugLine="Private nomore As Boolean = False";
_nomore = __c.False;
 //BA.debugLineNum = 20;BA.debugLine="Private maxpage As Int = 60";
_maxpage = (int) (60);
 //BA.debugLineNum = 21;BA.debugLine="End Sub";
return "";
}
public String  _designercreateview(anywheresoftware.b4a.objects.PanelWrapper _base,anywheresoftware.b4a.objects.LabelWrapper _lbl,anywheresoftware.b4a.objects.collections.Map _props) throws Exception{
int _c = 0;
 //BA.debugLineNum = 41;BA.debugLine="Public Sub DesignerCreateView (Base As Panel, Lbl";
 //BA.debugLineNum = 42;BA.debugLine="mBase = Base";
_mbase = _base;
 //BA.debugLineNum = 43;BA.debugLine="mBase.AddView(et, 0, 0, mBase.Width, 60dip)";
_mbase.AddView((android.view.View)(_et.getObject()),(int) (0),(int) (0),_mbase.getWidth(),__c.DipToCurrent((int) (60)));
 //BA.debugLineNum = 44;BA.debugLine="mBase.AddView(lv, 0, et.Height, mBase.Width, mBas";
_mbase.AddView((android.view.View)(_lv.getObject()),(int) (0),_et.getHeight(),_mbase.getWidth(),(int) (_mbase.getHeight()-_et.getHeight()));
 //BA.debugLineNum = 45;BA.debugLine="maxHeight = mBase.Height";
_maxheight = _mbase.getHeight();
 //BA.debugLineNum = 46;BA.debugLine="highlightColor = Props.Get(\"HighlightColor\")";
_highlightcolor = (int)(BA.ObjectToNumber(_props.Get((Object)("HighlightColor"))));
 //BA.debugLineNum = 47;BA.debugLine="Dim c As Int = Props.Get(\"TextColor\")";
_c = (int)(BA.ObjectToNumber(_props.Get((Object)("TextColor"))));
 //BA.debugLineNum = 48;BA.debugLine="If c <> DefaultColorConstant Then";
if (_c!=_defaultcolorconstant) { 
 //BA.debugLineNum = 49;BA.debugLine="lv.SingleLineLayout.Label.TextColor = c";
_lv.getSingleLineLayout().Label.setTextColor(_c);
 //BA.debugLineNum = 50;BA.debugLine="et.TextColor = c";
_et.setTextColor(_c);
 };
 //BA.debugLineNum = 52;BA.debugLine="End Sub";
return "";
}
public String  _edit(String _ethint,int _itheight) throws Exception{
 //BA.debugLineNum = 188;BA.debugLine="Public Sub Edit(etHint As String, itHeight As Int)";
 //BA.debugLineNum = 189;BA.debugLine="et.Hint = etHint";
_et.setHint(_ethint);
 //BA.debugLineNum = 190;BA.debugLine="lv.SingleLineLayout.ItemHeight = itHeight";
_lv.getSingleLineLayout().setItemHeight(_itheight);
 //BA.debugLineNum = 191;BA.debugLine="End Sub";
return "";
}
public String  _et_textchanged(String _old,String _new) throws Exception{
String _str1 = "";
String _str2 = "";
 //BA.debugLineNum = 85;BA.debugLine="Private Sub et_TextChanged (Old As String, New As";
 //BA.debugLineNum = 86;BA.debugLine="Try";
try { //BA.debugLineNum = 87;BA.debugLine="lv.Clear";
_lv.Clear();
 //BA.debugLineNum = 88;BA.debugLine="If lv.Visible = False Then lv.Visible = True";
if (_lv.getVisible()==__c.False) { 
_lv.setVisible(__c.True);};
 //BA.debugLineNum = 89;BA.debugLine="If New.Length < MIN_LIMIT Then Return";
if (_new.length()<_min_limit) { 
if (true) return "";};
 //BA.debugLineNum = 90;BA.debugLine="Dim str1, str2 As String";
_str1 = "";
_str2 = "";
 //BA.debugLineNum = 91;BA.debugLine="str1 = New.ToLowerCase";
_str1 = _new.toLowerCase();
 //BA.debugLineNum = 92;BA.debugLine="If str1.Length > MAX_LIMIT Then";
if (_str1.length()>_max_limit) { 
 //BA.debugLineNum = 93;BA.debugLine="str2 = str1.SubString2(0, MAX_LIMIT)";
_str2 = _str1.substring((int) (0),_max_limit);
 }else {
 //BA.debugLineNum = 95;BA.debugLine="str2 = str1";
_str2 = _str1;
 };
 //BA.debugLineNum = 97;BA.debugLine="AddItemsToList(prefixList.Get(str2), str1)";
_additemstolist((anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_prefixlist.Get((Object)(_str2)))),_str1);
 //BA.debugLineNum = 98;BA.debugLine="AddItemsToList(substringList.Get(str2), str1)";
_additemstolist((anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_substringlist.Get((Object)(_str2)))),_str1);
 } 
       catch (Exception e15) {
			ba.setLastException(e15); //BA.debugLineNum = 100;BA.debugLine="Log(\"Ignora quest'errore riquarda errore n.1 et_";
__c.LogImpl("417891343","Ignora quest'errore riquarda errore n.1 et_TextChange",0);
 };
 //BA.debugLineNum = 102;BA.debugLine="Try";
try { //BA.debugLineNum = 103;BA.debugLine="If Main.page < maxpage And nomore = False Then";
if (_main._page /*int*/ <_maxpage && _nomore==__c.False) { 
 //BA.debugLineNum = 104;BA.debugLine="lv.AddSingleLine(\"Ricerca più Approfondita\")";
_lv.AddSingleLine(BA.ObjectToCharSequence("Ricerca più Approfondita"));
 };
 } 
       catch (Exception e22) {
			ba.setLastException(e22); //BA.debugLineNum = 107;BA.debugLine="Log(\"Ignora quest'errore riquarda errore n.2 et_";
__c.LogImpl("417891350","Ignora quest'errore riquarda errore n.2 et_TextChange",0);
 };
 //BA.debugLineNum = 109;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba,Object _vcallback,String _veventname) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 23;BA.debugLine="Public Sub Initialize (vCallback As Object, vEvent";
 //BA.debugLineNum = 24;BA.debugLine="mEventName = vEventName";
_meventname = _veventname;
 //BA.debugLineNum = 25;BA.debugLine="mCallback = vCallback";
_mcallback = _vcallback;
 //BA.debugLineNum = 26;BA.debugLine="et.Initialize(\"et\")";
_et.Initialize(ba,"et");
 //BA.debugLineNum = 27;BA.debugLine="et.Hint = \"Per cercare digita qui ...\"";
_et.setHint("Per cercare digita qui ...");
 //BA.debugLineNum = 29;BA.debugLine="et.InputType = Bit.Or(et.INPUT_TYPE_TEXT, 0x00080";
_et.setInputType(__c.Bit.Or(_et.INPUT_TYPE_TEXT,(int) (0x00080000)));
 //BA.debugLineNum = 30;BA.debugLine="lv.Initialize(\"lv\")";
_lv.Initialize(ba,"lv");
 //BA.debugLineNum = 32;BA.debugLine="lv.SingleLineLayout.Label.Typeface = Typeface.FON";
_lv.getSingleLineLayout().Label.setTypeface(__c.Typeface.getFONTAWESOME());
 //BA.debugLineNum = 33;BA.debugLine="lv.SingleLineLayout.ItemHeight = 80dip";
_lv.getSingleLineLayout().setItemHeight(__c.DipToCurrent((int) (80)));
 //BA.debugLineNum = 34;BA.debugLine="lv.SingleLineLayout.Label.TextSize = 18";
_lv.getSingleLineLayout().Label.setTextSize((float) (18));
 //BA.debugLineNum = 35;BA.debugLine="lv.Visible = False";
_lv.setVisible(__c.False);
 //BA.debugLineNum = 36;BA.debugLine="prefixList.Initialize";
_prefixlist.Initialize();
 //BA.debugLineNum = 37;BA.debugLine="substringList.Initialize";
_substringlist.Initialize();
 //BA.debugLineNum = 38;BA.debugLine="ime.Initialize(\"\")";
_ime.Initialize("");
 //BA.debugLineNum = 39;BA.debugLine="End Sub";
return "";
}
public String  _lv_itemclick(int _position,Object _value) throws Exception{
String _before = "";
 //BA.debugLineNum = 61;BA.debugLine="Private Sub lv_ItemClick (Position As Int, Value A";
 //BA.debugLineNum = 62;BA.debugLine="Dim before As String = et.Text";
_before = _et.getText();
 //BA.debugLineNum = 63;BA.debugLine="If Not(Value = \"Ricerca più Approfondita\") Then";
if (__c.Not((_value).equals((Object)("Ricerca più Approfondita")))) { 
 //BA.debugLineNum = 64;BA.debugLine="et.Text = Value";
_et.setText(BA.ObjectToCharSequence(_value));
 };
 //BA.debugLineNum = 67;BA.debugLine="et.SelectionStart = et.Text.Length";
_et.setSelectionStart(_et.getText().length());
 //BA.debugLineNum = 68;BA.debugLine="ime.HideKeyboard";
_ime.HideKeyboard(ba);
 //BA.debugLineNum = 69;BA.debugLine="lv.Visible = False";
_lv.setVisible(__c.False);
 //BA.debugLineNum = 70;BA.debugLine="If SubExists(mCallback, mEventName & \"_ItemClick\"";
if (__c.SubExists(ba,_mcallback,_meventname+"_ItemClick")) { 
 //BA.debugLineNum = 71;BA.debugLine="CallSub2(mCallback, mEventName & \"_ItemClick\", V";
__c.CallSubNew2(ba,_mcallback,_meventname+"_ItemClick",_value);
 };
 //BA.debugLineNum = 74;BA.debugLine="If Not(Value = \"Ricerca più Approfondita\") Then";
if (__c.Not((_value).equals((Object)("Ricerca più Approfondita")))) { 
 //BA.debugLineNum = 75;BA.debugLine="et.Text = before";
_et.setText(BA.ObjectToCharSequence(_before));
 //BA.debugLineNum = 76;BA.debugLine="If nomore = True Then";
if (_nomore==__c.True) { 
 //BA.debugLineNum = 77;BA.debugLine="et.Text = Value";
_et.setText(BA.ObjectToCharSequence(_value));
 //BA.debugLineNum = 78;BA.debugLine="et.Text = et.Text.Replace(Chr(0xF2BE) & \" Docen";
_et.setText(BA.ObjectToCharSequence(_et.getText().replace(BA.ObjectToString(__c.Chr((int) (0xf2be)))+" Docente ","")));
 //BA.debugLineNum = 79;BA.debugLine="et.Text = et.Text.Replace(Chr(0xF0C0) & \" Class";
_et.setText(BA.ObjectToCharSequence(_et.getText().replace(BA.ObjectToString(__c.Chr((int) (0xf0c0)))+" Classe ","")));
 };
 //BA.debugLineNum = 81;BA.debugLine="et.SelectionStart = et.Text.Length";
_et.setSelectionStart(_et.getText().length());
 };
 //BA.debugLineNum = 83;BA.debugLine="End Sub";
return "";
}
public String  _setindex(Object _index) throws Exception{
Object[] _obj = null;
 //BA.debugLineNum = 181;BA.debugLine="Public Sub SetIndex(Index As Object)";
 //BA.debugLineNum = 182;BA.debugLine="Dim obj() As Object";
_obj = new Object[(int) (0)];
{
int d0 = _obj.length;
for (int i0 = 0;i0 < d0;i0++) {
_obj[i0] = new Object();
}
}
;
 //BA.debugLineNum = 183;BA.debugLine="obj = Index";
_obj = (Object[])(_index);
 //BA.debugLineNum = 184;BA.debugLine="prefixList = obj(0)";
_prefixlist.setObject((anywheresoftware.b4a.objects.collections.Map.MyMap)(_obj[(int) (0)]));
 //BA.debugLineNum = 185;BA.debugLine="substringList = obj(1)";
_substringlist.setObject((anywheresoftware.b4a.objects.collections.Map.MyMap)(_obj[(int) (1)]));
 //BA.debugLineNum = 186;BA.debugLine="End Sub";
return "";
}
public Object  _setitems(anywheresoftware.b4a.objects.collections.List _items,boolean _noricercaapprofondita,int _maxipage) throws Exception{
long _starttime = 0L;
anywheresoftware.b4a.objects.collections.Map _noduplicates = null;
anywheresoftware.b4a.objects.collections.Map _m = null;
anywheresoftware.b4a.objects.collections.List _li = null;
int _i = 0;
String _item = "";
int _start = 0;
int _count = 0;
String _str = "";
String _temp = "";
 //BA.debugLineNum = 128;BA.debugLine="Public Sub SetItems(Items As List,noricercaapprofo";
 //BA.debugLineNum = 129;BA.debugLine="maxpage = maxipage";
_maxpage = _maxipage;
 //BA.debugLineNum = 130;BA.debugLine="nomore = noricercaapprofondita";
_nomore = _noricercaapprofondita;
 //BA.debugLineNum = 131;BA.debugLine="If nomore Then et.Text = \"\"";
if (_nomore) { 
_et.setText(BA.ObjectToCharSequence(""));};
 //BA.debugLineNum = 132;BA.debugLine="Dim startTime As Long = DateTime.Now";
_starttime = __c.DateTime.getNow();
 //BA.debugLineNum = 133;BA.debugLine="Dim noDuplicates As Map";
_noduplicates = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 134;BA.debugLine="noDuplicates.Initialize";
_noduplicates.Initialize();
 //BA.debugLineNum = 135;BA.debugLine="prefixList.Clear";
_prefixlist.Clear();
 //BA.debugLineNum = 136;BA.debugLine="substringList.Clear";
_substringlist.Clear();
 //BA.debugLineNum = 137;BA.debugLine="Dim m As Map";
_m = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 138;BA.debugLine="Dim li As List";
_li = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 139;BA.debugLine="For i = 0 To Items.Size - 1";
{
final int step11 = 1;
final int limit11 = (int) (_items.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit11 ;_i = _i + step11 ) {
 //BA.debugLineNum = 140;BA.debugLine="Dim item As String";
_item = "";
 //BA.debugLineNum = 141;BA.debugLine="item = Items.Get(i)";
_item = BA.ObjectToString(_items.Get(_i));
 //BA.debugLineNum = 142;BA.debugLine="item = item.ToLowerCase";
_item = _item.toLowerCase();
 //BA.debugLineNum = 143;BA.debugLine="noDuplicates.Clear";
_noduplicates.Clear();
 //BA.debugLineNum = 144;BA.debugLine="For start = 0 To item.Length";
{
final int step16 = 1;
final int limit16 = _item.length();
_start = (int) (0) ;
for (;_start <= limit16 ;_start = _start + step16 ) {
 //BA.debugLineNum = 145;BA.debugLine="Dim count As Int";
_count = 0;
 //BA.debugLineNum = 146;BA.debugLine="count = MIN_LIMIT";
_count = _min_limit;
 //BA.debugLineNum = 147;BA.debugLine="Do While count <= MAX_LIMIT And start + count <";
while (_count<=_max_limit && _start+_count<=_item.length()) {
 //BA.debugLineNum = 148;BA.debugLine="Dim str As String";
_str = "";
 //BA.debugLineNum = 149;BA.debugLine="str = item.SubString2(start, start + count)";
_str = _item.substring(_start,(int) (_start+_count));
 //BA.debugLineNum = 150;BA.debugLine="If noDuplicates.ContainsKey(str) = False Then";
if (_noduplicates.ContainsKey((Object)(_str))==__c.False) { 
 //BA.debugLineNum = 151;BA.debugLine="noDuplicates.Put(str, \"\")";
_noduplicates.Put((Object)(_str),(Object)(""));
 //BA.debugLineNum = 152;BA.debugLine="If start = 0 Then m = prefixList Else m = sub";
if (_start==0) { 
_m = _prefixlist;}
else {
_m = _substringlist;};
 //BA.debugLineNum = 153;BA.debugLine="li = m.Get(str)";
_li.setObject((java.util.List)(_m.Get((Object)(_str))));
 //BA.debugLineNum = 154;BA.debugLine="If li.IsInitialized = False Then";
if (_li.IsInitialized()==__c.False) { 
 //BA.debugLineNum = 155;BA.debugLine="li.Initialize";
_li.Initialize();
 //BA.debugLineNum = 156;BA.debugLine="m.Put(str, li)";
_m.Put((Object)(_str),(Object)(_li.getObject()));
 };
 //BA.debugLineNum = 158;BA.debugLine="li.Add(Items.Get(i)) 'Preserve the original c";
_li.Add(_items.Get(_i));
 };
 //BA.debugLineNum = 160;BA.debugLine="count = count + 1";
_count = (int) (_count+1);
 }
;
 }
};
 }
};
 //BA.debugLineNum = 164;BA.debugLine="Log(\"Index time: \" & (DateTime.Now - startTime) &";
__c.LogImpl("418022436","Index time: "+BA.NumberToString((__c.DateTime.getNow()-_starttime))+" ms ("+BA.NumberToString(_items.getSize())+" Items)",0);
 //BA.debugLineNum = 166;BA.debugLine="Try";
try { //BA.debugLineNum = 167;BA.debugLine="If et.Text.Replace(\" \",\"\") <> \"\" Then";
if ((_et.getText().replace(" ","")).equals("") == false) { 
 //BA.debugLineNum = 168;BA.debugLine="Dim temp As String = et.Text";
_temp = _et.getText();
 //BA.debugLineNum = 169;BA.debugLine="et.Text = \"\"";
_et.setText(BA.ObjectToCharSequence(""));
 //BA.debugLineNum = 170;BA.debugLine="et.Text = temp";
_et.setText(BA.ObjectToCharSequence(_temp));
 //BA.debugLineNum = 171;BA.debugLine="et.RequestFocus";
_et.RequestFocus();
 //BA.debugLineNum = 172;BA.debugLine="et.SelectionStart = et.Text.Length";
_et.setSelectionStart(_et.getText().length());
 };
 } 
       catch (Exception e46) {
			ba.setLastException(e46); };
 //BA.debugLineNum = 177;BA.debugLine="Return Array As Object(prefixList, substringList)";
if (true) return (Object)(new Object[]{(Object)(_prefixlist.getObject()),(Object)(_substringlist.getObject())});
 //BA.debugLineNum = 178;BA.debugLine="End Sub";
return null;
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
