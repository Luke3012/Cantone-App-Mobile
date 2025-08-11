package cantone.appmobile;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class codici {
private static codici mostCurrent = new codici();
public static Object getObject() {
    throw new RuntimeException("Code module does not support this method.");
}
 public anywheresoftware.b4a.keywords.Common __c = null;
public static anywheresoftware.b4a.phone.Phone _p = null;
public cantone.appmobile.main _main = null;
public cantone.appmobile.starter _starter = null;
public cantone.appmobile.changelog _changelog = null;
public cantone.appmobile.httputils2service _httputils2service = null;
public cantone.appmobile.mostracondizioni _mostracondizioni = null;
public cantone.appmobile.notifiche_cantone _notifiche_cantone = null;
public cantone.appmobile.visualizza _visualizza = null;
public static int  _adattatesto(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.B4XViewWrapper _oggetto,String _testo) throws Exception{
anywheresoftware.b4a.objects.StringUtils _su = null;
 //BA.debugLineNum = 338;BA.debugLine="Sub AdattaTesto(oggetto As B4XView, testo As Strin";
 //BA.debugLineNum = 339;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 341;BA.debugLine="Do While su.MeasureMultilineTextHeight(oggetto, t";
while (_su.MeasureMultilineTextHeight((android.widget.TextView)(_oggetto.getObject()),BA.ObjectToCharSequence(_testo))>_oggetto.getHeight()) {
 //BA.debugLineNum = 342;BA.debugLine="oggetto.TextSize = oggetto.TextSize - 1";
_oggetto.setTextSize((float) (_oggetto.getTextSize()-1));
 }
;
 //BA.debugLineNum = 345;BA.debugLine="Return oggetto.textSize";
if (true) return (int) (_oggetto.getTextSize());
 //BA.debugLineNum = 346;BA.debugLine="End Sub";
return 0;
}
public static boolean  _addseen(anywheresoftware.b4a.BA _ba,String _indirizzo) throws Exception{
anywheresoftware.b4a.objects.collections.List _strlinea = null;
int _line = 0;
anywheresoftware.b4a.objects.streams.File.TextWriterWrapper _textwriter1 = null;
 //BA.debugLineNum = 180;BA.debugLine="Sub AddSeen (indirizzo As String) As Boolean";
 //BA.debugLineNum = 182;BA.debugLine="If File.Exists(File.DirInternal,\"seen\") = True Th";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"seen")==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 183;BA.debugLine="Dim strLinea As List = File.ReadList(File.DirInt";
_strlinea = new anywheresoftware.b4a.objects.collections.List();
_strlinea = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"seen");
 //BA.debugLineNum = 184;BA.debugLine="For line = 1 To strLinea.Size";
{
final int step3 = 1;
final int limit3 = _strlinea.getSize();
_line = (int) (1) ;
for (;_line <= limit3 ;_line = _line + step3 ) {
 //BA.debugLineNum = 185;BA.debugLine="If strLinea.Get(line - 1) = indirizzo Then Retu";
if ((_strlinea.Get((int) (_line-1))).equals((Object)(_indirizzo))) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 }
};
 };
 //BA.debugLineNum = 188;BA.debugLine="Dim TextWriter1 As TextWriter";
_textwriter1 = new anywheresoftware.b4a.objects.streams.File.TextWriterWrapper();
 //BA.debugLineNum = 189;BA.debugLine="TextWriter1.Initialize(File.OpenOutput(File.DirIn";
_textwriter1.Initialize((java.io.OutputStream)(anywheresoftware.b4a.keywords.Common.File.OpenOutput(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"seen",anywheresoftware.b4a.keywords.Common.True).getObject()));
 //BA.debugLineNum = 190;BA.debugLine="TextWriter1.WriteLine(indirizzo)";
_textwriter1.WriteLine(_indirizzo);
 //BA.debugLineNum = 191;BA.debugLine="TextWriter1.Close";
_textwriter1.Close();
 //BA.debugLineNum = 192;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 193;BA.debugLine="End Sub";
return false;
}
public static String  _aggiungi_preferito(anywheresoftware.b4a.BA _ba,String _indirizzo) throws Exception{
anywheresoftware.b4a.objects.streams.File.TextWriterWrapper _textwriter1 = null;
 //BA.debugLineNum = 89;BA.debugLine="Sub Aggiungi_Preferito(indirizzo As String)";
 //BA.debugLineNum = 90;BA.debugLine="If CheckPreferito(indirizzo) Then Return";
if (_checkpreferito(_ba,_indirizzo)) { 
if (true) return "";};
 //BA.debugLineNum = 92;BA.debugLine="Dim TextWriter1 As TextWriter";
_textwriter1 = new anywheresoftware.b4a.objects.streams.File.TextWriterWrapper();
 //BA.debugLineNum = 93;BA.debugLine="TextWriter1.Initialize(File.OpenOutput(File.DirIn";
_textwriter1.Initialize((java.io.OutputStream)(anywheresoftware.b4a.keywords.Common.File.OpenOutput(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites",anywheresoftware.b4a.keywords.Common.True).getObject()));
 //BA.debugLineNum = 94;BA.debugLine="TextWriter1.WriteLine(indirizzo)";
_textwriter1.WriteLine(_indirizzo);
 //BA.debugLineNum = 95;BA.debugLine="TextWriter1.Close";
_textwriter1.Close();
 //BA.debugLineNum = 96;BA.debugLine="End Sub";
return "";
}
public static boolean  _checkpreferito(anywheresoftware.b4a.BA _ba,String _indirizzo) throws Exception{
boolean _hei = false;
 //BA.debugLineNum = 105;BA.debugLine="Sub CheckPreferito (indirizzo As String) As Boolea";
 //BA.debugLineNum = 106;BA.debugLine="Dim hei As Boolean = False";
_hei = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 107;BA.debugLine="If File.Exists(File.DirInternal,\"favourites\") The";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites")) { 
 //BA.debugLineNum = 108;BA.debugLine="If File.ReadString(File.DirInternal,\"favourites\"";
if (anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites").contains(_indirizzo)) { 
_hei = anywheresoftware.b4a.keywords.Common.True;};
 };
 //BA.debugLineNum = 111;BA.debugLine="Return hei";
if (true) return _hei;
 //BA.debugLineNum = 112;BA.debugLine="End Sub";
return false;
}
public static boolean  _checkrequisiti(anywheresoftware.b4a.BA _ba) throws Exception{
String _ue = "";
 //BA.debugLineNum = 256;BA.debugLine="Sub CheckRequisiti As Boolean";
 //BA.debugLineNum = 257;BA.debugLine="If ReadCustomSettings(\"settings\", \"autorized\") =";
if ((_readcustomsettings(_ba,"settings","autorized")).equals("true")) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 259;BA.debugLine="Dim ue As String = ReadCustomSettings(\"settings\",";
_ue = _readcustomsettings(_ba,"settings","lchange");
 //BA.debugLineNum = 260;BA.debugLine="If ue = \"\" Then ue = Application.VersionCode";
if ((_ue).equals("")) { 
_ue = BA.NumberToString(anywheresoftware.b4a.keywords.Common.Application.getVersionCode());};
 //BA.debugLineNum = 263;BA.debugLine="If ue = Application.VersionCode Then Return True";
if ((_ue).equals(BA.NumberToString(anywheresoftware.b4a.keywords.Common.Application.getVersionCode()))) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 264;BA.debugLine="If ue < 255 Then";
if ((double)(Double.parseDouble(_ue))<255) { 
 //BA.debugLineNum = 265;BA.debugLine="If ReadCustomSettings(\"settings\", \"actionuno\")";
if ((_readcustomsettings(_ba,"settings","actionuno")).equals("")) { 
_writecustomsettings(_ba,"settings","actionuno","impostazioni");};
 //BA.debugLineNum = 266;BA.debugLine="If ReadCustomSettings(\"settings\", \"actiondue\")";
if ((_readcustomsettings(_ba,"settings","actiondue")).equals("")) { 
_writecustomsettings(_ba,"settings","actiondue","orario");};
 //BA.debugLineNum = 267;BA.debugLine="If ReadCustomSettings(\"settings\", \"actiontre\")";
if ((_readcustomsettings(_ba,"settings","actiontre")).equals("")) { 
_writecustomsettings(_ba,"settings","actiontre","informazioni");};
 };
 //BA.debugLineNum = 269;BA.debugLine="If ue < 264 Then";
if ((double)(Double.parseDouble(_ue))<264) { 
 //BA.debugLineNum = 270;BA.debugLine="Msgbox(\"Per poter applicare le modifiche dell'u";
anywheresoftware.b4a.keywords.Common.Msgbox(BA.ObjectToCharSequence("Per poter applicare le modifiche dell'ultimo Aggiornamento è stato necessario dover resettare i preferiti e la cronologia delle visualizzazioni, clicca OK per proseguire."),BA.ObjectToCharSequence("Avviso"),_ba);
 //BA.debugLineNum = 271;BA.debugLine="File.Delete(File.DirInternal,\"favourites\")";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites");
 //BA.debugLineNum = 272;BA.debugLine="File.Delete(File.DirInternal,\"seen\")";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"seen");
 //BA.debugLineNum = 273;BA.debugLine="WriteCustomSettings(\"settings\", \"checkeventi\",";
_writecustomsettings(_ba,"settings","checkeventi","true");
 //BA.debugLineNum = 274;BA.debugLine="WriteCustomSettings(\"settings\", \"checknotifiche";
_writecustomsettings(_ba,"settings","checknotifiche","true");
 };
 //BA.debugLineNum = 276;BA.debugLine="If ue < 265 Then";
if ((double)(Double.parseDouble(_ue))<265) { 
 //BA.debugLineNum = 277;BA.debugLine="If File.Exists(File.DirInternal, \"prof.xls\") Th";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"prof.xls")) { 
_writecustomsettings(_ba,"","orarisize",BA.NumberToString(anywheresoftware.b4a.keywords.Common.File.Size(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"prof.xls")));};
 //BA.debugLineNum = 278;BA.debugLine="File.Delete(File.DirInternal, \"ultimieventi\"";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"ultimieventi");
 };
 //BA.debugLineNum = 280;BA.debugLine="If ue < 286 Then File.Delete(File.DirInternal, \"";
if ((double)(Double.parseDouble(_ue))<286) { 
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"RecentNotice");};
 //BA.debugLineNum = 281;BA.debugLine="If ue < 290 Then";
if ((double)(Double.parseDouble(_ue))<290) { 
 //BA.debugLineNum = 282;BA.debugLine="File.Delete(File.DirInternal, \"prof.xls\")";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"prof.xls");
 //BA.debugLineNum = 283;BA.debugLine="WriteCustomSettings(\"\", \"orarisize\", \"0\")";
_writecustomsettings(_ba,"","orarisize","0");
 };
 //BA.debugLineNum = 286;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 287;BA.debugLine="End Sub";
return false;
}
public static char  _dasezioneaicona(anywheresoftware.b4a.BA _ba,String _icona) throws Exception{
 //BA.debugLineNum = 304;BA.debugLine="Sub DaSezioneaIcona(icona As String) As Char";
 //BA.debugLineNum = 305;BA.debugLine="If icona = \"impostazioni\" Or icona = \"1\" Then Ret";
if ((_icona).equals("impostazioni") || (_icona).equals("1")) { 
if (true) return anywheresoftware.b4a.keywords.Common.Chr((int) (0xe8b8));};
 //BA.debugLineNum = 306;BA.debugLine="If icona = \"orario\" Or icona = \"2\" Then Return Ch";
if ((_icona).equals("orario") || (_icona).equals("2")) { 
if (true) return anywheresoftware.b4a.keywords.Common.Chr((int) (0xe916));};
 //BA.debugLineNum = 307;BA.debugLine="If icona = \"informazioni\" Or icona = \"3\" Then Ret";
if ((_icona).equals("informazioni") || (_icona).equals("3")) { 
if (true) return anywheresoftware.b4a.keywords.Common.Chr((int) (0xe887));};
 //BA.debugLineNum = 308;BA.debugLine="If icona = \"avvisi\" Or icona = \"4\" Then Return Ch";
if ((_icona).equals("avvisi") || (_icona).equals("4")) { 
if (true) return anywheresoftware.b4a.keywords.Common.Chr((int) (0xe7f7));};
 //BA.debugLineNum = 309;BA.debugLine="If icona = \"circolari\" Or icona = \"5\" Then Return";
if ((_icona).equals("circolari") || (_icona).equals("5")) { 
if (true) return anywheresoftware.b4a.keywords.Common.Chr((int) (0xe873));};
 //BA.debugLineNum = 310;BA.debugLine="If icona = \"notizie\" Or icona = \"6\" Then Return C";
if ((_icona).equals("notizie") || (_icona).equals("6")) { 
if (true) return anywheresoftware.b4a.keywords.Common.Chr((int) (0xe8b0));};
 //BA.debugLineNum = 311;BA.debugLine="If icona = \"preferiti\" Or icona = \"7\" Then Return";
if ((_icona).equals("preferiti") || (_icona).equals("7")) { 
if (true) return anywheresoftware.b4a.keywords.Common.Chr((int) (0xe866));};
 //BA.debugLineNum = 312;BA.debugLine="If icona = \"ricerca\" Or icona = \"8\" Then Return C";
if ((_icona).equals("ricerca") || (_icona).equals("8")) { 
if (true) return anywheresoftware.b4a.keywords.Common.Chr((int) (0xe8b6));};
 //BA.debugLineNum = 313;BA.debugLine="If icona = \"ricarica\" Or icona = \"9\" Then Return";
if ((_icona).equals("ricarica") || (_icona).equals("9")) { 
if (true) return anywheresoftware.b4a.keywords.Common.Chr((int) (0xe5d5));};
 //BA.debugLineNum = 314;BA.debugLine="If icona = \"pannello\" Or icona = \"10\" Then Return";
if ((_icona).equals("pannello") || (_icona).equals("10")) { 
if (true) return anywheresoftware.b4a.keywords.Common.Chr((int) (0xe0b8));};
 //BA.debugLineNum = 315;BA.debugLine="If icona = \"niente\" Or icona = \"11\" Then Return C";
if ((_icona).equals("niente") || (_icona).equals("11")) { 
if (true) return anywheresoftware.b4a.keywords.Common.Chr((int) (0xe644));};
 //BA.debugLineNum = 316;BA.debugLine="If icona = \"aggiungi\" Then Return Chr(0xE148)";
if ((_icona).equals("aggiungi")) { 
if (true) return anywheresoftware.b4a.keywords.Common.Chr((int) (0xe148));};
 //BA.debugLineNum = 318;BA.debugLine="Return \"\"";
if (true) return BA.ObjectToChar("");
 //BA.debugLineNum = 319;BA.debugLine="End Sub";
return '\0';
}
public static String  _dasezioneatitolo(anywheresoftware.b4a.BA _ba,String _icona) throws Exception{
 //BA.debugLineNum = 321;BA.debugLine="Sub DaSezioneaTitolo(icona As String) As String";
 //BA.debugLineNum = 322;BA.debugLine="If icona = \"impostazioni\" Or icona = \"1\" Then Ret";
if ((_icona).equals("impostazioni") || (_icona).equals("1")) { 
if (true) return "Impostazioni";};
 //BA.debugLineNum = 323;BA.debugLine="If icona = \"orario\" Or icona = \"2\" Then Return \"O";
if ((_icona).equals("orario") || (_icona).equals("2")) { 
if (true) return "Orario";};
 //BA.debugLineNum = 324;BA.debugLine="If icona = \"informazioni\" Or icona = \"3\" Then Ret";
if ((_icona).equals("informazioni") || (_icona).equals("3")) { 
if (true) return "Informazioni";};
 //BA.debugLineNum = 325;BA.debugLine="If icona = \"avvisi\" Or icona = \"4\" Then Return \"A";
if ((_icona).equals("avvisi") || (_icona).equals("4")) { 
if (true) return "Avvisi";};
 //BA.debugLineNum = 326;BA.debugLine="If icona = \"circolari\" Or icona = \"5\" Then Return";
if ((_icona).equals("circolari") || (_icona).equals("5")) { 
if (true) return "Circolari";};
 //BA.debugLineNum = 327;BA.debugLine="If icona = \"notizie\" Or icona = \"6\" Then Return \"";
if ((_icona).equals("notizie") || (_icona).equals("6")) { 
if (true) return "Notizie";};
 //BA.debugLineNum = 328;BA.debugLine="If icona = \"preferiti\" Or icona = \"7\" Then Return";
if ((_icona).equals("preferiti") || (_icona).equals("7")) { 
if (true) return "Preferiti";};
 //BA.debugLineNum = 329;BA.debugLine="If icona = \"ricerca\" Or icona = \"8\" Then Return \"";
if ((_icona).equals("ricerca") || (_icona).equals("8")) { 
if (true) return "Ricerca";};
 //BA.debugLineNum = 330;BA.debugLine="If icona = \"ricarica\" Or icona = \"9\" Then Return";
if ((_icona).equals("ricarica") || (_icona).equals("9")) { 
if (true) return "Ricarica";};
 //BA.debugLineNum = 331;BA.debugLine="If icona = \"pannello\" Or icona = \"10\" Then Return";
if ((_icona).equals("pannello") || (_icona).equals("10")) { 
if (true) return "Pannello";};
 //BA.debugLineNum = 332;BA.debugLine="If icona = \"niente\" Or icona = \"11\" Then Return \"";
if ((_icona).equals("niente") || (_icona).equals("11")) { 
if (true) return "";};
 //BA.debugLineNum = 333;BA.debugLine="If icona = \"aggiungi\" Then Return \"Aggiungi\"";
if ((_icona).equals("aggiungi")) { 
if (true) return "Aggiungi";};
 //BA.debugLineNum = 335;BA.debugLine="Return \"\"";
if (true) return "";
 //BA.debugLineNum = 336;BA.debugLine="End Sub";
return "";
}
public static String  _decodeversion(anywheresoftware.b4a.BA _ba,String _versione) throws Exception{
String _versionw = "";
 //BA.debugLineNum = 98;BA.debugLine="Sub DecodeVersion (versione As String) As String";
 //BA.debugLineNum = 99;BA.debugLine="Dim versionw As String = Regex.Replace(\"\\d\",versi";
_versionw = anywheresoftware.b4a.keywords.Common.Regex.Replace("\\d",_versione,"$0.");
 //BA.debugLineNum = 100;BA.debugLine="versionw = versionw.SubString2(0, versionw.Length";
_versionw = _versionw.substring((int) (0),(int) (_versionw.length()-1));
 //BA.debugLineNum = 101;BA.debugLine="If versionw.EndsWith(\"0\") Then versionw = version";
if (_versionw.endsWith("0")) { 
_versionw = _versionw.substring((int) (0),(int) (_versionw.length()-2));};
 //BA.debugLineNum = 102;BA.debugLine="Return versionw";
if (true) return _versionw;
 //BA.debugLineNum = 103;BA.debugLine="End Sub";
return "";
}
public static boolean  _deletecustomsettings(anywheresoftware.b4a.BA _ba,String _settingfile,String _setting) throws Exception{
anywheresoftware.b4a.objects.collections.List _hei = null;
int _line = 0;
String _letta = "";
 //BA.debugLineNum = 240;BA.debugLine="Sub DeleteCustomSettings (settingfile As String, s";
 //BA.debugLineNum = 241;BA.debugLine="If settingfile = \"\" Then settingfile = \"settings\"";
if ((_settingfile).equals("")) { 
_settingfile = "settings";};
 //BA.debugLineNum = 242;BA.debugLine="If File.Exists(File.DirInternal, settingfile) = F";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_settingfile)==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 243;BA.debugLine="Dim hei As List = File.ReadList(File.DirInternal,";
_hei = new anywheresoftware.b4a.objects.collections.List();
_hei = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_settingfile);
 //BA.debugLineNum = 244;BA.debugLine="For line = 0 To hei.Size - 1";
{
final int step4 = 1;
final int limit4 = (int) (_hei.getSize()-1);
_line = (int) (0) ;
for (;_line <= limit4 ;_line = _line + step4 ) {
 //BA.debugLineNum = 245;BA.debugLine="Dim letta As String = hei.Get(line)";
_letta = BA.ObjectToString(_hei.Get(_line));
 //BA.debugLineNum = 246;BA.debugLine="If letta.Contains(setting & \"=\") Then";
if (_letta.contains(_setting+"=")) { 
 //BA.debugLineNum = 247;BA.debugLine="hei.RemoveAt(line)";
_hei.RemoveAt(_line);
 //BA.debugLineNum = 248;BA.debugLine="File.WriteList(File.DirInternal, settingfile, h";
anywheresoftware.b4a.keywords.Common.File.WriteList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_settingfile,_hei);
 //BA.debugLineNum = 249;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 };
 }
};
 //BA.debugLineNum = 252;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 253;BA.debugLine="End Sub";
return false;
}
public static String  _determineofflinetitle(anywheresoftware.b4a.BA _ba,String _url) throws Exception{
anywheresoftware.b4a.objects.collections.List _titolo = null;
anywheresoftware.b4a.objects.collections.List _titolo2 = null;
 //BA.debugLineNum = 163;BA.debugLine="Sub DetermineOfflineTitle(url As String) As String";
 //BA.debugLineNum = 164;BA.debugLine="Try";
try { //BA.debugLineNum = 165;BA.debugLine="url = url.Replace(Main.veryurl, \"\")";
_url = _url.replace(mostCurrent._main._veryurl /*String*/ ,"");
 //BA.debugLineNum = 166;BA.debugLine="Dim titolo As List = Regex.Split(\"/\",url)";
_titolo = new anywheresoftware.b4a.objects.collections.List();
_titolo = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("/",_url));
 //BA.debugLineNum = 167;BA.debugLine="If titolo.Size > 1 Then";
if (_titolo.getSize()>1) { 
 //BA.debugLineNum = 168;BA.debugLine="Dim titolo2 As List = Regex.Split(\"-\",titolo.Ge";
_titolo2 = new anywheresoftware.b4a.objects.collections.List();
_titolo2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("-",BA.ObjectToString(_titolo.Get((int) (1)))));
 }else {
 //BA.debugLineNum = 170;BA.debugLine="Dim titolo2 As List = Regex.Split(\"-\",titolo.Ge";
_titolo2 = new anywheresoftware.b4a.objects.collections.List();
_titolo2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("-",BA.ObjectToString(_titolo.Get((int) (0)))));
 };
 //BA.debugLineNum = 172;BA.debugLine="Return titolo2.Get(0) & \".html\"";
if (true) return BA.ObjectToString(_titolo2.Get((int) (0)))+".html";
 } 
       catch (Exception e11) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e11); //BA.debugLineNum = 174;BA.debugLine="Log(\"Errore determinazione testo Offline!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("410092555","Errore determinazione testo Offline!",0);
 //BA.debugLineNum = 175;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("410092556",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(_ba)),0);
 //BA.debugLineNum = 176;BA.debugLine="Return \"errortitle.html\"";
if (true) return "errortitle.html";
 };
 //BA.debugLineNum = 178;BA.debugLine="End Sub";
return "";
}
public static String  _freezeorientation(anywheresoftware.b4a.BA _ba) throws Exception{
int _orient = 0;
 //BA.debugLineNum = 367;BA.debugLine="Sub FreezeOrientation";
 //BA.debugLineNum = 368;BA.debugLine="Dim Orient As Int";
_orient = 0;
 //BA.debugLineNum = 369;BA.debugLine="Select GetOrientation";
switch (BA.switchObjectToInt(_getorientation(_ba),(int) (0),(int) (1),(int) (2),(int) (3))) {
case 0: {
 //BA.debugLineNum = 371;BA.debugLine="Orient = 1            'Portrait";
_orient = (int) (1);
 break; }
case 1: {
 //BA.debugLineNum = 373;BA.debugLine="Orient = 0            'Landscape";
_orient = (int) (0);
 break; }
case 2: {
 //BA.debugLineNum = 375;BA.debugLine="Orient = 9            'Reverse Portrait";
_orient = (int) (9);
 break; }
case 3: {
 //BA.debugLineNum = 377;BA.debugLine="Orient = 8            'Reverse Landscape";
_orient = (int) (8);
 break; }
}
;
 //BA.debugLineNum = 379;BA.debugLine="p.SetScreenOrientation(Orient)";
_p.SetScreenOrientation((_ba.processBA == null ? _ba : _ba.processBA),_orient);
 //BA.debugLineNum = 380;BA.debugLine="End Sub";
return "";
}
public static int  _getorientation(anywheresoftware.b4a.BA _ba) throws Exception{
anywheresoftware.b4a.agraham.reflection.Reflection _r = null;
 //BA.debugLineNum = 382;BA.debugLine="Sub GetOrientation As Int";
 //BA.debugLineNum = 383;BA.debugLine="Dim r As Reflector";
_r = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 384;BA.debugLine="r.Target = r.GetContext";
_r.Target = (Object)(_r.GetContext((_ba.processBA == null ? _ba : _ba.processBA)));
 //BA.debugLineNum = 385;BA.debugLine="r.Target = r.RunMethod2(\"getSystemService\", \"wind";
_r.Target = _r.RunMethod2("getSystemService","window","java.lang.String");
 //BA.debugLineNum = 386;BA.debugLine="r.Target = r.RunMethod(\"getDefaultDisplay\")";
_r.Target = _r.RunMethod("getDefaultDisplay");
 //BA.debugLineNum = 387;BA.debugLine="Return r.RunMethod(\"getRotation\")";
if (true) return (int)(BA.ObjectToNumber(_r.RunMethod("getRotation")));
 //BA.debugLineNum = 388;BA.debugLine="End Sub";
return 0;
}
public static String  _ottienidescrizione(anywheresoftware.b4a.BA _ba,String _testo) throws Exception{
anywheresoftware.b4a.objects.collections.List _description1 = null;
anywheresoftware.b4a.objects.collections.List _description2 = null;
anywheresoftware.b4a.objects.collections.List _description3 = null;
String _valore = "";
int _i = 0;
anywheresoftware.b4a.objects.collections.List _description4 = null;
int _y = 0;
anywheresoftware.b4a.objects.collections.List _tempy = null;
 //BA.debugLineNum = 5;BA.debugLine="Sub OttieniDescrizione(testo As String) As String";
 //BA.debugLineNum = 6;BA.debugLine="Try";
try { //BA.debugLineNum = 7;BA.debugLine="testo = testo.Replace(\"<div>\",\"<p>\")";
_testo = _testo.replace("<div>","<p>");
 //BA.debugLineNum = 8;BA.debugLine="testo = testo.Replace(\"</div>\",\"</p>\")";
_testo = _testo.replace("</div>","</p>");
 //BA.debugLineNum = 9;BA.debugLine="testo = testo.Replace(\"&nbsp;\",\"\")";
_testo = _testo.replace("&nbsp;","");
 //BA.debugLineNum = 10;BA.debugLine="Dim description1 As List = Regex.Split(\"<!\\[CDAT";
_description1 = new anywheresoftware.b4a.objects.collections.List();
_description1 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<!\\[CDATA\\[",_testo));
 //BA.debugLineNum = 11;BA.debugLine="Dim description2 As List = Regex.Split(\"\\]\\]>\",";
_description2 = new anywheresoftware.b4a.objects.collections.List();
_description2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\]\\]>",BA.ObjectToString(_description1.Get((int) (1)))));
 //BA.debugLineNum = 12;BA.debugLine="Dim description3 As List = Regex.Split(\"<p>\", de";
_description3 = new anywheresoftware.b4a.objects.collections.List();
_description3 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<p>",BA.ObjectToString(_description2.Get((int) (0)))));
 //BA.debugLineNum = 13;BA.debugLine="Dim valore As String = \"\"";
_valore = "";
 //BA.debugLineNum = 14;BA.debugLine="For i = 0 To description3.Size - 1";
{
final int step9 = 1;
final int limit9 = (int) (_description3.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit9 ;_i = _i + step9 ) {
 //BA.debugLineNum = 15;BA.debugLine="Dim description4 As List = Regex.Split(\"</p>\",";
_description4 = new anywheresoftware.b4a.objects.collections.List();
_description4 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</p>",BA.ObjectToString(_description3.Get(_i))));
 //BA.debugLineNum = 17;BA.debugLine="For y = 0 To description4.Size - 1";
{
final int step11 = 1;
final int limit11 = (int) (_description4.getSize()-1);
_y = (int) (0) ;
for (;_y <= limit11 ;_y = _y + step11 ) {
 //BA.debugLineNum = 19;BA.debugLine="Dim tempy As List = Regex.Split(\"<img src=\"\"\",";
_tempy = new anywheresoftware.b4a.objects.collections.List();
_tempy = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<img src=\"",BA.ObjectToString(_description4.Get(_y))));
 //BA.debugLineNum = 20;BA.debugLine="If tempy.Size - 1 = 0 Then valore = valore & d";
if (_tempy.getSize()-1==0) { 
_valore = _valore+BA.ObjectToString(_description4.Get(_y));};
 }
};
 }
};
 //BA.debugLineNum = 24;BA.debugLine="valore = RemoveTags(valore)";
_valore = _removetags(_ba,_valore);
 //BA.debugLineNum = 25;BA.debugLine="Return valore.Trim";
if (true) return _valore.trim();
 } 
       catch (Exception e19) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e19); //BA.debugLineNum = 27;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("49568278",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(_ba)),0);
 //BA.debugLineNum = 28;BA.debugLine="Log(\"Errore Ottenimento descrizione Articolo: \"";
anywheresoftware.b4a.keywords.Common.LogImpl("49568279","Errore Ottenimento descrizione Articolo: "+_testo,0);
 //BA.debugLineNum = 29;BA.debugLine="Return \"Nessuna descrizione disponibile per ques";
if (true) return "Nessuna descrizione disponibile per quest'articolo.";
 };
 //BA.debugLineNum = 31;BA.debugLine="End Sub";
return "";
}
public static String  _ottieniimmagine(anywheresoftware.b4a.BA _ba,String _testo) throws Exception{
anywheresoftware.b4a.objects.collections.List _description1 = null;
anywheresoftware.b4a.objects.collections.List _description2 = null;
anywheresoftware.b4a.objects.collections.List _description3 = null;
String _valore = "";
int _i = 0;
anywheresoftware.b4a.objects.collections.List _description4 = null;
int _y = 0;
anywheresoftware.b4a.objects.collections.List _tempy = null;
anywheresoftware.b4a.objects.collections.List _ottenuto = null;
 //BA.debugLineNum = 33;BA.debugLine="Sub OttieniImmagine(testo As String) As String";
 //BA.debugLineNum = 34;BA.debugLine="Try";
try { //BA.debugLineNum = 35;BA.debugLine="testo = testo.Replace(\"<div>\",\"<p>\")";
_testo = _testo.replace("<div>","<p>");
 //BA.debugLineNum = 36;BA.debugLine="testo = testo.Replace(\"</div>\",\"</p>\")";
_testo = _testo.replace("</div>","</p>");
 //BA.debugLineNum = 37;BA.debugLine="Dim description1 As List = Regex.Split(\"<!\\[CDAT";
_description1 = new anywheresoftware.b4a.objects.collections.List();
_description1 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<!\\[CDATA\\[",_testo));
 //BA.debugLineNum = 38;BA.debugLine="Dim description2 As List = Regex.Split(\"\\]\\]>\",";
_description2 = new anywheresoftware.b4a.objects.collections.List();
_description2 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\\]\\]>",BA.ObjectToString(_description1.Get((int) (1)))));
 //BA.debugLineNum = 39;BA.debugLine="Dim description3 As List = Regex.Split(\"<p>\", de";
_description3 = new anywheresoftware.b4a.objects.collections.List();
_description3 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<p>",BA.ObjectToString(_description2.Get((int) (0)))));
 //BA.debugLineNum = 40;BA.debugLine="Dim valore As String = \"\"";
_valore = "";
 //BA.debugLineNum = 41;BA.debugLine="For i = 0 To description3.Size - 1";
{
final int step8 = 1;
final int limit8 = (int) (_description3.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit8 ;_i = _i + step8 ) {
 //BA.debugLineNum = 42;BA.debugLine="Dim description4 As List = Regex.Split(\"</p>\",";
_description4 = new anywheresoftware.b4a.objects.collections.List();
_description4 = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("</p>",BA.ObjectToString(_description3.Get(_i))));
 //BA.debugLineNum = 44;BA.debugLine="For y = 0 To description4.Size - 1";
{
final int step10 = 1;
final int limit10 = (int) (_description4.getSize()-1);
_y = (int) (0) ;
for (;_y <= limit10 ;_y = _y + step10 ) {
 //BA.debugLineNum = 46;BA.debugLine="Dim tempy As List = Regex.Split(\"<img src=\"\"\",";
_tempy = new anywheresoftware.b4a.objects.collections.List();
_tempy = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<img src=\"",BA.ObjectToString(_description4.Get(_y))));
 //BA.debugLineNum = 47;BA.debugLine="If tempy.Size - 1 > 0 Then";
if (_tempy.getSize()-1>0) { 
 //BA.debugLineNum = 48;BA.debugLine="Dim ottenuto As List = Regex.Split(\"<img src=";
_ottenuto = new anywheresoftware.b4a.objects.collections.List();
_ottenuto = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("<img src=\"",BA.ObjectToString(_description4.Get(_y))));
 //BA.debugLineNum = 49;BA.debugLine="Dim tempy As List = Regex.Split(\"\"\" alt=\"\"\",";
_tempy = new anywheresoftware.b4a.objects.collections.List();
_tempy = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split("\" alt=\"",BA.ObjectToString(_ottenuto.Get((int) (1)))));
 //BA.debugLineNum = 50;BA.debugLine="valore = tempy.Get(0)";
_valore = BA.ObjectToString(_tempy.Get((int) (0)));
 //BA.debugLineNum = 51;BA.debugLine="Return valore";
if (true) return _valore;
 //BA.debugLineNum = 52;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 }
};
 //BA.debugLineNum = 57;BA.debugLine="Return valore";
if (true) return _valore;
 } 
       catch (Exception e23) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e23); //BA.debugLineNum = 60;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("49633819",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(_ba)),0);
 //BA.debugLineNum = 61;BA.debugLine="Log(\"Errore Ottenimento immagine Articolo: \" & t";
anywheresoftware.b4a.keywords.Common.LogImpl("49633820","Errore Ottenimento immagine Articolo: "+_testo,0);
 //BA.debugLineNum = 62;BA.debugLine="Return \"\"";
if (true) return "";
 };
 //BA.debugLineNum = 64;BA.debugLine="End Sub";
return "";
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Dim p As Phone";
_p = new anywheresoftware.b4a.phone.Phone();
 //BA.debugLineNum = 3;BA.debugLine="End Sub";
return "";
}
public static String  _readcustomsettings(anywheresoftware.b4a.BA _ba,String _settingfile,String _setting) throws Exception{
anywheresoftware.b4a.objects.collections.List _strlinea = null;
int _line = 0;
String _letta = "";
 //BA.debugLineNum = 195;BA.debugLine="Sub ReadCustomSettings (settingfile As String, set";
 //BA.debugLineNum = 196;BA.debugLine="If settingfile = \"\" Then settingfile = \"settings\"";
if ((_settingfile).equals("")) { 
_settingfile = "settings";};
 //BA.debugLineNum = 197;BA.debugLine="Try";
try { //BA.debugLineNum = 198;BA.debugLine="If File.Exists(File.DirInternal, settingfile) Th";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_settingfile)) { 
 //BA.debugLineNum = 199;BA.debugLine="If setting.Replace(\" \", \"\") = \"\" Then";
if ((_setting.replace(" ","")).equals("")) { 
 //BA.debugLineNum = 200;BA.debugLine="Return File.ReadString(File.DirInternal, setti";
if (true) return anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_settingfile);
 }else {
 //BA.debugLineNum = 202;BA.debugLine="Dim strLinea As List = File.ReadList(File.DirI";
_strlinea = new anywheresoftware.b4a.objects.collections.List();
_strlinea = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_settingfile);
 //BA.debugLineNum = 203;BA.debugLine="For line = 0 To strLinea.Size - 1";
{
final int step8 = 1;
final int limit8 = (int) (_strlinea.getSize()-1);
_line = (int) (0) ;
for (;_line <= limit8 ;_line = _line + step8 ) {
 //BA.debugLineNum = 204;BA.debugLine="Dim letta As String = strLinea.Get(line)";
_letta = BA.ObjectToString(_strlinea.Get(_line));
 //BA.debugLineNum = 205;BA.debugLine="If letta.Contains(setting & \"=\") Then";
if (_letta.contains(_setting+"=")) { 
 //BA.debugLineNum = 206;BA.debugLine="Return letta.Replace(setting & \"=\", \"\").Trim";
if (true) return _letta.replace(_setting+"=","").trim();
 };
 }
};
 };
 };
 } 
       catch (Exception e17) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e17); //BA.debugLineNum = 212;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("410223633",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(_ba)),0);
 //BA.debugLineNum = 213;BA.debugLine="Log(\"Errore lettura Impostazioni!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("410223634","Errore lettura Impostazioni!",0);
 };
 //BA.debugLineNum = 216;BA.debugLine="Return \"\"";
if (true) return "";
 //BA.debugLineNum = 217;BA.debugLine="End Sub";
return "";
}
public static String  _releaseorientation(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 390;BA.debugLine="Sub ReleaseOrientation";
 //BA.debugLineNum = 391;BA.debugLine="p.SetScreenOrientation(-1)";
_p.SetScreenOrientation((_ba.processBA == null ? _ba : _ba.processBA),(int) (-1));
 //BA.debugLineNum = 392;BA.debugLine="End Sub";
return "";
}
public static String  _removetags(anywheresoftware.b4a.BA _ba,String _text) throws Exception{
String _pattern = "";
String _replacement = "";
anywheresoftware.b4a.keywords.Regex.MatcherWrapper _m = null;
anywheresoftware.b4a.agraham.reflection.Reflection _r = null;
 //BA.debugLineNum = 114;BA.debugLine="Public Sub RemoveTags(Text As String) As String";
 //BA.debugLineNum = 116;BA.debugLine="Text = Text.Replace(\"&nbsp;\", CRLF)";
_text = _text.replace("&nbsp;",anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 117;BA.debugLine="Dim Pattern, Replacement As String";
_pattern = "";
_replacement = "";
 //BA.debugLineNum = 118;BA.debugLine="Dim m As Matcher";
_m = new anywheresoftware.b4a.keywords.Regex.MatcherWrapper();
 //BA.debugLineNum = 120;BA.debugLine="Pattern = \"<[^>]*>\"";
_pattern = "<[^>]*>";
 //BA.debugLineNum = 121;BA.debugLine="Replacement = \" \"";
_replacement = " ";
 //BA.debugLineNum = 123;BA.debugLine="m = Regex.Matcher2(Pattern, Regex.CASE_INSENSITIV";
_m = anywheresoftware.b4a.keywords.Common.Regex.Matcher2(_pattern,anywheresoftware.b4a.keywords.Common.Regex.CASE_INSENSITIVE,_text);
 //BA.debugLineNum = 125;BA.debugLine="Dim r As Reflector";
_r = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 127;BA.debugLine="r.Target = m";
_r.Target = (Object)(_m.getObject());
 //BA.debugLineNum = 129;BA.debugLine="Return r.RunMethod2(\"replaceAll\", Replacement, \"j";
if (true) return BA.ObjectToString(_r.RunMethod2("replaceAll",_replacement,"java.lang.String"));
 //BA.debugLineNum = 131;BA.debugLine="End Sub";
return "";
}
public static String  _rimuovi_preferito(anywheresoftware.b4a.BA _ba,String _indirizzo) throws Exception{
String[] _dividi = null;
anywheresoftware.b4a.objects.collections.List _strlinea = null;
int _line = 0;
 //BA.debugLineNum = 66;BA.debugLine="Sub Rimuovi_Preferito(indirizzo As String)";
 //BA.debugLineNum = 67;BA.debugLine="Dim dividi() As String = Regex.Split(\"\\|\",indiriz";
_dividi = anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",_indirizzo);
 //BA.debugLineNum = 68;BA.debugLine="File.Delete(File.DirInternal, DetermineOfflineTit";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_determineofflinetitle(_ba,_dividi[(int) (0)]));
 //BA.debugLineNum = 70;BA.debugLine="Dim strLinea As List = File.ReadList(File.DirInte";
_strlinea = new anywheresoftware.b4a.objects.collections.List();
_strlinea = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites");
 //BA.debugLineNum = 71;BA.debugLine="For line = 1 To strLinea.Size";
{
final int step4 = 1;
final int limit4 = _strlinea.getSize();
_line = (int) (1) ;
for (;_line <= limit4 ;_line = _line + step4 ) {
 //BA.debugLineNum = 72;BA.debugLine="Try";
try { //BA.debugLineNum = 73;BA.debugLine="If strLinea.Get(line - 1) = indirizzo Then";
if ((_strlinea.Get((int) (_line-1))).equals((Object)(_indirizzo))) { 
 //BA.debugLineNum = 74;BA.debugLine="strLinea.RemoveAt(line - 1)";
_strlinea.RemoveAt((int) (_line-1));
 //BA.debugLineNum = 75;BA.debugLine="Try";
try { //BA.debugLineNum = 76;BA.debugLine="File.WriteList(File.DirInternal,\"favourites\",";
anywheresoftware.b4a.keywords.Common.File.WriteList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"favourites",_strlinea);
 } 
       catch (Exception e11) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e11); //BA.debugLineNum = 78;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("49699340",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(_ba)),0);
 };
 };
 } 
       catch (Exception e15) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e15); //BA.debugLineNum = 82;BA.debugLine="Log(\"Errore durante la rimozione del Preferito\"";
anywheresoftware.b4a.keywords.Common.LogImpl("49699344","Errore durante la rimozione del Preferito",0);
 //BA.debugLineNum = 83;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("49699345",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(_ba)),0);
 };
 }
};
 //BA.debugLineNum = 86;BA.debugLine="Return";
if (true) return "";
 //BA.debugLineNum = 87;BA.debugLine="End Sub";
return "";
}
public static String  _rimuoviacapo(anywheresoftware.b4a.BA _ba,String _testo) throws Exception{
 //BA.debugLineNum = 358;BA.debugLine="Sub RimuoviACapo(Testo As String) As String";
 //BA.debugLineNum = 359;BA.debugLine="Testo = Testo.Trim";
_testo = _testo.trim();
 //BA.debugLineNum = 360;BA.debugLine="Testo = Testo.Replace(CRLF, \"\")";
_testo = _testo.replace(anywheresoftware.b4a.keywords.Common.CRLF,"");
 //BA.debugLineNum = 361;BA.debugLine="Testo = Testo.Replace(Chr(10), \" \")";
_testo = _testo.replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (10)))," ");
 //BA.debugLineNum = 362;BA.debugLine="Testo = Testo.Replace(Chr(13), \" \")";
_testo = _testo.replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (13)))," ");
 //BA.debugLineNum = 364;BA.debugLine="Return Testo";
if (true) return _testo;
 //BA.debugLineNum = 365;BA.debugLine="End Sub";
return "";
}
public static String  _setcolorstatelist(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.LabelWrapper _btn,int _pressed,int _enabled) throws Exception{
int[][] _states = null;
anywheresoftware.b4j.object.JavaObject _csl = null;
anywheresoftware.b4j.object.JavaObject _b1 = null;
 //BA.debugLineNum = 348;BA.debugLine="Sub SetColorStateList(Btn As Label,Pressed As Int,";
 //BA.debugLineNum = 349;BA.debugLine="Dim States(2,1) As Int";
_states = new int[(int) (2)][];
{
int d0 = _states.length;
int d1 = (int) (1);
for (int i0 = 0;i0 < d0;i0++) {
_states[i0] = new int[d1];
}
}
;
 //BA.debugLineNum = 350;BA.debugLine="States(0,0) = 16842919    'Pressed";
_states[(int) (0)][(int) (0)] = (int) (16842919);
 //BA.debugLineNum = 351;BA.debugLine="States(1,0) = 16842910    'Enabled";
_states[(int) (1)][(int) (0)] = (int) (16842910);
 //BA.debugLineNum = 352;BA.debugLine="Dim CSL As JavaObject";
_csl = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 353;BA.debugLine="CSL.InitializeNewInstance(\"android.content.res.Co";
_csl.InitializeNewInstance("android.content.res.ColorStateList",new Object[]{(Object)(_states),(Object)(new int[]{_pressed,_enabled})});
 //BA.debugLineNum = 354;BA.debugLine="Dim B1 As JavaObject = Btn";
_b1 = new anywheresoftware.b4j.object.JavaObject();
_b1.setObject((java.lang.Object)(_btn.getObject()));
 //BA.debugLineNum = 355;BA.debugLine="B1.RunMethod(\"setTextColor\",Array As Object(CSL))";
_b1.RunMethod("setTextColor",new Object[]{(Object)(_csl.getObject())});
 //BA.debugLineNum = 356;BA.debugLine="End Sub";
return "";
}
public static String  _setstatusbarcolor(anywheresoftware.b4a.BA _ba,int _clr,anywheresoftware.b4a.objects.ActivityWrapper _act) throws Exception{
anywheresoftware.b4j.object.JavaObject _jo = null;
anywheresoftware.b4j.object.JavaObject _window = null;
 //BA.debugLineNum = 289;BA.debugLine="Sub SetStatusBarColor(clr As Int, Act As Activity)";
 //BA.debugLineNum = 290;BA.debugLine="If p.SdkVersion >= 21 Then";
if (_p.getSdkVersion()>=21) { 
 //BA.debugLineNum = 291;BA.debugLine="Dim jo As JavaObject";
_jo = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 292;BA.debugLine="jo.InitializeContext";
_jo.InitializeContext((_ba.processBA == null ? _ba : _ba.processBA));
 //BA.debugLineNum = 293;BA.debugLine="Dim window As JavaObject = jo.RunMethodJO(\"getWi";
_window = new anywheresoftware.b4j.object.JavaObject();
_window = _jo.RunMethodJO("getWindow",(Object[])(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 294;BA.debugLine="window.RunMethod(\"addFlags\", Array (0x80000000))";
_window.RunMethod("addFlags",new Object[]{(Object)(0x80000000)});
 //BA.debugLineNum = 295;BA.debugLine="window.RunMethod(\"clearFlags\", Array (0x04000000";
_window.RunMethod("clearFlags",new Object[]{(Object)(0x04000000)});
 //BA.debugLineNum = 296;BA.debugLine="window.RunMethod(\"setStatusBarColor\", Array(clr)";
_window.RunMethod("setStatusBarColor",new Object[]{(Object)(_clr)});
 };
 //BA.debugLineNum = 298;BA.debugLine="If p.SdkVersion >= 23 Then";
if (_p.getSdkVersion()>=23) { 
 //BA.debugLineNum = 299;BA.debugLine="jo = Act";
_jo.setObject((java.lang.Object)(_act.getObject()));
 //BA.debugLineNum = 300;BA.debugLine="jo.RunMethod(\"setSystemUiVisibility\", Array(8192";
_jo.RunMethod("setSystemUiVisibility",new Object[]{(Object)(8192)});
 };
 //BA.debugLineNum = 302;BA.debugLine="End Sub";
return "";
}
public static String  _traducidatarss(anywheresoftware.b4a.BA _ba,String _testo) throws Exception{
anywheresoftware.b4a.objects.collections.List _testi = null;
String _test = "";
 //BA.debugLineNum = 133;BA.debugLine="Sub TraduciDataRSS(Testo As String) As String";
 //BA.debugLineNum = 135;BA.debugLine="Testo = Testo.Replace(\"Mon\",\"Lunedì\")";
_testo = _testo.replace("Mon","Lunedì");
 //BA.debugLineNum = 136;BA.debugLine="Testo = Testo.Replace(\"Tue\",\"Martedì\")";
_testo = _testo.replace("Tue","Martedì");
 //BA.debugLineNum = 137;BA.debugLine="Testo = Testo.Replace(\"Wed\",\"Mercoledì\")";
_testo = _testo.replace("Wed","Mercoledì");
 //BA.debugLineNum = 138;BA.debugLine="Testo = Testo.Replace(\"Thu\",\"Giovedì\")";
_testo = _testo.replace("Thu","Giovedì");
 //BA.debugLineNum = 139;BA.debugLine="Testo = Testo.Replace(\"Fri\",\"Venerdì\")";
_testo = _testo.replace("Fri","Venerdì");
 //BA.debugLineNum = 140;BA.debugLine="Testo = Testo.Replace(\"Sat\",\"Sabato\")";
_testo = _testo.replace("Sat","Sabato");
 //BA.debugLineNum = 141;BA.debugLine="Testo = Testo.Replace(\"Sun\",\"Domenica\")";
_testo = _testo.replace("Sun","Domenica");
 //BA.debugLineNum = 143;BA.debugLine="Dim testi As List = Regex.Split(\",\", Testo)";
_testi = new anywheresoftware.b4a.objects.collections.List();
_testi = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split(",",_testo));
 //BA.debugLineNum = 145;BA.debugLine="Dim Test As String = testi.Get(1)";
_test = BA.ObjectToString(_testi.Get((int) (1)));
 //BA.debugLineNum = 146;BA.debugLine="Test = Test.Replace(\"Jan\",\"Gennaio\")";
_test = _test.replace("Jan","Gennaio");
 //BA.debugLineNum = 147;BA.debugLine="Test = Test.Replace(\"Feb\",\"Febbraio\")";
_test = _test.replace("Feb","Febbraio");
 //BA.debugLineNum = 148;BA.debugLine="Test = Test.Replace(\"Mar\",\"Marzo\")";
_test = _test.replace("Mar","Marzo");
 //BA.debugLineNum = 149;BA.debugLine="Test = Test.Replace(\"Apr\",\"Aprile\")";
_test = _test.replace("Apr","Aprile");
 //BA.debugLineNum = 150;BA.debugLine="Test = Test.Replace(\"May\",\"Maggio\")";
_test = _test.replace("May","Maggio");
 //BA.debugLineNum = 151;BA.debugLine="Test = Test.Replace(\"Jun\",\"Giugno\")";
_test = _test.replace("Jun","Giugno");
 //BA.debugLineNum = 152;BA.debugLine="Test = Test.Replace(\"Jul\",\"Luglio\")";
_test = _test.replace("Jul","Luglio");
 //BA.debugLineNum = 153;BA.debugLine="Test = Test.Replace(\"Aug\",\"Agosto\")";
_test = _test.replace("Aug","Agosto");
 //BA.debugLineNum = 154;BA.debugLine="Test = Test.Replace(\"Sep\",\"Settembre\")";
_test = _test.replace("Sep","Settembre");
 //BA.debugLineNum = 155;BA.debugLine="Test = Test.Replace(\"Oct\",\"Ottobre\")";
_test = _test.replace("Oct","Ottobre");
 //BA.debugLineNum = 156;BA.debugLine="Test = Test.Replace(\"Nov\",\"Novembre\")";
_test = _test.replace("Nov","Novembre");
 //BA.debugLineNum = 157;BA.debugLine="Test = Test.Replace(\"Dec\",\"Dicembre\")";
_test = _test.replace("Dec","Dicembre");
 //BA.debugLineNum = 159;BA.debugLine="Testo = testi.Get(0) & \",\" & Test";
_testo = BA.ObjectToString(_testi.Get((int) (0)))+","+_test;
 //BA.debugLineNum = 160;BA.debugLine="Return Testo";
if (true) return _testo;
 //BA.debugLineNum = 161;BA.debugLine="End Sub";
return "";
}
public static boolean  _writecustomsettings(anywheresoftware.b4a.BA _ba,String _settingfile,String _setting,String _valore) throws Exception{
anywheresoftware.b4a.objects.collections.List _ueue = null;
int _line = 0;
String _letta = "";
 //BA.debugLineNum = 219;BA.debugLine="Sub WriteCustomSettings (settingfile As String, se";
 //BA.debugLineNum = 220;BA.debugLine="If settingfile = \"\" Then settingfile = \"settings\"";
if ((_settingfile).equals("")) { 
_settingfile = "settings";};
 //BA.debugLineNum = 221;BA.debugLine="Dim ueue As List";
_ueue = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 222;BA.debugLine="If ueue.IsInitialized = False Then ueue.Initializ";
if (_ueue.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_ueue.Initialize();};
 //BA.debugLineNum = 223;BA.debugLine="If File.Exists(File.DirInternal, settingfile) The";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_settingfile)) { 
 //BA.debugLineNum = 224;BA.debugLine="ueue = File.ReadList(File.DirInternal, settingfi";
_ueue = anywheresoftware.b4a.keywords.Common.File.ReadList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_settingfile);
 //BA.debugLineNum = 225;BA.debugLine="For line = 0 To ueue.Size - 1";
{
final int step6 = 1;
final int limit6 = (int) (_ueue.getSize()-1);
_line = (int) (0) ;
for (;_line <= limit6 ;_line = _line + step6 ) {
 //BA.debugLineNum = 226;BA.debugLine="Dim letta As String = ueue.Get(line)";
_letta = BA.ObjectToString(_ueue.Get(_line));
 //BA.debugLineNum = 227;BA.debugLine="If letta.Contains(setting & \"=\") Then";
if (_letta.contains(_setting+"=")) { 
 //BA.debugLineNum = 228;BA.debugLine="If letta = setting & \"=\" & valore Then Return";
if ((_letta).equals(_setting+"="+_valore)) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 229;BA.debugLine="ueue.Set(line, setting & \"=\" & valore)";
_ueue.Set(_line,(Object)(_setting+"="+_valore));
 //BA.debugLineNum = 230;BA.debugLine="File.WriteList(File.DirInternal, settingfile,";
anywheresoftware.b4a.keywords.Common.File.WriteList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_settingfile,_ueue);
 //BA.debugLineNum = 231;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 };
 }
};
 };
 //BA.debugLineNum = 235;BA.debugLine="ueue.Add(setting & \"=\" & valore)";
_ueue.Add((Object)(_setting+"="+_valore));
 //BA.debugLineNum = 236;BA.debugLine="File.WriteList(File.DirInternal, settingfile, ueu";
anywheresoftware.b4a.keywords.Common.File.WriteList(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_settingfile,_ueue);
 //BA.debugLineNum = 237;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 238;BA.debugLine="End Sub";
return false;
}
}
