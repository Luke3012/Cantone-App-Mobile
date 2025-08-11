package cantone.appmobile;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class changelog {
private static changelog mostCurrent = new changelog();
public static Object getObject() {
    throw new RuntimeException("Code module does not support this method.");
}
 public anywheresoftware.b4a.keywords.Common __c = null;
public cantone.appmobile.main _main = null;
public cantone.appmobile.starter _starter = null;
public cantone.appmobile.codici _codici = null;
public cantone.appmobile.httputils2service _httputils2service = null;
public cantone.appmobile.mostracondizioni _mostracondizioni = null;
public cantone.appmobile.notifiche_cantone _notifiche_cantone = null;
public cantone.appmobile.visualizza _visualizza = null;
public static String  _getchanges(anywheresoftware.b4a.BA _ba,int _version) throws Exception{
String _testo = "";
int _count = 0;
String _hei = "";
 //BA.debugLineNum = 5;BA.debugLine="Public Sub GetChanges(Version As Int) As String";
 //BA.debugLineNum = 6;BA.debugLine="Try";
try { //BA.debugLineNum = 7;BA.debugLine="Dim Testo As String";
_testo = "";
 //BA.debugLineNum = 8;BA.debugLine="Dim count As Int = 0";
_count = (int) (0);
 //BA.debugLineNum = 9;BA.debugLine="Do While Version < Application.VersionCode";
while (_version<anywheresoftware.b4a.keywords.Common.Application.getVersionCode()) {
 //BA.debugLineNum = 10;BA.debugLine="Version = Version + 1";
_version = (int) (_version+1);
 //BA.debugLineNum = 11;BA.debugLine="Dim hei As String = Testi(Application.VersionCo";
_hei = _testi(_ba,(int) (anywheresoftware.b4a.keywords.Common.Application.getVersionCode()-_count));
 //BA.debugLineNum = 12;BA.debugLine="count = count + 1";
_count = (int) (_count+1);
 //BA.debugLineNum = 13;BA.debugLine="If hei <> \"\" Then Testo = Testo & hei & CRLF";
if ((_hei).equals("") == false) { 
_testo = _testo+_hei+anywheresoftware.b4a.keywords.Common.CRLF;};
 }
;
 //BA.debugLineNum = 16;BA.debugLine="Return Testo.Trim";
if (true) return _testo.trim();
 } 
       catch (Exception e12) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e12); //BA.debugLineNum = 18;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("48323085",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(_ba)),0);
 //BA.debugLineNum = 19;BA.debugLine="Log(\"Errore durante l'ottenimento delle informaz";
anywheresoftware.b4a.keywords.Common.LogImpl("48323086","Errore durante l'ottenimento delle informazioni per il Changelog",0);
 //BA.debugLineNum = 21;BA.debugLine="Return \"\"";
if (true) return "";
 };
 //BA.debugLineNum = 23;BA.debugLine="End Sub";
return "";
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 3;BA.debugLine="End Sub";
return "";
}
public static String  _testi(anywheresoftware.b4a.BA _ba,int _cur) throws Exception{
anywheresoftware.b4a.objects.collections.List _testo = null;
String _test = "";
int _i = 0;
 //BA.debugLineNum = 25;BA.debugLine="Sub Testi(Cur As Int) As String";
 //BA.debugLineNum = 27;BA.debugLine="Dim Testo As List";
_testo = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 28;BA.debugLine="If Testo.IsInitialized = False Then Testo.Initial";
if (_testo.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_testo.Initialize();};
 //BA.debugLineNum = 30;BA.debugLine="Testo.Add(\"Versione \" & Codici.DecodeVersion(Cur)";
_testo.Add((Object)("Versione "+mostCurrent._codici._decodeversion /*String*/ (_ba,BA.NumberToString(_cur))));
 //BA.debugLineNum = 32;BA.debugLine="Select Cur";
switch (_cur) {
case 250: {
 //BA.debugLineNum = 34;BA.debugLine="Testo.Add(\" * Release Stabile\")";
_testo.Add((Object)(" * Release Stabile"));
 break; }
case 252: {
 //BA.debugLineNum = 36;BA.debugLine="Testo.Add(\" * Risolto problema di apertura di a";
_testo.Add((Object)(" * Risolto problema di apertura di alcune circolari"));
 //BA.debugLineNum = 37;BA.debugLine="Testo.Add(\" * Aggiunto supporto per Tablet\")";
_testo.Add((Object)(" * Aggiunto supporto per Tablet"));
 break; }
case 254: {
 //BA.debugLineNum = 39;BA.debugLine="Testo.Add(\" * Migliorate le Prestazioni: adesso";
_testo.Add((Object)(" * Migliorate le Prestazioni: adesso l'App impiega un terzo del tempo per caricare un articolo e l'orario scolastico"));
 //BA.debugLineNum = 40;BA.debugLine="Testo.Add(\" * Migliorato il Layout : in alcune";
_testo.Add((Object)(" * Migliorato il Layout : in alcune occasioni visualizzerai i contenuti con una maggior coerenza nella grafica, sono state eliminate quelle piccole imperfezioni che rendevano l'esperienza meno piacevole"));
 //BA.debugLineNum = 41;BA.debugLine="Testo.Add(\" * Adesso puoi ruotare lo smartphone";
_testo.Add((Object)(" * Adesso puoi ruotare lo smartphone quando utilizzi CantoneAPP"));
 //BA.debugLineNum = 42;BA.debugLine="Testo.Add(\" * Risolti alcuni errori importanti\"";
_testo.Add((Object)(" * Risolti alcuni errori importanti"));
 break; }
case 258: {
 //BA.debugLineNum = 44;BA.debugLine="Testo.Add(\" + Adesso puoi personalizzare le Azi";
_testo.Add((Object)(" + Adesso puoi personalizzare le Azioni Rapide (clicca sull'icona a forma di matita)"));
 //BA.debugLineNum = 45;BA.debugLine="Testo.Add(\" + Puoi adesso decidere (nelle Impos";
_testo.Add((Object)(" + Puoi adesso decidere (nelle Impostazioni) che pagina visualizzare all'avvio di Cantone APP: puoi scegliere tra Pagina Home, Notizie o Orario Scolastico"));
 //BA.debugLineNum = 46;BA.debugLine="Testo.Add(\" * Alcune migliorie\")";
_testo.Add((Object)(" * Alcune migliorie"));
 //BA.debugLineNum = 47;BA.debugLine="Testo.Add(\" * Risolti alcuni bug\")";
_testo.Add((Object)(" * Risolti alcuni bug"));
 break; }
case 259: {
 //BA.debugLineNum = 49;BA.debugLine="Testo.Add(\" * Piccole migliorie\")";
_testo.Add((Object)(" * Piccole migliorie"));
 break; }
case 261: {
 //BA.debugLineNum = 51;BA.debugLine="Testo.Add(\" * Caricamenti ancora più veloci\")";
_testo.Add((Object)(" * Caricamenti ancora più veloci"));
 //BA.debugLineNum = 52;BA.debugLine="Testo.Add(\" + Migliorie nel Pannello Eventi del";
_testo.Add((Object)(" + Migliorie nel Pannello Eventi della Pagine Home: sono mostrate adesso più informazioni"));
 //BA.debugLineNum = 53;BA.debugLine="Testo.Add(\" * E altro che non ricordo..\")";
_testo.Add((Object)(" * E altro che non ricordo.."));
 break; }
case 262: {
 //BA.debugLineNum = 55;BA.debugLine="Testo.Add(\" * Sono stati risolti alcuni errori";
_testo.Add((Object)(" * Sono stati risolti alcuni errori che non permettevano la visualizzazione del Pannello 'Ultimo Avviso' nella Pagina Home"));
 //BA.debugLineNum = 56;BA.debugLine="Testo.Add(\" * Altre ottimizzazioni e migliorame";
_testo.Add((Object)(" * Altre ottimizzazioni e miglioramenti"));
 break; }
case 264: {
 //BA.debugLineNum = 58;BA.debugLine="Testo.Add(\" + E' stato aggiunto un piccolo para";
_testo.Add((Object)(" + E' stato aggiunto un piccolo paragrafo che mostra un'anteprima del contenuto dell'articolo"));
 //BA.debugLineNum = 59;BA.debugLine="Testo.Add(\" + Sono state aggiunte le notifiche";
_testo.Add((Object)(" + Sono state aggiunte le notifiche per la sezione Eventi"));
 //BA.debugLineNum = 60;BA.debugLine="Testo.Add(\" * E' stata migliorata la gestione d";
_testo.Add((Object)(" * E' stata migliorata la gestione delle opzioni delle Notifiche: adesso puoi disattivarle con un tocco!"));
 //BA.debugLineNum = 61;BA.debugLine="Testo.Add(\" * Migliorato il layout degli elemen";
_testo.Add((Object)(" * Migliorato il layout degli elementi"));
 break; }
case 265: {
 //BA.debugLineNum = 63;BA.debugLine="Testo.Add(\" * Migliorata l'interfaccia: adesso";
_testo.Add((Object)(" * Migliorata l'interfaccia: adesso le animazioni risulteranno più fluide e piacevoli"));
 //BA.debugLineNum = 64;BA.debugLine="Testo.Add(\" * La funzione Orario Scolastico è s";
_testo.Add((Object)(" * La funzione Orario Scolastico è stata migliorata"));
 //BA.debugLineNum = 65;BA.debugLine="Testo.Add(\" * E' stato risolto un problema con";
_testo.Add((Object)(" * E' stato risolto un problema con la lettura Offline degli Eventi"));
 //BA.debugLineNum = 66;BA.debugLine="Testo.Add(\" * Altre correzioni e migliorie\")";
_testo.Add((Object)(" * Altre correzioni e migliorie"));
 break; }
case 266: {
 //BA.debugLineNum = 68;BA.debugLine="Testo.Add(\" * Migliorata ancora una volta la fu";
_testo.Add((Object)(" * Migliorata ancora una volta la funzione Orario Scolastico"));
 //BA.debugLineNum = 69;BA.debugLine="Testo.Add(\" * Miglioramenti nello scorrimento d";
_testo.Add((Object)(" * Miglioramenti nello scorrimento delle Pagine"));
 //BA.debugLineNum = 70;BA.debugLine="Testo.Add(\" * Risoluzione di problemi minori\")";
_testo.Add((Object)(" * Risoluzione di problemi minori"));
 break; }
case 267: {
 //BA.debugLineNum = 72;BA.debugLine="Testo.Add(\" * Piccole migliorie nella gestione";
_testo.Add((Object)(" * Piccole migliorie nella gestione delle notifiche"));
 //BA.debugLineNum = 73;BA.debugLine="Testo.Add(\" * Altre ottimizzazioni e migliorame";
_testo.Add((Object)(" * Altre ottimizzazioni e miglioramenti"));
 break; }
case 268: {
 //BA.debugLineNum = 75;BA.debugLine="Testo.Add(\" * La visualizzazione degli articoli";
_testo.Add((Object)(" * La visualizzazione degli articoli è stata migliorata"));
 //BA.debugLineNum = 76;BA.debugLine="Testo.Add(\" * Risolti alcuni problemi che facev";
_testo.Add((Object)(" * Risolti alcuni problemi che facevano chiudere inaspettatamente l'App"));
 //BA.debugLineNum = 77;BA.debugLine="Testo.Add(\" * Altre migliorie e ottimizzazioni\"";
_testo.Add((Object)(" * Altre migliorie e ottimizzazioni"));
 break; }
case 269: {
 //BA.debugLineNum = 79;BA.debugLine="Testo.Add(\" * Migliorata l'interfaccia\")";
_testo.Add((Object)(" * Migliorata l'interfaccia"));
 //BA.debugLineNum = 80;BA.debugLine="Testo.Add(\" * Migliorata la funzione \"\"Avvisi\"\"";
_testo.Add((Object)(" * Migliorata la funzione \"Avvisi\""));
 break; }
case 280: {
 //BA.debugLineNum = 82;BA.debugLine="Testo.Add(\" + Adesso per aprire un articolo non";
_testo.Add((Object)(" + Adesso per aprire un articolo non devi più attendere il caricamento degli Eventi!"));
 //BA.debugLineNum = 83;BA.debugLine="Testo.Add(\" + Puoi adesso scorrere tra le varie";
_testo.Add((Object)(" + Puoi adesso scorrere tra le varie schede degli Eventi con uno Swipe"));
 //BA.debugLineNum = 84;BA.debugLine="Testo.Add(\" + Adesso Cantone App supporta piena";
_testo.Add((Object)(" + Adesso Cantone App supporta pienamente il Multi-Window!"));
 //BA.debugLineNum = 85;BA.debugLine="Testo.Add(\" * Migliorie nel design degli elemen";
_testo.Add((Object)(" * Migliorie nel design degli elementi"));
 //BA.debugLineNum = 86;BA.debugLine="Testo.Add(\" * Risolti alcuni problemi che imped";
_testo.Add((Object)(" * Risolti alcuni problemi che impedivano il corretto funzionamento dell'App, soprattutto quando il collegamento dati (3G/4G) risultava instabile"));
 //BA.debugLineNum = 87;BA.debugLine="Testo.Add(\" - Rimosse alcune autorizzazioni inu";
_testo.Add((Object)(" - Rimosse alcune autorizzazioni inutili (Accesso a lettura e scrittura su memoria esterna)"));
 //BA.debugLineNum = 88;BA.debugLine="Testo.Add(\" + Auguro a tutti buone vacanze esti";
_testo.Add((Object)(" + Auguro a tutti buone vacanze estive! Grazie per aver Scaricato CantoneApp, eventuali aggiornamenti di aggiunta di nuove funzionalità e correzioni di problemi riprenderanno a partire dal nuovo anno scolastico!"));
 break; }
case 287: {
 //BA.debugLineNum = 90;BA.debugLine="Testo.Add(\" * Miglioramenti nella gestione dell";
_testo.Add((Object)(" * Miglioramenti nella gestione delle notifiche"));
 //BA.debugLineNum = 91;BA.debugLine="Testo.Add(\" * Buone Vacanze!\" & CRLF & \" - Luca";
_testo.Add((Object)(" * Buone Vacanze!"+anywheresoftware.b4a.keywords.Common.CRLF+" - Luca"));
 break; }
case 290: {
 //BA.debugLineNum = 93;BA.debugLine="Testo.Add(\" + Aggiornato l'Orario Scolastico al";
_testo.Add((Object)(" + Aggiornato l'Orario Scolastico all'A.S. 2019/2020 (purtroppo i tecnici della scuola si sono dimenticati di aggiornare il file del server.. quindi ho provveduto io)"));
 //BA.debugLineNum = 94;BA.debugLine="Testo.Add(\" * Visualizzazione degli Articoli mi";
_testo.Add((Object)(" * Visualizzazione degli Articoli migliorata"));
 //BA.debugLineNum = 95;BA.debugLine="Testo.Add(\" * Piccole migliorie nell'interfacci";
_testo.Add((Object)(" * Piccole migliorie nell'interfaccia"));
 //BA.debugLineNum = 96;BA.debugLine="Testo.Add(\" * Risolti alcuni problemi (alcune C";
_testo.Add((Object)(" * Risolti alcuni problemi (alcune Circolari non si aprivano)"));
 break; }
case 292: {
 //BA.debugLineNum = 98;BA.debugLine="Testo.Add(\" + Adesso puoi vedere e ingrandire l";
_testo.Add((Object)(" + Adesso puoi vedere e ingrandire le immagini degli avvisi! (Basta che ci clicchi sopra)"));
 //BA.debugLineNum = 99;BA.debugLine="Testo.Add(\" * Ottimizzazioni interne per miglio";
_testo.Add((Object)(" * Ottimizzazioni interne per migliorare leggermente l'esperienza"));
 //BA.debugLineNum = 100;BA.debugLine="Testo.Add(\" * Sono stati risolti alcuni problem";
_testo.Add((Object)(" * Sono stati risolti alcuni problemi segnalati"));
 break; }
case 296: {
 //BA.debugLineNum = 102;BA.debugLine="Testo.Add(\" * Risolto un errore in cui le ultim";
_testo.Add((Object)(" * Risolto un errore in cui le ultime notizie non venivano caricate correttamente"));
 break; }
}
;
 //BA.debugLineNum = 106;BA.debugLine="Dim Test As String = \"\"";
_test = "";
 //BA.debugLineNum = 107;BA.debugLine="If Testo.Size > 1 Then";
if (_testo.getSize()>1) { 
 //BA.debugLineNum = 108;BA.debugLine="For i = 0 To Testo.Size - 1";
{
final int step78 = 1;
final int limit78 = (int) (_testo.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit78 ;_i = _i + step78 ) {
 //BA.debugLineNum = 109;BA.debugLine="Test = Test & Testo.Get(i) & CRLF";
_test = _test+BA.ObjectToString(_testo.Get(_i))+anywheresoftware.b4a.keywords.Common.CRLF;
 }
};
 };
 //BA.debugLineNum = 112;BA.debugLine="Testo.Clear";
_testo.Clear();
 //BA.debugLineNum = 113;BA.debugLine="Return Test";
if (true) return _test;
 //BA.debugLineNum = 114;BA.debugLine="End Sub";
return "";
}
}
